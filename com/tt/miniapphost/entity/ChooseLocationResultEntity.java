package com.tt.miniapphost.entity;

/* loaded from: classes30.dex */
public class ChooseLocationResultEntity {
    public String address;
    public boolean isCancel;
    public double latitude;
    public double longitude;
    public String name;

    public String getAddress() {
        return this.address;
    }

    public double getLatitude() {
        return this.latitude;
    }

    public double getLongitude() {
        return this.longitude;
    }

    public String getName() {
        return this.name;
    }

    public boolean isCancel() {
        return this.isCancel;
    }

    public ChooseLocationResultEntity(boolean z, double d, double d2, String str, String str2) {
        this.isCancel = z;
        this.latitude = d;
        this.longitude = d2;
        this.name = str;
        this.address = str2;
    }
}
