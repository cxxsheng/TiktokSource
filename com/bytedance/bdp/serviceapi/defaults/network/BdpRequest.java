package com.bytedance.bdp.serviceapi.defaults.network;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes4.dex */
public class BdpRequest implements Parcelable {
    public static final Parcelable.Creator<BdpRequest> CREATOR = new Parcelable.Creator<BdpRequest>() { // from class: com.bytedance.bdp.serviceapi.defaults.network.BdpRequest.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BdpRequest[] newArray(int i) {
            return new BdpRequest[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BdpRequest createFromParcel(Parcel parcel) {
            return new BdpRequest(parcel);
        }
    };
    public final String TAG;
    public long connectTimeOut;
    public Boolean dyeTagType;
    public boolean enableCache;
    public boolean forceHandleResponse;
    public FromSource fromSource;
    public final Map<String, String> headers;
    public volatile boolean isCancel;
    public BdpCancelExecutor mCancelExecutor;
    public String method;
    public boolean needAddCommonParam;
    public long readTimeOut;
    public byte[] requestRawData;
    public boolean responseStreaming;
    public SchemaInfo schemaInfo;
    public String url;
    public long writeTimeOut;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BdpRequest removeCancelExecutor() {
        this.mCancelExecutor = null;
        return this;
    }

    /* loaded from: classes43.dex */
    public enum FromSource {
        merge("merge"),
        bdp("bdp"),
        prefetch("prefetch"),
        cp("cp"),
        inner("inner"),
        download("download"),
        sentry("sentry"),
        stream("stream"),
        image("image"),
        settings("settings"),
        upload("upload"),
        ad("ad"),
        shortcut("shortcut"),
        loader("loader"),
        locate("locate"),
        dns("dns"),
        permission("permission"),
        platform("platform"),
        opendata("opendata"),
        launch("launch"),
        plugin("plugin"),
        netbus("netbus"),
        sonic("sonic"),
        test("test"),
        empty("empty"),
        requester("requester");

        public final String fromSource;

        public String getValue() {
            return this.fromSource;
        }

        FromSource(String str) {
            this.fromSource = str;
        }
    }

    public BdpCancelExecutor getCancelExecutor() {
        return this.mCancelExecutor;
    }

    public long getConnectTimeOut() {
        return this.connectTimeOut;
    }

    public byte[] getData() {
        return this.requestRawData;
    }

    public Boolean getDyeTagType() {
        return this.dyeTagType;
    }

    public boolean getEnableCache() {
        return this.enableCache;
    }

    public FromSource getFromSource() {
        return this.fromSource;
    }

    public Map<String, String> getHeaders() {
        return this.headers;
    }

    public long getReadTimeOut() {
        return this.readTimeOut;
    }

    public SchemaInfo getSchemaInfo() {
        return this.schemaInfo;
    }

    public long getWriteTimeOut() {
        return this.writeTimeOut;
    }

    public boolean isForceHandleResponse() {
        return this.forceHandleResponse;
    }

    public boolean isNeedAddCommonParam() {
        return this.needAddCommonParam;
    }

    public boolean isResponseStreaming() {
        return this.responseStreaming;
    }

    public Boolean getIsCancel() {
        return Boolean.valueOf(this.isCancel);
    }

    public void cancel() {
        if (this.mCancelExecutor != null) {
            this.isCancel = true;
            this.mCancelExecutor.doCancel();
        }
    }

    public String getMethod() {
        if (TextUtils.isEmpty(this.method)) {
            return "POST";
        }
        return this.method;
    }

    public String getUrl() {
        if (TextUtils.isEmpty(this.url)) {
            return "";
        }
        return this.url;
    }

    public BdpRequest() {
        this.TAG = "bdp_BdpRequest";
        this.method = "GET";
        this.headers = new HashMap();
        this.connectTimeOut = 20000L;
        this.writeTimeOut = 20000L;
        this.readTimeOut = 20000L;
        this.needAddCommonParam = false;
        this.forceHandleResponse = true;
        this.responseStreaming = false;
        this.enableCache = false;
        this.schemaInfo = null;
        this.isCancel = false;
        this.dyeTagType = null;
    }

    public BdpRequest setCancelExecutor(BdpCancelExecutor bdpCancelExecutor) {
        this.mCancelExecutor = bdpCancelExecutor;
        return this;
    }

    public BdpRequest setConnectTimeOut(long j) {
        this.connectTimeOut = j;
        return this;
    }

    public BdpRequest setData(byte[] bArr) {
        this.requestRawData = bArr;
        return this;
    }

    public BdpRequest setDyeTagType(Boolean bool) {
        this.dyeTagType = bool;
        return this;
    }

    public BdpRequest setForceHandleResponse(boolean z) {
        this.forceHandleResponse = z;
        return this;
    }

    public BdpRequest setFromSource(FromSource fromSource) {
        this.fromSource = fromSource;
        return this;
    }

    public BdpRequest setMethod(String str) {
        this.method = str;
        return this;
    }

    public BdpRequest setNeedAddCommonParam(boolean z) {
        this.needAddCommonParam = z;
        return this;
    }

    public BdpRequest setReadTimeOut(long j) {
        this.readTimeOut = j;
        return this;
    }

    public BdpRequest setResponseStreaming(boolean z) {
        this.responseStreaming = z;
        return this;
    }

    public BdpRequest setSchemaInfo(SchemaInfo schemaInfo) {
        this.schemaInfo = schemaInfo;
        return this;
    }

    public BdpRequest setUrl(String str) {
        this.url = str;
        return this;
    }

    public BdpRequest setWriteTimeOut(long j) {
        this.writeTimeOut = j;
        return this;
    }

    public BdpRequest setEnableCache(Boolean bool) {
        this.enableCache = bool.booleanValue();
        return this;
    }

    public BdpRequest setHeaders(Map<String, String> map) {
        if (map == null) {
            return this;
        }
        this.headers.clear();
        this.headers.putAll(map);
        return this;
    }

    public BdpRequest configRequest(BdpRequestOptions bdpRequestOptions) {
        this.needAddCommonParam = bdpRequestOptions.addCommonParams;
        this.mCancelExecutor = bdpRequestOptions.cancelExecutor;
        this.connectTimeOut = bdpRequestOptions.connectTimeout;
        this.readTimeOut = bdpRequestOptions.readTimeout;
        this.writeTimeOut = bdpRequestOptions.writeTimeout;
        return this;
    }

    public String getHeader(String str) {
        for (Map.Entry<String, String> entry : this.headers.entrySet()) {
            if (entry.getKey().equalsIgnoreCase(str)) {
                return entry.getValue();
            }
        }
        return null;
    }

    public BdpRequest(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        this.TAG = "bdp_BdpRequest";
        this.method = "GET";
        HashMap map = new HashMap();
        this.headers = map;
        this.connectTimeOut = 20000L;
        this.writeTimeOut = 20000L;
        this.readTimeOut = 20000L;
        this.needAddCommonParam = false;
        this.forceHandleResponse = true;
        this.responseStreaming = false;
        this.enableCache = false;
        this.schemaInfo = null;
        this.isCancel = false;
        this.dyeTagType = null;
        this.url = parcel.readString();
        this.requestRawData = parcel.createByteArray();
        this.method = parcel.readString();
        this.connectTimeOut = parcel.readLong();
        this.writeTimeOut = parcel.readLong();
        this.readTimeOut = parcel.readLong();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.needAddCommonParam = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.forceHandleResponse = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.responseStreaming = z3;
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.enableCache = z4;
        this.schemaInfo = (SchemaInfo) parcel.readParcelable(SchemaInfo.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.isCancel = z5;
        byte b = parcel.readByte();
        this.dyeTagType = b != 0 ? Boolean.valueOf(b == 1) : null;
        Bundle bundle = parcel.readBundle(getClass().getClassLoader());
        if (bundle != null) {
            map.clear();
            for (String str : bundle.keySet()) {
                this.headers.put(str, bundle.getString(str));
            }
        }
    }

    public void addHeader(String str, String str2) {
        if (this.headers.containsKey(str)) {
            if (this.headers.get(str) == null) {
                this.headers.put(str, str2);
                return;
            }
            Map<String, String> map = this.headers;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.headers.get(str));
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(str2);
            map.put(str, StringBuilderCache.release(sb));
            return;
        }
        this.headers.put(str, str2);
    }

    public void replaceHeader(String str, String str2) {
        Iterator<Map.Entry<String, String>> it = this.headers.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getKey().equalsIgnoreCase(str)) {
                it.remove();
            }
        }
        addHeader(str, str2);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int i2;
        parcel.writeString(this.url);
        parcel.writeByteArray(this.requestRawData);
        parcel.writeString(this.method);
        parcel.writeLong(this.connectTimeOut);
        parcel.writeLong(this.writeTimeOut);
        parcel.writeLong(this.readTimeOut);
        parcel.writeByte(this.needAddCommonParam ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.forceHandleResponse ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.responseStreaming ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enableCache ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.schemaInfo, i);
        parcel.writeByte(this.isCancel ? (byte) 1 : (byte) 0);
        Boolean bool = this.dyeTagType;
        if (bool == null) {
            i2 = 0;
        } else if (bool.booleanValue()) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        parcel.writeByte((byte) i2);
        Bundle bundle = new Bundle();
        for (Map.Entry<String, String> entry : this.headers.entrySet()) {
            bundle.putString(entry.getKey(), entry.getValue());
        }
        parcel.writeBundle(bundle);
    }
}
