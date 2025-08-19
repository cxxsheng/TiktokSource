package com.ss.android.ugc.aweme.sticker;

import X.C749880TMx;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sticker.CustomizedPropInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class CustomizedPropInfo implements Serializable, Parcelable {
    public static final C749880TMx CREATOR = new Parcelable.Creator<CustomizedPropInfo>() { // from class: X.0TMx
        @Override // android.os.Parcelable.Creator
        public final CustomizedPropInfo[] newArray(int i) {
            return new CustomizedPropInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CustomizedPropInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CustomizedPropInfo(parcel);
        }
    };
    public String businessExtra;
    public String customizedPropIconPath;
    public String customizedPropId;
    public String customizedPropPath;
    public String diyType;
    public String templatePropId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CustomizedPropInfo() {
    }

    public final String getBusinessExtra() {
        return this.businessExtra;
    }

    public final String getCustomizedPropIconPath() {
        return this.customizedPropIconPath;
    }

    public final String getCustomizedPropId() {
        return this.customizedPropId;
    }

    public final String getCustomizedPropPath() {
        return this.customizedPropPath;
    }

    public final String getDiyType() {
        return this.diyType;
    }

    public final String getTemplatePropId() {
        return this.templatePropId;
    }

    public final void setBusinessExtra(String str) {
        this.businessExtra = str;
    }

    public final void setCustomizedPropIconPath(String str) {
        this.customizedPropIconPath = str;
    }

    public final void setCustomizedPropId(String str) {
        this.customizedPropId = str;
    }

    public final void setCustomizedPropPath(String str) {
        this.customizedPropPath = str;
    }

    public final void setDiyType(String str) {
        this.diyType = str;
    }

    public final void setTemplatePropId(String str) {
        this.templatePropId = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomizedPropInfo(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.templatePropId = parcel.readString();
        this.customizedPropId = parcel.readString();
        this.customizedPropIconPath = parcel.readString();
        this.customizedPropPath = parcel.readString();
        this.diyType = parcel.readString();
        this.businessExtra = parcel.readString();
    }

    public final Object getBusinessExtra(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String str = this.businessExtra;
        Object objOpt = null;
        if (str != null) {
            try {
                objOpt = new JSONObject(str).opt(key);
                return objOpt;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.cus40", "gbusex", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return objOpt;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.templatePropId);
        parcel.writeString(this.customizedPropId);
        parcel.writeString(this.customizedPropIconPath);
        parcel.writeString(this.customizedPropPath);
        parcel.writeString(this.diyType);
        parcel.writeString(this.businessExtra);
    }
}
