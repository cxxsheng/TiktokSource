package com.ss.android.ugc.aweme.emoji.emoticonpanel.panel;

import X.AbstractC1741400vJ9;
import X.C1740250vHI;
import X.C1741070vIc;
import X.C1742010vK8;
import X.C1742040vKB;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage;
import com.ss.android.ugc.aweme.emoji.experiment.IMEmojiPanelStopAnimatedExp;
import com.ss.android.ugc.aweme.emoji.views.SwipeControlledViewPager;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes29.dex */
public final class PanelPager {
    public final View LIZ;
    public final EmoticonPanelVM LIZIZ;
    public final CoroutineScope LIZJ;
    public final SwipeControlledViewPager LIZLLL;
    public AbsEmoticonPage<?> LJ;
    public int LJFF;
    public boolean LJI;
    public AbstractC1741400vJ9 LJII;
    public final Lazy LJIIIIZZ;

    public final C1740250vHI LIZ() {
        return (C1740250vHI) this.LJIIIIZZ.getValue();
    }

    public static boolean LIZIZ(AbsEmoticonPage absEmoticonPage) {
        int i = IMEmojiPanelStopAnimatedExp.LIZ;
        return ((Set) IMEmojiPanelStopAnimatedExp.LIZIZ.getValue()).contains(Integer.valueOf(absEmoticonPage.LIZIZ.LIZIZ()));
    }

    public static void LIZLLL(AbsEmoticonPage absEmoticonPage, boolean z) {
        if (absEmoticonPage == null) {
            return;
        }
        absEmoticonPage.LIZIZ.LJI.setValue(Boolean.valueOf(z));
    }

    public final void LIZJ(AbsEmoticonPage<?> emoticonPage, int i) {
        boolean z;
        AbsEmoticonPage<?> absEmoticonPageLJJ;
        AbsEmoticonPage<?> absEmoticonPageLJJ2;
        Intrinsics.checkNotNullParameter(emoticonPage, "emoticonPage");
        AbstractC1741400vJ9 abstractC1741400vJ9 = this.LJII;
        if (abstractC1741400vJ9 != null) {
            Intrinsics.checkNotNull(abstractC1741400vJ9);
        } else if (this.LJI) {
            abstractC1741400vJ9 = C1742010vK8.LIZIZ;
        } else {
            abstractC1741400vJ9 = C1742040vKB.LIZIZ;
        }
        C1741070vIc c1741070vIc = new C1741070vIc(emoticonPage, i, abstractC1741400vJ9);
        if (IMEmojiPanelStopAnimatedExp.LIZ == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (LIZIZ(emoticonPage)) {
                LIZLLL(emoticonPage, false);
            }
            if (i >= 1) {
                absEmoticonPageLJJ = LIZ().LJJ(i - 1);
            } else {
                absEmoticonPageLJJ = null;
            }
            int i2 = i + 1;
            if (i2 < ((ArrayList) LIZ().b).size()) {
                absEmoticonPageLJJ2 = LIZ().LJJ(i2);
            } else {
                absEmoticonPageLJJ2 = null;
            }
            if (absEmoticonPageLJJ != null && LIZIZ(absEmoticonPageLJJ)) {
                LIZLLL(absEmoticonPageLJJ, true);
            }
            if (absEmoticonPageLJJ2 != null && LIZIZ(absEmoticonPageLJJ2)) {
                LIZLLL(absEmoticonPageLJJ2, true);
            }
            AbsEmoticonPage<?> absEmoticonPage = this.LJ;
            if (absEmoticonPage != null) {
                Intrinsics.checkNotNull(absEmoticonPage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage<*>");
                if (LIZIZ(absEmoticonPage)) {
                    AbsEmoticonPage<?> absEmoticonPage2 = this.LJ;
                    Intrinsics.checkNotNull(absEmoticonPage2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage<*>");
                    LIZLLL(absEmoticonPage2, true);
                }
            }
        }
        AbsEmoticonPage<?> absEmoticonPage3 = this.LJ;
        if (absEmoticonPage3 != emoticonPage) {
            if (absEmoticonPage3 != null) {
                absEmoticonPage3.LJJII();
            }
            emoticonPage.LJJIFFI();
            this.LJ = emoticonPage;
        }
        this.LJFF = i;
        this.LIZIZ.LJIIJJI.tryEmit(c1741070vIc);
        this.LJII = null;
    }

    public PanelPager(View parentView, EmoticonPanelVM panelVM, CoroutineScope panelScope) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(panelVM, "panelVM");
        Intrinsics.checkNotNullParameter(panelScope, "panelScope");
        this.LIZ = parentView;
        this.LIZIZ = panelVM;
        this.LIZJ = panelScope;
        this.LIZLLL = (SwipeControlledViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.hl8);
        this.LJFF = -1;
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 35));
    }
}
