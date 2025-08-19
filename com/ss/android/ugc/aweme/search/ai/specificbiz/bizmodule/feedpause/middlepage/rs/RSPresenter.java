package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.rs;

import X.C1008403qB;
import X.C1201420hGD;
import X.C1201600hGV;
import X.C439001gX;
import X.C953603hL;
import Y.AObserverS235S0100000_1;
import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.search.ai.commonbiz.ui.LimitedHeightLinearLayout;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RSPresenter extends QPresenter {
    public final QUIManager a = new QUIManager();
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 392));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 391));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 390));
    public final AObserverS235S0100000_1 e = new AObserverS235S0100000_1(this, 34);

    public final C1201600hGV T() {
        return (C1201600hGV) this.b.getValue();
    }

    public final void U() {
        NextLiveData<Boolean> nextLiveData;
        C1201600hGV c1201600hGVT;
        MutableLiveData<C439001gX> mutableLiveData;
        C439001gX value;
        NextLiveData<Boolean> nextLiveData2;
        C1201600hGV c1201600hGVT2 = T();
        if (c1201600hGVT2 != null && (nextLiveData = c1201600hGVT2.f3059m) != null && Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE) && (c1201600hGVT = T()) != null && (mutableLiveData = c1201600hGVT.b) != null && (value = mutableLiveData.getValue()) != null) {
            C1201600hGV c1201600hGVT3 = T();
            if (c1201600hGVT3 != null && (nextLiveData2 = c1201600hGVT3.f3059m) != null) {
                nextLiveData2.removeObserver(this.e);
            }
            List<C1008403qB> listLIZJ = value.LIZJ();
            if (listLIZJ != null) {
                QUIManager qUIManager = this.a;
                AiRSRootModule aiRSRootModule = new AiRSRootModule(getView(), listLIZJ);
                Context context = getView().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                qUIManager.init(aiRSRootModule, context, getQContext().getUiManager().getFragment(), false);
                this.a.bind(AiRSRootModule.class, null);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        NextLiveData<Boolean> nextLiveData;
        MutableLiveData<C439001gX> mutableLiveData;
        C1201420hGD c1201420hGD;
        LimitedHeightLinearLayout limitedHeightLinearLayout = (LimitedHeightLinearLayout) this.d.getValue();
        if (limitedHeightLinearLayout != null) {
            limitedHeightLinearLayout.setMaxHeight((int) (ScreenUtils.getScreenHeight(getView().getContext()) * 0.2d));
        }
        AiRSViewModel aiRSViewModel = (AiRSViewModel) this.c.getValue();
        if (aiRSViewModel != null) {
            aiRSViewModel.a = T();
        }
        AiRSViewModel aiRSViewModel2 = (AiRSViewModel) this.c.getValue();
        if (aiRSViewModel2 != null) {
            C1201600hGV c1201600hGVT = T();
            if (c1201600hGVT != null) {
                c1201420hGD = c1201600hGVT.a;
            } else {
                c1201420hGD = null;
            }
            aiRSViewModel2.b = c1201420hGD;
        }
        C1201600hGV c1201600hGVT2 = T();
        if (c1201600hGVT2 != null && (mutableLiveData = c1201600hGVT2.b) != null) {
            mutableLiveData.observe(getQContext().lifecycleOwner(), new C953603hL(new Function1<C439001gX, Unit>() { // from class: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.rs.RSPresenter.onBind.1
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(X.C439001gX r7) {
                    /*
                        r6 = this;
                        X.01gX r7 = (X.C439001gX) r7
                        if (r7 == 0) goto L7f
                        boolean r0 = r7.LIZIZ()
                        if (r0 == 0) goto L7a
                        com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.rs.RSPresenter r0 = com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.rs.RSPresenter.this
                        X.0hGV r0 = r0.T()
                        if (r0 == 0) goto L4f
                        X.0hGD r0 = r0.a
                        if (r0 == 0) goto L4f
                        com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.FeedPauseFeedInfo r0 = r0.LJ
                        if (r0 == 0) goto L4f
                        kotlin.Lazy r0 = r0.LJII
                        java.lang.Object r0 = r0.getValue()
                        java.lang.ref.SoftReference r0 = (java.lang.ref.SoftReference) r0
                        if (r0 == 0) goto L4f
                        java.lang.Object r5 = r0.get()
                        android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
                        if (r5 == 0) goto L4f
                        com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.rs.RSPresenter r0 = com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.rs.RSPresenter.this
                        kotlin.Lazy r0 = r0.c
                        java.lang.Object r4 = r0.getValue()
                        com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.rs.AiRSViewModel r4 = (com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.rs.AiRSViewModel) r4
                        r3 = 0
                        if (r4 == 0) goto L4f
                        kotlin.Lazy r0 = r4.d
                        java.lang.Object r2 = r0.getValue()
                        X.0hEP r2 = (X.C1200300hEP) r2
                        kotlin.jvm.internal.ALambdaS910S0100000_26 r1 = new kotlin.jvm.internal.ALambdaS910S0100000_26
                        r0 = 330(0x14a, float:4.62E-43)
                        r1.<init>(r4, r0)
                        r2.LIZ(r5, r1, r3)
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        if (r0 != 0) goto L7a
                    L4f:
                        com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.rs.RSPresenter r0 = com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.rs.RSPresenter.this
                        X.0hGV r0 = r0.T()
                        if (r0 == 0) goto L7a
                        X.0hGD r0 = r0.a
                        if (r0 == 0) goto L7a
                        com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.FeedPauseFeedInfo r0 = r0.LJ
                        if (r0 == 0) goto L7a
                        com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.LIZIZ()
                        if (r0 == 0) goto L7a
                        java.lang.String r1 = r0.getUri()
                        if (r1 == 0) goto L7a
                        com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.rs.RSPresenter r0 = com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.rs.RSPresenter.this
                        kotlin.Lazy r0 = r0.c
                        java.lang.Object r0 = r0.getValue()
                        com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.rs.AiRSViewModel r0 = (com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.rs.AiRSViewModel) r0
                        if (r0 == 0) goto L7a
                        r0.Yk1(r1)
                    L7a:
                        com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.rs.RSPresenter r0 = com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.rs.RSPresenter.this
                        r0.U()
                    L7f:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.rs.RSPresenter.AnonymousClass1.invoke(java.lang.Object):java.lang.Object");
                }
            }));
        }
        C1201600hGV c1201600hGVT3 = T();
        if (c1201600hGVT3 != null && (nextLiveData = c1201600hGVT3.f3059m) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), this.e);
        }
    }
}
