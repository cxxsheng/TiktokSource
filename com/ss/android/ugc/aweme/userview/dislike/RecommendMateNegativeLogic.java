package com.ss.android.ugc.aweme.userview.dislike;

import X.AbstractC19374310kE;
import X.C1232390i4A;
import X.C19357310hU;
import X.C19357610hX;
import X.C19358010hb;
import X.C19358110hc;
import X.C19368510jI;
import X.C556160Lkp;
import X.InterfaceC1406270mac;
import X.InterfaceC19357510hW;
import X.InterfaceC19371110ji;
import Y.AObjectS175S0100000_38;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS451S0000000_38;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes33.dex */
public final class RecommendMateNegativeLogic extends AbstractC19374310kE<C19358010hb, C19358110hc, C19357310hU> implements InterfaceC19371110ji {
    public InterfaceC19357510hW LJFF;
    public Function2<? super C19358110hc, ? super Function1<? super C19358110hc, Unit>, Unit> LJI;
    public boolean LJII;
    public final AObjectS175S0100000_38 LJIIIIZZ;

    @Override // X.InterfaceC19374610kH
    public final void onCreate() {
        EventBusWrapper.register(this);
        C556160Lkp.LIZ.LJJJIL(this.LJIIIIZZ);
    }

    @Override // X.AbstractC19374310kE, X.InterfaceC19374610kH
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
        C556160Lkp.LIZ.LJJIJIIJIL(this.LJIIIIZZ);
    }

    @Override // X.InterfaceC19371110ji
    public final void LIZLLL() {
        C19358110hc c19358110hcLJII = LJII();
        if (c19358110hcLJII == null) {
            return;
        }
        this.LJI.invoke(c19358110hcLJII, new ALambdaS511S0200000_38(c19358110hcLJII.LIZ, this, 165));
    }

    @Override // X.InterfaceC19374610kH
    public final void LIZIZ(InterfaceC1406270mac interfaceC1406270mac) {
        LJIIIIZZ(new ALambdaS922S0100000_38((C19358110hc) interfaceC1406270mac, 970));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEventDislike(C1232390i4A event) {
        String uid;
        User user;
        Intrinsics.checkNotNullParameter(event, "event");
        User user2 = event.LIZ;
        String uid2 = null;
        if (user2 != null) {
            uid = user2.getUid();
        } else {
            uid = null;
        }
        C19358110hc c19358110hcLJII = LJII();
        if (c19358110hcLJII != null && (user = c19358110hcLJII.LIZ) != null) {
            uid2 = user.getUid();
        }
        if (Intrinsics.areEqual(uid, uid2) && !this.LJII) {
            this.LJII = true;
            InterfaceC19357510hW interfaceC19357510hW = this.LJFF;
            if (interfaceC19357510hW != null) {
                interfaceC19357510hW.LIZJ(true, false);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEventFollowUnMateDislike(C19357610hX event) {
        String uid;
        User user;
        Intrinsics.checkNotNullParameter(event, "event");
        User user2 = event.LIZ;
        String uid2 = null;
        if (user2 != null) {
            uid = user2.getUid();
        } else {
            uid = null;
        }
        C19358110hc c19358110hcLJII = LJII();
        if (c19358110hcLJII != null && (user = c19358110hcLJII.LIZ) != null) {
            uid2 = user.getUid();
        }
        if (Intrinsics.areEqual(uid, uid2) && !this.LJII) {
            this.LJII = true;
            InterfaceC19357510hW interfaceC19357510hW = this.LJFF;
            if (interfaceC19357510hW != null) {
                interfaceC19357510hW.LIZJ(true, true);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendMateNegativeLogic(C19368510jI context, C19357310hU initConfig) {
        super(context, new C19358010hb(0), initConfig);
        AFLambdaS451S0000000_38 negativeActionInterceptor = AFLambdaS451S0000000_38.get$arr$(13);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(initConfig, "initConfig");
        Intrinsics.checkNotNullParameter(negativeActionInterceptor, "negativeActionInterceptor");
        this.LJFF = null;
        this.LJI = negativeActionInterceptor;
        this.LJIIIIZZ = new AObjectS175S0100000_38(this, 235);
    }
}
