package com.bytedance.common.wschannel;

import O.O;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.wschannel.server.FrontierMessageManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes44.dex */
public class ChannelInfo {
    public int aid;
    public String appKey;
    public final int channelId;
    public String deviceId;
    public boolean disableFallbackWs;
    public Map<String, String> extra;
    public int fpid;
    public Map<String, String> headers;
    public String installId;
    public boolean privateProtocolEnabled;
    public String privateProtocolUrl;
    public List<Integer> serviceIdList;
    public TransportMode transportMode;
    public int updateVersionCode;
    public List<String> urls;

    /* loaded from: classes35.dex */
    public static class Builder {
        public int aid;
        public int appVersion;
        public String appkey;
        public final int channelId;
        public String deviceId;
        public boolean disableFallbackWS;
        public int fpid;
        public String installId;
        public boolean privateProtocolEnabled;
        public String privateProtocolUrl;
        public Map<String, String> extra = new HashMap();
        public Map<String, String> headers = new HashMap();
        public List<String> urls = new ArrayList();
        public List<Integer> serviceIdList = new ArrayList();
        public TransportMode transportMode = TransportMode.TUDP;

        public ChannelInfo builder() {
            return new ChannelInfo(this.fpid, this.aid, this.appVersion, this.appkey, this.channelId, this.deviceId, this.installId, this.urls, this.extra, this.privateProtocolEnabled, this.serviceIdList, this.privateProtocolUrl, this.transportMode, this.disableFallbackWS, this);
        }

        public Builder disableFallbackWebSocket(boolean z) {
            this.disableFallbackWS = z;
            return this;
        }

        public Builder enablePrivateProtocol(boolean z) {
            this.privateProtocolEnabled = z;
            return this;
        }

        public Builder setAid(int i) {
            this.aid = i;
            return this;
        }

        public Builder setAppKey(String str) {
            this.appkey = str;
            return this;
        }

        public Builder setAppVersion(int i) {
            this.appVersion = i;
            return this;
        }

        public Builder setDeviceId(String str) {
            this.deviceId = str;
            return this;
        }

        public Builder setFPID(int i) {
            this.fpid = i;
            return this;
        }

        public Builder setInstallId(String str) {
            this.installId = str;
            return this;
        }

        public Builder transportModeForPrivateProtocol(TransportMode transportMode) {
            this.transportMode = transportMode;
            return this;
        }

        public static Builder create(int i) {
            return new Builder(i);
        }

        public Builder extras(Map<String, String> map) {
            if (map != null) {
                this.extra.putAll(map);
            }
            return this;
        }

        public Builder headers(Map<String, String> map) {
            if (map != null) {
                this.headers.putAll(map);
            }
            return this;
        }

        public Builder uniqueServiceIdList(List<Integer> list) {
            if (list != null) {
                this.serviceIdList.addAll(list);
            }
            return this;
        }

        public Builder urls(List<String> list) {
            if (list != null) {
                this.urls.addAll(list);
            }
            return this;
        }

        public Builder(int i) {
            this.channelId = i;
        }

        public Builder urlForPrivateProtocol(String str) {
            try {
                if (str.startsWith("wss:")) {
                    str = O.C("https:", str.substring(4));
                } else if (str.startsWith("ws:")) {
                    str = O.C("http:", str.substring(3));
                }
                new URI(str);
                this.privateProtocolUrl = str;
                return this;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ChannelInfo$Builder", "urlForPrivateProtocol", "java/lang/Throwable", ProfileManager.VERSION);
                this.privateProtocolUrl = null;
                return this;
            }
        }

        public Builder extra(String str, String str2) {
            if (!StringUtils.isEmpty(str)) {
                this.extra.put(str, str2);
            }
            return this;
        }

        public Builder header(String str, String str2) {
            if (!StringUtils.isEmpty(str)) {
                this.headers.put(str, str2);
            }
            return this;
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChannelInfo{channelId = ");
        sb.append(this.channelId);
        sb.append(", deviceId = ");
        sb.append(this.deviceId);
        sb.append(", installId = ");
        sb.append(this.installId);
        sb.append(", fpid = ");
        sb.append(this.fpid);
        sb.append(", aid = ");
        sb.append(this.aid);
        sb.append(", updateVersionCode = ");
        sb.append(this.updateVersionCode);
        sb.append(", appKey = ");
        sb.append(this.appKey);
        sb.append(", header = ");
        sb.append(this.headers);
        sb.append(", extra = ");
        sb.append(this.extra);
        sb.append(", urls = ");
        sb.append(this.urls);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public ChannelInfo(ChannelInfo channelInfo) {
        this.extra = new HashMap();
        this.headers = new HashMap();
        this.urls = new ArrayList();
        this.serviceIdList = new ArrayList();
        this.channelId = channelInfo.channelId;
        this.deviceId = channelInfo.deviceId;
        this.installId = channelInfo.installId;
        List<String> list = channelInfo.urls;
        if (list != null) {
            this.urls.addAll(list);
        }
        Map<String, String> map = channelInfo.extra;
        if (map != null) {
            this.extra.putAll(map);
        }
        Map<String, String> map2 = channelInfo.headers;
        if (map2 != null) {
            this.headers.putAll(map2);
        }
        this.fpid = channelInfo.fpid;
        this.aid = channelInfo.aid;
        this.appKey = channelInfo.appKey;
        this.updateVersionCode = channelInfo.updateVersionCode;
        this.privateProtocolEnabled = channelInfo.privateProtocolEnabled;
        this.transportMode = channelInfo.transportMode;
        this.privateProtocolUrl = channelInfo.privateProtocolUrl;
        List<Integer> list2 = channelInfo.serviceIdList;
        if (list2 != null) {
            this.serviceIdList.addAll(list2);
        }
        this.disableFallbackWs = channelInfo.disableFallbackWs;
    }

    public ChannelInfo(int i, int i2, int i3, String str, int i4, String str2, String str3, List<String> list, Map<String, String> map, boolean z, List<Integer> list2, String str4, TransportMode transportMode, boolean z2, Builder builder) {
        this.extra = new HashMap();
        this.headers = new HashMap();
        this.urls = new ArrayList();
        this.serviceIdList = new ArrayList();
        this.channelId = i4;
        this.deviceId = str2;
        this.installId = str3;
        this.updateVersionCode = i3;
        if (list != null) {
            this.urls.addAll(list);
        }
        if (map != null) {
            this.extra.putAll(map);
        }
        Map<String, String> map2 = builder.headers;
        if (map2 != null) {
            this.headers.putAll(map2);
        }
        if (FrontierMessageManager.isQos2Enabled()) {
            this.headers.put("x-support-qos2", ProfileManager.VERSION);
        }
        this.fpid = i;
        this.aid = i2;
        this.appKey = str;
        this.serviceIdList = list2;
        this.privateProtocolEnabled = z;
        this.privateProtocolUrl = str4;
        this.transportMode = transportMode;
        if (TextUtils.isEmpty(str4)) {
            this.privateProtocolEnabled = false;
        }
        this.disableFallbackWs = z2;
    }
}
