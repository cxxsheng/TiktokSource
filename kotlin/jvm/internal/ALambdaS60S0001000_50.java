package kotlin.jvm.internal;

import com.bytedance.android.bst.impl.boundview.BSTNode;
import com.ss.android.ugc.aweme.im.service.sessionlist.IBusinessSessionProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes47.dex */
public class ALambdaS60S0001000_50 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS60S0001000_50(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS60S0001000_50 aLambdaS60S0001000_50, Object obj) {
        boolean z;
        if (((BSTNode) obj).LJIIZILJ.LIZLLL == aLambdaS60S0001000_50.i0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS60S0001000_50 aLambdaS60S0001000_50, Object obj) {
        IBusinessSessionProxy iBusinessSessionProxy = (IBusinessSessionProxy) obj;
        if (iBusinessSessionProxy != null) {
            IMLog.i("business session load success");
            iBusinessSessionProxy.load(aLambdaS60S0001000_50.i0);
        } else {
            IMLog.LIZJ("business session load failed");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS60S0001000_50 aLambdaS60S0001000_50, Object obj) {
        IBusinessSessionProxy iBusinessSessionProxy = (IBusinessSessionProxy) obj;
        if (iBusinessSessionProxy != null) {
            IMLog.i("business session load success");
            iBusinessSessionProxy.load(aLambdaS60S0001000_50.i0);
        } else {
            IMLog.LIZJ("business session load failed");
        }
        return Unit.INSTANCE;
    }
}
