package com.bytedance.android.ui.ec.widget.popup;

import X.C1254800ieJ;
import X.C1261570ipE;
import X.C851540XLx;
import X.RunnableC619060O9t;
import X.RunnableC619080O9v;
import Y.ACListenerS51S0100000_14;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ui.ec.widget.popup.BubblePopupWindow;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.lancet.view.PopupWindowLeakHelper;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public class BubblePopupWindow extends PopupWindow {
    public static final /* synthetic */ int LJIJ = 0;
    public BubbleLayout LIZ;
    public final Activity LIZIZ;
    public TextView LIZJ;
    public boolean LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public final boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public boolean LJIIL;
    public long LJIILIIL;
    public AnimatorSet LJIILJJIL;
    public final RunnableC619080O9v LJIILL;
    public long LJIILLIIL;
    public long LJIIZILJ;

    public int getHeightWithArrow() {
        BubbleLayout bubbleLayout = this.LIZ;
        if (bubbleLayout != null) {
            return bubbleLayout.getHeightWithArrow();
        }
        return 0;
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        if (!this.LJIIIZ) {
            LIZLLL(this.LJIIJ, false);
            TimonTransmit.android_view_View_removeCallbacks(getContentView(), this.LJIILL);
            this.LJ = 0;
            this.LJFF = 0;
            BubbleLayout bubbleLayout = this.LIZ;
            if (bubbleLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(bubbleLayout);
            }
            if (isShowing()) {
                try {
                    LIZJ(this);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ui.e.w.po.bub4", "dis", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    public void onDestroy() {
        AnimatorSet animatorSet = this.LJIILJJIL;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.LJIILJJIL.cancel();
            this.LJIILJJIL = null;
        }
        if (!this.LIZIZ.isFinishing() && isShowing()) {
            try {
                LIZJ(this);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ui.e.w.po.bub4", "odes", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public void setAutoDismissDelayMillis(long j) {
        this.LJIILIIL = j;
    }

    public void setInAnimTime(long j) {
        this.LJIILLIIL = j;
    }

    public void setOutAnimTime(long j) {
        this.LJIIZILJ = j;
    }

    public void setShowOutAnim(boolean z) {
        this.LJIIIIZZ = z;
    }

    public void setArrowLongSize(int i) {
        BubbleLayout bubbleLayout = this.LIZ;
        if (bubbleLayout != null) {
            bubbleLayout.setArrowLongSize(i);
        }
    }

    public void setArrowVerticalSize(int i) {
        BubbleLayout bubbleLayout = this.LIZ;
        if (bubbleLayout != null) {
            bubbleLayout.setArrowVerticalSize(i);
        }
    }

    public void setHorizontalPadding(int i) {
        BubbleLayout bubbleLayout = this.LIZ;
        if (bubbleLayout != null) {
            bubbleLayout.setHorizontalPadding(i);
        }
    }

    public void setShadowLayerColor(int i) {
        BubbleLayout bubbleLayout = this.LIZ;
        if (bubbleLayout != null) {
            bubbleLayout.setShadowLayerColor(i);
        }
    }

    public void setShadowLayerYOffset(int i) {
        BubbleLayout bubbleLayout = this.LIZ;
        if (bubbleLayout != null) {
            bubbleLayout.setShadowLayerYOffset(i);
        }
    }

    public void show(View view) {
        show(view, 80, true);
    }

    public void setBgColor(int i) {
        this.LJIIJJI = i;
        BubbleLayout bubbleLayout = this.LIZ;
        if (bubbleLayout != null) {
            bubbleLayout.setBgColor(i);
        }
    }

    public void setNeedPath(boolean z) {
        this.LJIIL = z;
        BubbleLayout bubbleLayout = this.LIZ;
        if (bubbleLayout != null) {
            bubbleLayout.setNeedPath(z);
        }
    }

    public static void LIZJ(PopupWindow popupWindow) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.dismiss();
            return;
        }
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZ(popupWindow);
        }
        super.dismiss();
    }

    public final void LIZLLL(int i, boolean z) {
        BubbleLayout bubbleLayout = this.LIZ;
        if (bubbleLayout == null) {
            return;
        }
        if (z) {
            if (!this.LJII) {
                bubbleLayout.setVisibility(0);
                return;
            }
        } else {
            if (!this.LJIIIIZZ) {
                bubbleLayout.setVisibility(8);
                return;
            }
            this.LJIIIZ = true;
        }
        AnimatorSet animatorSet = this.LJIILJJIL;
        if (animatorSet == null) {
            this.LJIILJJIL = new AnimatorSet();
        } else {
            animatorSet.removeAllListeners();
            this.LJIILJJIL.cancel();
        }
        TimonTransmit.android_view_View_post(bubbleLayout, new RunnableC619060O9t(this, i, bubbleLayout, z));
    }

    public void setBubbleView(View view, Boolean bool) {
        BubbleLayout bubbleLayout = new BubbleLayout(this.LIZIZ, bool);
        this.LIZ = bubbleLayout;
        bubbleLayout.setBackgroundColor(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LIZ);
        this.LIZ.addView(view);
        this.LIZ.setGravity(17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZ, new ViewGroup.LayoutParams(-2, -2));
        this.LIZ.setVisibility(8);
        int i = this.LJIIJJI;
        if (i != 0) {
            this.LIZ.setBgColor(i);
        }
        this.LIZ.setNeedPath(this.LJIIL);
        this.LIZ.setNeedPressFade(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZ, new ACListenerS51S0100000_14(this, 0));
        setContentView(this.LIZ);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0O9v] */
    public BubblePopupWindow(Activity activity, boolean z, boolean z2) {
        super(activity);
        this.LJII = true;
        this.LJIIIIZZ = true;
        this.LJIIL = true;
        this.LJIILIIL = 7000L;
        this.LJIILL = new Runnable() { // from class: X.0O9v
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BubblePopupWindow bubblePopupWindow = this.a;
                bubblePopupWindow.LIZLLL(bubblePopupWindow.LJIIJ, false);
            }
        };
        this.LJIILLIIL = 800L;
        this.LJIIZILJ = 200L;
        this.LIZIZ = activity;
        setWidth(-2);
        setHeight(-2);
        setFocusable(false);
        setOutsideTouchable(false);
        setClippingEnabled(false);
        setBackgroundDrawable(new ColorDrawable(0));
        setInputMethodMode(1);
        setSoftInputMode(16);
        if (z) {
            TextView textView = new TextView(activity);
            this.LIZJ = textView;
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
            this.LIZJ.setTextSize(13.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZJ, new ViewGroup.LayoutParams(-2, -2));
            this.LIZJ.setMaxLines(2);
            this.LIZJ.setGravity(17);
            setBubbleView(this.LIZJ, Boolean.FALSE);
            this.LIZLLL = true;
            getContentView().measure(Integer.MIN_VALUE, Integer.MIN_VALUE);
        }
    }

    public void show(View view, int i, boolean z) {
        int i2;
        int measuredWidth;
        int measuredHeight;
        int measuredHeight2;
        int measuredWidth2;
        int measuredWidth3;
        BubbleLayout bubbleLayout;
        int horizontalPadding;
        if (!this.LIZIZ.isFinishing() && view != null && view.getWindowToken() != null) {
            TimonTransmit.android_view_View_removeCallbacks(getContentView(), this.LJIILL);
            this.LJIIJ = i;
            if (!isShowing()) {
                if (i != 3) {
                    if (i != 48) {
                        if (i != 80) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                    } else {
                        i2 = 3;
                    }
                } else {
                    i2 = 2;
                }
                getContentView().measure(0, 0);
                if (z) {
                    BubbleLayout bubbleLayout2 = this.LIZ;
                    if (bubbleLayout2 != null) {
                        horizontalPadding = bubbleLayout2.getHorizontalPadding();
                    } else {
                        horizontalPadding = 0;
                    }
                    if (i != 80 && i != 48) {
                        measuredWidth = (getContentView().getMeasuredHeight() + (horizontalPadding * 2)) / 2;
                    } else {
                        measuredWidth = (getContentView().getMeasuredWidth() + (horizontalPadding * 2)) / 2;
                    }
                } else {
                    measuredWidth = 0;
                }
                BubbleLayout bubbleLayout3 = this.LIZ;
                if (bubbleLayout3 != null) {
                    bubbleLayout3.w = measuredWidth + this.LJI;
                    bubbleLayout3.x = i2;
                }
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
                int height = getContentView().getHeight();
                if (height == 0 && (bubbleLayout = this.LIZ) != null) {
                    height = bubbleLayout.getHeightWithArrow();
                }
                int measuredWidth4 = getContentView().getMeasuredWidth() + (this.LIZ.getHorizontalPadding() * 2);
                if (i != 3) {
                    if (i != 5) {
                        if (i != 48) {
                            if (i == 80) {
                                if (z) {
                                    measuredWidth3 = (view.getMeasuredWidth() - measuredWidth4) / 2;
                                } else {
                                    measuredWidth3 = 0;
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(this, view, this.LJ + measuredWidth3, this.LJFF);
                                LIZLLL(i, true);
                            }
                        } else {
                            if (z) {
                                measuredWidth2 = (view.getMeasuredWidth() - measuredWidth4) / 2;
                            } else {
                                measuredWidth2 = 0;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this, view, 0, iArr[0] + this.LJ + measuredWidth2, (iArr[1] - height) + this.LJFF);
                            LIZLLL(i, true);
                        }
                    } else {
                        if (z) {
                            measuredHeight2 = (view.getMeasuredHeight() - height) / 2;
                        } else {
                            measuredHeight2 = 0;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this, view, 0, iArr[0] + this.LJ + view.getWidth(), iArr[1] + this.LJFF + measuredHeight2);
                        LIZLLL(i, true);
                    }
                } else {
                    if (z) {
                        measuredHeight = (view.getMeasuredHeight() - height) / 2;
                    } else {
                        measuredHeight = 0;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this, view, 0, (iArr[0] + this.LJ) - measuredWidth4, iArr[1] + this.LJFF + measuredHeight);
                    LIZLLL(i, true);
                }
                this.LJIIIZ = false;
                if (this.LJIILIIL > 0) {
                    TimonTransmit.android_view_View_postDelayed(getContentView(), this.LJIILL, this.LJIILIIL);
                }
                if (this.LIZLLL) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(getContentView(), MessageConstant.MessageType.MESSAGE_LAUNCH_ALARM);
                    return;
                }
                return;
            }
            LIZJ(this);
        }
    }

    @Override // android.widget.PopupWindow
    public final void showAsDropDown(View view, int i, int i2, int i3) {
        try {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                LIZ(this, view, i, i2, i3);
                return;
            }
            ModalEventMonitor.record(2, getClass().getName());
            if (C1261570ipE.LIZIZ()) {
                C851540XLx.LIZIZ(this, view);
            }
            LIZ(this, view, i, i2, i3);
            PopupWindowLeakHelper.INSTANCE.tryRegisterPopupOwner(this);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ui.e.w.po.bub4", "sasdrodow1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.widget.PopupWindow
    public final void showAtLocation(View view, int i, int i2, int i3) {
        try {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                LIZIZ(this, view, i, i2, i3);
                return;
            }
            ModalEventMonitor.record(2, getClass().getName());
            if (C1261570ipE.LIZIZ()) {
                C851540XLx.LIZJ(this, view);
            }
            LIZIZ(this, view, i, i2, i3);
            PopupWindowLeakHelper.INSTANCE.tryRegisterPopupOwner(this);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ui.e.w.po.bub4", "satloc1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void show(View view, int i, int i2, int i3, int i4) {
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = i;
        show(view, i4, true);
    }

    public static void LIZ(PopupWindow popupWindow, View view, int i, int i2, int i3) {
        Intrinsics.checkNotNull(popupWindow, "null cannot be cast to non-null type android.widget.PopupWindow");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToPopupWindow(popupWindow);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToPopupWindow(popupWindow);
        }
        super.showAsDropDown(view, i, i2, i3);
        C1254800ieJ.LIZ(popupWindow);
        TeenInnerServiceProxy.INSTANCE.monitorPopupWindowShow(popupWindow, view);
    }

    public static void LIZIZ(PopupWindow popupWindow, View view, int i, int i2, int i3) {
        Intrinsics.checkNotNull(popupWindow, "null cannot be cast to non-null type android.widget.PopupWindow");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToPopupWindow(popupWindow);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToPopupWindow(popupWindow);
        }
        super.showAtLocation(view, i, i2, i3);
        C1254800ieJ.LIZ(popupWindow);
        TeenInnerServiceProxy.INSTANCE.monitorPopupWindowShow(popupWindow, view);
    }
}
