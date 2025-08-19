package com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class PromotInfo extends BaseInfo {
    public static final Parcelable.Creator<PromotInfo> CREATOR = new C445510HSg(PromotInfo.class);

    @SerializedName("promot_id")
    public String b;

    @SerializedName("promot_icon")
    public RecommendFriendSubIcon c;
    public boolean d;
    public String e;

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final RecommendFriendSubIcon LIZJ() {
        return this.c;
    }

    public final String LIZLLL() {
        return this.b;
    }

    public PromotInfo() {
        this.b = "";
        this.e = "";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo
    public final boolean LIZIZ(Object obj) {
        if ((obj instanceof PromotInfo) && Intrinsics.areEqual(((PromotInfo) obj).b, this.b)) {
            return true;
        }
        return false;
    }

    public PromotInfo(Parcel parcel) {
        boolean z;
        super(parcel);
        this.b = "";
        this.e = "";
        this.b = parcel.readString();
        this.c = (RecommendFriendSubIcon) parcel.readParcelable(RecommendFriendSubIcon.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        this.e = parcel.readString();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo
    public final boolean LIZ(Object obj) {
        RecommendFriendSubIcon recommendFriendSubIcon;
        if (!(obj instanceof PromotInfo)) {
            return false;
        }
        PromotInfo promotInfo = (PromotInfo) obj;
        if (!Intrinsics.areEqual(promotInfo.b, this.b) || (recommendFriendSubIcon = promotInfo.c) == null || !recommendFriendSubIcon.equals(this.c) || !Intrinsics.areEqual(promotInfo.e, this.e)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeParcelable(this.c, i);
        parcel.writeByte(this.d ? (byte) 1 : (byte) 0);
        parcel.writeString(this.e);
    }
}
