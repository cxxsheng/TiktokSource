package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment;

import X.InterfaceC997603oR;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;

/* loaded from: classes12.dex */
public final class MPFBottomTabClickFinishComponent extends BaseComponent<ViewModel> implements InterfaceC997603oR {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 290));

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFBottomTabClickFinishComponent";
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0063  */
    @Override // X.InterfaceC997603oR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJLJLJ(java.lang.String r10) {
        /*
            r9 = this;
            java.lang.String r0 = "bottomTabName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            X.0M0g r1 = X.AbstractC21647719h2.w
            androidx.fragment.app.FragmentActivity r0 = r9.getActivity()
            r1.getClass()
            X.19h2 r0 = X.C565630M0g.LIZ(r0)
            androidx.fragment.app.Fragment r6 = r0.Yk1()
            com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager$Companion r7 = com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.Companion
            androidx.fragment.app.FragmentActivity r0 = r9.getActivity()
            com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager r1 = r7.getInstance(r0)
            r8 = 0
            r4 = 1
            r0 = 1
            boolean r0 = r1.isSwipeUpGuideShowing(r0)
            if (r0 == 0) goto L63
            boolean r0 = r6 instanceof X.InterfaceC2209291BSa
            if (r0 == 0) goto L63
            X.0Up6 r2 = X.C788130Up6.LIZ
            java.lang.Class<X.03oQ> r1 = X.InterfaceC997503oQ.class
            androidx.fragment.app.FragmentActivity r0 = r9.getActivity()
            r2.getClass()
            com.ss.android.ugc.aweme.ability.interf.IAbility r0 = X.C788130Up6.LJFF(r1, r0)
            X.03oQ r0 = (X.InterfaceC997503oQ) r0
            if (r0 == 0) goto L63
            boolean r0 = r0.q3()
            if (r0 != r4) goto L63
            r0 = 1
        L47:
            java.lang.String r3 = "MPFBottomTabClickFinishComponent"
            java.lang.String r5 = "onBottomTabClickReturn true by: "
            if (r0 == 0) goto L65
            X.1BMi r2 = X.C2207811BMi.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r5)
            java.lang.String r0 = "SwipeUpAnimationGuideShowing"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.LJIIIIZZ(r3, r0)
            return r4
        L63:
            r0 = 0
            goto L47
        L65:
            androidx.fragment.app.FragmentActivity r0 = r9.getActivity()
            com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager r1 = r7.getInstance(r0)
            r0 = 1
            boolean r0 = r1.isTopRightLuckyBagGuideShowing(r0)
            if (r0 == 0) goto L9f
            boolean r0 = r6 instanceof X.InterfaceC2209291BSa
            if (r0 == 0) goto L9f
            com.ss.android.ugc.aweme.ability.IMFPageAbility$Companion r1 = com.ss.android.ugc.aweme.ability.IMFPageAbility.LLZ
            androidx.fragment.app.FragmentActivity r0 = r9.getActivity()
            r1.getClass()
            androidx.fragment.app.Fragment r0 = com.ss.android.ugc.aweme.ability.IMFPageAbility.Companion.LIZ(r0)
            boolean r0 = r0 instanceof X.InterfaceC1676750tcs
            if (r0 == 0) goto L9f
            X.1BMi r2 = X.C2207811BMi.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r5)
            java.lang.String r0 = "TopRightLuckyBagGuideShowing"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.LJIIIIZZ(r3, r0)
            return r4
        L9f:
            java.lang.String r0 = "HOME"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r10)
            if (r0 != 0) goto Lc3
            boolean r0 = com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()
            if (r0 != 0) goto Lc3
            X.1BMi r2 = X.C2207811BMi.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r5)
            java.lang.String r0 = "UserAgreePrivacyPolicy is false"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.LJIIIIZZ(r3, r0)
            return r4
        Lc3:
            kotlin.Lazy r0 = r9.a
            java.lang.Object r1 = r0.getValue()
            X.19ej r1 = (X.AbstractC21633419ej) r1
            java.lang.String r0 = "page_setting"
            boolean r0 = r1.isCurrentPager(r0)
            if (r0 == 0) goto Le9
            X.1BMi r2 = X.C2207811BMi.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r5)
            java.lang.String r0 = "current page is setting"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.LJIIIIZZ(r3, r0)
            return r4
        Le9:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFBottomTabClickFinishComponent.LJLJLJ(java.lang.String):boolean");
    }
}
