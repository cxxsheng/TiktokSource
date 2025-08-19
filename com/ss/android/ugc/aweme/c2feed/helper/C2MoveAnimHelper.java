package com.ss.android.ugc.aweme.c2feed.helper;

import X.AbstractC21647719h2;
import X.C14HE;
import X.C1BFN;
import X.C1BJI;
import X.C1BJS;
import X.C1BJU;
import X.C1D5G;
import X.C2206941BIz;
import X.C565630M0g;
import X.C788130Up6;
import X.InterfaceC1665400tKZ;
import X.InterfaceC2206011BFk;
import X.InterfaceC2207861BMn;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Outline;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IC2RecommendTriggerService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.c2feed.exp.C2TopHeaderRefactor;
import com.ss.android.ugc.aweme.c2feed.helper.C2MoveAnimHelper;
import com.ss.android.ugc.aweme.c2feed.ui.XTabContainerCustomViewPager;
import com.ss.android.ugc.aweme.c2recommend.entrance.guide.C2RecommendTrigger;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2HideButtonAndChangeAnimExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewWindowLayoutConfig;
import com.ss.android.ugc.aweme.c2recommend.helper.C2ViewHelper;
import com.ss.android.ugc.aweme.c2recommend.service.TriggerServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.CustomViewPager;
import com.ss.android.ugc.aweme.feed.ui.LayoutCheckFrameLayout;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.views.CheckHiddenConstraintLayout;
import com.ss.android.ugc.aweme.xtab.XTabContainerViewPager;
import com.ss.ugc.aweme.large_font_mode_api.scale.NoZoomStrategy;
import com.ss.ugc.aweme.large_font_mode_api.scale.ViewZoomApiKt;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS33S0100001_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class C2MoveAnimHelper {
    public static final C2MoveAnimHelper LIZ = new C2MoveAnimHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(99));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(98));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(100));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class ScaleRule {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ScaleRule[] $VALUES;
        public static final ScaleRule BOTTOM_CENTER;
        public static final ScaleRule CENTER;

        public static EnumEntries<ScaleRule> getEntries() {
            return $ENTRIES;
        }

        public static ScaleRule[] values() {
            return (ScaleRule[]) $VALUES.clone();
        }

        static {
            ScaleRule scaleRule = new ScaleRule("CENTER", 0);
            CENTER = scaleRule;
            ScaleRule scaleRule2 = new ScaleRule("BOTTOM_CENTER", 1);
            BOTTOM_CENTER = scaleRule2;
            ScaleRule[] scaleRuleArr = {scaleRule, scaleRule2};
            $VALUES = scaleRuleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(scaleRuleArr);
        }

        public static ScaleRule valueOf(String str) {
            return (ScaleRule) Enum.valueOf(ScaleRule.class, str);
        }

        public ScaleRule(String str, int i) {
        }
    }

    public static int LJIIIZ() {
        return ((Number) LIZJ.getValue()).intValue();
    }

    public static int LJIIL() {
        return ((Number) LIZIZ.getValue()).intValue();
    }

    public static int LJIILJJIL() {
        C2ViewHelper.LIZ.getClass();
        return C2ViewHelper.LJ();
    }

    public static void LJI() {
        IC2RecommendTriggerService iC2RecommendTriggerServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IC2RecommendTriggerService.class, false);
        if (serviceFromMap != null) {
            iC2RecommendTriggerServiceLIZIZ = (IC2RecommendTriggerService) serviceFromMap;
        } else {
            iC2RecommendTriggerServiceLIZIZ = TriggerServiceImpl.LIZIZ();
        }
        C2RecommendTrigger c2RecommendTriggerLIZ = iC2RecommendTriggerServiceLIZIZ.LIZ();
        if (PopViewManager.LJIIIZ(c2RecommendTriggerLIZ)) {
            PopViewManager.LIZ(c2RecommendTriggerLIZ);
        }
        C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
        if (mPFHomeTabBubbleAbility != null) {
            mPFHomeTabBubbleAbility.df0("c2_preview");
        }
        DuxPopupNotice.Companion.getClass();
        DuxPopupNotice.Companion.LIZ();
    }

    public static int LJIILLIIL() {
        String str = C14HE.LJIILL;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 65) {
                if (iHashCode != 70) {
                    if (iHashCode != 67) {
                        if (iHashCode != 68 || !str.equals("D")) {
                            return 0;
                        }
                    } else if (!str.equals("C")) {
                        return 0;
                    }
                } else if (!str.equals("F")) {
                    return 0;
                }
            } else if (!str.equals("A")) {
                return 0;
            }
            return ScreenUtils.getStatusBarHeight();
        }
        return 0;
    }

    public static View LJIIJ(View view) {
        Intrinsics.checkNotNullParameter(view, "double");
        if (C2TopHeaderRefactor.LIZ()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e79);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.czu);
    }

    public static InterfaceC1665400tKZ LJIILIIL(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C788130Up6.LIZ.getClass();
        return (InterfaceC1665400tKZ) C788130Up6.LJFF(InterfaceC1665400tKZ.class, activity);
    }

    public static void LJJII(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setOutlineProvider(new ViewOutlineProvider() { // from class: X.08JA
            public final /* synthetic */ int LIZ = 0;
            public final /* synthetic */ int LIZIZ = 0;
            public final /* synthetic */ float LIZJ = 0.0f;

            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view2, Outline outline) {
                if (view2 != null && outline != null) {
                    outline.setRoundRect(0, this.LIZ, view2.getWidth(), view2.getHeight() - this.LIZIZ, this.LIZJ);
                }
            }
        });
        view.setClipToOutline(true);
        view.invalidate();
    }

    public static View LJIIJJI(XTabContainerCustomViewPager viewPager) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        int childCount = viewPager.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewPager, i);
            C2MoveAnimHelper c2MoveAnimHelper = LIZ;
            Intrinsics.checkNotNull(view);
            c2MoveAnimHelper.getClass();
            Intrinsics.checkNotNullParameter(view, "view");
            if (view.getId() == R.id.ifm && (view instanceof CheckHiddenConstraintLayout)) {
                return view;
            }
        }
        return null;
    }

    public static View LJIILL(XTabContainerCustomViewPager viewPager) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        int childCount = viewPager.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewPager, i);
            C2MoveAnimHelper c2MoveAnimHelper = LIZ;
            Intrinsics.checkNotNull(view);
            c2MoveAnimHelper.getClass();
            Intrinsics.checkNotNullParameter(view, "view");
            if (view.getId() == R.id.ij2 && (view instanceof LayoutCheckFrameLayout)) {
                return view;
            }
        }
        return null;
    }

    public static void LJJIFFI(View view) {
        NoZoomStrategy noZoomStrategy;
        if (((ILargeFontModeService) LIZLLL.getValue()).isLargeFontMode()) {
            if (view instanceof TextView) {
                noZoomStrategy = NoZoomStrategy.NO_FONT_SCALE;
            } else {
                noZoomStrategy = NoZoomStrategy.NO_VIEW_ZOOM;
            }
            ViewZoomApiKt.LIZJ(view, 1.15f, 1.15f, noZoomStrategy, true, 8);
        }
    }

    public static boolean LJIJJ(FragmentActivity activity) {
        String strCurrentShowTab;
        Intrinsics.checkNotNullParameter(activity, "activity");
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        String strCurrentShowTab2 = null;
        if (bottomTabAbility != null) {
            strCurrentShowTab = bottomTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        if (Intrinsics.areEqual(strCurrentShowTab, "homepage_home")) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                strCurrentShowTab2 = topTabAbility.currentShowTab();
            }
            if (Intrinsics.areEqual(strCurrentShowTab2, "homepage_hot_container")) {
                AbstractC21647719h2.w.getClass();
                if (Intrinsics.areEqual(C565630M0g.LIZ(activity).getCurrentPagerName(), "page_feed")) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0067 A[PHI: r3
      0x0067: PHI (r3v3 boolean) = (r3v1 boolean), (r3v1 boolean), (r3v4 boolean), (r3v4 boolean) binds: [B:30:0x005e, B:32:0x0064, B:14:0x002e, B:16:0x0034] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJJIII(X.InterfaceC2207861BMn r5) {
        /*
            java.lang.String r0 = "viewPager"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.c2feed.ui.XTabContainerCustomViewPager
            r4 = 1
            r3 = 0
            if (r0 == 0) goto L37
            com.ss.android.ugc.aweme.feed.ui.CustomViewPager r5 = (com.ss.android.ugc.aweme.feed.ui.CustomViewPager) r5
            androidx.viewpager.widget.PagerAdapter r2 = r5.getAdapter()
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter
            if (r0 == 0) goto L68
            com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter r2 = (com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter) r2
            if (r2 == 0) goto L68
            int r1 = r5.getCurrentItem()
            int r0 = r1 + (-1)
            int r1 = r1 + 1
            if (r0 < 0) goto L2a
            boolean r0 = r2.isLazyItem(r0)
            if (r0 == 0) goto L2a
            r3 = 1
        L2a:
            int r0 = r2.getCount()
            if (r1 >= r0) goto L67
            boolean r0 = r2.isLazyItem(r1)
            if (r0 == 0) goto L67
            return r4
        L37:
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.xtab.XTabContainerViewPager
            if (r0 == 0) goto L68
            androidx.viewpager.widget.ViewPager r5 = (androidx.viewpager.widget.ViewPager) r5
            androidx.viewpager.widget.PagerAdapter r2 = r5.getAdapter()
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter
            if (r0 == 0) goto L68
            com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter r2 = (com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter) r2
            if (r2 == 0) goto L68
            int r1 = r5.getCurrentItem()
            int r0 = r1 + (-1)
            int r1 = r1 + 1
            if (r0 < 0) goto L5a
            boolean r0 = r2.isLazyItem(r0)
            if (r0 == 0) goto L5a
            r3 = 1
        L5a:
            int r0 = r2.getCount()
            if (r1 >= r0) goto L67
            boolean r0 = r2.isLazyItem(r1)
            if (r0 == 0) goto L67
            return r4
        L67:
            return r3
        L68:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2feed.helper.C2MoveAnimHelper.LJJIII(X.1BMn):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIJJLI(InterfaceC2207861BMn viewPager) {
        LazyFragmentPagerAdapter lazyFragmentPagerAdapter;
        LazyFragmentPagerAdapter lazyFragmentPagerAdapter2;
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        C2206941BIz c2206941BIz = C1BJI.LIZ;
        c2206941BIz.LIZJ = Long.valueOf(System.currentTimeMillis());
        if (viewPager instanceof XTabContainerCustomViewPager) {
            CustomViewPager customViewPager = (CustomViewPager) viewPager;
            PagerAdapter adapter = customViewPager.getAdapter();
            if ((adapter instanceof LazyFragmentPagerAdapter) && (lazyFragmentPagerAdapter2 = (LazyFragmentPagerAdapter) adapter) != null) {
                int currentItem = customViewPager.getCurrentItem();
                int i = currentItem - 1;
                int i2 = currentItem + 1;
                if (i >= 0 && lazyFragmentPagerAdapter2.isLazyItem(i)) {
                    ViewGroup viewGroup = (ViewGroup) viewPager;
                    lazyFragmentPagerAdapter2.startUpdate(viewGroup);
                    lazyFragmentPagerAdapter2.addLazyItem(viewGroup, i);
                    lazyFragmentPagerAdapter2.finishUpdate(viewGroup);
                }
                if (i2 < lazyFragmentPagerAdapter2.getCount() && lazyFragmentPagerAdapter2.isLazyItem(i2)) {
                    ViewGroup viewGroup2 = (ViewGroup) viewPager;
                    lazyFragmentPagerAdapter2.startUpdate(viewGroup2);
                    lazyFragmentPagerAdapter2.addLazyItem(viewGroup2, i2);
                    lazyFragmentPagerAdapter2.finishUpdate(viewGroup2);
                }
            }
        } else if (viewPager instanceof XTabContainerViewPager) {
            ViewPager viewPager2 = (ViewPager) viewPager;
            PagerAdapter adapter2 = viewPager2.getAdapter();
            if ((adapter2 instanceof LazyFragmentPagerAdapter) && (lazyFragmentPagerAdapter = (LazyFragmentPagerAdapter) adapter2) != null) {
                int currentItem2 = viewPager2.getCurrentItem();
                int i3 = currentItem2 - 1;
                int i4 = currentItem2 + 1;
                if (i3 >= 0 && lazyFragmentPagerAdapter.isLazyItem(i3)) {
                    ViewGroup viewGroup3 = (ViewGroup) viewPager;
                    lazyFragmentPagerAdapter.startUpdate(viewGroup3);
                    lazyFragmentPagerAdapter.addLazyItem(viewGroup3, i3);
                    lazyFragmentPagerAdapter.finishUpdate(viewGroup3);
                }
                if (i4 < lazyFragmentPagerAdapter.getCount() && lazyFragmentPagerAdapter.isLazyItem(i4)) {
                    ViewGroup viewGroup4 = (ViewGroup) viewPager;
                    lazyFragmentPagerAdapter.startUpdate(viewGroup4);
                    lazyFragmentPagerAdapter.addLazyItem(viewGroup4, i4);
                    lazyFragmentPagerAdapter.finishUpdate(viewGroup4);
                }
            }
        }
        c2206941BIz.LIZLLL = Long.valueOf(System.currentTimeMillis());
    }

    public static ValueAnimator LJIIZILJ(long j, Interpolator interpolator) {
        float f;
        if (TiktokSkinHelper.isNightMode()) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, f);
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.setInterpolator(interpolator);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0WRM
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
                IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility != null) {
                    Object animatedValue = it.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    bottomTabAbility.UP0(((Float) animatedValue).floatValue(), false, true);
                }
            }
        });
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }

    public static ValueAnimator LJIJ(long j, Interpolator interpolator) {
        float f;
        if (TiktokSkinHelper.isNightMode()) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, 0.0f);
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.setInterpolator(interpolator);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0WRN
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
                IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility != null) {
                    Object animatedValue = it.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    bottomTabAbility.UP0(((Float) animatedValue).floatValue(), false, true);
                }
            }
        });
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }

    public static void LJJI(View single, View view) {
        Intrinsics.checkNotNullParameter(single, "single");
        Intrinsics.checkNotNullParameter(view, "double");
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setElevation(0.0f);
        single.setBackgroundResource(R.drawable.__res_0x7f08130b);
        single.setElevation(0.0f);
        single.setTranslationX(0.0f);
        single.setTranslationY(0.0f);
        single.setScaleX(1.0f);
        single.setScaleY(1.0f);
        LJJII(single);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIJI(View view, String str, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getId() == R.id.ij2 && (view instanceof LayoutCheckFrameLayout) && (view instanceof C1BJU)) {
            ((C1BJU) view).LIZ(str, z);
        }
    }

    public static void LJJ(View single, View view, boolean z) {
        Intrinsics.checkNotNullParameter(single, "single");
        Intrinsics.checkNotNullParameter(view, "double");
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setElevation(0.0f);
        View viewLJIIJ = LJIIJ(view);
        if (viewLJIIJ != null) {
            viewLJIIJ.setPadding(0, LJIIL(), 0, LJIIIZ());
            viewLJIIJ.setScaleX(1.0f);
        }
        single.setBackgroundResource(R.drawable.__res_0x7f08130b);
        single.setElevation(0.0f);
        single.setTranslationX(0.0f);
        single.setTranslationY(0.0f);
        single.setScaleX(1.0f);
        single.setScaleY(1.0f);
        single.setAlpha(1.0f);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(single, R.id.s73);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, 0, 0, 0);
        }
        if (z) {
            LJJII(single);
            LJJII(view);
        }
    }

    public static ValueAnimator LJFF(View view, float f, long j, Interpolator interpolator) {
        if (view == null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "ofFloat(...)");
            return valueAnimatorOfFloat;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, f);
        objectAnimatorOfFloat.setDuration(j);
        if (interpolator != null) {
            objectAnimatorOfFloat.setInterpolator(interpolator);
        }
        return objectAnimatorOfFloat;
    }

    public static void LJIL(Aweme aweme, String refreshMethod, String enterFrom, boolean z) {
        String aid;
        Intrinsics.checkNotNullParameter(refreshMethod, "refreshMethod");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            bottomTabAbility.lm("HOME", z);
        }
        InterfaceC2206011BFk iMFSwipeRefreshAbility = EzHomePage.getIMFSwipeRefreshAbility();
        if (iMFSwipeRefreshAbility != null) {
            iMFSwipeRefreshAbility.lp(1, "");
        }
        if (!Intrinsics.areEqual(enterFrom, "homepage_square") && Intrinsics.areEqual(enterFrom, "homepage_hot") && aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        C1BFN.LIZIZ(enterFrom, refreshMethod, aid, new LinkedHashMap());
    }

    public static final void LIZJ(int i, int i2, int i3, int i4, float f, float f2, boolean z, View view, float f3) {
        final float f4 = ((i - i2) * f3) + i2;
        final float f5 = ((i3 - i4) * f3) + i4;
        final float f6 = ((f - f2) * f3) + f2;
        if (!z) {
            f4 = 0.0f;
            f5 = 0.0f;
        }
        view.setOutlineProvider(new ViewOutlineProvider() { // from class: X.08J5
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view2, Outline outline) {
                if (outline != null) {
                    int i5 = (int) f4;
                    Intrinsics.checkNotNull(view2);
                    outline.setRoundRect(0, i5, view2.getWidth(), view2.getHeight() - ((int) f5), f6);
                }
            }
        });
        view.setClipToOutline(true);
        view.invalidate();
    }

    public static ValueAnimator LIZLLL(final View view, final int i, final int i2, final int i3, final int i4, long j, Interpolator interpolator, final boolean z, List list) {
        if (view == null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "ofFloat(...)");
            return valueAnimatorOfFloat;
        }
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        if (interpolator != null) {
            valueAnimatorOfFloat2.setInterpolator(interpolator);
        }
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.03Xv
            public final /* synthetic */ float e = 0.0f;
            public final /* synthetic */ float f = 0.0f;
            public final /* synthetic */ float g = 0.0f;
            public final /* synthetic */ float h = 0.0f;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
                int i5 = i2;
                int i6 = i;
                int i7 = i4;
                int i8 = i3;
                float f = this.e;
                float f2 = this.f;
                float f3 = this.g;
                float f4 = this.h;
                View view2 = view;
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                view2.setPadding((int) (((f - f2) * fFloatValue) + f2), (int) (((i5 - i6) * fFloatValue) + i6), (int) (((f3 - f4) * fFloatValue) + f4), (int) (((i7 - i8) * fFloatValue) + i8));
            }
        });
        valueAnimatorOfFloat2.setDuration(j);
        if (C2PreviewWindowLayoutConfig.LIZJ()) {
            if (list != null) {
                list.add(new C1BJS(z) { // from class: X.1BJK
                    public final /* synthetic */ float LJFF = 0.0f;
                    public final /* synthetic */ float LJI = 0.0f;
                    public final /* synthetic */ float LJII = 0.0f;
                    public final /* synthetic */ float LJIIIIZZ = 0.0f;

                    @Override // X.C1BJS
                    public final void LIZ() {
                        int i5 = i2;
                        int i6 = i;
                        int i7 = i4;
                        int i8 = i3;
                        float f = this.LJFF;
                        float f2 = this.LJI;
                        float f3 = this.LJII;
                        float f4 = this.LJIIIIZZ;
                        view.setPadding((int) (((f - f2) * 1.0f) + f2), (int) (((i5 - i6) * 1.0f) + i6), (int) (((f3 - f4) * 1.0f) + f4), (int) (((i7 - i8) * 1.0f) + i8));
                    }
                });
                ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                Intrinsics.checkNotNull(valueAnimatorOfFloat3);
                return valueAnimatorOfFloat3;
            }
            Intrinsics.checkNotNull(valueAnimatorOfFloat2);
            return valueAnimatorOfFloat2;
        }
        Intrinsics.checkNotNull(valueAnimatorOfFloat2);
        return valueAnimatorOfFloat2;
    }

    public static ObjectAnimator[] LJII(final View view, float f, float f2, final float f3, final float f4, long j, long j2, Interpolator interpolator, final boolean z, List list) {
        Intrinsics.checkNotNullParameter(view, "view");
        float width = view.getWidth();
        float height = view.getHeight();
        final float f5 = f - ((width - (f3 * width)) / 2.0f);
        final float f6 = f2 - ((height - (f4 * height)) / 2);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, f3);
        objectAnimatorOfFloat.setDuration(j);
        objectAnimatorOfFloat.setInterpolator(interpolator);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, f4);
        objectAnimatorOfFloat2.setDuration(j);
        objectAnimatorOfFloat2.setInterpolator(interpolator);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_X, f5);
        objectAnimatorOfFloat3.setDuration(j2);
        objectAnimatorOfFloat3.setInterpolator(interpolator);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, f6);
        objectAnimatorOfFloat4.setDuration(j2);
        objectAnimatorOfFloat4.setInterpolator(interpolator);
        if (C2PreviewWindowLayoutConfig.LIZJ()) {
            if (list != null) {
                list.add(new C1BJS(z) { // from class: com.ss.android.ugc.aweme.c2feed.helper.C2MoveAnimHelper$dynamicMoveViewToPos$1$1
                    @Override // X.C1BJS
                    public final void LIZ() {
                        Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new Function0[]{new ALambdaS33S0100001_46(view, f3, 0), new ALambdaS33S0100001_46(view, f4, 1), new ALambdaS33S0100001_46(view, f5, 2), new ALambdaS33S0100001_46(view, f6, 3)}).iterator();
                        while (it.hasNext()) {
                            ((Function0) it.next()).invoke();
                        }
                    }
                });
                return new ObjectAnimator[0];
            }
            return new ObjectAnimator[]{objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4};
        }
        return new ObjectAnimator[]{objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4};
    }

    public static ValueAnimator LIZ(final View view, final int i, final int i2, final int i3, final int i4, final float f, final int i5, final int i6, final int i7, final int i8, final float f2, long j) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0M2F
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                int i9 = i5;
                final float f3 = ((i9 - r0) * fFloatValue) + i;
                int i10 = i6;
                final float f4 = ((i10 - r0) * fFloatValue) + i2;
                int i11 = i7;
                final float f5 = ((i11 - r0) * fFloatValue) + i3;
                int i12 = i8;
                final float f6 = ((i12 - r0) * fFloatValue) + i4;
                float f7 = f2;
                float f8 = f;
                final float f9 = ((f7 - f8) * fFloatValue) + f8;
                view.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0M2E
                    @Override // android.view.ViewOutlineProvider
                    public final void getOutline(View view2, Outline outline) {
                        if (outline != null) {
                            int i13 = (int) f5;
                            int i14 = (int) f3;
                            Intrinsics.checkNotNull(view2);
                            outline.setRoundRect(i13, i14, view2.getWidth() - ((int) f6), view2.getHeight() - ((int) f4), f9 / view2.getScaleY());
                        }
                    }
                });
                view.setClipToOutline(true);
                view.invalidate();
            }
        });
        valueAnimatorOfFloat.setDuration(j);
        if (C2HideButtonAndChangeAnimExp.LIZ()) {
            valueAnimatorOfFloat.setInterpolator(new PathInterpolator(0.33f, 1.0f, 0.68f, 1.0f));
        }
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }

    public static ValueAnimator LIZIZ(C2MoveAnimHelper c2MoveAnimHelper, final View view, final int i, final int i2, final float f, final int i3, final int i4, final float f2, long j, Interpolator interpolator, boolean z, List list, int i5) {
        final boolean z2;
        Interpolator interpolator2 = interpolator;
        long j2 = j;
        if ((i5 & 128) != 0) {
            j2 = 300;
        }
        List list2 = null;
        if ((i5 & 256) != 0) {
            interpolator2 = null;
        }
        final boolean z3 = false;
        if ((i5 & 512) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i5 & 1024) == 0) {
            z3 = z;
        }
        if ((i5 & 2048) == 0) {
            list2 = list;
        }
        c2MoveAnimHelper.getClass();
        if (view == null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "ofFloat(...)");
            return valueAnimatorOfFloat;
        }
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        if (interpolator2 != null) {
            valueAnimatorOfFloat2.setInterpolator(interpolator2);
        }
        final boolean z4 = z2;
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.1BJ7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
                int i6 = i3;
                int i7 = i;
                int i8 = i4;
                int i9 = i2;
                float f3 = f2;
                float f4 = f;
                boolean z5 = z4;
                View view2 = view;
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                C2MoveAnimHelper.LIZJ(i6, i7, i8, i9, f3, f4, z5, view2, ((Float) animatedValue).floatValue());
            }
        });
        valueAnimatorOfFloat2.setDuration(j2);
        if (C2PreviewWindowLayoutConfig.LIZJ()) {
            if (list2 != null) {
                list2.add(new C1BJS(z3) { // from class: X.1BJJ
                    @Override // X.C1BJS
                    public final void LIZ() {
                        C2MoveAnimHelper.LIZJ(i3, i, i4, i2, f2, f, z2, view, 1.0f);
                    }
                });
                ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                Intrinsics.checkNotNull(valueAnimatorOfFloat3);
                return valueAnimatorOfFloat3;
            }
            Intrinsics.checkNotNull(valueAnimatorOfFloat2);
            return valueAnimatorOfFloat2;
        }
        Intrinsics.checkNotNull(valueAnimatorOfFloat2);
        return valueAnimatorOfFloat2;
    }
}
