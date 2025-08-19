package com.bytedance.minigame.merge.appbase.location.contextservice.entity;

/* loaded from: classes30.dex */
public final class ChooseLocationEntity {
    public final String address;
    public final Double latitude;
    public final Double longitude;
    public final String name;

    public ChooseLocationEntity(Double d, Double d2, String str, String str2) {
        this.latitude = d;
        this.longitude = d2;
        this.name = str;
        this.address = str2;
    }
}
