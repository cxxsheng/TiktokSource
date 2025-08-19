package com.ss.android.ugc.aweme.hamlet.impl.world;

import X.C0HEO;
import X.C0HEP;
import X.C0HET;
import X.C0HEU;
import X.C0O9H;
import X.C0WUC;
import X.C1223300hpV;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C12QL;
import X.C12QM;
import X.C12QU;
import X.C12QX;
import X.C12R8;
import X.C12RH;
import X.C12RJ;
import X.C12SM;
import X.C12TL;
import X.C19793912Pu;
import X.C405550FoU;
import X.C437800GzP;
import X.InterfaceC2323431FqM;
import X.RunnableC19798112Rk;
import Y.ACListenerS22S2100000_39;
import Y.AConsumerS126S0100000_39;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.MediaStore;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastLocation;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scx.core.ISCXGameProxy;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.lynx.tasm.LynxError;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.hamlet.impl.router.WorldLaunchData;
import com.ss.android.ugc.aweme.hamlet.impl.test.DebugHelper;
import com.ss.android.ugc.aweme.hamlet.impl.util.HamletPool;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeManager;
import com.ss.android.ugc.aweme.hamlet.impl.view.GameShellView;
import com.ss.android.ugc.aweme.hamlet.impl.view.HamletMenuLynxView;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivity;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivityManager;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS75S2100000_35;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes35.dex */
public final class WorldActivity extends AmeActivity {
    public static final /* synthetic */ int n = 0;
    public RelativeLayout a;
    public GameShellView b;
    public View c;
    public HamletMenuLynxView d;
    public View e;
    public TextView f;
    public TextView g;
    public TextView h;
    public PopupToast i;
    public DuxAlertDialog j;
    public boolean k;
    public ActivityResultListener l;

    /* renamed from: m, reason: collision with root package name */
    public final C0O9H f10329m = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0O9H
        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentDetached(FragmentManager fm, Fragment f) {
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(f, "f");
            super.onFragmentDetached(fm, f);
            String tag = f.getTag();
            String simpleName = f.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            C12QL.LIZ("onFragmentClose", MapsKt__MapsKt.mapOf(TuplesKt.to("tag", tag), TuplesKt.to("fragmentName", simpleName)), null);
        }

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentAttached(FragmentManager fm, Fragment f, Context context) {
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(f, "f");
            Intrinsics.checkNotNullParameter(context, "context");
            super.onFragmentAttached(fm, f, context);
            String tag = f.getTag();
            String simpleName = f.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            C12QL.LIZ("onFragmentOpen", MapsKt__MapsKt.mapOf(TuplesKt.to("tag", tag), TuplesKt.to("fragmentName", simpleName)), null);
        }
    };

    public final void X3() {
        HamletPool.LIZJ(new Runnable() { // from class: X.12RA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewGroup viewGroup;
                int childCount;
                LogUtil.LIZ("WorldActivity", "try addGameView");
                ISCXGameProxy iSCXGameProxyLIZIZ = WorldActivityManager.LIZIZ();
                if (iSCXGameProxyLIZIZ != null) {
                    WorldActivity worldActivity = this.a;
                    worldActivity.c = iSCXGameProxyLIZIZ.LJI(worldActivity);
                    GameShellView gameShellView = worldActivity.b;
                    GameShellView gameShellView2 = null;
                    if (gameShellView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("gameViewContainer");
                        gameShellView = null;
                    }
                    View view = worldActivity.c;
                    if (gameShellView != null && view != null && (childCount = gameShellView.getChildCount()) > 0) {
                        int i = 0;
                        while (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(gameShellView, i) != view) {
                            i++;
                            if (i < childCount) {
                            }
                        }
                        LogUtil.LIZ("WorldActivity", "addGameView abort, already added before");
                        return;
                    }
                    Lazy lazy = LogUtil.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("addGameView -->");
                    sb.append(worldActivity.c);
                    LogUtil.LIZ("WorldActivity", StringBuilderCache.release(sb));
                    View view2 = worldActivity.c;
                    if (view2 != null) {
                        WorldActivityManager.LIZLLL = true;
                        ViewParent parent = view2.getParent();
                        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, worldActivity.c);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, new FrameLayout.LayoutParams(-1, -1));
                        GameShellView gameShellView3 = worldActivity.b;
                        if (gameShellView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("gameViewContainer");
                        } else {
                            gameShellView2 = gameShellView3;
                        }
                        gameShellView2.addView(worldActivity.c);
                        Lazy lazy2 = HamletPool.LIZ;
                        HamletPool.LIZIZ(PageSessionHandleDelay.DEFAULT, new Runnable() { // from class: X.12RU
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                WorldActivityManager.LIZLLL = false;
                                Lazy lazy3 = LogUtil.LIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("cancel addGameViewProtecting, isBackground:");
                                sb2.append(WorldActivityManager.LJIIIZ);
                                LogUtil.LIZ("WorldActivity", StringBuilderCache.release(sb2));
                                if (WorldActivityManager.LJIIIZ) {
                                    WorldActivityManager.LJIIIZ();
                                }
                            }
                        });
                    }
                }
            }
        });
    }

    public final void Z3() {
        DuxAlertDialog duxAlertDialog = this.j;
        if (duxAlertDialog != null && duxAlertDialog.isShowing()) {
            LogUtil.LJI("WorldActivity", "dismiss showing dialog");
            duxAlertDialog.dismiss();
        }
        this.j = null;
    }

    public final void a4() {
        LogUtil.LIZ("WorldActivity", "removeGameView");
        View view = this.c;
        if (view != null) {
            GameShellView gameShellView = this.b;
            if (gameShellView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gameViewContainer");
                gameShellView = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(gameShellView, view);
            this.c = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        LogUtil.LIZ("WorldActivity", "finish");
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
        WorldActivityManager.LJ = true;
    }

    @Override // android.app.Activity
    public final void onRestart() {
        super.onRestart();
        LogUtil.LIZ("WorldActivity", "onRestart");
        C12QL.LIZ.onContainerLifeEvent("ActivityRestart");
    }

    public final void Y3() {
        PopupToast popupToast = this.i;
        if (popupToast == null || popupToast.LJIIIZ) {
            return;
        }
        try {
            if (popupToast.LIZLLL.isShowing()) {
                popupToast.LIZLLL.dismiss();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.world.WorldActivity", "dismissLoadingToast", "java/lang/Throwable", ProfileManager.VERSION);
            LogUtil.LIZJ("WorldActivity", "dismissLoadingToast", th);
            WorldTechMonitor.monitorException("dismissLoadingToast", th);
        }
        this.i = null;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        LogUtil.LIZ("WorldActivity", "onPause");
        this.k = false;
        WorldTechMonitor.containerFlow(0L, "Pause", null, null);
        Lazy lazy = HamletPool.LIZ;
        RunnableC19798112Rk runnable = WorldActivityManager.LJIILJJIL;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        QmiHandler.removeCallbacks2((Handler) HamletPool.LIZJ.getValue(), runnable);
        ISCXGameProxy iSCXGameProxyLIZIZ = WorldActivityManager.LIZIZ();
        if (iSCXGameProxyLIZIZ != null) {
            iSCXGameProxyLIZIZ.LJJIII();
        }
        ISCXGameProxy iSCXGameProxyLIZIZ2 = WorldActivityManager.LIZIZ();
        if (iSCXGameProxyLIZIZ2 != null) {
            iSCXGameProxyLIZIZ2.LJIJJLI(false);
        }
        C12QL.LIZ.onContainerLifeEvent("ActivityPause");
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        LogUtil.LIZ("WorldActivity", "onResume");
        this.k = true;
        ISCXGameProxy iSCXGameProxyLIZIZ = WorldActivityManager.LIZIZ();
        if (iSCXGameProxyLIZIZ != null) {
            iSCXGameProxyLIZIZ.LJIJ();
        }
        ISCXGameProxy iSCXGameProxyLIZIZ2 = WorldActivityManager.LIZIZ();
        if (iSCXGameProxyLIZIZ2 != null) {
            iSCXGameProxyLIZIZ2.LJIJJLI(true);
        }
        if (!C12R8.LJIIJ()) {
            Lazy lazy = HamletPool.LIZ;
            RunnableC19798112Rk runnable = WorldActivityManager.LJIILJJIL;
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            QmiHandler.removeCallbacks2((Handler) HamletPool.LIZJ.getValue(), runnable);
            HamletPool.LIZIZ(500L, runnable);
        }
        WorldTechMonitor.containerFlow(0L, "Resume", null, null);
        C12QL.LIZ.onContainerLifeEvent("ActivityResume");
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
        LogUtil.LIZ("WorldActivity", "onStart");
        if (C12R8.LJ) {
            Iterator<Map.Entry<String, C12RH>> it = C12RH.LJIIJ.entrySet().iterator();
            while (it.hasNext()) {
                C12RH value = it.next().getValue();
                if (!value.LJFF) {
                    value.LJFF = true;
                    value.LIZLLL(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        LogUtil.LIZ("WorldActivity", "onStop");
        if (C12R8.LJ) {
            Iterator<Map.Entry<String, C12RH>> it = C12RH.LJIIJ.entrySet().iterator();
            while (it.hasNext()) {
                final C12RH value = it.next().getValue();
                if (value.LJFF) {
                    value.LJFF = false;
                    value.LJIIIIZZ.post(new Runnable() { // from class: X.12Rn
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            QmiHandler.removeCallbacksAndMessages2(value.LJIIIIZZ, null);
                        }
                    });
                }
            }
            LogUtil.LIZ("WorldActivity", "pause All PerfMonitor");
        }
        WorldTechMonitor.containerFlow(0L, "Stop", null, null);
        if (C12QM.LIZ().LIZIZ() && !WorldActivityManager.LJ) {
            final AFLambdaS337S0000000_39 aFLambdaS337S0000000_39 = AFLambdaS337S0000000_39.get$arr$(573);
            try {
                C12QL.LIZ("saveMenuState", null, new VBridgeCallback() { // from class: X.12RO
                    @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback
                    public final void onTimeout() {
                    }

                    @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback
                    public final void onSuccess(JSONObject jSONObject) {
                        Object obj;
                        Lazy lazy = LogUtil.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("saveMenuState success:");
                        if (C12TL.LIZJ()) {
                            obj = jSONObject;
                        } else {
                            obj = "";
                        }
                        sb.append(obj);
                        LogUtil.LIZ("WorldActivity", StringBuilderCache.release(sb));
                        WorldActivityManager.LJI = jSONObject;
                        aFLambdaS337S0000000_39.invoke();
                    }

                    @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback
                    public final void onFailed(int i, String str) {
                        Lazy lazy = LogUtil.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("saveMenuState failed:code:");
                        sb.append(i);
                        sb.append(",failMsg:");
                        sb.append(str);
                        LogUtil.LIZIZ("WorldActivity", StringBuilderCache.release(sb));
                        aFLambdaS337S0000000_39.invoke();
                    }
                });
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.world.WorldActivityManager", "saveMenuState", "java/lang/Exception", ProfileManager.VERSION);
                WorldTechMonitor.monitorException("saveMenuState", e.getMessage());
                Lazy lazy = LogUtil.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("saveMenuState error:");
                sb.append(e.getMessage());
                LogUtil.LIZIZ("WorldActivity", StringBuilderCache.release(sb));
            }
        }
        C12QL.LIZ.onContainerLifeEvent("ActivityStop");
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.world.WorldActivity", "com_ss_android_ugc_aweme_hamlet_impl_world_WorldActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ham.im.world.WorldActivity", "com_ss_android_ugc_aweme_hamlet_impl_world_WorldActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        h4(false);
        super.onDestroy();
        LogUtil.LIZ("WorldActivity", "onDestroy");
        ImmersionBar.with(this).destroy();
        Z3();
        HamletMenuLynxView hamletMenuLynxView = this.d;
        if (hamletMenuLynxView != null) {
            AnnieXLynxView annieXLynxView = hamletMenuLynxView.d;
            if (annieXLynxView != null) {
                annieXLynxView.destroy();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(hamletMenuLynxView.getRootView());
        }
        this.d = null;
        WorldActivityManager worldActivityManager = WorldActivityManager.LIZ;
        WorldActivityManager.LJIILIIL = true;
        Disposable disposable = WorldActivityManager.LJIIIIZZ;
        if (disposable != null) {
            disposable.dispose();
        }
        C12R8.LIZJ = null;
        if (!WorldActivityManager.LJ) {
            Activity[] activityStack = ActivityStack.getActivityStack();
            StringBuilder sb = new StringBuilder("ActivityStack:");
            if (activityStack != null) {
                Iterator it = ArrayIteratorKt.iterator(activityStack);
                while (it.hasNext()) {
                    sb.append(it.next().getClass().getName());
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            WorldTechMonitor.monitorException("system_kill_activity", sb.toString());
            WorldActivityManager.LJII = true;
        } else {
            WorldActivityManager.LJFF();
            LogUtil.LIZ("WorldActivity", "releaseAll in onDestroy");
            WorldTechMonitor.LIZ.setRecovery(false);
        }
        WorldActivityManager.LJIIJJI = null;
        WorldActivityManager.LJIIIIZZ = null;
        C0HET c0het = C0HEU.LIZ;
        ((CopyOnWriteArrayList) c0het.LIZIZ).remove(worldActivityManager);
        if (((CopyOnWriteArrayList) c0het.LIZIZ).isEmpty()) {
            C0HEP c0hep = c0het.LIZ;
            if (!c0hep.LIZ) {
                if (C12TL.LIZJ()) {
                    LogUtil.LIZ("TakeScreenshotManager", "observers is unregister");
                }
            } else {
                try {
                    if (c0hep.LIZIZ != null) {
                        C0HEP.LIZIZ(c0hep.LJ.getContentResolver(), c0hep.LIZIZ);
                    }
                    if (c0hep.LIZJ != null) {
                        C0HEP.LIZIZ(c0hep.LJ.getContentResolver(), c0hep.LIZJ);
                    }
                    c0hep.LIZIZ = null;
                    c0hep.LIZJ = null;
                    c0hep.LIZ = false;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.scr.TakeScreenshotManager", "unregisterTakeScreenshotObserver", "java/lang/Exception", ProfileManager.VERSION);
                    LogUtil.LIZJ("TakeScreenshotManager", "unregisterTakeScreenShotObserver", e);
                    WorldTechMonitor.containerFlow(0L, "screenshot", "unregister_fail", "");
                }
            }
        }
        try {
            getSupportFragmentManager().unregisterFragmentLifecycleCallbacks(this.f10329m);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ham.im.world.WorldActivity", "odes", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.base.activity.IActivityResult
    public final void setActivityResultListener(ActivityResultListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.l = listener;
    }

    public final void setDebugInfoContainer(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.e = view;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        LogUtil.LIZ("WorldActivity", "onNewIntent");
    }

    public static void k4(WorldActivity worldActivity) {
        C12QL.LIZ.LIZIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("showLoadingProgress", Boolean.TRUE)));
    }

    public final void h4(boolean z) {
        if ((!isFinishing() || !z) && C12TL.LIZJ()) {
            if (z) {
                ((ArrayList) C12RJ.LIZ).clear();
                Function0<Unit> function0 = C12RJ.LIZIZ;
                if (function0 != null) {
                    function0.invoke();
                }
                C0WUC c0wuc = C0WUC.LIZ;
                C0WUC.LJFF = 0.0f;
                C0WUC.LJI = 0.0f;
                C0WUC.LJII = 0.0f;
                c0wuc.LIZJ(this, false);
                return;
            }
            LogUtil.LIZ("DebugBallManager", "removeDebugBall");
            C0WUC.LIZIZ();
            C0WUC.LIZIZ = null;
            C19793912Pu.LJIJI = null;
            C0WUC.LJ = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        String str;
        boolean z;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, newConfig);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.world.WorldActivity", "INVOKESPECIAL_com_ss_android_ugc_aweme_hamlet_impl_world_WorldActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onConfigurationChanged, configOrientation = ");
        sb.append(newConfig.orientation);
        sb.append(",requestedOrientation = ");
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(this));
        LogUtil.LIZ("WorldActivity", StringBuilderCache.release(sb));
        if (newConfig.orientation == 2) {
            str = "landscape";
        } else {
            str = "portrait";
        }
        VBridgeManager.call(VBridgeManager.TUNNEL_UNITY, "dyRequestedOrientation", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("orientation", str)), null);
        C12QL.LIZ("onScreenOrientation", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("orientation", str)), null);
        ISCXGameProxy iSCXGameProxyLIZIZ = C12R8.LIZIZ();
        if (iSCXGameProxyLIZIZ != null) {
            iSCXGameProxyLIZIZ.LJIILIIL();
        }
        if (C12TL.LIZJ()) {
            C0WUC c0wuc = C0WUC.LIZ;
            C0WUC.LIZIZ();
            if (newConfig.orientation == 2) {
                z = true;
            } else {
                z = false;
            }
            c0wuc.LIZJ(this, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        String str;
        boolean z;
        boolean z2;
        HamletMenuLynxView hamletMenuLynxView;
        HamletMenuLynxView hamletMenuLynxView2;
        HamletMenuLynxView hamletMenuLynxView3;
        String name = WorldActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 128);
        super.onCreate(bundle);
        LogUtil.LIZ("WorldActivity", "onCreate");
        try {
            ImmersionBar immersionBarWith = ImmersionBar.with(this);
            immersionBarWith.transparentNavigationBar();
            immersionBarWith.init();
            Window window = getWindow();
            if (window != null) {
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 5894);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.world.WorldActivity", "com_ss_android_ugc_aweme_hamlet_impl_world_WorldActivity__onCreate$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            Lazy lazy = LogUtil.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ImmersionBar init error:");
            sb.append(e.getMessage());
            LogUtil.LIZIZ("WorldActivity", StringBuilderCache.release(sb));
            WorldTechMonitor.monitorException("ImmersionBar_init_error", e.getMessage());
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d1501);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        if (!DebugHelper.LIZ() || !DebugHelper.LJIIJJI) {
            DebugHelper.LJIIL = C12QX.LIZ().LIZ();
        }
        if (DebugHelper.LIZ() && DebugHelper.LJIIZILJ) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 0);
        }
        View viewFindViewById = findViewById(R.id.r6y);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.a = (RelativeLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.jt1);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.b = (GameShellView) viewFindViewById2;
        this.d = (HamletMenuLynxView) findViewById(R.id.qa0);
        View viewFindViewById3 = findViewById(R.id.eze);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        setDebugInfoContainer(viewFindViewById3);
        View viewFindViewById4 = findViewById(R.id.wue);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById4;
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.f = textView;
        View viewFindViewById5 = findViewById(R.id.wuh);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById5;
        Intrinsics.checkNotNullParameter(textView2, "<set-?>");
        this.g = textView2;
        View viewFindViewById6 = findViewById(R.id.wuf);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById6;
        Intrinsics.checkNotNullParameter(textView3, "<set-?>");
        this.h = textView3;
        WorldActivityManager worldActivityManager = WorldActivityManager.LIZ;
        if (WorldActivityManager.LJIIIIZZ()) {
            WorldTechMonitor.LIZ.setRecovery(true);
            X3();
            WorldTechMonitor.containerFlow(0L, "native_recovery", null, null);
        }
        final RelativeLayout rootView = this.a;
        if (rootView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            rootView = null;
        }
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        WorldActivityManager.LJIIL = false;
        WorldActivityManager.LJIILIIL = false;
        WorldActivityManager.LJ = false;
        WorldActivityManager.LJIIJJI = this;
        WorldActivityManager.LIZLLL = false;
        WorldActivityManager.LJFF = false;
        WorldActivityManager.LJIIIZ = false;
        WorldActivityManager.LJIIJ = false;
        Intent intent = getIntent();
        if (intent != null) {
            stringExtra = intent.getStringExtra("launch_schema");
        } else {
            stringExtra = null;
        }
        WorldActivityManager.LIZIZ = stringExtra;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("parseLaunchData, launchSchema:");
        sb2.append(WorldActivityManager.LIZIZ);
        LogUtil.LIZ("WorldActivity", StringBuilderCache.release(sb2));
        C12SM c12sm = WorldLaunchData.Companion;
        String str2 = WorldActivityManager.LIZIZ;
        c12sm.getClass();
        DebugHelper.LIZLLL = C12SM.LIZ(str2).getLynxSource();
        C12R8.LIZ.LJI();
        C12R8.LIZJ = this;
        C405550FoU.LIZJ("open_world_ui", null);
        C437800GzP c437800GzP = C437800GzP.LIZ;
        Application context = C1223300hpV.LIZ();
        c437800GzP.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context.getApplicationContext(), c437800GzP, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ham.im.uti.bat", "regbat2rec4", "java/lang/Exception", ProfileManager.VERSION);
            Lazy lazy2 = LogUtil.LIZ;
            LogUtil.LIZIZ("BatteryUtils", "registerBatteryReceiver error: " + e2);
        }
        WorldActivityManager.LJIIIIZZ = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(218), 132));
        WorldActivity worldActivity = WorldActivityManager.LJIIJJI;
        if (worldActivity != null && (hamletMenuLynxView3 = worldActivity.d) != null) {
            hamletMenuLynxView3.setWorldLaunchSchema(WorldActivityManager.LIZIZ);
        }
        WorldActivity worldActivity2 = WorldActivityManager.LJIIJJI;
        if (worldActivity2 != null && (hamletMenuLynxView2 = worldActivity2.d) != null) {
            hamletMenuLynxView2.LIZIZ();
        }
        WorldActivity worldActivity3 = WorldActivityManager.LJIIJJI;
        if (worldActivity3 != null && (hamletMenuLynxView = worldActivity3.d) != null) {
            hamletMenuLynxView.f = (InterfaceC2323431FqM[]) ArraysKt___ArraysJvmKt.plus(hamletMenuLynxView.f, new InterfaceC2323431FqM() { // from class: X.12Ra
                @Override // X.InterfaceC2323431FqM
                public final void onFirstScreen() {
                }

                @Override // X.InterfaceC2323431FqM
                public final void onLoadFailed(String str3) {
                }

                @Override // X.InterfaceC2323431FqM
                public final void onReceivedError(LynxError lynxError) {
                }

                @Override // X.InterfaceC2323431FqM
                public final void onLoadSuccess() {
                    HamletMenuLynxView hamletMenuLynxView4;
                    WorldActivity worldActivity4 = WorldActivityManager.LJIIJJI;
                    if (worldActivity4 != null && (hamletMenuLynxView4 = worldActivity4.d) != null) {
                        int width = rootView.getWidth();
                        int height = rootView.getHeight();
                        AnnieXLynxView annieXLynxView = hamletMenuLynxView4.d;
                        if (annieXLynxView != null) {
                            annieXLynxView.updateScreenMetrics(width, height);
                        }
                    }
                }
            });
        }
        WorldTechMonitor.containerFlow(0L, "StartLoadLynx", null, null);
        C0HET c0het = C0HEU.LIZ;
        if (((CopyOnWriteArrayList) c0het.LIZIZ).isEmpty()) {
            LogUtil.LIZ("OnUserCaptureScreenManager", "registerOnUserCaptureScreen");
            C0HEP c0hep = c0het.LIZ;
            if (c0hep.LIZ) {
                if (C12TL.LIZJ()) {
                    LogUtil.LIZ("TakeScreenshotManager", "observers is register");
                }
            } else {
                try {
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 33) {
                        str = "android.permission.READ_MEDIA_IMAGES";
                    } else {
                        str = "android.permission.READ_EXTERNAL_STORAGE";
                    }
                    if (ContextCompat.checkSelfPermission(c0hep.LJ, str) != 0) {
                        LogUtil.LIZLLL("TakeScreenshotManager", "no storage permission");
                        WorldTechMonitor.containerFlow(0L, "screenshot", "no_storage_permission", "");
                        z = false;
                    } else {
                        WorldTechMonitor.containerFlow(0L, "screenshot", "has_storage_permission", "");
                        z = true;
                    }
                    LogUtil.LIZLLL("TakeScreenshotManager", "registerTakeScreenShotObserver");
                    if (c0hep.LIZIZ == null) {
                        try {
                            c0hep.LIZIZ = new C0HEO(MediaStore.Images.Media.INTERNAL_CONTENT_URI, c0hep.LIZLLL, Boolean.valueOf(z));
                        } catch (Throwable th) {
                            th = th;
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.scr.TakeScreenshotManager", "registerTakeScreenshotObserver", "java/lang/Throwable", ProfileManager.VERSION);
                            LogUtil.LIZJ("TakeScreenshotManager", "registerTakeScreenShotObserver", th);
                            WorldTechMonitor.containerFlow(0L, "screenshot", "register_fail", "");
                            ((CopyOnWriteArrayList) c0het.LIZIZ).add(worldActivityManager);
                            h4(true);
                            BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1128.b19384.c0.d0", (String) null);
                            getSupportFragmentManager().registerFragmentLifecycleCallbacks(this.f10329m, true);
                        }
                    }
                    if (c0hep.LIZJ == null) {
                        c0hep.LIZJ = new C0HEO(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, c0hep.LIZLLL, Boolean.valueOf(z));
                    }
                    if (i > 28) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    C0HEP.LIZ(c0hep.LJ.getContentResolver(), MediaStore.Images.Media.INTERNAL_CONTENT_URI, z2, c0hep.LIZIZ);
                    C0HEP.LIZ(c0hep.LJ.getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, z2, c0hep.LIZJ);
                    c0hep.LIZ = true;
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }
        ((CopyOnWriteArrayList) c0het.LIZIZ).add(worldActivityManager);
        h4(true);
        BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1128.b19384.c0.d0", (String) null);
        try {
            getSupportFragmentManager().registerFragmentLifecycleCallbacks(this.f10329m, true);
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ham.im.world.WorldActivity", "com_ss_android_ugc_aweme_hamlet_impl_world_WorldActivity__onCreate$___twin___", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), WorldActivity.class.getName(), null);
        }
        if (keyEvent != null && keyEvent.getAction() == 0 && i == 4) {
            C12QL.LIZ("closeRoom", null, null);
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void c4(int i, int i2) {
        AnnieXLynxView annieXLynxView;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        RelativeLayout relativeLayout = this.a;
        GameShellView gameShellView = null;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            relativeLayout = null;
        }
        int width = (relativeLayout.getWidth() * i) / 100;
        RelativeLayout relativeLayout2 = this.a;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            relativeLayout2 = null;
        }
        int height = (relativeLayout2.getHeight() * i2) / 100;
        HamletMenuLynxView hamletMenuLynxView = this.d;
        if (hamletMenuLynxView != null && (layoutParams2 = hamletMenuLynxView.getLayoutParams()) != null) {
            layoutParams2.width = width;
        }
        HamletMenuLynxView hamletMenuLynxView2 = this.d;
        if (hamletMenuLynxView2 != null && (layoutParams = hamletMenuLynxView2.getLayoutParams()) != null) {
            layoutParams.height = height;
        }
        GameShellView gameShellView2 = this.b;
        if (gameShellView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gameViewContainer");
            gameShellView2 = null;
        }
        gameShellView2.getLayoutParams().width = width;
        GameShellView gameShellView3 = this.b;
        if (gameShellView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gameViewContainer");
        } else {
            gameShellView = gameShellView3;
        }
        gameShellView.getLayoutParams().height = height;
        HamletMenuLynxView hamletMenuLynxView3 = this.d;
        if (hamletMenuLynxView3 != null && (annieXLynxView = hamletMenuLynxView3.d) != null) {
            annieXLynxView.updateScreenMetrics(width, height);
        }
    }

    public final void l4(final String msg, final String extra) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivity$showQuitAlertDialog$btnAction$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                String strRelease;
                if (extra.length() == 0) {
                    strRelease = msg;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(msg);
                    sb.append('(');
                    sb.append(extra);
                    sb.append(')');
                    strRelease = StringBuilderCache.release(sb);
                }
                C12R8.LIZ(true, strRelease);
                return Unit.INSTANCE;
            }
        };
        if (!isFinishing() && !isDestroyed()) {
            Z3();
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(this);
            duxAlertDialogBuilder.title("进程启动失败");
            duxAlertDialogBuilder.message(msg);
            duxAlertDialogBuilder.horizontalButton();
            DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, "退出", new ACListenerS22S2100000_39(msg, function0, 2), (ButtonStyleController.TextColorType) null, 4, (Object) null);
            duxAlertDialogBuilder.cancelable(false);
            DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
            duxAlertDialogBuild.setCanceledOnTouchOutside(false);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(duxAlertDialogBuild, new DialogInterface.OnDismissListener() { // from class: X.12Rw
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    LogUtil.LIZ("WorldActivity", "ConfirmDialog, onDismiss");
                }
            });
            duxAlertDialogBuild.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.12Ry
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    LogUtil.LIZ("WorldActivity", "ConfirmDialog, onShow");
                }
            });
            this.j = duxAlertDialogBuild;
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuild);
            WorldTechMonitor.containerFlow(0L, "showAlertDialog", msg, null);
            return;
        }
        LogUtil.LIZIZ("WorldActivity", "showAlertDialog, state invalid");
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("WorldActivity");
        }
        super.onActivityResult(i, i2, intent);
        C12QU c12qu = WorldActivityManager.LIZJ;
        if (c12qu != null) {
            c12qu.LJI(i, i2);
        }
        ActivityResultListener activityResultListener = this.l;
        if (activityResultListener != null) {
            activityResultListener.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0060  */
    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onRequestPermissionsResult(int r11, java.lang.String[] r12, int[] r13) {
        /*
            r10 = this;
            boolean r0 = com.ss.android.ugc.aweme.experiment.LocationStateOptAB.isCacheEnable()
            if (r0 == 0) goto Lb
            java.lang.String r0 = "permission-activity"
            com.ss.android.ugc.aweme.utils.LocationStateHelper.dispatchStateChanged(r0)
        Lb:
            java.lang.String r0 = "permissions"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "grantResults"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            r2 = 102611(0x190d3, float:1.43789E-40)
            r6 = r10
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L60
            r0 = 3
            java.lang.Object[] r7 = new java.lang.Object[r0]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r11)
            r1 = 0
            r7[r1] = r0
            r0 = 1
            r7[r0] = r12
            r0 = 2
            r7[r0] = r13
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L60
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I[Ljava/lang/String;[I)V"
            r9.<init>(r1, r0)
            r0 = 798751978(0x2f9bfcea, float:2.8374042E-10)
            r9.setHashTokenValue(r0)
            r9.psm = r1
            r3 = 102611(0x190d3, float:1.43789E-40)
            java.lang.String r4 = "com/ss/android/ugc/aweme/base/AmeActivity"
            java.lang.String r5 = "onRequestPermissionsResult"
            java.lang.String r8 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L60
        L5c:
            com.ss.android.ugc.aweme.utils.permission.AwemePermissionUtils.onRequestPermissionsResult(r6, r11, r12, r13)
            return
        L60:
            super.onRequestPermissionsResult(r11, r12, r13)
            goto L5c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivity.onRequestPermissionsResult(int, java.lang.String[], int[]):void");
    }

    public static void n4(final WorldActivity worldActivity, final String msg, boolean z, final DuxToastLocation location, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            location = new DuxToastCenterLocation(0, 0);
        }
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(location, "location");
        if (!z) {
            TimonTransmit.android_app_Activity_runOnUiThread(worldActivity, new Runnable() { // from class: X.12EU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C12TL.LJ(this.a, msg, location);
                }
            });
        } else {
            if (!C12TL.LIZJ()) {
                return;
            }
            TimonTransmit.android_app_Activity_runOnUiThread(worldActivity, new Runnable() { // from class: X.0X2G
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    WorldActivity worldActivity2 = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("【仅内测显示】");
                    sb.append(msg);
                    C12TL.LJ(worldActivity2, StringBuilderCache.release(sb), location);
                }
            });
        }
    }

    public static void j4(WorldActivity worldActivity, String title, String msg, String str, Function0 function0, String extra, int i) {
        String str2 = str;
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            function0 = null;
        }
        if ((i & 32) != 0) {
            extra = "";
        }
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(extra, "extra");
        ALambdaS75S2100000_35 aLambdaS75S2100000_35 = new ALambdaS75S2100000_35(extra, msg, (String) null, (Function0<Unit>) 3);
        if (str2 == null) {
            str2 = "重启";
        }
        worldActivity.d4(title, msg, "退出", aLambdaS75S2100000_35, str2, new ALambdaS870S0100000_39(function0, (Function0<Unit>) 502), false);
    }

    public final DuxAlertDialog d4(String title, String msg, String leftBtnText, Function0<Unit> function0, String rightBtnText, Function0<Unit> function02, boolean z) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(leftBtnText, "leftBtnText");
        Intrinsics.checkNotNullParameter(rightBtnText, "rightBtnText");
        if (!isFinishing() && !isDestroyed()) {
            Z3();
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(this);
            duxAlertDialogBuilder.title(title);
            duxAlertDialogBuilder.message(msg);
            duxAlertDialogBuilder.horizontalButton();
            DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, leftBtnText, new ACListenerS22S2100000_39(msg, leftBtnText, function0, 0), (ButtonStyleController.TextColorType) null, 4, (Object) null);
            DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, rightBtnText, new ACListenerS22S2100000_39(msg, rightBtnText, function02, 1), (ButtonStyleController.TextColorType) null, 4, (Object) null);
            duxAlertDialogBuilder.cancelable(z);
            DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
            duxAlertDialogBuild.setCanceledOnTouchOutside(z);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(duxAlertDialogBuild, new DialogInterface.OnDismissListener() { // from class: X.12Rv
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    LogUtil.LIZ("WorldActivity", "ConfirmDialog, onDismiss");
                }
            });
            duxAlertDialogBuild.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.12Rx
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    LogUtil.LIZ("WorldActivity", "ConfirmDialog, onShow");
                }
            });
            this.j = duxAlertDialogBuild;
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuild);
            WorldTechMonitor.containerFlow(0L, "showDialog", msg, null);
            return duxAlertDialogBuild;
        }
        LogUtil.LIZIZ("WorldActivity", "showConfirmDialog, state invalid");
        return null;
    }
}
