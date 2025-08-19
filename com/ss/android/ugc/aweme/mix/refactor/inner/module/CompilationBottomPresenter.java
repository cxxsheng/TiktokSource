package com.ss.android.ugc.aweme.mix.refactor.inner.module;

import X.C1351460lAD;
import X.C1699210uD6;
import X.C2128408Fj;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.mix.model.MixVideoParam;
import com.ss.android.ugc.aweme.mix.refactor.param.CompilationPageParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes24.dex */
public final class CompilationBottomPresenter extends DetailFeedQPresenter<CompilationPageParam> {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        EventBusWrapper.unregister(this);
    }

    public final C1699210uD6 U() {
        return (C1699210uD6) this.b.getValue();
    }

    public final MixVideoParam V() {
        return ((CompilationPageParam) getDetailFeedContext().LJJIL()).getMixParam();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompilationBottomPresenter(IDetailFeedContext<CompilationPageParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 589));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 590));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 591));
    }

    @Subscribe
    public final void onReceiveDislikeAwemeEvent(C1351460lAD event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LJ;
        if ((i == 0 || i == QPresenterKt.getActivity(this).hashCode()) && CollectionsKt__CollectionsKt.arrayListOf(7, 8).contains(Integer.valueOf(event.LJFF))) {
            T(event.LIZ);
        }
    }

    public final void T(boolean z) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        if (z) {
            C2128408Fj.LIZ(getView().getAlpha(), 0.0f, getView());
            View view = getView();
            if ((view instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view) != null) {
                ViewExtensionsKt.setEnable(viewGroup2, false);
                return;
            }
            return;
        }
        C2128408Fj.LIZ(getView().getAlpha(), 1.0f, getView());
        View view2 = getView();
        if (!(view2 instanceof ViewGroup) || (viewGroup = (ViewGroup) view2) == null) {
            return;
        }
        ViewExtensionsKt.setEnable(viewGroup, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00e3  */
    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onFirstBind(com.ss.android.ugc.aweme.kiwi.model.QModel r7) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mix.refactor.inner.module.CompilationBottomPresenter.onFirstBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }
}
