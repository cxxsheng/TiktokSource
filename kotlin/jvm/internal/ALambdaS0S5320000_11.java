package kotlin.jvm.internal;

import X.C483820IrR;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.appbase.approute.contextservice.entity.NavigateToMiniAppError;
import com.minigame.merge.miniapp.business.route.MiniAppAppRouterServiceImpl;
import com.tt.miniapp.livecast.LiveCastController;
import com.tt.miniapp.process.bridge.InnerHostProcessBridge;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS0S5320000_11 extends Lambda implements Function0 {
    public final int $t;
    public Object l5;
    public Object l6;
    public Object l7;
    public String s0;
    public String s1;
    public String s2;
    public String s3;
    public String s4;
    public boolean z8;
    public boolean z9;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S5320000_11 aLambdaS0S5320000_11) {
        C483820IrR.LJ(aLambdaS0S5320000_11.s3, ((MiniAppAppRouterServiceImpl) aLambdaS0S5320000_11.l7).getAppContext(), aLambdaS0S5320000_11.s0, aLambdaS0S5320000_11.s2, aLambdaS0S5320000_11.s1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) aLambdaS0S5320000_11.l6), aLambdaS0S5320000_11.s4, "define", aLambdaS0S5320000_11.z9, aLambdaS0S5320000_11.z8, false);
        ((MiniAppStatusService) ((MiniAppAppRouterServiceImpl) aLambdaS0S5320000_11.l7).getAppContext().getService(MiniAppStatusService.class)).getForeBackgroundManager().LIZ();
        ((ExtendOperateListener) aLambdaS0S5320000_11.l5).onCompleted(ExtendOperateResult.Companion.createOK());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S5320000_11 aLambdaS0S5320000_11) {
        InnerHostProcessBridge.jumpToApp(aLambdaS0S5320000_11.s3, ((com.tt.miniapp.business.route.MiniAppAppRouterServiceImpl) aLambdaS0S5320000_11.l7).getAppContext(), aLambdaS0S5320000_11.s0, aLambdaS0S5320000_11.s2, aLambdaS0S5320000_11.s1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) aLambdaS0S5320000_11.l6), aLambdaS0S5320000_11.s4, aLambdaS0S5320000_11.z9, aLambdaS0S5320000_11.z8);
        ((ForeBackgroundService) ((com.tt.miniapp.business.route.MiniAppAppRouterServiceImpl) aLambdaS0S5320000_11.l7).getAppContext().getService(ForeBackgroundService.class)).pauseBackgroundOverLimitTimeStrategy();
        LiveCastController.INSTANCE.pauseLiveCastManual(aLambdaS0S5320000_11.s0);
        ((ExtendOperateListener) aLambdaS0S5320000_11.l5).onCompleted(ExtendOperateResult.Companion.createOK());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S5320000_11(String str, String str2, MiniAppAppRouterServiceImpl miniAppAppRouterServiceImpl, String str3, String str4, String str5, JSONObject jSONObject, String str6, boolean z, boolean z2, ExtendOperateListener<NavigateToMiniAppError> extendOperateListener) {
        super(0);
        this.$t = extendOperateListener;
        this.s3 = str;
        this.l7 = str2;
        this.s0 = miniAppAppRouterServiceImpl;
        this.s2 = str3;
        this.s1 = str4;
        this.l6 = str5;
        this.s4 = jSONObject;
        this.z9 = str6;
        this.z8 = z;
        this.l5 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S5320000_11(String str, String str2, com.tt.miniapp.business.route.MiniAppAppRouterServiceImpl miniAppAppRouterServiceImpl, String str3, String str4, String str5, JSONObject jSONObject, String str6, boolean z, boolean z2, ExtendOperateListener<com.bytedance.bdp.appbase.approute.contextservice.entity.NavigateToMiniAppError> extendOperateListener) {
        super(0);
        this.$t = extendOperateListener;
        this.s3 = str;
        this.l7 = str2;
        this.s0 = miniAppAppRouterServiceImpl;
        this.s2 = str3;
        this.s1 = str4;
        this.l6 = str5;
        this.s4 = jSONObject;
        this.z9 = str6;
        this.z8 = z;
        this.l5 = z2;
    }
}
