package com.ss.android.ugc.aweme.discover.ui.visionsearch;

import X.C0ZIJ;
import X.C1163730gHQ;
import X.C1172720gVv;
import X.C1175930gb6;
import X.C1176080gbL;
import X.C1176150gbS;
import X.C1176290gbg;
import X.C1178380gf3;
import X.C1179550ggw;
import X.C1182980gmT;
import X.C782370Ufo;
import X.C850710XIs;
import X.C860140Xhx;
import X.C900880ZFr;
import X.C900900ZFt;
import X.InterfaceC1176170gbU;
import X.InterfaceC1176210gbY;
import X.InterfaceC1177720gdz;
import X.InterfaceC1178310gew;
import X.InterfaceC898560Z6t;
import X.RunnableC1176050gbI;
import Y.AObjectS164S0100000_26;
import android.animation.Animator;
import android.animation.LayoutTransition;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.FilterGradientBgOptimize;
import com.ss.android.ugc.aweme.discover.absettings.SearchFilterUseViewModelAB;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.PoiClassFilterOptionStruct;
import com.ss.android.ugc.aweme.discover.ui.visionsearch.SearchFilterViewHelper;
import com.ss.android.ugc.aweme.helper.ambient.PropertyManager;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAutoMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchPadAndFoldUpdateTabWidthAB;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.model.FilterViewShowViewModel;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.settings.SearchMultiColumnHideOptimizeSettings;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class SearchFilterViewHelper {
    public static final int LJJJI = (int) C850710XIs.LIZIZ(8);
    public static final int LJJJIL = (int) C850710XIs.LIZIZ(11);
    public static final float LJJJJ = 0.8236f;
    public static final float LJJJJI = 4.0f;
    public static final long LJJJJIZL;
    public static final long LJJJJJ;
    public final FragmentActivity LIZ;
    public final View LIZIZ;
    public final Context LIZJ;
    public final InterfaceC1178310gew LIZLLL;
    public final SearchResultParam LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final ViewGroup LJIILJJIL;
    public final float LJIILL;
    public float LJIILLIIL;
    public final Lazy LJIIZILJ;
    public C1176290gbg LJIJ;
    public final ViewGroup LJIJI;
    public final DmtTabLayout LJIJJ;
    public String LJIJJLI;
    public int LJIL;
    public C900880ZFr LJJ;
    public FilterViewShowViewModel LJJI;
    public int LJJIFFI;
    public int LJJII;
    public boolean LJJIII;
    public final MutableLiveData<Boolean> LJJIIJ;
    public final HashMap<String, Boolean> LJJIIJZLJL;
    public final HashSet<String> LJJIIZ;
    public final ViewGroup.LayoutParams LJJIIZI;
    public boolean LJJIJ;
    public Function0<Integer> LJJIJIIJI;
    public InterfaceC1176210gbY LJJIJIIJIL;
    public Runnable LJJIJIL;
    public final MutableLiveData<Boolean> LJJIJL;
    public final Lazy LJJIJLIJ;
    public boolean LJJIL;
    public RunnableC1176050gbI LJJIZ;
    public Runnable LJJJ;

    public final ObjectAnimator LIZJ() {
        Object value = this.LJIIJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ObjectAnimator) value;
    }

    public final ObjectAnimator LIZLLL() {
        Object value = this.LJIIJJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ObjectAnimator) value;
    }

    public final C1179550ggw LJ() {
        return (C1179550ggw) this.LJFF.getValue();
    }

    public final ObjectAnimator LJFF() {
        Object value = this.LJIIIIZZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ObjectAnimator) value;
    }

    public final ObjectAnimator LJI() {
        Object value = this.LJIIIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ObjectAnimator) value;
    }

    public final ObjectAnimator LJII() {
        Object value = this.LJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ObjectAnimator) value;
    }

    public final ObjectAnimator LJIIIIZZ() {
        Object value = this.LJII.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ObjectAnimator) value;
    }

    public final void LJIIL() {
        int tabCount = this.LJIJJ.getTabCount() - 1;
        if (!LJ().LJ(tabCount)) {
            LJ().LJIIIZ(tabCount);
        }
        LJIIJJI();
    }

    public final void LJIJ() {
        ObjectAnimator objectAnimatorLJFF;
        if (this.LJJIII) {
            objectAnimatorLJFF = LJI();
        } else {
            objectAnimatorLJFF = LJFF();
        }
        LJIJI(objectAnimatorLJFF);
    }

    static {
        long j;
        long j2 = 0;
        if (C860140Xhx.LIZ()) {
            j = 0;
        } else {
            j = 300;
        }
        LJJJJIZL = j;
        if (!C860140Xhx.LIZ()) {
            j2 = 300;
        }
        LJJJJJ = j2;
    }

    public final void LJIILJJIL() {
        LJFF().setDuration(0L);
        LJI().setDuration(0L);
        LJII().setDuration(0L);
        LJIIIIZZ().setDuration(0L);
        ((LayoutTransition) this.LJIIZILJ.getValue()).setDuration(0L);
    }

    public final boolean LJIILL() {
        Iterator<Map.Entry<String, Boolean>> it = this.LJJIIJZLJL.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue().booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public final int LJIILLIIL() {
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (this.LJIILJJIL.getWidth() == 0) {
            return this.LJJIFFI;
        }
        int i2 = this.LJJII;
        if (i2 != 0) {
            return i2;
        }
        int width = this.LJJIFFI - this.LJIILJJIL.getWidth();
        ViewGroup.LayoutParams layoutParams = this.LJIILJJIL.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            i = marginLayoutParams.rightMargin;
        } else {
            i = 0;
        }
        int i3 = width - i;
        this.LJJII = i3;
        return i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.animation.ObjectAnimator LJIIJ() {
        /*
            r3 = this;
            boolean r0 = X.C860140Xhx.LIZ()
            if (r0 == 0) goto Lb
            android.animation.ObjectAnimator r0 = r3.LJIIIIZZ()
            return r0
        Lb:
            android.content.Context r2 = r3.LIZJ
            boolean r0 = r2 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L67
            androidx.fragment.app.FragmentActivity r2 = (androidx.fragment.app.FragmentActivity) r2
            if (r2 == 0) goto L67
            int r0 = r3.LJIL
            if (r0 != 0) goto L67
            kotlin.Lazy r0 = r3.LJIIL
            java.lang.Object r0 = r0.getValue()
            X.0gbL r0 = (X.C1176080gbL) r0
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.b
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L67
            com.ss.android.ugc.aweme.helper.ambient.ScrollBackgroundManager r0 = X.C0ZIJ.LIZIZ(r2)
            com.ss.android.ugc.aweme.helper.ambient.ScrollBgColorHelper r0 = r0.el1()
            r1 = 1
            if (r0 == 0) goto L43
            boolean r0 = r0.f
            if (r0 != r1) goto L43
        L3e:
            android.animation.ObjectAnimator r0 = r3.LJIIIIZZ()
            return r0
        L43:
            com.ss.android.ugc.aweme.helper.ambient.ScrollBackgroundManager r0 = X.C0ZIJ.LIZIZ(r2)
            com.ss.android.ugc.aweme.helper.SearchGlobalBgHolder r0 = r0.fl1()
            if (r0 == 0) goto L52
            boolean r0 = r0.f
            if (r0 != r1) goto L52
            goto L3e
        L52:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.utils.SearchTools.LIZ
            com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig r0 = com.ss.android.ugc.aweme.search.utils.SearchTools.LIZLLL(r2)
            if (r0 == 0) goto L5e
            com.ss.android.ugc.aweme.discover.mixfeed.model.GradientBgData r0 = r0.gradientBgData
            if (r0 != 0) goto L3e
        L5e:
            X.0gNz r0 = X.C1219190his.LIZ(r2)
            boolean r0 = r0.c
            if (r0 == 0) goto L67
            goto L3e
        L67:
            boolean r0 = r3.LJJIII
            if (r0 != 0) goto L3e
            boolean r0 = r3.LJJIL
            if (r0 == 0) goto L3e
            android.animation.ObjectAnimator r0 = r3.LJII()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.visionsearch.SearchFilterViewHelper.LJIIJ():android.animation.ObjectAnimator");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI() {
        /*
            r5 = this;
            com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout r0 = r5.LJIJJ
            int r4 = r0.getTabCount()
            r3 = 0
        L7:
            if (r3 >= r4) goto L58
            com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout r0 = r5.LJIJJ
            com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout$Tab r0 = r0.getTabAt(r3)
            r2 = 0
            if (r0 == 0) goto L56
            java.lang.CharSequence r1 = r0.LIZJ
        L14:
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L19
            r2 = r1
        L19:
            java.lang.String r0 = "视频"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L44
            androidx.fragment.app.FragmentActivity r0 = r5.LIZ
            com.ss.android.ugc.aweme.framework.tabfeed.TabFeedManager r0 = X.C1163990gHq.LIZ(r0)
            java.util.List r1 = r0.m9()
            int r0 = r1.size()
            if (r3 >= r0) goto L44
            java.lang.Object r0 = r1.get(r3)
            com.ss.android.ugc.aweme.framework.tab.TabFeedModel r0 = (com.ss.android.ugc.aweme.framework.tab.TabFeedModel) r0
            java.lang.String r1 = r0.tabType
            java.lang.String r0 = "life_service_video"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L44
        L41:
            int r3 = r3 + 1
            goto L7
        L44:
            if (r2 == 0) goto L41
            java.util.HashMap<java.lang.String, java.lang.Boolean> r1 = r5.LJJIIJZLJL
            java.util.HashSet<java.lang.String> r0 = r5.LJJIIZ
            boolean r0 = r0.contains(r2)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1.put(r2, r0)
            goto L41
        L56:
            r1 = r2
            goto L14
        L58:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.visionsearch.SearchFilterViewHelper.LJIIJJI():void");
    }

    public final void LJIILIIL() {
        C1179550ggw c1179550ggwLJ = LJ();
        c1179550ggwLJ.n = false;
        c1179550ggwLJ.LJIIL(false, false);
        c1179550ggwLJ.LJIILIIL(false, false);
        Iterator<FilterOption> it = c1179550ggwLJ.o.iterator();
        while (it.hasNext()) {
            FilterOption next = it.next();
            next.putOption("sort_type", "0");
            next.putOption("publish_time", "0");
            next.putOption("search_range", "0");
            next.putOption("filter_duration", "");
            if (!SearchIterationCodeSettings.LIZIZ("search_filter_reset")) {
                next.putOption("content_type", "0");
            }
        }
    }

    public final void LIZ(int i) {
        LJ().setPadding(i, LJ().getPaddingTop(), LJ().getPaddingRight(), LJ().getPaddingBottom());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0gbI] */
    public final void LJIJI(final ObjectAnimator objectAnimator) {
        RunnableC1176050gbI runnableC1176050gbI = this.LJJIZ;
        if (runnableC1176050gbI != null) {
            TimonTransmit.android_view_View_removeCallbacks(this.LJIILJJIL, runnableC1176050gbI);
        }
        this.LJJIZ = new Runnable() { // from class: X.0gbI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i;
                SearchFilterViewHelper searchFilterViewHelper = this.a;
                boolean z = !searchFilterViewHelper.LJJIII;
                searchFilterViewHelper.getClass();
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                searchFilterViewHelper.LJIILJJIL.setVisibility(i);
                C1176290gbg c1176290gbg = searchFilterViewHelper.LJIJ;
                if (c1176290gbg != null) {
                    c1176290gbg.LJIIJ();
                }
                SearchFilterViewHelper searchFilterViewHelper2 = this.a;
                final ViewGroup.LayoutParams layoutParams = searchFilterViewHelper2.LJJIIZI;
                if (layoutParams == null) {
                    return;
                }
                Runnable runnable = searchFilterViewHelper2.LJJJ;
                if (runnable != null) {
                    TimonTransmit.android_view_View_removeCallbacks(searchFilterViewHelper2.LJIJJ, runnable);
                }
                final SearchFilterViewHelper searchFilterViewHelper3 = this.a;
                final ObjectAnimator objectAnimator2 = objectAnimator;
                Runnable runnable2 = new Runnable() { // from class: X.0gbG
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int iIntValue;
                        Function1<String, Boolean> function1;
                        int i2;
                        int iIntValue2;
                        int i3;
                        int screenWidth;
                        ViewGroup.MarginLayoutParams marginLayoutParams;
                        int iIntValue3;
                        InterfaceC1176210gbY interfaceC1176210gbY;
                        int iIntValue4;
                        if (Intrinsics.areEqual(objectAnimator2, searchFilterViewHelper3.LJFF())) {
                            ViewGroup.LayoutParams layoutParams2 = layoutParams;
                            int iLJIILLIIL = searchFilterViewHelper3.LJIILLIIL();
                            Function0<Integer> function0 = searchFilterViewHelper3.LJJIJIIJI;
                            if (function0 != null) {
                                iIntValue4 = function0.invoke().intValue();
                            } else {
                                iIntValue4 = 0;
                            }
                            layoutParams2.width = iLJIILLIIL - iIntValue4;
                        } else {
                            ViewGroup.LayoutParams layoutParams3 = layoutParams;
                            SearchFilterViewHelper searchFilterViewHelper4 = searchFilterViewHelper3;
                            int i4 = searchFilterViewHelper4.LJJIFFI;
                            Function0<Integer> function02 = searchFilterViewHelper4.LJJIJIIJI;
                            if (function02 != null) {
                                iIntValue = function02.invoke().intValue();
                            } else {
                                iIntValue = 0;
                            }
                            layoutParams3.width = i4 - iIntValue;
                        }
                        if (C1211300hW9.LIZLLL()) {
                            if (Intrinsics.areEqual(objectAnimator2, searchFilterViewHelper3.LJFF())) {
                                ViewGroup.LayoutParams layoutParams4 = layoutParams;
                                SearchFilterViewHelper searchFilterViewHelper5 = searchFilterViewHelper3;
                                if (searchFilterViewHelper5.LJIILJJIL.getWidth() == 0) {
                                    screenWidth = UIUtils.getScreenWidth(searchFilterViewHelper5.LIZJ);
                                } else {
                                    int screenWidth2 = UIUtils.getScreenWidth(searchFilterViewHelper5.LIZJ) - searchFilterViewHelper5.LJIILJJIL.getWidth();
                                    ViewGroup.LayoutParams layoutParams5 = searchFilterViewHelper5.LJIILJJIL.getLayoutParams();
                                    if ((layoutParams5 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams5) != null) {
                                        i3 = marginLayoutParams.rightMargin;
                                    } else {
                                        i3 = 0;
                                    }
                                    screenWidth = screenWidth2 - i3;
                                }
                                Function0<Integer> function03 = searchFilterViewHelper3.LJJIJIIJI;
                                if (function03 != null) {
                                    iIntValue3 = function03.invoke().intValue();
                                } else {
                                    iIntValue3 = 0;
                                }
                                layoutParams4.width = screenWidth - iIntValue3;
                                if (((Boolean) SearchPadAndFoldUpdateTabWidthAB.LIZ.getValue()).booleanValue() && (interfaceC1176210gbY = searchFilterViewHelper3.LJJIJIIJIL) != null) {
                                    C1175810gau c1175810gau = ((C1176140gbR) interfaceC1176210gbY).LIZ;
                                    int i5 = C1175810gau.P0;
                                    c1175810gau.GV();
                                }
                            } else {
                                ViewGroup.LayoutParams layoutParams6 = layoutParams;
                                int screenWidth3 = UIUtils.getScreenWidth(searchFilterViewHelper3.LIZJ);
                                Function0<Integer> function04 = searchFilterViewHelper3.LJJIJIIJI;
                                if (function04 != null) {
                                    iIntValue2 = function04.invoke().intValue();
                                } else {
                                    iIntValue2 = 0;
                                }
                                layoutParams6.width = screenWidth3 - iIntValue2;
                            }
                        }
                        C1176290gbg c1176290gbg2 = searchFilterViewHelper3.LJIJ;
                        if (c1176290gbg2 != null && (function1 = c1176290gbg2.LIZLLL) != null && function1.invoke(null).booleanValue()) {
                            SearchFilterViewHelper searchFilterViewHelper6 = searchFilterViewHelper3;
                            if (C860140Xhx.LIZ()) {
                                i2 = SearchFilterViewHelper.LJJJI;
                            } else {
                                i2 = SearchFilterViewHelper.LJJJIL;
                            }
                            searchFilterViewHelper6.LIZ(i2);
                        } else {
                            searchFilterViewHelper3.LIZ((int) C850710XIs.LIZIZ(12));
                        }
                        DmtTabLayout dmtTabLayout = searchFilterViewHelper3.LJIJJ;
                        dmtTabLayout.setRight(dmtTabLayout.getLeft() + layoutParams.width);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(searchFilterViewHelper3.LJIJJ, layoutParams);
                        if (searchFilterViewHelper3.LJIJJ.getSelectedTabPosition() == searchFilterViewHelper3.LJIJJ.getTabCount() - 1) {
                            searchFilterViewHelper3.LJIJJ.fullScroll(66);
                        }
                        final SearchFilterViewHelper searchFilterViewHelper7 = searchFilterViewHelper3;
                        C1176290gbg c1176290gbg3 = searchFilterViewHelper7.LJIJ;
                        if (c1176290gbg3 != null && c1176290gbg3.LJIIIIZZ) {
                            TimonTransmit.android_view_View_post(searchFilterViewHelper7.LJIJJ, new Runnable() { // from class: X.0gb9
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C1176290gbg c1176290gbg4;
                                    Function1<String, Boolean> function12;
                                    C1176290gbg c1176290gbg5;
                                    if (searchFilterViewHelper7.LJIILL() && (c1176290gbg4 = searchFilterViewHelper7.LJIJ) != null && (function12 = c1176290gbg4.LIZLLL) != null && function12.invoke(null).booleanValue()) {
                                        C1176290gbg c1176290gbg6 = searchFilterViewHelper7.LJIJ;
                                        if ((c1176290gbg6 == null || !c1176290gbg6.LIZLLL()) && (c1176290gbg5 = searchFilterViewHelper7.LJIJ) != null) {
                                            c1176290gbg5.LJIIIIZZ(true);
                                        }
                                        C1176290gbg c1176290gbg7 = searchFilterViewHelper7.LJIJ;
                                        if (c1176290gbg7 != null) {
                                            c1176290gbg7.LJI();
                                        }
                                    }
                                }
                            });
                        }
                    }
                };
                searchFilterViewHelper3.LJJJ = runnable2;
                TimonTransmit.android_view_View_post(searchFilterViewHelper3.LJIJJ, runnable2);
            }
        };
        if (C860140Xhx.LIZ()) {
            RunnableC1176050gbI runnableC1176050gbI2 = this.LJJIZ;
            if (runnableC1176050gbI2 != null) {
                runnableC1176050gbI2.run();
                return;
            }
            return;
        }
        TimonTransmit.android_view_View_postDelayed(this.LJIILJJIL, this.LJJIZ, LJJJJJ);
    }

    public final void LJIIIZ(ObjectAnimator move) {
        Intrinsics.checkNotNullParameter(move, "move");
        if (FilterGradientBgOptimize.LIZ()) {
            return;
        }
        LJIIIIZZ().cancel();
        LJII().cancel();
        if (this.LJIJI.getAlpha() != 1.0f || !Intrinsics.areEqual(move, LJII())) {
            if (this.LJIJI.getAlpha() == 0.0f && Intrinsics.areEqual(move, LJIIIIZZ())) {
                return;
            }
            move.start();
        }
    }

    public final void LJIIZILJ(final C1163730gHQ c1163730gHQ, ColorDrawable colorDrawable) {
        if (c1163730gHQ != null) {
            TimonTransmit.android_view_View_post(LJ(), new Runnable() { // from class: X.0gbK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1172710gVu interfaceC1172710gVu = c1163730gHQ.LIZJ;
                    if (interfaceC1172710gVu != null) {
                        Drawable drawableLIZ = interfaceC1172710gVu.LIZ(this.LJ());
                        C1179550ggw c1179550ggwLJ = this.LJ();
                        int screenHeight = UIUtils.getScreenHeight(this.LIZJ);
                        if (drawableLIZ != null) {
                            c1179550ggwLJ.getPopWindow().LIZLLL.LIZIZ(screenHeight, drawableLIZ);
                        } else {
                            c1179550ggwLJ.getClass();
                        }
                        SearchFilterViewHelper searchFilterViewHelper = this;
                        searchFilterViewHelper.LJIIIZ(searchFilterViewHelper.LJIIJ());
                    }
                }
            });
            return;
        }
        C1179550ggw c1179550ggwLJ = LJ();
        if (colorDrawable != null) {
            c1179550ggwLJ.getPopWindow().LIZLLL.LIZIZ(-1, colorDrawable);
        } else {
            c1179550ggwLJ.getClass();
        }
        LJIIIZ(LJIIJ());
    }

    public final void LIZIZ(final ObjectAnimator objectAnimator, final ObjectAnimator objectAnimator2) {
        boolean zAreEqual = Intrinsics.areEqual(objectAnimator, LJI());
        if (this.LJJIII == zAreEqual) {
            return;
        }
        LJFF().cancel();
        LJI().cancel();
        LIZJ().cancel();
        LIZLLL().cancel();
        if (Intrinsics.areEqual(objectAnimator, LJFF())) {
            Runnable runnable = this.LJJIJIL;
            if (runnable != null) {
                TimonTransmit.android_view_View_removeCallbacks(this.LJIJJ, runnable);
            }
            Runnable runnable2 = new Runnable() { // from class: X.0gb3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Function1<String, Boolean> function1;
                    ObjectAnimator objectAnimatorLIZIZ;
                    ObjectAnimator objectAnimator3;
                    if (this.a.LJIILJJIL.getAlpha() < 1.0f) {
                        objectAnimator.start();
                        objectAnimator2.start();
                    }
                    String str = ((C0ZDW) ViewModelProviders.of(this.a.LIZ).get(C0ZDW.class)).b;
                    if (!SearchAutoMultiColumnExperiment.LIZ() && SearchMultiColumnHideOptimizeSettings.LIZ()) {
                        if (!TextUtils.equals("general", str)) {
                            return;
                        }
                    } else {
                        C1176290gbg c1176290gbg = this.a.LJIJ;
                        if (c1176290gbg == null || (function1 = c1176290gbg.LIZLLL) == null || !function1.invoke(null).booleanValue()) {
                            return;
                        }
                    }
                    C1176290gbg c1176290gbg2 = this.a.LJIJ;
                    if (c1176290gbg2 != null && (objectAnimator3 = c1176290gbg2.LJIILL) != null) {
                        objectAnimator3.start();
                    }
                    C1176290gbg c1176290gbg3 = this.a.LJIJ;
                    if (c1176290gbg3 != null && (objectAnimatorLIZIZ = c1176290gbg3.LIZIZ()) != null) {
                        objectAnimatorLIZIZ.start();
                    }
                }
            };
            this.LJJIJIL = runnable2;
            TimonTransmit.android_view_View_postDelayed(this.LJIJJ, runnable2, 350L);
        } else {
            objectAnimator.start();
            objectAnimator2.start();
        }
        this.LJJIII = zAreEqual;
        LJIJI(objectAnimator);
        LJIIIZ(LJIIJ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SearchFilterViewHelper(FragmentActivity fragmentActivity, View view, Context context, InterfaceC1178310gew filterListener, SearchResultParam searchResultParam) {
        PropertyManager propertyManager;
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(filterListener, "filterListener");
        this.LIZ = fragmentActivity;
        this.LIZIZ = view;
        this.LIZJ = context;
        this.LIZLLL = filterListener;
        this.LJ = searchResultParam;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 227));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 231));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 232));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 228));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 229));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 223));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 224));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 225));
        this.LJIIL = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 226));
        this.LJIILIIL = lazy2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wwq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJIILJJIL = viewGroup;
        Lazy lazy3 = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(184));
        this.LJIIZILJ = lazy3;
        this.LJIJI = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j78);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zu2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wn6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        DmtTabLayout dmtTabLayout = (DmtTabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.LJIJJ = dmtTabLayout;
        this.LJIJJLI = "综合";
        this.LJJIFFI = UIUtils.getScreenWidth(context);
        this.LJJIII = true;
        this.LJJIIJ = new MutableLiveData<>();
        this.LJJIIJZLJL = new HashMap<>();
        this.LJJIIZ = SetsKt__SetsKt.hashSetOf("综合", "视频", "用户");
        this.LJJIJL = new MutableLiveData<>();
        Lazy lazy4 = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 230));
        this.LJJIJLIJ = lazy4;
        this.LJJIL = true;
        LJIIJJI();
        viewGroup.addView(LJ());
        this.LJIILL = viewGroup.getTranslationX();
        LJ().LJIIIZ(dmtTabLayout.getTabCount() - 1);
        if (SearchFilterUseViewModelAB.LIZ()) {
            ((C782370Ufo) lazy2.getValue()).a.observe(fragmentActivity, new C1172720gVv(new ALambdaS910S0100000_26(this, 103)));
        } else {
            C1175930gb6.LIZJ = new InterfaceC1176170gbU() { // from class: X.0gbN
                @Override // X.InterfaceC1176170gbU
                public final void LIZ(int i) {
                    if (i != 2) {
                        C1179550ggw c1179550ggwLJ = this.LIZ.LJ();
                        c1179550ggwLJ.getPopWindow().LJ();
                        List<PoiClassFilterOptionStruct> listLJFF = c1179550ggwLJ.LJFF();
                        if (listLJFF != null) {
                            c1179550ggwLJ.getPopWindow().LJFF(listLJFF);
                        }
                    }
                }
            };
        }
        this.LJJIIZI = dmtTabLayout.getLayoutParams();
        dmtTabLayout.setLayoutTransition((LayoutTransition) lazy3.getValue());
        if ((context instanceof FragmentActivity) && !FilterGradientBgOptimize.LIZ() && (propertyManager = C0ZIJ.LIZIZ((FragmentActivity) context).a) != null) {
            propertyManager.Yk1(true, new InterfaceC1177720gdz[]{lazy4.getValue()});
        }
        TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: com.ss.android.ugc.aweme.discover.ui.visionsearch.SearchFilterViewHelper.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MutableLiveData<C900900ZFt> mutableLiveData;
                LiveData liveData;
                LiveData liveData2;
                LiveData liveData3;
                String str;
                C1182980gmT c1182980gmT = C1182980gmT.LIZ;
                SearchResultShowEvent searchResultShowEventLJIIIIZZ = C1182980gmT.LJIIIIZZ(SearchFilterViewHelper.this.LJ);
                searchResultShowEventLJIIIIZZ.getClass();
                SearchResultShowEvent searchResultShowEvent = C1178380gf3.LIZIZ;
                if (!Intrinsics.areEqual(searchResultShowEventLJIIIIZZ, searchResultShowEvent) && searchResultShowEventLJIIIIZZ.LJJJJIZL == 0) {
                    searchResultShowEventLJIIIIZZ.LJJJJIZL = System.currentTimeMillis() - searchResultShowEventLJIIIIZZ.LIZIZ;
                }
                SearchFilterViewHelper searchFilterViewHelper = SearchFilterViewHelper.this;
                searchFilterViewHelper.LJIILLIIL = searchFilterViewHelper.LJIILL + searchFilterViewHelper.LJIILJJIL.getWidth();
                SearchFilterViewHelper.this.LJIILJJIL();
                SearchFilterViewHelper searchFilterViewHelper2 = SearchFilterViewHelper.this;
                searchFilterViewHelper2.LJJ = (C900880ZFr) ViewModelProviders.of(searchFilterViewHelper2.LIZ).get(C900880ZFr.class);
                SearchFilterViewHelper searchFilterViewHelper3 = SearchFilterViewHelper.this;
                searchFilterViewHelper3.LJJI = (FilterViewShowViewModel) ViewModelProviders.of(searchFilterViewHelper3.LIZ).get(FilterViewShowViewModel.class);
                SearchFilterViewHelper searchFilterViewHelper4 = SearchFilterViewHelper.this;
                searchFilterViewHelper4.LJIL = searchFilterViewHelper4.LJIJJ.getSelectedTabPosition();
                SearchFilterViewHelper searchFilterViewHelper5 = SearchFilterViewHelper.this;
                DmtTabLayout.Tab tabAt = searchFilterViewHelper5.LJIJJ.getTabAt(searchFilterViewHelper5.LJIL);
                CharSequence charSequence = null;
                if (tabAt != null) {
                    charSequence = tabAt.LIZJ;
                }
                if ((charSequence instanceof String) && (str = (String) charSequence) != null) {
                    SearchFilterViewHelper.this.LJIJJLI = str;
                }
                FilterViewShowViewModel filterViewShowViewModel = SearchFilterViewHelper.this.LJJI;
                if (filterViewShowViewModel != null && (liveData3 = (LiveData) filterViewShowViewModel.a.getValue()) != null) {
                    SearchFilterViewHelper searchFilterViewHelper6 = SearchFilterViewHelper.this;
                    liveData3.observe(searchFilterViewHelper6.LIZ, new C1172720gVv(new ALambdaS910S0100000_26(searchFilterViewHelper6, 104)));
                }
                FilterViewShowViewModel filterViewShowViewModel2 = SearchFilterViewHelper.this.LJJI;
                if (filterViewShowViewModel2 != null && (liveData2 = (LiveData) filterViewShowViewModel2.d.getValue()) != null) {
                    SearchFilterViewHelper searchFilterViewHelper7 = SearchFilterViewHelper.this;
                    liveData2.observe(searchFilterViewHelper7.LIZ, new C1172720gVv(new ALambdaS910S0100000_26(searchFilterViewHelper7, 105)));
                }
                FilterViewShowViewModel filterViewShowViewModel3 = SearchFilterViewHelper.this.LJJI;
                if (filterViewShowViewModel3 != null && (liveData = (LiveData) filterViewShowViewModel3.c.getValue()) != null) {
                    SearchFilterViewHelper searchFilterViewHelper8 = SearchFilterViewHelper.this;
                    liveData.observe(searchFilterViewHelper8.LIZ, new C1172720gVv(new ALambdaS910S0100000_26(searchFilterViewHelper8, 106)));
                }
                SearchFilterViewHelper searchFilterViewHelper9 = SearchFilterViewHelper.this;
                C900880ZFr c900880ZFr = searchFilterViewHelper9.LJJ;
                if (c900880ZFr != null && (mutableLiveData = c900880ZFr.a) != null) {
                    mutableLiveData.observe(searchFilterViewHelper9.LIZ, new AObjectS164S0100000_26(searchFilterViewHelper9, 51));
                }
                MutableLiveData<Boolean> mutableLiveData2 = ((C1176080gbL) SearchFilterViewHelper.this.LJIIL.getValue()).b;
                SearchFilterViewHelper searchFilterViewHelper10 = SearchFilterViewHelper.this;
                mutableLiveData2.observe(searchFilterViewHelper10.LIZ, new C1172720gVv(new ALambdaS910S0100000_26(searchFilterViewHelper10, 107)));
                MutableLiveData<C1176150gbS> mutableLiveData3 = ((C1176080gbL) SearchFilterViewHelper.this.LJIIL.getValue()).a;
                SearchFilterViewHelper searchFilterViewHelper11 = SearchFilterViewHelper.this;
                mutableLiveData3.observe(searchFilterViewHelper11.LIZ, new AObjectS164S0100000_26(searchFilterViewHelper11, 52));
                SearchResultShowEvent searchResultShowEventLJIIIIZZ2 = C1182980gmT.LJIIIIZZ(SearchFilterViewHelper.this.LJ);
                searchResultShowEventLJIIIIZZ2.getClass();
                if (!Intrinsics.areEqual(searchResultShowEventLJIIIIZZ2, searchResultShowEvent) && searchResultShowEventLJIIIIZZ2.LJJJJJ == 0) {
                    searchResultShowEventLJIIIIZZ2.LJJJJJ = System.currentTimeMillis() - searchResultShowEventLJIIIIZZ2.LIZIZ;
                }
            }
        });
        ((C1176080gbL) lazy.getValue()).c = new InterfaceC898560Z6t() { // from class: X.0gbJ
            @Override // X.InterfaceC898560Z6t
            public final void LIZ() {
                SearchFilterViewHelper searchFilterViewHelper = this.LIZ;
                searchFilterViewHelper.LJIILJJIL();
                if (Intrinsics.areEqual(searchFilterViewHelper.LJJIIJZLJL.get(searchFilterViewHelper.LJIJJLI), Boolean.TRUE) && searchFilterViewHelper.LJIILJJIL.getVisibility() != 0) {
                    searchFilterViewHelper.LIZIZ(searchFilterViewHelper.LJFF(), searchFilterViewHelper.LIZLLL());
                }
            }
        };
        TimonTransmit.android_animation_Animator_addListener(LJFF(), new Animator.AnimatorListener() { // from class: X.0gbM
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                SearchFilterViewHelper searchFilterViewHelper = this.a;
                if (!searchFilterViewHelper.LJJIII) {
                    searchFilterViewHelper.LJJIIJ.setValue(Boolean.TRUE);
                }
            }
        });
        TimonTransmit.android_animation_Animator_addListener(LJI(), new Animator.AnimatorListener() { // from class: X.0gbO
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJJIIJ.setValue(Boolean.FALSE);
            }
        });
    }
}
