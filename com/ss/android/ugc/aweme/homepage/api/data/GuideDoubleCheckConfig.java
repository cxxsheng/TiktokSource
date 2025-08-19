package com.ss.android.ugc.aweme.homepage.api.data;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GuideDoubleCheckConfig implements Parcelable {
    public static final Parcelable.Creator<GuideDoubleCheckConfig> CREATOR = new C445510HSg(GuideDoubleCheckConfig.class);

    @SerializedName("double_check_enable")
    public final int double_check_enable;

    @SerializedName("double_check_param")
    public final String double_check_param;

    @SerializedName("double_check_url")
    public final String double_check_url;

    public final GuideDoubleCheckConfig copy(int i, String str, String str2) {
        return new GuideDoubleCheckConfig(i, str, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GuideDoubleCheckConfig)) {
            return false;
        }
        GuideDoubleCheckConfig guideDoubleCheckConfig = (GuideDoubleCheckConfig) obj;
        return this.double_check_enable == guideDoubleCheckConfig.double_check_enable && Intrinsics.areEqual(this.double_check_url, guideDoubleCheckConfig.double_check_url) && Intrinsics.areEqual(this.double_check_param, guideDoubleCheckConfig.double_check_param);
    }

    public int hashCode() {
        int i = this.double_check_enable * 31;
        String str = this.double_check_url;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.double_check_param;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideDoubleCheckConfig(double_check_enable=");
        sb.append(this.double_check_enable);
        sb.append(", double_check_url=");
        sb.append(this.double_check_url);
        sb.append(", double_check_param=");
        sb.append(this.double_check_param);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.double_check_enable);
        parcel.writeString(this.double_check_url);
        parcel.writeString(this.double_check_param);
    }

    public final int getDouble_check_enable() {
        return this.double_check_enable;
    }

    public final String getDouble_check_param() {
        return this.double_check_param;
    }

    public final String getDouble_check_url() {
        return this.double_check_url;
    }

    public GuideDoubleCheckConfig() {
        this(0, null, null);
    }

    public GuideDoubleCheckConfig(Parcel parcel) {
        this(0, null, null);
        this.double_check_enable = parcel.readInt();
        this.double_check_url = parcel.readString();
        this.double_check_param = parcel.readString();
    }

    public GuideDoubleCheckConfig(int i, String str, String str2) {
        this.double_check_enable = i;
        this.double_check_url = str;
        this.double_check_param = str2;
    }
}
