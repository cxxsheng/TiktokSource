package com.ss.android.ugc.aweme.sidebar.component;

import X.C0UT4;
import X.C0XF7;
import X.C849860XFl;
import X.C852090XOa;
import X.InterfaceC828980WXd;
import X.InterfaceC829820Wa9;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes14.dex */
public final class ProfileInviteCodeComponent extends C852090XOa {
    public final Lazy q;

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJIIJIL() {
        super.LJJIJIIJIL();
        EventBusWrapper.unregister(this);
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIL() {
        super.LJJIL();
        EventBusWrapper.register(this);
        GoldBoosterDowngradeImpl.LIZ().registerInviteCodeIDLXBridge();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final boolean LJIJJ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileInviteCodeComponent(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(610));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onHandleEvent(C0UT4 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII = LJJIII();
        if (interfaceC829820Wa9LJJIII != null) {
            interfaceC829820Wa9LJJIII.LJJLL(this.a.LIZJ);
        }
    }

    @Override // X.C852090XOa
    public final void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        String str = (String) this.q.getValue();
        if (str == null) {
            str = "";
        }
        if (interfaceC828980WXd != null) {
            LJJJJLI();
            interfaceC828980WXd.LJJLIIIJJIZ(null, str);
        }
    }
}
