package com.ttnet.org.chromium.net.impl;

import android.text.TextUtils;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes48.dex */
public class CronetFrontierClient {
    public static final String TAG = "CronetFrontierClient";
    public int mAppId;
    public String mAppKey;
    public String mAppVersion;
    public IConnectionCallback mCallback;
    public String mDeviceId;
    public String mEnv;
    public int mFpid;
    public long mFrontierClientAdapter;
    public final Object mFrontierClientAdapterLock;
    public Map<String, String> mHeaders;
    public String mHost;
    public TransportMode mMode;
    public String mPath;
    public int mPingInterval;
    public int mPort;
    public boolean mProxy;
    public String mQuery;
    public Map<Integer, TTServiceInfo> mServiceInfoMap;
    public AtomicInteger mState;
    public int mTimeout;
    public List<Integer> mUniqueServiceIdList;

    public interface IConnectionCallback {
        void onConnectionError(int i, String str, String str2);

        void onConnectionStateChanged(int i, String str);

        void onTrafficChanged(String str, long j, long j2, boolean z);
    }

    /* loaded from: classes37.dex */
    public interface IServiceMessageReceiver {
        void onError(int i, int i2, String str);

        void onReceivedAck(int i, long j, String str, Boolean bool);

        void onReceivedMessage(int i, Map<String, String> map, byte[] bArr);

        void onServiceReady(int i, String str);
    }

    public interface Natives {
        void addHeader(long j, CronetFrontierClient cronetFrontierClient, String str, String str2);

        void addServiceId(long j, CronetFrontierClient cronetFrontierClient, int i);

        void configParams(long j, CronetFrontierClient cronetFrontierClient, int i, int i2, String str, int i3, String str2, String str3, String str4, String str5, int i4, int i5, int i6, boolean z, String str6, String str7);

        long createFrontierClientAdapter(CronetFrontierClient cronetFrontierClient);

        void destroy(long j, CronetFrontierClient cronetFrontierClient);

        boolean isServiceReady(long j, CronetFrontierClient cronetFrontierClient, int i);

        void registerService(long j, CronetFrontierClient cronetFrontierClient, String[] strArr, ByteBuffer byteBuffer, int i, int i2, boolean z);

        void reportAppStateChange(long j, CronetFrontierClient cronetFrontierClient, boolean z);

        void sendMessage(long j, CronetFrontierClient cronetFrontierClient, int i, String[] strArr, ByteBuffer byteBuffer);

        void unregisterService(long j, CronetFrontierClient cronetFrontierClient, int i);
    }

    public void setMaxPacketSize(int i, int i2) {
    }

    public void setMsgCursor(int i, int i2) {
    }

    public enum TransportMode {
        UNKNOWN(-1),
        QUIC(0),
        TLS(1),
        HTTP2(2),
        SPDY(3);

        public final int mode;

        public int getValue() {
            return this.mode;
        }

        TransportMode(int i) {
            this.mode = i;
        }
    }

    public static final class Builder {
        public int appId;
        public String appKey;
        public String appVersion;
        public IConnectionCallback callback;
        public String deviceId;
        public String env;
        public int fpid;
        public Map<String, String> headers;
        public String host;
        public TransportMode mode = TransportMode.UNKNOWN;
        public String path;
        public int pingInterval;
        public int port;
        public boolean proxy;
        public String query;
        public int timeout;
        public List<Integer> uniqueServiceIdList;

        public CronetFrontierClient build() {
            return new CronetFrontierClient(this);
        }

        public Builder callback(IConnectionCallback iConnectionCallback) {
            this.callback = iConnectionCallback;
            return this;
        }

        public Builder env(String str) {
            this.env = str;
            return this;
        }

        public Builder headers(Map<String, String> map) {
            this.headers = map;
            return this;
        }

        public Builder path(String str) {
            this.path = str;
            return this;
        }

        public Builder pingInterval(int i) {
            this.pingInterval = i;
            return this;
        }

        public Builder proxy(boolean z) {
            this.proxy = z;
            return this;
        }

        public Builder query(String str) {
            this.query = str;
            return this;
        }

        public Builder timeout(int i) {
            this.timeout = i;
            return this;
        }

        public Builder transportMode(TransportMode transportMode) {
            this.mode = transportMode;
            return this;
        }

        public Builder uniqueServiceIdList(List<Integer> list) {
            this.uniqueServiceIdList = list;
            return this;
        }

        public static Builder create(int i, int i2, String str, int i3, String str2, String str3, String str4) {
            return new Builder(i, i2, str, i3, str2, str3, str4);
        }

        public Builder(int i, int i2, String str, int i3, String str2, String str3, String str4) {
            if (i > 0 && i2 > 0 && i3 > 0) {
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                    this.appId = i;
                    this.fpid = i2;
                    this.port = i3;
                    this.host = str;
                    this.appVersion = str2;
                    this.deviceId = str3;
                    this.appKey = str4;
                    return;
                }
                throw new IllegalArgumentException("Host, appVersion, appKey and deviceId must not be empty.");
            }
            throw new IllegalArgumentException("Appid, fpid and port must be set greater than 0.");
        }
    }

    public boolean isConnected() {
        if (this.mState.get() == 2) {
            return true;
        }
        return false;
    }

    public void destroy() {
        synchronized (this.mFrontierClientAdapterLock) {
            if (this.mFrontierClientAdapter == 0) {
                return;
            }
            CronetFrontierClientJni.get().destroy(this.mFrontierClientAdapter, this);
            this.mFrontierClientAdapter = 0L;
        }
    }

    private void createNativeFrontierClient() throws Throwable {
        synchronized (this.mFrontierClientAdapterLock) {
            try {
                try {
                    if (this.mFrontierClientAdapter == 0) {
                        this.mFrontierClientAdapter = CronetFrontierClientJni.get().createFrontierClientAdapter(this);
                    }
                    Map<String, String> map = this.mHeaders;
                    if (map != null) {
                        for (Map.Entry<String, String> entry : map.entrySet()) {
                            CronetFrontierClientJni.get().addHeader(this.mFrontierClientAdapter, this, entry.getKey(), entry.getValue());
                        }
                    }
                    List<Integer> list = this.mUniqueServiceIdList;
                    if (list != null) {
                        Iterator<Integer> it = list.iterator();
                        while (it.hasNext()) {
                            CronetFrontierClientJni.get().addServiceId(this.mFrontierClientAdapter, this, it.next().intValue());
                        }
                    }
                    CronetFrontierClientJni.get().configParams(this.mFrontierClientAdapter, this, this.mAppId, this.mFpid, this.mHost, this.mPort, this.mAppVersion, this.mDeviceId, this.mAppKey, this.mEnv, this.mPingInterval, this.mTimeout, this.mMode.getValue(), this.mProxy, this.mQuery, this.mPath);
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public TTServiceInfo getServiceInfoById(int i) {
        return this.mServiceInfoMap.get(Integer.valueOf(i));
    }

    public boolean isServiceExisted(int i) {
        return this.mServiceInfoMap.containsKey(Integer.valueOf(i));
    }

    public void reportAppStateChange(boolean z) {
        synchronized (this.mFrontierClientAdapterLock) {
            if (this.mFrontierClientAdapter == 0) {
                return;
            }
            CronetFrontierClientJni.get().reportAppStateChange(this.mFrontierClientAdapter, this, z);
        }
    }

    public boolean isServiceReady(int i) {
        synchronized (this.mFrontierClientAdapterLock) {
            if (this.mFrontierClientAdapter == 0) {
                return false;
            }
            TTServiceInfo tTServiceInfo = this.mServiceInfoMap.get(Integer.valueOf(i));
            if (tTServiceInfo == null) {
                return false;
            }
            return tTServiceInfo.connected;
        }
    }

    public void unregisterService(int i) {
        synchronized (this.mFrontierClientAdapterLock) {
            if (this.mFrontierClientAdapter == 0) {
                return;
            }
            this.mServiceInfoMap.remove(Integer.valueOf(i));
            CronetFrontierClientJni.get().unregisterService(this.mFrontierClientAdapter, this, i);
        }
    }

    public CronetFrontierClient(Builder builder) throws Throwable {
        this.mMode = TransportMode.UNKNOWN;
        this.mServiceInfoMap = new ConcurrentHashMap();
        this.mFrontierClientAdapterLock = new Object();
        this.mState = new AtomicInteger(0);
        this.mAppId = builder.appId;
        this.mFpid = builder.fpid;
        this.mHost = builder.host;
        this.mPort = builder.port;
        this.mAppVersion = builder.appVersion;
        this.mDeviceId = builder.deviceId;
        this.mAppKey = builder.appKey;
        this.mEnv = builder.env;
        this.mPingInterval = builder.pingInterval;
        this.mTimeout = builder.timeout;
        this.mHeaders = builder.headers;
        this.mMode = builder.mode;
        this.mCallback = builder.callback;
        this.mUniqueServiceIdList = builder.uniqueServiceIdList;
        this.mQuery = builder.query;
        this.mPath = builder.path;
        this.mProxy = builder.proxy;
        createNativeFrontierClient();
    }

    private void onConnectionStateChanged(int i, String str) {
        this.mState.set(i);
        try {
            this.mCallback.onConnectionStateChanged(i, str);
        } catch (Exception unused) {
        }
    }

    private void onServiceReady(int i, String str) {
        TTServiceInfo tTServiceInfo = this.mServiceInfoMap.get(Integer.valueOf(i));
        if (tTServiceInfo == null) {
            return;
        }
        tTServiceInfo.connected = true;
        tTServiceInfo.listener.onServiceReady(i, str);
    }

    private void onConnectionError(int i, String str, String str2) {
        this.mState.set(i);
        try {
            this.mCallback.onConnectionError(i, str, str2);
        } catch (Exception unused) {
        }
    }

    private void onError(int i, int i2, String str) {
        TTServiceInfo tTServiceInfo = this.mServiceInfoMap.get(Integer.valueOf(i));
        if (tTServiceInfo == null) {
            return;
        }
        tTServiceInfo.connected = false;
        tTServiceInfo.listener.onError(i, i2, str);
    }

    public void sendMessage(int i, String[] strArr, ByteBuffer byteBuffer) {
        synchronized (this.mFrontierClientAdapterLock) {
            if (this.mFrontierClientAdapter == 0) {
                return;
            }
            CronetFrontierClientJni.get().sendMessage(this.mFrontierClientAdapter, this, i, strArr, byteBuffer);
        }
    }

    public void registerService(TTServiceInfo tTServiceInfo, ByteBuffer byteBuffer, String[] strArr) {
        synchronized (this.mFrontierClientAdapterLock) {
            if (this.mFrontierClientAdapter == 0) {
                return;
            }
            this.mServiceInfoMap.put(Integer.valueOf(tTServiceInfo.identity), tTServiceInfo);
            CronetFrontierClientJni.get().registerService(this.mFrontierClientAdapter, this, strArr, byteBuffer, tTServiceInfo.identity, tTServiceInfo.priority.getValue(), tTServiceInfo.sequence);
        }
    }

    private void onTrafficChanged(String str, long j, long j2, boolean z) {
        try {
            this.mCallback.onTrafficChanged(str, j, j2, z);
        } catch (Exception unused) {
        }
    }

    private void onReceivedAck(int i, long j, String str, boolean z) {
        TTServiceInfo tTServiceInfo;
        if (z || (tTServiceInfo = this.mServiceInfoMap.get(Integer.valueOf(i))) == null) {
            return;
        }
        tTServiceInfo.listener.onReceivedAck(i, j, str, Boolean.valueOf(z));
    }

    private void onReceivedMessage(int i, String[] strArr, ByteBuffer byteBuffer, int i2) {
        TTServiceInfo tTServiceInfo = this.mServiceInfoMap.get(Integer.valueOf(i));
        if (tTServiceInfo == null) {
            return;
        }
        int length = strArr.length;
        if (length % 2 != 0) {
            return;
        }
        HashMap map = new HashMap();
        for (int i3 = 0; i3 < length; i3 += 2) {
            if (!TextUtils.isEmpty(strArr[i3])) {
                int i4 = i3 + 1;
                if (!TextUtils.isEmpty(strArr[i4])) {
                    map.put(strArr[i3], strArr[i4]);
                }
            }
        }
        byte[] bArr = new byte[byteBuffer.capacity()];
        byteBuffer.get(bArr);
        if (i2 >= 0) {
            i = i2;
        }
        tTServiceInfo.listener.onReceivedMessage(i, map, bArr);
    }
}
