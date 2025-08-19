package com.ss.android.ugc.aweme.feed.model.appinfo;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes35.dex */
public final class NativeSiteConfigH5 implements Serializable, Parcelable {
    public static final Parcelable.Creator<NativeSiteConfigH5> CREATOR = new C445510HSg(NativeSiteConfigH5.class);

    @SerializedName("app_icon_url")
    public String appIconUrl;

    @SerializedName("app_name")
    public String appName;

    @SerializedName("calc_color")
    public String calcColor;

    @SerializedName("label")
    public List<String> label;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.appName);
        parcel.writeString(this.appIconUrl);
        parcel.writeStringList(this.label);
        parcel.writeString(this.calcColor);
    }

    public NativeSiteConfigH5() {
    }

    public final String getAppIconUrl() {
        return this.appIconUrl;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getCalcColor() {
        return this.calcColor;
    }

    public final List<String> getLabel() {
        return this.label;
    }

    public final int getColor() {
        String str = this.calcColor;
        if (str != null && str.length() != 0) {
            try {
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.calcColor);
                WhiteBlackColorFilter whiteBlackColorFilter = WhiteBlackColorFilter.INSTANCE;
                Integer numValueOf = Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                whiteBlackColorFilter.getClass();
                return WhiteBlackColorFilter.LIZ(numValueOf);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.app97.nat29", "gcol", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return 0;
    }

    public final void setAppIconUrl(String str) {
        this.appIconUrl = str;
    }

    public final void setAppName(String str) {
        this.appName = str;
    }

    public final void setCalcColor(String str) {
        this.calcColor = str;
    }

    public final void setLabel(List<String> list) {
        this.label = list;
    }

    public NativeSiteConfigH5(Parcel parcel) {
        this.appName = parcel.readString();
        this.appIconUrl = parcel.readString();
        this.label = parcel.createStringArrayList();
        this.calcColor = parcel.readString();
    }
}
