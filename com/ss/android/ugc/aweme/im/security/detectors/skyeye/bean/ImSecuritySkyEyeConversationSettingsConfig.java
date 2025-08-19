package com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecuritySkyEyeConversationSettingsConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes33.dex */
public final class ImSecuritySkyEyeConversationSettingsConfig implements Parcelable {
    public static final Parcelable.Creator<ImSecuritySkyEyeConversationSettingsConfig> CREATOR = new Parcelable.Creator<ImSecuritySkyEyeConversationSettingsConfig>() { // from class: X.0zzz
        @Override // android.os.Parcelable.Creator
        public final ImSecuritySkyEyeConversationSettingsConfig[] newArray(int i) {
            return new ImSecuritySkyEyeConversationSettingsConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ImSecuritySkyEyeConversationSettingsConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ImSecuritySkyEyeConversationSettingsConfig(parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("toast_code")
    public final String a;

    @SerializedName("biz_id")
    public final String b;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeString(this.c);
    }

    public final String LIZIZ() {
        return this.a;
    }

    public final String getExtra() {
        return this.c;
    }

    public ImSecuritySkyEyeConversationSettingsConfig() {
        this(null, null, null);
    }

    public final Long LIZ() {
        String str = this.b;
        if (str != null) {
            return StringsKt__StringNumberConversionsKt.toLongOrNull(str);
        }
        return null;
    }

    public ImSecuritySkyEyeConversationSettingsConfig(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }
}
