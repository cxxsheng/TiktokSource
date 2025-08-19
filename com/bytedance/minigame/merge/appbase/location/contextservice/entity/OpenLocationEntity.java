package com.bytedance.minigame.merge.appbase.location.contextservice.entity;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class OpenLocationEntity {
    public final String address;
    public final String extraInfo;
    public final double latitude;
    public final double longitude;
    public final String name;
    public final int scale;

    public OpenLocationEntity(String name, String address, double d, double d2, int i, String extraInfo) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        this.name = name;
        this.address = address;
        this.latitude = d;
        this.longitude = d2;
        this.scale = i;
        this.extraInfo = extraInfo;
    }
}
