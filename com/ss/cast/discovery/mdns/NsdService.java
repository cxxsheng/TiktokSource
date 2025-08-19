package com.ss.cast.discovery.mdns;

import android.net.nsd.NsdServiceInfo;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.cast.common.StringUtil;
import com.byted.cast.common.config.Config;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.net.InetAddress;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes41.dex */
public class NsdService implements Parcelable {
    public static final Parcelable.Creator<NsdService> CREATOR = new Parcelable.Creator<NsdService>() { // from class: com.ss.cast.discovery.mdns.NsdService.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NsdService[] newArray(int i) {
            return new NsdService[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NsdService createFromParcel(Parcel parcel) {
            return new NsdService(parcel);
        }
    };
    public final String domain;
    public int errorCode;
    public final InetAddress host;
    public final String hostIp;
    public String hostName;
    public Map<String, byte[]> mTxtRecord;
    public final String name;
    public final int port;
    public final String type;

    /* renamed from: com_ss_cast_discovery_mdns_NsdService_-1549955434_java_net_InetAddress_getHostAddress, reason: not valid java name */
    public static String m1028xd4519253(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1549955434);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String hostAddress = inetAddress.getHostAddress();
        heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
        return hostAddress;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Map<String, byte[]> getAttributes() {
        return this.mTxtRecord;
    }

    public String getDomain() {
        return this.domain;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public InetAddress getHost() {
        return this.host;
    }

    public String getHostIp() {
        return this.hostIp;
    }

    public String getName() {
        return this.name;
    }

    public int getPort() {
        return this.port;
    }

    public String getType() {
        return this.type;
    }

    public String getHostName() {
        String hostName;
        if (this.hostName == null) {
            InetAddress inetAddress = this.host;
            if (inetAddress == null) {
                hostName = "";
            } else {
                hostName = inetAddress.getHostName();
            }
            this.hostName = hostName;
        }
        return this.hostName;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        String str = this.name;
        int iHashCode4 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.type;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str3 = this.hostIp;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        String str4 = this.hostName;
        if (str4 != null) {
            iHashCode4 = str4.hashCode();
        }
        return ((i3 + iHashCode4) * 31) + this.port;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("name='");
        sb.append(this.name);
        sb.append('\'');
        sb.append(", type='");
        sb.append(this.type);
        sb.append('\'');
        sb.append(", domain='");
        sb.append(this.domain);
        sb.append('\'');
        sb.append(", hostIp='");
        sb.append(this.hostIp);
        sb.append('\'');
        sb.append(", hostName='");
        sb.append(this.hostName);
        sb.append('\'');
        sb.append(", port='");
        sb.append(this.port);
        sb.append('\'');
        sb.append(", errorCode='");
        sb.append(this.errorCode);
        sb.append('\'');
        sb.append(", mTxtRecord:");
        sb.append(txtRecordToString());
        return StringBuilderCache.release(sb);
    }

    private String txtRecordToString() {
        Map<String, byte[]> map = this.mTxtRecord;
        if (map != null && !map.isEmpty()) {
            StringBuffer stringBuffer = new StringBuffer("{");
            for (Map.Entry<String, byte[]> entry : this.mTxtRecord.entrySet()) {
                try {
                    byte[] value = entry.getValue();
                    if (value != null && value.length > 0) {
                        String key = entry.getKey();
                        String str = new String(value);
                        if (TextUtils.equals("ip", key)) {
                            if (!TextUtils.equals("overseasPlug", "internal") && !TextUtils.equals("overseas", "internal")) {
                                str = StringUtil.base64(str);
                            } else {
                                str = "xxx.xxx.xxx.xxx";
                            }
                        }
                        stringBuffer.append(key);
                        stringBuffer.append(Constants.COLON_SEPARATOR);
                        stringBuffer.append(str);
                        stringBuffer.append(";");
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.cas.dis.md.NsdService", "txtRecordToString", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
            stringBuffer.append("}");
            return stringBuffer.toString();
        }
        return "";
    }

    public void setErrorCode(int i) {
        this.errorCode = i;
    }

    public NsdService(Parcel parcel) {
        this.name = parcel.readString();
        this.type = parcel.readString();
        this.domain = parcel.readString();
        this.hostIp = parcel.readString();
        this.hostName = parcel.readString();
        this.port = parcel.readInt();
        this.host = (InetAddress) parcel.readSerializable();
    }

    private Map<String, byte[]> convertTxtRecord(Map<String, String> map) {
        HashMap map2 = new HashMap();
        if (map == null) {
            return map2;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            map2.put(entry.getKey(), entry.getValue().getBytes());
        }
        return map2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NsdService nsdService = (NsdService) obj;
        if (this.port != nsdService.port) {
            return false;
        }
        String str = this.name;
        if (str != null) {
            if (!str.equals(nsdService.name)) {
                return false;
            }
        } else if (nsdService.name != null) {
            return false;
        }
        String str2 = this.type;
        if (str2 != null) {
            if (!str2.equals(nsdService.type)) {
                return false;
            }
        } else if (nsdService.type != null) {
            return false;
        }
        String str3 = this.hostIp;
        if (str3 != null) {
            if (!str3.equals(nsdService.hostIp)) {
                return false;
            }
        } else if (nsdService.hostIp != null) {
            return false;
        }
        String str4 = this.hostName;
        String str5 = nsdService.hostName;
        if (str4 != null) {
            return str4.equals(str5);
        }
        if (str5 == null) {
            return true;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.name);
        parcel.writeString(this.type);
        parcel.writeString(this.hostIp);
        parcel.writeString(this.hostName);
        parcel.writeInt(this.port);
        parcel.writeSerializable(this.host);
    }

    public NsdService(NsdServiceInfo nsdServiceInfo, Config config) {
        this.name = nsdServiceInfo.getServiceName();
        this.type = nsdServiceInfo.getServiceType();
        this.domain = null;
        if (nsdServiceInfo.getHost() != null) {
            if (config.getHostAddressAdapter() != null) {
                this.hostIp = config.getHostAddressAdapter().getHostAddress(nsdServiceInfo.getHost());
            } else {
                this.hostIp = m1028xd4519253(nsdServiceInfo.getHost());
            }
        } else {
            this.hostIp = null;
        }
        this.port = nsdServiceInfo.getPort();
        this.host = nsdServiceInfo.getHost();
        this.mTxtRecord = nsdServiceInfo.getAttributes();
    }

    public NsdService(String str, String str2, String str3) {
        this(str, str2, str3, -1, null);
    }

    public NsdService(String str, String str2, String str3, int i, Map<String, String> map) {
        this.name = str;
        this.type = str2;
        this.domain = str3;
        this.port = i;
        this.mTxtRecord = convertTxtRecord(map);
        this.hostIp = null;
        this.hostName = null;
        this.host = null;
    }

    public NsdService(String str, String str2, String str3, String str4, int i, InetAddress inetAddress) {
        this.name = str;
        this.type = str2;
        this.hostIp = str3;
        this.hostName = str4;
        this.port = i;
        this.host = inetAddress;
    }

    public NsdService(String str, String str2, String str3, String str4, int i, InetAddress inetAddress, Map<String, String> map) {
        this.name = str;
        this.type = str2;
        this.domain = str3;
        this.hostIp = str4;
        this.port = i;
        this.host = inetAddress;
        this.mTxtRecord = convertTxtRecord(map);
    }

    public NsdService(String str, String str2, String str3, String str4, String str5, int i, InetAddress inetAddress, Map<String, byte[]> map) {
        this.name = str;
        this.type = str2.replace(".local.", "");
        this.domain = str3;
        this.hostIp = str4;
        this.hostName = str5;
        this.port = i;
        this.host = inetAddress;
        this.mTxtRecord = map;
    }
}
