package com.bytedance.android.push.permission.boot.component;

import O.O;
import X.C0HAY;
import X.C0HZA;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C440770HAa;
import X.C451610Hga;
import X.C452390Hhq;
import X.C452400Hhr;
import X.C452430Hhu;
import X.RunnableC450650Hf2;
import android.R;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Region;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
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
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.push.permission.boot.component.GifPermissionBootActivity;
import com.bytedance.android.push.permission.boot.service.impl.PermissionBootEventServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ThreadPlus;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import t.TimonTransmit;

/* loaded from: classes3.dex */
public class GifPermissionBootActivity extends Activity implements Handler.Callback {
    public static C452390Hhq c;
    public static String d;
    public static WeakReference<GifPermissionBootActivity> e;
    public boolean a;
    public GifPermissionBootActivity b;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return LIZIZ(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public final void LIZ() {
        Intent intent = new Intent();
        intent.setPackage(getPackageName());
        intent.setClass(this, HwBackHelperActivity.class);
        intent.setFlags(67108864);
        intent.putExtra("need_finish_self", true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        C0HZA.LIZIZ("GifPermissionBootActivity", "onBackPressed");
        if (this.a) {
            d = "user press back";
        }
        LIZ();
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        C0HZA.LIZIZ("GifPermissionBootActivity", "[onDestroy]set isShowing to false");
        this.a = false;
        e = null;
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // android.app.Activity
    public final void finish() {
        C0HZA.LIZIZ("GifPermissionBootActivity", "[finish]");
        if (this.a) {
            C0HZA.LIZIZ("GifPermissionBootActivity", "[finish]set isShowing to false");
            this.a = false;
            C440770HAa.LIZJ().LJFF(this);
            PermissionBootEventServiceImpl permissionBootEventServiceImpl = PermissionBootEventServiceImpl.LIZ;
            String str = d;
            permissionBootEventServiceImpl.getClass();
            ThreadPlus.runOnChildThread(new RunnableC450650Hf2(str));
        }
        e = null;
        super.finish();
        C452390Hhq c452390Hhq = c;
        if (c452390Hhq != null && c452390Hhq.LJIIJ) {
            overridePendingTransition(0, 0);
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.com3.GifPermissionBootActivity", "com_bytedance_android_push_permission_boot_component_GifPermissionBootActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.pus.per.boo2.com3.GifPermissionBootActivity", "com_bytedance_android_push_permission_boot_component_GifPermissionBootActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PermissionBootActivity#onTouchEvent:");
        sb.append(motionEvent.getAction());
        C0HZA.LIZIZ("GifPermissionBootActivity", StringBuilderCache.release(sb));
        return false;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PermissionBootActivity#dispatchTouchEvent:");
        sb.append(motionEvent.getAction());
        C0HZA.LIZIZ("GifPermissionBootActivity", StringBuilderCache.release(sb));
        if (c.LIZJ && this.a) {
            d = "user touch gif parent view";
            finish();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final boolean LIZIZ(Message message) {
        if (message.what == 881624) {
            int iLIZLLL = ToolUtils.LIZLLL(C0HAY.LIZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("detect user operate result:");
            sb.append(iLIZLLL);
            sb.append(" autoDismissAfterUserOpenSwitch:");
            sb.append(c.LJIIIIZZ);
            sb.append(" isShowing:");
            sb.append(this.a);
            C0HZA.LIZIZ("GifPermissionBootActivity", StringBuilderCache.release(sb));
            if (iLIZLLL == 1) {
                C452390Hhq c452390Hhq = c;
                if (c452390Hhq.LJII) {
                    if (this.a) {
                        d = "auto back because user open switch";
                        LIZ();
                        return true;
                    }
                } else if (c452390Hhq.LJIIIIZZ && this.a) {
                    d = "auto dismiss because user open switch";
                    finish();
                    return true;
                }
            }
            if (this.a) {
                C440770HAa.LIZJ().a.sendEmptyMessageDelayed(881624, c.LJIIIZ);
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r8v8, types: [X.02Sy] */
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, getResources().getConfiguration());
            } catch (ClassCastException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.pus.per.boo2.com3.GifPermissionBootActivity", "INVOKESPECIAL_com_bytedance_android_push_permission_boot_component_GifPermissionBootActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        d = "";
        this.b = this;
        try {
            if (c == null) {
                PermissionBootEventServiceImpl.LIZ.LJIIIZ("sGifSysPermissionPageSettingsModel is null", false);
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
            C0HZA.LIZIZ("GifPermissionBootActivity", StringBuilderCache.release(sb));
            if (i > i2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("cur page is landscape mode,");
                sb2.append(c.LJI);
                C0HZA.LIZIZ("GifPermissionBootActivity", StringBuilderCache.release(sb2));
                if (!c.LJI) {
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
            C452400Hhr c452400Hhr = c.LJIIJJI;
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
            C0HZA.LIZIZ("GifPermissionBootActivity", StringBuilderCache.release(sb4));
            if (i4 > i3) {
                float f6 = ((int) (((i4 - i3) / getResources().getDisplayMetrics().density) + 0.5f)) + f4;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("update checkBoxMarginTopDp from ");
                sb5.append(f4);
                sb5.append(" to ");
                sb5.append(f6);
                sb5.append(" because useful_h > total_h");
                C0HZA.LIZIZ("GifPermissionBootActivity", StringBuilderCache.release(sb5));
                f4 = f6;
            }
            int iLIZ = C451610Hga.LIZ(this, f);
            final int iLIZ2 = C451610Hga.LIZ(this, (f4 + f2) - f5);
            int iLIZ3 = (i - C451610Hga.LIZ(this, f3)) - (C451610Hga.LIZ(this, f) / 2);
            int i5 = (int) ((i - iLIZ3) - (iLIZ / 2.0f));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("gifViewTopY:");
            sb6.append(iLIZ2);
            sb6.append(" gifMarginEndX:");
            sb6.append(i5);
            sb6.append(" handCenterX:");
            sb6.append(iLIZ3);
            sb6.append(" screenWidth:");
            sb6.append(i);
            sb6.append(" screenHeight:");
            sb6.append(i2);
            C0HZA.LIZIZ("GifPermissionBootActivity", StringBuilderCache.release(sb6));
            Window window = getWindow();
            window.setGravity(53);
            final WindowManager.LayoutParams attributes = window.getAttributes();
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("windowSizeMode:");
            sb7.append(c.LJFF);
            C0HZA.LIZIZ("GifPermissionBootActivity", StringBuilderCache.release(sb7));
            int i6 = c.LJFF;
            int i7 = -1;
            if (i6 == 1) {
                attributes.y = iLIZ2;
                i = -2;
                i2 = -2;
            } else if (i6 == 2) {
                attributes.y = 0;
                i7 = iLIZ2;
            } else if (i6 == 3) {
                i2 -= iLIZ2;
                attributes.y = iLIZ2;
            } else {
                PermissionBootEventServiceImpl permissionBootEventServiceImpl2 = PermissionBootEventServiceImpl.LIZ;
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("invalid windowSizeMode::");
                sb8.append(c.LJFF);
                permissionBootEventServiceImpl2.LJIIIZ(StringBuilderCache.release(sb8), false);
                finish();
                return;
            }
            attributes.height = i2;
            attributes.width = i;
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("disableWindowTouchableMode:");
            sb9.append(c.LIZLLL);
            C0HZA.LIZIZ("GifPermissionBootActivity", StringBuilderCache.release(sb9));
            if ((c.LIZLLL & 1) == 1) {
                C0HZA.LIZIZ("GifPermissionBootActivity", "set window not touchable by flag");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 32, 32);
            }
            if ((c.LIZLLL & 2) == 2) {
                C0HZA.LIZIZ("GifPermissionBootActivity", "set window not touchable by proxy");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()), R.id.content);
                ?? r8 = new InvocationHandler() { // from class: X.02Sy
                    public final Object LIZ() {
                        try {
                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(C634902Sy.class.getClassLoader(), new Class[]{GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.ViewTreeObserver$OnComputeInternalInsetsListener")}, this);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.lis2.onc", "getListener", "java/lang/Throwable", ProfileManager.VERSION);
                            StringBuilder sb10 = StringBuilderCache.get();
                            sb10.append("error when getListener:");
                            sb10.append(th.getLocalizedMessage());
                            C0HZA.LJ("OnComputeInternalInsetsListener", StringBuilderCache.release(sb10));
                            return null;
                        }
                    }

                    @Override // java.lang.reflect.InvocationHandler
                    public final Object invoke(Object obj, Method method, Object[] objArr) {
                        try {
                            Field declaredField = objArr[0].getClass().getDeclaredField("touchableRegion");
                            declaredField.setAccessible(true);
                            Field declaredField2 = objArr[0].getClass().getDeclaredField("mTouchableInsets");
                            declaredField2.setAccessible(true);
                            Region region = (Region) declaredField.get(objArr[0]);
                            Region region2 = new Region();
                            region2.setEmpty();
                            region.set(region2);
                            declaredField2.set(objArr[0], 3);
                            return null;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.lis2.onc", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                            C0HZA.LJ("OnComputeInternalInsetsListener", O.C("error when invoke:", th.getLocalizedMessage()));
                            return null;
                        }
                    }
                };
                C452430Hhu.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getViewTreeObserver());
                C452430Hhu.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getViewTreeObserver(), r8.LIZ());
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, com.ss.android.ugc.aweme.R.layout.__res_0x7f0d00ff);
            final LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.k2u);
            if (i7 > 0) {
                linearLayout.setY(iLIZ2);
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
            layoutParams.setMargins(0, 0, i5, 0);
            layoutParams.height = i2;
            layoutParams.width = i;
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.khi);
            ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
            layoutParams2.width = iLIZ;
            layoutParams2.height = iLIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("gifMode:");
            sb10.append(c.LJ);
            C0HZA.LIZIZ("GifPermissionBootActivity", StringBuilderCache.release(sb10));
            if ((c.LJ & 1) == 1) {
                imageView.setVisibility(0);
            }
            ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.a4c);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.text_view);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) imageView2.getLayoutParams();
            int dimension = (int) ((r14 - i5) - (getResources().getDimension(com.ss.android.ugc.aweme.R.dimen.__res_0x7f070124) / 2.0f));
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append("arrowMarginEnd:");
            sb11.append(dimension);
            C0HZA.LIZIZ("GifPermissionBootActivity", StringBuilderCache.release(sb11));
            layoutParams3.setMargins(0, 0, dimension, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, layoutParams3);
            if ((c.LJ & 2) == 2) {
                imageView2.setVisibility(0);
                textView.setVisibility(0);
            }
            final int i8 = i2;
            TimonTransmit.android_view_View_post(linearLayout, new Runnable() { // from class: X.0HhO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    int dimensionPixelSize;
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(linearLayout, iArr);
                    int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(this.e.b.getResources(), "status_bar_height", "dimen", "android");
                    if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
                        dimensionPixelSize = this.e.b.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
                    } else {
                        dimensionPixelSize = 0;
                    }
                    int i9 = iArr[1];
                    StringBuilder sb12 = StringBuilderCache.get();
                    sb12.append("gifViewTopY:");
                    sb12.append(iLIZ2);
                    sb12.append(" actual y:");
                    sb12.append(i9);
                    sb12.append(" statusBarHeight:");
                    sb12.append(dimensionPixelSize);
                    C0HZA.LIZIZ("GifPermissionBootActivity", StringBuilderCache.release(sb12));
                    int i10 = iLIZ2;
                    if (i9 == i10) {
                        attributes.y = i10 + dimensionPixelSize;
                        Window window2 = this.e.getWindow();
                        WindowManager.LayoutParams attributes2 = window2.getAttributes();
                        attributes2.y = iLIZ2 + dimensionPixelSize;
                        StringBuilder sb13 = StringBuilderCache.get();
                        sb13.append("update view y from :");
                        sb13.append(i9);
                        sb13.append(" to ");
                        sb13.append(attributes.y);
                        C0HZA.LIZIZ("GifPermissionBootActivity", StringBuilderCache.release(sb13));
                        int i11 = i8;
                        if (i11 != -2) {
                            int i12 = i11 - dimensionPixelSize;
                            StringBuilder sb14 = StringBuilderCache.get();
                            sb14.append("update view height from :");
                            sb14.append(i8);
                            sb14.append(" to ");
                            sb14.append(i12);
                            C0HZA.LIZIZ("GifPermissionBootActivity", StringBuilderCache.release(sb14));
                            attributes2.height = i12;
                        }
                        window2.setAttributes(attributes2);
                        return;
                    }
                    int i13 = i9 - i10;
                    if (i13 >= dimensionPixelSize) {
                        return;
                    }
                    int i14 = dimensionPixelSize - i13;
                    attributes.y = i10 + i14;
                    Window window3 = this.e.getWindow();
                    WindowManager.LayoutParams attributes3 = window3.getAttributes();
                    attributes3.y = iLIZ2 + dimensionPixelSize;
                    StringBuilder sb15 = StringBuilderCache.get();
                    sb15.append("update view y from :");
                    sb15.append(i9);
                    sb15.append(" to ");
                    sb15.append(attributes.y);
                    C0HZA.LIZIZ("GifPermissionBootActivity", StringBuilderCache.release(sb15));
                    int i15 = i8;
                    if (i15 != -2) {
                        int i16 = i15 - i14;
                        StringBuilder sb16 = StringBuilderCache.get();
                        sb16.append("update view height from :");
                        sb16.append(i8);
                        sb16.append(" to ");
                        sb16.append(i16);
                        C0HZA.LIZIZ("GifPermissionBootActivity", StringBuilderCache.release(sb16));
                        attributes3.height = i16;
                    }
                    window3.setAttributes(attributes3);
                }
            });
            PermissionBootEventServiceImpl.LIZ.LJIIIZ("success", true);
            C0HZA.LIZIZ("GifPermissionBootActivity", "[onCreate]set isShowing to true");
            this.a = true;
            e = new WeakReference<>(this);
            long j = c.LIZIZ;
            if (j > 0) {
                TimonTransmit.android_view_View_postDelayed(linearLayout, new Runnable() { // from class: X.0Hhs
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        GifPermissionBootActivity gifPermissionBootActivity = this.a;
                        if (gifPermissionBootActivity.a) {
                            GifPermissionBootActivity.d = "max show duration";
                            gifPermissionBootActivity.finish();
                        }
                    }
                }, j);
            }
            C452390Hhq c452390Hhq = c;
            if (c452390Hhq.LJII || c452390Hhq.LJIIIIZZ) {
                C440770HAa.LIZJ().LIZ(this);
                C440770HAa.LIZJ().a.sendEmptyMessageDelayed(881624, c.LJIIIZ);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.com3.GifPermissionBootActivity", "oc", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF("GifPermissionBootActivity", "exception in banner,finish self ", th);
            PermissionBootEventServiceImpl permissionBootEventServiceImpl3 = PermissionBootEventServiceImpl.LIZ;
            StringBuilder sb12 = StringBuilderCache.get();
            sb12.append("exception:");
            sb12.append(th.getLocalizedMessage());
            permissionBootEventServiceImpl3.LJIIIZ(StringBuilderCache.release(sb12), false);
            finish();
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
