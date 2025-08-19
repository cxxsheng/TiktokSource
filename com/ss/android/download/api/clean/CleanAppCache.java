package com.ss.android.download.api.clean;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.utils.ToolUtils;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class CleanAppCache extends BaseCleanGroup {
    public static final Parcelable.Creator<CleanAppCache> CREATOR = new Parcelable.Creator<CleanAppCache>() { // from class: com.ss.android.download.api.clean.CleanAppCache.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CleanAppCache[] newArray(int i) {
            return new CleanAppCache[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CleanAppCache createFromParcel(Parcel parcel) {
            return new CleanAppCache(parcel);
        }
    };
    public String packageName;

    @Override // com.ss.android.download.api.clean.BaseCleanGroup, com.ss.android.download.api.clean.CleanFolder, com.ss.android.download.api.clean.CleanFile, com.ss.android.download.api.clean.BaseCleanItem, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.ss.android.download.api.clean.CleanFolder, com.ss.android.download.api.clean.CleanFile
    public String getClassifyType() {
        return "clean_app_cache";
    }

    public CleanAppCache() {
    }

    public String getPackageName() {
        return this.packageName;
    }

    @Override // com.ss.android.download.api.clean.BaseCleanGroup, com.ss.android.download.api.clean.CleanFolder, com.ss.android.download.api.clean.CleanFile, com.ss.android.download.api.clean.BaseCleanItem, com.ss.android.download.api.clean.IJsonable
    public JSONObject toJson() throws JSONException {
        JSONObject json = super.toJson();
        try {
            json.putOpt(Constants.PACKAGE_NAME, this.packageName);
            return json;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.do.api.cle.CleanAppCache", "tj", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return json;
        }
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public Drawable getIcon(Context context) {
        return ToolUtils.getIconByPackageName(context, this.packageName);
    }

    public CleanAppCache(Parcel parcel) {
        this.packageName = parcel.readString();
    }

    @Override // com.ss.android.download.api.clean.BaseCleanGroup, com.ss.android.download.api.clean.CleanFolder, com.ss.android.download.api.clean.CleanFile, com.ss.android.download.api.clean.BaseCleanItem, com.ss.android.download.api.clean.IJsonable
    public void parse(JSONObject jSONObject) {
        super.parse(jSONObject);
        this.packageName = jSONObject.optString(Constants.PACKAGE_NAME);
    }

    public String getName(Context context) {
        String nameByPackageName = ToolUtils.getNameByPackageName(context, this.packageName);
        if (!TextUtils.isEmpty(nameByPackageName)) {
            return nameByPackageName;
        }
        return super.getName();
    }

    @Override // com.ss.android.download.api.clean.BaseCleanGroup, com.ss.android.download.api.clean.CleanFolder, com.ss.android.download.api.clean.CleanFile, com.ss.android.download.api.clean.BaseCleanItem, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.packageName);
    }
}
