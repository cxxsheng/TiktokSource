package com.ss.android.ugc.aweme.im.security.detectors.skyeye.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeSettingsConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class SkyEyeSettingsConfig implements Parcelable {
    public static final Parcelable.Creator<SkyEyeSettingsConfig> CREATOR = new Parcelable.Creator<SkyEyeSettingsConfig>() { // from class: X.0FlQ
        @Override // android.os.Parcelable.Creator
        public final SkyEyeSettingsConfig[] newArray(int i) {
            return new SkyEyeSettingsConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SkyEyeSettingsConfig createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Long lValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Long lValueOf2 = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() != 0) {
                lValueOf2 = Long.valueOf(parcel.readLong());
            }
            return new SkyEyeSettingsConfig(numValueOf, lValueOf, string, string2, lValueOf2, parcel.readString());
        }
    };

    @SerializedName("priority")
    public final Integer a;

    @SerializedName("event_ts")
    public final Long b;

    @SerializedName(Scene.SCENE_SERVICE)
    public final String c;

    @SerializedName("toast_code")
    public final String d;

    @SerializedName("biz_id")
    public final Long e;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String f;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Integer num = this.a;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Long l = this.b;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        dest.writeString(this.c);
        dest.writeString(this.d);
        Long l2 = this.e;
        if (l2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l2.longValue());
        }
        dest.writeString(this.f);
    }

    public final Long LIZ() {
        return this.e;
    }

    public final Integer LIZIZ() {
        return this.a;
    }

    public final String LIZJ() {
        return this.c;
    }

    public final String LIZLLL() {
        return this.d;
    }

    public final String getExtra() {
        return this.f;
    }

    public SkyEyeSettingsConfig() {
        this(0, 0L, null, null, null, null);
    }

    public SkyEyeSettingsConfig(Integer num, Long l, String str, String str2, Long l2, String str3) {
        this.a = num;
        this.b = l;
        this.c = str;
        this.d = str2;
        this.e = l2;
        this.f = str3;
    }
}
