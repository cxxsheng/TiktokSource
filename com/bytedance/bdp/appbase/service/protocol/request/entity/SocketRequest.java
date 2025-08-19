package com.bytedance.bdp.appbase.service.protocol.request.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class SocketRequest {

    public interface Callback {
        void onStateChanged(RequestState requestState);
    }

    public static final class OperateTask {

        public enum OperationFailType {
            WsNotConnect("socket is not open"),
            InternalError("internal error"),
            ParamInvalid("param is invalid"),
            SocketIsNull("socket does not exist"),
            Closed("socket is closed");

            public final String errMsg;

            public final String getErrMsg() {
                return this.errMsg;
            }

            OperationFailType(String str) {
                this.errMsg = str;
            }
        }

        public static final class Close {
            public Integer code;
            public String reason;

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("{code: ");
                sb.append(this.code);
                sb.append(", reason: ");
                sb.append(this.reason);
                sb.append('}');
                return StringBuilderCache.release(sb);
            }

            public Close(Integer num, String str) {
                this.code = num;
                this.reason = str;
            }
        }

        public static final class Send {
            public byte[] byteData;
            public String data;

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("{data: ");
                sb.append(this.data);
                sb.append(", byteData: ");
                sb.append(this.byteData);
                sb.append('}');
                return StringBuilderCache.release(sb);
            }

            public Send(String str, byte[] bArr) {
                this.data = str;
                this.byteData = bArr;
            }
        }

        public interface Callback {
            void onOperateFail(OperationFailType operationFailType);

            void onOperateFail(OperationFailType operationFailType, String str);

            void onOperateSuccess();

            public static final class DefaultImpls {
                public static void onOperateFail(Callback callback, OperationFailType failType) {
                    Intrinsics.checkNotNullParameter(failType, "failType");
                    callback.onOperateFail(failType, failType.getErrMsg());
                }
            }
        }
    }

    public static final class RequestState {
        public final byte[] bytes;
        public final Integer code;
        public final JSONObject jsonHeaders;
        public final String protocolType;
        public final String reason;
        public final int socketTaskId;
        public final String socketType;
        public final StateType stateType;
        public final String stringHeaders;
        public final String text;
        public final Throwable throwable;

        public static final class Builder {
            public final int LIZ;
            public final StateType LIZIZ;
            public final String LIZJ;
            public final String LIZLLL;
            public JSONObject LJ;
            public String LJFF;
            public String LJI;
            public byte[] LJII;
            public Integer LJIIIIZZ;
            public String LJIIIZ;
            public Throwable LJIIJ;

            public final String getProtocolType() {
                return this.LIZLLL;
            }

            public final int getSocketTaskId() {
                return this.LIZ;
            }

            public final String getSocketType() {
                return this.LIZJ;
            }

            public final StateType getStateType() {
                return this.LIZIZ;
            }

            public final RequestState build() {
                return new RequestState(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ);
            }

            public final Builder setByteData(byte[] bArr) {
                this.LJII = bArr;
                return this;
            }

            public final Builder setCode(Integer num) {
                this.LJIIIIZZ = num;
                return this;
            }

            public final Builder setReason(String str) {
                this.LJIIIZ = str;
                return this;
            }

            public final Builder setTextData(String str) {
                this.LJI = str;
                return this;
            }

            public final Builder setThrowable(Throwable th) {
                this.LJIIJ = th;
                return this;
            }

            public final Builder setHeaders(String headers) {
                Intrinsics.checkNotNullParameter(headers, "headers");
                this.LJFF = headers;
                return this;
            }

            public final Builder setHeaders(JSONObject headers) {
                Intrinsics.checkNotNullParameter(headers, "headers");
                this.LJ = headers;
                return this;
            }

            public Builder(int i, StateType stateType, String socketType, String protocolType) {
                Intrinsics.checkNotNullParameter(stateType, "stateType");
                Intrinsics.checkNotNullParameter(socketType, "socketType");
                Intrinsics.checkNotNullParameter(protocolType, "protocolType");
                this.LIZ = i;
                this.LIZIZ = stateType;
                this.LIZJ = socketType;
                this.LIZLLL = protocolType;
                this.LJ = new JSONObject();
                this.LJFF = "";
            }
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("socketId: ");
            sb.append(this.socketTaskId);
            sb.append("\nstateType: ");
            sb.append(this.stateType);
            sb.append("\nprotocolType: ");
            sb.append(this.protocolType);
            sb.append("\njsonHeaders: ");
            sb.append(this.jsonHeaders);
            sb.append("\ntextData: ");
            sb.append(this.text);
            sb.append("\nbyteData: ");
            sb.append(this.bytes);
            sb.append("\ncode: ");
            sb.append(this.code);
            sb.append("\nreason: ");
            sb.append(this.reason);
            sb.append("\nthrowable: ");
            sb.append(this.throwable);
            return StringBuilderCache.release(sb);
        }

        public RequestState(int i, StateType stateType, String socketType, String protocolType, JSONObject jsonHeaders, String stringHeaders, String str, byte[] bArr, Integer num, String str2, Throwable th) {
            Intrinsics.checkNotNullParameter(stateType, "stateType");
            Intrinsics.checkNotNullParameter(socketType, "socketType");
            Intrinsics.checkNotNullParameter(protocolType, "protocolType");
            Intrinsics.checkNotNullParameter(jsonHeaders, "jsonHeaders");
            Intrinsics.checkNotNullParameter(stringHeaders, "stringHeaders");
            this.socketTaskId = i;
            this.stateType = stateType;
            this.socketType = socketType;
            this.protocolType = protocolType;
            this.jsonHeaders = jsonHeaders;
            this.stringHeaders = stringHeaders;
            this.text = str;
            this.bytes = bArr;
            this.code = num;
            this.reason = str2;
            this.throwable = th;
        }
    }

    public enum StateType {
        ON_OPEN,
        ON_MESSAGE,
        ON_CLOSING,
        ON_CLOSED,
        ON_FAIL
    }

    /* loaded from: classes42.dex */
    public static final class RequestResult {
        public int socketTaskId;
        public String socketType;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{socketTaskId: ");
            sb.append(this.socketTaskId);
            sb.append(", socketType: ");
            sb.append(this.socketType);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public RequestResult(int i, String str) {
            this.socketTaskId = i;
            this.socketType = str;
        }
    }

    /* loaded from: classes42.dex */
    public static final class RequestTask {
        public JSONObject header;
        public final JSONArray protocols;
        public final String socketType;
        public String url;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{ url: ");
            sb.append(this.url);
            sb.append(", header: ");
            sb.append(this.header);
            sb.append(", protocols: ");
            sb.append(this.protocols);
            sb.append(", socketType: ");
            sb.append(this.socketType);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public RequestTask(String url, JSONObject jSONObject, JSONArray jSONArray, String str) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            this.header = jSONObject;
            this.protocols = jSONArray;
            this.socketType = str;
        }
    }
}
