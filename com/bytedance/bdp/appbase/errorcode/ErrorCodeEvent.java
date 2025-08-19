package com.bytedance.bdp.appbase.errorcode;

import android.util.Log;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.serviceapi.defaults.event.IErrorCodeEvent;
import com.bytedance.bdp.serviceapi.defaults.event.LoadFailedType;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.PrintStream;
import java.io.PrintWriter;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ErrorCodeEvent extends Event implements IErrorCodeEvent {
    public final String detailMsg;
    public final ErrorCode errorCode;
    public final JSONObject extraInfo;
    public final Throwable origin;
    public String subErrorCode;

    @Override // com.bytedance.bdp.serviceapi.defaults.event.IErrorCodeEvent
    public JSONObject getExtraInfo() {
        return this.extraInfo;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.event.IErrorCodeEvent
    public String getSubCode() {
        return this.subErrorCode;
    }

    public final String getSubErrorCode() {
        return this.subErrorCode;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.event.IErrorCodeEvent
    public int getCode() {
        return this.errorCode.getLoadErrorCode();
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.event.IErrorCodeEvent
    public String getLoadFailedTypeName() {
        String loadFailedTypeName = this.errorCode.getLoadFailedTypeName();
        Intrinsics.checkNotNullExpressionValue(loadFailedTypeName, "errorCode.loadFailedTypeName");
        return loadFailedTypeName;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.event.IErrorCodeEvent
    public String getMsg() {
        String desc = this.errorCode.getDesc();
        Intrinsics.checkNotNullExpressionValue(desc, "errorCode.desc");
        return desc;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.event.IErrorCodeEvent
    public String getOldCode() {
        String code = this.errorCode.getCode();
        Intrinsics.checkNotNullExpressionValue(code, "errorCode.code");
        return code;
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

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errorCode:");
        sb.append(this.errorCode);
        sb.append(", msg:");
        sb.append(this.detailMsg);
        sb.append(", cause:");
        sb.append(this.origin);
        return StringBuilderCache.release(sb);
    }

    public final void setSubErrorCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.subErrorCode = str;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream s) {
        Intrinsics.checkNotNullParameter(s, "s");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errorCode:");
        sb.append(this.errorCode);
        sb.append(", msg:");
        sb.append(this.detailMsg);
        s.println(StringBuilderCache.release(sb));
        Throwable th = this.origin;
        if (th != null) {
            th.printStackTrace(s);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        super.printStackTrace(s);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter s) {
        Intrinsics.checkNotNullParameter(s, "s");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errorCode:");
        sb.append(this.errorCode);
        sb.append(", msg:");
        sb.append(this.detailMsg);
        s.println(StringBuilderCache.release(sb));
        Throwable th = this.origin;
        if (th != null) {
            th.printStackTrace(s);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        super.printStackTrace(s);
    }

    @Deprecated(message = "使用getLoadFailedTypeName替换")
    public final LoadFailedType toFailedType(LoadFailedType loadFailedType) {
        ErrorCode errorCode = this.errorCode;
        if (errorCode == ErrorCode.META.INVALID_JS_SDK) {
            return LoadFailedType.InvalidJsSdkMeta.INSTANCE;
        }
        if (errorCode == ErrorCode.META.OFFLINE) {
            return LoadFailedType.OfflineMeta.INSTANCE;
        }
        if (errorCode == ErrorCode.META.PERMISSION_DENY) {
            return LoadFailedType.PermissionDenyMeta.INSTANCE;
        }
        if (errorCode == ErrorCode.META.HOST_MISMATCH) {
            return LoadFailedType.HostMismatchMeta.INSTANCE;
        }
        if (errorCode == ErrorCode.META.QRCODE_EXPIRED) {
            return LoadFailedType.QRCodeExpiredMeta.INSTANCE;
        }
        if (errorCode == ErrorCode.META.NOT_ONLINE) {
            return LoadFailedType.NotOnLineMeta.INSTANCE;
        }
        if (errorCode == ErrorCode.META.PARSE_DOWNLOAD_INFO_FAIL) {
            return LoadFailedType.ParseDownloadInfoErrorMeta.INSTANCE;
        }
        if (errorCode == ErrorCode.META.TECH_TYPE_NOT_SUPPORT) {
            return LoadFailedType.TechTypeNotSupportMeta.INSTANCE;
        }
        if (errorCode == ErrorCode.META.FORCE_FALLBACK_TO_NOT_ONLINE) {
            return LoadFailedType.ForceFallbackToNotOnline.INSTANCE;
        }
        if (errorCode instanceof ErrorCode.META) {
            return LoadFailedType.MetaFailed.INSTANCE;
        }
        if (loadFailedType != null) {
            return loadFailedType;
        }
        return LoadFailedType.OtherFailed.INSTANCE;
    }

    public ErrorCodeEvent(ErrorCode errorCode, String detailMsg, Throwable th, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(detailMsg, "detailMsg");
        this.errorCode = errorCode;
        this.detailMsg = detailMsg;
        this.origin = th;
        this.extraInfo = jSONObject;
        this.subErrorCode = "";
    }
}
