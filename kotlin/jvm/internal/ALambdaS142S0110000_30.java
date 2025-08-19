package kotlin.jvm.internal;

import X.C07BP;
import X.C1470590oGM;
import X.C1476950oQc;
import X.C1673506aA;
import X.InterfaceC1472540oJV;
import Y.AObjectS509S0100000_30;
import com.bytedance.android.live.broadcastgame.opengame.panel.OpenPanel;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.openplatform.api.model.MemoryStatus;
import com.bytedance.android.live.openplatform.impl.miniappanchor.memory.MemoryContextService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes25.dex */
public class ALambdaS142S0110000_30 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS142S0110000_30 aLambdaS142S0110000_30) {
        ((OpenPanel) aLambdaS142S0110000_30.l0).updateConsumeEventState(aLambdaS142S0110000_30.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS142S0110000_30 aLambdaS142S0110000_30) {
        MemoryContextService memoryContextService = (MemoryContextService) aLambdaS142S0110000_30.l0;
        memoryContextService.a = MemoryStatus.LIZ(memoryContextService.a, aLambdaS142S0110000_30.z1 ? 1 : 0, 0, 0, 0, 14);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS142S0110000_30 aLambdaS142S0110000_30) {
        MemoryContextService memoryContextService = (MemoryContextService) aLambdaS142S0110000_30.l0;
        memoryContextService.a = MemoryStatus.LIZ(memoryContextService.a, 0, aLambdaS142S0110000_30.z1 ? 1 : 0, 0, 0, 13);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS142S0110000_30 aLambdaS142S0110000_30) {
        MemoryContextService memoryContextService = (MemoryContextService) aLambdaS142S0110000_30.l0;
        memoryContextService.a = MemoryStatus.LIZ(memoryContextService.a, 0, 0, 0, aLambdaS142S0110000_30.z1 ? 1 : 0, 7);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS142S0110000_30 aLambdaS142S0110000_30) {
        if (aLambdaS142S0110000_30.z1) {
            ToastUtil.centerToast(R.string.__res_0x7f11a653);
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11a651);
        }
        ((InterfaceC1472540oJV) aLambdaS142S0110000_30.l0).LIZ(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS142S0110000_30 aLambdaS142S0110000_30) {
        if (aLambdaS142S0110000_30.z1) {
            ((C1476950oQc) aLambdaS142S0110000_30.l0).LIZIZ();
        } else {
            C1673506aA.LJFF().LIZLLL(ToolbarButton.OPEN_PLATFORM_MINI_GAME, new C07BP(new Pair(Boolean.FALSE, new AObjectS509S0100000_30((C1476950oQc) aLambdaS142S0110000_30.l0, 4))));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS142S0110000_30 aLambdaS142S0110000_30) {
        MemoryContextService memoryContextService = (MemoryContextService) aLambdaS142S0110000_30.l0;
        memoryContextService.a = MemoryStatus.LIZ(memoryContextService.a, 0, 0, aLambdaS142S0110000_30.z1 ? 1 : 0, 0, 11);
        RxBus.LIZJ().LIZ(new Object() { // from class: X.0oHr
        });
        if (C1470590oGM.LIZ.getValue().LJIJI() == 2) {
            IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class);
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("show_live_data", Integer.valueOf(aLambdaS142S0110000_30.z1 ? 1 : 0));
            iBaseBrowserService.sendEventToAllJsBridges("onOpenPlatformDataChanged", jsonObject);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S0110000_30(boolean z, C1476950oQc c1476950oQc, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = c1476950oQc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S0110000_30(boolean z, InterfaceC1472540oJV interfaceC1472540oJV, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = interfaceC1472540oJV;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S0110000_30(OpenPanel openPanel, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = openPanel;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S0110000_30(MemoryContextService memoryContextService, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = memoryContextService;
        this.z1 = z;
    }
}
