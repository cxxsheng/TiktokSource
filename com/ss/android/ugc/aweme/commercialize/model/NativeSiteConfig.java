package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class NativeSiteConfig implements Serializable, Parcelable {
    public static final Parcelable.Creator<NativeSiteConfig> CREATOR = new C445510HSg(NativeSiteConfig.class);

    @SerializedName("android_page_data_hash")
    public final String androidPageDataHash;

    @SerializedName("animation_type")
    public final String animationType;

    @SerializedName("gecko_channel")
    public final List<String> geckoChannel;

    @SerializedName("is_support_native_animation")
    public final boolean isSupportNativeAnimation;

    @SerializedName("lynx_scheme")
    public final String lynxScheme;

    @SerializedName("page_data_backup_url")
    public final String pageDataBackupUrl;

    @SerializedName("page_data_url")
    public final String pageDataUrl;

    @SerializedName("preload_net_type")
    public final int preloadNetType;

    @SerializedName("render_type")
    public final String renderType;

    @SerializedName("second_page_gecko_channel")
    public final List<String> secondPageGeckoChannel;

    @SerializedName("site_type")
    public final String siteType;

    public final NativeSiteConfig copy(String str, String str2, String str3, int i, String str4, boolean z, String str5, List<String> list, List<String> list2, String str6, String str7) {
        return new NativeSiteConfig(str, str2, str3, i, str4, z, str5, list, list2, str6, str7);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NativeSiteConfig)) {
            return false;
        }
        NativeSiteConfig nativeSiteConfig = (NativeSiteConfig) obj;
        return Intrinsics.areEqual(this.renderType, nativeSiteConfig.renderType) && Intrinsics.areEqual(this.pageDataUrl, nativeSiteConfig.pageDataUrl) && Intrinsics.areEqual(this.pageDataBackupUrl, nativeSiteConfig.pageDataBackupUrl) && this.preloadNetType == nativeSiteConfig.preloadNetType && Intrinsics.areEqual(this.androidPageDataHash, nativeSiteConfig.androidPageDataHash) && this.isSupportNativeAnimation == nativeSiteConfig.isSupportNativeAnimation && Intrinsics.areEqual(this.animationType, nativeSiteConfig.animationType) && Intrinsics.areEqual(this.geckoChannel, nativeSiteConfig.geckoChannel) && Intrinsics.areEqual(this.secondPageGeckoChannel, nativeSiteConfig.secondPageGeckoChannel) && Intrinsics.areEqual(this.siteType, nativeSiteConfig.siteType) && Intrinsics.areEqual(this.lynxScheme, nativeSiteConfig.lynxScheme);
    }

    public int hashCode() {
        String str = this.renderType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pageDataUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.pageDataBackupUrl;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.preloadNetType) * 31;
        String str4 = this.androidPageDataHash;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.isSupportNativeAnimation ? 1231 : 1237)) * 31;
        String str5 = this.animationType;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<String> list = this.geckoChannel;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.secondPageGeckoChannel;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str6 = this.siteType;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.lynxScheme;
        return iHashCode8 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "NativeSiteConfig(renderType=" + this.renderType + ", pageDataUrl=" + this.pageDataUrl + ", pageDataBackupUrl=" + this.pageDataBackupUrl + ", preloadNetType=" + this.preloadNetType + ", androidPageDataHash=" + this.androidPageDataHash + ", isSupportNativeAnimation=" + this.isSupportNativeAnimation + ", animationType=" + this.animationType + ", geckoChannel=" + this.geckoChannel + ", secondPageGeckoChannel=" + this.secondPageGeckoChannel + ", siteType=" + this.siteType + ", lynxScheme=" + this.lynxScheme + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.renderType);
        parcel.writeString(this.pageDataUrl);
        parcel.writeString(this.pageDataBackupUrl);
        parcel.writeInt(this.preloadNetType);
        parcel.writeString(this.androidPageDataHash);
        parcel.writeByte(this.isSupportNativeAnimation ? (byte) 1 : (byte) 0);
        parcel.writeString(this.animationType);
        parcel.writeStringList(this.geckoChannel);
        parcel.writeStringList(this.secondPageGeckoChannel);
        parcel.writeString(this.siteType);
        parcel.writeString(this.lynxScheme);
    }

    public final String getAndroidPageDataHash() {
        return this.androidPageDataHash;
    }

    public final String getAnimationType() {
        return this.animationType;
    }

    public final List<String> getGeckoChannel() {
        return this.geckoChannel;
    }

    public final String getLynxScheme() {
        return this.lynxScheme;
    }

    public final String getPageDataBackupUrl() {
        return this.pageDataBackupUrl;
    }

    public final String getPageDataUrl() {
        return this.pageDataUrl;
    }

    public final int getPreloadNetType() {
        return this.preloadNetType;
    }

    public final String getRenderType() {
        return this.renderType;
    }

    public final List<String> getSecondPageGeckoChannel() {
        return this.secondPageGeckoChannel;
    }

    public final String getSiteType() {
        return this.siteType;
    }

    public final boolean isSupportNativeAnimation() {
        return this.isSupportNativeAnimation;
    }

    public NativeSiteConfig() {
        this(null, null, null, 0, null, false, null, null, null, null, null);
    }

    public NativeSiteConfig(Parcel parcel) {
        boolean z;
        this(null, null, null, 0, null, false, null, null, null, null, null);
        this.renderType = parcel.readString();
        this.pageDataUrl = parcel.readString();
        this.pageDataBackupUrl = parcel.readString();
        this.preloadNetType = parcel.readInt();
        this.androidPageDataHash = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isSupportNativeAnimation = z;
        this.animationType = parcel.readString();
        this.geckoChannel = parcel.createStringArrayList();
        this.secondPageGeckoChannel = parcel.createStringArrayList();
        this.siteType = parcel.readString();
        this.lynxScheme = parcel.readString();
    }

    public NativeSiteConfig(String str, String str2, String str3, int i, String str4, boolean z, String str5, List<String> list, List<String> list2, String str6, String str7) {
        this.renderType = str;
        this.pageDataUrl = str2;
        this.pageDataBackupUrl = str3;
        this.preloadNetType = i;
        this.androidPageDataHash = str4;
        this.isSupportNativeAnimation = z;
        this.animationType = str5;
        this.geckoChannel = list;
        this.secondPageGeckoChannel = list2;
        this.siteType = str6;
        this.lynxScheme = str7;
    }
}
