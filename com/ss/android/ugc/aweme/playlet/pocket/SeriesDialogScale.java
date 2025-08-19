package com.ss.android.ugc.aweme.playlet.pocket;

import X.C0LUT;
import Y.AUListenerS192S0100000_4;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.container.util.ResUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.ContentConsumptionViewHolderDelegate;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesDialogScale;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SeriesDialogScale {
    public OnShowHeightChangeListener LIZ;
    public final int LIZIZ;
    public VideoItemParams LIZJ;
    public Function0<? extends Aweme> LIZLLL;
    public boolean LJ;

    public SeriesDialogScale() {
        int dpInt;
        if (C0LUT.LIZ) {
            dpInt = (int) (ResUtil.INSTANCE.getScreenHeight() * 0.75d);
        } else {
            dpInt = UtilityKotlinExtentionsKt.getDpInt(535);
        }
        this.LIZIZ = dpInt;
    }

    public final boolean LIZJ() {
        String aid;
        Aweme aweme;
        Aweme awemeInvoke;
        Function0<? extends Aweme> function0 = this.LIZLLL;
        String aid2 = null;
        if (function0 != null && (awemeInvoke = function0.invoke()) != null) {
            aid = awemeInvoke.getAid();
        } else {
            aid = null;
        }
        VideoItemParams videoItemParams = this.LIZJ;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid2 = aweme.getAid();
        }
        return Intrinsics.areEqual(aid, aid2);
    }

    public final void LIZLLL(float f) {
        OnShowHeightChangeListener onShowHeightChangeListener;
        if (!Float.isNaN(f) && LIZJ() && (onShowHeightChangeListener = this.LIZ) != null) {
            int i = this.LIZIZ;
            onShowHeightChangeListener.onShowHeightChange(i * (1 + f), i);
        }
    }

    public final void LIZ(Dialog dialog) {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        try {
            if (this.LJ) {
                this.LJ = false;
            } else if (LIZJ() && dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "alpha", 1.0f, 0.97f);
                objectAnimatorOfFloat.setDuration(150L);
                objectAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(this, 138));
                objectAnimatorOfFloat.start();
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.poc.ser22", "dis", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LIZIZ(float f, boolean z) {
        OnShowHeightChangeListener onShowHeightChangeListener = this.LIZ;
        if (onShowHeightChangeListener == null) {
            return;
        }
        if (z) {
            int i = this.LIZIZ;
            onShowHeightChangeListener.onShowHeightChange((1 - f) * i, i);
        } else {
            int i2 = this.LIZIZ;
            onShowHeightChangeListener.onShowHeightChange(f * i2, i2);
        }
    }

    public final void LJ(VideoItemParams videoItemParams, final Dialog dialog) {
        OnShowHeightChangeListener onShowHeightChangeListener;
        if (videoItemParams != null && !IPadCommonServiceDelegate.INSTANCE.isPad()) {
            this.LIZJ = videoItemParams;
            ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate = videoItemParams.mContentConsumptionViewHolderDelegate;
            if (contentConsumptionViewHolderDelegate != null) {
                onShowHeightChangeListener = contentConsumptionViewHolderDelegate.getOnShowHeightChangeListener(AFLambdaS391S0000000_33.get$arr$(230));
            } else {
                onShowHeightChangeListener = null;
            }
            this.LIZ = onShowHeightChangeListener;
            if (dialog != null) {
                dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.08GE
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        Window window;
                        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                        SeriesDialogScale seriesDialogScale = this.a;
                        Dialog dialog2 = dialog;
                        if (seriesDialogScale.LIZJ() && dialog2 != null && (window = dialog2.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "alpha", 0.97f, 1.0f);
                            objectAnimatorOfFloat.setDuration(150L);
                            objectAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(seriesDialogScale, 139));
                            objectAnimatorOfFloat.start();
                        }
                    }
                });
            }
        }
    }

    public final void LJFF(Dialog dialog, Function0 function0) {
        VideoItemParams videoItemParams;
        OnShowHeightChangeListener onShowHeightChangeListener;
        ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate;
        if (dialog != null && dialog.isShowing()) {
            VideoItemParams videoItemParams2 = this.LIZJ;
            Unit unit = null;
            if (function0 != null) {
                videoItemParams = (VideoItemParams) function0.invoke();
            } else {
                videoItemParams = null;
            }
            this.LIZJ = videoItemParams;
            if (videoItemParams != null && (contentConsumptionViewHolderDelegate = videoItemParams.mContentConsumptionViewHolderDelegate) != null) {
                onShowHeightChangeListener = contentConsumptionViewHolderDelegate.getOnShowHeightChangeListener(AFLambdaS391S0000000_33.get$arr$(231));
            } else {
                onShowHeightChangeListener = null;
            }
            this.LIZ = onShowHeightChangeListener;
            if (videoItemParams2 == null) {
                Lazy lazy = PlayletScaleFixSetting.LIZ;
                if (((Boolean) PlayletScaleFixSetting.LIZ.getValue()).booleanValue()) {
                    try {
                        OnShowHeightChangeListener onShowHeightChangeListener2 = this.LIZ;
                        if (onShowHeightChangeListener2 != null) {
                            int i = this.LIZIZ;
                            onShowHeightChangeListener2.onShowHeightChange(i, i);
                            unit = Unit.INSTANCE;
                        }
                        Result.m1866constructorimpl(unit);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.poc.ser22", "u", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
        }
    }
}
