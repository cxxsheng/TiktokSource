package kotlin.jvm.internal;

import X.C1823870xSA;
import X.InterfaceC1811290x7s;
import com.bytedance.android.xr.business.newlivecore.XrCallingCoreImpl;
import com.bytedance.android.xr.fusion.AvCallViewDelegate;
import com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.fusion.feedshare.model.XrFeedShareEndReason;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes31.dex */
public class ALambdaS20S0120000_36 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;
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
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS20S0120000_36 aLambdaS20S0120000_36) {
        C1823870xSA c1823870xSA = ((XrCallingCoreImpl) aLambdaS20S0120000_36.l0).y;
        if (c1823870xSA != null) {
            c1823870xSA.LIZLLL(aLambdaS20S0120000_36.z2, aLambdaS20S0120000_36.z1, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS20S0120000_36 aLambdaS20S0120000_36) {
        InterfaceC1811290x7s interfaceC1811290x7s = ((AvCallViewDelegate) aLambdaS20S0120000_36.l0).k4;
        if (interfaceC1811290x7s != null) {
            interfaceC1811290x7s.LIZ(aLambdaS20S0120000_36.z2, aLambdaS20S0120000_36.z1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS20S0120000_36 aLambdaS20S0120000_36) {
        XrFeedShareSceneManager.a.LJIJ(aLambdaS20S0120000_36.z1, false, aLambdaS20S0120000_36.z2, (XrFeedShareEndReason) aLambdaS20S0120000_36.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS20S0120000_36 aLambdaS20S0120000_36) {
        if (aLambdaS20S0120000_36.z1) {
            XrFeedShareSceneManager xrFeedShareSceneManager = XrFeedShareSceneManager.a;
            XrFeedShareSceneManager.x = true;
        }
        IXrFeedShareEventCallback iXrFeedShareEventCallback = XrFeedShareSceneManager.i;
        if (iXrFeedShareEventCallback != null) {
            iXrFeedShareEventCallback.onRequestPortrait(new ALambdaS20S0120000_36(aLambdaS20S0120000_36.z1, aLambdaS20S0120000_36.z2, (XrFeedShareEndReason) aLambdaS20S0120000_36.l0, 2));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S0120000_36(boolean z, boolean z2, XrFeedShareEndReason xrFeedShareEndReason, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.z2 = z2;
        this.l0 = xrFeedShareEndReason;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S0120000_36(AvCallViewDelegate avCallViewDelegate, boolean z, boolean z2, int i) {
        super(0);
        this.$t = i;
        this.l0 = avCallViewDelegate;
        this.z2 = z;
        this.z1 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S0120000_36(XrCallingCoreImpl xrCallingCoreImpl, boolean z, boolean z2, int i) {
        super(0);
        this.$t = i;
        this.l0 = xrCallingCoreImpl;
        this.z2 = z;
        this.z1 = z2;
    }
}
