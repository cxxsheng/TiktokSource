package com.ss.android.ugc.aweme.emoji.emojichoose.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class CommonResources implements Parcelable {
    public static final Parcelable.Creator<CommonResources> CREATOR = new C445510HSg(CommonResources.class);

    @SerializedName("name")
    public String a;

    @SerializedName("url")
    public String b;

    @SerializedName("type")
    public Integer c;

    @SerializedName("version")
    public Integer d;

    @SerializedName("in_advance")
    public boolean e;

    @SerializedName("trigger_type")
    public final String f;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        if (this.c == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.c.intValue());
        }
        if (this.d == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.d.intValue());
        }
        parcel.writeByte(this.e ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f);
    }

    public CommonResources() {
    }

    public final Integer LIZJ() {
        return this.c;
    }

    public final String LIZLLL() {
        return this.b;
    }

    public final Integer LJ() {
        return this.d;
    }

    public final String getName() {
        return this.a;
    }

    public final boolean LIZ() {
        boolean z = false;
        if (!IMInternalProxy.get().getExperimentService().LLIIL() && !this.e && IMInternalProxy.get().getExperimentService().LJJIIZ()) {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" DiskOpt本次通用资源是否能清理 it = ");
        sb.append(z);
        sb.append(" name = ");
        sb.append(this.a);
        sb.append(" triggerType = ");
        sb.append(this.f);
        sb.append(' ');
        IMLog.LIZ(StringBuilderCache.release(sb));
        return z;
    }

    public CommonResources(Parcel parcel) {
        boolean z;
        this.a = parcel.readString();
        this.b = parcel.readString();
        if (parcel.readByte() == 0) {
            this.c = null;
        } else {
            this.c = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.d = null;
        } else {
            this.d = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.f = parcel.readString();
    }

    public final boolean LIZIZ(String str) {
        String str2;
        boolean z = false;
        if (!IMInternalProxy.get().getExperimentService().LLIIL() ? this.e || !IMInternalProxy.get().getExperimentService().LJJIIZ() : (str2 = this.f) == null || str2.length() == 0 ? this.e || !IMInternalProxy.get().getExperimentService().LJJIIZ() : StringExtKt.isNotNullOrEmpty(str) && StringExtKt.isNotNullOrEmpty(this.f) && Intrinsics.areEqual(this.f, str)) {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiskOpt 本次通用资源是否能下载 it = ");
        sb.append(z);
        sb.append(" name = ");
        sb.append(this.a);
        sb.append(" triggerType = ");
        sb.append(str);
        sb.append(' ');
        IMLog.LIZ(StringBuilderCache.release(sb));
        return z;
    }
}
