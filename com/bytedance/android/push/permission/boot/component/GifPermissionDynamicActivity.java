package com.bytedance.android.push.permission.boot.component;

import X.C0HAY;
import X.C0HZA;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C440770HAa;
import X.C451610Hga;
import X.C452390Hhq;
import X.C452400Hhr;
import X.RunnableC450650Hf2;
import Y.ACListenerS47S0100000_10;
import Y.ARunnableS149S0200000_10;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.push.permission.boot.component.GifPermissionDynamicActivity;
import com.bytedance.android.push.permission.boot.service.impl.PermissionBootEventServiceImpl;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.permission.boot.LottieAnimatorModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ThreadPlus;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import t.TimonTransmit;

/* loaded from: classes3.dex */
public class GifPermissionDynamicActivity extends Activity implements Handler.Callback {
    public static C452390Hhq b;
    public static LottieAnimatorModel c;
    public static String d;
    public static WeakReference<GifPermissionDynamicActivity> e;
    public boolean a;

    public final void LIZ() {
        Intent intent = new Intent();
        intent.setPackage(getPackageName());
        intent.setClass(this, HwBackHelperActivity.class);
        intent.setFlags(67108864);
        intent.putExtra("need_finish_self", true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent);
    }

    public final void LIZIZ() {
        if (b.LIZJ && this.a) {
            d = "user touch gif parent view";
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        C0HZA.LIZIZ("GifPermissionDynamicActivity", "onBackPressed");
        if (this.a) {
            d = "user press back";
        }
        LIZ();
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        C0HZA.LIZIZ("GifPermissionDynamicActivity", "[onDestroy]set isShowing to false");
        this.a = false;
        e = null;
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        LIZJ();
    }

    @Override // android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.com3.GifPermissionDynamicActivity", "com_bytedance_android_push_permission_boot_component_GifPermissionDynamicActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.pus.per.boo2.com3.GifPermissionDynamicActivity", "com_bytedance_android_push_permission_boot_component_GifPermissionDynamicActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final boolean LIZJ() {
        int iLIZLLL = ToolUtils.LIZLLL(C0HAY.LIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("detect user operate result:");
        sb.append(iLIZLLL);
        sb.append(" autoDismissAfterUserOpenSwitch:");
        sb.append(b.LJIIIIZZ);
        sb.append(" isShowing:");
        sb.append(this.a);
        C0HZA.LIZIZ("GifPermissionDynamicActivity", StringBuilderCache.release(sb));
        if (iLIZLLL == 1) {
            C452390Hhq c452390Hhq = b;
            if (c452390Hhq.LJII) {
                if (this.a) {
                    d = "auto back because user open switch";
                    LIZ();
                    return true;
                }
                return false;
            }
            if (c452390Hhq.LJIIIIZZ && this.a) {
                d = "auto dismiss because user open switch";
                finish();
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // android.app.Activity
    public final void finish() {
        LottieAnimatorModel lottieAnimatorModel;
        C0HZA.LIZIZ("GifPermissionDynamicActivity", "[finish]");
        if (this.a) {
            C0HZA.LIZIZ("GifPermissionDynamicActivity", "[finish]set isShowing to false");
            this.a = false;
            C440770HAa.LIZJ().LJFF(this);
            PermissionBootEventServiceImpl permissionBootEventServiceImpl = PermissionBootEventServiceImpl.LIZ;
            String str = d;
            permissionBootEventServiceImpl.getClass();
            ThreadPlus.runOnChildThread(new RunnableC450650Hf2(str));
        }
        e = null;
        super.finish();
        C452390Hhq c452390Hhq = b;
        if ((c452390Hhq != null && c452390Hhq.LJIIJ) || ((lottieAnimatorModel = c) != null && lottieAnimatorModel.isNeedMask)) {
            overridePendingTransition(0, 0);
        }
    }

    @Override // android.app.Activity
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PermissionBootActivity#onTouchEvent:");
        sb.append(motionEvent.getAction());
        C0HZA.LIZIZ("GifPermissionDynamicActivity", StringBuilderCache.release(sb));
        return false;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PermissionBootActivity#dispatchTouchEvent:");
        sb.append(motionEvent.getAction());
        C0HZA.LIZIZ("GifPermissionDynamicActivity", StringBuilderCache.release(sb));
        LIZIZ();
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        boolean z;
        try {
            StackCarrier.replay(message);
            if (message.what == 881624) {
                z = true;
                if (!LIZJ() && this.a) {
                    C440770HAa.LIZJ().a.sendEmptyMessageDelayed(881624, b.LJIIIZ);
                }
            } else {
                z = false;
            }
            return z;
        } finally {
            StackCarrier.restore();
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, getResources().getConfiguration());
            } catch (ClassCastException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.pus.per.boo2.com3.GifPermissionDynamicActivity", "INVOKESPECIAL_com_bytedance_android_push_permission_boot_component_GifPermissionDynamicActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        d = "";
        try {
            if (b == null) {
                PermissionBootEventServiceImpl.LIZ.LJIIIZ("sGifSysPermissionPageSettingsModel is null", false);
                finish();
                return;
            }
            if (c == null) {
                PermissionBootEventServiceImpl.LIZ.LJIIIZ("sAnimatorModel is null", false);
                finish();
                return;
            }
            DisplayMetrics displayMetrics = new DisplayMetrics();
            getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            int i = displayMetrics.widthPixels;
            int i2 = displayMetrics.heightPixels;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("screenWidth:");
            sb.append(i);
            sb.append(" screenHeight:");
            sb.append(i2);
            C0HZA.LIZIZ("GifPermissionDynamicActivity", StringBuilderCache.release(sb));
            if (i > i2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("cur page is landscape mode,");
                sb2.append(b.LJI);
                C0HZA.LIZIZ("GifPermissionDynamicActivity", StringBuilderCache.release(sb2));
                if (!b.LJI) {
                    PermissionBootEventServiceImpl permissionBootEventServiceImpl = PermissionBootEventServiceImpl.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("cur is landscape mode,display_size:");
                    sb3.append(i);
                    sb3.append("x");
                    sb3.append(i2);
                    permissionBootEventServiceImpl.LJIIIZ(StringBuilderCache.release(sb3), false);
                    finish();
                    return;
                }
            }
            C452400Hhr c452400Hhr = b.LJIIJJI;
            float f = c452400Hhr.LIZ;
            float f2 = c452400Hhr.LIZIZ;
            float f3 = c452400Hhr.LIZJ;
            float f4 = c452400Hhr.LIZLLL;
            float f5 = c452400Hhr.LJ;
            Display defaultDisplay = getWindowManager().getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            int i3 = point.y;
            int i4 = displayMetrics.heightPixels;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("useful_h:");
            sb4.append(i4);
            sb4.append(" total_h:");
            sb4.append(i3);
            C0HZA.LIZIZ("GifPermissionDynamicActivity", StringBuilderCache.release(sb4));
            if (i4 > i3) {
                float f6 = ((int) (((i4 - i3) / getResources().getDisplayMetrics().density) + 0.5f)) + f4;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("update checkBoxMarginTopDp from ");
                sb5.append(f4);
                sb5.append(" to ");
                sb5.append(f6);
                sb5.append(" because useful_h > total_h");
                C0HZA.LIZIZ("GifPermissionDynamicActivity", StringBuilderCache.release(sb5));
                f4 = f6;
            }
            int iLIZ = (i - C451610Hga.LIZ(this, f3)) - (C451610Hga.LIZ(this, f) / 2);
            int iLIZ2 = C451610Hga.LIZ(this, (f4 + f2) - f5);
            Window window = getWindow();
            WindowManager.LayoutParams attributes = window.getAttributes();
            window.setGravity(48);
            int i5 = i2 - iLIZ2;
            attributes.height = i5;
            attributes.width = i;
            attributes.y = iLIZ2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 32, 32);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0100);
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.k2u);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
            try {
                viewGroup.setBackgroundColor(0);
                layoutParams.width = i;
                layoutParams.height = i5 - 3;
                LottieAnimatorModel lottieAnimatorModel = c;
                float f7 = (i * 1.0f) / lottieAnimatorModel.virtualWidth;
                int i6 = (int) (((i - iLIZ) - ((lottieAnimatorModel.width * f7) / 2.0f)) - (lottieAnimatorModel.offsetX * f7));
                int i7 = (int) (lottieAnimatorModel.offsetY * f7);
                LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.khi);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) lottieAnimationView.getLayoutParams();
                try {
                    LottieAnimatorModel lottieAnimatorModel2 = c;
                    try {
                        layoutParams2.width = (int) (lottieAnimatorModel2.width * f7);
                        layoutParams2.height = (int) (lottieAnimatorModel2.height * f7);
                        layoutParams2.setMargins(0, i7, i6, 0);
                        lottieAnimationView.setAnimationFromUrl(c.url);
                        lottieAnimationView.setRepeatCount(c.repeatCount);
                        if (!TextUtils.isEmpty(c.imageUrl)) {
                            int iLIZ3 = C451610Hga.LIZ(this, (c.imageOffsetY * f7) + (f5 * 2.0f));
                            final ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.mu3);
                            imageView.setVisibility(0);
                            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) imageView.getLayoutParams();
                            layoutParams3.gravity = 1;
                            LottieAnimatorModel lottieAnimatorModel3 = c;
                            layoutParams3.width = (int) (lottieAnimatorModel3.imageWidth * f7);
                            layoutParams3.height = (int) (lottieAnimatorModel3.imageHeight * f7);
                            layoutParams3.setMargins(0, iLIZ3, 0, 0);
                            final String str = c.imageUrl;
                            if (!TextUtils.isEmpty(str)) {
                                ThreadPlus.submitRunnable(new Runnable() { // from class: X.0Hhb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        String str2 = str;
                                        ImageView imageView2 = imageView;
                                        Bitmap bitmapDownloadImage = PushServiceManager.get().getIPushNotificationService().downloadImage(str2);
                                        if (bitmapDownloadImage != null) {
                                            TimonTransmit.android_view_View_post(imageView2, new ARunnableS149S0200000_10(imageView2, bitmapDownloadImage, 9));
                                        }
                                    }
                                });
                            }
                        }
                        try {
                            if (c.isNeedMask) {
                                float f8 = f5 * 0.5f;
                                if (f8 == 0.0f) {
                                    f8 = f2 * 0.5f;
                                }
                                WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(0, C451610Hga.LIZ(this, f4), 2, 8, -2);
                                layoutParams4.gravity = 48;
                                layoutParams4.width = i;
                                layoutParams4.height = C451610Hga.LIZ(this, f4 - f8);
                                ImageView imageView2 = new ImageView(this);
                                WindowManager windowManager = getWindowManager();
                                WindowViewHook.onWindowViewAdded(new Object[]{imageView2, layoutParams4});
                                windowManager.addView(imageView2, layoutParams4);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS47S0100000_10(this, 14));
                                WindowManager.LayoutParams layoutParams5 = new WindowManager.LayoutParams(0, 0, 2, 8, -2);
                                layoutParams5.gravity = 8388659;
                                layoutParams5.width = C451610Hga.LIZ(this, f3) / 2;
                                float f9 = f2 + (f8 * 2.0f);
                                layoutParams5.height = C451610Hga.LIZ(this, f9);
                                layoutParams5.y = layoutParams4.height;
                                ImageView imageView3 = new ImageView(this);
                                WindowManager windowManager2 = getWindowManager();
                                WindowViewHook.onWindowViewAdded(new Object[]{imageView3, layoutParams5});
                                windowManager2.addView(imageView3, layoutParams5);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS47S0100000_10(this, 15));
                                WindowManager.LayoutParams layoutParams6 = new WindowManager.LayoutParams(0, 0, 2, 8, -2);
                                layoutParams6.gravity = 8388661;
                                layoutParams6.width = C451610Hga.LIZ(this, f3) / 2;
                                layoutParams6.height = C451610Hga.LIZ(this, f9);
                                layoutParams6.y = layoutParams4.height;
                                ImageView imageView4 = new ImageView(this);
                                WindowManager windowManager3 = getWindowManager();
                                WindowViewHook.onWindowViewAdded(new Object[]{imageView4, layoutParams6});
                                windowManager3.addView(imageView4, layoutParams6);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView4, new ACListenerS47S0100000_10(this, 16));
                                View viewCom_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.b60);
                                viewCom_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById.setVisibility(0);
                                int i8 = (layoutParams5.y + layoutParams5.height) - iLIZ2;
                                FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) viewCom_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById.getLayoutParams();
                                layoutParams7.width = i;
                                layoutParams7.height = i2 - (layoutParams5.y + layoutParams5.height);
                                layoutParams7.setMargins(0, i8, 0, 0);
                                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060d27);
                                try {
                                    if (!TextUtils.isEmpty(c.maskColor)) {
                                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c.maskColor);
                                    } else if (!TextUtils.isEmpty(b.LJIIJJI.LJFF)) {
                                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(b.LJIIJJI.LJFF);
                                    }
                                } catch (Exception e3) {
                                    try {
                                        CatcherTrace.reportThrowable(e3, "c.b.a.pus.per.boo2.com3.GifPermissionDynamicActivity", "oc", "java/lang/Exception", ProfileManager.VERSION);
                                        C0HZA.LIZIZ("GifPermissionDynamicActivity", "parse background color failed");
                                    } catch (Throwable th) {
                                        th = th;
                                        CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.com3.GifPermissionDynamicActivity", "oc", "java/lang/Throwable", ProfileManager.VERSION);
                                        C0HZA.LJFF("GifPermissionDynamicActivity", "exception in banner,finish self ", th);
                                        PermissionBootEventServiceImpl permissionBootEventServiceImpl2 = PermissionBootEventServiceImpl.LIZ;
                                        StringBuilder sb6 = StringBuilderCache.get();
                                        sb6.append("exception:");
                                        sb6.append(th.getLocalizedMessage());
                                        permissionBootEventServiceImpl2.LJIIIZ(StringBuilderCache.release(sb6), false);
                                        finish();
                                        return;
                                    }
                                }
                                imageView2.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                                imageView3.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                                imageView4.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                                viewCom_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                            }
                            PermissionBootEventServiceImpl.LIZ.LJIIIZ("success", true);
                            C0HZA.LIZIZ("GifPermissionDynamicActivity", "[onCreate]set isShowing to true");
                            this.a = true;
                            e = new WeakReference<>(this);
                            long j = b.LIZIZ;
                            if (j > 0) {
                                TimonTransmit.android_view_View_postDelayed(viewGroup, new Runnable() { // from class: X.0Hht
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        GifPermissionDynamicActivity gifPermissionDynamicActivity = this.a;
                                        if (gifPermissionDynamicActivity.a) {
                                            GifPermissionDynamicActivity.d = "max show duration";
                                            gifPermissionDynamicActivity.finish();
                                        }
                                    }
                                }, j);
                            }
                            C452390Hhq c452390Hhq = b;
                            if (c452390Hhq.LJII || c452390Hhq.LJIIIIZZ) {
                                C440770HAa.LIZJ().LIZ(this);
                                C440770HAa.LIZJ().a.sendEmptyMessageDelayed(881624, b.LJIIIZ);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
