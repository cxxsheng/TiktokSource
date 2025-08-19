package com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter;

import X.AbstractC988070bi6;
import X.AbstractC992160boh;
import X.C1006730cCC;
import X.C980760bWJ;
import X.C988120biB;
import X.InterfaceC1006750cCE;
import X.InterfaceC985870beY;
import X.InterfaceC997190bwo;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.locallife.aweme.groupon.basic.ui.NearbyLongClickFrameLayout;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.GrouponFeedbackExperiment;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS1009S0100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2FeedbackPresent extends AbstractC992160boh {
    public final InterfaceC997190bwo n;
    public Function3<? super Float, ? super Float, ? super NearbyLongClickFrameLayout, Unit> o;
    public C1006730cCC p;

    @Override // X.AbstractC992160boh
    public final void LJII(C988120biB model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // X.AbstractC992160boh, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.AbstractC992160boh
    public final void LJIJ() {
        super.LJIJ();
        InterfaceC985870beY interfaceC985870beY = this.n.q0().LJIIJ;
        if (interfaceC985870beY != null) {
            interfaceC985870beY.LJJ(this.f);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2FeedbackPresent$initNearbyC2LongPressPresenter$1] */
    @Override // X.AbstractC992160boh
    public final void LJIIJJI(final View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (itemView instanceof NearbyLongClickFrameLayout) {
            this.p = new C1006730cCC(new InterfaceC1006750cCE() { // from class: com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2FeedbackPresent$initNearbyC2LongPressPresenter$1
                @Override // X.InterfaceC1006750cCE
                public final C980760bWJ LIZJ() {
                    return this.LIZ.j;
                }

                @Override // X.InterfaceC1006750cCE
                public final NearbyC2CardData getData() {
                    return this.LIZ.f;
                }

                @Override // X.InterfaceC1006750cCE
                public final Function1<Rect, Unit> LIZIZ() {
                    return new ALambdaS907S0100000_23(this.LIZ, 222);
                }

                @Override // X.InterfaceC1006750cCE
                public final Context getContext() {
                    Context context = this.LIZ.LJIIJ().getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    return context;
                }

                @Override // X.InterfaceC1006750cCE
                public final Fragment getFragment() {
                    return this.LIZ.c.q0().LJFF;
                }
            }, LJIIJ());
            ((NearbyLongClickFrameLayout) itemView).setOnLongClickListener(new Function4<Float, Float, Float, Float, Unit>() { // from class: com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2FeedbackPresent$initView$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2, Float f3, Float f4) {
                    Function3<? super Float, ? super Float, ? super NearbyLongClickFrameLayout, Unit> function3;
                    float fFloatValue = f.floatValue();
                    float fFloatValue2 = f2.floatValue();
                    float fFloatValue3 = f3.floatValue();
                    float fFloatValue4 = f4.floatValue();
                    if (this.this$0.n.getPageType() == NearbyPageType.TAB_NEARBY) {
                        NearbyC2FeedbackPresent nearbyC2FeedbackPresent = this.this$0;
                        C1006730cCC c1006730cCC = nearbyC2FeedbackPresent.p;
                        if (c1006730cCC != null) {
                            c1006730cCC.LIZIZ(fFloatValue3, fFloatValue4, nearbyC2FeedbackPresent.f);
                        }
                    } else {
                        Lazy lazy = GrouponFeedbackExperiment.LIZ;
                        if (GrouponFeedbackExperiment.LIZJ && (function3 = this.this$0.o) != null) {
                            function3.invoke(Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2), itemView);
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2FeedbackPresent(AbstractC988070bi6 viewHolder, InterfaceC997190bwo nearbyC2Context) {
        super(nearbyC2Context);
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        this.n = nearbyC2Context;
        this.o = new ALambdaS1009S0100000_23(this, 2);
    }
}
