package com.ss.android.download.api.clean;

import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class CleanType extends BaseCleanGroup {
    public static final Parcelable.Creator<CleanType> CREATOR = new Parcelable.Creator<CleanType>() { // from class: com.ss.android.download.api.clean.CleanType.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CleanType[] newArray(int i) {
            return new CleanType[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CleanType createFromParcel(Parcel parcel) {
            return new CleanType(parcel);
        }
    };
    public Map<String, CleanAppCache> appCacheItems;
    public int type;

    public Map<String, CleanAppCache> getAppCacheItems() {
        return this.appCacheItems;
    }

    public int getType() {
        return this.type;
    }

    public CleanType() {
        this.appCacheItems = new HashMap();
    }

    @Override // com.ss.android.download.api.clean.CleanFolder, com.ss.android.download.api.clean.BaseCleanItem
    public String getName() {
        int i = this.type;
        if (i != -5) {
            if (i != -4) {
                if (i != -3) {
                    if (i != -2) {
                        if (i != -1) {
                            return "";
                        }
                        return "无用的安装包";
                    }
                    return "广告垃圾";
                }
                return "应用缓存垃圾";
            }
            return "卸载残留垃圾";
        }
        return "系统盘垃圾";
    }

    @Override // com.ss.android.download.api.clean.BaseCleanGroup, com.ss.android.download.api.clean.CleanFolder, com.ss.android.download.api.clean.CleanFile, com.ss.android.download.api.clean.BaseCleanItem, com.ss.android.download.api.clean.IJsonable
    public JSONObject toJson() throws JSONException {
        JSONObject json = super.toJson();
        try {
            json.putOpt("type", Integer.valueOf(this.type));
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, CleanAppCache> entry : this.appCacheItems.entrySet()) {
                try {
                    jSONObject.putOpt(entry.getKey(), entry.getValue().toJson());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.do.api.cle.CleanType", "tj", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            json.putOpt("app_cache_list", jSONObject);
            return json;
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.do.api.cle.CleanType", "tj", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return json;
        }
    }

    public void setType(int i) {
        this.type = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CleanType(Parcel parcel) {
        super(parcel);
        this.appCacheItems = new HashMap();
        this.type = parcel.readInt();
        int i = parcel.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            this.appCacheItems.put(parcel.readString(), parcel.readParcelable(CleanAppCache.class.getClassLoader()));
        }
    }

    @Override // com.ss.android.download.api.clean.BaseCleanGroup, com.ss.android.download.api.clean.CleanFolder, com.ss.android.download.api.clean.CleanFile, com.ss.android.download.api.clean.BaseCleanItem, com.ss.android.download.api.clean.IJsonable
    public void parse(JSONObject jSONObject) {
        super.parse(jSONObject);
        this.type = jSONObject.optInt("type");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("app_cache_list");
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(next);
                CleanAppCache cleanAppCache = new CleanAppCache();
                cleanAppCache.parse(jSONObjectOptJSONObject2);
                this.appCacheItems.put(next, cleanAppCache);
            }
        }
    }

    @Override // com.ss.android.download.api.clean.BaseCleanGroup, com.ss.android.download.api.clean.CleanFolder, com.ss.android.download.api.clean.CleanFile, com.ss.android.download.api.clean.BaseCleanItem, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.type);
        parcel.writeInt(this.appCacheItems.size());
        for (Map.Entry<String, CleanAppCache> entry : this.appCacheItems.entrySet()) {
            try {
                String key = entry.getKey();
                CleanAppCache value = entry.getValue();
                parcel.writeString(key);
                parcel.writeParcelable(value, 0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.do.api.cle.CleanType", "writeToParcel", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
