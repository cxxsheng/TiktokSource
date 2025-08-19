package com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog;

import O.O;
import X.C0WTV;
import X.C1000490c28;
import X.C1000820c2f;
import X.C1007340cDB;
import X.C1007360cDD;
import X.C1009660cGv;
import X.C1016150cRO;
import X.C1016160cRP;
import X.C1016230cRW;
import X.C1016450cRs;
import X.C1016520cRz;
import X.C1016550cS2;
import X.C1907530zd6;
import X.C547560LSt;
import X.C962350b2c;
import X.C965860b8H;
import X.C965870b8I;
import X.C965880b8J;
import X.C965890b8K;
import X.C972830bJW;
import X.C980600bW3;
import X.C987810bhg;
import X.C994260bs5;
import X.C994360bsF;
import X.C996820bwD;
import X.InterfaceC1016470cRu;
import X.InterfaceC1016480cRv;
import X.InterfaceC1016580cS5;
import X.InterfaceC1907540zd7;
import X.InterfaceC834090Wh2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS42S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.view.WindowCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHalfScreenDialog;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.anniex.RoundedAnnieXContainerView;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfDialogMobHelper;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.ui.CustomBottomSheetDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.basic.experiment.NearbyHalfDialogCompactSetting;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.ui.RoundedBulletContainerView;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.widget.BottomSheetBehavior;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class NearbyHalfScreenDialog extends CustomBottomSheetDialog implements InterfaceC1907540zd7, ViewTreeObserver.OnGlobalLayoutListener {
    public static final C1016230cRW Companion = new C1016230cRW();
    public AnimatorSet animatorSet;
    public C1016160cRP config;
    public LinearLayout container;
    public FrameLayout content;
    public InterfaceC1016480cRv contentView;
    public float cornerRadius;
    public int currentState;
    public final C1016160cRP defaultConfig;
    public String dialogCloseAction;
    public C1907530zd6 dialogPlugin;
    public final Lazy errorMobDataHelper$delegate;
    public View fakeBottom;
    public NearbyFeedStyle feedStyle;
    public boolean fullAnimShowed;
    public GestureDetector.SimpleOnGestureListener gestureListener;
    public InterfaceC1016470cRu halfScreenContext;
    public boolean hasMob;
    public FrameLayout header;
    public AnimatorSet heightAdjustAnim;
    public NearbyHighlightMaskBitmap highlightMaskBitmap;
    public boolean needAdjustHeight;
    public boolean needFixedHeight;
    public FrameLayout outHeadView;
    public C1007340cDB padCompactHelper;
    public Runnable setWindowBgTask;
    public FrameLayout tabView;

    public final int getContentResId() {
        return R.layout.__res_0x7f0d266b;
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.ui.CustomBottomSheetDialog
    public GestureDetector.SimpleOnGestureListener getGestureListener() {
        return this.gestureListener;
    }

    private final BottomSheetBehavior<?> getBehavior() {
        View viewFindViewById = findViewById(R.id.ehu);
        if (viewFindViewById != null) {
            return BottomSheetBehavior.Companion.LIZ(viewFindViewById);
        }
        return null;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        InterfaceC1016470cRu interfaceC1016470cRu = this.halfScreenContext;
        if (interfaceC1016470cRu == null) {
            super.cancel();
        } else {
            interfaceC1016470cRu.requireClose(false);
        }
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.ui.CustomBottomSheetDialog
    public void clickMask() {
        InterfaceC1016470cRu interfaceC1016470cRu = this.halfScreenContext;
        if (interfaceC1016470cRu != null) {
            interfaceC1016470cRu.closeAction("mask");
        }
        super.clickMask();
    }

    public final C1016520cRz getErrorMobDataHelper() {
        return (C1016520cRz) this.errorMobDataHelper$delegate.getValue();
    }

    public final NearbyFeedStyle getFeedStyle() {
        NearbyFeedStyle nearbyFeedStyle = this.feedStyle;
        if (nearbyFeedStyle != null) {
            return nearbyFeedStyle;
        }
        Intrinsics.throwUninitializedPropertyAccessException("feedStyle");
        return null;
    }

    public final void initOuterArrow() {
        FrameLayout frameLayout;
        View view = this.config.LJIIL;
        if (view != null && (frameLayout = this.outHeadView) != null) {
            frameLayout.addView(view);
        }
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        InterfaceC1016470cRu interfaceC1016470cRu = this.halfScreenContext;
        if (interfaceC1016470cRu != null) {
            interfaceC1016470cRu.requireClose(false);
        }
    }

    @Override // X.InterfaceC1907540zd7
    public void onCLickHighLightArea() {
        this.dialogCloseAction = "high_light_area";
        InterfaceC1016470cRu interfaceC1016470cRu = this.halfScreenContext;
        if (interfaceC1016470cRu != null) {
            interfaceC1016470cRu.closeAction("high_light_area");
        }
    }

    @Override // X.InterfaceC1907540zd7
    public void onClickCloseBtn() {
        this.dialogCloseAction = "close_btn";
        InterfaceC1016470cRu interfaceC1016470cRu = this.halfScreenContext;
        if (interfaceC1016470cRu != null) {
            interfaceC1016470cRu.closeAction("close_btn");
        }
    }

    public final void initTabView() {
        View view = this.config.LJIIJJI;
        if (view != null) {
            FrameLayout frameLayout = this.tabView;
            if (frameLayout != null) {
                frameLayout.addView(view);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(this, 78));
        }
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.ui.CustomBottomSheetDialog, X.C0WX7
    public boolean isNestedScrollEnabled() {
        if (this.config.LJII && this.currentState == 0 && !this.needFixedHeight) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1907540zd7
    public void onBackKeyDown() {
        this.dialogCloseAction = "back_press";
        InterfaceC1016470cRu interfaceC1016470cRu = this.halfScreenContext;
        if (interfaceC1016470cRu != null) {
            interfaceC1016470cRu.closeAction("back_press");
        }
        InterfaceC1016470cRu interfaceC1016470cRu2 = this.halfScreenContext;
        if (interfaceC1016470cRu2 != null) {
            interfaceC1016470cRu2.backPress();
        }
    }

    private final Integer getBottomBarBottomLoc() {
        View contentView;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null && (contentView = bottomTabAbility.getContentView()) != null) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(contentView, iArr);
            return Integer.valueOf(contentView.getHeight() + iArr[1]);
        }
        return null;
    }

    private final Boolean getNeedHide() {
        C972830bJW<HalfNotifyScrollManager> c972830bJW = HalfNotifyScrollManager.LIZIZ;
        NearbyPageType pageType = this.config.LJIJJ;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        HalfNotifyScrollManager halfNotifyScrollManagerLIZ = HalfNotifyScrollManager.LIZIZ.LIZ(pageType, true);
        if (halfNotifyScrollManagerLIZ != null) {
            boolean z = halfNotifyScrollManagerLIZ.LIZ;
            halfNotifyScrollManagerLIZ.LIZ = false;
            C1009660cGv.LIZJ(halfNotifyScrollManagerLIZ);
            return Boolean.valueOf(z);
        }
        return null;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window = getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            ViewTreeObserver viewTreeObserver = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getViewTreeObserver();
            if (viewTreeObserver != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this);
            }
            int measuredHeight = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getMeasuredHeight();
            Integer bottomBarBottomLoc = getBottomBarBottomLoc();
            if (bottomBarBottomLoc != null) {
                int iIntValue = bottomBarBottomLoc.intValue();
                if (Math.max(measuredHeight, this.config.LIZIZ) - iIntValue > 5) {
                    this.config.LIZIZ = iIntValue;
                    this.needAdjustHeight = true;
                }
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        C1009660cGv.LIZJ(this);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        View viewFindViewById = findViewById(R.id.knj);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        View viewFindViewById2 = findViewById(R.id.ssu);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        Window window2 = getWindow();
        if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
            TimonTransmit.android_view_View_postDelayed(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, new Runnable() { // from class: X.0cRc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Object objCreateFailure;
                    InterfaceC1016070cRG interfaceC1016070cRG;
                    NearbyHalfScreenDialog nearbyHalfScreenDialog = this.a;
                    try {
                        super/*androidx.appcompat.app.AppCompatDialog*/.dismiss();
                        C1016160cRP c1016160cRP = nearbyHalfScreenDialog.config;
                        if (c1016160cRP != null && (interfaceC1016070cRG = c1016160cRP.LJIIJ) != null) {
                            interfaceC1016070cRG.onDismiss(nearbyHalfScreenDialog.dialogCloseAction);
                        }
                        InterfaceC1016470cRu interfaceC1016470cRu = nearbyHalfScreenDialog.halfScreenContext;
                        if (interfaceC1016470cRu != null) {
                            interfaceC1016470cRu.onDismissed();
                            objCreateFailure = Unit.INSTANCE;
                        } else {
                            objCreateFailure = null;
                        }
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.hal.NearbyHalfScreenDialog$dismiss$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        CrashlyticsWrapper.log(6, "NearbyHalfScreenDialog", O.C("dismissErr ", thM1869exceptionOrNullimpl.getMessage()));
                    }
                }
            }, 50L);
        }
        AnimatorSet animatorSet = this.animatorSet;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.heightAdjustAnim;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        C1016520cRz errorMobDataHelper = getErrorMobDataHelper();
        errorMobDataHelper.getClass();
        C1009660cGv.LIZJ(errorMobDataHelper);
        C1016520cRz.LJI = null;
        C1016520cRz.LJII = "full";
        this.highlightMaskBitmap = null;
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.ui.CustomBottomSheetDialog, X.C0WX7
    public Map<String, String> extraParam() {
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to("full_enable", C547560LSt.LIZ(Boolean.valueOf(this.config.LJII))), TuplesKt.to("style", String.valueOf(this.config.LJIJI)), TuplesKt.to("current_state", String.valueOf(this.currentState)), TuplesKt.to("need_fix", C547560LSt.LIZ(Boolean.valueOf(this.needFixedHeight))));
    }

    public final void initBottomSheetBehavior() {
        Window window;
        View viewFindViewById = findViewById(R.id.ehu);
        if (viewFindViewById == null) {
            return;
        }
        C996820bwD.LIZIZ(viewFindViewById, this.config.LIZIZ);
        final BottomSheetBehavior bottomSheetBehaviorLIZ = BottomSheetBehavior.Companion.LIZ(viewFindViewById);
        bottomSheetBehaviorLIZ.setPeekHeight(this.config.LIZJ);
        LinearLayout linearLayout = this.container;
        if (linearLayout != null) {
            C996820bwD.LIZIZ(linearLayout, this.config.LIZJ);
        }
        bottomSheetBehaviorLIZ.setState(4);
        bottomSheetBehaviorLIZ.setHideable(!this.config.LJI);
        bottomSheetBehaviorLIZ.e = !this.config.LJII;
        bottomSheetBehaviorLIZ.z.add(new InterfaceC1016580cS5() { // from class: X.0cRV
            @Override // X.InterfaceC1016580cS5
            public final void onStateChanged(View bottomSheet, int i) {
                InterfaceC1016470cRu interfaceC1016470cRu;
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (i != 1) {
                    if (i == 5 && (interfaceC1016470cRu = this.LIZ.halfScreenContext) != null) {
                        interfaceC1016470cRu.onHidden();
                    }
                } else {
                    NearbyHalfScreenDialog nearbyHalfScreenDialog = this.LIZ;
                    if (nearbyHalfScreenDialog.config.LJII) {
                        int i2 = nearbyHalfScreenDialog.currentState;
                        if (i2 == 0) {
                            bottomSheetBehaviorLIZ.setState(4);
                        } else if (i2 == 2) {
                            bottomSheetBehaviorLIZ.setState(3);
                        }
                    }
                }
                Integer num = this.LIZ.config.LJIJI;
                if (num != null && num.intValue() == 0) {
                    NearbyHalfScreenDialog nearbyHalfScreenDialog2 = this.LIZ;
                    if (!nearbyHalfScreenDialog2.config.LJII) {
                        int i3 = nearbyHalfScreenDialog2.currentState;
                        if (i3 == 0) {
                            if (i == 3) {
                                nearbyHalfScreenDialog2.currentState = 2;
                                InterfaceC1016480cRv interfaceC1016480cRv = nearbyHalfScreenDialog2.contentView;
                                if (interfaceC1016480cRv != null) {
                                    interfaceC1016480cRv.LIZJ(2);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (i3 != 2 || i != 4) {
                            return;
                        }
                        nearbyHalfScreenDialog2.currentState = 0;
                        InterfaceC1016480cRv interfaceC1016480cRv2 = nearbyHalfScreenDialog2.contentView;
                        if (interfaceC1016480cRv2 == null) {
                            return;
                        }
                        interfaceC1016480cRv2.LIZJ(0);
                    }
                }
            }

            @Override // X.InterfaceC1016580cS5
            public final void LIZ(View bottomSheet, float f) {
                Integer num;
                Integer num2;
                int screenHeight;
                View view;
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (!this.LIZ.config.LJI) {
                    Object parent = bottomSheet.getParent();
                    if ((parent instanceof View) && (view = (View) parent) != null) {
                        screenHeight = view.getHeight();
                    } else {
                        screenHeight = UIUtils.getScreenHeight(this.LIZ.getContext());
                    }
                    LinearLayout linearLayout2 = this.LIZ.container;
                    if (linearLayout2 != null) {
                        C996820bwD.LIZIZ(linearLayout2, screenHeight - bottomSheet.getTop());
                    }
                    LinearLayout linearLayout3 = this.LIZ.container;
                    if (linearLayout3 != null) {
                        linearLayout3.invalidate();
                    }
                }
                NearbyHalfScreenDialog nearbyHalfScreenDialog = this.LIZ;
                if (nearbyHalfScreenDialog.config.LJII && !nearbyHalfScreenDialog.hasMob) {
                    nearbyHalfScreenDialog.checkContainerBottom("slide_check");
                }
                if (f >= 0.0f) {
                    C1016160cRP c1016160cRP = this.LIZ.config;
                    if (!c1016160cRP.LJII && (num = c1016160cRP.LJIJI) != null && num.intValue() == 0 && (num2 = this.LIZ.config.LJJ) != null && num2.intValue() == 100) {
                        NearbyHalfScreenDialog nearbyHalfScreenDialog2 = this.LIZ;
                        nearbyHalfScreenDialog2.updateRadius((int) (nearbyHalfScreenDialog2.cornerRadius * (1 - f)));
                    }
                }
            }
        });
        if (!this.config.LJIIIIZZ && (window = getWindow()) != null) {
            window.setDimAmount(0.0f);
        }
        C1016520cRz errorMobDataHelper = getErrorMobDataHelper();
        C1016160cRP c1016160cRP = this.config;
        errorMobDataHelper.LIZ(c1016160cRP.LIZJ, c1016160cRP.LIZIZ, "init");
    }

    public final void initDialogWindow() {
        Drawable colorDrawable;
        int i;
        Window window = getWindow();
        if (window != null) {
            if (this.config.LJII) {
                WindowCompat.setDecorFitsSystemWindows(window, false);
                window.setLayout(-1, -1);
            } else {
                window.setLayout(-1, -1);
            }
            View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu);
            if (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setBackgroundDrawable(new ColorDrawable(0));
            }
            if (Build.VERSION.SDK_INT >= 28) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.layoutInDisplayCutoutMode = 1;
                window.setAttributes(attributes);
            }
            Integer num = this.config.LJIJI;
            if (num != null && num.intValue() == 0) {
                colorDrawable = new ColorDrawable(0);
            } else {
                colorDrawable = this.config.LJIIIZ;
            }
            window.setBackgroundDrawable(colorDrawable);
            window.setWindowAnimations(this.config.LIZLLL);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
            if (getFeedStyle().isDual()) {
                i = 9472;
            } else {
                i = OpenOptimizeTakePhotoMaxH.OPTION_H;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateParamByPendingData() {
        /*
            r7 = this;
            X.0bJW<com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.HalfPendingParamManager> r0 = com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.HalfPendingParamManager.LIZJ
            X.0cRP r0 = r7.config
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r2 = r0.LJIJJ
            java.lang.String r0 = "pageType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            X.0bJW<com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.HalfPendingParamManager> r1 = com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.HalfPendingParamManager.LIZJ
            r0 = 1
            java.lang.Object r2 = r1.LIZ(r2, r0)
            com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.HalfPendingParamManager r2 = (com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.HalfPendingParamManager) r2
            if (r2 == 0) goto L6e
            X.0cRP r0 = r7.config
            java.lang.String r1 = r0.LJIILL
            java.lang.String r0 = ""
            if (r1 != 0) goto L1f
            r1 = r0
        L1f:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0bsF> r0 = r2.LIZIZ
            java.lang.Object r5 = r0.remove(r1)
            X.0bsF r5 = (X.C994360bsF) r5
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0bsF> r0 = r2.LIZIZ
            r0.clear()
            X.C1009660cGv.LIZJ(r2)
            if (r5 == 0) goto L6e
            android.app.Activity r6 = com.ss.android.ugc.aweme.utils.ActivityStack.getMainActivity()
            if (r6 == 0) goto L6e
            com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHighlightMaskBitmap r1 = r7.highlightMaskBitmap
            boolean r0 = com.ss.android.ugc.aweme.basic.experiment.NearbyUnderTakeRefineOpt.LIZ()
            if (r0 == 0) goto L7b
            if (r1 == 0) goto L7b
            X.0cRW r0 = com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHalfScreenDialog.Companion
            r0.getClass()
            boolean r0 = X.C1016230cRW.LIZIZ(r1, r5)
            if (r0 != 0) goto L7b
        L4c:
            X.0cRW r1 = com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHalfScreenDialog.Companion
            java.lang.Integer r0 = r5.LIZIZ
            r4 = 0
            int r3 = X.C547560LSt.LIZIZ(r4, r0)
            r1.getClass()
            if (r3 != 0) goto L6f
            r3 = 0
        L5b:
            X.0cRP r1 = r7.config
            r1.LIZJ = r3
            boolean r0 = r1.LJII
            if (r0 != 0) goto L65
            r1.LIZIZ = r3
        L65:
            java.lang.Integer r0 = r5.LIZJ
            int r0 = X.C547560LSt.LIZIZ(r4, r0)
            r7.updateArrowX(r0)
        L6e:
            return
        L6f:
            int r2 = X.C0WTV.LIZ(r6)
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 29
            if (r1 > r0) goto L5b
            int r3 = r3 + r2
            goto L5b
        L7b:
            X.0cRW r0 = com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHalfScreenDialog.Companion
            r0.getClass()
            X.0cRn r3 = X.C1016230cRW.LIZ(r5, r6)
            X.0cRP r2 = r7.config
            android.graphics.drawable.Drawable r1 = r3.LIZ
            r2.getClass()
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r2.LJIIIZ = r1
            com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHighlightMaskBitmap r0 = r3.LIZIZ
            r7.highlightMaskBitmap = r0
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHalfScreenDialog.updateParamByPendingData():void");
    }

    public final void adjustContentHeight() {
        Object parent;
        View view;
        Integer numValueOf;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Integer numValueOf2;
        View viewFindViewById = findViewById(R.id.ehu);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
        if (viewFindViewById != null) {
            parent = viewFindViewById.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof View) {
            view = (View) parent;
        } else {
            view = null;
        }
        Integer bottomBarBottomLoc = getBottomBarBottomLoc();
        if (view != null) {
            numValueOf = Integer.valueOf(view.getHeight());
        } else {
            numValueOf = null;
        }
        if (C547560LSt.LIZIZ(0, numValueOf) - C547560LSt.LIZIZ(0, bottomBarBottomLoc) > 5) {
            C996820bwD.LIZIZ(viewFindViewById, this.config.LIZIZ);
            if (view != null) {
                layoutParams = view.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (marginLayoutParams != null) {
                    if (view != null) {
                        numValueOf2 = Integer.valueOf(view.getHeight());
                    } else {
                        numValueOf2 = null;
                    }
                    marginLayoutParams.bottomMargin = C547560LSt.LIZIZ(0, numValueOf2) - C547560LSt.LIZIZ(0, bottomBarBottomLoc);
                }
            } else {
                marginLayoutParams = null;
            }
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            }
        } else {
            C996820bwD.LIZIZ(viewFindViewById, this.config.LIZIZ);
        }
        View view2 = this.fakeBottom;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        FrameLayout frameLayout = this.content;
        if (frameLayout != null) {
            ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams2.bottomMargin = 0;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, marginLayoutParams2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void initView() {
        FrameLayout frameLayout;
        Integer num;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        ViewTreeObserver viewTreeObserver;
        Integer num2;
        FrameLayout frameLayout2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View view;
        View view2;
        FrameLayout frameLayout3;
        this.container = (LinearLayout) findViewById(R.id.dialog_container);
        this.header = (FrameLayout) findViewById(R.id.f2_);
        this.tabView = (FrameLayout) findViewById(R.id.knj);
        this.outHeadView = (FrameLayout) findViewById(R.id.ssu);
        this.content = (FrameLayout) findViewById(R.id.d_f);
        this.fakeBottom = findViewById(R.id.f26);
        C1016160cRP c1016160cRP = this.config;
        if (c1016160cRP != null && (view2 = c1016160cRP.LJIILIIL) != null && (frameLayout3 = this.header) != null) {
            frameLayout3.addView(view2);
        }
        if (Intrinsics.areEqual(getNeedHide(), Boolean.FALSE)) {
            initTabView();
            initOuterArrow();
        }
        C1016160cRP c1016160cRP2 = this.config;
        if (c1016160cRP2 != null && (view = c1016160cRP2.LJIILJJIL) != 0) {
            if (view instanceof InterfaceC1016480cRv) {
                this.contentView = (InterfaceC1016480cRv) view;
            }
            FrameLayout frameLayout4 = this.content;
            if (frameLayout4 != null) {
                frameLayout4.addView(view);
            }
        }
        LinearLayout linearLayout = this.container;
        if (linearLayout != null) {
            linearLayout.setBackgroundResource(this.config.LIZ);
        }
        int iLIZ = C0WTV.LIZ(ActivityStack.getMainActivity());
        NearbyHalfDialogCompactSetting.LIZ.getClass();
        if (((Boolean) NearbyHalfDialogCompactSetting.LIZLLL.getValue()).booleanValue() && iLIZ > 0 && (frameLayout2 = this.content) != null) {
            ViewGroup.LayoutParams layoutParams = frameLayout2.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (marginLayoutParams != null) {
                    marginLayoutParams.bottomMargin = iLIZ;
                }
            } else {
                marginLayoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, marginLayoutParams);
            View view3 = this.fakeBottom;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            View view4 = this.fakeBottom;
            if (view4 != null) {
                C996820bwD.LIZIZ(view4, iLIZ);
            }
        }
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(this, new DialogInterface.OnCancelListener() { // from class: X.0cRl
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                NearbyHalfScreenDialog nearbyHalfScreenDialog = this.a;
                nearbyHalfScreenDialog.dialogCloseAction = "mask";
                InterfaceC1016470cRu interfaceC1016470cRu = nearbyHalfScreenDialog.halfScreenContext;
                if (interfaceC1016470cRu != null) {
                    interfaceC1016470cRu.closeAction("mask");
                }
                NearbyHalfScreenDialog nearbyHalfScreenDialog2 = this.a;
                InterfaceC1016070cRG interfaceC1016070cRG = nearbyHalfScreenDialog2.config.LJIIJ;
                if (interfaceC1016070cRG != null) {
                    interfaceC1016070cRG.onDismiss(nearbyHalfScreenDialog2.dialogCloseAction);
                }
            }
        });
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0cRb
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                InterfaceC1016070cRG interfaceC1016070cRG;
                Window window2;
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
                Integer num3 = this.a.config.LJIJI;
                if (num3 != null && num3.intValue() == 0 && (window2 = this.a.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
                    TimonTransmit.android_view_View_postDelayed(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, this.a.setWindowBgTask, 200L);
                }
                C1016160cRP c1016160cRP3 = this.a.config;
                if (c1016160cRP3 != null && (interfaceC1016070cRG = c1016160cRP3.LJIIJ) != null) {
                    interfaceC1016070cRG.onShow();
                }
                NearbyHalfScreenDialog nearbyHalfScreenDialog = this.a;
                if (nearbyHalfScreenDialog.dialogPlugin == null) {
                    C1016160cRP c1016160cRP4 = nearbyHalfScreenDialog.config;
                    View view5 = c1016160cRP4.LJIILLIIL;
                    View view6 = c1016160cRP4.LJIILJJIL;
                    Rect rect = c1016160cRP4.LJIIZILJ;
                    Context context = nearbyHalfScreenDialog.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    nearbyHalfScreenDialog.dialogPlugin = new C1907530zd6(nearbyHalfScreenDialog, view5, view6, rect, context, this.a);
                }
            }
        });
        Integer num3 = this.config.LJIJI;
        if (num3 != null && num3.intValue() == 0 && (num2 = this.config.LJIL) != null && num2.intValue() == 100) {
            updateRadius(0);
        }
        C1016160cRP c1016160cRP3 = this.config;
        if (c1016160cRP3.LJII && (num = c1016160cRP3.LJJII) != null && num.intValue() == 1 && (window = getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (viewTreeObserver = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this);
        }
        if (C1000490c28.LIZLLL() && (frameLayout = this.content) != null) {
            TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.0cRq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.updateRadius(DimensUtilKt.LIZIZ(20));
                }
            });
        }
    }

    public final void setNearbyHalfScreenContext(InterfaceC1016470cRu interfaceC1016470cRu) {
        this.halfScreenContext = interfaceC1016470cRu;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void handleTabAreaArrowPosEvent(C1016550cS2 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    public final void setFeedStyle(NearbyFeedStyle nearbyFeedStyle) {
        Intrinsics.checkNotNullParameter(nearbyFeedStyle, "<set-?>");
        this.feedStyle = nearbyFeedStyle;
    }

    public void setGestureListener(GestureDetector.SimpleOnGestureListener simpleOnGestureListener) {
        Intrinsics.checkNotNullParameter(simpleOnGestureListener, "<set-?>");
        this.gestureListener = simpleOnGestureListener;
    }

    public final void setNearbyHalfScreenConfig(C1016160cRP config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
    }

    private final void setStatusBarFront(boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        int i;
        Window window = getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
            if (z) {
                i = iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility | 8192;
            } else {
                i = iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & (-8193);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, i);
        }
    }

    private final void updateArrowColor(String str) {
        ImageView imageView;
        View view = this.config.LJIILIIL;
        if ((view instanceof ImageView) && (imageView = (ImageView) view) != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            BaseNearbyBottomDialogKt.LJ(context, str, imageView);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void handleUpdateArrowColor(C965890b8K event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(this.config.LJIJJLI, event.LIZ)) {
            updateArrowColor(event.LIZIZ);
        }
    }

    public final void updateRadius(int i) {
        int i2;
        InterfaceC834090Wh2 interfaceC834090Wh2;
        if (C1000490c28.LIZLLL()) {
            i2 = i;
        } else {
            i2 = 0;
        }
        ViewParent viewParent = this.content;
        if ((viewParent instanceof InterfaceC834090Wh2) && (interfaceC834090Wh2 = (InterfaceC834090Wh2) viewParent) != null) {
            interfaceC834090Wh2.updateRadius(i, i2, i, i2);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void updateRenderParamMerged(C962350b2c updateParamMerged) {
        Intrinsics.checkNotNullParameter(updateParamMerged, "updateParamMerged");
        Iterator<T> it = updateParamMerged.LIZ.iterator();
        while (it.hasNext()) {
            updateRenderParam((C980600bW3) it.next());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyHalfScreenDialog(Context context) {
        super(context, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        C1016160cRP c1016160cRPLIZ = C1016450cRs.LIZ(AFLambdaS381S0000000_23.get$arr$(59));
        this.defaultConfig = c1016160cRPLIZ;
        this.config = c1016160cRPLIZ;
        this.setWindowBgTask = new Runnable() { // from class: X.0cRp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Window window = this.a.getWindow();
                if (window != null) {
                    window.setBackgroundDrawable(this.a.config.LJIIIZ);
                }
            }
        };
        this.errorMobDataHelper$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 67));
        this.gestureListener = new GestureDetector.SimpleOnGestureListener() { // from class: X.0cRg
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (motionEvent != null) {
                    float x = motionEvent.getX() - e2.getX();
                    float y = motionEvent.getY() - e2.getY();
                    if (y > 0.0f && Math.abs(x) < Math.abs(y)) {
                        this.a.doFullEnableAnimation(true);
                        NearbyHalfScreenDialog nearbyHalfScreenDialog = this.a;
                        if (nearbyHalfScreenDialog.config.LJII && nearbyHalfScreenDialog.needAdjustHeight) {
                            nearbyHalfScreenDialog.adjustContentHeight();
                            this.a.needAdjustHeight = false;
                        }
                    }
                }
                return super.onFling(motionEvent, e2, f, f2);
            }
        };
        this.cornerRadius = UIUtils.dip2Px(context, 20.0f);
    }

    private final int getPadFullHeight(int i) {
        if (C1000490c28.LIZJ()) {
            if (PadCommonServiceImpl.LIZJ().isPad()) {
                return C1007360cDD.LIZJ();
            }
            if (IFoldCommonServiceDelegate.INSTANCE.getFoldStatusV2() > 1) {
                return C1007360cDD.LIZ()[1];
            }
            return i;
        }
        return i;
    }

    private final void showOutArrow(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View view = this.config.LJIIL;
        if (view != null) {
            int iLIZIZ = i - (C547560LSt.LIZIZ(DuxUnitExtensionKt.dp2px(10), Integer.valueOf(view.getLayoutParams().width)) / 2);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.setMarginStart(iLIZIZ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
            if (iLIZIZ > 0) {
                view.setVisibility(0);
            }
        }
    }

    @Subscribe
    public final void handleCloseContainer(C965860b8H event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(this.config.LJIJJLI, event.LIZ)) {
            this.dialogCloseAction = "close_jsb";
            InterfaceC1016470cRu interfaceC1016470cRu = this.halfScreenContext;
            if (interfaceC1016470cRu != null) {
                interfaceC1016470cRu.closeAction("close_jsb");
            }
            InterfaceC1016470cRu interfaceC1016470cRu2 = this.halfScreenContext;
            if (interfaceC1016470cRu2 != null) {
                interfaceC1016470cRu2.requireClose(!event.LIZIZ);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void handleFixedEvent(C965880b8J even) {
        Intrinsics.checkNotNullParameter(even, "even");
        if (Intrinsics.areEqual(even.LIZ, this.config.LJIJJLI)) {
            this.needFixedHeight = even.LIZIZ;
            View viewFindViewById = findViewById(R.id.ehu);
            if (viewFindViewById != null) {
                BottomSheetBehavior.Companion.LIZ(viewFindViewById).e = !even.LIZIZ;
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void hideDialogBg(C994260bs5 event) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Intrinsics.checkNotNullParameter(event, "event");
        NearbyPageType nearbyPageType = event.LIZ;
        C1016160cRP c1016160cRP = this.config;
        if (nearbyPageType != c1016160cRP.LJIJJ) {
            return;
        }
        ColorDrawable colorDrawable = new ColorDrawable(0);
        c1016160cRP.getClass();
        c1016160cRP.LJIIIZ = colorDrawable;
        Window window = getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, this.setWindowBgTask);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onConfigChanged(C1000820c2f event) {
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        C1007340cDB c1007340cDB = this.padCompactHelper;
        if (c1007340cDB != null) {
            if (this.currentState == 2) {
                z = true;
            } else {
                z = false;
            }
            c1007340cDB.LIZ(z);
        }
        if (C1000490c28.LIZJ() && this.currentState != 2) {
            updateRadius(DimensUtilKt.LIZIZ(20));
        }
    }

    @Override // X.InterfaceC1907540zd7
    public void onEffectAction(final String actionType) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        C972830bJW<NearbyHalfDialogMobHelper> c972830bJW = NearbyHalfDialogMobHelper.LIZJ;
        final NearbyHalfDialogMobHelper nearbyHalfDialogMobHelperLIZ = C987810bhg.LIZ(this.config.LJIJJ);
        if (nearbyHalfDialogMobHelperLIZ != null) {
            final String str = this.config.LJIILL;
            if (str == null) {
                str = "";
            }
            Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0btp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("action_type", actionType);
                    eventMapBuilderNewBuilder.appendParam("attach_view_id", str);
                    eventMapBuilderNewBuilder.appendParam("page_type", C979750bUg.LJI(nearbyHalfDialogMobHelperLIZ.LIZ));
                    NearbyHalfDialogMobHelper nearbyHalfDialogMobHelper = nearbyHalfDialogMobHelperLIZ;
                    Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                    nearbyHalfDialogMobHelper.getClass();
                    NearbyHalfDialogMobHelper.LIZ(eventMapBuilderNewBuilder);
                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                    C1002310c54.LIZJ("nearby_half_screen_effective_action", mapBuilder);
                }
            });
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        C1016150cRO c1016150cRO;
        LynxView lynxView;
        LynxView lynxView2;
        super.onWindowFocusChanged(z);
        C1016160cRP c1016160cRP = this.config;
        if (c1016160cRP.LJJI) {
            View view = c1016160cRP.LJIILJJIL;
            if ((view instanceof C1016150cRO) && (c1016150cRO = (C1016150cRO) view) != null) {
                if (z) {
                    RoundedBulletContainerView roundedBulletContainerView = c1016150cRO.d;
                    if (roundedBulletContainerView != null) {
                        roundedBulletContainerView.onEnterForeground();
                    }
                    RoundedAnnieXContainerView roundedAnnieXContainerView = c1016150cRO.e;
                    if (roundedAnnieXContainerView != null && (lynxView2 = roundedAnnieXContainerView.getLynxView()) != null) {
                        lynxView2.onEnterForeground();
                        return;
                    }
                    return;
                }
                RoundedBulletContainerView roundedBulletContainerView2 = c1016150cRO.d;
                if (roundedBulletContainerView2 != null) {
                    roundedBulletContainerView2.onEnterBackground();
                }
                RoundedAnnieXContainerView roundedAnnieXContainerView2 = c1016150cRO.e;
                if (roundedAnnieXContainerView2 == null || (lynxView = roundedAnnieXContainerView2.getLynxView()) == null) {
                    return;
                }
                lynxView.onEnterBackground();
            }
        }
    }

    public final void updateArrowX(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View view = this.config.LJIILIIL;
        if (view != null) {
            view.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            int iDp2px = i - DuxUnitExtensionKt.dp2px(17);
            if (iDp2px > 0) {
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.setMarginStart(iDp2px);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
        }
    }

    public final void checkContainerBottom(final String scene) {
        Integer numValueOf;
        View viewFindViewById = findViewById(R.id.d2u);
        if (viewFindViewById == null) {
            return;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(viewFindViewById, iArr);
        int height = iArr[1] + viewFindViewById.getHeight();
        LinearLayout linearLayout = this.container;
        if (linearLayout == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(linearLayout, iArr);
        int i = iArr[1];
        LinearLayout linearLayout2 = this.container;
        if (linearLayout2 != null) {
            numValueOf = Integer.valueOf(linearLayout2.getHeight());
        } else {
            numValueOf = null;
        }
        if (i + C547560LSt.LIZIZ(0, numValueOf) < height) {
            this.hasMob = true;
            C972830bJW<NearbyHalfDialogMobHelper> c972830bJW = NearbyHalfDialogMobHelper.LIZJ;
            final NearbyHalfDialogMobHelper nearbyHalfDialogMobHelperLIZ = C987810bhg.LIZ(this.config.LJIJJ);
            if (nearbyHalfDialogMobHelperLIZ != null) {
                final boolean z = this.fullAnimShowed;
                Intrinsics.checkNotNullParameter(scene, "scene");
                Schedulers.io().scheduleDirect(new Runnable() { // from class: X.01zJ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, scene);
                        eventMapBuilderNewBuilder.appendParam("anim_show", Boolean.valueOf(z));
                        NearbyHalfDialogMobHelper nearbyHalfDialogMobHelper = nearbyHalfDialogMobHelperLIZ;
                        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                        nearbyHalfDialogMobHelper.getClass();
                        NearbyHalfDialogMobHelper.LIZ(eventMapBuilderNewBuilder);
                        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                        C1002310c54.LIZJ("nearby_half_screen_container_monitor", mapBuilder);
                    }
                });
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void handleChangeHeight(C965870b8I event) {
        BottomSheetBehavior<?> behavior;
        int i;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(event.LIZ, this.config.LJIJJLI) || (behavior = getBehavior()) == null) {
            return;
        }
        C1016160cRP c1016160cRP = this.config;
        boolean z = true;
        if (c1016160cRP.LJII) {
            Integer num = c1016160cRP.LJIJI;
            if (num != null && num.intValue() == 0) {
                if (event.LIZIZ != 1) {
                    z = false;
                }
                doFullEnableAnimation(z);
                return;
            } else {
                if (event.LIZIZ != 1) {
                    return;
                }
                doFullEnableAnimation(true);
                return;
            }
        }
        Integer num2 = c1016160cRP.LJIJI;
        if (num2 == null || num2.intValue() != 0) {
            return;
        }
        int i2 = event.LIZIZ;
        if (i2 != 1) {
            if (i2 != 2) {
                i = behavior.a;
            } else {
                i = 4;
            }
        } else {
            i = 3;
        }
        behavior.setState(i);
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.ui.CustomBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        Integer num;
        super.onCreate(bundle);
        Integer num2 = this.config.LJIJI;
        if (num2 != null && num2.intValue() == 1) {
            updateParamByPendingData();
        }
        C1016160cRP c1016160cRP = this.config;
        if (c1016160cRP.LJII || ((num = c1016160cRP.LJIJI) != null && num.intValue() == 0)) {
            supportRequestWindowFeature(1);
        }
        setContentView(getContentResId());
        initView();
        initDialogWindow();
        initBottomSheetBehavior();
        C1016520cRz errorMobDataHelper = getErrorMobDataHelper();
        errorMobDataHelper.getClass();
        C1009660cGv.LIZIZ(errorMobDataHelper);
        if (C1000490c28.LIZJ()) {
            View viewFindViewById = findViewById(R.id.container);
            if (viewFindViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 1140));
            }
            this.padCompactHelper = new C1007340cDB((ViewGroup) findViewById(R.id.d2u), (FrameLayout) findViewById(R.id.ehu), this.container);
        }
        C1009660cGv.LIZIZ(this);
    }

    private final void showTabView(C994360bsF c994360bsF) {
        Integer num;
        Integer num2;
        boolean z;
        Integer numValueOf;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Integer numValueOf2 = null;
        if (c994360bsF != null) {
            num = c994360bsF.LJIIIZ;
        } else {
            num = null;
        }
        int iLIZIZ = C547560LSt.LIZIZ(0, num);
        if (c994360bsF != null) {
            num2 = c994360bsF.LJIIJ;
        } else {
            num2 = null;
        }
        int iLIZIZ2 = C547560LSt.LIZIZ(0, num2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("config.headerView is null: ");
        if (this.config.LJIILIIL == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        View view = this.config.LJIIJJI;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                numValueOf = Integer.valueOf(layoutParams.width);
            } else {
                numValueOf = null;
            }
            int iLIZIZ3 = iLIZIZ - (C547560LSt.LIZIZ(DuxUnitExtensionKt.dp2px(68), numValueOf) / 2);
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 != null) {
                numValueOf2 = Integer.valueOf(layoutParams2.height);
            }
            int iLIZIZ4 = iLIZIZ2 - (C547560LSt.LIZIZ(DuxUnitExtensionKt.dp2px(44), numValueOf2) / 2);
            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
            if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                marginLayoutParams.setMarginStart(iLIZIZ3);
                marginLayoutParams.topMargin = iLIZIZ4;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams3);
            }
            if (iLIZIZ3 > 0) {
                view.setVisibility(0);
            }
        }
    }

    public final void doFullEnableAnimation(final boolean z) {
        final int i;
        if (this.config.LJII && !this.needFixedHeight) {
            if (!z || this.currentState == 0) {
                final int i2 = 2;
                if (!z && this.currentState != 2) {
                    return;
                }
                AnimatorSet animatorSet = this.animatorSet;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                AnimatorSet animatorSet2 = this.heightAdjustAnim;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                }
                this.animatorSet = new AnimatorSet();
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setDuration(300L);
                View viewFindViewById = findViewById(R.id.ehu);
                if (viewFindViewById == null) {
                    return;
                }
                final BottomSheetBehavior bottomSheetBehaviorLIZ = BottomSheetBehavior.Companion.LIZ(viewFindViewById);
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                if (z) {
                    i = 0;
                } else {
                    i = 2;
                    i2 = 0;
                }
                final int padFullHeight = getPadFullHeight(this.config.LIZIZ);
                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0cRZ
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator it) {
                        float f;
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue = ((Float) animatedValue).floatValue();
                        if (z) {
                            f = this.config.LIZJ + ((padFullHeight - r1) * fFloatValue);
                        } else {
                            f = padFullHeight - ((r1 - this.config.LIZJ) * fFloatValue);
                        }
                        BottomSheetBehavior<?> bottomSheetBehavior = bottomSheetBehaviorLIZ;
                        if (bottomSheetBehavior != null) {
                            bottomSheetBehavior.setPeekHeight((int) f);
                        }
                        this.onSlidesStateChange(f, fFloatValue, i2);
                        NearbyHalfScreenDialog nearbyHalfScreenDialog = this;
                        if (!nearbyHalfScreenDialog.hasMob && !booleanRef.element && fFloatValue > 0.5d) {
                            nearbyHalfScreenDialog.checkContainerBottom("anim_mid");
                            booleanRef.element = true;
                        }
                        this.getErrorMobDataHelper().LIZ((int) f, padFullHeight, "full_anim");
                    }
                });
                if (!z) {
                    padFullHeight = this.config.LIZJ;
                }
                AnimatorSet animatorSet3 = this.animatorSet;
                if (animatorSet3 != null) {
                    final int i3 = i2;
                    final int i4 = padFullHeight;
                    TimonTransmit.android_animation_Animator_addListener(animatorSet3, new Animator.AnimatorListener() { // from class: X.0cRQ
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
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            if (!z) {
                                C996820bwD.LIZIZ(this.a.container, i4);
                            }
                            this.a.checkContainerBottom("anim_end");
                            this.a.onSlidesEnd(i, i3);
                            if (i3 == 2) {
                                C972830bJW<NearbyHalfDialogMobHelper> c972830bJW = NearbyHalfDialogMobHelper.LIZJ;
                                if (C987810bhg.LIZ(this.a.config.LJIJJ) != null) {
                                    NearbyHalfDialogMobHelper.LJFF(this.a.config.LJIJJ);
                                }
                            }
                            if (z) {
                                NearbyHalfScreenDialog nearbyHalfScreenDialog = this.a;
                                if (nearbyHalfScreenDialog.config.LJII && nearbyHalfScreenDialog.padCompactHelper != null) {
                                    bottomSheetBehaviorLIZ.setState(3);
                                }
                            }
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            ViewGroup.MarginLayoutParams marginLayoutParams;
                            C1016150cRO c1016150cRO;
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            this.a.checkContainerBottom("anim_start");
                            NearbyHalfScreenDialog nearbyHalfScreenDialog = this.a;
                            nearbyHalfScreenDialog.fullAnimShowed = true;
                            nearbyHalfScreenDialog.onSlidesBegin(i, i3);
                            if (z) {
                                C996820bwD.LIZIZ(this.a.container, i4);
                                View view = this.a.config.LJIILJJIL;
                                ViewGroup.LayoutParams layoutParams = null;
                                if ((view instanceof C1016150cRO) && (c1016150cRO = (C1016150cRO) view) != null && c1016150cRO.f != null) {
                                    C1009660cGv.LIZ(new Object() { // from class: X.0c4z
                                    });
                                }
                                C1007340cDB c1007340cDB = this.a.padCompactHelper;
                                if (c1007340cDB != null && !C1007360cDD.LJ()) {
                                    ViewGroup viewGroup = c1007340cDB.LIZ;
                                    if (viewGroup != null) {
                                        layoutParams = viewGroup.getLayoutParams();
                                    }
                                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                                        marginLayoutParams.topMargin = 0;
                                        marginLayoutParams.bottomMargin = 0;
                                        C996820bwD.LIZIZ(c1007340cDB.LIZ, -1);
                                        C996820bwD.LIZIZ(c1007340cDB.LIZIZ, -1);
                                    }
                                }
                            }
                        }
                    });
                }
                AnimatorSet animatorSet4 = this.animatorSet;
                if (animatorSet4 != null) {
                    animatorSet4.play(valueAnimatorOfFloat);
                }
                AnimatorSet animatorSet5 = this.animatorSet;
                if (animatorSet5 != null) {
                    animatorSet5.start();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007b  */
    @org.greenrobot.eventbus.Subscribe(threadMode = org.greenrobot.eventbus.ThreadMode.MAIN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateRenderParam(X.C980600bW3 r9) {
        /*
            r8 = this;
            java.lang.String r0 = "updateParam"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r1 = r9.LIZJ
            X.0cRP r2 = r8.config
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r2.LJIJJ
            if (r1 == r0) goto Le
            return
        Le:
            X.0bsF r5 = r9.LIZIZ
            if (r5 == 0) goto L7a
            java.lang.String r1 = r5.LIZ
            java.lang.String r0 = r2.LJIILL
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L7a
            X.0cRP r0 = r8.config
            java.lang.Integer r0 = r0.LJIJI
            if (r0 == 0) goto L7a
            int r1 = r0.intValue()
            r0 = 1
            if (r1 != r0) goto L7a
            int r0 = r8.currentState
            if (r0 != 0) goto L7a
            com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHighlightMaskBitmap r1 = r8.highlightMaskBitmap
            boolean r0 = com.ss.android.ugc.aweme.basic.experiment.NearbyUnderTakeRefineOpt.LIZ()
            if (r0 == 0) goto L7b
            if (r1 == 0) goto L7b
            X.0cRW r0 = com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHalfScreenDialog.Companion
            r0.getClass()
            boolean r0 = X.C1016230cRW.LIZIZ(r1, r5)
            if (r0 != 0) goto L7b
        L42:
            android.view.Window r0 = r8.getWindow()
            if (r0 == 0) goto L53
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(r0)
            if (r1 == 0) goto L53
            java.lang.Runnable r0 = r8.setWindowBgTask
            t.TimonTransmit.android_view_View_post(r1, r0)
        L53:
            X.0zd6 r7 = r8.dialogPlugin
            if (r7 == 0) goto L77
            android.graphics.Rect r6 = new android.graphics.Rect
            java.lang.Integer r0 = r5.LIZLLL
            r4 = 0
            int r3 = X.C547560LSt.LIZIZ(r4, r0)
            java.lang.Integer r0 = r5.LJ
            int r2 = X.C547560LSt.LIZIZ(r4, r0)
            java.lang.Integer r0 = r5.LJFF
            int r1 = X.C547560LSt.LIZIZ(r4, r0)
            java.lang.Integer r0 = r5.LJI
            int r0 = X.C547560LSt.LIZIZ(r4, r0)
            r6.<init>(r3, r2, r1, r0)
            r7.LIZJ = r6
        L77:
            r8.updateDialog(r9)
        L7a:
            return
        L7b:
            X.0cRW r1 = com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHalfScreenDialog.Companion
            android.app.Activity r0 = r9.LIZ
            r1.getClass()
            X.0cRn r3 = X.C1016230cRW.LIZ(r5, r0)
            X.0cRP r2 = r8.config
            android.graphics.drawable.Drawable r1 = r3.LIZ
            r2.getClass()
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r2.LJIIIZ = r1
            com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHighlightMaskBitmap r0 = r3.LIZIZ
            r8.highlightMaskBitmap = r0
            goto L42
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHalfScreenDialog.updateRenderParam(X.0bW3):void");
    }

    private final void updateDialog(C980600bW3 c980600bW3) {
        Integer num;
        Integer numValueOf;
        ViewGroup.LayoutParams layoutParams;
        Integer numValueOf2;
        Integer num2;
        boolean z;
        boolean z2;
        boolean z3;
        Integer numValueOf3;
        Integer numValueOf4;
        Integer numValueOf5;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C994360bsF c994360bsF = c980600bW3.LIZIZ;
        Integer num3 = null;
        if (c994360bsF != null) {
            num = c994360bsF.LIZIZ;
        } else {
            num = null;
        }
        if (num != null) {
            C1016230cRW c1016230cRW = Companion;
            Activity context = c980600bW3.LIZ;
            int iIntValue = num.intValue();
            c1016230cRW.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            if (iIntValue == 0) {
                iIntValue = 0;
            } else {
                int iLIZ = C0WTV.LIZ(context);
                if (Build.VERSION.SDK_INT <= 29) {
                    iIntValue += iLIZ;
                }
            }
            numValueOf = Integer.valueOf(iIntValue);
        } else {
            LinearLayout linearLayout = this.container;
            if (linearLayout != null) {
                numValueOf = Integer.valueOf(linearLayout.getHeight());
            } else {
                numValueOf = null;
            }
        }
        if (C547560LSt.LIZIZ(0, numValueOf) <= 0) {
            NearbyHalfDialogCompactSetting.LIZ.getClass();
            if (NearbyHalfDialogCompactSetting.LJ) {
                return;
            }
        }
        View view = this.config.LJIILIIL;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            numValueOf2 = Integer.valueOf(marginLayoutParams.getMarginStart());
        } else {
            numValueOf2 = null;
        }
        int iLIZIZ = C547560LSt.LIZIZ(0, numValueOf2) + DuxUnitExtensionKt.dp2px(17);
        C994360bsF c994360bsF2 = c980600bW3.LIZIZ;
        if (c994360bsF2 != null) {
            num2 = c994360bsF2.LIZJ;
        } else {
            num2 = null;
        }
        int iLIZIZ2 = C547560LSt.LIZIZ(0, num2);
        View view2 = this.config.LJIILIIL;
        if (view2 != null && view2.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        View view3 = this.config.LJIIL;
        if (view3 != null && view3.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        View view4 = this.config.LJIIJJI;
        if (view4 != null && view4.getVisibility() == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        LinearLayout linearLayout2 = this.container;
        if (linearLayout2 != null) {
            numValueOf3 = Integer.valueOf(linearLayout2.getHeight());
        } else {
            numValueOf3 = null;
        }
        if (!Intrinsics.areEqual(numValueOf, numValueOf3) || iLIZIZ2 != iLIZIZ || !z) {
            LinearLayout linearLayout3 = this.container;
            if (linearLayout3 != null) {
                numValueOf4 = Integer.valueOf(linearLayout3.getHeight());
            } else {
                numValueOf4 = null;
            }
            showDialogHeightAdjustAnim(C547560LSt.LIZIZ(0, numValueOf4), C547560LSt.LIZIZ(0, numValueOf), iLIZIZ, iLIZIZ2, !z);
            LinearLayout linearLayout4 = this.container;
            if (linearLayout4 != null) {
                numValueOf5 = Integer.valueOf(linearLayout4.getHeight());
            } else {
                numValueOf5 = null;
            }
            if (!Intrinsics.areEqual(numValueOf, numValueOf5)) {
                C972830bJW<NearbyHalfDialogMobHelper> c972830bJW = NearbyHalfDialogMobHelper.LIZJ;
                C987810bhg.LIZ(this.config.LJIJJ);
            }
            if (iLIZIZ2 != iLIZIZ) {
                C972830bJW<NearbyHalfDialogMobHelper> c972830bJW2 = NearbyHalfDialogMobHelper.LIZJ;
                C987810bhg.LIZ(this.config.LJIJJ);
            }
        }
        if (!z3) {
            showTabView(c980600bW3.LIZIZ);
        }
        if (!z2) {
            C994360bsF c994360bsF3 = c980600bW3.LIZIZ;
            if (c994360bsF3 != null) {
                num3 = c994360bsF3.LJIIJJI;
            }
            showOutArrow(C547560LSt.LIZIZ(0, num3));
        }
    }

    public final void onSlidesBegin(int i, int i2) {
        FrameLayout frameLayout;
        this.currentState = 1;
        if (i != 0) {
            if (i == 2 && (frameLayout = this.header) != null) {
                frameLayout.setVisibility(0);
            }
        } else {
            FrameLayout frameLayout2 = this.header;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(0);
            }
        }
        InterfaceC1016480cRv interfaceC1016480cRv = this.contentView;
        if (interfaceC1016480cRv != null) {
            interfaceC1016480cRv.LIZLLL(i, this.config.LJIJ);
        }
    }

    public final void onSlidesEnd(int i, int i2) {
        this.currentState = i2;
        if (i2 != 0) {
            if (i2 == 2) {
                FrameLayout frameLayout = this.header;
                if (frameLayout != null) {
                    frameLayout.setVisibility(8);
                }
                setStatusBarFront(true);
                InterfaceC1016470cRu interfaceC1016470cRu = this.halfScreenContext;
                if (interfaceC1016470cRu != null) {
                    interfaceC1016470cRu.onEnterFullScreen();
                }
            }
        } else {
            FrameLayout frameLayout2 = this.header;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(0);
            }
        }
        InterfaceC1016480cRv interfaceC1016480cRv = this.contentView;
        if (interfaceC1016480cRv != null) {
            interfaceC1016480cRv.LIZ(i2);
        }
    }

    public final void showArrow(float f, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View view = this.config.LJIILIIL;
        if (view != null) {
            view.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            int iDp2px = i - DuxUnitExtensionKt.dp2px(17);
            if (iDp2px > 0) {
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.setMarginStart(iDp2px);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
            float f2 = 8;
            view.setTranslationY(f2 - (f * f2));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyHalfScreenDialog(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        C1016160cRP c1016160cRPLIZ = C1016450cRs.LIZ(AFLambdaS381S0000000_23.get$arr$(59));
        this.defaultConfig = c1016160cRPLIZ;
        this.config = c1016160cRPLIZ;
        this.setWindowBgTask = new Runnable() { // from class: X.0cRp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Window window = this.a.getWindow();
                if (window != null) {
                    window.setBackgroundDrawable(this.a.config.LJIIIZ);
                }
            }
        };
        this.errorMobDataHelper$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 67));
        this.gestureListener = new GestureDetector.SimpleOnGestureListener() { // from class: X.0cRg
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (motionEvent != null) {
                    float x = motionEvent.getX() - e2.getX();
                    float y = motionEvent.getY() - e2.getY();
                    if (y > 0.0f && Math.abs(x) < Math.abs(y)) {
                        this.a.doFullEnableAnimation(true);
                        NearbyHalfScreenDialog nearbyHalfScreenDialog = this.a;
                        if (nearbyHalfScreenDialog.config.LJII && nearbyHalfScreenDialog.needAdjustHeight) {
                            nearbyHalfScreenDialog.adjustContentHeight();
                            this.a.needAdjustHeight = false;
                        }
                    }
                }
                return super.onFling(motionEvent, e2, f, f2);
            }
        };
        this.cornerRadius = UIUtils.dip2Px(context, 20.0f);
    }

    public final void onSlidesStateChange(float f, float f2, int i) {
        float f3;
        if (i == 0) {
            f3 = 1 - f2;
        } else {
            f3 = f2;
        }
        FrameLayout frameLayout = this.header;
        if (frameLayout != null) {
            frameLayout.setAlpha(1.0f - f3);
        }
        updateRadius((int) (this.cornerRadius * (1.0f - f3)));
        InterfaceC1016480cRv interfaceC1016480cRv = this.contentView;
        if (interfaceC1016480cRv != null) {
            interfaceC1016480cRv.LIZIZ(f2, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyHalfScreenDialog(Context context, boolean z, DialogInterface.OnCancelListener cancelListener) {
        super(context, z, cancelListener);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cancelListener, "cancelListener");
        C1016160cRP c1016160cRPLIZ = C1016450cRs.LIZ(AFLambdaS381S0000000_23.get$arr$(59));
        this.defaultConfig = c1016160cRPLIZ;
        this.config = c1016160cRPLIZ;
        this.setWindowBgTask = new Runnable() { // from class: X.0cRp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Window window = this.a.getWindow();
                if (window != null) {
                    window.setBackgroundDrawable(this.a.config.LJIIIZ);
                }
            }
        };
        this.errorMobDataHelper$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 67));
        this.gestureListener = new GestureDetector.SimpleOnGestureListener() { // from class: X.0cRg
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (motionEvent != null) {
                    float x = motionEvent.getX() - e2.getX();
                    float y = motionEvent.getY() - e2.getY();
                    if (y > 0.0f && Math.abs(x) < Math.abs(y)) {
                        this.a.doFullEnableAnimation(true);
                        NearbyHalfScreenDialog nearbyHalfScreenDialog = this.a;
                        if (nearbyHalfScreenDialog.config.LJII && nearbyHalfScreenDialog.needAdjustHeight) {
                            nearbyHalfScreenDialog.adjustContentHeight();
                            this.a.needAdjustHeight = false;
                        }
                    }
                }
                return super.onFling(motionEvent, e2, f, f2);
            }
        };
        this.cornerRadius = UIUtils.dip2Px(context, 20.0f);
    }

    private final void showDialogHeightAdjustAnim(final int i, final int i2, final int i3, final int i4, final boolean z) {
        PathInterpolator pathInterpolator = new PathInterpolator(0.0f, 0.0f, 0.58f, 1.0f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(pathInterpolator);
        final FrameLayout frameLayout = (FrameLayout) findViewById(R.id.ehu);
        if (frameLayout == null) {
            return;
        }
        AnimatorSet animatorSet = this.heightAdjustAnim;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        final BottomSheetBehavior bottomSheetBehaviorLIZ = BottomSheetBehavior.Companion.LIZ(frameLayout);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0cRf
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Float f;
                Intrinsics.checkNotNullParameter(it, "it");
                Object animatedValue = it.getAnimatedValue();
                if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
                    int i5 = i;
                    int i6 = i2;
                    BottomSheetBehavior<?> bottomSheetBehavior = bottomSheetBehaviorLIZ;
                    boolean z2 = z;
                    NearbyHalfScreenDialog nearbyHalfScreenDialog = this;
                    int i7 = i4;
                    int i8 = i3;
                    float fFloatValue = f.floatValue();
                    int i9 = (int) (i5 + ((i6 - i5) * fFloatValue));
                    bottomSheetBehavior.setPeekHeight(i9);
                    if (z2) {
                        nearbyHalfScreenDialog.showArrow(fFloatValue, i7);
                    } else {
                        nearbyHalfScreenDialog.updateArrowX((int) (i8 + ((i7 - i8) * fFloatValue)));
                    }
                    nearbyHalfScreenDialog.getErrorMobDataHelper().LIZ(i9, nearbyHalfScreenDialog.config.LIZIZ, "adjust_anim");
                }
            }
        });
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0cRr
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (z) {
                    this.showArrow(1.0f, i4);
                }
            }
        });
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.heightAdjustAnim = animatorSet2;
        TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.0cRk
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                LinearLayout linearLayout = this.a.container;
                if (linearLayout != null) {
                    C996820bwD.LIZIZ(linearLayout, i2);
                }
                if (!this.a.config.LJII) {
                    C996820bwD.LIZIZ(frameLayout, i2);
                }
            }
        });
        AnimatorSet animatorSet3 = this.heightAdjustAnim;
        if (animatorSet3 != null) {
            animatorSet3.play(valueAnimatorOfFloat);
        }
        AnimatorSet animatorSet4 = this.heightAdjustAnim;
        if (animatorSet4 != null) {
            animatorSet4.start();
        }
    }
}
