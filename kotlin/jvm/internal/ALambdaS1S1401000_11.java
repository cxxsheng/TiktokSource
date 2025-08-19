package kotlin.jvm.internal;

import android.os.Bundle;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.minigame.merge.app.minigame.live.ipc.binder.MainGameIpcProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes4.dex */
public class ALambdaS1S1401000_11 extends Lambda implements Function1 {
    public final int $t;
    public int i5;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S1401000_11 aLambdaS1S1401000_11, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((Bundle) aLambdaS1S1401000_11.l3).putBoolean("live_agreement", true);
            BdpPool.execute(new ALambdaS285S0300000_11((MainGameIpcProvider) aLambdaS1S1401000_11.l4, (MainGameIpcProvider) aLambdaS1S1401000_11.l3, (Bundle) aLambdaS1S1401000_11.l2, (IpcBaseCallback<Bundle>) 13));
        } else {
            ((IpcBaseCallback) aLambdaS1S1401000_11.l2).onResponse(aLambdaS1S1401000_11.i5, aLambdaS1S1401000_11.s0, (Bundle) aLambdaS1S1401000_11.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S1401000_11 aLambdaS1S1401000_11, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            BdpPool.execute(new ALambdaS285S0300000_11((MainGameIpcProvider) aLambdaS1S1401000_11.l4, (MainGameIpcProvider) aLambdaS1S1401000_11.l3, (Bundle) aLambdaS1S1401000_11.l2, (IpcBaseCallback<Bundle>) 14));
        } else {
            ((IpcBaseCallback) aLambdaS1S1401000_11.l2).onResponse(aLambdaS1S1401000_11.i5, aLambdaS1S1401000_11.s0, (Bundle) aLambdaS1S1401000_11.l1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S1401000_11(Bundle bundle, Bundle bundle2, IpcBaseCallback<Bundle> ipcBaseCallback, int i, String str, Bundle bundle3, MainGameIpcProvider mainGameIpcProvider) {
        super(1);
        this.$t = mainGameIpcProvider;
        this.l3 = bundle;
        this.l2 = bundle2;
        this.i5 = ipcBaseCallback;
        this.s0 = i;
        this.l1 = str;
        this.l4 = bundle3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S1401000_11(IpcBaseCallback ipcBaseCallback, IpcBaseCallback<Bundle> ipcBaseCallback2, int i, String str, Bundle bundle, MainGameIpcProvider mainGameIpcProvider, Bundle bundle2) {
        super(1);
        this.$t = bundle2;
        this.l2 = ipcBaseCallback;
        this.i5 = ipcBaseCallback2;
        this.s0 = i;
        this.l1 = str;
        this.l4 = bundle;
        this.l3 = mainGameIpcProvider;
    }
}
