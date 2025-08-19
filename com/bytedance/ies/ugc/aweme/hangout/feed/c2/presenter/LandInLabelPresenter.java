package com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter;

import X.C14M0;
import X.C20293114Lu;
import X.C20293314Lw;
import X.C391801Xl;
import Y.AObjectS177S0100000_40;
import com.bytedance.ies.ugc.aweme.hangout.feed.context.PageContext;
import com.bytedance.ies.ugc.aweme.hangout.settings.HangoutLandInLabelData;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class LandInLabelPresenter extends C14M0 {
    public final Lazy g;
    public final Lazy h;
    public Disposable i;

    @Override // com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter.BaseFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        Disposable disposable = this.i;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter.BaseFragmentPresenter
    public final void LLJJL() {
        ((C20293114Lu) this.g.getValue()).bl1(getFragment(), new AObjectS177S0100000_40(this, 13));
        ((C20293114Lu) this.g.getValue()).al1(getFragment(), new AObjectS177S0100000_40(this, 14));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandInLabelPresenter(PageContext pageContext) {
        super(pageContext);
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS871S0100000_40(this, 30));
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<HangoutLandInLabelData>() { // from class: com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.LandInLabelPresenter$config$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ HangoutLandInLabelData invoke() {
                HangoutLandInLabelData hangoutLandInLabelData = C391801Xl.LIZ;
                return C391801Xl.LIZ;
            }
        });
    }

    @Override // X.C14M0
    public final boolean LLJZ(boolean z, C20293314Lw params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return Intrinsics.areEqual(params.LIZIZ("enter_method", null), "click_trans_tab");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0061  */
    @Override // X.C14M0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJZIJLIL(boolean r12, X.C20293314Lw r13) {
        /*
            r11 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            com.bytedance.keva.Keva r0 = com.bytedance.ies.ugc.aweme.hangout.utils.HangoutUtilsKt.LIZ()
            java.lang.String r9 = "bubble_show_times"
            r8 = 0
            int r4 = r0.getInt(r9, r8)
            kotlin.Lazy r0 = r11.h
            java.lang.Object r0 = r0.getValue()
            com.bytedance.ies.ugc.aweme.hangout.settings.HangoutLandInLabelData r0 = (com.bytedance.ies.ugc.aweme.hangout.settings.HangoutLandInLabelData) r0
            int r0 = r0.getBubbleShowMaxNum()
            r1 = 0
            java.lang.String r7 = "last_bubble_show_time"
            if (r4 < r0) goto L45
            X.14L5 r10 = X.C14L5.LIZ
            kotlin.Lazy r0 = r11.h
            java.lang.Object r0 = r0.getValue()
            com.bytedance.ies.ugc.aweme.hangout.settings.HangoutLandInLabelData r0 = (com.bytedance.ies.ugc.aweme.hangout.settings.HangoutLandInLabelData) r0
            int r3 = r0.getBubbleResetShowNum()
            com.bytedance.keva.Keva r0 = com.bytedance.ies.ugc.aweme.hangout.utils.HangoutUtilsKt.LIZ()
            long r5 = r0.getLong(r7, r1)
            boolean r0 = r10.LIZJ(r3, r5)
            if (r0 != 0) goto L98
            com.bytedance.keva.Keva r0 = com.bytedance.ies.ugc.aweme.hangout.utils.HangoutUtilsKt.LIZ()
            r0.storeInt(r9, r8)
        L45:
            X.14L5 r5 = X.C14L5.LIZ
            kotlin.Lazy r0 = r11.h
            java.lang.Object r0 = r0.getValue()
            com.bytedance.ies.ugc.aweme.hangout.settings.HangoutLandInLabelData r0 = (com.bytedance.ies.ugc.aweme.hangout.settings.HangoutLandInLabelData) r0
            int r3 = r0.getBubbleShowFrequency()
            com.bytedance.keva.Keva r0 = com.bytedance.ies.ugc.aweme.hangout.utils.HangoutUtilsKt.LIZ()
            long r0 = r0.getLong(r7, r1)
            boolean r0 = r5.LIZJ(r3, r0)
            if (r0 != 0) goto L98
            io.reactivex.disposables.Disposable r0 = r11.i
            if (r0 == 0) goto L68
            r0.dispose()
        L68:
            kotlin.Lazy r0 = r11.h
            java.lang.Object r0 = r0.getValue()
            com.bytedance.ies.ugc.aweme.hangout.settings.HangoutLandInLabelData r0 = (com.bytedance.ies.ugc.aweme.hangout.settings.HangoutLandInLabelData) r0
            long r2 = r0.getActionInterval()
            long r0 = (long) r12
            long r2 = r2 + r0
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
            io.reactivex.Observable r1 = io.reactivex.Observable.timer(r2, r0)
            java.lang.String r0 = "timer(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            io.reactivex.Observable r3 = com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt.LJIJ(r1)
            kotlin.jvm.internal.ALambdaS139S0101000_40 r2 = new kotlin.jvm.internal.ALambdaS139S0101000_40
            r0 = 0
            r2.<init>(r11, r4, r0)
            Y.AConsumerS127S0100000_40 r1 = new Y.AConsumerS127S0100000_40
            r0 = 8
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r0 = r3.subscribe(r1)
            r11.i = r0
        L98:
            if (r12 == 0) goto L9b
            return
        L9b:
            kotlin.Lazy r0 = r11.g
            java.lang.Object r2 = r0.getValue()
            X.14Lu r2 = (X.C20293114Lu) r2
            X.0FVv r1 = new X.0FVv
            java.lang.String r0 = "land_in_label"
            r1.<init>(r0)
            r2.getClass()
            androidx.lifecycle.MutableLiveData<X.0FVv> r0 = r2.f
            r0.setValue(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.LandInLabelPresenter.LLJZIJLIL(boolean, X.14Lw):void");
    }
}
