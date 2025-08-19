package kotlin.jvm.internal;

import X.C0CAA;
import X.C12M5;
import X.C316620CMn;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.livepkaudience.base.PkAdminLinkManager;
import com.bytedance.android.livesdk.chatroom.model.interact.KickOutResponse;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class ALambdaS0S3100100_6 extends Lambda implements Function1 {
    public final int $t;
    public long j4;
    public Object l3;
    public String s0;
    public String s1;
    public String s2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S3100100_6 aLambdaS0S3100100_6, Object obj) throws JSONException {
        String str;
        String openId;
        KickOutResponse kickOutResponse;
        C12M5 c12m5 = (C12M5) obj;
        Iterator<C0CAA> it = ((PkAdminLinkManager) aLambdaS0S3100100_6.l3).f.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C0CAA next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C0CAA c0caa = next;
            String str2 = aLambdaS0S3100100_6.s2;
            if (c12m5 != null && (kickOutResponse = (KickOutResponse) c12m5.LIZJ) != null) {
                openId = kickOutResponse.getOpenId();
            } else {
                openId = null;
            }
            c0caa.s0(str2, openId);
        }
        String userId = aLambdaS0S3100100_6.s2;
        String str3 = aLambdaS0S3100100_6.s1;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS0S3100100_6.j4;
        String logId = c12m5.logId;
        if (((PkAdminLinkManager) aLambdaS0S3100100_6.l3).e) {
            str = "anchor";
        } else {
            str = "administrator";
        }
        String reqFrom = aLambdaS0S3100100_6.s0;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(logId, "logId");
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "to_user_id", userId);
        if (str3 == null) {
            str3 = "";
        }
        BaseMonitor.LJIILJJIL(jSONObject, "sec_to_user_id", str3);
        BaseMonitor.LJIILJJIL(jSONObject, "api_log_id", logId);
        BaseMonitor.LJIILJJIL(jSONObject, "operate_role_type", str);
        BaseMonitor.LJIILJJIL(jSONObject, "request_source", reqFrom);
        C316620CMn.LJJIIZI(jCurrentTimeMillis, "audience_kick_out", "", jSONObject, 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S3100100_6 aLambdaS0S3100100_6, Object obj) throws JSONException {
        String str;
        Throwable th = (Throwable) obj;
        Iterator<C0CAA> it = ((PkAdminLinkManager) aLambdaS0S3100100_6.l3).f.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C0CAA next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LLLLIILL(aLambdaS0S3100100_6.s2, th);
        }
        String userId = aLambdaS0S3100100_6.s2;
        String str2 = aLambdaS0S3100100_6.s1;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS0S3100100_6.j4;
        if (((PkAdminLinkManager) aLambdaS0S3100100_6.l3).e) {
            str = "anchor";
        } else {
            str = "administrator";
        }
        String reqFrom = aLambdaS0S3100100_6.s0;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "to_user_id", userId);
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        BaseMonitor.LJIILJJIL(jSONObject, "sec_to_user_id", str2);
        BaseMonitor.LJIILJJIL(jSONObject, "operate_role_type", str);
        BaseMonitor.LJIILJJIL(jSONObject, "request_source", reqFrom);
        if (th != null) {
            if (th instanceof ApiServerException) {
                ApiServerException apiServerException = (ApiServerException) th;
                int errorCode = apiServerException.getErrorCode();
                String errorMsg = apiServerException.getErrorMsg();
                if (errorMsg != null) {
                    str3 = errorMsg;
                }
                C316620CMn.LJJIIZI(jCurrentTimeMillis, "audience_kick_out", str3, jSONObject, errorCode);
            } else {
                C316620CMn.LJJIIZI(jCurrentTimeMillis, "audience_kick_out", th.toString(), jSONObject, 1);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S3100100_6(PkAdminLinkManager pkAdminLinkManager, String str, String str2, long j, String str3, int i) {
        super(1);
        this.$t = i;
        this.l3 = pkAdminLinkManager;
        this.s2 = str;
        this.s1 = str2;
        this.j4 = j;
        this.s0 = str3;
    }
}
