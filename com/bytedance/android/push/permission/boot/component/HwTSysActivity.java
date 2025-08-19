package com.bytedance.android.push.permission.boot.component;

import X.C0HZA;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C440770HAa;
import X.C446330HVk;
import X.C452220HhZ;
import X.C452310Hhi;
import X.C452320Hhj;
import X.C452380Hhp;
import X.C452750HiQ;
import X.C460020Hu9;
import Y.ARunnableS346S0100000_10;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.ComponentName;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.push.permission.boot.component.HwTSysActivity;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes3.dex */
public class HwTSysActivity extends Activity implements Handler.Callback {

    /* renamed from: t, reason: collision with root package name */
    public static WeakReference<HwTSysActivity> f6998t;
    public FrameLayout a;
    public long b;
    public boolean c;
    public ImageView d;
    public boolean e;
    public AlertDialog f;
    public C452220HhZ g;
    public Bitmap h;
    public boolean i;
    public long j;
    public C452320Hhj k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public ActivityManager f6999m;
    public C452750HiQ o;
    public C452380Hhp p;
    public int q;
    public ImageView r;
    public final List<View> n = new ArrayList();
    public final AtomicBoolean s = new AtomicBoolean(false);

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return LIZIZ(message);
        } finally {
            StackCarrier.restore();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onDestroy]");
        sb.append(this);
        C0HZA.LIZIZ("HwTSysActivity", StringBuilderCache.release(sb));
    }

    @Override // android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final void LJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[dismissCustomDialog]mHasDismissed:");
        sb.append(this.s.get());
        C0HZA.LIZIZ("HwTSysActivity", StringBuilderCache.release(sb));
        if (this.s.compareAndSet(false, true)) {
            ARunnableS346S0100000_10 aRunnableS346S0100000_10 = new ARunnableS346S0100000_10(this, 28);
            if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                aRunnableS346S0100000_10.run();
            } else {
                TimonTransmit.android_view_View_post(this.a, aRunnableS346S0100000_10);
            }
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.com3.HwTSysActivity", "com_bytedance_android_push_permission_boot_component_HwTSysActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.pus.per.boo2.com3.HwTSysActivity", "com_bytedance_android_push_permission_boot_component_HwTSysActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        C0HZA.LIZIZ("HwTSysActivity", "[finish]" + this);
        AlertDialog alertDialog = this.f;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        C440770HAa.LIZJ().LJFF(this);
        WindowManager windowManager = getWindowManager();
        Iterator it = ((ArrayList) this.n).iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            try {
                WindowViewHook.onWindowViewRemoved(new Object[]{view});
                windowManager.removeView(view);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.com3.HwTSysActivity", "fin1", "java/lang/Throwable", ProfileManager.VERSION);
                C0HZA.LJFF("HwTSysActivity", "[finish]error when removeView ", th);
            }
        }
        HwBSysActivity hwBSysActivityLIZ = HwBSysActivity.LIZ();
        if (hwBSysActivityLIZ != null) {
            C0HZA.LJI("HwBSysActivity", "[setAllowFinish]");
            hwBSysActivityLIZ.d = true;
        }
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (this.c && Build.VERSION.SDK_INT >= 29 && !this.e) {
            this.e = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[startMonitorUserClick]time cost:");
            sb.append(System.currentTimeMillis() - this.b);
            sb.append(" mNeedDismissAppDialog:");
            sb.append(this.i);
            C0HZA.LIZIZ("HwTSysActivity", StringBuilderCache.release(sb));
            TimonTransmit.android_view_View_postDelayed(this.a, new Runnable() { // from class: X.0HiW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    HwTSysActivity hwTSysActivity = this.a;
                    if (hwTSysActivity.i) {
                        hwTSysActivity.LIZLLL();
                    } else {
                        hwTSysActivity.i = true;
                    }
                }
            }, this.g.LJIIIZ);
            if ((this.g.LJIILIIL & 1) == 1) {
                ActivityManager activityManager = (ActivityManager) getSystemService("activity");
                this.f6999m = activityManager;
                for (ActivityManager.RunningTaskInfo runningTaskInfo : ToolUtils.LJIJ(activityManager)) {
                    ComponentName componentName = runningTaskInfo.topActivity;
                    if (componentName != null && TextUtils.equals(componentName.getClassName(), HwTSysActivity.class.getName())) {
                        this.q = runningTaskInfo.taskId;
                        this.l = runningTaskInfo.numActivities;
                        C440770HAa.LIZJ().LIZ(this);
                        C440770HAa.LIZJ().a.sendEmptyMessageDelayed(20250102, this.g.LJIILJJIL);
                        return;
                    }
                }
            }
        }
    }

    public final void LIZLLL() {
        int dimensionPixelSize;
        AlertDialog alertDialog = this.f;
        synchronized (this) {
            WindowManager.LayoutParams attributes = alertDialog.getWindow().getAttributes();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[initSysAlertDialogPosition]alertDialogWindowW:");
            sb.append(attributes.width);
            sb.append(" alertDialogWindowH:");
            sb.append(attributes.height);
            sb.append(" alertDialogWindowX:");
            sb.append(attributes.x);
            sb.append(" alertDialogWindowY:");
            sb.append(attributes.y);
            C0HZA.LJI("HwTSysActivity", StringBuilderCache.release(sb));
            this.o.LIZJ = alertDialog.findViewById(this.k.LIZIZ);
            this.o.LIZJ.getWidth();
            this.o.LIZJ.getHeight();
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.o.LIZLLL, iArr);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[initSysAlertDialogPosition]buttonPanelX:");
            sb2.append(iArr[0]);
            sb2.append(" buttonPanelY:");
            sb2.append(iArr[1]);
            C0HZA.LIZIZ("HwTSysActivity", StringBuilderCache.release(sb2));
            C452750HiQ c452750HiQ = this.o;
            c452750HiQ.getClass();
            c452750HiQ.LJIIIZ = iArr[1];
            c452750HiQ.LJIIJ = c452750HiQ.LIZLLL.getWidth();
            C452750HiQ c452750HiQ2 = this.o;
            c452750HiQ2.LJIIJJI = c452750HiQ2.LIZLLL.getHeight();
            boolean zLIZJ = C446330HVk.LIZJ(this);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[initSysAlertDialogPosition]bottomNavigationBarShowing:");
            sb3.append(zLIZJ);
            C0HZA.LIZIZ("HwTSysActivity", StringBuilderCache.release(sb3));
            if (zLIZJ) {
                C452750HiQ c452750HiQ3 = this.o;
                int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(getResources(), "navigation_bar_height", "dimen", "android");
                if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
                    dimensionPixelSize = getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
                } else {
                    dimensionPixelSize = 0;
                }
                c452750HiQ3.LJIILJJIL = dimensionPixelSize;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[initSysAlertDialogPosition]bottomStatusBarH:");
            sb4.append(this.o.LJIILJJIL);
            C0HZA.LIZIZ("HwTSysActivity", StringBuilderCache.release(sb4));
            Display defaultDisplay = ((WindowManager) getSystemService("window")).getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            int i = displayMetrics.heightPixels;
            if (this.o.LJIIL - i < 0) {
                C0HZA.LIZIZ("HwTSysActivity", "[initSysAlertDialogPosition]set statusBarH=0");
                this.o.getClass();
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("[initSysAlertDialogPosition]deviceH:");
            sb5.append(this.o.LJIIL);
            sb5.append(" statusBarH:");
            this.o.getClass();
            sb5.append(0);
            sb5.append(" usableHeight:");
            sb5.append(i);
            sb5.append(" bottomStatusBarH:");
            sb5.append(this.o.LJIILJJIL);
            C0HZA.LIZIZ("HwTSysActivity", StringBuilderCache.release(sb5));
            this.o.LIZLLL.getHeight();
            this.o.getClass();
            this.o.LIZIZ = alertDialog.findViewById(this.k.LIZLLL);
            int[] iArr2 = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.o.LIZIZ, iArr2);
            C452750HiQ c452750HiQ4 = this.o;
            int i2 = iArr2[1];
            c452750HiQ4.LJI = i2;
            c452750HiQ4.LJII = (c452750HiQ4.LJIIL - i2) - c452750HiQ4.LJIILJJIL;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("[initSysAlertDialogPosition]deviceScreenH:");
            sb6.append(this.o.LJIIL);
            sb6.append(" parentPanelY:");
            sb6.append(this.o.LJI);
            sb6.append(" bottomStatusBarH:");
            sb6.append(this.o.LJIILJJIL);
            sb6.append(" parentPanelWithBottomEmptyH:");
            sb6.append(this.o.LJII);
            C0HZA.LIZIZ("HwTSysActivity", StringBuilderCache.release(sb6));
            C452750HiQ c452750HiQ5 = this.o;
            c452750HiQ5.LJIIIIZZ = c452750HiQ5.LJII - c452750HiQ5.LIZIZ.getHeight();
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("[initSysAlertDialogPosition]parentPanelWithBottomEmptyH:");
            sb7.append(this.o.LJII);
            sb7.append(" parentPanelViewH:");
            sb7.append(this.o.LIZIZ.getHeight());
            sb7.append(" bottomEmptyH:");
            sb7.append(this.o.LJIIIIZZ);
            C0HZA.LIZIZ("HwTSysActivity", StringBuilderCache.release(sb7));
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("[initSysAlertDialogPosition]parentPanelX:");
            sb8.append(iArr2[0]);
            sb8.append(" parentPanelY:");
            sb8.append(iArr2[1]);
            C0HZA.LIZIZ("HwTSysActivity", StringBuilderCache.release(sb8));
        }
        this.p = new C452380Hhp();
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.p.LIZ = LIZJ(this.o.LIZ);
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("[convertAlertDialogToBitmapAndShow]convertViewToBitmap time cost:");
        sb9.append(System.currentTimeMillis() - jCurrentTimeMillis);
        C0HZA.LIZIZ("HwTSysActivity", StringBuilderCache.release(sb9));
        C452380Hhp c452380Hhp = this.p;
        Bitmap bitmap = c452380Hhp.LIZ;
        c452380Hhp.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, bitmap.getWidth(), (int) this.o.LIZLLL.getY());
        C452380Hhp c452380Hhp2 = this.p;
        c452380Hhp2.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(c452380Hhp2.LIZ, 0, (int) this.o.LIZLLL.getY(), this.p.LIZ.getWidth(), this.o.LIZLLL.getHeight());
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = this.p.LIZJ;
        if (this.g.LJFF) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            int width = this.p.LIZJ.getWidth();
            int height = this.p.LIZJ.getHeight();
            if (!this.g.LJ) {
                float f = this.o.LJIIZILJ;
                gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, f, f, f, f});
                width = this.o.LJIIJ;
            }
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(this.o.LJIILLIIL);
            gradientDrawable.setBounds(0, 0, width, height);
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, height, Bitmap.Config.ARGB_8888);
            gradientDrawable.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
        }
        C452750HiQ c452750HiQ6 = this.o;
        int i3 = (c452750HiQ6.LJIIL - c452750HiQ6.LJIIIZ) - c452750HiQ6.LJIILJJIL;
        HwBSysActivity hwBSysActivityLIZ = HwBSysActivity.LIZ();
        if (hwBSysActivityLIZ != null) {
            Bitmap bitmap2 = this.p.LIZIZ;
            Bitmap bitmap3 = this.h;
            int i4 = this.o.LJIILLIIL;
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("[setBackgroundBitmap]bottomContainerH:");
            sb10.append(i3);
            sb10.append(" bottomBitmap:");
            sb10.append(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            sb10.append(" emptyButtonPanelBitmap:");
            sb10.append(bitmap3);
            C0HZA.LJI("HwBSysActivity", StringBuilderCache.release(sb10));
            Window window = hwBSysActivityLIZ.getWindow();
            WindowManager.LayoutParams attributes2 = window.getAttributes();
            window.setGravity(81);
            attributes2.width = -1;
            attributes2.height = -1;
            attributes2.x = 0;
            attributes2.y = 0;
            window.setAttributes(attributes2);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) hwBSysActivityLIZ.e.getLayoutParams();
            layoutParams.width = bitmap2.getWidth();
            layoutParams.height = bitmap2.getHeight();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hwBSysActivityLIZ.e, layoutParams);
            hwBSysActivityLIZ.e.setImageBitmap(bitmap2);
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) hwBSysActivityLIZ.f.getLayoutParams();
                layoutParams2.width = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth();
                layoutParams2.height = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight();
                layoutParams2.gravity = 49;
                hwBSysActivityLIZ.f.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            } else {
                hwBSysActivityLIZ.f.setVisibility(8);
            }
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) hwBSysActivityLIZ.h.getLayoutParams();
            layoutParams3.width = -1;
            layoutParams3.height = i3;
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append("[setBackgroundBitmap]set mBottomContainer h:");
            sb11.append(i3);
            C0HZA.LJI("HwBSysActivity", StringBuilderCache.release(sb11));
            if (bitmap3 != null) {
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) hwBSysActivityLIZ.g.getLayoutParams();
                layoutParams4.width = bitmap3.getWidth();
                layoutParams4.height = bitmap3.getHeight();
                layoutParams4.gravity = 81;
                hwBSysActivityLIZ.g.setBackgroundColor(i4);
            } else {
                hwBSysActivityLIZ.g.setVisibility(8);
            }
        }
        C0HZA.LIZIZ("HwTSysActivity", "[convertAlertDialogToBitmapAndShow]show no button dialog bitmap");
        C0HZA.LIZIZ("HwTSysActivity", "[showBackGroundView]");
        Window window2 = getWindow();
        WindowManager.LayoutParams attributes3 = window2.getAttributes();
        window2.setGravity(49);
        attributes3.width = -1;
        attributes3.height = this.o.LJIIIZ;
        attributes3.x = 0;
        attributes3.y = 0;
        StringBuilder sb12 = StringBuilderCache.get();
        sb12.append("[showBackGroundView]set TActivity_windowH:");
        sb12.append(attributes3.height);
        sb12.append(" TActivity_windowY:");
        sb12.append(attributes3.y);
        C0HZA.LIZIZ("HwTSysActivity", StringBuilderCache.release(sb12));
        window2.setWindowAnimations(0);
        window2.setAttributes(attributes3);
        FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) this.d.getLayoutParams();
        layoutParams5.width = this.p.LIZIZ.getWidth();
        layoutParams5.height = this.p.LIZIZ.getHeight();
        layoutParams5.gravity = 1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.d, layoutParams5);
        this.d.setImageBitmap(this.p.LIZIZ);
        if (!C452310Hhi.LIZIZ().LIZ(this).LJ) {
            C0HZA.LIZIZ("HwTSysActivity", "[showEmptyBackgroundWindow]do nothing because expandEmptyScreen is false");
        } else {
            int[] iArr3 = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.o.LJFF, iArr3);
            int i5 = iArr3[0];
            C452750HiQ c452750HiQ7 = this.o;
            int i6 = c452750HiQ7.LJIIIIZZ + c452750HiQ7.LJIIJJI;
            StringBuilder sb13 = StringBuilderCache.get();
            sb13.append("[showEmptyBackgroundWindow]expandW:");
            sb13.append(i5);
            sb13.append(" expandH:");
            sb13.append(i6);
            sb13.append("  bottomEmptyH:");
            sb13.append(this.o.LJIIIIZZ);
            sb13.append(" buttonPanelH:");
            sb13.append(this.o.LJIIJJI);
            C0HZA.LIZIZ("HwTSysActivity", StringBuilderCache.release(sb13));
            Bitmap bitmap4 = this.p.LIZ;
            int height2 = bitmap4.getHeight();
            C452750HiQ c452750HiQ8 = this.o;
            int i7 = c452750HiQ8.LJIIJJI;
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap4, 0, height2 - i7, c452750HiQ8.LJIJ, i7);
            int i8 = (int) this.o.LJIIZILJ;
            StringBuilder sb14 = StringBuilderCache.get();
            sb14.append("[showEmptyBackgroundWindow]emptyBitmapW:");
            sb14.append(i5);
            C0HZA.LIZIZ("HwTSysActivity", StringBuilderCache.release(sb14));
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, i5, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2.getHeight(), true);
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap != null) {
                Bitmap bitmapLIZIZ = C460020Hu9.LIZIZ(i8, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap);
                Bitmap bitmapLJIIIIZZ = C460020Hu9.LJIIIIZZ(bitmapLIZIZ, 90);
                Bitmap bitmapLJIIIIZZ2 = C460020Hu9.LJIIIIZZ(bitmapLIZIZ, 180);
                View viewLIZ = LIZ(true, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, bitmapLIZIZ, C460020Hu9.LJIIIIZZ(bitmapLIZIZ, 270));
                View viewLIZ2 = LIZ(false, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, bitmapLJIIIIZZ, bitmapLJIIIIZZ2);
                WindowManager windowManager = getWindowManager();
                int i9 = i5 + i8;
                WindowManager.LayoutParams layoutParams6 = new WindowManager.LayoutParams(i9, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getHeight(), 2, 8, -3);
                StringBuilder sb15 = StringBuilderCache.get();
                sb15.append("[showEmptyBackgroundWindow]leftWindow_W:");
                sb15.append(layoutParams6.width);
                sb15.append(" leftWindow_H:");
                sb15.append(layoutParams6.height);
                C0HZA.LIZIZ("HwTSysActivity", StringBuilderCache.release(sb15));
                layoutParams6.gravity = 83;
                C452750HiQ c452750HiQ9 = this.o;
                layoutParams6.y = c452750HiQ9.LJIIIIZZ;
                layoutParams6.x = (c452750HiQ9.LJIILIIL - c452750HiQ9.LIZ.getWidth()) / 2;
                WindowViewHook.onWindowViewAdded(new Object[]{viewLIZ, layoutParams6});
                windowManager.addView(viewLIZ, layoutParams6);
                ((ArrayList) this.n).add(viewLIZ);
                WindowManager.LayoutParams layoutParams7 = new WindowManager.LayoutParams(i9, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getHeight(), 2, 8, -3);
                StringBuilder sb16 = StringBuilderCache.get();
                sb16.append("[showEmptyBackgroundWindow]rightWindow_W:");
                sb16.append(layoutParams6.width);
                sb16.append(" rightWindow_H:");
                sb16.append(layoutParams6.height);
                C0HZA.LIZIZ("HwTSysActivity", StringBuilderCache.release(sb16));
                layoutParams7.gravity = 85;
                layoutParams7.y = this.o.LJIIIIZZ;
                layoutParams7.x = layoutParams6.x;
                WindowViewHook.onWindowViewAdded(new Object[]{viewLIZ2, layoutParams7});
                windowManager.addView(viewLIZ2, layoutParams7);
                ((ArrayList) this.n).add(viewLIZ2);
            }
        }
        TimonTransmit.android_view_View_post(this.d, new Runnable() { // from class: X.0HiN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.f.dismiss();
                HwTSysActivity hwTSysActivity = this.a;
                hwTSysActivity.f = null;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(hwTSysActivity.o.LIZ, hwTSysActivity.k.LJ).setVisibility(8);
                Drawable background = this.a.o.LIZ.getBackground();
                if (background instanceof InsetDrawable) {
                    background = ((DrawableWrapper) background).getDrawable();
                }
                if (background instanceof GradientDrawable) {
                    float f2 = this.a.o.LJIIZILJ;
                    ((GradientDrawable) background).setCornerRadii(new float[]{f2, f2, f2, f2, 0.0f, 0.0f, 0.0f, 0.0f});
                }
                HwTSysActivity hwTSysActivity2 = this.a;
                hwTSysActivity2.a.addView(hwTSysActivity2.o.LIZ);
                HwTSysActivity hwTSysActivity3 = this.a;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(hwTSysActivity3.a, hwTSysActivity3.d);
            }
        });
    }

    public final boolean LIZIZ(Message message) {
        if (message.what == 20250102) {
            for (ActivityManager.RunningTaskInfo runningTaskInfo : ToolUtils.LJIJ(this.f6999m)) {
                if (runningTaskInfo.taskId == this.q && runningTaskInfo.numActivities < this.l) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[detectUserClick]finding user click,activity_size:");
                    sb.append(runningTaskInfo.numActivities);
                    sb.append(" mBeforeNumActivities：");
                    sb.append(this.l);
                    C0HZA.LIZIZ("HwTSysActivity", StringBuilderCache.release(sb));
                    C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0Hho
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            HwTSysActivity hwTSysActivity = this.a;
                            C452380Hhp c452380Hhp = hwTSysActivity.p;
                            if (c452380Hhp != null) {
                                c452380Hhp.LIZLLL = HwTSysActivity.LIZJ(hwTSysActivity.o.LIZ);
                                this.a.p.LJ.countDown();
                            }
                        }
                    });
                    TimonTransmit.android_view_View_postDelayed(this.a, new Runnable() { // from class: X.0HiY
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LJ();
                        }
                    }, this.g.LJIIJ);
                    return true;
                }
            }
            C440770HAa.LIZJ().a.sendEmptyMessageDelayed(20250102, this.g.LJIILJJIL);
            return true;
        }
        return false;
    }

    public final void LJFF(boolean z) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("is_positive_button", z);
            jSONObject2.put("time_cost", System.currentTimeMillis() - this.j);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.com3.HwTSysActivity", "onAppDialogClick", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[onAppDialogClick]exception:");
            sb.append(th.getLocalizedMessage());
            C0HZA.LJ("HwTSysActivity", StringBuilderCache.release(sb));
        }
        PushServiceManager.get().getPushExternalService().monitorEvent("bdpush_custom_dialog_click", jSONObject, jSONObject2, null);
    }

    public static Bitmap LIZJ(View view) {
        int width = view.getWidth();
        int height = view.getHeight();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[convertViewToBitmap]view_width:");
        sb.append(width);
        sb.append(" view_height:");
        sb.append(height);
        sb.append(" view_x:");
        sb.append(view.getX());
        sb.append(" view_y:");
        sb.append(view.getY());
        C0HZA.LJI("HwTSysActivity", StringBuilderCache.release(sb));
        if (width <= 0 || height <= 0) {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            width = view.getMeasuredWidth();
            height = view.getMeasuredHeight();
            if (width <= 0 || height <= 0) {
                return null;
            }
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        if (view.getRight() > 0 && view.getBottom() > 0) {
            view.layout(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            view.draw(canvas);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
        view.layout(0, 0, width, height);
        view.draw(canvas);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x04ed  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r23) {
        /*
            Method dump skipped, instructions count: 1338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.push.permission.boot.component.HwTSysActivity.onCreate(android.os.Bundle):void");
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final View LIZ(boolean z, Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(this);
        imageView.setImageBitmap(bitmap);
        RelativeLayout relativeLayout = new RelativeLayout(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, new LinearLayout.LayoutParams(-2, -1));
        relativeLayout.setBackgroundColor(0);
        ImageView imageView2 = new ImageView(this);
        imageView2.setImageBitmap(bitmap2);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(10);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, layoutParams);
        ImageView imageView3 = new ImageView(this);
        imageView3.setImageBitmap(bitmap3);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(12);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView3, layoutParams2);
        relativeLayout.addView(imageView2);
        relativeLayout.addView(imageView3);
        if (z) {
            linearLayout.addView(imageView);
            linearLayout.addView(relativeLayout);
            return linearLayout;
        }
        linearLayout.addView(relativeLayout);
        linearLayout.addView(imageView);
        return linearLayout;
    }
}
