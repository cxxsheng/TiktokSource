package com.bytedance.common.wschannel.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.wschannel.app.IWsApp;
import com.bytedance.common.wschannel.utils.Utils;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class SsWsApp implements IWsApp, Parcelable {
    public static final Parcelable.Creator<SsWsApp> CREATOR = new Parcelable.Creator<SsWsApp>() { // from class: com.bytedance.common.wschannel.model.SsWsApp.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SsWsApp[] newArray(int i) {
            return new SsWsApp[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SsWsApp createFromParcel(Parcel parcel) {
            return new SsWsApp(parcel);
        }
    };
    public String appKey;
    public int channelId;
    public String extra;
    public int fPid;
    public Map<String, String> headers;
    public int mAppId;
    public int mAppVersion;
    public String mDeviceId;
    public boolean mDisableFallbackWs;
    public String mInstallId;
    public int mMode;
    public boolean mNewPrivateProtocolEnabled;
    public int mPlatform;
    public String mPrivateProtocolUrl;
    public List<Integer> mServiceIdList;
    public List<String> urls;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.bytedance.common.wschannel.app.IWsApp
    public boolean disableFallbackWSEnabled() {
        return this.mDisableFallbackWs;
    }

    @Override // com.bytedance.common.wschannel.app.IWsApp
    public int getAppId() {
        return this.mAppId;
    }

    @Override // com.bytedance.common.wschannel.app.IWsApp
    public String getAppKey() {
        return this.appKey;
    }

    @Override // com.bytedance.common.wschannel.app.IWsApp
    public int getAppVersion() {
        return this.mAppVersion;
    }

    @Override // com.bytedance.common.wschannel.app.IWsApp
    public int getChannelId() {
        return this.channelId;
    }

    @Override // com.bytedance.common.wschannel.app.IWsApp
    public List<String> getConnectUrls() {
        return this.urls;
    }

    @Override // com.bytedance.common.wschannel.app.IWsApp
    public String getDeviceId() {
        return this.mDeviceId;
    }

    @Override // com.bytedance.common.wschannel.app.IWsApp
    public String getExtra() {
        return this.extra;
    }

    @Override // com.bytedance.common.wschannel.app.IWsApp
    public int getFPID() {
        return this.fPid;
    }

    @Override // com.bytedance.common.wschannel.app.IWsApp
    public Map<String, String> getHeaders() {
        return this.headers;
    }

    @Override // com.bytedance.common.wschannel.app.IWsApp
    public String getInstallId() {
        return this.mInstallId;
    }

    @Override // com.bytedance.common.wschannel.app.IWsApp
    public int getPlatform() {
        return this.mPlatform;
    }

    @Override // com.bytedance.common.wschannel.app.IWsApp
    public String getPrivateProtocolUrl() {
        return this.mPrivateProtocolUrl;
    }

    @Override // com.bytedance.common.wschannel.app.IWsApp
    public List<Integer> getServiceIdList() {
        return this.mServiceIdList;
    }

    @Override // com.bytedance.common.wschannel.app.IWsApp
    public int getTransportMode() {
        return this.mMode;
    }

    @Override // com.bytedance.common.wschannel.app.IWsApp
    public boolean newPrivateProtocolEnabled() {
        return this.mNewPrivateProtocolEnabled;
    }

    public SsWsApp() {
        this.headers = new HashMap();
        this.urls = new ArrayList();
        this.mServiceIdList = new ArrayList();
    }

    /* loaded from: classes44.dex */
    public static class SsWsAppBuilder {
        public int channelId;
        public Map<String, String> headers;
        public int mAppId;
        public String mAppKey;
        public int mAppVersion;
        public String mDeviceId;
        public boolean mDisableFallbackWS;
        public String mExtra;
        public int mFpid;
        public String mInstallId;
        public int mMode;
        public boolean mNewPrivateProtocolEnabled;
        public int mPlatform;
        public String mPrivateProtocolUrl;
        public List<Integer> mServiceIdList = new ArrayList();
        public List<String> urls;

        public SsWsApp build() {
            return new SsWsApp(this.channelId, this.mAppId, this.mDeviceId, this.mInstallId, this.urls, this.mAppVersion, this.mPlatform, this.mFpid, this.mAppKey, this.mExtra, this.mNewPrivateProtocolEnabled, this.mServiceIdList, this.mPrivateProtocolUrl, this.mMode, this.mDisableFallbackWS, this);
        }

        public SsWsAppBuilder disableFallbackWS(boolean z) {
            this.mDisableFallbackWS = z;
            return this;
        }

        public SsWsAppBuilder enableNewPrivateProtocol(boolean z) {
            this.mNewPrivateProtocolEnabled = z;
            return this;
        }

        public SsWsAppBuilder setAppId(int i) {
            this.mAppId = i;
            return this;
        }

        public SsWsAppBuilder setAppKey(String str) {
            this.mAppKey = str;
            return this;
        }

        public SsWsAppBuilder setAppVersion(int i) {
            this.mAppVersion = i;
            return this;
        }

        public SsWsAppBuilder setChannelId(int i) {
            this.channelId = i;
            return this;
        }

        public SsWsAppBuilder setConnectUrls(List<String> list) {
            this.urls = list;
            return this;
        }

        public SsWsAppBuilder setDeviceId(String str) {
            this.mDeviceId = str;
            return this;
        }

        public SsWsAppBuilder setExtra(String str) {
            this.mExtra = str;
            return this;
        }

        public SsWsAppBuilder setFPID(int i) {
            this.mFpid = i;
            return this;
        }

        public SsWsAppBuilder setHeaders(Map<String, String> map) {
            this.headers = map;
            return this;
        }

        public SsWsAppBuilder setInstallId(String str) {
            this.mInstallId = str;
            return this;
        }

        public SsWsAppBuilder setPlatform(int i) {
            this.mPlatform = i;
            return this;
        }

        public SsWsAppBuilder setPrivateProtocolUrl(String str) {
            this.mPrivateProtocolUrl = str;
            return this;
        }

        public SsWsAppBuilder setServiceIdList(List<Integer> list) {
            this.mServiceIdList = list;
            return this;
        }

        public SsWsAppBuilder setTransportMode(int i) {
            this.mMode = i;
            return this;
        }

        public SsWsApp buildFromJson(JSONObject jSONObject) {
            SsWsApp ssWsApp = new SsWsApp();
            ssWsApp.parseFromJson(jSONObject);
            return ssWsApp;
        }
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5 = this.headers.hashCode() * 31;
        List<String> list = this.urls;
        int iHashCode6 = 0;
        if (list != null) {
            iHashCode = list.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = (((iHashCode5 + iHashCode) * 31) + this.channelId) * 31;
        String str = this.extra;
        if (str != null) {
            iHashCode2 = str.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (((i + iHashCode2) * 31) + this.mAppId) * 31;
        String str2 = this.mDeviceId;
        if (str2 != null) {
            iHashCode3 = str2.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        String str3 = this.mInstallId;
        if (str3 != null) {
            iHashCode4 = str3.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i4 = (((((((i3 + iHashCode4) * 31) + this.mAppVersion) * 31) + this.mPlatform) * 31) + this.fPid) * 31;
        String str4 = this.appKey;
        if (str4 != null) {
            iHashCode6 = str4.hashCode();
        }
        return i4 + iHashCode6;
    }

    @Override // com.bytedance.common.wschannel.app.IWsApp
    public JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("channel_id", this.channelId);
        jSONObject.put(Constants.APP_ID, this.mAppId);
        jSONObject.put("device_id", this.mDeviceId);
        jSONObject.put("install_id", this.mInstallId);
        JSONArray jSONArray = new JSONArray();
        List<String> list = this.urls;
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
        }
        jSONObject.put("headers", Utils.mapToJson(this.headers));
        jSONObject.put("urls", jSONArray);
        jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, this.mAppVersion);
        jSONObject.put("platform", this.mPlatform);
        jSONObject.put("fpid", this.fPid);
        jSONObject.put("app_kay", this.appKey);
        jSONObject.put(MiPushMessage.KEY_EXTRA, this.extra);
        jSONObject.put("private_protocol_enable", this.mNewPrivateProtocolEnabled);
        JSONArray jSONArray2 = new JSONArray();
        List<Integer> list2 = this.mServiceIdList;
        if (list2 != null) {
            Iterator<Integer> it2 = list2.iterator();
            while (it2.hasNext()) {
                jSONArray2.put(it2.next());
            }
        }
        jSONObject.put("service_id_list", jSONArray2);
        jSONObject.put("private_protocol_url", this.mPrivateProtocolUrl);
        jSONObject.put("transport_mode", this.mMode);
        jSONObject.put("disable_fallback_websocket", this.mDisableFallbackWs);
        return jSONObject;
    }

    public SsWsApp(Parcel parcel) {
        boolean z;
        this.headers = new HashMap();
        this.urls = new ArrayList();
        this.mServiceIdList = new ArrayList();
        int i = parcel.readInt();
        this.headers = new HashMap(i);
        for (int i2 = 0; i2 < i; i2++) {
            this.headers.put(parcel.readString(), parcel.readString());
        }
        this.urls = parcel.createStringArrayList();
        this.channelId = parcel.readInt();
        this.extra = parcel.readString();
        this.mAppId = parcel.readInt();
        this.mDeviceId = parcel.readString();
        this.mInstallId = parcel.readString();
        this.mAppVersion = parcel.readInt();
        this.mPlatform = parcel.readInt();
        this.fPid = parcel.readInt();
        this.appKey = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.mNewPrivateProtocolEnabled = z;
        int i3 = parcel.readInt();
        for (int i4 = 0; i4 < i3; i4++) {
            this.mServiceIdList.add(Integer.valueOf(parcel.readInt()));
        }
        this.mPrivateProtocolUrl = parcel.readString();
        this.mMode = parcel.readInt();
        this.mDisableFallbackWs = parcel.readByte() != 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SsWsApp ssWsApp = (SsWsApp) obj;
        if (this.channelId != ssWsApp.channelId || this.mAppId != ssWsApp.mAppId || this.mAppVersion != ssWsApp.mAppVersion || this.mPlatform != ssWsApp.mPlatform || this.fPid != ssWsApp.fPid || !this.headers.equals(ssWsApp.headers)) {
            return false;
        }
        List<String> list = this.urls;
        if (list != null) {
            if (!list.equals(ssWsApp.urls)) {
                return false;
            }
        } else if (ssWsApp.urls != null) {
            return false;
        }
        String str = this.extra;
        if (str != null) {
            if (!str.equals(ssWsApp.extra)) {
                return false;
            }
        } else if (ssWsApp.extra != null) {
            return false;
        }
        String str2 = this.mDeviceId;
        if (str2 != null) {
            if (!str2.equals(ssWsApp.mDeviceId)) {
                return false;
            }
        } else if (ssWsApp.mDeviceId != null) {
            return false;
        }
        String str3 = this.mInstallId;
        if (str3 != null) {
            if (!str3.equals(ssWsApp.mInstallId)) {
                return false;
            }
        } else if (ssWsApp.mInstallId != null) {
            return false;
        }
        String str4 = this.appKey;
        String str5 = ssWsApp.appKey;
        if (str4 != null) {
            return str4.equals(str5);
        }
        if (str5 == null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.common.wschannel.app.IWsApp
    public void parseFromJson(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.channelId = jSONObject.optInt("channel_id");
        this.mAppId = jSONObject.optInt(Constants.APP_ID);
        this.mDeviceId = jSONObject.optString("device_id");
        this.mInstallId = jSONObject.optString("install_id");
        this.mAppVersion = jSONObject.optInt(Constants.EXTRA_KEY_APP_VERSION);
        this.mPlatform = jSONObject.optInt("platform");
        this.fPid = jSONObject.optInt("fpid");
        this.appKey = jSONObject.optString("app_kay");
        this.extra = jSONObject.optString(MiPushMessage.KEY_EXTRA);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("urls");
        this.urls.clear();
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                this.urls.add(jSONArrayOptJSONArray.optString(i));
            }
        }
        this.mNewPrivateProtocolEnabled = jSONObject.optBoolean("private_protocol_enable");
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("service_id_list");
        this.mServiceIdList.clear();
        if (jSONArrayOptJSONArray2 != null) {
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                this.mServiceIdList.add(Integer.valueOf(jSONArrayOptJSONArray2.optInt(i2)));
            }
        }
        this.mPrivateProtocolUrl = jSONObject.optString("private_protocol_url");
        this.mMode = jSONObject.optInt("transport_mode");
        this.mDisableFallbackWs = jSONObject.optBoolean("disable_fallback_websocket");
        this.headers.clear();
        this.headers.putAll(Utils.jsonToMap(jSONObject.optJSONObject("headers")));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.headers.size());
        for (Map.Entry<String, String> entry : this.headers.entrySet()) {
            parcel.writeString(entry.getKey());
            parcel.writeString(entry.getValue());
        }
        parcel.writeStringList(this.urls);
        parcel.writeInt(this.channelId);
        parcel.writeString(this.extra);
        parcel.writeInt(this.mAppId);
        parcel.writeString(this.mDeviceId);
        parcel.writeString(this.mInstallId);
        parcel.writeInt(this.mAppVersion);
        parcel.writeInt(this.mPlatform);
        parcel.writeInt(this.fPid);
        parcel.writeString(this.appKey);
        parcel.writeByte(this.mNewPrivateProtocolEnabled ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.mServiceIdList.size());
        Iterator<Integer> it = this.mServiceIdList.iterator();
        while (it.hasNext()) {
            parcel.writeInt(it.next().intValue());
        }
        parcel.writeString(this.mPrivateProtocolUrl);
        parcel.writeInt(this.mMode);
        parcel.writeByte(this.mDisableFallbackWs ? (byte) 1 : (byte) 0);
    }

    public SsWsApp(int i, int i2, String str, String str2, List<String> list, int i3, int i4, int i5, String str3, String str4, boolean z, List<Integer> list2, String str5, int i6, boolean z2, SsWsAppBuilder ssWsAppBuilder) {
        this.headers = new HashMap();
        this.urls = new ArrayList();
        this.mServiceIdList = new ArrayList();
        this.mAppId = i2;
        this.channelId = i;
        this.mDeviceId = str;
        this.mInstallId = str2;
        if (list != null) {
            this.urls.addAll(list);
        }
        this.mAppVersion = i3;
        this.mPlatform = i4;
        this.fPid = i5;
        this.appKey = str3;
        this.extra = str4;
        Map<String, String> map = ssWsAppBuilder.headers;
        if (map != null) {
            this.headers.putAll(map);
        }
        this.mNewPrivateProtocolEnabled = z;
        this.mServiceIdList = list2;
        this.mPrivateProtocolUrl = str5;
        this.mMode = i6;
        this.mDisableFallbackWs = z2;
    }
}
