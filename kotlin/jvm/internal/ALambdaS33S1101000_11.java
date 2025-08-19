package kotlin.jvm.internal;

import X.C1783250wOe;
import X.InterfaceC492940JEr;
import android.app.Application;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.minigame.merge.launch.ui.MiniGameLaunchViewService;
import com.minigame.merge.miniapp.game.cloudgame.MiniGameCloudAbilityV2;
import com.minigame.merge.miniapp.mix.UnityPluginLoadingService;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.debug.remote.DebugEventHelper;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.debug.remote.RemoteDebugSocket;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.kernel.SwitcherReporter;
import com.tt.miniapp.kernel.SwitcherTipView;
import com.tt.miniapp.kernel.WebKernelSwitcherComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class ALambdaS33S1101000_11 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS33S1101000_11 aLambdaS33S1101000_11) {
        C1783250wOe c1783250wOe = ((UnityPluginLoadingService) aLambdaS33S1101000_11.l1).loadingView;
        if (c1783250wOe != null) {
            int i = aLambdaS33S1101000_11.i2;
            String str = aLambdaS33S1101000_11.s0;
            c1783250wOe.setProgress(i);
            c1783250wOe.setProgressText(str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS33S1101000_11 aLambdaS33S1101000_11) {
        int i = aLambdaS33S1101000_11.i2;
        if (i == 0) {
            ((MiniGameCloudAbilityV2) aLambdaS33S1101000_11.l1).LIZIZ();
        } else {
            final MiniGameCloudAbilityV2 miniGameCloudAbilityV2 = (MiniGameCloudAbilityV2) aLambdaS33S1101000_11.l1;
            String strValueOf = String.valueOf(i);
            String str = aLambdaS33S1101000_11.s0;
            if (str == null) {
                str = "";
            }
            ((MiniGameLaunchViewService) miniGameCloudAbilityV2.LIZ.getService(MiniGameLaunchViewService.class)).showGameLoadingFail(strValueOf, str, "重试", new InterfaceC492940JEr() { // from class: X.0J2i
                @Override // X.InterfaceC492940JEr
                public final void btnClick() {
                    Application applicationContext = miniGameCloudAbilityV2.LIZ.getApplicationContext();
                    String appId = miniGameCloudAbilityV2.LIZ.getAppInfo().getAppId();
                    Intrinsics.checkNotNull(appId);
                    SchemaInfo schemeInfo = miniGameCloudAbilityV2.LIZ.getAppInfo().getSchemeInfo();
                    Intrinsics.checkNotNull(schemeInfo);
                    C483820IrR.LJI(applicationContext, appId, schemeInfo.toSchema());
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS33S1101000_11 aLambdaS33S1101000_11) {
        Event.Builder builder = Event.builder("mp_life_customer_service_btn_click", (BdpAppContext) aLambdaS33S1101000_11.l1, null, null);
        builder.kv("result_type", "fail");
        builder.kv("err_code", Integer.valueOf(aLambdaS33S1101000_11.i2));
        builder.kv("err_msg", aLambdaS33S1101000_11.s0);
        builder.flush();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS33S1101000_11 aLambdaS33S1101000_11) {
        Event.Builder builder = Event.builder("mp_write_review_btn_click", (BdpAppContext) aLambdaS33S1101000_11.l1, null, null);
        builder.kv("order_id", aLambdaS33S1101000_11.s0);
        builder.kv("result_type", Integer.valueOf(aLambdaS33S1101000_11.i2));
        builder.kv("button_location", "review_prompt");
        builder.flush();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS33S1101000_11 aLambdaS33S1101000_11) {
        String str;
        Event.Builder builder = Event.builder("mp_review_prompt_close", (BdpAppContext) aLambdaS33S1101000_11.l1, null, null);
        builder.kv("order_id", aLambdaS33S1101000_11.s0);
        if (aLambdaS33S1101000_11.i2 == 1) {
            str = "click";
        } else {
            str = "auto";
        }
        builder.kv("close_type", str);
        builder.flush();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS33S1101000_11 aLambdaS33S1101000_11) throws NumberFormatException {
        int iOrdinal;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        RemoteDebugSocket remoteDebugSocket = (RemoteDebugSocket) aLambdaS33S1101000_11.l1;
        long j = jElapsedRealtime - remoteDebugSocket.mStartOpenDebugTs;
        boolean isInLocalNetwork = ((RemoteDebugManager) remoteDebugSocket.mAppContext.getService(RemoteDebugManager.class)).getIsInLocalNetwork();
        RemoteDebugSocket remoteDebugSocket2 = (RemoteDebugSocket) aLambdaS33S1101000_11.l1;
        BdpAppContext bdpAppContext = remoteDebugSocket2.mAppContext;
        String str = aLambdaS33S1101000_11.s0;
        int i = aLambdaS33S1101000_11.i2;
        String strName = remoteDebugSocket2.mStatus.name();
        RemoteDebugSocket.WebSocketStatus webSocketStatus = ((RemoteDebugSocket) aLambdaS33S1101000_11.l1).mWebSocketStatus;
        if (webSocketStatus != null) {
            iOrdinal = webSocketStatus.ordinal();
        } else {
            iOrdinal = -1;
        }
        RemoteDebugSocket remoteDebugSocket3 = (RemoteDebugSocket) aLambdaS33S1101000_11.l1;
        DebugEventHelper.mpRemoteDebugRetry(bdpAppContext, str, j, i, strName, iOrdinal, remoteDebugSocket3.mIdeDebugUrl, isInLocalNetwork, remoteDebugSocket3.mIsServerSwitch);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS33S1101000_11 aLambdaS33S1101000_11) {
        FragmentActivity currentNotFinishedActivity;
        SwitcherTipView switcherTipView = (SwitcherTipView) ((WebKernelSwitcherComponent) aLambdaS33S1101000_11.l1).rootView;
        if (switcherTipView != null) {
            switcherTipView.dismiss();
        }
        WebKernelSwitcherComponent webKernelSwitcherComponent = (WebKernelSwitcherComponent) aLambdaS33S1101000_11.l1;
        if (webKernelSwitcherComponent.hasClickToast) {
            SwitcherReporter.INSTANCE.reportTTWebViewResult(webKernelSwitcherComponent.getMiniAppContext(), 0, aLambdaS33S1101000_11.i2, aLambdaS33S1101000_11.s0);
        }
        WebKernelSwitcherComponent webKernelSwitcherComponent2 = (WebKernelSwitcherComponent) aLambdaS33S1101000_11.l1;
        if (webKernelSwitcherComponent2.isForeground && (currentNotFinishedActivity = webKernelSwitcherComponent2.getMiniAppContext().getCurrentNotFinishedActivity()) != null) {
            WebKernelSwitcherComponent webKernelSwitcherComponent3 = (WebKernelSwitcherComponent) aLambdaS33S1101000_11.l1;
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            String string = webKernelSwitcherComponent3.getMiniAppContext().getApplicationContext().getString(R.string.__res_0x7f115af7);
            Intrinsics.checkNotNullExpressionValue(string, "miniAppContext.applicati…icroapp_m_switcher_error)");
            duxToastV2.LJFF(currentNotFinishedActivity, new DuxToastContent.DuxToastTextContent(string), null, new DuxToastCenterLocation(0, 0), 3000, false, false, false);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S1101000_11(BdpAppContext bdpAppContext, int i, String str, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = bdpAppContext;
        this.i2 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S1101000_11(RemoteDebugSocket remoteDebugSocket, String str, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = remoteDebugSocket;
        this.s0 = str;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S1101000_11(BdpAppContext bdpAppContext, String str, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = bdpAppContext;
        this.s0 = str;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S1101000_11(UnityPluginLoadingService unityPluginLoadingService, int i, String str, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = unityPluginLoadingService;
        this.i2 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S1101000_11(WebKernelSwitcherComponent webKernelSwitcherComponent, int i, String str, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = webKernelSwitcherComponent;
        this.i2 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S1101000_11(int i, MiniGameCloudAbilityV2 miniGameCloudAbilityV2, String str, int i2) {
        super(0);
        this.$t = i2;
        this.i2 = i;
        this.l1 = miniGameCloudAbilityV2;
        this.s0 = str;
    }
}
