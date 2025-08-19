package com.bytedance.dux.panel;

import X.C10D1;
import X.C10MC;
import X.C192418109l;
import X.C1EDG;
import X.C564260Lxt;
import X.C829210WYa;
import X.C831970Wdc;
import X.InterfaceC192417109k;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.common.DuxConfig;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.panel.header.BasicPanelHeader;
import com.bytedance.dux.panel.pad.Location;
import com.bytedance.dux.panel.pad.PadBottomSheetBehavior;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.SimpleColorFilter;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.widget.PanelFrameLayout;
import com.bytedance.dux.widget.RadiusLayout;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class DuxBasePanelDialog extends BottomSheetDialog {
    public boolean adaptNavBarColor;
    public boolean adaptRLSlide;
    public boolean autoSwitchDayNight;
    public boolean backgroundDimEnable;
    public boolean clipTopCorner;
    public Integer collapsedHeight;
    public RadiusLayout contentContainer;
    public boolean disableAutoAdaptHeight;
    public Function1<? super MotionEvent, Boolean> dispatchTouchEvent;
    public Integer expandedHeight;
    public boolean fitsSystemWindows;
    public boolean fixedHeight;
    public boolean floatHeader;
    public RadiusLayout headerContainer;
    public Function0<Boolean> interceptDialogCancelCallback;
    public boolean invokeOnStartOnce;
    public boolean isExpandable;
    public boolean isNeedHeader;
    public Location location;
    public int maxPanelHeight;
    public Integer navBarColor;
    public Function0<Boolean> onDialogBackPressCallback;
    public int onStartFunctionInvokeCount;
    public View.OnClickListener outsideClickListener;
    public View outsideView;
    public Integer outsideViewColor;
    public DuxBasicPanel.PadCompatConfig padCompatConfig;
    public ConstraintLayout panelContainer;
    public BasicPanelHeader panelHeader;
    public boolean removeMinHeight;
    public C1EDG stateDelegate;
    public boolean useToneBg;

    public final boolean getAdaptNavBarColor() {
        return this.adaptNavBarColor;
    }

    public final boolean getAdaptRLSlide() {
        return this.adaptRLSlide;
    }

    public final boolean getAutoSwitchDayNight() {
        return this.autoSwitchDayNight;
    }

    public final boolean getBackgroundDimEnable() {
        return this.backgroundDimEnable;
    }

    public final boolean getClipTopCorner() {
        return this.clipTopCorner;
    }

    public final Integer getCollapsedHeight() {
        return this.collapsedHeight;
    }

    public final RadiusLayout getContentContainer() {
        return this.contentContainer;
    }

    public final boolean getDisableAutoAdaptHeight() {
        return this.disableAutoAdaptHeight;
    }

    public final Function1<MotionEvent, Boolean> getDispatchTouchEvent() {
        return this.dispatchTouchEvent;
    }

    /* renamed from: getExpandedHeight, reason: collision with other method in class */
    public final Integer m396getExpandedHeight() {
        return this.expandedHeight;
    }

    public final boolean getFitsSystemWindows() {
        return this.fitsSystemWindows;
    }

    public final boolean getFixedHeight() {
        return this.fixedHeight;
    }

    public final boolean getFloatHeader() {
        return this.floatHeader;
    }

    public final RadiusLayout getHeaderContainer() {
        return this.headerContainer;
    }

    public final Function0<Boolean> getInterceptDialogCancelCallback() {
        return this.interceptDialogCancelCallback;
    }

    public final boolean getInvokeOnStartOnce() {
        return this.invokeOnStartOnce;
    }

    public final Location getLocation() {
        return this.location;
    }

    public final int getMaxPanelHeight() {
        return this.maxPanelHeight;
    }

    public final Integer getNavBarColor() {
        return this.navBarColor;
    }

    public final Function0<Boolean> getOnDialogBackPressCallback() {
        return this.onDialogBackPressCallback;
    }

    public final View.OnClickListener getOutsideClickListener() {
        return this.outsideClickListener;
    }

    public final View getOutsideView() {
        return this.outsideView;
    }

    public final Integer getOutsideViewColor() {
        return this.outsideViewColor;
    }

    public final DuxBasicPanel.PadCompatConfig getPadCompatConfig() {
        return this.padCompatConfig;
    }

    public final ConstraintLayout getPanelContainer() {
        return this.panelContainer;
    }

    public final BasicPanelHeader getPanelHeader() {
        return this.panelHeader;
    }

    public final boolean getRemoveMinHeight() {
        return this.removeMinHeight;
    }

    public final C1EDG getStateDelegate() {
        return this.stateDelegate;
    }

    public final boolean getUseToneBg() {
        return this.useToneBg;
    }

    public final boolean isExpandable() {
        return this.isExpandable;
    }

    public final boolean isNeedHeader() {
        return this.isNeedHeader;
    }

    public final void hideHeader() {
        RadiusLayout radiusLayout = this.headerContainer;
        if (radiusLayout != null) {
            ViewExtensionsKt.makeGone(radiusLayout);
        }
    }

    public final void removeMinHeight() {
        View viewFindViewById = findViewById(R.id.ehu);
        if (viewFindViewById != null) {
            viewFindViewById.setMinimumHeight(0);
        }
    }

    private final BreakPointUpdate getBreakPointUpdate() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return C10D1.LIZIZ(ContextExtKt.LIZ(context), null);
    }

    @Override // com.bytedance.dux.panel.BottomSheetDialog, android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        Function0<Boolean> function0 = this.interceptDialogCancelCallback;
        if (function0 != null && function0.invoke().booleanValue()) {
            return;
        }
        super.cancel();
    }

    @Override // com.bytedance.dux.panel.BottomSheetDialog
    public boolean isPadCompatEnabled() {
        DuxBasicPanel.PadCompatConfig padCompatConfig = this.padCompatConfig;
        if (padCompatConfig == null) {
            return false;
        }
        Intrinsics.checkNotNull(padCompatConfig);
        if (!padCompatConfig.LIZLLL) {
            boolean z = DuxConfig.LIZ;
            if (!DuxConfig.LIZ) {
                return false;
            }
            DuxBasicPanel.PadCompatConfig padCompatConfig2 = this.padCompatConfig;
            Intrinsics.checkNotNull(padCompatConfig2);
            if (!padCompatConfig2.LIZ) {
                return false;
            }
        }
        return true;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        Function0<Boolean> function0 = this.onDialogBackPressCallback;
        if (function0 != null && function0.invoke().booleanValue()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.bytedance.dux.panel.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStart() {
        INVOKESPECIAL_com_bytedance_dux_panel_DuxBasePanelDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        int i = this.onStartFunctionInvokeCount + 1;
        this.onStartFunctionInvokeCount = i;
        if (this.invokeOnStartOnce && i > 1) {
            return;
        }
        onStartInternal();
    }

    private final void ensureHeaderAndContainer() {
        RadiusLayout radiusLayout;
        if (this.panelContainer == null || this.headerContainer == null || this.contentContainer == null) {
            RadiusLayout radiusLayout2 = null;
            ConstraintLayout constraintLayout = (ConstraintLayout) View.inflate(getContext(), R.layout.__res_0x7f0d0be3, null);
            this.panelContainer = constraintLayout;
            if (constraintLayout != null) {
                radiusLayout = (RadiusLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.hte);
            } else {
                radiusLayout = null;
            }
            this.headerContainer = radiusLayout;
            ConstraintLayout constraintLayout2 = this.panelContainer;
            if (constraintLayout2 != null) {
                radiusLayout2 = (RadiusLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout2, R.id.content_container);
            }
            this.contentContainer = radiusLayout2;
        }
    }

    private final int getExpandedHeight() {
        Integer num = this.expandedHeight;
        if (num != null) {
            Intrinsics.checkNotNull(num);
            return num.intValue();
        }
        Intrinsics.checkNotNullExpressionValue(getContext(), "getContext(...)");
        return (int) (DuxUnitExtensionKt.LIZIZ(r1) * 0.9d);
    }

    public final int getBgColor() {
        int i;
        if (this.autoSwitchDayNight) {
            if (this.useToneBg) {
                i = R.color.__res_0x7f060123;
            } else {
                i = R.color.__res_0x7f060121;
            }
        } else if (this.useToneBg) {
            i = R.color.__res_0x7f060167;
        } else {
            i = R.color.ConstTextInverse;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i);
    }

    private final int getPeekHeight() {
        Integer numValueOf;
        Resources resources;
        Integer num = this.collapsedHeight;
        if (num != null) {
            Intrinsics.checkNotNull(num);
            return num.intValue();
        }
        Resources resources2 = getContext().getResources();
        if (resources2 != null) {
            numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources2, "config_showNavigationBar", "bool", "android"));
        } else {
            numValueOf = null;
        }
        boolean z = false;
        if (numValueOf != null && numValueOf.intValue() > 0 && (resources = getContext().getResources()) != null && resources.getBoolean(numValueOf.intValue())) {
            z = true;
        }
        if (z) {
            Intrinsics.checkNotNullExpressionValue(getContext(), "getContext(...)");
            return (int) (DuxUnitExtensionKt.LIZIZ(r0) * 0.65d);
        }
        Intrinsics.checkNotNullExpressionValue(getContext(), "getContext(...)");
        return (int) (DuxUnitExtensionKt.LIZIZ(r0) * 0.6d);
    }

    private final void onStartInternal() {
        float fApplyDimension;
        if (this.removeMinHeight) {
            removeMinHeight();
        }
        if (this.clipTopCorner) {
            fApplyDimension = TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        } else {
            fApplyDimension = 0.0f;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadii(new float[]{fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, 0.0f, 0.0f, 0.0f, 0.0f});
        gradientDrawable.setColor(getBgColor());
        FrameLayout bottomSheet = getBottomSheet();
        if (bottomSheet != null) {
            bottomSheet.setBackground(gradientDrawable);
        }
        if (this.isExpandable) {
            setExpandedHeight(getExpandedHeight());
        }
        setFitsSystemWindow(this.fitsSystemWindows);
        getBehavior().b = this.isExpandable;
        if (this.outsideClickListener != null) {
            View viewFindViewById = findViewById(R.id.v9__res_0x7f0a9185);
            this.outsideView = viewFindViewById;
            if (viewFindViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, this.outsideClickListener);
            }
            Integer num = this.outsideViewColor;
            if (num != null) {
                setOutsideColorColor(num.intValue());
            }
        }
        adaptPortraitRLSlide(this.adaptRLSlide);
        BottomSheetBehavior<FrameLayout> behavior = getBehavior();
        C1EDG c1edg = this.stateDelegate;
        behavior.getClass();
        if (c1edg != null) {
            c1edg.LIZ(behavior);
            behavior.Q = c1edg;
        }
    }

    private final void compatibleWithPad() {
        View viewLJ;
        DuxBasicPanel.PadCompatConfig padCompatConfig;
        DuxBasicPanel.PadCompatConfig.CloseIconStyle closeIconStyle;
        int i;
        if (!isPadCompatEnabled()) {
            return;
        }
        BasicPanelHeader basicPanelHeader = this.panelHeader;
        if (basicPanelHeader != null) {
            viewLJ = basicPanelHeader.LJ();
        } else {
            viewLJ = null;
        }
        if ((viewLJ instanceof C829210WYa) && (padCompatConfig = this.padCompatConfig) != null && (closeIconStyle = padCompatConfig.LIZJ) != null && (i = C10MC.LIZ[closeIconStyle.ordinal()]) != -1) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            C829210WYa c829210WYa = (C829210WYa) viewLJ;
                            c829210WYa.getClass();
                            SimpleColorFilter simpleColorFilter = new SimpleColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c829210WYa.getContext(), R.color.TextPrimary));
                            Drawable drawable = ContextCompat.getDrawable(c829210WYa.getContext(), R.drawable.__res_0x7f08184a);
                            c829210WYa.c.setColorFilter(simpleColorFilter);
                            c829210WYa.a.setColorFilter(simpleColorFilter);
                            c829210WYa.c.setBackground(drawable);
                            c829210WYa.a.setBackground(drawable);
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        C829210WYa c829210WYa2 = (C829210WYa) viewLJ;
                        c829210WYa2.getClass();
                        SimpleColorFilter simpleColorFilter2 = new SimpleColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c829210WYa2.getContext(), R.color.TextReverse));
                        c829210WYa2.c.setColorFilter(simpleColorFilter2);
                        c829210WYa2.a.setColorFilter(simpleColorFilter2);
                        c829210WYa2.c.setBackground(null);
                        c829210WYa2.a.setBackground(null);
                    }
                } else {
                    C829210WYa c829210WYa3 = (C829210WYa) viewLJ;
                    c829210WYa3.getClass();
                    SimpleColorFilter simpleColorFilter3 = new SimpleColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c829210WYa3.getContext(), R.color.ConstTextInverse));
                    Drawable drawable2 = ContextCompat.getDrawable(c829210WYa3.getContext(), R.drawable.__res_0x7f0817f9);
                    c829210WYa3.c.setColorFilter(simpleColorFilter3);
                    c829210WYa3.a.setColorFilter(simpleColorFilter3);
                    c829210WYa3.c.setBackground(drawable2);
                    c829210WYa3.a.setBackground(drawable2);
                }
            } else {
                C829210WYa c829210WYa4 = (C829210WYa) viewLJ;
                c829210WYa4.getClass();
                SimpleColorFilter simpleColorFilter4 = new SimpleColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c829210WYa4.getContext(), R.color.TextReverse));
                Drawable drawable3 = ContextCompat.getDrawable(c829210WYa4.getContext(), R.drawable.__res_0x7f0817f8);
                c829210WYa4.c.setColorFilter(simpleColorFilter4);
                c829210WYa4.a.setColorFilter(simpleColorFilter4);
                c829210WYa4.c.setBackground(drawable3);
                c829210WYa4.a.setBackground(drawable3);
            }
        }
        FrameLayout bottomSheet = getBottomSheet();
        if (bottomSheet != null) {
            ViewExtensionsKt.clipCorner(bottomSheet, TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
    }

    private final void initView() {
        float fApplyDimension;
        ViewParent parent;
        View viewLIZLLL;
        ConstraintLayout constraintLayout;
        int i;
        Window window;
        View viewLJ;
        String strLIZJ;
        ViewParent parent2;
        ViewGroup viewGroup;
        View viewLIZLLL2;
        View viewLIZLLL3;
        View viewLIZLLL4;
        RadiusLayout radiusLayout;
        if (this.panelHeader == null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.panelHeader = new BasicPanelDefaultHeader(context, null, null, false, false, 30, null);
        }
        compatibleWithPadV2(getBreakPointUpdate());
        compatibleWithPad();
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        BreakPointConfig breakPointConfig = new BreakPointConfig(this.container);
        breakPointConfig.setOrientation(1);
        OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.1EDN
            @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
            public final void onChange(BreakPointUpdate breakPointUpdate) {
                Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
                this.a.compatibleWithPadV2(breakPointUpdate);
            }
        };
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LIZIZ(breakPointConfig, true, onBreakPointChangeListener);
        if (this.clipTopCorner) {
            fApplyDimension = TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        } else {
            fApplyDimension = 0.0f;
        }
        RadiusLayout radiusLayout2 = this.headerContainer;
        if (radiusLayout2 != null) {
            radiusLayout2.LJIIIIZZ(fApplyDimension, fApplyDimension, 0.0f, 0.0f);
        }
        if (this.floatHeader && (radiusLayout = this.contentContainer) != null) {
            radiusLayout.LJIIIIZZ(fApplyDimension, fApplyDimension, 0.0f, 0.0f);
        }
        BasicPanelHeader basicPanelHeader = this.panelHeader;
        if (basicPanelHeader != null && (viewLIZLLL4 = basicPanelHeader.LIZLLL()) != null) {
            parent = viewLIZLLL4.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof ViewGroup) {
            BasicPanelHeader basicPanelHeader2 = this.panelHeader;
            if (basicPanelHeader2 != null && (viewLIZLLL3 = basicPanelHeader2.LIZLLL()) != null) {
                parent2 = viewLIZLLL3.getParent();
            } else {
                parent2 = null;
            }
            if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                BasicPanelHeader basicPanelHeader3 = this.panelHeader;
                if (basicPanelHeader3 != null) {
                    viewLIZLLL2 = basicPanelHeader3.LIZLLL();
                } else {
                    viewLIZLLL2 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewLIZLLL2);
            }
        }
        if (isPadCompatEnabled()) {
            BasicPanelHeader basicPanelHeader4 = this.panelHeader;
            if (basicPanelHeader4 != null) {
                viewLJ = basicPanelHeader4.LJ();
            } else {
                viewLJ = null;
            }
            if (viewLJ instanceof C829210WYa) {
                C829210WYa c829210WYa = (C829210WYa) viewLJ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c829210WYa.getCloseIconView(), new ACListenerS40S0100000_2(this, 1048));
                TextView titleView = c829210WYa.getTitleView();
                BasicPanelHeader basicPanelHeader5 = this.panelHeader;
                if (basicPanelHeader5 != null) {
                    strLIZJ = basicPanelHeader5.LIZJ();
                } else {
                    strLIZJ = null;
                }
                titleView.setText(strLIZJ);
            }
            RadiusLayout radiusLayout3 = this.headerContainer;
            if (radiusLayout3 != null) {
                ViewExtensionsKt.LJIIJ(viewLJ, radiusLayout3);
            }
        } else {
            RadiusLayout radiusLayout4 = this.headerContainer;
            if (radiusLayout4 != null) {
                BasicPanelHeader basicPanelHeader6 = this.panelHeader;
                if (basicPanelHeader6 != null) {
                    viewLIZLLL = basicPanelHeader6.LIZLLL();
                } else {
                    viewLIZLLL = null;
                }
                ViewExtensionsKt.LJIIJ(viewLIZLLL, radiusLayout4);
            }
        }
        if (this.floatHeader && this.contentContainer != null) {
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(this.panelContainer);
            RadiusLayout radiusLayout5 = this.contentContainer;
            Intrinsics.checkNotNull(radiusLayout5);
            constraintSet.clear(radiusLayout5.getId(), 3);
            RadiusLayout radiusLayout6 = this.contentContainer;
            Intrinsics.checkNotNull(radiusLayout6);
            constraintSet.connect(radiusLayout6.getId(), 3, 0, 3);
            constraintSet.applyTo(this.panelContainer);
            RadiusLayout radiusLayout7 = this.headerContainer;
            if (radiusLayout7 != null) {
                radiusLayout7.setBackground(null);
            }
            RadiusLayout radiusLayout8 = this.headerContainer;
            if (radiusLayout8 != null) {
                radiusLayout8.bringToFront();
            }
        }
        if (!this.backgroundDimEnable && (window = getWindow()) != null) {
            window.setDimAmount(0.0f);
        }
        if (this.adaptNavBarColor) {
            Integer num = this.navBarColor;
            if (num != null) {
                int iIntValue = num.intValue();
                Window window2 = getWindow();
                if (window2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window2, iIntValue);
                    return;
                }
                return;
            }
            if (this.autoSwitchDayNight) {
                if (this.useToneBg) {
                    i = R.color.__res_0x7f060123;
                } else {
                    i = R.color.__res_0x7f060121;
                }
            } else if (this.useToneBg) {
                i = R.color.__res_0x7f060167;
            } else {
                i = R.color.ConstTextInverse;
            }
            Window window3 = getWindow();
            if (window3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i));
            }
        }
        if (!this.isNeedHeader && (constraintLayout = this.panelContainer) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(constraintLayout, this.headerContainer);
        }
    }

    public final void setAdaptNavBarColor(boolean z) {
        this.adaptNavBarColor = z;
    }

    public final void setAdaptRLSlide(boolean z) {
        this.adaptRLSlide = z;
    }

    public final void setAutoSwitchDayNight(boolean z) {
        this.autoSwitchDayNight = z;
    }

    public final void setBackgroundDimEnable(boolean z) {
        this.backgroundDimEnable = z;
    }

    public final void setClipTopCorner(boolean z) {
        this.clipTopCorner = z;
    }

    public final void setCollapsedHeight(Integer num) {
        this.collapsedHeight = num;
    }

    public final void setDisableAutoAdaptHeight(boolean z) {
        this.disableAutoAdaptHeight = z;
    }

    public final void setDispatchTouchEvent(Function1<? super MotionEvent, Boolean> function1) {
        this.dispatchTouchEvent = function1;
    }

    public final void setExpandable(boolean z) {
        this.isExpandable = z;
    }

    public final void setExpandedHeight(Integer num) {
        this.expandedHeight = num;
    }

    public final void setFitsSystemWindows(boolean z) {
        this.fitsSystemWindows = z;
    }

    public final void setFixedHeight(boolean z) {
        this.fixedHeight = z;
    }

    public final void setFloatHeader(boolean z) {
        this.floatHeader = z;
    }

    public final void setInterceptDialogCancelCallback(Function0<Boolean> function0) {
        this.interceptDialogCancelCallback = function0;
    }

    public final void setInvokeOnStartOnce(boolean z) {
        this.invokeOnStartOnce = z;
    }

    public final void setMaxPanelHeight(int i) {
        this.maxPanelHeight = i;
    }

    public final void setNavBarColor(Integer num) {
        this.navBarColor = num;
    }

    public final void setNeedHeader(boolean z) {
        this.isNeedHeader = z;
    }

    public final void setOnDialogBackPressCallback(Function0<Boolean> function0) {
        this.onDialogBackPressCallback = function0;
    }

    public final void setOutsideClickListener(View.OnClickListener onClickListener) {
        this.outsideClickListener = onClickListener;
    }

    public final void setOutsideView(View view) {
        this.outsideView = view;
    }

    public final void setOutsideViewColor(Integer num) {
        this.outsideViewColor = num;
    }

    public final void setPadCompatConfig(DuxBasicPanel.PadCompatConfig padCompatConfig) {
        this.padCompatConfig = padCompatConfig;
    }

    public final void setPanelHeader(BasicPanelHeader basicPanelHeader) {
        this.panelHeader = basicPanelHeader;
    }

    public final void setRemoveMinHeight(boolean z) {
        this.removeMinHeight = z;
    }

    public final void setStateDelegate(C1EDG c1edg) {
        this.stateDelegate = c1edg;
    }

    public final void setUseToneBg(boolean z) {
        this.useToneBg = z;
    }

    public final void setLocation(Location location) {
        Intrinsics.checkNotNullParameter(location, "<set-?>");
        this.location = location;
    }

    public final void setOutsideColorColor(int i) {
        View view = this.outsideView;
        if (view != null) {
            view.setBackgroundColor(i);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_dux_panel_DuxBasePanelDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(BottomSheetDialog bottomSheetDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(bottomSheetDialog);
        }
        super.onStart();
    }

    @Override // com.bytedance.dux.panel.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(int i) {
        super.setContentView(wrapWithHeader(i, null, null));
    }

    public final void setExpandedHeight(int i) {
        View viewFindViewById = findViewById(R.id.ehu);
        if (viewFindViewById != null) {
            viewFindViewById.getLayoutParams().height = i;
        }
    }

    public final void setFitsSystemWindow(boolean z) {
        View viewFindViewById = findViewById(R.id.container);
        if (viewFindViewById != null) {
            viewFindViewById.setFitsSystemWindows(z);
        }
    }

    public final void updateMaxExpandedHeight(int i) {
        this.maxPanelHeight = i;
        getBehavior().c = this.maxPanelHeight;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        Function1<? super MotionEvent, Boolean> function1 = this.dispatchTouchEvent;
        if (function1 != null && function1.invoke(ev).booleanValue()) {
            return true;
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // com.bytedance.dux.panel.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.setContentView(wrapWithHeader(0, view, null));
    }

    public final void setBgColor(int i) {
        Drawable background;
        Drawable drawable;
        Window window;
        FrameLayout bottomSheet = getBottomSheet();
        if (bottomSheet != null) {
            background = bottomSheet.getBackground();
        } else {
            background = null;
        }
        if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setColor(i);
            drawable = background;
        } else {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(i);
            drawable = gradientDrawable;
        }
        FrameLayout bottomSheet2 = getBottomSheet();
        if (bottomSheet2 != null) {
            bottomSheet2.setBackground(drawable);
        }
        if (this.adaptNavBarColor && this.navBarColor == null && (window = getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, i);
        }
    }

    @Override // com.bytedance.dux.panel.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        Window window;
        WindowManager.LayoutParams attributes;
        super.onCreate(bundle);
        if (isPadCompatEnabled() && (window = getWindow()) != null && (attributes = window.getAttributes()) != null) {
            attributes.windowAnimations = R.style.__res_0x7f1203bf;
        }
        boolean z = true;
        getBehavior().l = true;
        getBehavior().I = this.fitsSystemWindows;
        getBehavior().L = !this.disableAutoAdaptHeight;
        if (this.isExpandable) {
            setIs69Expandable(true);
            getBehavior().setPeekHeight(getPeekHeight());
            return;
        }
        BottomSheetBehavior<FrameLayout> behavior = getBehavior();
        BasicPanelHeader basicPanelHeader = this.panelHeader;
        if (!(basicPanelHeader instanceof C831970Wdc) && (basicPanelHeader == null || !basicPanelHeader.LJI)) {
            z = false;
        }
        behavior.f7510m = z;
        if (this.maxPanelHeight <= 0) {
            return;
        }
        BottomSheetBehavior<FrameLayout> behavior2 = getBehavior();
        int i = this.maxPanelHeight;
        behavior2.c = i;
        if (!this.fixedHeight) {
            return;
        }
        setExpandedHeight(i);
    }

    public final void compatibleWithPadV2(BreakPointUpdate breakPointUpdate) {
        PanelFrameLayout panelFrameLayout;
        PadBottomSheetBehavior padBottomSheetBehavior;
        PadBottomSheetBehavior padBottomSheetBehavior2;
        PadBottomSheetBehavior padBottomSheetBehavior3;
        PanelFrameLayout panelFrameLayout2;
        if (!isFoldBreakPointAdapt()) {
            return;
        }
        FrameLayout bottomSheet = getBottomSheet();
        if (bottomSheet != null) {
            bottomSheet.setMinimumHeight(0);
        }
        FrameLayout bottomSheet2 = getBottomSheet();
        if (bottomSheet2 != null) {
            ViewGroup.LayoutParams layoutParams = bottomSheet2.getLayoutParams();
            if (layoutParams != null) {
                CoordinatorLayout.LayoutParams layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                PadBottomSheetBehavior padBottomSheetBehavior4 = new PadBottomSheetBehavior(context, null);
                if (DuxConfig.LIZLLL == 2 && DuxConfig.LJ != 3) {
                    padBottomSheetBehavior4.V = this.adaptFoldBlackEnable;
                } else {
                    padBottomSheetBehavior4.V = false;
                }
                layoutParams2.setBehavior(padBottomSheetBehavior4);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bottomSheet2, layoutParams2);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
            }
        }
        if (DuxConfig.LIZLLL == 2 && DuxConfig.LJ != 3) {
            FrameLayout bottomSheet3 = getBottomSheet();
            if ((bottomSheet3 instanceof PanelFrameLayout) && (panelFrameLayout2 = (PanelFrameLayout) bottomSheet3) != null) {
                panelFrameLayout2.setAdaptFoldBlackEnable(this.adaptFoldBlackEnable);
            }
        } else {
            FrameLayout bottomSheet4 = getBottomSheet();
            if ((bottomSheet4 instanceof PanelFrameLayout) && (panelFrameLayout = (PanelFrameLayout) bottomSheet4) != null) {
                panelFrameLayout.setAdaptFoldBlackEnable(false);
            }
        }
        BreakPointClass horizontalBreakPoint = breakPointUpdate.getHorizontalBreakPoint();
        InterfaceC192417109k.LIZ.getClass();
        if (!Intrinsics.areEqual(horizontalBreakPoint, C192418109l.LIZIZ) && !Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LIZJ) && !Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LIZLLL) && !Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LJ)) {
            if (!Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LJFF) && !Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LJI) && !Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LJII) && !Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LJIIIIZZ)) {
                FrameLayout bottomSheet5 = getBottomSheet();
                if (bottomSheet5 != null) {
                    ViewGroup.LayoutParams layoutParams3 = bottomSheet5.getLayoutParams();
                    if (layoutParams3 != null) {
                        CoordinatorLayout.LayoutParams layoutParams4 = (CoordinatorLayout.LayoutParams) layoutParams3;
                        ((ViewGroup.MarginLayoutParams) layoutParams4).width = C10D1.LIZ(breakPointUpdate);
                        CoordinatorLayout.Behavior behavior = layoutParams4.getBehavior();
                        if ((behavior instanceof PadBottomSheetBehavior) && (padBottomSheetBehavior3 = (PadBottomSheetBehavior) behavior) != null) {
                            Location location = this.location;
                            Intrinsics.checkNotNullParameter(location, "<set-?>");
                            padBottomSheetBehavior3.U = location;
                        }
                        int i = C10MC.LIZIZ[this.location.ordinal()];
                        if (i != 1 && i != 2) {
                            if (i == 3) {
                                layoutParams4.gravity = 8388613;
                                layoutParams4.setMarginEnd(44);
                                ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = 44;
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            layoutParams4.gravity = 1;
                            layoutParams4.setMarginEnd(0);
                            ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = 0;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bottomSheet5, layoutParams4);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
                    }
                }
                FrameLayout bottomSheet6 = getBottomSheet();
                if (bottomSheet6 != null) {
                    ViewExtensionsKt.clipCorner(bottomSheet6, TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    return;
                }
                return;
            }
            FrameLayout bottomSheet7 = getBottomSheet();
            if (bottomSheet7 != null) {
                ViewGroup.LayoutParams layoutParams5 = bottomSheet7.getLayoutParams();
                if (layoutParams5 != null) {
                    CoordinatorLayout.LayoutParams layoutParams6 = (CoordinatorLayout.LayoutParams) layoutParams5;
                    ((ViewGroup.MarginLayoutParams) layoutParams6).width = C10D1.LIZ(breakPointUpdate);
                    CoordinatorLayout.Behavior behavior2 = layoutParams6.getBehavior();
                    if ((behavior2 instanceof PadBottomSheetBehavior) && (padBottomSheetBehavior2 = (PadBottomSheetBehavior) behavior2) != null) {
                        Location location2 = this.location;
                        Intrinsics.checkNotNullParameter(location2, "<set-?>");
                        padBottomSheetBehavior2.U = location2;
                    }
                    int i2 = C10MC.LIZIZ[this.location.ordinal()];
                    if (i2 != 1 && i2 != 2) {
                        if (i2 == 3) {
                            layoutParams6.gravity = 8388613;
                            layoutParams6.setMarginEnd(44);
                            ((ViewGroup.MarginLayoutParams) layoutParams6).bottomMargin = 44;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        layoutParams6.gravity = 1;
                        layoutParams6.setMarginEnd(0);
                        ((ViewGroup.MarginLayoutParams) layoutParams6).bottomMargin = 0;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bottomSheet7, layoutParams6);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
                }
            }
            FrameLayout bottomSheet8 = getBottomSheet();
            if (bottomSheet8 == null) {
                return;
            }
            ViewExtensionsKt.clipCorner(bottomSheet8, TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            return;
        }
        FrameLayout bottomSheet9 = getBottomSheet();
        if (bottomSheet9 != null) {
            ViewGroup.LayoutParams layoutParams7 = bottomSheet9.getLayoutParams();
            if (layoutParams7 != null) {
                CoordinatorLayout.LayoutParams layoutParams8 = (CoordinatorLayout.LayoutParams) layoutParams7;
                ((ViewGroup.MarginLayoutParams) layoutParams8).width = C10D1.LIZ(breakPointUpdate);
                CoordinatorLayout.Behavior behavior3 = layoutParams8.getBehavior();
                if ((behavior3 instanceof PadBottomSheetBehavior) && (padBottomSheetBehavior = (PadBottomSheetBehavior) behavior3) != null) {
                    Location location3 = Location.BOTTOM;
                    Intrinsics.checkNotNullParameter(location3, "<set-?>");
                    padBottomSheetBehavior.U = location3;
                }
                layoutParams8.gravity = 1;
                layoutParams8.setMarginEnd(0);
                ((ViewGroup.MarginLayoutParams) layoutParams8).bottomMargin = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bottomSheet9, layoutParams8);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
            }
        }
        FrameLayout bottomSheet10 = getBottomSheet();
        if (bottomSheet10 == null) {
            return;
        }
        bottomSheet10.setOutlineProvider(new C564260Lxt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), bottomSheet10, true, true, false, false));
        bottomSheet10.setClipToOutline(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuxBasePanelDialog(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.maxPanelHeight = -1;
        this.backgroundDimEnable = true;
        this.location = Location.CENTER;
        this.fitsSystemWindows = true;
        this.clipTopCorner = true;
        this.isNeedHeader = true;
    }

    @Override // com.bytedance.dux.panel.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.setContentView(wrapWithHeader(0, view, layoutParams));
    }

    private final View wrapWithHeader(int i, View view, ViewGroup.LayoutParams layoutParams) throws Throwable {
        ensureHeaderAndContainer();
        if (i != 0 && view == null) {
            view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(getLayoutInflater(), i, this.contentContainer, false);
        }
        RadiusLayout radiusLayout = this.contentContainer;
        if (radiusLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(radiusLayout);
        }
        if (layoutParams == null) {
            RadiusLayout radiusLayout2 = this.contentContainer;
            if (radiusLayout2 != null) {
                radiusLayout2.addView(view);
            }
        } else {
            RadiusLayout radiusLayout3 = this.contentContainer;
            if (radiusLayout3 != null) {
                radiusLayout3.addView(view, layoutParams);
            }
        }
        initView();
        ConstraintLayout constraintLayout = this.panelContainer;
        Intrinsics.checkNotNull(constraintLayout);
        return constraintLayout;
    }

    public final void setRadius(float f, float f2, float f3, float f4) {
        Drawable background;
        FrameLayout bottomSheet;
        RadiusLayout radiusLayout;
        RadiusLayout radiusLayout2 = this.headerContainer;
        if (radiusLayout2 != null) {
            radiusLayout2.LJIIIIZZ(f, f2, f3, f4);
        }
        if (this.floatHeader && (radiusLayout = this.contentContainer) != null) {
            radiusLayout.LJIIIIZZ(f, f2, f3, f4);
        }
        FrameLayout bottomSheet2 = getBottomSheet();
        if (bottomSheet2 != null) {
            background = bottomSheet2.getBackground();
        } else {
            background = null;
        }
        if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setCornerRadii(new float[]{f, f, f2, f2, f3, f3, f4, f4});
        } else {
            if (background != null || (bottomSheet = getBottomSheet()) == null) {
                return;
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadii(new float[]{f, f, f2, f2, f3, f3, f4, f4});
            bottomSheet.setBackground(gradientDrawable);
        }
    }
}
