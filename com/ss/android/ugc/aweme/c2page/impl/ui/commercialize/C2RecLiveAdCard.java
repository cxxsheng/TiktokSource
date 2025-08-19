package com.ss.android.ugc.aweme.c2page.impl.ui.commercialize;

import X.C1975207hj;
import X.C1B9D;
import X.C20286514Jg;
import X.C2204421B9h;
import X.C2204931BBg;
import X.C2205281BCp;
import X.InterfaceC2205021BBp;
import X.InterfaceC2205301BCr;
import Y.ACListenerS4S0300000_2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hotsoon.feed.ab.HotsoonC2ReplaceExp;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class C2RecLiveAdCard extends C2204421B9h {
    public final Lazy s;

    @Override // X.C2204421B9h, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public final String getMobCardName() {
        return "C2RecLiveAdCard";
    }

    @Override // X.C2204421B9h, X.C1B9W, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final boolean isMeetCondition(C2Model c2Model) {
        C1B9D c1b9d;
        Aweme aweme;
        if ((c2Model instanceof C1B9D) && (c1b9d = (C1B9D) c2Model) != null && (aweme = c1b9d.b) != null && aweme.getAwemeType() == 101 && C1975207hj.LIZ(aweme) && HotsoonC2ReplaceExp.LIZIZ()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2RecLiveAdCard(InterfaceC2205021BBp c2Context, C2204931BBg c2CardConfiguration) {
        super(c2Context, c2CardConfiguration);
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        Intrinsics.checkNotNullParameter(c2CardConfiguration, "c2CardConfiguration");
        this.s = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(146));
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public final void onViewAttachedToWindow(C2Model c2Model, C2ItemViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(c2Model, holder);
        ((InterfaceC2205301BCr) this.s.getValue()).LIZ(new C2205281BCp(c2Model, holder));
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public final void onViewDetachedFromWindow(C2Model c2Model, C2ItemViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(c2Model, holder);
        ((InterfaceC2205301BCr) this.s.getValue()).LIZJ(new C2205281BCp(c2Model, holder));
    }

    @Override // com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard, X.C1B9W, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
        super.onBindData(c2Model, c2ItemViewHolder);
        if (c2Model == null || c2ItemViewHolder == null) {
            return;
        }
        ((InterfaceC2205301BCr) this.s.getValue()).LIZIZ(new C2205281BCp(c2Model, c2ItemViewHolder), new ACListenerS4S0300000_2(this, c2Model, c2ItemViewHolder, 45));
        C20286514Jg.LIZIZ(c2Model, c2ItemViewHolder, true, new ACListenerS4S0300000_2(this, c2Model, c2ItemViewHolder, 46));
    }
}
