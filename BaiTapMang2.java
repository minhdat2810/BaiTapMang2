package baitapbuoi9;

import java.util.Scanner;

public class BaiTapMang2 {
	public static void main(String[] args) {
		//Bai1
		//soSanhHaiSo(3, 5);
		//Nhập mảng
		Scanner scanner = new Scanner(System.in);
		System.out.println("Nhập số phần tử của mảng");
		int n = scanner.nextInt();
		if(n<=0) {
			System.out.println("vui lòng nhập số lớn hơn 0");
			return;
		}
		int [] mang = new int[n]; 
		for(int i=0; i<n; i++) {
			System.out.println("Nhập phần tử thứ " + i);
			mang[i] = scanner.nextInt();
		}
		//Bai2
		//tinhTrungBinhCongCacSoLeTrongMang(mang);
		//Bai3
		//timGiaTriLonNhat(mang);
		//Bai4
		//timGiaTriNhoNhat(mang);
		//Bai5
		//tinhTrungBinhCongCacSoTrongMang(mang);
		//Bai6
		//demSoPhanTuChan(mang);
		//Bai7
		//demSoLuongCacLoai(mang);
		//Bai8
		//inPhanTuViTriChan(mang);
		//Bai9
		//inPhanTuViTriLe(mang);
		//Bai10
		//timPhanTuDauTienLonHon10(mang);
		//Bai11
		//demSoLanXuatHienCuaX(mang);
		//Bai12
		//kiemTraXTrongMang(mang);
		//Bai13
		//daoNguocMang(mang);
		//Bai14
		//xuatMang(saoChepMang(mang));
		//Bai15
		//bubbleSortTangDan(mang);
		//xuatMang(mang);
		//Bai16
		//bubbleSortGiamDan(mang);
		//xuatMang(mang);
		//Bai17
		//tinhTongCacPhanTuChiaHetCho3(mang);
		//Bai18
		//xuatMang(xoaPhanTuTaiViTriK(mang));
		//Bai19
//		System.out.println("Nhập số phần tử của mảng thứ hai");
//		int m = scanner.nextInt();
//		if(m<=0) {
//			System.out.println("vui lòng nhập số lớn hơn 0");
//			return;
//		}
//		int [] mang2 = new int[m]; 
//		for(int i=0; i<m; i++) {
//			System.out.println("Nhập phần tử thứ " + i);
//			mang2[i] = scanner.nextInt();
//		}
//		xuatMang(gopHaiMang(mang,mang2));
		//Bai20
		//inRa2PhanTuCoTongLonNhat(mang);
	}
	
	public static void soSanhHaiSo(int a, int b) {
		int c = (a>b) ? a:b;
		System.out.println("Số lớn hơn là: " + c);
	}
	
	public static void tinhTrungBinhCongCacSoLeTrongMang(int [] mang) {
		double sum = 0;
		int count = 0;
		for(int i=0; i<mang.length; i++) {
			if(mang[i]%2 == 1) {
				sum+=mang[i];
				count++;
			}
		}
		double kq = sum/count;
		System.out.println("Trung bình của các số lẻ trong mảng là " + kq);
	}
	
	public static void timGiaTriLonNhat(int [] mang) {
		int max = mang[0];
		for(int i = 1; i<mang.length; i++) 
		{
			if(max < mang[i]) max = mang[i];
		}
		System.out.println("Số lớn nhất của mảng là: " + max);
	}
	
	public static void timGiaTriNhoNhat(int [] mang) {
		int min = mang[0];
		for(int i = 1; i<mang.length; i++) 
		{
			if(min > mang[i]) min = mang[i];
		}
		System.out.println("Số lớn nhất của mảng là: " + min);
	}
	
	public static void tinhTrungBinhCongCacSoTrongMang(int [] mang) {
		double sum = 0;
		for(int i=0; i<mang.length; i++) {
				sum+=mang[i];
		}
		double kq = sum/mang.length;
		System.out.println("Trung bình của các số trong mảng là " + kq);
	}
	
	public static void demSoPhanTuChan(int [] mang) {
		int count = 0;
		for(int item: mang) {
			if(item % 2 == 0) count++;
		}
		System.out.println("Số phần tử chẵn trong mảng là: " + count);
	}
	
	public static void demSoLuongCacLoai(int [] mang) {
		int demAm = 0;
		int demDuong = 0;
		int demSo0 = 0;
		for(int item:mang) {
			if(item == 0) demSo0++;
			else if(item < 0) demAm++;
			else demDuong++;
		}
		System.out.println("Số lượng số âm trong mảng là: " + demAm);
		System.out.println("Số lượng số 0 trong mảng là: " + demSo0);
		System.out.println("Số lượng số dương trong mảng là: " + demDuong);
	}
	
	public static void inPhanTuViTriChan(int [] mang) {
		System.out.println("Sau đây là các phần tử ở vị trí chẵn:");
		for(int i = 0 ; i < mang.length; i+=2 )
			System.out.println("Phần tử ở vị trí " + i + " là: " + mang[i]);
	}
	
	public static void inPhanTuViTriLe(int [] mang) {
		System.out.println("Sau đây là các phần tử ở vị trí lẻ:");
		for(int i = 1 ; i < mang.length; i+=2 )
			System.out.println("Phần tử ở vị trí " + i + " là: " + mang[i]);
	}
	
	public static void timPhanTuDauTienLonHon10(int [] mang) {
		for(int i = 0; i < mang.length; i++) {
			if(mang[i] > 10) {
				System.out.println("Phần tử đầu tiên lớn hơn 10 là: " +  mang[i] + " ở vị trí thứ " + i);
				return;
			}
		}
		System.out.println("Mảng không có phần tử nào lớn hơn 10");
	}
	
	public static void demSoLanXuatHienCuaX(int [] mang) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Nhập giá trị x");
		int x = scanner.nextInt();
		int count=0;
		for(int i = 0; i < mang.length; i++) {
			if(mang[i] == x) count++;
		}
		System.out.println("Số lần xuất hiện của x là: " + count);
	}
	
	public static void kiemTraXTrongMang(int [] mang) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Nhập giá trị x");
		int x = scanner.nextInt();
		for(int i = 0; i < mang.length; i++) {
			if(mang[i] == x) {
				System.out.println("X có trong mảng");
				return;
			}
		}
		System.out.println("X không có trong mảng");
	}
	
	public static void daoNguocMang(int [] mang) {
		for(int i = mang.length -1; i >=0; i--) {
			System.out.println(mang[i]);
		}
	}
	
	public static int[] saoChepMang(int [] mang) {
		int [] mangCopy = new int [mang.length];
		for(int i = 0; i< mang.length; i++) {
			mangCopy[i] = mang[i];
		}
		return mangCopy;
	}
	
	public static void xuatMang(int [] mang) {
		System.out.println("Sau đây là mảng cần xuất:");
		for(int item: mang) {
			System.out.println(item);
		}
	}
	
	public static void bubbleSortTangDan(int[] mang) {
        int n = mang.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (mang[j] > mang[j + 1]) {
                    int temp = mang[j];
                    mang[j] = mang[j + 1];
                    mang[j + 1] = temp;
                }
            }
        }
    }
	
	public static void bubbleSortGiamDan(int[] mang) {
        int n = mang.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (mang[j] < mang[j + 1]) {
                    int temp = mang[j];
                    mang[j] = mang[j + 1];
                    mang[j + 1] = temp;
                }
            }
        }
    }
	
	public static void tinhTongCacPhanTuChiaHetCho3(int[] mang) {
		int sum = 0;
		for(int item: mang) {
			if(item % 3 == 0) sum+=item;
		}
		System.out.println("Tổng các phần tử chia hết cho 3 là: " + sum);
	}
	
	public static int[] xoaPhanTuTaiViTriK(int[]mang) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Nhập k là vị trí cần xóa");
		int k = scanner.nextInt();
		int [] mangMoi = new int [mang.length -1];
		int j=0;
		for(int i=0; i<mang.length; i++) {
			if(i == k) continue;
			mangMoi[j] = mang[i];
			j++;
		}
		return mangMoi;
	}
	
	public static int[] gopHaiMang(int [] mang,int [] mang2) {
		int [] mangGop = new int [mang.length + mang2.length];
		for(int i=0; i<mang.length + mang2.length; i++) {
			if(i < mang.length) mangGop[i] = mang[i];
			else mangGop[i] = mang2[i-mang.length];
		}
		return mangGop;
	}
	
	public static void inRa2PhanTuCoTongLonNhat(int [] mang) {
		bubbleSortGiamDan(mang);
		System.out.println("Hai phần tử có tổng lớn nhất là: " + mang[0] + " và " + mang[1]);
	}
}
