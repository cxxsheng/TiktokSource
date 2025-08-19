package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.im.service.sessionlist.IBusinessSessionProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes47.dex */
public class ALambdaS409S0000000_50 extends Lambda implements Function1 {
    public final int $t;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS409S0000000_50(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS409S0000000_50 aLambdaS409S0000000_50, Object obj) {
        IBusinessSessionProxy iBusinessSessionProxy = (IBusinessSessionProxy) obj;
        if (iBusinessSessionProxy != null) {
            IMLog.i("clearUnRead");
            iBusinessSessionProxy.clearUnRead();
        } else {
            IMLog.LIZJ("business session clearUnRead service==null");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS409S0000000_50 aLambdaS409S0000000_50, Object obj) {
        IBusinessSessionProxy iBusinessSessionProxy = (IBusinessSessionProxy) obj;
        if (iBusinessSessionProxy != null) {
            IMLog.i("clearUnRead");
            iBusinessSessionProxy.clearUnRead();
        } else {
            IMLog.LIZJ("business session clearUnRead service==null");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS409S0000000_50 aLambdaS409S0000000_50, Object obj) {
        IBusinessSessionProxy iBusinessSessionProxy = (IBusinessSessionProxy) obj;
        if (iBusinessSessionProxy != null) {
            IMLog.i("business session onLogout, load success");
            iBusinessSessionProxy.onLogout();
        } else {
            IMLog.LIZJ("business session onLogout service==null");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS409S0000000_50 aLambdaS409S0000000_50, Object obj) {
        IBusinessSessionProxy iBusinessSessionProxy = (IBusinessSessionProxy) obj;
        if (iBusinessSessionProxy != null) {
            IMLog.i("business session onLogout, load success");
            iBusinessSessionProxy.onLogout();
        } else {
            IMLog.LIZJ("business session onLogout service==null");
        }
        return Unit.INSTANCE;
    }
}
