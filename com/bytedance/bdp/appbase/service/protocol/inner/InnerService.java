package com.bytedance.bdp.appbase.service.protocol.inner;

import X.C491180J7x;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class InnerService extends ContextService<BdpAppContext> {
    public int publishType;
    public static final C491180J7x Companion = new Object() { // from class: X.0J7x
    };
    public static String NO = "no";
    public static int INVALID_WEB_VIEW_ID = -1;
    public static final int NOT_EXIST_WEBVIEW_ID = 1002;
    public static final int PATH_AND_URL_EMPTY = 1101;
    public static final int PATH_PARAM_ERROR = 1102;
    public static final int LOAD_FAIL = 1103;

    public interface ICallbackResult {
        void onFail(Integer num, String str);

        void onSuccess(JSONObject jSONObject);
    }

    public static final class MiniAppUsageRecordInfo {
        public final void setAppID(String str) {
        }

        public final void setDuration(Long l) {
        }

        public final void setScene(String str) {
        }

        public final void setStartTime(Long l) {
        }

        public final void setSubScene(String str) {
        }
    }

    public abstract boolean closeModalWebView(int i);

    public abstract List<String> getCanJumpOtherMiniAppList();

    public abstract JSONObject getNetCommonParams();

    public abstract void openModalWebView(String str, ICallbackResult iCallbackResult);

    public abstract void operateModalWebViewShowState(Integer num, boolean z, ICallbackResult iCallbackResult);

    public abstract void preloadMiniProgram(String str, ICallbackResult iCallbackResult);

    public abstract void reportJsRuntimeError(JsRuntimeError jsRuntimeError);

    public abstract void sendMsgToJsCore(String str, String str2);

    public abstract void showErrorPage(String str, boolean z, boolean z2);

    public static final class JsRuntimeError {
        public final String LIZ;
        public final String LIZIZ;
        public final String LIZJ;
        public final String LIZLLL;
        public final int LJ;
        public final JSONObject LJFF;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof JsRuntimeError)) {
                return false;
            }
            JsRuntimeError jsRuntimeError = (JsRuntimeError) obj;
            return Intrinsics.areEqual(this.LIZ, jsRuntimeError.LIZ) && Intrinsics.areEqual(this.LIZIZ, jsRuntimeError.LIZIZ) && Intrinsics.areEqual(this.LIZJ, jsRuntimeError.LIZJ) && Intrinsics.areEqual(this.LIZLLL, jsRuntimeError.LIZLLL) && this.LJ == jsRuntimeError.LJ && Intrinsics.areEqual(this.LJFF, jsRuntimeError.LJFF);
        }

        public final int hashCode() {
            String str = this.LIZ;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.LIZIZ;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.LIZJ;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.LIZLLL;
            return ((((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.LJ) * 31) + this.LJFF.hashCode();
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("JsRuntimeError(message=");
            sb.append(this.LIZ);
            sb.append(", stack=");
            sb.append(this.LIZIZ);
            sb.append(", errorType=");
            sb.append(this.LIZJ);
            sb.append(", extend=");
            sb.append(this.LIZLLL);
            sb.append(", source=");
            sb.append(this.LJ);
            sb.append(", originParam=");
            sb.append(this.LJFF);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getErrorType() {
            return this.LIZJ;
        }

        public final String getExtend() {
            return this.LIZLLL;
        }

        public final String getMessage() {
            return this.LIZ;
        }

        public final JSONObject getOriginParam() {
            return this.LJFF;
        }

        public final int getSource() {
            return this.LJ;
        }

        public final String getStack() {
            return this.LIZIZ;
        }

        public JsRuntimeError(String str, String str2, String str3, String str4, int i, JSONObject originParam) {
            Intrinsics.checkNotNullParameter(originParam, "originParam");
            this.LIZ = str;
            this.LIZIZ = str2;
            this.LIZJ = str3;
            this.LIZLLL = str4;
            this.LJ = i;
            this.LJFF = originParam;
        }
    }

    public int getPublishType() {
        return this.publishType;
    }

    public final void setPublishType(int i) {
        this.publishType = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InnerService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public List<MiniAppUsageRecordInfo> getMiniAppUsageRecordList(List<String> appIdList) {
        Intrinsics.checkNotNullParameter(appIdList, "appIdList");
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
