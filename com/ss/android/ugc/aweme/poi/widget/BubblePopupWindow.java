package com.ss.android.ugc.aweme.poi.widget;

import X.C10XM;
import X.C1254800ieJ;
import X.C1261570ipE;
import X.C851540XLx;
import X.InterfaceC1254304ok;
import X.RunnableC19303310Xc;
import Y.ACListenerS40S0100000_2;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.lancet.view.PopupWindowLeakHelper;
import com.ss.android.ugc.aweme.poi.widget.BubblePopupWindow;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public class BubblePopupWindow extends PopupWindow {
    public static int LJIJJ;
    public BubbleLayout LIZ;
    public final Activity LIZIZ;
    public DmtTextView LIZJ;
    public int LIZLLL;
    public int LJ;
    public boolean LJFF;
    public int LJI;
    public int LJII;
    public boolean LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public long LJIILJJIL;
    public AnimatorSet LJIILL;
    public final C10XM LJIILLIIL;
    public long LJIIZILJ;
    public long LJIJ;
    public InterfaceC1254304ok LJIJI;

    public BubblePopupWindow() {
        throw null;
    }

    public final int LJFF() {
        return getContentView().getMeasuredHeight();
    }

    public final int LJI() {
        return getContentView().getMeasuredWidth();
    }

    public final void LIZLLL() {
        if (!this.LJIIIIZZ) {
            this.LIZ.setVisibility(8);
            LJIIIZ();
            TimonTransmit.android_view_View_removeCallbacks(getContentView(), this.LJIILLIIL);
            this.LJI = 0;
            this.LJII = 0;
        }
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        if (!this.LJIIIIZZ) {
            LIZJ(this.LJIIIZ, false);
            TimonTransmit.android_view_View_removeCallbacks(getContentView(), this.LJIILLIIL);
            this.LJI = 0;
            this.LJII = 0;
        }
    }

    public final void LJ() {
        if (!this.LJIIIIZZ) {
            this.LIZ.setVisibility(8);
            AnimatorSet animatorSet = this.LJIILL;
            if (animatorSet != null) {
                animatorSet.removeAllListeners();
                this.LJIILL.cancel();
                this.LJIILL = null;
            }
            try {
                LIZIZ(this);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.w.bub4", "disdir10", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
            }
            TimonTransmit.android_view_View_removeCallbacks(getContentView(), this.LJIILLIIL);
            this.LJI = 0;
            this.LJII = 0;
        }
    }

    public final void LJII() {
        int i = this.LIZLLL;
        if (i != 0 && this.LJ != 0) {
            getContentView().measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(this.LJ, 1073741824));
            return;
        }
        getContentView().measure(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public final void LJIIIZ() {
        AnimatorSet animatorSet = this.LJIILL;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.LJIILL.cancel();
            this.LJIILL = null;
        }
        if (!this.LIZIZ.isFinishing() && isShowing()) {
            try {
                LIZIZ(this);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.w.bub4", "odes", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
            }
        }
    }

    public final void LJIIIIZZ() {
        int i = this.LIZLLL;
        if (i != 0 && this.LJ != 0) {
            getContentView().measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(this.LJ, 1073741824));
            return;
        }
        getContentView().measure(View.MeasureSpec.makeMeasureSpec(ScreenUtils.getScreenWidth(getContentView().getContext()), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ScreenUtils.getScreenHeight(getContentView().getContext()), Integer.MIN_VALUE));
    }

    public final void LJIIJ(int i) {
        BubbleLayout bubbleLayout = this.LIZ;
        if (bubbleLayout != null) {
            bubbleLayout.setBorderColor(i);
        }
    }

    public final void LJIIJJI(int i) {
        this.LIZJ.setText(i);
    }

    public final void LJIILIIL(boolean z) {
        this.LJIIL = z;
        BubbleLayout bubbleLayout = this.LIZ;
        if (bubbleLayout != null) {
            bubbleLayout.setNeedPath(z);
        }
    }

    public static void LIZIZ(PopupWindow popupWindow) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.dismiss();
            return;
        }
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZ(popupWindow);
        }
        super.dismiss();
    }

    public final void LJIIL(View view) {
        BubbleLayout bubbleLayout = new BubbleLayout(this.LIZIZ);
        this.LIZ = bubbleLayout;
        bubbleLayout.setBackgroundColor(0);
        this.LIZ.addView(view);
        this.LIZ.setGravity(17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZ, new ViewGroup.MarginLayoutParams(-2, -2));
        this.LIZ.setVisibility(8);
        int i = this.LJIIJJI;
        if (i != 0) {
            this.LIZ.setBgColor(i);
        }
        this.LIZ.setNeedPath(this.LJIIL);
        this.LIZ.setNeedPressFade(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZ, new ACListenerS40S0100000_2(this, 3437));
        setContentView(this.LIZ);
    }

    public final void LJIILJJIL(int i, int i2) {
        this.LIZLLL = i;
        this.LJ = i2;
        setWidth(i);
        setHeight(i2);
        BubbleLayout.z = i;
        BubbleLayout.A = i2;
    }

    public final void LIZJ(int i, boolean z) {
        BubbleLayout bubbleLayout = this.LIZ;
        if (!z) {
            this.LJIIIIZZ = true;
        }
        AnimatorSet animatorSet = this.LJIILL;
        if (animatorSet == null) {
            this.LJIILL = new AnimatorSet();
        } else {
            animatorSet.removeAllListeners();
            this.LJIILL.cancel();
        }
        TimonTransmit.android_view_View_post(bubbleLayout, new RunnableC19303310Xc(this, i, bubbleLayout, z));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.10XM] */
    public BubblePopupWindow(Activity activity, boolean z) {
        super(activity);
        this.LJIIL = true;
        this.LJIILJJIL = 7000L;
        this.LJIILLIIL = new Runnable() { // from class: X.10XM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BubblePopupWindow bubblePopupWindow = this.a;
                bubblePopupWindow.LIZJ(bubblePopupWindow.LJIIIZ, false);
            }
        };
        this.LJIIZILJ = 800L;
        this.LJIJ = 200L;
        this.LIZIZ = activity;
        LJIJJ = (int) ((activity.getResources().getDisplayMetrics().density * 3.0f) + 0.5f);
        setWidth(-2);
        setHeight(-2);
        setFocusable(false);
        setOutsideTouchable(false);
        setClippingEnabled(false);
        setBackgroundDrawable(new ColorDrawable(0));
        setInputMethodMode(1);
        setSoftInputMode(16);
        if (z) {
            DmtTextView dmtTextView = new DmtTextView(activity);
            this.LIZJ = dmtTextView;
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity.getResources(), R.color.ConstTextInverse));
            this.LIZJ.setTextSize(13.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZJ, new ViewGroup.LayoutParams(-2, -2));
            this.LIZJ.setMaxLines(2);
            this.LIZJ.setGravity(17);
            LJIIL(this.LIZJ);
            this.LJFF = true;
            getContentView().measure(Integer.MIN_VALUE, Integer.MIN_VALUE);
        }
    }

    public final void LJIILL(float f, int i, View view, boolean z) {
        LJIILLIIL(f, i, view, z, true);
    }

    @Override // android.widget.PopupWindow
    public final void showAtLocation(View view, int i, int i2, int i3) {
        try {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                LIZ(this, view, i, i2, i3);
                return;
            }
            ModalEventMonitor.record(2, getClass().getName());
            if (C1261570ipE.LIZIZ()) {
                C851540XLx.LIZJ(this, view);
            }
            LIZ(this, view, i, i2, i3);
            PopupWindowLeakHelper.INSTANCE.tryRegisterPopupOwner(this);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.w.bub4", "satloc1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }

    public static void LIZ(PopupWindow popupWindow, View view, int i, int i2, int i3) {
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

    /* JADX WARN: Removed duplicated region for block: B:57:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(float r12, int r13, android.view.View r14, boolean r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.widget.BubblePopupWindow.LJIILLIIL(float, int, android.view.View, boolean, boolean):void");
    }
}
