package kotlin.jvm.internal;

import android.os.Bundle;
import com.bytedance.bdp.app.miniapp.core.appinst.MiniAppStatusListenerIpc;
import com.bytedance.bdp.app.miniapp.core.appinst.MiniAppStatusListenerStub;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes50.dex */
public class ALambdaS41S1201000_53 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public Object l1;
    public Object l2;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS41S1201000_53 aLambdaS41S1201000_53) {
        MiniAppStatusListenerIpc miniAppStatusListenerIpcLIZ = ((MiniAppStatusListenerStub) aLambdaS41S1201000_53.l2).LIZ();
        if (miniAppStatusListenerIpcLIZ != null) {
            miniAppStatusListenerIpcLIZ.onLaunchFinish(((MiniAppStatusListenerStub) aLambdaS41S1201000_53.l2).LIZ, aLambdaS41S1201000_53.i3, aLambdaS41S1201000_53.s0, (Bundle) aLambdaS41S1201000_53.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS41S1201000_53 aLambdaS41S1201000_53) {
        com.bytedance.minigame.merge.app.miniapp.core.appinst.MiniAppStatusListenerIpc ipcInterface = ((com.bytedance.minigame.merge.app.miniapp.core.appinst.MiniAppStatusListenerStub) aLambdaS41S1201000_53.l2).getIpcInterface();
        if (ipcInterface != null) {
            ipcInterface.onLaunchFinish(((com.bytedance.minigame.merge.app.miniapp.core.appinst.MiniAppStatusListenerStub) aLambdaS41S1201000_53.l2).getAppId(), aLambdaS41S1201000_53.i3, aLambdaS41S1201000_53.s0, (Bundle) aLambdaS41S1201000_53.l1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS41S1201000_53(MiniAppStatusListenerStub miniAppStatusListenerStub, int i, String str, Bundle bundle, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = miniAppStatusListenerStub;
        this.i3 = i;
        this.s0 = str;
        this.l1 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS41S1201000_53(com.bytedance.minigame.merge.app.miniapp.core.appinst.MiniAppStatusListenerStub miniAppStatusListenerStub, int i, String str, Bundle bundle, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = miniAppStatusListenerStub;
        this.i3 = i;
        this.s0 = str;
        this.l1 = bundle;
    }
}
