package com.example.baitap1;

public class PhanSo {
    private int tu, mau;

    public PhanSo() {
        tu = 0; mau = 1;
    }

    public PhanSo(int tu, int mau) {
        if (mau == 0) {
            throw new IllegalArgumentException("Mẫu số không được bằng 0");
        }
        this.tu = tu;
        this.mau = mau;
        reduce();
    }

    public PhanSo add(PhanSo other) {
        int newTu = this.tu * other.mau + other.tu * this.mau;
        int newMau = this.mau * other.mau;
        return new PhanSo(newTu, newMau);
    }
    public PhanSo sub(PhanSo other) {
        int newTu = this.tu * other.mau - other.tu * this.mau;
        int newMau = this.mau * other.mau;
        return new PhanSo(newTu, newMau);
    }
    public PhanSo mul(PhanSo other) {
        return new PhanSo(this.tu * other.tu, this.mau * other.mau);
    }
    public PhanSo div(PhanSo other) {
        if (other.tu == 0) {
            throw new IllegalArgumentException("Không thể chia cho phân số 0");
        }
        return new PhanSo(this.tu * other.mau, this.mau * other.tu);
    }

    private void reduce() {
        int g = gcd(Math.abs(tu), Math.abs(mau));
        tu /= g; mau /= g;
        if (mau < 0) { tu = -tu; mau = -mau; }
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    @Override
    public String toString() {
        return tu + "/" + mau;
    }
}
