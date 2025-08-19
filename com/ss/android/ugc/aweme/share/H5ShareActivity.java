package com.ss.android.ugc.aweme.share;

import X.C05VV;
import X.C05VX;
import X.C0LFF;
import X.C1261510ip8;
import X.C1261570ipE;
import X.InterfaceC543840LEl;
import android.content.DialogInterface;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.dux.toast.ToastDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.openplatform.listener.LOADINGTYPE;
import com.ss.android.ugc.aweme.share.H5ShareActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public final class H5ShareActivity extends OpenPlatformShareRealActivity {
    public PopupToast k;
    public C05VV l;

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.share.OpenPlatformShareRealActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.share.OpenPlatformShareRealActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sha.H5ShareActivity", "com_ss_android_ugc_aweme_share_H5ShareActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sha.H5ShareActivity", "com_ss_android_ugc_aweme_share_H5ShareActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.share.OpenPlatformShareRealActivity
    public final void X3(final C0LFF shareData) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        shareData.LJII.observe(this, new C05VX(new ALambdaS886S0100000_2(this, 346)));
        shareData.LJJLIIIIJ = new InterfaceC543840LEl() { // from class: X.05ll
            @Override // X.InterfaceC543840LEl
            public final void onFinish() {
                shareData.LJJLIIIIJ = null;
            }

            @Override // X.InterfaceC543840LEl
            public final void onStart(final int i) {
                final H5ShareActivity h5ShareActivity = this.LIZ;
                TimonTransmit.android_app_Activity_runOnUiThread(h5ShareActivity, new Runnable() { // from class: X.05lm
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Type inference failed for: r0v4, types: [X.05lp] */
                    @Override // java.lang.Runnable
                    public final void run() {
                        ToastDialog toastDialog;
                        int i2 = i;
                        if (i2 == LOADINGTYPE.DOUBLE_BALL.ordinal()) {
                            H5ShareActivity h5ShareActivity2 = h5ShareActivity;
                            final H5ShareActivity h5ShareActivity3 = h5ShareActivity;
                            h5ShareActivity2.k = DuxToast.showDoubleBallLoadingToast(h5ShareActivity3, "正在加载", new DuxToast.onLoadingCancelListener() { // from class: X.05lo
                                @Override // com.bytedance.dux.toast.DuxToast.onLoadingCancelListener
                                public final void LIZ(PopupToast popupToast) {
                                    popupToast.onDestroy();
                                    h5ShareActivity3.onBackPressed();
                                }
                            });
                            final H5ShareActivity h5ShareActivity4 = h5ShareActivity;
                            PopupToast popupToast = h5ShareActivity4.k;
                            if (popupToast != null && (toastDialog = popupToast.LIZLLL) != null) {
                                GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(toastDialog, new DialogInterface.OnCancelListener() { // from class: X.05ln
                                    @Override // android.content.DialogInterface.OnCancelListener
                                    public final void onCancel(DialogInterface dialogInterface) {
                                        h5ShareActivity4.onBackPressed();
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        if (i2 != LOADINGTYPE.SPINNER_PROGRESS.ordinal()) {
                            return;
                        }
                        final H5ShareActivity h5ShareActivity5 = h5ShareActivity;
                        C05VV c05vv = new C05VV(h5ShareActivity5, new DuxToast.onLoadingCancelListener() { // from class: X.05lp
                            @Override // com.bytedance.dux.toast.DuxToast.onLoadingCancelListener
                            public final void LIZ(PopupToast popupToast2) {
                                popupToast2.onDestroy();
                                h5ShareActivity5.onBackPressed();
                            }
                        });
                        c05vv.LIZLLL.setText("正在加载");
                        c05vv.LIZ.showToast();
                        DuxToast.lastShownPopup = new WeakReference<>(c05vv.LIZ);
                        h5ShareActivity5.l = c05vv;
                    }
                });
            }
        };
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), H5ShareActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
