package com.example.ug.explore.api.widget.guide.configsystem;

import X.C0HTK;
import X.C0HZA;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C440770HAa;
import X.C446330HVk;
import X.C452220HhZ;
import X.C452290Hhg;
import X.C452330Hhk;
import X.C452770HiS;
import X.C452840HiZ;
import X.DialogInterfaceOnShowListenerC452780HiT;
import X.InterfaceC1117050f48;
import X.RunnableC452760HiR;
import Y.ACListenerS203S0000000_10;
import Y.ACListenerS42S0100000_4;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.settings.PushOnlineSettings;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.example.ug.explore.api.widget.guide.configsystem.TSysActivity;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes3.dex */
public class TSysActivity extends Activity implements Handler.Callback, InterfaceC1117050f48 {
    public static WeakReference<TSysActivity> s;
    public FrameLayout a;
    public long b;
    public boolean c;
    public ImageView d;
    public boolean e;
    public AlertDialog f;
    public C452220HhZ g;
    public boolean h;
    public long i;
    public C452330Hhk j;
    public int k;
    public ActivityManager l;
    public C452770HiS n;
    public C452840HiZ o;
    public int p;
    public long q;

    /* renamed from: m, reason: collision with root package name */
    public final List<View> f8162m = new ArrayList();
    public final AtomicBoolean r = new AtomicBoolean(false);

    @Override // X.InterfaceC1117050f48
    public final void LIZ(Bundle bundle) {
    }

    @Override // X.InterfaceC1117050f48
    public final void LIZIZ(Bundle bundle) {
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return LIZLLL(message);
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
        ALog.i("TSysActivity", StringBuilderCache.release(sb));
    }

    @Override // android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        this.q = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onPause]hasMonitorUserClick:");
        sb.append(this.e);
        C0HZA.LIZIZ("TSysActivity", StringBuilderCache.release(sb));
        if (this.e) {
            TimonTransmit.android_view_View_postDelayed(this.a, new RunnableC452760HiR(this), 200L);
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable unused) {
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable unused2) {
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[finish]");
        sb.append(this);
        ALog.i("TSysActivity", StringBuilderCache.release(sb));
        AlertDialog alertDialog = this.f;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        C440770HAa.LIZJ().LJFF(this);
        WindowManager windowManager = getWindowManager();
        Iterator it = ((ArrayList) this.f8162m).iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            try {
                WindowViewHook.onWindowViewRemoved(new Object[]{view});
                windowManager.removeView(view);
            } catch (Exception unused) {
            }
        }
        BSysActivity bSysActivityLIZ = BSysActivity.LIZ();
        if (bSysActivityLIZ != null) {
            C0HZA.LJI("BSysActivity", "[setAllowFinish]");
            bSysActivityLIZ.d = true;
        }
        super.finish();
        overridePendingTransition(0, 0);
        C452290Hhg.LIZJ().LJIIIIZZ = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x013b  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onResume() throws java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ug.explore.api.widget.guide.configsystem.TSysActivity.onResume():void");
    }

    public final void LJFF() {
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
            C0HZA.LJI("TSysActivity", StringBuilderCache.release(sb));
            this.n.LIZJ = alertDialog.findViewById(this.j.LIZIZ);
            this.n.LIZJ.getWidth();
            this.n.LIZJ.getHeight();
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.n.LIZLLL, iArr);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[initSysAlertDialogPosition]buttonPanelX:");
            sb2.append(iArr[0]);
            sb2.append(" buttonPanelY:");
            sb2.append(iArr[1]);
            C0HZA.LIZIZ("TSysActivity", StringBuilderCache.release(sb2));
            C452770HiS c452770HiS = this.n;
            c452770HiS.getClass();
            c452770HiS.LJIIIIZZ = iArr[1];
            c452770HiS.LJIIIZ = c452770HiS.LIZLLL.getWidth();
            this.n.LIZLLL.getHeight();
            boolean zLIZJ = C446330HVk.LIZJ(this);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[initSysAlertDialogPosition]bottomNavigationBarShowing:");
            sb3.append(zLIZJ);
            C0HZA.LIZIZ("TSysActivity", StringBuilderCache.release(sb3));
            if (zLIZJ) {
                C452770HiS c452770HiS2 = this.n;
                int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(getResources(), "navigation_bar_height", "dimen", "android");
                if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
                    dimensionPixelSize = getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
                } else {
                    dimensionPixelSize = 0;
                }
                c452770HiS2.LJIIL = dimensionPixelSize;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[initSysAlertDialogPosition]bottomStatusBarH:");
            sb4.append(this.n.LJIIL);
            C0HZA.LIZIZ("TSysActivity", StringBuilderCache.release(sb4));
            Display defaultDisplay = ((WindowManager) getSystemService("window")).getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            int i = displayMetrics.heightPixels;
            if (this.n.LJIIJ - i < 0) {
                C0HZA.LIZIZ("TSysActivity", "[initSysAlertDialogPosition]set statusBarH=0");
                this.n.getClass();
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("[initSysAlertDialogPosition]deviceH:");
            sb5.append(this.n.LJIIJ);
            sb5.append(" statusBarH:");
            this.n.getClass();
            sb5.append(0);
            sb5.append(" usableHeight:");
            sb5.append(i);
            sb5.append(" bottomStatusBarH:");
            sb5.append(this.n.LJIIL);
            C0HZA.LIZIZ("TSysActivity", StringBuilderCache.release(sb5));
            this.n.LIZLLL.getHeight();
            this.n.getClass();
            this.n.LIZIZ = alertDialog.findViewById(this.j.LIZLLL);
            int[] iArr2 = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.n.LIZIZ, iArr2);
            C452770HiS c452770HiS3 = this.n;
            int i2 = iArr2[1];
            c452770HiS3.LJFF = i2;
            c452770HiS3.LJI = (c452770HiS3.LJIIJ - i2) - c452770HiS3.LJIIL;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("[initSysAlertDialogPosition]deviceScreenH:");
            sb6.append(this.n.LJIIJ);
            sb6.append(" parentPanelY:");
            sb6.append(this.n.LJFF);
            sb6.append(" bottomStatusBarH:");
            sb6.append(this.n.LJIIL);
            sb6.append(" parentPanelWithBottomEmptyH:");
            sb6.append(this.n.LJI);
            C0HZA.LIZIZ("TSysActivity", StringBuilderCache.release(sb6));
            C452770HiS c452770HiS4 = this.n;
            c452770HiS4.LJII = c452770HiS4.LJI - c452770HiS4.LIZIZ.getHeight();
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("[initSysAlertDialogPosition]parentPanelWithBottomEmptyH:");
            sb7.append(this.n.LJI);
            sb7.append(" parentPanelViewH:");
            sb7.append(this.n.LIZIZ.getHeight());
            sb7.append(" bottomEmptyH:");
            sb7.append(this.n.LJII);
            C0HZA.LIZIZ("TSysActivity", StringBuilderCache.release(sb7));
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("[initSysAlertDialogPosition]parentPanelX:");
            sb8.append(iArr2[0]);
            sb8.append(" parentPanelY:");
            sb8.append(iArr2[1]);
            C0HZA.LIZIZ("TSysActivity", StringBuilderCache.release(sb8));
        }
        this.o = new C452840HiZ();
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.o.LIZ = LJ(this.n.LIZ);
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("[convertAlertDialogToBitmapAndShow]convertViewToBitmap time cost:");
        sb9.append(System.currentTimeMillis() - jCurrentTimeMillis);
        C0HZA.LIZIZ("TSysActivity", StringBuilderCache.release(sb9));
        C452840HiZ c452840HiZ = this.o;
        Bitmap bitmap = c452840HiZ.LIZ;
        c452840HiZ.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, bitmap.getWidth(), (int) this.n.LIZLLL.getY());
        C452840HiZ c452840HiZ2 = this.o;
        c452840HiZ2.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(c452840HiZ2.LIZ, 0, (int) this.n.LIZLLL.getY(), this.o.LIZ.getWidth(), this.n.LIZLLL.getHeight());
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = this.o.LIZJ;
        if (this.g.LJFF) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            this.o.LIZJ.getWidth();
            int height = this.o.LIZJ.getHeight();
            float f = this.n.LJIILL;
            gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, f, f, f, f});
            int i3 = this.n.LJIIIZ;
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(this.n.LJIILJJIL);
            gradientDrawable.setBounds(0, 0, i3, height);
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i3, height, Bitmap.Config.ARGB_8888);
            gradientDrawable.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
        }
        C452770HiS c452770HiS5 = this.n;
        int i4 = (c452770HiS5.LJIIJ - c452770HiS5.LJIIIIZZ) - c452770HiS5.LJIIL;
        BSysActivity bSysActivityLIZ = BSysActivity.LIZ();
        if (bSysActivityLIZ != null) {
            Bitmap bitmap2 = this.o.LIZIZ;
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("[setBackgroundBitmap]bottomContainerH:");
            sb10.append(i4);
            sb10.append(" bottomBitmap:");
            sb10.append(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            sb10.append(" emptyButtonPanelBitmap:");
            sb10.append((Object) null);
            C0HZA.LJI("BSysActivity", StringBuilderCache.release(sb10));
            Window window = bSysActivityLIZ.getWindow();
            WindowManager.LayoutParams attributes2 = window.getAttributes();
            window.setGravity(81);
            attributes2.width = -1;
            attributes2.height = -1;
            attributes2.x = 0;
            attributes2.y = 0;
            window.setAttributes(attributes2);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) bSysActivityLIZ.e.getLayoutParams();
            layoutParams.width = bitmap2.getWidth();
            layoutParams.height = bitmap2.getHeight();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bSysActivityLIZ.e, layoutParams);
            bSysActivityLIZ.e.setImageBitmap(bitmap2);
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) bSysActivityLIZ.f.getLayoutParams();
                layoutParams2.width = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth();
                layoutParams2.height = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight();
                layoutParams2.gravity = 49;
                bSysActivityLIZ.f.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            } else {
                bSysActivityLIZ.f.setVisibility(8);
            }
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) bSysActivityLIZ.h.getLayoutParams();
            layoutParams3.width = -1;
            layoutParams3.height = i4;
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append("[setBackgroundBitmap]set mBottomContainer h:");
            sb11.append(i4);
            C0HZA.LJI("BSysActivity", StringBuilderCache.release(sb11));
            bSysActivityLIZ.g.setVisibility(8);
        }
        C0HZA.LIZIZ("TSysActivity", "[convertAlertDialogToBitmapAndShow]show no button dialog bitmap");
        C0HZA.LIZIZ("TSysActivity", "[showBackGroundView]");
        Window window2 = getWindow();
        WindowManager.LayoutParams attributes3 = window2.getAttributes();
        window2.setGravity(49);
        attributes3.width = -1;
        attributes3.height = this.n.LJIIIIZZ;
        attributes3.x = 0;
        attributes3.y = 0;
        StringBuilder sb12 = StringBuilderCache.get();
        sb12.append("[showBackGroundView]set TActivity_windowH:");
        sb12.append(attributes3.height);
        sb12.append(" TActivity_windowY:");
        sb12.append(attributes3.y);
        C0HZA.LIZIZ("TSysActivity", StringBuilderCache.release(sb12));
        window2.setWindowAnimations(0);
        window2.setAttributes(attributes3);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.d.getLayoutParams();
        layoutParams4.width = this.o.LIZIZ.getWidth();
        layoutParams4.height = this.o.LIZIZ.getHeight();
        layoutParams4.gravity = 1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.d, layoutParams4);
        this.d.setImageBitmap(this.o.LIZIZ);
        TimonTransmit.android_view_View_post(this.d, new Runnable() { // from class: X.0HiP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.f.dismiss();
                TSysActivity tSysActivity = this.a;
                tSysActivity.f = null;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(tSysActivity.n.LIZ, tSysActivity.j.LJ).setVisibility(8);
                TSysActivity tSysActivity2 = this.a;
                tSysActivity2.a.addView(tSysActivity2.n.LIZ);
                TSysActivity tSysActivity3 = this.a;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(tSysActivity3.a, tSysActivity3.d);
            }
        });
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z) {
        super.onPointerCaptureChanged(z);
    }

    public final void LJI(boolean z) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("is_positive_button", z);
            jSONObject2.put("time_cost", System.currentTimeMillis() - this.i);
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[onAppDialogClick]exception:");
            sb.append(th.getLocalizedMessage());
            C0HZA.LJ("TSysActivity", StringBuilderCache.release(sb));
        }
        PushServiceManager.get().getPushExternalService().monitorEvent("bdpush_custom_dialog_click", jSONObject, jSONObject2, null);
    }

    public static Bitmap LJ(View view) {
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
        C0HZA.LJI("TSysActivity", StringBuilderCache.release(sb));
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

    @Override // X.InterfaceC1117050f48
    public final void LIZJ(Bundle bundle) {
        this.a.setVisibility(4);
        BSysActivity bSysActivityLIZ = BSysActivity.LIZ();
        bSysActivityLIZ.e.setVisibility(4);
        bSysActivityLIZ.f.setVisibility(4);
        bSysActivityLIZ.g.setVisibility(4);
        bSysActivityLIZ.h.setVisibility(4);
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(getResources(), "androidhwext:style/Theme.Emui.Dialog.Alert", null, null);
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier <= 0) {
            iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(getResources(), "androidhwext:style/Theme.Emui.Dialog", null, null);
        }
        AlertDialog.Builder negativeButton = new AlertDialog.Builder(this, iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier).setPositiveButton("", new ACListenerS203S0000000_10(2)).setNegativeButton("", new ACListenerS203S0000000_10(1));
        View view = C452290Hhg.LIZJ().LIZLLL;
        if (view.getParent() instanceof ViewGroup) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) view.getParent(), view);
        }
        negativeButton.setView(view);
        AlertDialog alertDialogCreate = negativeButton.create();
        alertDialogCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0Hhm
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                C452290Hhg.LIZJ().LJFF.LIZLLL();
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(alertDialogCreate);
        C452290Hhg.LIZJ().LJFF.LIZIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(android.os.Message r15) throws java.lang.SecurityException {
        /*
            r14 = this;
            int r0 = r15.what
            r5 = 0
            r4 = 20250102(0x134fdf6, float:3.3242987E-38)
            if (r0 != r4) goto Laf
            android.app.ActivityManager r10 = r14.l
            r1 = 101301(0x18bb5, float:1.41953E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r10)
            r3 = 1
            r2 = 5
            if (r0 != 0) goto L9c
            java.lang.Object[] r11 = new java.lang.Object[r3]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r11[r5] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r10, r11)
            if (r0 != 0) goto L9c
            com.bytedance.helios.statichook.api.HeliosApiHook r6 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r6.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r13 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I)Ljava/util/List;"
            r13.<init>(r5, r0)
            r0 = -154624124(0xfffffffff6c89f84, float:-2.03456E33)
            r13.setHashTokenValue(r0)
            r13.psm = r5
            r7 = 101301(0x18bb5, float:1.41953E-40)
            java.lang.String r8 = "android/app/ActivityManager"
            java.lang.String r9 = "getRunningTasks"
            java.lang.String r12 = "java.util.List"
            com.bytedance.helios.statichook.api.Result r1 = r6.preInvoke(r7, r8, r9, r10, r11, r12, r13)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L9c
            java.lang.Object r0 = r1.getReturnValue()
            java.util.List r0 = (java.util.List) r0
        L50:
            java.util.Iterator r5 = r0.iterator()
        L54:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto La1
            java.lang.Object r2 = r5.next()
            android.app.ActivityManager$RunningTaskInfo r2 = (android.app.ActivityManager.RunningTaskInfo) r2
            int r1 = r2.taskId
            int r0 = r14.p
            if (r1 != r0) goto L54
            int r1 = r2.numActivities
            int r0 = r14.k
            if (r1 >= r0) goto L54
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[detectUserClick]finding user click,activity_size:"
            r1.append(r0)
            int r0 = r2.numActivities
            r1.append(r0)
            java.lang.String r0 = " mBeforeNumActivities："
            r1.append(r0)
            int r0 = r14.k
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "TSysActivity"
            X.C0HZA.LIZIZ(r0, r1)
            android.widget.FrameLayout r4 = r14.a
            X.0HiO r2 = new X.0HiO
            r2.<init>()
            X.0HhZ r0 = r14.g
            long r0 = r0.LJIIJ
            t.TimonTransmit.android_view_View_postDelayed(r4, r2, r0)
            return r3
        L9c:
            java.util.List r0 = r10.getRunningTasks(r2)
            goto L50
        La1:
            X.0HAa r0 = X.C440770HAa.LIZJ()
            com.bytedance.common.utility.collection.WeakHandler r2 = r0.a
            X.0HhZ r0 = r14.g
            long r0 = r0.LJIILJJIL
            r2.sendEmptyMessageDelayed(r4, r0)
            return r3
        Laf:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ug.explore.api.widget.guide.configsystem.TSysActivity.LIZLLL(android.os.Message):boolean");
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        String strRelease;
        BSysActivity bSysActivityLIZ;
        super.onCreate(bundle);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, getResources().getConfiguration());
            } catch (ClassCastException unused) {
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onCreate]");
        sb.append(this);
        C0HZA.LJI("TSysActivity", StringBuilderCache.release(sb));
        s = new WeakReference<>(this);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d016a);
        this.a = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id._055_res_0x7f0ab085);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.ai1);
        C452290Hhg c452290HhgLIZJ = C452290Hhg.LIZJ();
        synchronized (c452290HhgLIZJ) {
            if (c452290HhgLIZJ.LJ == null) {
                c452290HhgLIZJ.LJ = ((PushOnlineSettings) C0HTK.LIZ(this, PushOnlineSettings.class)).LJLJJLL();
            }
        }
        this.g = c452290HhgLIZJ.LJ;
        this.j = c452290HhgLIZJ.LJI;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(getWindow(), 8, 8);
        ALog.i("TSysActivity", "[showSysDialog]");
        if (this.g == null) {
            ALog.i("TSysActivity", "[showSysDialog]return false because mCustomSysDialogConfig is null");
            strRelease = "CustomSysDialogConfig is null";
        } else {
            this.n = new C452770HiS();
            Rect rectLIZ = C446330HVk.LIZ(this);
            if (rectLIZ == null) {
                ALog.i("TSysActivity", "[showSysDialog]return false because realRect is null");
                strRelease = "real Rect is null";
            } else {
                try {
                    C452770HiS c452770HiS = this.n;
                    c452770HiS.LJIIJJI = rectLIZ.right - rectLIZ.left;
                    c452770HiS.LJIIJ = rectLIZ.bottom - rectLIZ.top;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[showSysDialog]screenWindowW:");
                    sb2.append(this.n.LJIIJJI);
                    sb2.append(" screenWindowH:");
                    sb2.append(this.n.LJIIJ);
                    ALog.i("TSysActivity", StringBuilderCache.release(sb2));
                    this.n.LJIILIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem(), this.j.LJFF);
                    this.n.LJIILL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDimension(this.j.LJI);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[showSysDialog]alertDialogRadius:");
                    sb3.append(this.n.LJIILL);
                    ALog.i("TSysActivity", StringBuilderCache.release(sb3));
                    View view = C452290Hhg.LIZJ().LIZJ;
                    if (view == null) {
                        ALog.i("TSysActivity", "[showSysDialog]return false because curCustomView is null");
                        strRelease = "custom view is null";
                    } else {
                        Lazy lazy = SysCustomInstallDialogSetting.LIZIZ;
                        String positiveBtnText = ((CustomSystemInstallDialogData) lazy.getValue()).getPositiveBtnText();
                        String negativeBtnText = ((CustomSystemInstallDialogData) lazy.getValue()).getNegativeBtnText();
                        if (!TextUtils.isEmpty(positiveBtnText) && !TextUtils.isEmpty(positiveBtnText)) {
                            AlertDialog.Builder negativeButton = new AlertDialog.Builder(this, this.j.LIZ).setPositiveButton(positiveBtnText, new ACListenerS203S0000000_10(0)).setNegativeButton(negativeBtnText, new ACListenerS203S0000000_10(0));
                            ViewParent parent = view.getParent();
                            if (parent != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
                            }
                            negativeButton.setView(view);
                            AlertDialog alertDialogCreate = negativeButton.create();
                            this.f = alertDialogCreate;
                            Window window = alertDialogCreate.getWindow();
                            this.f.setCancelable(false);
                            this.f.setCanceledOnTouchOutside(false);
                            window.setWindowAnimations(R.style.__res_0x7f120714);
                            window.getAttributes().windowAnimations = R.style.__res_0x7f120714;
                            this.f.setOnShowListener(new DialogInterfaceOnShowListenerC452780HiT(this, window, view));
                            this.b = System.currentTimeMillis();
                            ALog.i("TSysActivity", "[showSysDialog]invoke show");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.f);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f.getButton(-1), new ACListenerS42S0100000_4(this, 115));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f.getButton(-2), new ACListenerS42S0100000_4(this, 116));
                            this.n.LIZ = (View) this.f.findViewById(this.j.LIZLLL).getParent().getParent().getParent();
                            int i = ((WindowManager.LayoutParams) this.n.LIZ.getLayoutParams()).gravity;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("[showSysDialog]allDialogRootViewGravity:");
                            sb4.append(i);
                            C0HZA.LJI("TSysActivity", StringBuilderCache.release(sb4));
                            if (i != 80) {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("[showSysDialog]invalid allDialogRootViewGravity:");
                                sb5.append(i);
                                C0HZA.LJI("TSysActivity", StringBuilderCache.release(sb5));
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("invalid allDialogRootViewGravity:");
                                sb6.append(i);
                                strRelease = StringBuilderCache.release(sb6);
                            } else {
                                this.n.LIZ.getLayoutParams();
                                this.n.LIZLLL = this.f.findViewById(this.j.LJ);
                                this.n.LJ = this.f.findViewById(this.j.LJII);
                                if (this.g.LJIIL) {
                                    this.n.LIZ.setVisibility(4);
                                } else if (C452290Hhg.LIZJ().LJII && (bSysActivityLIZ = BSysActivity.LIZ()) != null) {
                                    bSysActivityLIZ.LIZIZ();
                                }
                                this.n.LIZIZ = this.f.findViewById(this.j.LIZLLL);
                                if (TextUtils.isEmpty(this.g.LJIIJJI)) {
                                    C452770HiS c452770HiS2 = this.n;
                                    c452770HiS2.LJIILJJIL = c452770HiS2.LJIILIIL;
                                } else {
                                    this.n.LJIILJJIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.g.LJIIJJI);
                                }
                                strRelease = ProfileManager.VERSION;
                            }
                        } else {
                            ALog.i("TSysActivity", "[showSysDialog]return false because button text is null");
                            strRelease = "button text is null";
                        }
                    }
                } catch (Exception unused2) {
                    ALog.e("TSysActivity", "[showSysDialog]get system color or radius failed");
                    strRelease = "get system color or radius failed";
                }
            }
        }
        if (!TextUtils.equals(strRelease, ProfileManager.VERSION)) {
            finish();
            BSysActivity bSysActivityLIZ2 = BSysActivity.LIZ();
            if (bSysActivityLIZ2 != null) {
                bSysActivityLIZ2.finish();
            }
            C452290Hhg.LIZJ().LIZLLL(strRelease, false);
        }
        C452290Hhg.LIZJ().LJIIIIZZ = this;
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
