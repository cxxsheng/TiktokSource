package com.bytedance.bdp.serviceapi.defaults.event;

import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class BdpLoadErrorCodeEvent implements IErrorCodeEvent {
    public final String detailMsg;
    public final LoadErrorCode errorCode;
    public final JSONObject extraInfo;
    public final Throwable origin;
    public final String subErrCode;

    @Override // com.bytedance.bdp.serviceapi.defaults.event.IErrorCodeEvent
    public JSONObject getExtraInfo() {
        return this.extraInfo;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.event.IErrorCodeEvent
    public String getSubCode() {
        return this.subErrCode;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.event.IErrorCodeEvent
    public int getCode() {
        return this.errorCode.getCode();
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.event.IErrorCodeEvent
    public String getMsg() {
        return this.errorCode.getMsg();
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.event.IErrorCodeEvent
    public String getLoadFailedTypeName() {
        return this.errorCode.getBdpLoadFailedType().name;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.event.IErrorCodeEvent
    public String getOldCode() {
        return String.valueOf(this.errorCode.getOldCode());
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.event.IErrorCodeEvent
    public String getDetailMsg() {
        if (this.origin != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.detailMsg);
            sb.append(' ');
            sb.append(Log.getStackTraceString(this.origin));
            String strRelease = StringBuilderCache.release(sb);
            if (strRelease != null) {
                return strRelease;
            }
        }
        return this.detailMsg;
    }

    public BdpLoadErrorCodeEvent(LoadErrorCode errorCode, String subErrCode, String detailMsg, Throwable th, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(subErrCode, "subErrCode");
        Intrinsics.checkNotNullParameter(detailMsg, "detailMsg");
        this.errorCode = errorCode;
        this.subErrCode = subErrCode;
        this.detailMsg = detailMsg;
        this.origin = th;
        this.extraInfo = jSONObject;
    }
}
