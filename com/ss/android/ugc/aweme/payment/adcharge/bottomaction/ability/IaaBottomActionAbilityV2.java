package com.ss.android.ugc.aweme.payment.adcharge.bottomaction.ability;

import X.C1670160tSF;
import X.C1684710tpi;
import X.C1694220u53;
import X.C1694230u54;
import X.C1695330u6q;
import X.C1CZ5;
import X.C960790b06;
import X.C960800b07;
import X.C964790b6Y;
import X.InterfaceC1685090tqK;
import X.InterfaceC1691260u0H;
import X.InterfaceC1691270u0I;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.payment.PaymentService;
import com.ss.android.ugc.aweme.payment.api.IPaymentService;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class IaaBottomActionAbilityV2 extends BaseIaaBottomActionAbility implements C1CZ5 {
    public InterfaceC1685090tqK h;
    public final Function1<Boolean, Unit> i;

    @Override // X.C1CZ5
    public final void LJLJJI(C1670160tSF params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.ability.BaseIaaBottomActionAbility
    public final void LJIILLIIL() {
        InterfaceC1685090tqK interfaceC1685090tqK = this.h;
        if (interfaceC1685090tqK != null) {
            interfaceC1685090tqK.LJJII(this);
        }
        this.h = null;
        super.LJIILLIIL();
    }

    @Override // X.C1CZ5
    public final void LJIJI() {
        Iterator<InterfaceC1691260u0H> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL();
        }
    }

    @Override // X.C1CZ5
    public final void LJIIJ(C960800b07 params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.C1CZ5
    public final void LJIILIIL(C1684710tpi params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.C1CZ5
    public final void LJIILJJIL(C1695330u6q paymentData) {
        Intrinsics.checkNotNullParameter(paymentData, "paymentData");
    }

    @Override // X.C1CZ5
    public final void LJJ(C1694230u54 params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.C1CZ5
    public final void LJJI(C1694220u53 params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.C1CZ5
    public final void LJJJLZIJ(C964790b6Y params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IaaBottomActionAbilityV2(IFeedBottomBtnAbility feedBottomActionAbility) {
        super(feedBottomActionAbility);
        Intrinsics.checkNotNullParameter(feedBottomActionAbility, "feedBottomActionAbility");
        this.i = new ALambdaS917S0100000_33(this, 508);
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.ability.BaseIaaBottomActionAbility
    public final void LIZLLL(Map<String, String> mobMap) {
        Intrinsics.checkNotNullParameter(mobMap, "mobMap");
        InterfaceC1685090tqK interfaceC1685090tqK = this.h;
        if (interfaceC1685090tqK != null) {
            interfaceC1685090tqK.LJJIII(mobMap, Boolean.TRUE, false, this.i);
        }
    }

    @Override // X.C1CZ5
    public final void LJI(Long l) {
        for (InterfaceC1691260u0H interfaceC1691260u0H : this.g) {
            if (interfaceC1691260u0H instanceof InterfaceC1691270u0I) {
                ((InterfaceC1691270u0I) interfaceC1691260u0H).LJI(l);
            }
        }
    }

    @Override // X.C1CZ5
    public final void LJFF(C1694220u53 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        for (InterfaceC1691260u0H interfaceC1691260u0H : this.g) {
            if (interfaceC1691260u0H instanceof InterfaceC1691270u0I) {
                ((InterfaceC1691270u0I) interfaceC1691260u0H).LJFF(params);
            }
        }
    }

    @Override // X.C1CZ5
    public final void LJII(C960790b06 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        for (InterfaceC1691260u0H interfaceC1691260u0H : this.g) {
            if (interfaceC1691260u0H instanceof InterfaceC1691270u0I) {
                ((InterfaceC1691270u0I) interfaceC1691260u0H).LJII(params);
            }
        }
    }

    public final void LJIJJLI(String eventName, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        InterfaceC1685090tqK interfaceC1685090tqK = this.h;
        if (interfaceC1685090tqK != null) {
            interfaceC1685090tqK.LIZIZ(eventName, map);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.ability.BaseIaaBottomActionAbility, X.AbstractC1691150u06
    public final void LIZIZ(QContext qContext, VideoItemParams videoItemParams, Aweme aweme) {
        String paymentEntranceKey;
        IPaymentService iPaymentServiceLJIILJJIL;
        FeedParam feedParamLJJ;
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.LIZIZ(qContext, videoItemParams, aweme);
        VideoItemParams videoItemParams2 = this.c;
        InterfaceC1685090tqK interfaceC1685090tqKLJI = null;
        if (videoItemParams2 != null && (feedParamLJJ = videoItemParams2.LJJ()) != null) {
            paymentEntranceKey = feedParamLJJ.getPaymentEntranceKey();
        } else {
            paymentEntranceKey = null;
        }
        Aweme aweme2 = this.b;
        if (aweme2 != null) {
            if (paymentEntranceKey != null && (iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL()) != null) {
                interfaceC1685090tqKLJI = iPaymentServiceLJIILJJIL.LJI(aweme2.getAid(), paymentEntranceKey);
            }
            this.h = interfaceC1685090tqKLJI;
            if (interfaceC1685090tqKLJI == null) {
                ALog.i("IaaBottomActionAbility", "asyncbind get paymentBusinessManager: return cuz no paymentBusinessManager");
                return;
            }
        }
        InterfaceC1685090tqK interfaceC1685090tqK = this.h;
        if (interfaceC1685090tqK != null) {
            interfaceC1685090tqK.LIZLLL(this);
        }
    }
}
