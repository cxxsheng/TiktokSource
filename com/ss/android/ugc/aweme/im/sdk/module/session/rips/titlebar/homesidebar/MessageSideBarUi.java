package com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.homesidebar;

import X.C0XOL;
import X.C0XRK;
import X.C1865690yXc;
import X.C1FJ4;
import X.C2254851D7g;
import X.C2289108rG;
import X.C853210XSi;
import X.C856190Xba;
import X.InterfaceC1728110uxi;
import X.InterfaceC20517815Af;
import X.InterfaceC2254871D7i;
import X.InterfaceC829820Wa9;
import Y.ACListenerS42S0100000_4;
import Y.ATListenerS652S0100000_48;
import android.text.TextPaint;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.ImageView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.homepage.config.HomePageLeftEntranceList;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.BasicTitleBarUI;
import com.ss.android.ugc.aweme.im.service.experiment.IMMessageTabBigFontOpt;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes44.dex */
public final class MessageSideBarUi extends BasicTitleBarUI<MessageSideBarLogic, C856190Xba> implements InterfaceC20517815Af {
    public static final C2254851D7g Companion = new Object() { // from class: X.1D7g
    };
    public DuxBadgeView badgeView;
    public ViewGroup contentContainer;
    public C853210XSi currentBadgeStatus;
    public ImageView defaultIconView;
    public float touchSlop;

    @Override // X.InterfaceC20517815Af
    public void addCustomView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // X.InterfaceC20517815Af
    public void bindEntrance(InterfaceC2254871D7i entrance) {
        Intrinsics.checkNotNullParameter(entrance, "entrance");
    }

    public int getCurrentStatus() {
        return 0;
    }

    @Override // X.InterfaceC20517815Af
    public void hideCustomView(boolean z) {
    }

    @Override // X.InterfaceC20517815Af
    public void init(InterfaceC2254871D7i realEntrance) {
        Intrinsics.checkNotNullParameter(realEntrance, "realEntrance");
    }

    @Override // X.InterfaceC20517815Af
    public boolean isVisible() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1859;
    }

    public void onReset() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.BasicTitleBarUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC20517815Af
    public void setContentSize(int i, int i2) {
    }

    public void setEntranceVisibility(int i) {
    }

    @Override // X.InterfaceC20517815Af
    public void setIconViewAlpha(float f) {
    }

    @Override // X.InterfaceC20517815Af
    public void showCustomView(boolean z) {
    }

    @Override // X.InterfaceC20517815Af
    public void updateBadgeStyle(int i) {
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // X.InterfaceC20517815Af
    public View getView() {
        return getMyView();
    }

    @Override // X.InterfaceC20517815Af
    public void hideDotAndBadge() {
        DuxBadgeView duxBadgeView = this.badgeView;
        if (duxBadgeView != null) {
            duxBadgeView.hide();
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C856190Xba initialState() {
        return new C856190Xba(0);
    }

    @Override // X.InterfaceC20517815Af
    public ViewGroup getContentContainerView() {
        ViewGroup viewGroup = this.contentContainer;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentContainer");
            return null;
        }
        return viewGroup;
    }

    @Override // X.InterfaceC20517815Af
    public ImageView getIconView() {
        ImageView imageView = this.defaultIconView;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultIconView");
            return null;
        }
        return imageView;
    }

    @Override // X.InterfaceC20517815Af
    public int getShowingBadgeType() {
        DuxBadgeView duxBadgeView = this.badgeView;
        if (duxBadgeView == null || duxBadgeView.getVisibility() != 0) {
            return -1;
        }
        return duxBadgeView.getMode();
    }

    @Override // X.InterfaceC20517815Af
    public boolean isAnyBadgeShowing() {
        DuxBadgeView duxBadgeView = this.badgeView;
        if (duxBadgeView == null || duxBadgeView.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    private final void prefetch() {
        C0XRK c0xrk;
        InterfaceC829820Wa9 homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility();
        if ((homeSideBarAbility instanceof C0XRK) && (c0xrk = (C0XRK) homeSideBarAbility) != null) {
            c0xrk.Y1();
        }
    }

    @Override // X.InterfaceC20517815Af
    public String getBadgeContent() {
        DuxBadgeView duxBadgeView;
        CharSequence text;
        DuxBadgeView duxBadgeView2 = this.badgeView;
        boolean z = false;
        if (duxBadgeView2 != null && duxBadgeView2.getVisibility() == 0) {
            z = true;
        }
        if (!z || (duxBadgeView = this.badgeView) == null || (text = duxBadgeView.getText()) == null) {
            return null;
        }
        return text.toString();
    }

    public int getEntranceWidth() {
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // X.InterfaceC20517815Af
    public Integer getShowingBadgeStyle() {
        DuxBadgeView duxBadgeView = this.badgeView;
        if (duxBadgeView == null || duxBadgeView.getVisibility() != 0) {
            return null;
        }
        return 0;
    }

    @Override // X.InterfaceC20517815Af
    public void showRedDot() {
        ensureBadgeView();
        DuxBadgeView duxBadgeView = this.badgeView;
        if (duxBadgeView != null) {
            duxBadgeView.setMode(1);
            duxBadgeView.setDotSize(8);
            relocationBadge();
            duxBadgeView.setVisibility(0);
        }
    }

    private final void ensureBadgeView() {
        if (this.badgeView != null) {
            return;
        }
        DuxBadgeView duxBadgeView = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id._46__res_0x7f0ac9ec)).inflate(), R.id._0xo_res_0x7f0aaf32);
        this.badgeView = duxBadgeView;
        if (duxBadgeView != null) {
            duxBadgeView.setUseDefaultDraw(false);
            duxBadgeView.bringToFront();
        }
    }

    private final Pair<Integer, Integer> getDefaultBadgeTranslation() {
        if (this.badgeView != null) {
            ViewGroup viewGroup = this.contentContainer;
            ViewGroup viewGroup2 = null;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentContainer");
                viewGroup = null;
            }
            int right = viewGroup.getRight();
            ViewGroup viewGroup3 = this.contentContainer;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentContainer");
            } else {
                viewGroup2 = viewGroup3;
            }
            return new Pair<>(Integer.valueOf(right), Integer.valueOf(viewGroup2.getTop()));
        }
        return new Pair<>(0, 0);
    }

    private final void relocationBadge() {
        Pair pair;
        DuxBadgeView duxBadgeView = this.badgeView;
        if (duxBadgeView != null) {
            duxBadgeView.measure(0, 0);
            if (duxBadgeView.getMode() != 1) {
                pair = new Pair(Integer.valueOf((-duxBadgeView.getMeasuredWidth()) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            } else {
                pair = new Pair(Integer.valueOf((-duxBadgeView.getMeasuredWidth()) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            }
            int iIntValue = ((Number) pair.getFirst()).intValue();
            int iIntValue2 = ((Number) pair.getSecond()).intValue();
            Pair<Integer, Integer> defaultBadgeTranslation = getDefaultBadgeTranslation();
            int iIntValue3 = defaultBadgeTranslation.getFirst().intValue();
            int iIntValue4 = defaultBadgeTranslation.getSecond().intValue();
            if (iIntValue3 == 0 && iIntValue4 == 0) {
                ViewGroup viewGroup = this.contentContainer;
                if (viewGroup == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentContainer");
                    viewGroup = null;
                }
                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                duxBadgeView.setTranslationX(iIntValue + marginLayoutParams.width + marginLayoutParams.getMarginStart());
                duxBadgeView.setTranslationY(iIntValue2 + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                return;
            }
            duxBadgeView.setTranslationX(iIntValue + iIntValue3);
            duxBadgeView.setTranslationY(iIntValue2 + iIntValue4);
        }
    }

    private final void initAccessibility(View view) {
        view.setImportantForAccessibility(1);
        ViewCompat.setAccessibilityDelegate(view, new AccessibilityDelegateCompat() { // from class: X.0XUl
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                int iIntValue;
                Integer intOrNull;
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setClassName(Button.class.getName());
                int showingBadgeType = this.a.getShowingBadgeType();
                if (showingBadgeType != 1) {
                    if (showingBadgeType != 2) {
                        info.setContentDescription("侧边栏");
                        return;
                    }
                    String badgeContent = this.a.getBadgeContent();
                    if (badgeContent != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(badgeContent)) != null) {
                        iIntValue = intOrNull.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("侧边栏有");
                    sb.append(iIntValue);
                    sb.append("条未读消息");
                    info.setContentDescription(StringBuilderCache.release(sb));
                    return;
                }
                info.setContentDescription("侧边栏有新消息");
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessageSideBarUi(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, DisplayTiming.WithFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.touchSlop = TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.currentBadgeStatus = new C853210XSi(false, -1, "");
    }

    @Override // X.InterfaceC20517815Af
    public void showCountBadge(int i) {
        if (i <= 0) {
            return;
        }
        ensureBadgeView();
        DuxBadgeView duxBadgeView = this.badgeView;
        if (duxBadgeView != null) {
            duxBadgeView.setMode(2);
            TextPaint paint = duxBadgeView.getPaint();
            if (paint != null) {
                paint.setFakeBoldText(true);
            }
            setBadgeViewSize(16, 11.0f);
            duxBadgeView.setCount(i);
            relocationBadge();
            duxBadgeView.setVisibility(0);
        }
    }

    @Override // X.InterfaceC20517815Af
    public void showTextBadge(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (text.length() == 0) {
            return;
        }
        ensureBadgeView();
        DuxBadgeView duxBadgeView = this.badgeView;
        if (duxBadgeView != null) {
            duxBadgeView.setMode(3);
            TextPaint paint = duxBadgeView.getPaint();
            if (paint != null) {
                paint.setFakeBoldText(false);
            }
            setBadgeViewSize(16, 10.0f);
            duxBadgeView.setText(text);
            relocationBadge();
            duxBadgeView.setVisibility(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.BasicTitleBarUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.content_container);
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (IMMessageTabBigFontOpt.LIZ()) {
            List<Integer> list = ZoomUtils.LIZ;
            Intrinsics.checkNotNull(viewGroup);
            ZoomUtils.LIZ(32.0f, 32.0f, viewGroup);
        }
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "apply(...)");
        this.contentContainer = viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id._0xp_res_0x7f0aaf33);
        HomeSideBarServiceProxy homeSideBarServiceProxy = HomeSideBarServiceProxy.INSTANCE;
        ((SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2).setImageResource(homeSideBarServiceProxy.getSideBarDefaultIconResIds(TiktokSkinHelper.isNightMode()));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "apply(...)");
        this.defaultIconView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        C1FJ4 c1fj4 = C1FJ4.LIZ;
        updateEntranceSpace(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.J3(0), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.K4(0), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.A3(0), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.z4(0), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(myView, new ACListenerS42S0100000_4(this, 375));
        this.touchSlop = ViewConfiguration.get(myView.getContext()).getScaledTouchSlop();
        if (homeSideBarServiceProxy.isSideBarPreFetchExpOpen()) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(myView, new ATListenerS652S0100000_48(this, 6));
        } else {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(myView, new ATListenerS652S0100000_48(this, 7));
        }
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.homesidebar.MessageSideBarUi.onViewCreated.7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C856190Xba) obj).a;
            }
        }).observe(getLifecycleOwner(), new C2289108rG(new ALambdaS932S0100000_48(this, 224)));
        C0XOL.LIZIZ.LJI(0, "");
        initAccessibility(myView);
    }

    public final void mobRedShow(String str, String str2) {
        String strRQ;
        C0XOL c0xol = C0XOL.LIZIZ;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null || (strRQ = bottomTabAbility.rQ()) == null) {
            strRQ = "";
        }
        c0xol.LJIILIIL("homepage_notification", strRQ, str, str2, HomePageLeftEntranceList.HOMEPAGE_LEFT_SIDEBAR.getId());
    }

    private final void setBadgeViewSize(int i, float f) {
        DuxBadgeView duxBadgeView = this.badgeView;
        if (duxBadgeView != null) {
            if (IMMessageTabBigFontOpt.LIZ()) {
                int i2 = (int) (i * PlatformAbility.LIZIZ.getFont().getFontMode().LIZ);
                AhaUtil.Companion.getClass();
                duxBadgeView.LJJ(C1865690yXc.LIZLLL(f, duxBadgeView.getContext()), i2);
                return;
            }
            duxBadgeView.LJJ(f, i);
        }
    }

    public final boolean onEntranceTouchOld(View view, MotionEvent motionEvent) {
        Integer numValueOf;
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
            if (numValueOf.intValue() == 0) {
                C0XOL.LIZIZ.LJIIZILJ();
                return false;
            }
            if (numValueOf.intValue() == 2) {
                if (pointInView(view, motionEvent.getX(), motionEvent.getY(), this.touchSlop)) {
                    return false;
                }
                C0XOL.LIZIZ.LJIIIIZZ();
                return false;
            }
            if (numValueOf.intValue() != 3) {
                return false;
            }
            C0XOL.LIZIZ.LJIIIIZZ();
            return false;
        }
        return false;
    }

    public final boolean onEntranceTouchWithPreFetch(View view, MotionEvent motionEvent) {
        Integer numValueOf;
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
            if (numValueOf.intValue() == 0) {
                C0XOL.LIZIZ.LJIIZILJ();
                prefetch();
                return false;
            }
            if (numValueOf.intValue() == 2) {
                if (pointInView(view, motionEvent.getX(), motionEvent.getY(), this.touchSlop)) {
                    return false;
                }
                C0XOL.LIZIZ.LJIIIIZZ();
                return false;
            }
            if (numValueOf.intValue() != 3) {
                return false;
            }
            C0XOL.LIZIZ.LJIIIIZZ();
            return false;
        }
        return false;
    }

    private final boolean pointInView(View view, float f, float f2, float f3) {
        float f4 = -f3;
        if (f >= f4 && f2 >= f4 && f < (view.getRight() - view.getLeft()) + f3 && f2 < (view.getBottom() - view.getTop()) + f3) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC20517815Af
    public void updateEntranceSpace(int i, int i2, int i3, int i4, boolean z) {
        ViewGroup viewGroup = this.contentContainer;
        ViewGroup viewGroup2 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentContainer");
            viewGroup = null;
        }
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMarginStart(i3);
            marginLayoutParams.setMarginEnd(i4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, marginLayoutParams);
            View myView = getMyView();
            ViewGroup.LayoutParams layoutParams2 = myView.getLayoutParams();
            if (layoutParams2 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.setMarginStart(i);
                marginLayoutParams2.setMarginEnd(i2);
                ViewGroup viewGroup3 = this.contentContainer;
                if (viewGroup3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentContainer");
                } else {
                    viewGroup2 = viewGroup3;
                }
                ViewGroup.LayoutParams layoutParams3 = viewGroup2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                marginLayoutParams2.width = Integer.valueOf(marginLayoutParams3.width + marginLayoutParams3.getMarginStart() + marginLayoutParams3.getMarginEnd()).intValue();
                marginLayoutParams2.height = -1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(myView, marginLayoutParams2);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }
}
