package kotlin.jvm.internal;

import O.O;
import X.C1791230wbW;
import X.C19610911hI;
import X.C19713611xr;
import X.C197347123a;
import X.C19759412Cn;
import X.C637502Ty;
import X.InterfaceC19608711gw;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.base.network.exception.ApiServerException;
import com.bytedance.android.gamecp.business.props.PropDetailPresenter;
import com.bytedance.android.gamecp.common.monitor.LiveTracingMonitor;
import com.bytedance.android.gamecp.common.utils.Sp;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGLoadingProvider;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ALambdaS52S2100000_39 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS52S2100000_39 aLambdaS52S2100000_39, Object obj) {
        String str = ((CGLoadingProvider) aLambdaS52S2100000_39.l2).c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fail to fetching Loading config , cloud_gameId: ");
        sb.append(aLambdaS52S2100000_39.s0);
        sb.append(" startType: ");
        sb.append(aLambdaS52S2100000_39.s1);
        sb.append(", error: ");
        sb.append((Throwable) obj);
        C197347123a.LIZ(str, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS52S2100000_39 aLambdaS52S2100000_39, Object obj) {
        Object objCreateFailure;
        C19759412Cn c19759412Cn = (C19759412Cn) obj;
        C197347123a.LIZLLL(((CGLoadingProvider) aLambdaS52S2100000_39.l2).c, O.C("success to fetching Loading config , cloud_gameId: ", aLambdaS52S2100000_39.s0, " startType: ", aLambdaS52S2100000_39.s1));
        T t2 = c19759412Cn.LIZIZ;
        if (t2 != 0) {
            ((CGLoadingProvider) aLambdaS52S2100000_39.l2).e.postValue(t2);
        }
        String strLJJJLIIL = ((CGLoadingProvider) aLambdaS52S2100000_39.l2).LJJJLIIL(aLambdaS52S2100000_39.s0, aLambdaS52S2100000_39.s1);
        try {
            objCreateFailure = C637502Ty.LJIIIIZZ(c19759412Cn.LIZIZ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.CGLoadingProvider$fetchLoadingConfig$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str = (String) objCreateFailure;
        if (str != null) {
            C1791230wbW.LJII(Sp.LIZIZ(), strLJJJLIIL, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS52S2100000_39 aLambdaS52S2100000_39, Object obj) throws JSONException {
        InterfaceC19608711gw interfaceC19608711gw;
        ApiServerException apiServerException;
        String prompt;
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error: ");
        sb.append(th);
        GameCPLogger.LIZIZ("fetchDetailInfo", StringBuilderCache.release(sb));
        JSONObject jSONObjectLIZLLL = ((PropDetailPresenter) aLambdaS52S2100000_39.l2).LIZLLL();
        String str = aLambdaS52S2100000_39.s0;
        String str2 = aLambdaS52S2100000_39.s1;
        Intrinsics.checkNotNull(th);
        jSONObjectLIZLLL.put("error_code", C19713611xr.LIZ(th));
        jSONObjectLIZLLL.put("game_id", str);
        jSONObjectLIZLLL.put("prop_id", str2);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("load_duration", System.currentTimeMillis() - ((PropDetailPresenter) aLambdaS52S2100000_39.l2).LJIIIZ);
        C19610911hI.LIZ(1321, jSONObjectLIZLLL, jSONObject, null, LiveTracingMonitor.EventType.SERVER_API_CALL);
        InterfaceC19608711gw interfaceC19608711gw2 = ((PropDetailPresenter) aLambdaS52S2100000_39.l2).LIZIZ;
        if (interfaceC19608711gw2 != null) {
            interfaceC19608711gw2.onDetailInfoGetFail();
        }
        if ((th instanceof ApiServerException) && (prompt = (apiServerException = (ApiServerException) th).getPrompt()) != null && prompt.length() > 0) {
            ToastUtil.LIZIZ(apiServerException.getPrompt(), 0);
        }
        if ((C19713611xr.LIZ(th) == 4014091 || C19713611xr.LIZ(th) == 4014093) && (interfaceC19608711gw = ((PropDetailPresenter) aLambdaS52S2100000_39.l2).LIZIZ) != null) {
            interfaceC19608711gw.dismissPropDetailDialog();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS52S2100000_39(CGLoadingProvider cGLoadingProvider, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = cGLoadingProvider;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS52S2100000_39(PropDetailPresenter propDetailPresenter, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = propDetailPresenter;
        this.s0 = str;
        this.s1 = str2;
    }
}
