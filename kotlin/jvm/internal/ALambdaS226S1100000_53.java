package kotlin.jvm.internal;

import com.bytedance.bdp.app.miniapp.core.appinst.MiniAppStatusListenerIpc;
import com.bytedance.bdp.app.miniapp.core.appinst.MiniAppStatusListenerStub;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes50.dex */
public class ALambdaS226S1100000_53 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS226S1100000_53 aLambdaS226S1100000_53) {
        MiniAppStatusListenerIpc miniAppStatusListenerIpcLIZ = ((MiniAppStatusListenerStub) aLambdaS226S1100000_53.l1).LIZ();
        if (miniAppStatusListenerIpcLIZ != null) {
            miniAppStatusListenerIpcLIZ.onAppFallback(((MiniAppStatusListenerStub) aLambdaS226S1100000_53.l1).LIZ, aLambdaS226S1100000_53.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS226S1100000_53 aLambdaS226S1100000_53) {
        com.bytedance.minigame.merge.app.miniapp.core.appinst.MiniAppStatusListenerIpc ipcInterface = ((com.bytedance.minigame.merge.app.miniapp.core.appinst.MiniAppStatusListenerStub) aLambdaS226S1100000_53.l1).getIpcInterface();
        if (ipcInterface != null) {
            ipcInterface.onAppFallback(((com.bytedance.minigame.merge.app.miniapp.core.appinst.MiniAppStatusListenerStub) aLambdaS226S1100000_53.l1).getAppId(), aLambdaS226S1100000_53.s0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS226S1100000_53(com.bytedance.minigame.merge.app.miniapp.core.appinst.MiniAppStatusListenerStub miniAppStatusListenerStub, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = miniAppStatusListenerStub;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS226S1100000_53(MiniAppStatusListenerStub miniAppStatusListenerStub, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = miniAppStatusListenerStub;
        this.s0 = str;
    }
}
