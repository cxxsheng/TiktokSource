package kotlin.jvm.internal;

import X.C1035603uZ;
import X.C1035703ua;
import X.C21032085r;
import X.C2208601BPj;
import X.C855560XaZ;
import android.content.Context;
import android.os.SystemClock;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.util.ToastUtil;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data.C2BottomTabEntranceShowStatusStore;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.anchor.impl.MarkAnchorServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.campaign.coin.alienation.activate.ActivateExtendUICreator;
import com.ss.android.ugc.campaign.coin.alienation.activate.ActivateExtendUIHandler;
import com.ss.android.ugc.campaign.coin.manager.CoinGlobalManager;
import com.ss.android.ugc.campaign.coin.pendant.CoinTempStateManager;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes12.dex */
public class ALambdaS30S0100100_1 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS30S0100100_1 aLambdaS30S0100100_1, Object obj) {
        ((HashMap) ((MarkAnchorServiceImpl) aLambdaS30S0100100_1.l0).LIZJ.getValue()).put(Long.valueOf(aLambdaS30S0100100_1.j1), (String) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS30S0100100_1 aLambdaS30S0100100_1, Object obj) {
        ((Function1) aLambdaS30S0100100_1.l0).invoke(obj);
        C2208601BPj c2208601BPj = C2208601BPj.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("async get config cost: ");
        sb.append(System.currentTimeMillis() - aLambdaS30S0100100_1.j1);
        sb.append(", config: ");
        sb.append(obj);
        c2208601BPj.LIZLLL("HomeOperationService", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS30S0100100_1 aLambdaS30S0100100_1, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = ((C855560XaZ) aLambdaS30S0100100_1.l0).LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isConfigReady = ");
        sb.append(zBooleanValue);
        sb.append(", cost = ");
        sb.append(SystemClock.uptimeMillis() - aLambdaS30S0100100_1.j1);
        ALog.d(str, StringBuilderCache.release(sb));
        C855560XaZ c855560XaZ = (C855560XaZ) aLambdaS30S0100100_1.l0;
        c855560XaZ.LJIIIIZZ = zBooleanValue;
        if (zBooleanValue) {
            MapModeKtxKt.runOnUiThread(c855560XaZ, 0L, new ALambdaS832S0100000_1(c855560XaZ, 115));
            if (!((C855560XaZ) aLambdaS30S0100100_1.l0).LIZLLL.isEmpty()) {
                ((Keva) C2BottomTabEntranceShowStatusStore.LIZ.getValue()).storeBoolean("c2_bottom_tab_entrance_show_status", true);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS30S0100100_1 aLambdaS30S0100100_1, Object obj) {
        Map track = (Map) obj;
        Intrinsics.checkNotNullParameter(track, "$this$track");
        String aid = ((DetailPagePanelParams) aLambdaS30S0100100_1.l0).getAweme().getAid();
        String str = "";
        if (aid == null) {
            aid = "";
        }
        track.put("group_id", aid);
        String authorUid = ((DetailPagePanelParams) aLambdaS30S0100100_1.l0).getAweme().getAuthorUid();
        if (authorUid != null) {
            str = authorUid;
        }
        track.put("author_id", str);
        track.put("aweme_type", String.valueOf(((DetailPagePanelParams) aLambdaS30S0100100_1.l0).getAweme().getAwemeType()));
        track.put("enter_from", "homepage_hot");
        track.put("duration", String.valueOf(aLambdaS30S0100100_1.j1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS30S0100100_1 aLambdaS30S0100100_1, Object obj) {
        String strLIZ;
        C1035603uZ c1035603uZ = (C1035603uZ) obj;
        if (c1035603uZ.LIZJ()) {
            ((ActivateExtendUICreator) aLambdaS30S0100100_1.l0).LIZIZ.LJIIJJI(true);
            CoinGlobalManager.LIZ().restartCoinTask(100L, true);
        } else {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            C1035703ua c1035703uaLIZ = c1035603uZ.LIZ();
            if (c1035703uaLIZ == null || (strLIZ = c1035703uaLIZ.LIZ()) == null) {
                strLIZ = "网络异常，请稍后重试";
            }
            ToastUtil.showToast(applicationContext, strLIZ);
        }
        C21032085r.LIZ(c1035603uZ.LIZIZ(), System.currentTimeMillis() - aLambdaS30S0100100_1.j1, "/aweme/ughun/incentive/pendant_activate/", "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS30S0100100_1 aLambdaS30S0100100_1, Object obj) {
        String strLIZ;
        C1035603uZ c1035603uZ = (C1035603uZ) obj;
        if (c1035603uZ.LIZJ()) {
            ((ActivateExtendUIHandler) aLambdaS30S0100100_1.l0).LJII.LJIIJJI(true);
            CoinGlobalManager.LIZ().restartCoinTask(100L, true);
            CoinTempStateManager.LIZIZ("extend");
        } else {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            C1035703ua c1035703uaLIZ = c1035603uZ.LIZ();
            if (c1035703uaLIZ == null || (strLIZ = c1035703uaLIZ.LIZ()) == null) {
                strLIZ = "网络异常，请稍后重试";
            }
            ToastUtil.showToast(applicationContext, strLIZ);
        }
        C21032085r.LIZ(c1035603uZ.LIZIZ(), System.currentTimeMillis() - aLambdaS30S0100100_1.j1, "/aweme/ughun/incentive/pendant_activate/", "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS30S0100100_1 aLambdaS30S0100100_1, Object obj) {
        Throwable th = (Throwable) obj;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finishGuideTask error:");
        sb.append(th.getMessage());
        campaignLogger.i("LoginGuideUIHandler", StringBuilderCache.release(sb));
        ToastUtil.showToast(AppContextManager.INSTANCE.getApplicationContext(), "网络异常，请稍后重试");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("request error: ");
        sb2.append(th.getMessage());
        C21032085r.LIZ(-1, System.currentTimeMillis() - aLambdaS30S0100100_1.j1, "/aweme/ughun/incentive/feed/guide", StringBuilderCache.release(sb2));
        ((EventMapBuilder) aLambdaS30S0100100_1.l0).appendParam("status", "fail");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("wallet_reward_status", ((EventMapBuilder) aLambdaS30S0100100_1.l0).builder(), "com.ss.android.ugc.campaign.coin.alienation.not_login_guide.LoginGuideUIHandler", "com.ss.android.ugc.campaign.coin.alienation.not_login_guide.LoginGuideUIHandler$interceptPendantClick$2$1$dispose$2", "invoke", "(Ljava/lang/Throwable;)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS30S0100100_1 aLambdaS30S0100100_1, Object obj) {
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), "网络异常，请稍后重试", null, null, 0, true, null, false, 220, null);
        ((Function0) aLambdaS30S0100100_1.l0).invoke();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request error: ");
        sb.append(((Throwable) obj).getMessage());
        C21032085r.LIZ(-1, System.currentTimeMillis() - aLambdaS30S0100100_1.j1, "/aweme/ug/incentive/luckyapi/v1/awemeug/big_luck_draw/task_done/", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S0100100_1(MarkAnchorServiceImpl markAnchorServiceImpl, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = markAnchorServiceImpl;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S0100100_1(DetailPagePanelParams detailPagePanelParams, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = detailPagePanelParams;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S0100100_1(ActivateExtendUICreator activateExtendUICreator, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = activateExtendUICreator;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S0100100_1(ActivateExtendUIHandler activateExtendUIHandler, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = activateExtendUIHandler;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0000: IPUT (r6 I:int), (r2 I:kotlin.jvm.internal.ALambdaS30S0100100_1) (LINE:50724864) kotlin.jvm.internal.ALambdaS30S0100100_1.$t int, block:B:2:0x0000 */
    public ALambdaS30S0100100_1(Function1 function1, Function1<Object, Unit> function12, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l0 = function1;
        this.j1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0000: IPUT (r6 I:int), (r2 I:kotlin.jvm.internal.ALambdaS30S0100100_1) (LINE:50790400) kotlin.jvm.internal.ALambdaS30S0100100_1.$t int, block:B:2:0x0000 */
    public ALambdaS30S0100100_1(Function0 function0, Function0<Unit> function02, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l0 = function0;
        this.j1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S0100100_1(C855560XaZ c855560XaZ, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = c855560XaZ;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S0100100_1(long j, EventMapBuilder eventMapBuilder, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = eventMapBuilder;
    }
}
