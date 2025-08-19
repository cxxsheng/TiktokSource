package com.ss.android.ugc.aweme.tools.moment.smartvideo.custom.ui;

import X.AbstractViewOnClickListenerC693200R0x;
import X.C1473905j4;
import X.C513200Jxj;
import X.C757230TgM;
import X.C757240TgN;
import X.C757260TgP;
import Y.ACListenerS55S0100000_18;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.tools.moment.smartvideo.custom.UploadLoadingActivity;
import com.ss.android.ugc.aweme.tools.moment.smartvideo.custom.ui.UploadLoadingNewUIDelegate;
import com.ss.android.ugc.aweme.tools.moment.smartvideo.utils.MomentMobHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public final class UploadLoadingNewUIDelegate {
    public final UploadLoadingActivity LIZ;
    public View LIZIZ;
    public ObjectAnimator LIZJ;
    public final C757230TgM LIZLLL;
    public ScheduledFuture<?> LJ;
    public ScheduledFuture<?> LJFF;
    public ScheduledFuture<?> LJI;
    public final int LJII;

    public final void LIZ() {
        this.LIZ.overridePendingTransition(0, 0);
    }

    public final void LIZIZ() {
        View view = this.LIZIZ;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dwp), new AbstractViewOnClickListenerC693200R0x() { // from class: X.0TgG
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view3) {
                String str;
                int i;
                this.d.LIZ.w4();
                ShortVideoContext shortVideoContext = this.d.LIZ.o;
                String shootWay = null;
                if (shortVideoContext != null) {
                    str = shortVideoContext.F;
                    EditReportModel editReportModel = shortVideoContext.getEditReportModel();
                    if (editReportModel != null) {
                        shootWay = editReportModel.getShootWay();
                    }
                } else {
                    str = null;
                }
                String stringExtra = this.d.LIZ.getIntent().getStringExtra("ai_upload_entrance");
                if (this.d.LIZ.E4().size() > 1) {
                    i = 1;
                } else {
                    i = 0;
                }
                MomentMobHelper.LJFF(str, i, shootWay, stringExtra, C677710QbO.LIZ(this.d.LIZ.E.getFirst().intValue(), this.d.LIZ.E.getSecond().intValue(), 0), this.d.LIZ.E.getFirst().intValue(), this.d.LIZ.E.getSecond().intValue(), this.d.LIZ.getIntent().getStringExtra("key_previous_page"), this.d.LIZ.getIntent().getStringExtra("enter_from"));
            }
        });
        View view3 = this.LIZIZ;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        } else {
            view2 = view3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.v6h), new ACListenerS55S0100000_18(this, 28));
    }

    public final void LIZJ() {
        this.LIZ.B4().b.observe(this.LIZ, new C513200Jxj(new ALambdaS902S0100000_18(this, 915)));
        this.LIZ.B4().d.observe(this.LIZ, new C513200Jxj(new ALambdaS902S0100000_18(this, 916)));
    }

    public final void LJI() {
        ScheduledFuture<?> scheduledFuture = this.LJ;
        ObjectAnimator objectAnimator = null;
        if (scheduledFuture == null) {
            Intrinsics.throwUninitializedPropertyAccessException("firstScheduledFuture");
            scheduledFuture = null;
        }
        scheduledFuture.cancel(true);
        ScheduledFuture<?> scheduledFuture2 = this.LJFF;
        if (scheduledFuture2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("secondScheduledFuture");
            scheduledFuture2 = null;
        }
        scheduledFuture2.cancel(true);
        ScheduledFuture<?> scheduledFuture3 = this.LJI;
        if (scheduledFuture3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("thirdScheduledFuture");
            scheduledFuture3 = null;
        }
        scheduledFuture3.cancel(true);
        ObjectAnimator objectAnimator2 = this.LIZJ;
        if (objectAnimator2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressAnimator");
        } else {
            objectAnimator = objectAnimator2;
        }
        objectAnimator.cancel();
    }

    public final void LIZLLL() {
        final int iLIZ = this.LIZLLL.LIZ();
        ScheduledExecutorService scheduledExecutor = ThreadPoolHelper.getScheduledExecutor();
        Runnable runnable = new Runnable() { // from class: X.0TgJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.LIZ.r < iLIZ) {
                    UploadLoadingNewUIDelegate uploadLoadingNewUIDelegate = this;
                    UploadLoadingActivity uploadLoadingActivity = uploadLoadingNewUIDelegate.LIZ;
                    uploadLoadingActivity.r++;
                    TimonTransmit.android_app_Activity_runOnUiThread(uploadLoadingNewUIDelegate.LIZ, new RunnableC757190TgI(uploadLoadingActivity.r, uploadLoadingNewUIDelegate));
                }
            }
        };
        long jLIZIZ = this.LIZLLL.LIZIZ();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ScheduledFuture<?> scheduledFutureScheduleAtFixedRate = scheduledExecutor.scheduleAtFixedRate(runnable, 0L, jLIZIZ, timeUnit);
        Intrinsics.checkNotNullExpressionValue(scheduledFutureScheduleAtFixedRate, "scheduleAtFixedRate(...)");
        this.LJ = scheduledFutureScheduleAtFixedRate;
        final int iLIZJ = this.LIZLLL.LIZJ();
        ScheduledFuture<?> scheduledFutureScheduleAtFixedRate2 = ThreadPoolHelper.getScheduledExecutor().scheduleAtFixedRate(new Runnable() { // from class: X.0TgK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (iLIZ <= this.LIZ.r && this.LIZ.r < iLIZJ) {
                    UploadLoadingNewUIDelegate uploadLoadingNewUIDelegate = this;
                    UploadLoadingActivity uploadLoadingActivity = uploadLoadingNewUIDelegate.LIZ;
                    uploadLoadingActivity.r++;
                    TimonTransmit.android_app_Activity_runOnUiThread(uploadLoadingNewUIDelegate.LIZ, new RunnableC757190TgI(uploadLoadingActivity.r, uploadLoadingNewUIDelegate));
                }
            }
        }, 0L, this.LIZLLL.LIZLLL(), timeUnit);
        Intrinsics.checkNotNullExpressionValue(scheduledFutureScheduleAtFixedRate2, "scheduleAtFixedRate(...)");
        this.LJFF = scheduledFutureScheduleAtFixedRate2;
        final int iLJ = this.LIZLLL.LJ() - 1;
        ScheduledFuture<?> scheduledFutureScheduleAtFixedRate3 = ThreadPoolHelper.getScheduledExecutor().scheduleAtFixedRate(new Runnable() { // from class: X.0TgL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (iLIZJ <= this.LIZ.r && this.LIZ.r < iLJ) {
                    UploadLoadingNewUIDelegate uploadLoadingNewUIDelegate = this;
                    UploadLoadingActivity uploadLoadingActivity = uploadLoadingNewUIDelegate.LIZ;
                    uploadLoadingActivity.r++;
                    TimonTransmit.android_app_Activity_runOnUiThread(uploadLoadingNewUIDelegate.LIZ, new RunnableC757190TgI(uploadLoadingActivity.r, uploadLoadingNewUIDelegate));
                }
            }
        }, 0L, this.LIZLLL.LJFF(), timeUnit);
        Intrinsics.checkNotNullExpressionValue(scheduledFutureScheduleAtFixedRate3, "scheduleAtFixedRate(...)");
        this.LJI = scheduledFutureScheduleAtFixedRate3;
    }

    public final void LJ() {
        String strLJI;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.LIZ.getWindow());
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
        this.LIZIZ = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View view = null;
        ViewGroup.LayoutParams layoutParams = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.e2__res_0x7f0a2500).getLayoutParams();
        layoutParams.height = UIUtils.getScreenHeight(this.LIZ) / 3;
        View view2 = this.LIZIZ;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.e2__res_0x7f0a2500), layoutParams);
        View view3 = this.LIZIZ;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view3 = null;
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._0mg_res_0x7f0aad5c)).setText(this.LIZLLL.LJIIIIZZ());
        View view4 = this.LIZIZ;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view4 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._0mg_res_0x7f0aad5c);
        View view5 = this.LIZIZ;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view5 = null;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setContentDescription(((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._0mg_res_0x7f0aad5c)).getText());
        View view6 = this.LIZIZ;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view6 = null;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.fv4);
        Keva keva = C757260TgP.LIZ;
        if (keva.getBoolean("is_first_in_one_key_mv", true)) {
            keva.storeBoolean("is_first_in_one_key_mv", false);
            strLJI = this.LIZLLL.LJII();
        } else {
            strLJI = this.LIZLLL.LJI();
        }
        textView.setText(strLJI);
        View view7 = this.LIZIZ;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view7 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.fv4);
        View view8 = this.LIZIZ;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view8 = null;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setContentDescription(((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.fv4)).getText());
        View view9 = this.LIZIZ;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view9 = null;
        }
        C1473905j4.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.dwp));
        View view10 = this.LIZIZ;
        if (view10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view10 = null;
        }
        C1473905j4.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.v6h));
        View view11 = this.LIZIZ;
        if (view11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view11 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view11, R.id.r2x).setVisibility(8);
        View view12 = this.LIZIZ;
        if (view12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view12 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view12, R.id.e3b).setVisibility(0);
        View view13 = this.LIZIZ;
        if (view13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        } else {
            view = view13;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pwz), "rotation", 0.0f, 360.0f);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.setDuration(666L);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setRepeatMode(1);
        objectAnimatorOfFloat.start();
        this.LIZJ = objectAnimatorOfFloat;
    }

    public UploadLoadingNewUIDelegate(UploadLoadingActivity activity) {
        C757230TgM c757230TgM;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            c757230TgM = C757240TgN.LIZ;
            C757230TgM c757230TgM2 = (C757230TgM) settingsManager.getValueSafely("one_click_filming_half_loading_config", C757230TgM.class, c757230TgM);
            if (c757230TgM2 != null) {
                c757230TgM = c757230TgM2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.mom.set1.one4", "g", "java/lang/Throwable", ProfileManager.VERSION);
            c757230TgM = C757240TgN.LIZ;
        }
        this.LIZLLL = c757230TgM;
        this.LJII = (int) UIUtils.dip2Px(72.0f);
    }

    public final void LJFF(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(uri);
        View view = this.LIZIZ;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        lightenImageRequestBuilderLIZJ.into((ISmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pwq));
        int i = this.LJII;
        lightenImageRequestBuilderLIZJ.resize(i, i);
        lightenImageRequestBuilderLIZJ.bitmapConfig(Bitmap.Config.RGB_565);
        lightenImageRequestBuilderLIZJ.display();
    }
}
