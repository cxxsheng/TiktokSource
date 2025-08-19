package com.ss.android.ugc.aweme.im;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class WebcastSpInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<WebcastSpInfo> CREATOR = new C445510HSg(WebcastSpInfo.class);

    @SerializedName("sp_im_avatar_url")
    public UrlModel spAvatar;
    public transient String spAvatarStr;

    @SerializedName("sp_im_name")
    public String spName;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.spName);
        parcel.writeParcelable(this.spAvatar, i);
    }

    public WebcastSpInfo() {
    }

    public String getSpAvatarStr() {
        return this.spAvatarStr;
    }

    public String getSpName() {
        if (TextUtils.isEmpty(this.spName)) {
            return "";
        }
        return this.spName;
    }

    public boolean isValid() {
        if (this.spAvatar == null && TextUtils.isEmpty(this.spName)) {
            return false;
        }
        return true;
    }

    public UrlModel getSpAvatar() {
        if (this.spAvatar == null && !TextUtils.isEmpty(this.spAvatarStr)) {
            try {
                this.spAvatar = (UrlModel) new Gson().fromJson(this.spAvatarStr, UrlModel.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.web34", "gspav", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return this.spAvatar;
    }

    public void setSpAvatarStr(String str) {
        this.spAvatarStr = str;
    }

    public void setSpName(String str) {
        this.spName = str;
    }

    public WebcastSpInfo(Parcel parcel) {
        this.spName = parcel.readString();
        this.spAvatar = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }

    public void setSpAvatar(UrlModel urlModel) {
        this.spAvatar = urlModel;
        try {
            this.spAvatarStr = new Gson().toJson(urlModel);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.web34", "sespav", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
