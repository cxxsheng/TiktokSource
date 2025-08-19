package kotlin.jvm.internal;

import X.C0BUG;
import X.C1027220cjF;
import X.C1524170pem;
import X.C1531870prC;
import X.C1555340qT3;
import X.C1560290qb2;
import X.C1FZO;
import X.C2321321Fmx;
import X.C2343111Gh0;
import X.C2343121Gh1;
import X.C959560ay7;
import X.InterfaceC1554760qS7;
import android.app.Activity;
import android.util.LruCache;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.monitor.MonitorManager;
import com.bytedance.android.anniex.monitor.salamander.SLMonitorCompat;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.settings.model.GlobalConfigSettings;
import com.bytedance.ies.argus.plugin.PluginManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.iesgurd.core.ReqType;
import com.bytedance.iesgurd.model.RequestBodyUpdate;
import com.bytedance.iesgurd.request.UpdateRequest;
import com.bytedance.iesgurd.settings.GlobalSettingsManager;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.enterprise.rifle.EnterpriseRifleFactory;
import com.ss.android.ugc.aweme.live.lynx.LiveLocalLifeFullScreenLynxDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes26.dex */
public class ALambdaS126S1000000_31 extends Lambda implements Function0 {
    public final int $t;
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
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS126S1000000_31 aLambdaS126S1000000_31) {
        C1531870prC.LIZIZ = aLambdaS126S1000000_31.s0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS126S1000000_31 aLambdaS126S1000000_31) {
        return new LiveLocalLifeFullScreenLynxDialog(aLambdaS126S1000000_31.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS126S1000000_31 aLambdaS126S1000000_31) {
        return new com.bytedance.locallife.live.lynx.LiveLocalLifeFullScreenLynxDialog(aLambdaS126S1000000_31.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS126S1000000_31 aLambdaS126S1000000_31) {
        C1027220cjF.LIZIZ().runMallSubsidyNaRedirectPreTask(aLambdaS126S1000000_31.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS126S1000000_31 aLambdaS126S1000000_31) {
        LruCache<String, InterfaceC1554760qS7> lruCache = EnterpriseRifleFactory.LIZ;
        EnterpriseRifleFactory.LIZIZ(aLambdaS126S1000000_31.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS126S1000000_31 aLambdaS126S1000000_31) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("json recorded: ");
        sb.append(aLambdaS126S1000000_31.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS126S1000000_31 aLambdaS126S1000000_31) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[gecko probe] gecko settings request send,probe:");
        sb.append(aLambdaS126S1000000_31.s0);
        GeckoLogger.LIZ(StringBuilderCache.release(sb));
        GlobalConfigSettings globalConfigSettings = GlobalSettingsManager.LIZ;
        ReqType reqType = ReqType.PROBE;
        GlobalSettingsManager.LJII = aLambdaS126S1000000_31.s0;
        GlobalSettingsManager.LIZLLL(reqType, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS126S1000000_31 aLambdaS126S1000000_31) {
        MonitorManager.LIZIZ.remove(aLambdaS126S1000000_31.s0);
        MonitorManager.LIZJ.remove(aLambdaS126S1000000_31.s0);
        MonitorManager.LIZLLL.remove(aLambdaS126S1000000_31.s0);
        MonitorManager.LJ.remove(aLambdaS126S1000000_31.s0);
        MonitorManager.LJFF.remove(aLambdaS126S1000000_31.s0);
        MonitorManager.LJII.remove(aLambdaS126S1000000_31.s0);
        MonitorManager.LJIIIIZZ.remove(aLambdaS126S1000000_31.s0);
        MonitorManager.LJIIJ.remove(aLambdaS126S1000000_31.s0);
        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
        String str = aLambdaS126S1000000_31.s0;
        sLMonitorCompat.getClass();
        SLMonitorCompat.LJIIIIZZ(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS126S1000000_31 aLambdaS126S1000000_31) {
        String msg = aLambdaS126S1000000_31.s0;
        Intrinsics.checkNotNullParameter(msg, "msg");
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        View viewInflate = LayoutInflater.from(appMonitor.getCurrentActivity()).inflate(R.layout.__res_0x7f0d2248, (ViewGroup) null);
        PopupToast popupToast = new PopupToast(appMonitor.getCurrentActivity(), viewInflate);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.yf9)).setText(msg);
        popupToast.setShowOffset(0, -((C2343121Gh1.LJIILLIIL() - (C0BUG.LIZ() / 2)) - C1FZO.LIZJ(44)));
        popupToast.showToast(0, 0, 17, popupToast.getLENGTH_SHORT());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS126S1000000_31 aLambdaS126S1000000_31) {
        String str = aLambdaS126S1000000_31.s0;
        GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
        C1560290qb2.LIZIZ("after_random", str, geckoGlobalManagerInst.getAccessKeyDirs().keySet().toString());
        GeckoGlobalManager geckoGlobalManagerInst2 = GeckoGlobalManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst2, "GeckoGlobalManager.inst()");
        if (!geckoGlobalManagerInst2.isGeckoEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[gecko probe] gecko disable, request cancel, probe:");
            sb.append(aLambdaS126S1000000_31.s0);
            GeckoLogger.LIZ(StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[gecko probe] query request send,probe:");
            sb2.append(aLambdaS126S1000000_31.s0);
            GeckoLogger.LIZ(StringBuilderCache.release(sb2));
            RequestBodyUpdate requestBodyUpdate = new RequestBodyUpdate(ReqType.PROBE);
            requestBodyUpdate.initCustom();
            UpdateRequest updateRequest = new UpdateRequest(requestBodyUpdate);
            updateRequest.LIZ = aLambdaS126S1000000_31.s0;
            updateRequest.LJFF();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS126S1000000_31 aLambdaS126S1000000_31) {
        C959560ay7 c959560ay7;
        PluginManager value = PluginManager.LIZLLL.getValue();
        String str = aLambdaS126S1000000_31.s0;
        if (str == null || (c959560ay7 = value.LIZIZ.get(str)) == null) {
            c959560ay7 = value.LIZIZ.get("host");
            if (c959560ay7 != null) {
            }
            return new C1524170pem(2, 8, null, false, false);
        }
        C1524170pem c1524170pemLIZ = c959560ay7.LIZ();
        if (c1524170pemLIZ != null) {
            return c1524170pemLIZ;
        }
        return new C1524170pem(2, 8, null, false, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS126S1000000_31 aLambdaS126S1000000_31) {
        String msg = aLambdaS126S1000000_31.s0;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Activity currentActivity = LiveLifeSaaSUtil.LIZLLL().getCurrentActivity();
        View viewInflate = LayoutInflater.from(currentActivity).inflate(R.layout.__res_0x7f0d2d02, (ViewGroup) null);
        PopupToast popupToast = new PopupToast(currentActivity, viewInflate);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.yf9)).setText(msg);
        popupToast.setShowOffset(0, -((C2343111Gh0.LJIILLIIL() - (C1555340qT3.LIZ() / 2)) - C2321321Fmx.LIZJ(44)));
        popupToast.showToast(0, 0, 17, popupToast.getLENGTH_SHORT());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS126S1000000_31(String str, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
    }
}
