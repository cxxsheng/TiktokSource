package com.bytedance.bdp.appbase.service.protocol.request.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.service.protocol.request.entity.HttpRequest;
import com.bytedance.bdp.bdpbase.util.StackUtil;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class HttpRequest {

    public interface Callback {
        void onRequestAbort(RequestTask requestTask);

        void onRequestFinish(RequestResult requestResult);
    }

    public static final class RequestTask implements Parcelable {
        public static final Parcelable.Creator<RequestTask> CREATOR = new Parcelable.Creator<RequestTask>() { // from class: X.1C2Q
            @Override // android.os.Parcelable.Creator
            public final HttpRequest.RequestTask[] newArray(int i) {
                return new HttpRequest.RequestTask[i];
            }

            @Override // android.os.Parcelable.Creator
            public final HttpRequest.RequestTask createFromParcel(Parcel parcel) {
                return new HttpRequest.RequestTask(parcel);
            }
        };
        public final byte[] buffer;
        public final String data;
        public final boolean forceAddCommonParamAndCookie;
        public final JSONObject header;
        public final boolean isSDKRequest;
        public final String method;
        public final Map postParams;
        public final int requestId;
        public final String responseType;
        public final String url;
        public final boolean useCloud;
        public final boolean usePrefetchCache;
        public final boolean withCommonParams;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public static final class Builder {
            public final String LIZ;
            public final String LIZIZ;
            public boolean LIZJ;
            public boolean LIZLLL;
            public int LJ;
            public String LJFF;
            public String LJI;
            public byte[] LJII;
            public JSONObject LJIIIIZZ;
            public Map LJIIIZ;
            public boolean LJIIJ;
            public boolean LJIIJJI;
            public boolean LJIIL;

            public RequestTask build() {
                return new RequestTask(this.LJ, this.LIZ, this.LIZIZ, this.LIZLLL, this.LJI, this.LJII, this.LJIIIIZZ, this.LJFF, this.LIZJ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL);
            }

            public Builder buffer(byte[] bArr) {
                this.LJII = bArr;
                return this;
            }

            public Builder data(String str) {
                this.LJI = str;
                return this;
            }

            public Builder forceAddCommonParamAndCookie(boolean z) {
                this.LJIIJJI = z;
                return this;
            }

            public Builder header(JSONObject jSONObject) {
                this.LJIIIIZZ = jSONObject;
                return this;
            }

            public Builder isSDKRequest(boolean z) {
                this.LIZJ = z;
                return this;
            }

            public Builder postParams(Map map) {
                this.LJIIIZ = map;
                return this;
            }

            public Builder requestId(int i) {
                this.LJ = i;
                return this;
            }

            public Builder responseType(String str) {
                this.LJFF = str;
                return this;
            }

            public Builder useCloud(boolean z) {
                this.LJIIJ = z;
                return this;
            }

            public Builder usePrefetchCache(boolean z) {
                this.LIZLLL = z;
                return this;
            }

            public Builder withCommonParams(boolean z) {
                this.LJIIL = z;
                return this;
            }

            public Builder(String str, String str2) {
                this.LIZ = str;
                this.LIZIZ = str2;
            }

            public static Builder create(String str, String str2) {
                return new Builder(str, str2);
            }
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{requestId: ");
            sb.append(this.requestId);
            sb.append(", url: ");
            sb.append(this.url);
            sb.append(", method: ");
            sb.append(this.method);
            sb.append(", usePrefetchCache: ");
            sb.append(this.usePrefetchCache);
            sb.append(", data: ");
            sb.append(this.data);
            sb.append(", header: ");
            sb.append(this.header);
            sb.append(", responseType: ");
            sb.append(this.responseType);
            sb.append(", isSDKRequest: ");
            sb.append(this.isSDKRequest);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public RequestTask(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            this.requestId = parcel.readInt();
            this.url = parcel.readString();
            this.method = parcel.readString();
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.usePrefetchCache = z;
            this.data = parcel.readString();
            this.buffer = parcel.createByteArray();
            this.header = new SandboxJsonObject(parcel.readString()).toJson();
            this.responseType = parcel.readString();
            if (parcel.readByte() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.isSDKRequest = z2;
            this.postParams = null;
            if (parcel.readByte() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.useCloud = z3;
            if (parcel.readByte() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            this.forceAddCommonParamAndCookie = z4;
            this.withCommonParams = parcel.readByte() != 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.requestId);
            parcel.writeString(this.url);
            parcel.writeString(this.method);
            parcel.writeByte(this.usePrefetchCache ? (byte) 1 : (byte) 0);
            parcel.writeString(this.data);
            parcel.writeByteArray(this.buffer);
            JSONObject jSONObject = this.header;
            if (jSONObject != null) {
                parcel.writeString(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            } else {
                parcel.writeString(null);
            }
            parcel.writeString(this.responseType);
            parcel.writeByte(this.isSDKRequest ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.useCloud ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.forceAddCommonParamAndCookie ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.withCommonParams ? (byte) 1 : (byte) 0);
        }

        public RequestTask(int i, String str, String str2, boolean z, String str3, byte[] bArr, JSONObject jSONObject, String str4, boolean z2, Map map, boolean z3, boolean z4, boolean z5) {
            this.requestId = i;
            this.url = str;
            this.method = str2;
            this.usePrefetchCache = z;
            this.data = str3;
            this.buffer = bArr;
            this.header = jSONObject;
            this.responseType = str4;
            this.isSDKRequest = z2;
            this.postParams = map;
            this.useCloud = z3;
            this.forceAddCommonParamAndCookie = z4;
            this.withCommonParams = z5;
        }
    }

    public static final class RequestResult implements Parcelable {
        public static final Parcelable.Creator<RequestResult> CREATOR = new Parcelable.Creator<RequestResult>() { // from class: X.1C2R
            @Override // android.os.Parcelable.Creator
            public final HttpRequest.RequestResult[] newArray(int i) {
                return new HttpRequest.RequestResult[i];
            }

            @Override // android.os.Parcelable.Creator
            public final HttpRequest.RequestResult createFromParcel(Parcel parcel) {
                return new HttpRequest.RequestResult(parcel);
            }
        };
        public String data;
        public byte[] dataBuffer;
        public Throwable failThrowable;
        public JSONObject header;
        public String message;
        public int prefetchStatus;
        public int requestId;
        public String responseType;
        public int statusCode;
        public boolean success;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{success: ");
            sb.append(this.success);
            sb.append(", requestId: ");
            sb.append(this.requestId);
            sb.append(", statusCode: ");
            sb.append(this.statusCode);
            sb.append(", data: ");
            sb.append(this.data);
            sb.append(", header: ");
            sb.append(this.header);
            sb.append(", responseType: ");
            sb.append(this.responseType);
            sb.append(", message: ");
            sb.append(this.message);
            sb.append(", failThrowable: ");
            sb.append(this.failThrowable);
            sb.append(", prefetchStatus: ");
            sb.append(this.prefetchStatus);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public RequestResult(int i) {
            this.requestId = i;
        }

        public RequestResult(Parcel parcel) {
            boolean z;
            this.requestId = parcel.readInt();
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.success = z;
            this.statusCode = parcel.readInt();
            this.data = parcel.readString();
            this.responseType = parcel.readString();
            this.dataBuffer = parcel.createByteArray();
            this.message = parcel.readString();
            this.prefetchStatus = parcel.readInt();
        }

        @JvmStatic
        public final String nativeExceptionExtraInfo(Throwable th) {
            if (th == null) {
                return "null throwable";
            }
            BdpLogger.e("AbsApiHandler", "nativeException throwable", th);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("native exception ");
            sb.append(th);
            sb.append(" stack:");
            sb.append(StackUtil.getStackInfoFromThrowable(th, 0, 5));
            return StringBuilderCache.release(sb);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            Throwable th = this.failThrowable;
            if (th != null) {
                this.message = nativeExceptionExtraInfo(th);
            }
            parcel.writeInt(this.requestId);
            parcel.writeByte(this.success ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.statusCode);
            parcel.writeString(this.data);
            parcel.writeString(this.responseType);
            parcel.writeByteArray(this.dataBuffer);
            parcel.writeString(this.message);
            parcel.writeInt(this.prefetchStatus);
        }

        public RequestResult(int i, boolean z, int i2, byte[] bArr, JSONObject jSONObject, String str) {
            this.requestId = i;
            this.success = z;
            this.statusCode = i2;
            this.dataBuffer = bArr;
            this.header = jSONObject;
            this.responseType = str;
        }

        public RequestResult(int i, boolean z, int i2, String str, JSONObject jSONObject, String str2) {
            this.requestId = i;
            this.success = z;
            this.statusCode = i2;
            this.data = str;
            this.header = jSONObject;
            this.responseType = str2;
        }
    }
}
