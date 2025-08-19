package com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter;

import X.C02TX;
import X.C0ME3;
import X.C14MT;
import X.C1B4T;
import X.C20292414Ln;
import X.C20293114Lu;
import X.C554400Lhz;
import Y.AObjectS182S0100000_46;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aweme.hangout.feed.context.PageContext;
import com.bytedance.ies.ugc.aweme.hangout.utils.HangoutUtilsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class C2PublishPresenter extends C14MT {
    public final C0ME3 g;
    public RecyclerView h;
    public final C20292414Ln i;
    public final BaseDataFlowViewModel<Aweme, C02TX>.a j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7682m;
    public boolean n;

    @Override // com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter.BaseFragmentPresenter
    public final void LLJLIL() {
        this.h = (RecyclerView) LLJL(R.id.cyz);
    }

    public final C20293114Lu LLJZ() {
        return (C20293114Lu) this.k.getValue();
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter.BaseFragmentPresenter
    public final void LLJJL() {
        LLJZ().bl1(getFragment(), new AObjectS182S0100000_46(this, 4));
    }

    public final void LLJZIJLIL(Aweme aweme) {
        C20292414Ln c20292414Ln = this.i;
        if (c20292414Ln != null) {
            BaseDataFlowViewModel.El1(c20292414Ln, new C554400Lhz(0, CollectionsKt__CollectionsKt.mutableListOf(aweme)));
        }
        C20292414Ln c20292414Ln2 = this.i;
        if (c20292414Ln2 != null) {
            c20292414Ln2.tl1();
        }
        RecyclerView recyclerView = this.h;
        if (recyclerView != null) {
            TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.1BEk
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    HangoutUtilsKt.LJIIJJI(this.a.h);
                }
            }, 200L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01e7  */
    @org.greenrobot.eventbus.Subscribe(priority = 1, sticky = true)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPublishStatus(X.C16EX r12) {
        /*
            Method dump skipped, instructions count: 697
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.C2PublishPresenter.onPublishStatus(X.16EX):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2PublishPresenter(PageContext pageContext, C0ME3 c2Context) {
        C20292414Ln c20292414Ln;
        super(pageContext);
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        this.g = c2Context;
        C1B4T c1b4tVl0 = c2Context.vl0();
        BaseDataFlowViewModel<T, K>.a aVar = (BaseDataFlowViewModel<T, K>.a) null;
        if (c1b4tVl0 instanceof C20292414Ln) {
            c20292414Ln = (C20292414Ln) c1b4tVl0;
        } else {
            c20292414Ln = null;
        }
        this.i = c20292414Ln;
        this.j = c20292414Ln != null ? c20292414Ln.f10126t : aVar;
        this.k = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS871S0100000_40(this, 28));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(15));
        this.f7682m = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(25));
    }
}
