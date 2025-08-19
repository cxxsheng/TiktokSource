package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component;

import X.C0LZX;
import X.C0ME3;
import X.C0MEN;
import X.C0MEO;
import X.C0MEQ;
import X.C0MER;
import X.C1B63;
import X.C1B8J;
import X.C507840Jp5;
import X.InterfaceC551120Lch;
import X.InterfaceC552180LeP;
import android.os.Bundle;
import android.view.View;
import com.bytedance.dux.toast.PopupToast;
import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.C2ComposerImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.diff.C2FeedPayloads;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS1000S0100000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes6.dex */
public final class RefreshRecallHistoryComponent extends C1B8J {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 87));
    public final Aweme c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final C0MEO g;
    public PopupToast h;
    public int i;
    public InterfaceC551120Lch j;
    public boolean k;

    public final C0MEN LJJIIJZLJL() {
        return (C0MEN) this.d.getValue();
    }

    public final void LJJIIZI() {
        if (LJIILIIL().getDataContext().remove(this.c)) {
            C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
            if (c1b63 != null) {
                c1b63.LJ();
            }
            this.i = -1;
            LJJIIJZLJL().f = false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0MEO] */
    public RefreshRecallHistoryComponent() {
        Aweme aweme = new Aweme();
        aweme.putOtherParams("IS_C2_RECALL_DIVIDER", Boolean.TRUE);
        aweme.putOtherParams("C2_MODEL", new C2Model() { // from class: X.0abG
            @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
            public final C2FeedPayloads changePayload(C2Model c2Model) {
                return C2Model.DefaultImpls.changePayload(this, c2Model);
            }

            @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
            public final boolean areContentsTheSame(C2Model c2Model, C2Model c2Model2) {
                if ((c2Model instanceof C945390abG) && (c2Model2 instanceof C945390abG)) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
            public final boolean areItemsTheSame(C2Model c2Model, C2Model c2Model2) {
                if ((c2Model instanceof C945390abG) && (c2Model2 instanceof C945390abG)) {
                    return true;
                }
                return false;
            }
        });
        this.c = aweme;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 88));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 89));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 86));
        this.g = new Runnable() { // from class: X.0MEO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJJIIZI();
            }
        };
        this.i = -1;
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C2Feed c2Feed = (C2Feed) this.f.getValue();
        if (c2Feed != null) {
            c2Feed.addCard(new C0MER(LJIILIIL()));
        }
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        Intrinsics.checkNotNull(c0me3LJIILIIL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.c2page.impl.newarchitecture.C2ComposerImpl");
        C2FeedAbsFlow<? extends InterfaceC551120Lch, ? extends Object, ? extends FlowAwemeSet> c2FeedAbsFlowLJI = ((C2ComposerImpl) c0me3LJIILIIL).LJI();
        final ALambdaS1000S0100000_13 aLambdaS1000S0100000_13 = new ALambdaS1000S0100000_13(this, 0);
        c2FeedAbsFlowLJI.getClass();
        c2FeedAbsFlowLJI.Il1(new InterfaceC552180LeP<InterfaceC551120Lch, Object, FlowAwemeSet>() { // from class: X.0Le0
            @Override // X.InterfaceC552180LeP
            public final void onRequestFailed(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.InterfaceC552180LeP
            public final void beforeRequest(C2FeedAbsFlow<InterfaceC551120Lch, Object, FlowAwemeSet> c2FeedAbsFlow, InterfaceC551120Lch interfaceC551120Lch) {
                C551130Lci.LIZIZ(c2FeedAbsFlow, interfaceC551120Lch);
            }

            @Override // X.InterfaceC552180LeP
            public final void afterLoadMoreSuccess(C2FeedAbsFlow<InterfaceC551120Lch, Object, FlowAwemeSet> flow, List<Aweme> list) {
                Intrinsics.checkNotNullParameter(flow, "flow");
            }

            @Override // X.InterfaceC552180LeP
            public final void afterRefreshSuccess(C2FeedAbsFlow<InterfaceC551120Lch, Object, FlowAwemeSet> flow, List<Aweme> list) {
                Intrinsics.checkNotNullParameter(flow, "flow");
            }

            @Override // X.InterfaceC552180LeP
            public final void beforeLoadMoreSuccess(C2FeedAbsFlow<InterfaceC551120Lch, Object, FlowAwemeSet> flow, List<Aweme> list) {
                Intrinsics.checkNotNullParameter(flow, "flow");
            }

            @Override // X.InterfaceC552180LeP
            public final void beforeRefreshSuccess(C2FeedAbsFlow<InterfaceC551120Lch, Object, FlowAwemeSet> flow, List<Aweme> list) {
                Intrinsics.checkNotNullParameter(flow, "flow");
            }

            @Override // X.InterfaceC552180LeP
            public final void afterRequest(InterfaceC551120Lch interfaceC551120Lch, C2FeedAbsFlow<InterfaceC551120Lch, Object, FlowAwemeSet> c2FeedAbsFlow, Object obj) {
                C551130Lci.LIZ(c2FeedAbsFlow, interfaceC551120Lch);
            }

            @Override // X.InterfaceC552180LeP
            public final void processNewResponse(Object obj, C2FeedAbsFlow<InterfaceC551120Lch, Object, FlowAwemeSet> flow, InterfaceC551120Lch requestParams) {
                Intrinsics.checkNotNullParameter(flow, "flow");
                Intrinsics.checkNotNullParameter(requestParams, "requestParams");
                aLambdaS1000S0100000_13.invoke(obj, flow, requestParams);
            }
        });
        c2FeedAbsFlowLJI.Ql1(new ALambdaS897S0100000_13(this, 84));
        c2FeedAbsFlowLJI.ol1().observe(LJIILIIL().getFragment(), new C507840Jp5(new ALambdaS897S0100000_13(this, 85)));
        C0ME3 c0me3LJIILIIL2 = LJIILIIL();
        c0me3LJIILIIL2.WE0(Reflection.getOrCreateKotlinClass(C0LZX.class), c0me3LJIILIIL2.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS897S0100000_13(this, 86));
        C0ME3 c0me3LJIILIIL3 = LJIILIIL();
        c0me3LJIILIIL3.WE0(Reflection.getOrCreateKotlinClass(C0MEQ.class), c0me3LJIILIIL3.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS897S0100000_13(this, 87));
    }
}
