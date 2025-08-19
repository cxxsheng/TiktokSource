package kotlin.jvm.internal;

import android.os.Bundle;
import com.tt.miniapphost.process.callback.IpcCallbackManagerProxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes4.dex */
public class ALambdaS10S0111000_11 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l0;
    public boolean z1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS10S0111000_11 aLambdaS10S0111000_11) {
        IpcCallbackManagerProxy.getInstance().handleIpcCallBack(aLambdaS10S0111000_11.i2, (Bundle) aLambdaS10S0111000_11.l0);
        if (aLambdaS10S0111000_11.z1) {
            IpcCallbackManagerProxy.getInstance().unregisterIpcCallback(aLambdaS10S0111000_11.i2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS10S0111000_11 aLambdaS10S0111000_11) {
        IpcCallbackManagerProxy.getInstance().handleIpcCallBack(aLambdaS10S0111000_11.i2, (Bundle) aLambdaS10S0111000_11.l0);
        if (aLambdaS10S0111000_11.z1) {
            IpcCallbackManagerProxy.getInstance().unregisterIpcCallback(aLambdaS10S0111000_11.i2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S0111000_11(int i, Bundle bundle, boolean z, int i2) {
        super(0);
        this.$t = i2;
        this.i2 = i;
        this.l0 = bundle;
        this.z1 = z;
    }
}
