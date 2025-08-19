package kotlin.jvm.internal;

import X.C0C1Q;
import X.C0C34;
import X.C0CG8;
import X.C300290Bj6;
import X.InterfaceC2267101Dhh;
import X.InterfaceC279550Aqk;
import X.InterfaceC300310Bj8;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.liveinteract.floatwindow.dialog.LinkmicOnlineFloatWindowRetainDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.XTabRoomCacheService;
import com.ss.android.ugc.aweme.ab.TabLiveDataLiveInitUnbindOpt;
import com.ss.android.ugc.aweme.live.Live;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* loaded from: classes52.dex */
public class ALambdaS74S0210000_6 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS74S0210000_6 aLambdaS74S0210000_6) throws JSONException {
        ((C300290Bj6) aLambdaS74S0210000_6.l1).LIZIZ(aLambdaS74S0210000_6.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS74S0210000_6 aLambdaS74S0210000_6) {
        if (aLambdaS74S0210000_6.z2) {
            C0C1Q.LJJJJJ.getClass();
            C0C1Q c0c1qLIZ = C0C34.LIZ();
            if (c0c1qLIZ != null) {
                c0c1qLIZ.LJFF(false, false, false, false, (C0CG8) aLambdaS74S0210000_6.l0);
            }
        } else {
            ((LinkmicOnlineFloatWindowRetainDialog) aLambdaS74S0210000_6.l1).getWindowShowHandler().invoke(Boolean.FALSE);
            Runnable runnable = ((LinkmicOnlineFloatWindowRetainDialog) aLambdaS74S0210000_6.l1).getRunnable();
            if (runnable != null) {
                runnable.run();
            }
            ((LinkmicOnlineFloatWindowRetainDialog) aLambdaS74S0210000_6.l1).dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS74S0210000_6 aLambdaS74S0210000_6) {
        InterfaceC2267101Dhh xTabRoomCacheService;
        MutableLiveData<Integer> dataUpdate;
        if (aLambdaS74S0210000_6.z2) {
            InterfaceC279550Aqk interfaceC279550Aqk = (InterfaceC279550Aqk) aLambdaS74S0210000_6.l1;
            if (interfaceC279550Aqk != null) {
                interfaceC279550Aqk.LIZIZ((List) aLambdaS74S0210000_6.l0);
            }
        } else if (TabLiveDataLiveInitUnbindOpt.LIZ()) {
            XTabRoomCacheService.INSTANCE.LIZIZ((List) aLambdaS74S0210000_6.l0);
        } else {
            ILiveService serviceWithoutInit = Live.getServiceWithoutInit();
            if (serviceWithoutInit != null && (xTabRoomCacheService = serviceWithoutInit.getXTabRoomCacheService()) != null) {
                xTabRoomCacheService.LIZIZ((List) aLambdaS74S0210000_6.l0);
            }
        }
        InterfaceC279550Aqk interfaceC279550Aqk2 = (InterfaceC279550Aqk) aLambdaS74S0210000_6.l1;
        if (interfaceC279550Aqk2 != null && (dataUpdate = interfaceC279550Aqk2.getDataUpdate()) != null) {
            dataUpdate.setValue(1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS74S0210000_6(boolean z, C0CG8 c0cg8, LinkmicOnlineFloatWindowRetainDialog linkmicOnlineFloatWindowRetainDialog, int i) {
        super(0);
        this.$t = i;
        this.z2 = z;
        this.l0 = c0cg8;
        this.l1 = linkmicOnlineFloatWindowRetainDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS74S0210000_6(boolean z, boolean z2, InterfaceC279550Aqk interfaceC279550Aqk, List<Room> list) {
        super(0);
        this.$t = list;
        this.z2 = z;
        this.l1 = z2;
        this.l0 = interfaceC279550Aqk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS74S0210000_6(C300290Bj6 c300290Bj6, boolean z, InterfaceC300310Bj8 interfaceC300310Bj8, int i) {
        super(0);
        this.$t = i;
        this.l1 = c300290Bj6;
        this.z2 = z;
    }
}
