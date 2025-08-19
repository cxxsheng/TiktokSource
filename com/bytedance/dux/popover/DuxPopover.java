package com.bytedance.dux.popover;

import X.C10708040p;
import X.C1111104Gc;
import X.C1112104Gm;
import X.C1222040hnT;
import X.C1222060hnV;
import X.C1254800ieJ;
import X.C1261570ipE;
import X.C1I12;
import X.C851540XLx;
import X.InterfaceC1036180cxh;
import X.RunnableC1222050hnU;
import Y.ACListenerS40S0100000_2;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.graphics.Outline;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.PopupWindow;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.common.DuxConfig;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.lancet.view.PopupWindowLeakHelper;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class DuxPopover extends PopupWindow {
    public static boolean LJJJJL;
    public int LIZ;
    public float LIZIZ;
    public float LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public boolean LJFF;
    public final int LJI;
    public Boolean LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public final long LJIIJ;
    public final int LJIIJJI;
    public final int LJIIL;
    public final boolean LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public float LJIIZILJ;
    public final boolean LJIJ;
    public final float LJIJI;
    public final Float LJIJJ;
    public final Float LJIJJLI;
    public final boolean LJIL;
    public final boolean LJJ;
    public final boolean LJJI;
    public DuxPopoverLayout LJJIFFI;
    public C10708040p LJJII;
    public boolean LJJIII;
    public int LJJIIJ;
    public AnimatorSet LJJIIJZLJL;
    public final Activity LJJIIZ;
    public final View LJJIIZI;
    public View LJJIJ;
    public int[] LJJIJIIJI;
    public int[] LJJIJIIJIL;
    public int LJJIJIL;
    public final OnBubbleClickListener LJJIJL;
    public final InterfaceC1036180cxh LJJIJLIJ;
    public final OnBubbleDismissListener LJJIL;
    public final boolean LJJIZ;
    public Animator LJJJ;
    public Animator LJJJI;
    public List<? extends Animator> LJJJIL;
    public List<? extends Animator> LJJJJ;
    public final boolean LJJJJI;
    public final boolean LJJJJIZL;
    public Observer<BreakPointUpdate> LJJJJJ;
    public final RunnableC1222050hnU LJJJJJL;

    /* loaded from: classes23.dex */
    public interface OnBubbleClickListener {
        void clickBubble();
    }

    /* loaded from: classes18.dex */
    public interface OnBubbleDismissListener {
        void bubbleDismiss();
    }

    public static final class Builder {
        public final Activity LIZ;
        public boolean LIZIZ;
        public int LIZJ;
        public float LIZLLL;
        public int LJ;
        public boolean LJFF;
        public boolean LJI;
        public int LJII;
        public int LJIIIIZZ;
        public long LJIIIZ;
        public boolean LJIIJ;
        public View LJIIJJI;
        public int LJIIL;
        public int LJIILIIL;
        public String LJIILJJIL;
        public int LJIILL;
        public float LJIILLIIL;
        public Typeface LJIIZILJ;
        public int LJIJ;
        public OnBubbleClickListener LJIJI;
        public OnBubbleDismissListener LJIJJ;
        public InterfaceC1036180cxh LJIJJLI;
        public boolean LJIL;
        public float LJJ;
        public boolean LJJI;
        public boolean LJJIFFI;
        public int LJJII;
        public float LJJIII;
        public boolean LJJIIJ;
        public boolean LJJIIJZLJL;
        public int LJJIIZ;
        public int LJJIIZI;
        public boolean LJJIJ;
        public float LJJIJIIJI;
        public Float LJJIJIIJIL;
        public Float LJJIJIL;
        public boolean LJJIJL;
        public boolean LJJIJLIJ;
        public boolean LJJIL;
        public boolean LJJIZ;
        public boolean LJJJ;
        public boolean LJJJI;

        public final DuxPopover build() {
            return new DuxPopover(this);
        }

        public final Builder setArrowOffset(float f) {
            this.LIZLLL = f;
            return this;
        }

        public final Builder setAutoDismissDelayMillis(long j) {
            this.LJIIIZ = j;
            return this;
        }

        public final Builder setBgColor(int i) {
            this.LJ = i;
            return this;
        }

        public final Builder setLayoutClickable(boolean z) {
            this.LJJIL = z;
            return this;
        }

        public final Builder setNeedArrow(boolean z) {
            this.LJIL = z;
            return this;
        }

        public final Builder setNeedShadow(boolean z) {
            this.LJJIFFI = z;
            return this;
        }

        public final Builder setOutSideTouchable(boolean z) {
            this.LJJI = z;
            return this;
        }

        public final Builder setTextSize(float f) {
            this.LJIILLIIL = f;
            return this;
        }

        public final Builder setUseDefaultView(boolean z) {
            this.LJIIJ = z;
            return this;
        }

        public final Builder setXOffset(int i) {
            this.LJII = i;
            return this;
        }

        public final Builder setYOffset(int i) {
            this.LJIIIIZZ = i;
            return this;
        }

        public final Builder showAsDropDown(boolean z) {
            this.LJJIJL = z;
            return this;
        }

        public final void LIZ(int i) {
            this.LIZJ = C1222060hnV.LIZ(i);
        }

        public final Builder setBubbleText(String str) {
            Intrinsics.checkNotNullParameter(str, "str");
            this.LJIILJJIL = str;
            return this;
        }

        public final Builder setOnClickListener(OnBubbleClickListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.LJIJI = listener;
            return this;
        }

        public final Builder setOnDismissListener(OnBubbleDismissListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.LJIJJ = listener;
            return this;
        }

        public final Builder setTypeface(Typeface tf) {
            Intrinsics.checkNotNullParameter(tf, "tf");
            this.LJIIZILJ = tf;
            return this;
        }

        public final Builder setView(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.LJIIJJI = view;
            return this;
        }

        public final void LIZIZ(int i) {
            this.LJIILIIL = i + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }

        public final void LIZJ(int i) {
            this.LJIIL = i + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }

        public Builder(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.LIZ = activity;
            this.LJIIIZ = 5000L;
            this.LJIIJ = true;
            this.LJIILJJIL = "";
            this.LJIILLIIL = 14.0f;
            this.LJIL = true;
            this.LJJ = 10.0f;
            this.LJJI = true;
            this.LJJII = ViewCompat.MEASURED_STATE_MASK;
            this.LJJIII = 2.0f;
            this.LJJIJIIJI = DuxPopoverLayout.D;
            this.LJJIL = true;
        }

        public final void LIZLLL(float f, float f2) {
            this.LJJIJIIJIL = Float.valueOf(f);
            this.LJJIJIL = Float.valueOf(f2);
        }
    }

    public final int LJI() {
        DuxPopoverLayout duxPopoverLayout = this.LJJIFFI;
        if (duxPopoverLayout != null) {
            return duxPopoverLayout.getArrowHeight();
        }
        return 0;
    }

    public final int LJIIIZ() {
        LJIILIIL();
        return getContentView().getMeasuredHeight();
    }

    public final DuxPopoverLayout LJIIJJI() {
        DuxPopoverLayout duxPopoverLayout = this.LJJIFFI;
        if (duxPopoverLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
            return null;
        }
        return duxPopoverLayout;
    }

    public final int getMeasuredWidth() {
        LJIILIIL();
        return getContentView().getMeasuredWidth();
    }

    public final int LJIIIIZZ() {
        LJIILIIL();
        int measuredHeight = getContentView().getMeasuredHeight();
        DuxPopoverLayout duxPopoverLayout = this.LJJIFFI;
        if (duxPopoverLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
            duxPopoverLayout = null;
        }
        return measuredHeight - (duxPopoverLayout.getPadding() * 4);
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        if (!this.LJJIII) {
            LIZLLL(false);
            TimonTransmit.android_view_View_removeCallbacks(getContentView(), this.LJJJJJL);
            this.LJIIIIZZ = 0;
            this.LJIIIZ = 0;
        }
    }

    public final int getBubbledWidth() {
        LJIILIIL();
        int measuredWidth = getContentView().getMeasuredWidth();
        DuxPopoverLayout duxPopoverLayout = this.LJJIFFI;
        if (duxPopoverLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
            duxPopoverLayout = null;
        }
        return measuredWidth - (duxPopoverLayout.getPadding() * 4);
    }

    public final boolean LJFF() {
        if (this.LJJIII) {
            return false;
        }
        DuxPopoverLayout duxPopoverLayout = this.LJJIFFI;
        if (duxPopoverLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
            duxPopoverLayout = null;
        }
        duxPopoverLayout.setVisibility(8);
        LJIILJJIL();
        TimonTransmit.android_view_View_removeCallbacks(getContentView(), this.LJJJJJL);
        this.LJIIIIZZ = 0;
        this.LJIIIZ = 0;
        return true;
    }

    public final void LJIILIIL() {
        int i = this.LJIIJJI;
        if (i != 0 && this.LJIIL != 0) {
            getContentView().measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(this.LJIIL, 1073741824));
            return;
        }
        getContentView().measure(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public final void LJIILJJIL() {
        AnimatorSet animatorSet = this.LJJIIJZLJL;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
        }
        AnimatorSet animatorSet2 = this.LJJIIJZLJL;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.LJJIIJZLJL = null;
        if ((this.LJJIIZ.isFinishing() || !isShowing()) && !LJJJJL) {
            return;
        }
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<BreakPointUpdate> observer = this.LJJJJJ;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJ(observer);
        this.LJJJJJ = null;
        this.LJJIJIIJIL = null;
        this.LJJIJIIJI = null;
        this.LJJIJ = null;
        this.LJJIJIL = 0;
        try {
            LIZJ(this);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.du.pop.dux3", "odes", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void setEnableAutoDismiss(boolean z) {
        this.LJIILL = z;
    }

    public final void setXOffset(int i) {
        this.LJIIIIZZ = i;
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

    public static int LJIIJ(int i) {
        int iLIZ = C1222060hnV.LIZ(i);
        if (iLIZ != 3) {
            if (iLIZ != 5) {
                if (iLIZ == 48) {
                    return 3;
                }
                if (iLIZ == 80) {
                    return 0;
                }
                return 1;
            }
            return 1;
        }
        return 2;
    }

    public final void LJIIZILJ(int i) {
        DuxPopoverLayout duxPopoverLayout = this.LJJIFFI;
        if (duxPopoverLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
            duxPopoverLayout = null;
        }
        duxPopoverLayout.setBubbleOrientation(LJIIJ(C1222060hnV.LIZ(i)));
    }

    public final void LJIILLIIL(View view) {
        DuxPopoverLayout duxPopoverLayout = new DuxPopoverLayout(this.LJJIIZ);
        this.LJJIFFI = duxPopoverLayout;
        duxPopoverLayout.setBackgroundColor(0);
        DuxPopoverLayout duxPopoverLayout2 = this.LJJIFFI;
        DuxPopoverLayout duxPopoverLayout3 = null;
        if (duxPopoverLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
            duxPopoverLayout2 = null;
        }
        duxPopoverLayout2.setCornerRadius(this.LJIJI);
        DuxPopoverLayout duxPopoverLayout4 = this.LJJIFFI;
        if (duxPopoverLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
            duxPopoverLayout4 = null;
        }
        duxPopoverLayout4.addView(view);
        DuxPopoverLayout duxPopoverLayout5 = this.LJJIFFI;
        if (duxPopoverLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
            duxPopoverLayout5 = null;
        }
        duxPopoverLayout5.setGravity(17);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        DuxPopoverLayout duxPopoverLayout6 = this.LJJIFFI;
        if (duxPopoverLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
            duxPopoverLayout6 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxPopoverLayout6, marginLayoutParams);
        DuxPopoverLayout duxPopoverLayout7 = this.LJJIFFI;
        if (duxPopoverLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
            duxPopoverLayout7 = null;
        }
        duxPopoverLayout7.setVisibility(8);
        if (this.LIZLLL != 0) {
            DuxPopoverLayout duxPopoverLayout8 = this.LJJIFFI;
            if (duxPopoverLayout8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
                duxPopoverLayout8 = null;
            }
            duxPopoverLayout8.setMBgColor(this.LIZLLL);
        }
        DuxPopoverLayout duxPopoverLayout9 = this.LJJIFFI;
        if (duxPopoverLayout9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
            duxPopoverLayout9 = null;
        }
        duxPopoverLayout9.setMNeedArrow(this.LJIILIIL);
        DuxPopoverLayout duxPopoverLayout10 = this.LJJIFFI;
        if (duxPopoverLayout10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
            duxPopoverLayout10 = null;
        }
        duxPopoverLayout10.setMNeedShadow(this.LJFF);
        DuxPopoverLayout duxPopoverLayout11 = this.LJJIFFI;
        if (duxPopoverLayout11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
            duxPopoverLayout11 = null;
        }
        duxPopoverLayout11.setMSingleDrawSign(false);
        DuxPopoverLayout duxPopoverLayout12 = this.LJJIFFI;
        if (duxPopoverLayout12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
            duxPopoverLayout12 = null;
        }
        duxPopoverLayout12.setClearBitmapCacheEnabled(this.LJJJJI);
        DuxPopoverLayout duxPopoverLayout13 = this.LJJIFFI;
        if (duxPopoverLayout13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
            duxPopoverLayout13 = null;
        }
        duxPopoverLayout13.setClearCacheBitmapSizeChanged(false);
        DuxPopoverLayout duxPopoverLayout14 = this.LJJIFFI;
        if (duxPopoverLayout14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
            duxPopoverLayout14 = null;
        }
        duxPopoverLayout14.getShadowConfig().LIZLLL = this.LJI;
        if (this.LJIJJ != null) {
            DuxPopoverLayout duxPopoverLayout15 = this.LJJIFFI;
            if (duxPopoverLayout15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
                duxPopoverLayout15 = null;
            }
            C1222040hnT shadowConfig = duxPopoverLayout15.getShadowConfig();
            Float f = this.LJIJJ;
            Intrinsics.checkNotNull(f);
            shadowConfig.LIZIZ = f.floatValue();
        }
        if (this.LJIJJLI != null) {
            DuxPopoverLayout duxPopoverLayout16 = this.LJJIFFI;
            if (duxPopoverLayout16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
                duxPopoverLayout16 = null;
            }
            C1222040hnT shadowConfig2 = duxPopoverLayout16.getShadowConfig();
            Float f2 = this.LJIJJLI;
            Intrinsics.checkNotNull(f2);
            shadowConfig2.LIZJ = f2.floatValue();
        }
        if (this.LJJI) {
            DuxPopoverLayout duxPopoverLayout17 = this.LJJIFFI;
            if (duxPopoverLayout17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
                duxPopoverLayout17 = null;
            }
            duxPopoverLayout17.setClickable(true);
            DuxPopoverLayout duxPopoverLayout18 = this.LJJIFFI;
            if (duxPopoverLayout18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
                duxPopoverLayout18 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxPopoverLayout18, new ACListenerS40S0100000_2(this, 1049));
        } else {
            DuxPopoverLayout duxPopoverLayout19 = this.LJJIFFI;
            if (duxPopoverLayout19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
                duxPopoverLayout19 = null;
            }
            duxPopoverLayout19.setClickable(false);
        }
        DuxPopoverLayout duxPopoverLayout20 = this.LJJIFFI;
        if (duxPopoverLayout20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
            duxPopoverLayout20 = null;
        }
        setContentView(duxPopoverLayout20);
        getContentView().measure(Integer.MIN_VALUE, Integer.MIN_VALUE);
        if (Build.VERSION.SDK_INT >= 29 && this.LJJIZ) {
            DuxPopoverLayout duxPopoverLayout21 = this.LJJIFFI;
            if (duxPopoverLayout21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
                duxPopoverLayout21 = null;
            }
            DuxPopoverLayout duxPopoverLayout22 = this.LJJIFFI;
            if (duxPopoverLayout22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
                duxPopoverLayout22 = null;
            }
            float mWidth = duxPopoverLayout22.getMWidth();
            DuxPopoverLayout duxPopoverLayout23 = this.LJJIFFI;
            if (duxPopoverLayout23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
            } else {
                duxPopoverLayout3 = duxPopoverLayout23;
            }
            duxPopoverLayout21.LIZ(mWidth, duxPopoverLayout3.getMHeight());
            setElevation(50.0f);
            this.LJFF = false;
            this.LJIIZILJ = 0.0f;
            getContentView().setOutlineProvider(new ViewOutlineProvider() { // from class: X.0hUO
                @Override // android.view.ViewOutlineProvider
                public final void getOutline(View view2, Outline outline) {
                    DuxPopoverLayout duxPopoverLayout24 = this.LIZ.LJJIFFI;
                    DuxPopoverLayout duxPopoverLayout25 = null;
                    if (duxPopoverLayout24 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
                        duxPopoverLayout24 = null;
                    }
                    DuxPopoverLayout duxPopoverLayout26 = this.LIZ.LJJIFFI;
                    if (duxPopoverLayout26 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
                        duxPopoverLayout26 = null;
                    }
                    float mWidth2 = duxPopoverLayout26.getMWidth();
                    DuxPopoverLayout duxPopoverLayout27 = this.LIZ.LJJIFFI;
                    if (duxPopoverLayout27 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
                        duxPopoverLayout27 = null;
                    }
                    duxPopoverLayout24.LIZ(mWidth2, duxPopoverLayout27.getMHeight());
                    if (outline != null) {
                        try {
                            DuxPopoverLayout duxPopoverLayout28 = this.LIZ.LJJIFFI;
                            if (duxPopoverLayout28 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
                            } else {
                                duxPopoverLayout25 = duxPopoverLayout28;
                            }
                            outline.setConvexPath(duxPopoverLayout25.getFullPath());
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.du.pop.DuxPopover$setBubbleLayout$2", "getOutline", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }
            });
            getContentView().setOutlineSpotShadowColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#8C000000"));
            getContentView().setClipToOutline(true);
        }
    }

    /* JADX WARN: Type inference failed for: r0v57, types: [X.0hnU] */
    public DuxPopover(Builder builder) {
        C1112104Gm c1112104Gm;
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LJI = ViewCompat.MEASURED_STATE_MASK;
        this.LJIIJ = 5000L;
        this.LJIILIIL = true;
        this.LJIILL = true;
        this.LJIIZILJ = 2.0f;
        this.LJIJI = DuxPopoverLayout.D;
        this.LJJI = true;
        Activity activity = builder.LIZ;
        this.LJJIIZ = activity;
        this.LIZ = builder.LIZJ;
        this.LIZJ = builder.LIZLLL;
        int i = builder.LJ;
        this.LIZLLL = i;
        this.LJ = builder.LJFF;
        this.LJII = Boolean.valueOf(builder.LJI);
        this.LJIIIIZZ = builder.LJII;
        this.LJIIIZ = builder.LJIIIIZZ;
        this.LJIIJ = builder.LJIIIZ;
        boolean z = builder.LJIIJ;
        View view = builder.LJIIJJI;
        this.LJJIIZI = view;
        int i2 = builder.LJIILIIL;
        this.LJIIL = i2;
        int i3 = builder.LJIIL;
        this.LJIIJJI = i3;
        String str = builder.LJIILJJIL;
        int i4 = builder.LJIILL;
        float f = builder.LJIILLIIL;
        int i5 = builder.LJIJ;
        Typeface typeface = builder.LJIIZILJ;
        this.LJJIJL = builder.LJIJI;
        this.LJJIL = builder.LJIJJ;
        this.LJJIJLIJ = builder.LJIJJLI;
        this.LJIILIIL = builder.LJIL;
        float f2 = builder.LJJ;
        boolean z2 = builder.LJJI;
        boolean z3 = builder.LIZIZ;
        this.LJFF = builder.LJJIFFI;
        int i6 = builder.LJJII;
        this.LJI = i6;
        this.LJIILLIIL = false;
        this.LJIIZILJ = builder.LJJIII;
        this.LJIJ = builder.LJJIIJ;
        this.LJJIZ = builder.LJJIIJZLJL;
        int i7 = builder.LJJIIZ;
        int i8 = builder.LJJIIZI;
        boolean z4 = builder.LJJIJ;
        this.LJIJI = builder.LJJIJIIJI;
        this.LJIJJ = builder.LJJIJIIJIL;
        this.LJIJJLI = builder.LJJIJIL;
        this.LJIL = builder.LJJIJL;
        this.LJJ = builder.LJJIJLIJ;
        this.LJJI = builder.LJJIL;
        this.LJJJJI = builder.LJJIZ;
        boolean z5 = builder.LJJJ;
        this.LJJJJIZL = builder.LJJJI;
        setWidth(-2);
        setHeight(-2);
        setFocusable(z3);
        setOutsideTouchable(z2);
        setClippingEnabled(false);
        setInputMethodMode(1);
        setSoftInputMode(16);
        if (!z && view != null) {
            if (z5 && (view instanceof C1112104Gm) && (c1112104Gm = (C1112104Gm) view) != null) {
                c1112104Gm.LIZ();
            }
            LJIILLIIL(view);
            DuxPopoverLayout duxPopoverLayout = this.LJJIFFI;
            if (duxPopoverLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
                duxPopoverLayout = null;
            }
            duxPopoverLayout.setUseDefaultView(false);
        } else {
            C10708040p c10708040p = new C10708040p(activity);
            this.LJJII = c10708040p;
            if (i5 != 0) {
                c10708040p.setTextColor(i5);
            } else {
                c10708040p.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.ConstTextInverse));
            }
            if (typeface != null) {
                C10708040p c10708040p2 = this.LJJII;
                if (c10708040p2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTextView");
                    c10708040p2 = null;
                }
                c10708040p2.setTypeface(typeface);
            }
            if (z5) {
                C10708040p c10708040p3 = this.LJJII;
                if (c10708040p3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTextView");
                    c10708040p3 = null;
                }
                C1111104Gc.LIZJ(c10708040p3, 14.0f);
            } else {
                C10708040p c10708040p4 = this.LJJII;
                if (c10708040p4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTextView");
                    c10708040p4 = null;
                }
                c10708040p4.setTextSize(2, 14.0f);
            }
            C10708040p c10708040p5 = this.LJJII;
            if (c10708040p5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTextView");
                c10708040p5 = null;
            }
            c10708040p5.setTextAlignment(5);
            C10708040p c10708040p6 = this.LJJII;
            if (c10708040p6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTextView");
                c10708040p6 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c10708040p6, new ViewGroup.LayoutParams(-2, -2));
            C10708040p c10708040p7 = this.LJJII;
            if (c10708040p7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTextView");
                c10708040p7 = null;
            }
            c10708040p7.setGravity(17);
            C10708040p c10708040p8 = this.LJJII;
            if (c10708040p8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTextView");
                c10708040p8 = null;
            }
            c10708040p8.setMaxWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 276, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            C10708040p c10708040p9 = this.LJJII;
            if (c10708040p9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTextView");
                c10708040p9 = null;
            }
            c10708040p9.setMaxLines(1);
            C10708040p c10708040p10 = this.LJJII;
            if (c10708040p10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTextView");
                c10708040p10 = null;
            }
            c10708040p10.setEllipsize(TextUtils.TruncateAt.END);
            C10708040p c10708040p11 = this.LJJII;
            if (c10708040p11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTextView");
                c10708040p11 = null;
            }
            LJIILLIIL(c10708040p11);
            if (this.LJII == null) {
                this.LJII = Boolean.TRUE;
            }
            if (!TextUtils.isEmpty(str)) {
                C10708040p c10708040p12 = this.LJJII;
                if (c10708040p12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTextView");
                    c10708040p12 = null;
                }
                c10708040p12.setText(str);
            }
            if (i4 != 0) {
                C10708040p c10708040p13 = this.LJJII;
                if (c10708040p13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTextView");
                    c10708040p13 = null;
                }
                c10708040p13.setText(i4);
            }
            if (f != 0.0f) {
                if (z5) {
                    C10708040p c10708040p14 = this.LJJII;
                    if (c10708040p14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mTextView");
                        c10708040p14 = null;
                    }
                    C1111104Gc.LIZJ(c10708040p14, f);
                } else {
                    C10708040p c10708040p15 = this.LJJII;
                    if (c10708040p15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mTextView");
                        c10708040p15 = null;
                    }
                    c10708040p15.setTextSize(2, f);
                }
            }
            getContentView().measure(Integer.MIN_VALUE, Integer.MIN_VALUE);
        }
        if (i3 != 0 && i2 != 0) {
            setWidth(i3);
            setHeight(i2);
            DuxPopoverLayout.F = getWidth();
            DuxPopoverLayout.G = getHeight();
        }
        if (Intrinsics.areEqual(this.LJII, Boolean.TRUE) && !Intrinsics.areEqual(this.LJII, Boolean.FALSE)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(getContentView(), MessageConstant.MessageType.MESSAGE_LAUNCH_ALARM);
        }
        if (i != 0) {
            DuxPopoverLayout duxPopoverLayout2 = this.LJJIFFI;
            if (duxPopoverLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
                duxPopoverLayout2 = null;
            }
            duxPopoverLayout2.setMBgColor(i);
        }
        DuxPopoverLayout duxPopoverLayout3 = this.LJJIFFI;
        if (duxPopoverLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
            duxPopoverLayout3 = null;
        }
        duxPopoverLayout3.setBubbleOrientation(LJIIJ(C1222060hnV.LIZ(this.LIZ)));
        if (f2 != 0.0f) {
            DuxPopoverLayout duxPopoverLayout4 = this.LJJIFFI;
            if (duxPopoverLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
                duxPopoverLayout4 = null;
            }
            duxPopoverLayout4.setMPadding(f2);
        }
        DuxPopoverLayout duxPopoverLayout5 = this.LJJIFFI;
        if (duxPopoverLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
            duxPopoverLayout5 = null;
        }
        duxPopoverLayout5.getShadowConfig().LIZLLL = i6;
        DuxPopoverLayout duxPopoverLayout6 = this.LJJIFFI;
        if (duxPopoverLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
            duxPopoverLayout6 = null;
        }
        duxPopoverLayout6.getShadowConfig().LIZ = this.LJIIZILJ;
        DuxPopoverLayout duxPopoverLayout7 = this.LJJIFFI;
        if (duxPopoverLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
            duxPopoverLayout7 = null;
        }
        duxPopoverLayout7.setBorderColor(i8);
        DuxPopoverLayout duxPopoverLayout8 = this.LJJIFFI;
        if (duxPopoverLayout8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
            duxPopoverLayout8 = null;
        }
        duxPopoverLayout8.setBorderWidth(i7);
        DuxPopoverLayout duxPopoverLayout9 = this.LJJIFFI;
        if (duxPopoverLayout9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
            duxPopoverLayout9 = null;
        }
        duxPopoverLayout9.setTransparentBg(z4);
        this.LJJJJJL = new Runnable() { // from class: X.0hnU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DuxPopover duxPopover = this.a;
                if (duxPopover.LJIILL) {
                    duxPopover.LIZLLL(false);
                }
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x018d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(final boolean r14) {
        /*
            Method dump skipped, instructions count: 527
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.dux.popover.DuxPopover.LIZLLL(boolean):void");
    }

    public final void LJIIL(int i, int i2, View view) {
        LifecycleOwner lifecycleOwner;
        if ((DuxConfig.LIZ || DuxConfig.LIZIZ) && C1I12.LIZLLL) {
            this.LJJIJ = view;
            int[] iArr = new int[2];
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
            }
            this.LJJIJIIJI = iArr;
            this.LJJIJIIJIL = new int[]{i, i2};
            if (view != null && view.getId() == R.id.fm__res_0x7f0a28c6) {
                Object parent = view.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) parent, R.id.fob);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iArr);
                this.LJJIJIL = iArr[1];
            }
            ComponentCallbacks2 componentCallbacks2 = this.LJJIIZ;
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            if (componentCallbacks2 instanceof LifecycleOwner) {
                lifecycleOwner = (LifecycleOwner) componentCallbacks2;
            } else {
                lifecycleOwner = null;
            }
            BreakPointConfig breakPointConfig = new BreakPointConfig(lifecycleOwner);
            breakPointConfig.setOrientation(1);
            OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.0hWH
                @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                public final void onChange(BreakPointUpdate windowSizeWithPageSize) {
                    long j;
                    Intrinsics.checkNotNullParameter(windowSizeWithPageSize, "windowSizeWithPageSize");
                    DuxPopover duxPopover = this.a;
                    View view2 = duxPopover.LJJIJ;
                    if (view2 != null) {
                        if (view2.getId() == R.id.gdn) {
                            j = 200;
                        } else {
                            j = 0;
                        }
                        TimonTransmit.android_view_View_postDelayed(view2, new Runnable(view2, windowSizeWithPageSize, this) { // from class: X.0hWG
                            public CallbackRunnable _d_p;
                            public final /* synthetic */ View b;
                            public final /* synthetic */ BreakPointUpdate c;

                            @Override // java.lang.Runnable
                            public final void run() {
                                int[] iArr2;
                                int i3;
                                int i4;
                                int i5;
                                Object objCreateFailure;
                                int i6;
                                int i7;
                                DuxPopover duxPopover2 = this.a;
                                int[] iArr3 = duxPopover2.LJJIJIIJI;
                                int i8 = 0;
                                if (iArr3 != null && iArr3.length == 2 && (iArr2 = duxPopover2.LJJIJIIJIL) != null && iArr2.length == 2) {
                                    int[] iArr4 = new int[2];
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.b, iArr4);
                                    int i9 = iArr4[0];
                                    int[] iArr5 = this.a.LJJIJIIJI;
                                    if (iArr5 != null) {
                                        i3 = iArr5[0];
                                    } else {
                                        i3 = 0;
                                    }
                                    int i10 = i9 - i3;
                                    int i11 = iArr4[1];
                                    if (iArr5 != null) {
                                        i4 = iArr5[1];
                                    } else {
                                        i4 = 0;
                                    }
                                    int i12 = i11 - i4;
                                    if (this.b.getId() == R.id.fm__res_0x7f0a28c6) {
                                        int iDp2px = (int) DuxUnitExtensionKt.dp2px(this.c.getPageSize().getWidth() - this.c.getPageSize().getHeight());
                                        int i13 = iArr4[1];
                                        DuxPopover duxPopover3 = this.a;
                                        int i14 = i13 - duxPopover3.LJJIJIL;
                                        int[] iArr6 = duxPopover3.LJJIJIIJIL;
                                        if (iArr6 != null) {
                                            i6 = iArr6[0];
                                        } else {
                                            i6 = 0;
                                        }
                                        int i15 = i6 + iDp2px;
                                        if (iArr6 != null) {
                                            i7 = iArr6[1];
                                        } else {
                                            i7 = 0;
                                        }
                                        int i16 = i7 + i14;
                                        if (i15 > 0) {
                                            try {
                                                duxPopover3.update(i15, i16, -1, -1);
                                                Result.m1866constructorimpl(Unit.INSTANCE);
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.b.du.pop.DuxPopover$initPopoverBreakPointListener$1$1$onChange$1$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                                            }
                                        }
                                        DuxPopover duxPopover4 = this.a;
                                        duxPopover4.LJJIJIL = iArr4[1];
                                        duxPopover4.LJJIJIIJIL = new int[]{i15, i16};
                                        return;
                                    }
                                    if (this.c.getPageSize().getWidth() <= this.c.getPageSize().getHeight() || (i10 >= 0 && i12 <= 0)) {
                                        if (this.c.getPageSize().getWidth() <= this.c.getPageSize().getHeight() && (i10 > 0 || i12 < 0)) {
                                            return;
                                        }
                                        DuxPopover duxPopover5 = this.a;
                                        int[] iArr7 = duxPopover5.LJJIJIIJIL;
                                        if (iArr7 != null) {
                                            i5 = iArr7[0];
                                        } else {
                                            i5 = 0;
                                        }
                                        int i17 = i5 + i10;
                                        if (iArr7 != null) {
                                            i8 = iArr7[1];
                                        }
                                        try {
                                            duxPopover5.update(i17, i8 + i12, -1, -1);
                                            objCreateFailure = Unit.INSTANCE;
                                            Result.m1866constructorimpl(objCreateFailure);
                                        } catch (Throwable th2) {
                                            CatcherTrace.reportThrowable(th2, "c.b.du.pop.DuxPopover$initPopoverBreakPointListener$1$1$onChange$1$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                            objCreateFailure = ResultKt.createFailure(th2);
                                            Result.m1866constructorimpl(objCreateFailure);
                                        }
                                        Result.m1865boximpl(objCreateFailure);
                                    }
                                }
                            }
                        }, j);
                    }
                }
            };
            duxWindowAdaptManager.getClass();
            this.LJJJJJ = DuxWindowAdaptManager.LIZ(breakPointConfig, onBreakPointChangeListener);
        }
    }

    public final void show(View view, int i, boolean z) {
        int measuredWidth;
        int iLIZ = C1222060hnV.LIZ(i);
        if (!this.LJJIIZ.isFinishing() && view != null && view.getWindowToken() != null) {
            view.getMeasuredHeight();
            view.getMeasuredWidth();
            TimonTransmit.android_view_View_removeCallbacks(getContentView(), this.LJJJJJL);
            this.LIZ = iLIZ;
            DuxPopoverLayout duxPopoverLayout = this.LJJIFFI;
            DuxPopoverLayout duxPopoverLayout2 = null;
            if (duxPopoverLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
                duxPopoverLayout = null;
            }
            this.LJJIIJ = duxPopoverLayout.getPadding();
            if (!isShowing()) {
                int iLJIIJ = LJIIJ(iLIZ);
                LJIILIIL();
                if (z) {
                    if (iLIZ != 48 && iLIZ != 80) {
                        measuredWidth = LJIIIZ();
                    } else {
                        measuredWidth = getMeasuredWidth();
                    }
                    this.LIZIZ = measuredWidth / 2.0f;
                } else if (!this.LJIILJJIL) {
                    this.LIZJ += this.LJJIIJ;
                    this.LJIILJJIL = true;
                }
                DuxPopoverLayout duxPopoverLayout3 = this.LJJIFFI;
                if (duxPopoverLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
                } else {
                    duxPopoverLayout2 = duxPopoverLayout3;
                }
                duxPopoverLayout2.f7514m = this.LIZIZ + this.LIZJ;
                duxPopoverLayout2.n = iLJIIJ;
                int iLIZ2 = C1222060hnV.LIZ(iLIZ);
                int[] iArr = new int[2];
                if (this.LJIJ) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                }
                int[] iArrLJ = LJ(this, z, iLIZ2, view.getMeasuredWidth(), view.getMeasuredHeight());
                if (this.LJIL) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(this, view, iArrLJ[0], iArrLJ[1] - view.getMeasuredHeight(), 0);
                } else if (this.LJJJJIZL) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this, view, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), iArr[1] + iArrLJ[1]);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this, view, 0, iArr[0] + iArrLJ[0], iArr[1] + iArrLJ[1]);
                }
                this.LJJIII = false;
                if (this.LJIIJ > 0) {
                    TimonTransmit.android_view_View_postDelayed(getContentView(), this.LJJJJJL, this.LJIIJ);
                    return;
                }
                return;
            }
            LIZJ(this);
        }
    }

    public final void LJIJ(View view, int i, float f, int i2) {
        int iLIZ = C1222060hnV.LIZ(i);
        if (iLIZ == 48 || iLIZ == 80) {
            this.LJIIIIZZ = i2;
        }
        this.LIZJ = f;
        show(view, iLIZ, false);
    }

    @Override // android.widget.PopupWindow
    public final void showAsDropDown(View view, int i, int i2, int i3) {
        int iLIZ = C1222060hnV.LIZ(i3);
        LJIIL(i, i2, view);
        try {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                LIZ(this, view, i, i2, iLIZ);
            } else {
                ModalEventMonitor.record(2, DuxPopover.class.getName());
                if (C1261570ipE.LIZIZ()) {
                    C851540XLx.LIZIZ(this, view);
                }
                LIZ(this, view, i, i2, iLIZ);
                PopupWindowLeakHelper.INSTANCE.tryRegisterPopupOwner(this);
            }
            this.LJJIII = false;
            LIZLLL(true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.du.pop.dux3", "sasdrodow1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.widget.PopupWindow
    public final void showAtLocation(View anchor, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        int iLIZ = C1222060hnV.LIZ(i);
        LJIIL(i2, i3, anchor);
        try {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                LIZIZ(this, anchor, iLIZ, i2, i3);
            } else {
                ModalEventMonitor.record(2, DuxPopover.class.getName());
                if (C1261570ipE.LIZIZ()) {
                    C851540XLx.LIZJ(this, anchor);
                }
                LIZIZ(this, anchor, iLIZ, i2, i3);
                PopupWindowLeakHelper.INSTANCE.tryRegisterPopupOwner(this);
            }
            this.LJJIII = false;
            LIZLLL(true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.du.pop.dux3", "satloc1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(android.view.View r11, int r12, boolean r13, android.graphics.Rect r14) {
        /*
            Method dump skipped, instructions count: 535
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.dux.popover.DuxPopover.LJII(android.view.View, int, boolean, android.graphics.Rect):void");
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

    public final void LJIILL(float f, int i, int i2, int i3, View anchor) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        int iLIZ = C1222060hnV.LIZ(i);
        try {
            this.LIZ = iLIZ;
            this.LIZJ = f;
            DuxPopoverLayout duxPopoverLayout = this.LJJIFFI;
            if (duxPopoverLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDuxBubbleLayout");
                duxPopoverLayout = null;
            }
            int iLJIIJ = LJIIJ(iLIZ);
            duxPopoverLayout.f7514m = this.LIZIZ + this.LIZJ;
            duxPopoverLayout.n = iLJIIJ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this, anchor, 0, i2, i3);
            if (this.LJIIJ > 0) {
                TimonTransmit.android_view_View_postDelayed(getContentView(), this.LJJJJJL, this.LJIIJ);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.du.pop.dux3", "popatloc1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static int[] LJ(DuxPopover duxPopover, boolean z, int i, int i2, int i3) {
        int iLJIIIZ;
        int iLJIIIZ2;
        int measuredWidth;
        int measuredWidth2;
        int[] iArr = new int[2];
        if (duxPopover.LJIILLIIL && !z) {
            int iLIZ = C1222060hnV.LIZ(duxPopover.LIZ);
            if (iLIZ != 3 && iLIZ != 5) {
                if (iLIZ == 48 || iLIZ == 80) {
                    duxPopover.LJIIIIZZ -= duxPopover.LJI();
                }
            } else {
                duxPopover.LJIIIZ -= duxPopover.LJI();
            }
        }
        int iLIZ2 = C1222060hnV.LIZ(i);
        if (iLIZ2 != 3) {
            if (iLIZ2 != 5) {
                if (iLIZ2 != 48) {
                    if (iLIZ2 == 80) {
                        if (z) {
                            measuredWidth2 = (i2 - duxPopover.getMeasuredWidth()) / 2;
                        } else {
                            measuredWidth2 = 0;
                        }
                        iArr[0] = duxPopover.LJIIIIZZ + measuredWidth2;
                        iArr[1] = duxPopover.LJIIIZ + i3;
                    }
                    return iArr;
                }
                if (z) {
                    measuredWidth = (i2 - duxPopover.getMeasuredWidth()) / 2;
                } else {
                    measuredWidth = 0;
                }
                iArr[0] = duxPopover.LJIIIIZZ + measuredWidth;
                iArr[1] = (-duxPopover.LJIIIZ()) + duxPopover.LJIIIZ;
                return iArr;
            }
            if (z) {
                iLJIIIZ2 = (i3 - duxPopover.LJIIIZ()) / 2;
            } else {
                iLJIIIZ2 = 0;
            }
            iArr[0] = duxPopover.LJIIIIZZ + i2;
            iArr[1] = duxPopover.LJIIIZ + iLJIIIZ2;
            return iArr;
        }
        if (z) {
            iLJIIIZ = (i3 - duxPopover.LJIIIZ()) / 2;
        } else {
            iLJIIIZ = 0;
        }
        iArr[0] = duxPopover.LJIIIIZZ - duxPopover.getMeasuredWidth();
        iArr[1] = duxPopover.LJIIIZ + iLJIIIZ;
        return iArr;
    }

    public final void show(View view, int i, boolean z, float f, int i2, int i3) {
        int iLIZ = C1222060hnV.LIZ(i);
        this.LJIIIIZZ = i2;
        this.LJIIIZ = i3;
        this.LIZJ = f;
        show(view, iLIZ, z);
    }
}
