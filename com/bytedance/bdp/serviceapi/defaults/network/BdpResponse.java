package com.bytedance.bdp.serviceapi.defaults.network;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes35.dex */
public class BdpResponse implements Parcelable {
    public static final Parcelable.Creator<BdpResponse> CREATOR = new Parcelable.Creator<BdpResponse>() { // from class: com.bytedance.bdp.serviceapi.defaults.network.BdpResponse.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BdpResponse[] newArray(int i) {
            return new BdpResponse[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BdpResponse createFromParcel(Parcel parcel) {
            return new BdpResponse(parcel);
        }
    };
    public final String TAG;
    public BdpResponseBody body;
    public int code;
    public long contentLength;
    public final Map<String, String> headers;
    public String message;
    public BdpNetworkMetric networkMetric;
    public byte[] rawData;
    public String stringBody;
    public Throwable throwable;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public InputStream getBody() {
        return this.body;
    }

    public int getCode() {
        return this.code;
    }

    public Map<String, String> getHeaders() {
        return this.headers;
    }

    public String getMessage() {
        return this.message;
    }

    public BdpNetworkMetric getNetworkMetric() {
        return this.networkMetric;
    }

    public BdpResponseBody getResponseBody() {
        return this.body;
    }

    public Throwable getThrowable() {
        return this.throwable;
    }

    public boolean isSuccessful() {
        int i = this.code;
        if (i >= 200 && i < 300) {
            return true;
        }
        return false;
    }

    public BdpResponse() {
        this.TAG = "bdp_BdpResponse";
        this.code = -1;
        this.headers = new HashMap();
        this.contentLength = -1L;
        this.networkMetric = new BdpNetworkMetric();
    }

    public String getStringBody() {
        String str = this.stringBody;
        if (str != null) {
            return str;
        }
        byte[] rawData = getRawData();
        if (rawData != null) {
            String strString = string(rawData);
            this.stringBody = strString;
            return strString;
        }
        return "";
    }

    public long getTrustedContentLength() {
        int length;
        byte[] bArr = this.rawData;
        if (bArr != null) {
            length = bArr.length;
        } else {
            long contentLength = getContentLength();
            if (contentLength >= 0) {
                return contentLength;
            }
            byte[] rawData = getRawData();
            if (rawData != null) {
                length = rawData.length;
            } else {
                return -1L;
            }
        }
        return length;
    }

    public BdpMediaType getMediaType() {
        try {
            for (String str : this.headers.keySet()) {
                if ("content-type".equalsIgnoreCase(str)) {
                    return BdpMediaType.parse(this.headers.get(str));
                }
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ser2.def.n.bdp11", "gmedty", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public synchronized byte[] getRawData() {
        byte[] bArr = this.rawData;
        if (bArr != null) {
            return bArr;
        }
        BdpResponseBody bdpResponseBody = this.body;
        if (bdpResponseBody != null) {
            try {
                this.rawData = IOUtils.toByteArray(bdpResponseBody);
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ser2.def.n.bdp11", "grad", "java/io/IOException", ProfileManager.VERSION);
            }
            return this.rawData;
        }
        return this.rawData;
    }

    public long getContentLength() {
        if (this.contentLength < 0) {
            try {
                for (String str : this.headers.keySet()) {
                    if ("content-length".equalsIgnoreCase(str)) {
                        return Long.parseLong(this.headers.get(str));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ser2.def.n.bdp11", "gcon2len", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return this.contentLength;
    }

    public BdpResponse setCode(int i) {
        this.code = i;
        return this;
    }

    public BdpResponse setContentLength(long j) {
        this.contentLength = j;
        return this;
    }

    public BdpResponse setMessage(String str) {
        this.message = str;
        return this;
    }

    public BdpResponse setThrowable(Throwable th) {
        this.throwable = th;
        return this;
    }

    public BdpResponse setHeaders(Map<String, String> map) {
        this.headers.clear();
        this.headers.putAll(map);
        return this;
    }

    private String string(byte[] bArr) {
        try {
            return new String(bArr);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ser2.def.n.bdp11", "str", "java/lang/Throwable", ProfileManager.VERSION);
            return "";
        }
    }

    public String getHeader(String str) {
        for (Map.Entry<String, String> entry : this.headers.entrySet()) {
            if (entry.getKey().equalsIgnoreCase(str)) {
                return entry.getValue();
            }
        }
        return null;
    }

    public BdpResponse(BdpResponse bdpResponse) {
        this.TAG = "bdp_BdpResponse";
        this.code = -1;
        HashMap map = new HashMap();
        this.headers = map;
        this.contentLength = -1L;
        this.networkMetric = new BdpNetworkMetric();
        this.code = bdpResponse.code;
        this.message = bdpResponse.message;
        this.body = bdpResponse.body;
        this.rawData = bdpResponse.rawData;
        this.stringBody = bdpResponse.stringBody;
        map.putAll(bdpResponse.headers);
        this.contentLength = bdpResponse.contentLength;
        this.throwable = bdpResponse.throwable;
        this.networkMetric = bdpResponse.getNetworkMetric();
    }

    public BdpResponse(Parcel parcel) {
        this.TAG = "bdp_BdpResponse";
        this.code = -1;
        HashMap map = new HashMap();
        this.headers = map;
        this.contentLength = -1L;
        this.networkMetric = new BdpNetworkMetric();
        this.code = parcel.readInt();
        this.message = parcel.readString();
        this.contentLength = parcel.readLong();
        int i = parcel.readInt();
        if (i < 0) {
            this.rawData = null;
        } else if (i == 0) {
            this.rawData = new byte[0];
        } else {
            byte[] bArr = new byte[i];
            parcel.readByteArray(bArr);
            this.rawData = bArr;
        }
        this.networkMetric = (BdpNetworkMetric) parcel.readParcelable(BdpNetworkMetric.class.getClassLoader());
        Bundle bundle = parcel.readBundle(getClass().getClassLoader());
        if (bundle != null) {
            map.clear();
            for (String str : bundle.keySet()) {
                this.headers.put(str, bundle.getString(str));
            }
        }
    }

    public void addHeader(String str, String str2) {
        this.headers.put(str, str2);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.code);
        parcel.writeString(this.message);
        parcel.writeLong(this.contentLength);
        byte[] bArr = this.rawData;
        if (bArr == null) {
            parcel.writeInt(-1);
        } else if (bArr.length == 0) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
        parcel.writeParcelable(this.networkMetric, i);
        Bundle bundle = new Bundle();
        for (Map.Entry<String, String> entry : this.headers.entrySet()) {
            bundle.putString(entry.getKey(), entry.getValue());
        }
        parcel.writeBundle(bundle);
    }

    public BdpResponse setBody(String str, long j, InputStream inputStream) {
        if (inputStream != null) {
            this.body = new BdpResponseBody(str, j, inputStream);
        } else {
            this.body = null;
        }
        this.rawData = null;
        this.stringBody = null;
        return this;
    }
}
