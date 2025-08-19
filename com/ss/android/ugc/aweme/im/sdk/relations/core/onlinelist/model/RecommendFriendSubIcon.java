package com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model;

import X.C445510HSg;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class RecommendFriendSubIcon implements Parcelable {
    public static final Parcelable.Creator<RecommendFriendSubIcon> CREATOR = new C445510HSg(RecommendFriendSubIcon.class);

    @SerializedName("status_type")
    public String a;

    @SerializedName("icon_text")
    public String b;

    @SerializedName("icon_url")
    public String c;

    @SerializedName("icon_type")
    public Integer d;

    @SerializedName("jump_type")
    public Integer e;

    @SerializedName("jump_schema")
    public String f;

    @SerializedName("room_id")
    public Long g;

    @SerializedName("icon_url_type")
    public String h;
    public String i;
    public String j;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        if (this.d == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.d.intValue());
        }
        if (this.e == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.e.intValue());
        }
        parcel.writeString(this.f);
        if (this.g == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.g.longValue());
        }
        parcel.writeString(this.h);
        parcel.writeString(this.i);
        parcel.writeString(this.j);
    }

    public final String LIZIZ() {
        return this.b;
    }

    public final Integer LIZJ() {
        return this.d;
    }

    public final String LIZLLL() {
        return this.c;
    }

    public final String LJ() {
        return this.h;
    }

    public final String LJFF() {
        return this.f;
    }

    public final Integer LJI() {
        return this.e;
    }

    public final Long LJIIIIZZ() {
        return this.g;
    }

    public final String LJIIIZ() {
        return this.a;
    }

    public RecommendFriendSubIcon() {
        this.h = "";
    }

    public final String LIZ() {
        if (!TextUtils.isEmpty(this.j)) {
            return this.j;
        }
        if (TextUtils.isEmpty(this.f)) {
            return "";
        }
        LJIIJ();
        return this.j;
    }

    public final String LJII() {
        if (!TextUtils.isEmpty(this.i)) {
            return this.i;
        }
        if (TextUtils.isEmpty(this.f)) {
            return "";
        }
        LJIIJ();
        return this.i;
    }

    public final void LJIIJ() {
        if (TextUtils.isEmpty(this.f)) {
            return;
        }
        try {
            Uri uri = Uri.parse(this.f);
            this.i = uri.getQueryParameter("user_id");
            this.j = uri.getQueryParameter("from_user_id");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.co.onl2.mo.rec93", "inpfuri", "java/lang/Exception", ProfileManager.VERSION);
            e.getMessage();
        }
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iIntValue;
        int iIntValue2;
        String str = this.a;
        int iHashCode4 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.b;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str3 = this.c;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        Integer num = this.d;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        int i4 = (i3 + iIntValue) * 31;
        Integer num2 = this.e;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = 0;
        }
        int i5 = (i4 + iIntValue2) * 31;
        String str4 = this.f;
        if (str4 != null) {
            iHashCode4 = str4.hashCode();
        }
        return i5 + iHashCode4;
    }

    public RecommendFriendSubIcon(Parcel parcel) {
        this.h = "";
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readString();
        if (parcel.readByte() == 0) {
            this.d = null;
        } else {
            this.d = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.e = null;
        } else {
            this.e = Integer.valueOf(parcel.readInt());
        }
        this.f = parcel.readString();
        if (parcel.readByte() == 0) {
            this.g = null;
        } else {
            this.g = Long.valueOf(parcel.readLong());
        }
        this.h = parcel.readString();
        this.i = parcel.readString();
        this.j = parcel.readString();
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(RecommendFriendSubIcon.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendSubIcon");
        RecommendFriendSubIcon recommendFriendSubIcon = (RecommendFriendSubIcon) obj;
        if (Intrinsics.areEqual(this.a, recommendFriendSubIcon.a) && Intrinsics.areEqual(this.b, recommendFriendSubIcon.b) && Intrinsics.areEqual(this.c, recommendFriendSubIcon.c) && Intrinsics.areEqual(this.d, recommendFriendSubIcon.d) && Intrinsics.areEqual(this.e, recommendFriendSubIcon.e) && Intrinsics.areEqual(this.f, recommendFriendSubIcon.f)) {
            return true;
        }
        return false;
    }
}
