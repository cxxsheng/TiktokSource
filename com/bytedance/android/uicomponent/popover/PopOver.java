package com.bytedance.android.uicomponent.popover;

import X.C07WV;
import X.C1254800ieJ;
import X.C1261570ipE;
import X.C851540XLx;
import Y.ACListenerS40S0100000_2;
import android.animation.AnimatorSet;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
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
public class PopOver extends PopupWindow {
    public int LIZ;
    public float LIZIZ;
    public float LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public final int LJFF;
    public boolean LJI;
    public int LJII;
    public int LJIIIIZZ;
    public final long LJIIIZ;
    public final boolean LJIIJ;
    public boolean LJIIJJI;
    public PopLayout LJIIL;
    public PopTextView LJIILIIL;
    public boolean LJIILJJIL;
    public int LJIILL;
    public AnimatorSet LJIILLIIL;
    public final Context LJIIZILJ;
    public final boolean LJIJ;
    public final View LJIJI;
    public final OnBubbleClickListener LJIJJ;
    public C07WV LJIJJLI;
    public Runnable LJIL;

    /* loaded from: classes23.dex */
    public interface OnBubbleClickListener {
        void clickBubble();
    }

    public static class Builder {
        public final Context LIZ;
        public int LIZIZ;
        public final int LIZJ;
        public boolean LIZLLL;
        public int LJ;
        public long LJFF;
        public boolean LJI;
        public View LJII;
        public String LJIIIIZZ;
        public final float LJIIIZ;
        public float LJIIJ;
        public int LJIIJJI;
        public OnBubbleClickListener LJIIL;
        public C07WV LJIILIIL;
        public final boolean LJIILJJIL;
        public final float LJIILL;
        public boolean LJIILLIIL;
        public final int LJIIZILJ;
        public final float LJIJ;
        public boolean LJIJI;

        public final Builder setAnimTime(long j) {
            return this;
        }

        public PopOver LIZ() {
            return new PopOver(this);
        }

        public final Builder setUseTopV1(boolean z) {
            this.LJIJI = z;
            return this;
        }

        public final Builder setYOffset(int i) {
            this.LJ = i;
            return this;
        }

        public final Builder setOnClickListener(OnBubbleClickListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.LJIIL = listener;
            return this;
        }

        public final Builder setView(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.LJII = view;
            return this;
        }

        public Builder(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.LIZ = context;
            this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0622c9);
            this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0622c9);
            this.LJFF = 5000L;
            this.LJI = true;
            this.LJIIIIZZ = "";
            this.LJIIIZ = 220.0f;
            this.LJIIJ = context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070e6b);
            this.LJIIJJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f06230e);
            this.LJIILJJIL = true;
            this.LJIILL = context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070e6a);
            this.LJIILLIIL = true;
            this.LJIIZILJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0622d4);
            this.LJIJ = context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070e69);
        }
    }

    public final int LJ() {
        getContentView().measure(Integer.MIN_VALUE, Integer.MIN_VALUE);
        return getContentView().getMeasuredHeight();
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        if (!this.LJIILJJIL) {
            LIZJ(false);
            TimonTransmit.android_view_View_removeCallbacks(getContentView(), this.LJIL);
            this.LJII = 0;
            this.LJIIIIZZ = 0;
        }
    }

    public final void LIZLLL() {
        if (!this.LJIILJJIL) {
            PopLayout popLayout = this.LJIIL;
            if (popLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLivePopLayout");
                popLayout = null;
            }
            popLayout.setVisibility(8);
            LJFF();
            TimonTransmit.android_view_View_removeCallbacks(getContentView(), this.LJIL);
            this.LJII = 0;
            this.LJIIIIZZ = 0;
        }
    }

    public final void LJFF() {
        AnimatorSet animatorSet = this.LJIILLIIL;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
        }
        AnimatorSet animatorSet2 = this.LJIILLIIL;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.LJIILLIIL = null;
        if (!isShowing()) {
            return;
        }
        try {
            LIZIZ(this);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.uic.pop.PopOver", "odes", "java/lang/Exception", ProfileManager.VERSION);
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

    public final void LIZJ(final boolean z) {
        final PopLayout popLayout = this.LJIIL;
        if (popLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLivePopLayout");
            popLayout = null;
        }
        if (!z) {
            this.LJIILJJIL = true;
        }
        this.LJIILLIIL = new AnimatorSet();
        TimonTransmit.android_view_View_post(popLayout, new Runnable() { // from class: X.07WS
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:100:0x01f0  */
            /* JADX WARN: Removed duplicated region for block: B:13:0x0035  */
            /* JADX WARN: Removed duplicated region for block: B:144:0x02b5  */
            /* JADX WARN: Removed duplicated region for block: B:145:0x02b9  */
            /* JADX WARN: Removed duplicated region for block: B:146:0x02bd  */
            /* JADX WARN: Removed duplicated region for block: B:147:0x02c1  */
            /* JADX WARN: Removed duplicated region for block: B:148:0x02c5  */
            /* JADX WARN: Removed duplicated region for block: B:149:0x02c9  */
            /* JADX WARN: Removed duplicated region for block: B:150:0x02cd  */
            /* JADX WARN: Removed duplicated region for block: B:151:0x02d1  */
            /* JADX WARN: Removed duplicated region for block: B:152:0x02d5  */
            /* JADX WARN: Removed duplicated region for block: B:153:0x02d8  */
            /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
            /* JADX WARN: Removed duplicated region for block: B:176:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x0073  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x0086  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x009b  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x00ae  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x00c2  */
            /* JADX WARN: Removed duplicated region for block: B:40:0x00d6  */
            /* JADX WARN: Removed duplicated region for block: B:43:0x00ea  */
            /* JADX WARN: Removed duplicated region for block: B:46:0x00fe  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x010c  */
            /* JADX WARN: Removed duplicated region for block: B:68:0x014e  */
            /* JADX WARN: Removed duplicated region for block: B:71:0x0167  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 904
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C07WS.run():void");
            }
        });
    }

    public final void LJI(View view) {
        Context context = this.LJIIZILJ;
        Intrinsics.checkNotNullParameter(context, "context");
        PopLayout popLayout = null;
        PopLayout popLayout2 = new PopLayout(context, null);
        this.LJIIL = popLayout2;
        popLayout2.setBackgroundColor(0);
        PopLayout popLayout3 = this.LJIIL;
        if (popLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLivePopLayout");
            popLayout3 = null;
        }
        popLayout3.addView(view);
        PopLayout popLayout4 = this.LJIIL;
        if (popLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLivePopLayout");
            popLayout4 = null;
        }
        popLayout4.setGravity(17);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        PopLayout popLayout5 = this.LJIIL;
        if (popLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLivePopLayout");
            popLayout5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(popLayout5, marginLayoutParams);
        PopLayout popLayout6 = this.LJIIL;
        if (popLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLivePopLayout");
            popLayout6 = null;
        }
        popLayout6.setVisibility(8);
        if (this.LIZLLL != 0) {
            PopLayout popLayout7 = this.LJIIL;
            if (popLayout7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLivePopLayout");
                popLayout7 = null;
            }
            popLayout7.setMBgColor(this.LIZLLL);
        }
        PopLayout popLayout8 = this.LJIIL;
        if (popLayout8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLivePopLayout");
            popLayout8 = null;
        }
        popLayout8.setMNeedPath(this.LJ);
        PopLayout popLayout9 = this.LJIIL;
        if (popLayout9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLivePopLayout");
            popLayout9 = null;
        }
        popLayout9.setMNeedArrow(this.LJIIJ);
        PopLayout popLayout10 = this.LJIIL;
        if (popLayout10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLivePopLayout");
            popLayout10 = null;
        }
        popLayout10.setMNeedPressFade(false);
        PopLayout popLayout11 = this.LJIIL;
        if (popLayout11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLivePopLayout");
            popLayout11 = null;
        }
        popLayout11.setMNeedShadow(false);
        PopLayout popLayout12 = this.LJIIL;
        if (popLayout12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLivePopLayout");
            popLayout12 = null;
        }
        popLayout12.setMShadowColor(this.LJFF);
        PopLayout popLayout13 = this.LJIIL;
        if (popLayout13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLivePopLayout");
            popLayout13 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(popLayout13, new ACListenerS40S0100000_2(this, 965));
        PopLayout popLayout14 = this.LJIIL;
        if (popLayout14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLivePopLayout");
        } else {
            popLayout = popLayout14;
        }
        setContentView(popLayout);
        getContentView().measure(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PopOver(com.bytedance.android.uicomponent.popover.PopOver.Builder r18) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.uicomponent.popover.PopOver.<init>(com.bytedance.android.uicomponent.popover.PopOver$Builder):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0142  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(android.view.View r14, int r15) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.uicomponent.popover.PopOver.LJII(android.view.View, int):void");
    }

    public final void show(View view, int i, float f, int i2) {
        if (i != 48 && i != 80) {
            this.LJIIIIZZ = i2;
        } else {
            this.LJII = i2;
        }
        this.LIZIZ = f;
        LJII(view, i);
    }

    @Override // android.widget.PopupWindow
    public final void showAtLocation(View parent, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        try {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                LIZ(this, parent, i, i2, i3);
            } else {
                ModalEventMonitor.record(2, getClass().getName());
                if (C1261570ipE.LIZIZ()) {
                    C851540XLx.LIZJ(this, parent);
                }
                LIZ(this, parent, i, i2, i3);
                PopupWindowLeakHelper.INSTANCE.tryRegisterPopupOwner(this);
            }
            LIZJ(true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.uic.pop.PopOver", "satloc1", "java/lang/Exception", ProfileManager.VERSION);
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
}
