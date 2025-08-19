package kotlin.jvm.internal;

import X.AbstractC2395501IjJ;
import com.bytedance.bdp.app.miniapp.core.appinst.MiniAppStatusListenerIpc;
import com.bytedance.bdp.app.miniapp.core.appinst.MiniAppStatusListenerStub;
import com.bytedance.ies.nle.editor_jni.INLEMultiEditorDataSourceAdapter;
import com.bytedance.ies.nle.mediapublic.DefaultNLEMultiEditorPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes50.dex */
public class ALambdaS195S0101000_53 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS195S0101000_53 aLambdaS195S0101000_53) {
        DefaultNLEMultiEditorPlayer defaultNLEMultiEditorPlayer = (DefaultNLEMultiEditorPlayer) aLambdaS195S0101000_53.l0;
        INLEMultiEditorDataSourceAdapter iNLEMultiEditorDataSourceAdapter = defaultNLEMultiEditorPlayer.LIZ;
        if (iNLEMultiEditorDataSourceAdapter != null) {
            defaultNLEMultiEditorPlayer.LJIIJ(iNLEMultiEditorDataSourceAdapter, aLambdaS195S0101000_53.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS195S0101000_53 aLambdaS195S0101000_53) {
        ((AbstractC2395501IjJ) aLambdaS195S0101000_53.l0).LIZ(aLambdaS195S0101000_53.i1).preload();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS195S0101000_53 aLambdaS195S0101000_53) {
        MiniAppStatusListenerIpc miniAppStatusListenerIpcLIZ = ((MiniAppStatusListenerStub) aLambdaS195S0101000_53.l0).LIZ();
        if (miniAppStatusListenerIpcLIZ != null) {
            miniAppStatusListenerIpcLIZ.onAppExit(((MiniAppStatusListenerStub) aLambdaS195S0101000_53.l0).LIZ, aLambdaS195S0101000_53.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS195S0101000_53 aLambdaS195S0101000_53) {
        MiniAppStatusListenerIpc miniAppStatusListenerIpcLIZ = ((MiniAppStatusListenerStub) aLambdaS195S0101000_53.l0).LIZ();
        if (miniAppStatusListenerIpcLIZ != null) {
            miniAppStatusListenerIpcLIZ.onLaunchProgress(((MiniAppStatusListenerStub) aLambdaS195S0101000_53.l0).LIZ, aLambdaS195S0101000_53.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS195S0101000_53 aLambdaS195S0101000_53) {
        MiniAppStatusListenerIpc miniAppStatusListenerIpcLIZ = ((MiniAppStatusListenerStub) aLambdaS195S0101000_53.l0).LIZ();
        if (miniAppStatusListenerIpcLIZ != null) {
            miniAppStatusListenerIpcLIZ.onScreenStateChange(((MiniAppStatusListenerStub) aLambdaS195S0101000_53.l0).LIZ, aLambdaS195S0101000_53.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS195S0101000_53 aLambdaS195S0101000_53) {
        com.bytedance.minigame.merge.app.miniapp.core.appinst.MiniAppStatusListenerIpc ipcInterface = ((com.bytedance.minigame.merge.app.miniapp.core.appinst.MiniAppStatusListenerStub) aLambdaS195S0101000_53.l0).getIpcInterface();
        if (ipcInterface != null) {
            ipcInterface.onAppExit(((com.bytedance.minigame.merge.app.miniapp.core.appinst.MiniAppStatusListenerStub) aLambdaS195S0101000_53.l0).getAppId(), aLambdaS195S0101000_53.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS195S0101000_53 aLambdaS195S0101000_53) {
        com.bytedance.minigame.merge.app.miniapp.core.appinst.MiniAppStatusListenerIpc ipcInterface = ((com.bytedance.minigame.merge.app.miniapp.core.appinst.MiniAppStatusListenerStub) aLambdaS195S0101000_53.l0).getIpcInterface();
        if (ipcInterface != null) {
            ipcInterface.onLaunchProgress(((com.bytedance.minigame.merge.app.miniapp.core.appinst.MiniAppStatusListenerStub) aLambdaS195S0101000_53.l0).getAppId(), aLambdaS195S0101000_53.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS195S0101000_53 aLambdaS195S0101000_53) {
        com.bytedance.minigame.merge.app.miniapp.core.appinst.MiniAppStatusListenerIpc ipcInterface = ((com.bytedance.minigame.merge.app.miniapp.core.appinst.MiniAppStatusListenerStub) aLambdaS195S0101000_53.l0).getIpcInterface();
        if (ipcInterface != null) {
            ipcInterface.onScreenStateChange(((com.bytedance.minigame.merge.app.miniapp.core.appinst.MiniAppStatusListenerStub) aLambdaS195S0101000_53.l0).getAppId(), aLambdaS195S0101000_53.i1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS195S0101000_53(DefaultNLEMultiEditorPlayer defaultNLEMultiEditorPlayer, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = defaultNLEMultiEditorPlayer;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS195S0101000_53(MiniAppStatusListenerStub miniAppStatusListenerStub, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = miniAppStatusListenerStub;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS195S0101000_53(com.bytedance.minigame.merge.app.miniapp.core.appinst.MiniAppStatusListenerStub miniAppStatusListenerStub, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = miniAppStatusListenerStub;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS195S0101000_53(AbstractC2395501IjJ abstractC2395501IjJ, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = abstractC2395501IjJ;
        this.i1 = i;
    }
}
