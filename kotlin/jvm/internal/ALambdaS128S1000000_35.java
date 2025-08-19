package kotlin.jvm.internal;

import com.bytedance.bdp.appbase.ipc.HostProcessHelper;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider;
import com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import com.ss.android.ugc.aweme.player.ab.abs.PlayerAbDynamicOptionKeysExp;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes30.dex */
public class ALambdaS128S1000000_35 extends Lambda implements Function0 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS128S1000000_35 aLambdaS128S1000000_35) {
        ((MainHostIpcProvider) HostProcessHelper.getProvider(MainHostIpcProvider.class)).onMiniAppResume(aLambdaS128S1000000_35.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS128S1000000_35 aLambdaS128S1000000_35) {
        ((MainHostIpcProvider) HostProcessHelper.getProvider(MainHostIpcProvider.class)).onMiniAppStop(aLambdaS128S1000000_35.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS128S1000000_35 aLambdaS128S1000000_35) {
        IRouterDepend routerDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getRouterDepend();
        if (routerDepend != null) {
            routerDepend.handleAppbrandDisablePage(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), aLambdaS128S1000000_35.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS128S1000000_35 aLambdaS128S1000000_35) {
        PlayerAbDynamicOptionKeysExp.LIZ.getClass();
        Object value = PlayerAbDynamicOptionKeysExp.LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        String string = ((Keva) value).getString(aLambdaS128S1000000_35.s0, null);
        if (Intrinsics.areEqual(string, "--KEVA_EMPTY_OBJECT--")) {
            return null;
        }
        return string;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS128S1000000_35(String str, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
    }
}
