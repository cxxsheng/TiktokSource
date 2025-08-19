package com.ss.android.ugc.aweme.teen.homepage.bottomview;

import X.AbstractC1306500jzh;
import X.C0XNL;
import X.C1307500k1J;
import X.C1307530k1M;
import X.C1307540k1N;
import X.C1307640k1X;
import X.C1312880k9z;
import X.C14HE;
import X.C920003bv;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.api.IHomepageService;
import com.ss.android.ugc.aweme.experiment.HpTabBarDisableManualReleaseBitmapExp;
import com.ss.android.ugc.aweme.experiment.HpTabBarSupportsTransparentSkinExp;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.teen.api.TeenServiceProxy;
import com.ss.android.ugc.aweme.teen.common.settings.TeenC2RecommendExp;
import com.ss.android.ugc.aweme.teen.creation.api.TeenCreationSettings;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.HomePageTabActivityVM;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.HomePageTabActivityVMKt;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.MainPageDataViewModel;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.ScrollSwitchViewModel;
import com.ss.android.ugc.aweme.teen.launch.util.TeenLaunchTaskUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MainBottomTabView extends LinearLayout {
    public static final /* synthetic */ int n = 0;
    public LinearLayout a;
    public View b;
    public int c;
    public final LinkedHashMap<String, AbstractC1306500jzh> d;
    public String e;
    public Drawable f;
    public Drawable g;
    public final HashMap<Integer, Pair<Drawable, Drawable>> h;
    public HashMap<String, Bitmap> i;
    public HashMap<String, Bitmap> j;
    public FragmentActivity k;
    public HomePageTabActivityVM l;

    /* renamed from: m, reason: collision with root package name */
    public int f12978m;

    public final String getCurrentTab() {
        return this.e;
    }

    public final LinearLayout getMTabRootView() {
        LinearLayout linearLayout = this.a;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mTabRootView");
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        HomepageCommonService.LJII().LJIILJJIL(new C1307640k1X(this));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LJFF();
        C1312880k9z.LIZIZ.LJ(null);
    }

    public final void LJFF() {
        Collection<Bitmap> collectionValues;
        Collection<Bitmap> collectionValues2;
        if (!((Boolean) HpTabBarDisableManualReleaseBitmapExp.LIZ.getValue()).booleanValue()) {
            try {
                HashMap<String, Bitmap> map = this.i;
                if (map != null && (collectionValues2 = map.values()) != null) {
                    for (Bitmap bitmap : collectionValues2) {
                        if (!bitmap.isRecycled()) {
                            bitmap.recycle();
                        }
                    }
                }
                HashMap<String, Bitmap> map2 = this.j;
                if (map2 != null && (collectionValues = map2.values()) != null) {
                    for (Bitmap bitmap2 : collectionValues) {
                        if (!bitmap2.isRecycled()) {
                            bitmap2.recycle();
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.ho.bot16.mai21", "releaseBackgroundRes", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        this.f = null;
        this.g = null;
        HashMap<String, Bitmap> map3 = this.i;
        if (map3 != null) {
            map3.clear();
        }
        HashMap<String, Bitmap> map4 = this.j;
        if (map4 != null) {
            map4.clear();
        }
        this.h.clear();
    }

    public final void setCurrentTab(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.e = str;
    }

    public final void setMTabRootView(LinearLayout linearLayout) {
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.a = linearLayout;
    }

    public final AbstractC1306500jzh LIZ(String str) {
        return this.d.get(str);
    }

    public final boolean LIZJ(String str) {
        if (!TiktokSkinHelper.isNightMode()) {
            if (TextUtils.equals(str, "TEEN_TAB_HOME")) {
                if (HomePageTabActivityVMKt.getRecommendTabIsSelected(this.l) && HomePageTabActivityVMKt.getRecommendC2IsSelected(this.l)) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void LJI(int i) {
        if (i > 0) {
            int size = i / this.d.size();
            for (AbstractC1306500jzh abstractC1306500jzh : this.d.values()) {
                Intrinsics.checkNotNullExpressionValue(abstractC1306500jzh, "next(...)");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(abstractC1306500jzh, new LinearLayout.LayoutParams(size, -1));
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ho.bot16.mai21", "com_ss_android_ugc_aweme_teen_homepage_bottomview_MainBottomTabView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setActivity(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.k = activity;
        if (this.l == null) {
            this.l = (HomePageTabActivityVM) ViewModelProviders.of(activity).get(HomePageTabActivityVM.class);
        }
        TeenLaunchTaskUtils.LIZIZ(new ALambdaS859S0100000_28(this, 807), AFLambdaS326S0000000_28.get$arr$(578));
    }

    public final void LIZLLL(String toTab) {
        int i;
        C1307540k1N c1307540k1N;
        C1307540k1N c1307540k1N2;
        Intrinsics.checkNotNullParameter(toTab, "toTab");
        boolean zEquals = TextUtils.equals(toTab, "TEEN_TAB_HOME");
        int i2 = R.color.Transparent;
        if (zEquals && (!HomePageTabActivityVMKt.getRecommendTabIsSelected(this.l) || !HomePageTabActivityVMKt.getRecommendC2IsSelected(this.l))) {
            i = R.color.__res_0x7f0600fc;
        } else if (TiktokSkinHelper.isNightMode()) {
            i2 = R.color.ConstBGInverse;
            i = R.color.Transparent;
        } else {
            i = R.color.__res_0x7f0600f2;
            i2 = R.color.BGReverse;
        }
        if (i2 != this.c) {
            View view = this.b;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDivider");
                view = null;
            }
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i));
            setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i2));
            this.c = i2;
            if (i2 == R.color.BGReverse) {
                AbstractC1306500jzh abstractC1306500jzh = this.d.get("TEEN_TAB_PUBLISH");
                if ((abstractC1306500jzh instanceof C1307540k1N) && (c1307540k1N2 = (C1307540k1N) abstractC1306500jzh) != null) {
                    c1307540k1N2.g.setImageResource(R.drawable.__res_0x7f085e0c);
                    return;
                }
                return;
            }
            AbstractC1306500jzh abstractC1306500jzh2 = this.d.get("TEEN_TAB_PUBLISH");
            if (!(abstractC1306500jzh2 instanceof C1307540k1N) || (c1307540k1N = (C1307540k1N) abstractC1306500jzh2) == null) {
                return;
            }
            c1307540k1N.g.setImageResource(R.drawable.__res_0x7f085e0b);
        }
    }

    public final void LJ(String toTab) {
        int i;
        boolean z;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        C1307500k1J c1307500k1J;
        int i2;
        Intrinsics.checkNotNullParameter(toTab, "toTab");
        if (LIZJ(toTab)) {
            z = false;
            i = R.color.TextPrimary;
        } else {
            i = R.color.ConstTextInverse;
            z = true;
        }
        for (Map.Entry<String, AbstractC1306500jzh> entry : this.d.entrySet()) {
            String key = entry.getKey();
            AbstractC1306500jzh value = entry.getValue();
            boolean z2 = value instanceof C1307500k1J;
            if (z2 || (value instanceof C1307530k1M)) {
                value.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i));
                ImageView refreshTab = value.getRefreshTab();
                if (refreshTab != null) {
                    if (z) {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = -1;
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(refreshTab.getContext(), R.color.TextPrimary);
                    }
                    Drawable drawable = refreshTab.getDrawable();
                    if (drawable != null) {
                        DrawableCompat.wrap(drawable);
                        Drawable drawableMutate = drawable.mutate();
                        Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                        DrawableCompat.setTint(drawableMutate, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                        refreshTab.setImageDrawable(drawableMutate);
                    }
                }
            }
            if (Intrinsics.areEqual(key, "TEEN_TAB_HOME") && z2 && (c1307500k1J = (C1307500k1J) value) != null) {
                if (z) {
                    i2 = R.drawable.__res_0x7f085e12;
                } else {
                    i2 = R.drawable.__res_0x7f085e11;
                }
                c1307500k1J.setRightIcon(i2);
            }
        }
    }

    public final void LIZIZ(boolean z) {
        boolean z2;
        boolean zLJFF;
        Pair<Drawable, Drawable> pair;
        boolean zLJ;
        IHomepageService iHomepageServiceLJII = HomepageCommonService.LJII();
        boolean zAreEqual = Intrinsics.areEqual(this.e, "TEEN_TAB_HOME");
        if (zAreEqual && HomePageTabActivityVMKt.getRecommendTabIsSelected(this.l)) {
            z2 = true;
        } else {
            z2 = false;
        }
        C1312880k9z c1312880k9z = C1312880k9z.LIZIZ;
        if (c1312880k9z.LIZJ()) {
            zLJFF = c1312880k9z.LJFF(zAreEqual, z2);
        } else if ((iHomepageServiceLJII.LJIJ() && !zAreEqual) || (iHomepageServiceLJII.LJIIJ() && !z2)) {
            zLJFF = true;
        } else {
            zLJFF = false;
        }
        if (zLJFF) {
            getMTabRootView().setBackground(null);
            return;
        }
        int measuredWidth = getMeasuredWidth();
        if (measuredWidth == 0) {
            pair = TuplesKt.to(this.g, this.f);
        } else if (this.h.containsKey(Integer.valueOf(measuredWidth))) {
            pair = this.h.get(Integer.valueOf(measuredWidth));
            if (pair == null) {
                pair = TuplesKt.to(this.g, this.f);
            }
        } else {
            IHomepageService iHomepageServiceLJII2 = HomepageCommonService.LJII();
            Drawable drawableLJIILL = iHomepageServiceLJII2.LJIILL(measuredWidth, this.j);
            if (drawableLJIILL == null) {
                drawableLJIILL = this.g;
            }
            Drawable drawableLJIILL2 = iHomepageServiceLJII2.LJIILL(measuredWidth, this.i);
            if (drawableLJIILL2 == null) {
                drawableLJIILL2 = this.f;
            }
            this.h.put(Integer.valueOf(measuredWidth), TuplesKt.to(drawableLJIILL, drawableLJIILL2));
            pair = TuplesKt.to(drawableLJIILL, drawableLJIILL2);
        }
        Drawable first = pair.getFirst();
        if (first == null) {
            first = this.g;
        }
        Drawable second = pair.getSecond();
        if ((second != null || (second = this.f) != null) && first != null) {
            if (c1312880k9z.LIZJ()) {
                zLJ = c1312880k9z.LJII();
            } else {
                zLJ = HomepageCommonService.LJII().LJ();
            }
            if (zLJ) {
                if (!((Boolean) HpTabBarSupportsTransparentSkinExp.LIZ.getValue()).booleanValue() || !HomepageCommonService.LJII().LIZ()) {
                    int i = C14HE.LJIIL;
                    if (!C920003bv.LIZ.LJIIIIZZ) {
                        if (LIZJ(this.e)) {
                            getMTabRootView().setBackground(second);
                            return;
                        } else {
                            getMTabRootView().setBackground(null);
                            return;
                        }
                    }
                }
                if (TiktokSkinHelper.isNightMode()) {
                    getMTabRootView().setBackground(first);
                    return;
                } else if (LIZJ(this.e)) {
                    getMTabRootView().setBackground(second);
                    return;
                } else {
                    getMTabRootView().setBackground(first);
                    return;
                }
            }
            if (!z && (getBackground() == null || getBackground().getAlpha() == 0)) {
                return;
            }
            if (TiktokSkinHelper.isNightMode()) {
                getMTabRootView().setBackground(first);
            } else if (LIZJ(this.e)) {
                getMTabRootView().setBackground(second);
            } else {
                getMTabRootView().setBackground(first);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainBottomTabView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        FragmentActivity fragmentActivity;
        HomePageTabActivityVM homePageTabActivityVM;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = -1;
        LinkedHashMap<String, AbstractC1306500jzh> linkedHashMap = new LinkedHashMap<>();
        this.d = linkedHashMap;
        this.e = "TEEN_TAB_HOME";
        this.h = new HashMap<>();
        setOrientation(1);
        View view = null;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        this.k = fragmentActivity;
        if (fragmentActivity != null) {
            homePageTabActivityVM = (HomePageTabActivityVM) ViewModelProviders.of(fragmentActivity).get(HomePageTabActivityVM.class);
        } else {
            homePageTabActivityVM = null;
        }
        this.l = homePageTabActivityVM;
        View view2 = new View(getContext());
        this.b = view2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, new LinearLayout.LayoutParams(-1, 1));
        View view3 = this.b;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDivider");
        } else {
            view = view3;
        }
        addView(view);
        setMTabRootView(new LinearLayout(getContext()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getMTabRootView(), new LinearLayout.LayoutParams(-1, -1));
        getMTabRootView().setOrientation(0);
        addView(getMTabRootView());
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C1307500k1J c1307500k1J = new C1307500k1J(context2, R.string.__res_0x7f1188e6, true, "TEEN_TAB_HOME");
        if (TeenC2RecommendExp.INSTANCE.getEnable()) {
            TeenLaunchTaskUtils.LIZ(new ALambdaS859S0100000_28(c1307500k1J, 808), AFLambdaS326S0000000_28.get$arr$(579));
        }
        linkedHashMap.put("TEEN_TAB_HOME", c1307500k1J);
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        String string = getResources().getString(R.string.__res_0x7f1188e5);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        linkedHashMap.put("TEEN_TAB_DISCOVER", new C1307530k1M(context3, string));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("creationEnable: ");
        TeenCreationSettings teenCreationSettings = TeenCreationSettings.INSTANCE;
        sb.append(teenCreationSettings.isCreationEnable());
        CrashlyticsWrapper.log(4, "publish_icon", StringBuilderCache.release(sb));
        if (teenCreationSettings.isCreationEnable()) {
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            linkedHashMap.put("TEEN_TAB_PUBLISH", new C1307540k1N(context4));
            CrashlyticsWrapper.log(4, "publish_icon", "publish tab is added");
        }
        TeenServiceProxy.INSTANCE.getMultiAppAdapter().LIZJ();
        Context context5 = getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        linkedHashMap.put("TEEN_TAB_PROFILE", new C1307500k1J(context5, R.string.__res_0x7f1188e9, false, "TEEN_TAB_PROFILE"));
        if (getMTabRootView().getChildCount() > 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(getMTabRootView());
        }
        int screenWidth = UIUtils.getScreenWidth(getContext()) / linkedHashMap.size();
        for (Map.Entry<String, AbstractC1306500jzh> entry : linkedHashMap.entrySet()) {
            final String key = entry.getKey();
            AbstractC1306500jzh value = entry.getValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(value, new LinearLayout.LayoutParams(screenWidth, -1));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(value, new View.OnClickListener() { // from class: X.0jzK
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    ViewEventTracker.onViewClick(view4);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view4);
                    } else {
                        OperateMonitor.onClick(view4, ViewOnClickListenerC1306270jzK.class.getName());
                        LIZ(this, view4);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1306270jzK viewOnClickListenerC1306270jzK, View view4) {
                    String simpleName;
                    FragmentActivity fragmentActivity2 = viewOnClickListenerC1306270jzK.a.k;
                    if (fragmentActivity2 != null) {
                        ScrollSwitchViewModel.Companion.get(fragmentActivity2).setBottomTabClick(key);
                        MainPageDataViewModel.Companion.get(fragmentActivity2).showToRecommendGuide(false);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(viewOnClickListenerC1306270jzK.toString());
                            sb2.append(',');
                            if (view4 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view4.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ho.bot16.MainBottomTabView$setTabs$2", "com_ss_android_ugc_aweme_teen_homepage_bottomview_MainBottomTabView$setTabs$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            getMTabRootView().addView(value);
        }
        TeenLaunchTaskUtils.LIZIZ(new ALambdaS859S0100000_28(this, 805), AFLambdaS326S0000000_28.get$arr$(577));
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (HomepageCommonService.LJII().LJ() && this.f12978m != getMeasuredWidth()) {
            this.f12978m = getMeasuredWidth();
            LIZIZ(false);
        }
    }
}
