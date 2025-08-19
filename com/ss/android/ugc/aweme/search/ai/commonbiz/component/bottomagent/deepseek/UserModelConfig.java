package com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.deepseek;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.deepseek.UserModelConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class UserModelConfig implements Serializable, Parcelable {
    public static final Parcelable.Creator<UserModelConfig> CREATOR = new Parcelable.Creator<UserModelConfig>() { // from class: X.09Bx
        @Override // android.os.Parcelable.Creator
        public final UserModelConfig[] newArray(int i) {
            return new UserModelConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final UserModelConfig createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            boolean z2;
            Boolean boolValueOf2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            boolean z3 = true;
            Boolean boolValueOf3 = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            String string6 = parcel.readString();
            if (parcel.readInt() != 0) {
                if (parcel.readInt() == 0) {
                    z3 = false;
                }
                boolValueOf3 = Boolean.valueOf(z3);
            }
            return new UserModelConfig(string, string2, string3, string4, string5, boolValueOf, boolValueOf2, string6, boolValueOf3, parcel.readString());
        }
    };

    @SerializedName("enable_ai_search_deep_mode")
    public Boolean aigcDeepModelEnable;

    @SerializedName("search_aigc_model_enabled")
    public final Boolean aigcModelEnable;

    @SerializedName("search_aigc_model_name")
    public String aigcModelName;

    @SerializedName("bg_color_dark")
    public final String bgDark;

    @SerializedName("bg_color_light")
    public final String bgLight;

    @SerializedName("current_model")
    public String currentModel;

    @SerializedName("is_deepmode_enabled")
    public final Boolean enableDeepModel;

    @SerializedName("icon_dark")
    public final String iconDark;

    @SerializedName("icon_light")
    public final String iconLight;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final UserModelConfig copy(String str, String str2, String str3, String str4, String str5, Boolean bool, Boolean bool2, String str6, Boolean bool3, String str7) {
        return new UserModelConfig(str, str2, str3, str4, str5, bool, bool2, str6, bool3, str7);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserModelConfig)) {
            return false;
        }
        UserModelConfig userModelConfig = (UserModelConfig) obj;
        return Intrinsics.areEqual(this.bgDark, userModelConfig.bgDark) && Intrinsics.areEqual(this.bgLight, userModelConfig.bgLight) && Intrinsics.areEqual(this.currentModel, userModelConfig.currentModel) && Intrinsics.areEqual(this.iconDark, userModelConfig.iconDark) && Intrinsics.areEqual(this.iconLight, userModelConfig.iconLight) && Intrinsics.areEqual(this.enableDeepModel, userModelConfig.enableDeepModel) && Intrinsics.areEqual(this.aigcModelEnable, userModelConfig.aigcModelEnable) && Intrinsics.areEqual(this.aigcModelName, userModelConfig.aigcModelName) && Intrinsics.areEqual(this.aigcDeepModelEnable, userModelConfig.aigcDeepModelEnable) && Intrinsics.areEqual(this.title, userModelConfig.title);
    }

    public int hashCode() {
        String str = this.bgDark;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bgLight;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.currentModel;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.iconDark;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.iconLight;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.enableDeepModel;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.aigcModelEnable;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str6 = this.aigcModelName;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool3 = this.aigcDeepModelEnable;
        int iHashCode9 = (iHashCode8 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str7 = this.title;
        return iHashCode9 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserModelConfig(bgDark=");
        sb.append(this.bgDark);
        sb.append(", bgLight=");
        sb.append(this.bgLight);
        sb.append(", currentModel=");
        sb.append(this.currentModel);
        sb.append(", iconDark=");
        sb.append(this.iconDark);
        sb.append(", iconLight=");
        sb.append(this.iconLight);
        sb.append(", enableDeepModel=");
        sb.append(this.enableDeepModel);
        sb.append(", aigcModelEnable=");
        sb.append(this.aigcModelEnable);
        sb.append(", aigcModelName=");
        sb.append(this.aigcModelName);
        sb.append(", aigcDeepModelEnable=");
        sb.append(this.aigcDeepModelEnable);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.bgDark);
        dest.writeString(this.bgLight);
        dest.writeString(this.currentModel);
        dest.writeString(this.iconDark);
        dest.writeString(this.iconLight);
        Boolean bool = this.enableDeepModel;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.aigcModelEnable;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.aigcModelName);
        Boolean bool3 = this.aigcDeepModelEnable;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.title);
    }

    public final Boolean getAigcDeepModelEnable() {
        return this.aigcDeepModelEnable;
    }

    public final Boolean getAigcModelEnable() {
        return this.aigcModelEnable;
    }

    public final String getAigcModelName() {
        return this.aigcModelName;
    }

    public final String getBgDark() {
        return this.bgDark;
    }

    public final String getBgLight() {
        return this.bgLight;
    }

    public final String getCurrentModel() {
        return this.currentModel;
    }

    public final Boolean getEnableDeepModel() {
        return this.enableDeepModel;
    }

    public final String getIconDark() {
        return this.iconDark;
    }

    public final String getIconLight() {
        return this.iconLight;
    }

    public final String getTitle() {
        return this.title;
    }

    public UserModelConfig() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public final void setAigcDeepModelEnable(Boolean bool) {
        this.aigcDeepModelEnable = bool;
    }

    public final void setAigcModelName(String str) {
        this.aigcModelName = str;
    }

    public final void setCurrentModel(String str) {
        this.currentModel = str;
    }

    public UserModelConfig(String str, String str2, String str3, String str4, String str5, Boolean bool, Boolean bool2, String str6, Boolean bool3, String str7) {
        this.bgDark = str;
        this.bgLight = str2;
        this.currentModel = str3;
        this.iconDark = str4;
        this.iconLight = str5;
        this.enableDeepModel = bool;
        this.aigcModelEnable = bool2;
        this.aigcModelName = str6;
        this.aigcDeepModelEnable = bool3;
        this.title = str7;
    }
}
