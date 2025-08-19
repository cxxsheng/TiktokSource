package com.bytedance.oscar.module.director.business;

import X.AbstractC858210Xeq;
import X.C0G0J;
import X.C0WE0;
import X.C0WSS;
import X.C0WT7;
import X.C827700WSf;
import X.C857890XeK;
import X.C858090Xee;
import X.InterfaceC827660WSb;
import X.InterfaceC857830XeE;
import X.InterfaceC858220Xer;
import X.WindowCallbackC1907240zcd;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.api.director.DirectorModuleApi;
import com.bytedance.oscar.channel.CmdManager;
import com.bytedance.oscar.channel.model.BDRRUIGesture;
import com.bytedance.oscar.channel.model.BaseInfo;
import com.bytedance.oscar.channel.model.GraphData;
import com.bytedance.oscar.channel.model.OptionModel;
import com.bytedance.oscar.common.lifecircle.AppLifeCircleMgr;
import com.bytedance.oscar.common.view.AppWindows;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.oscar.threads.OscarDispatcher;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class DirectorTask extends AbstractC858210Xeq implements C0WT7, InterfaceC827660WSb, C0WSS {
    public static final /* synthetic */ KProperty[] i;
    public static boolean j;
    public final Lazy b;
    public float c;
    public float d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(DirectorTask.class), "mDirectorApi", "getMDirectorApi()Lcom/bytedance/oscar/api/director/DirectorModuleApi;");
        Reflection.property1(propertyReference1Impl);
        i = new KProperty[]{propertyReference1Impl};
    }

    public final DirectorModuleApi LJIIJ() {
        Lazy lazy = this.b;
        KProperty[] kPropertyArr = i;
        return (DirectorModuleApi) lazy.getValue();
    }

    @Override // X.C0WSS, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // X.C0WSS, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // X.C0WSS, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // X.C0WSS, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // X.C0WSS, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // X.C0WSS, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // X.InterfaceC856810Xca
    public final Unit run() {
        LLog.LIZIZ("DirectorTask", "DirectorTask load success", new Object[0]);
        return Unit.INSTANCE;
    }

    public DirectorTask(C827700WSf c827700WSf) {
        super(c827700WSf);
        this.b = C0G0J.LIZ(AFLambdaS318S0000000_20.get$arr$(126));
    }

    @Override // X.C0WSS, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        OscarDispatcher.LJI.getClass();
        OscarDispatcher.LIZ().execute(new C0WE0(this, activity));
    }

    @Override // X.InterfaceC827660WSb
    public final void LIZJ(String str) {
        LLog.LIZJ("DirectorTask", "onForeground", new Object[0]);
        DirectorModuleApi directorModuleApiLJIIJ = LJIIJ();
        if (directorModuleApiLJIIJ != null && directorModuleApiLJIIJ.isCapturing()) {
            OscarDispatcher.LJI.getClass();
            OscarDispatcher.LIZ().execute(new Runnable() { // from class: X.0XeU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    OptionModel optionModel = new OptionModel();
                    optionModel.setOperationType("activate_app");
                    optionModel.setDelay(5);
                    CmdManager.LJJI.getClass();
                    CmdManager.LJIILIIL.add(optionModel);
                }
            });
        }
    }

    @Override // X.InterfaceC827660WSb
    public final void LIZLLL(String str) {
        LLog.LIZJ("DirectorTask", "onBackground", new Object[0]);
        DirectorModuleApi directorModuleApiLJIIJ = LJIIJ();
        if (directorModuleApiLJIIJ != null && directorModuleApiLJIIJ.isCapturing()) {
            OscarDispatcher.LJI.getClass();
            OscarDispatcher.LIZ().execute(new Runnable() { // from class: X.0XeT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    OptionModel optionModel = new OptionModel();
                    optionModel.setOperationType("enter_home");
                    optionModel.setDelay(5);
                    CmdManager.LJJI.getClass();
                    CmdManager.LJIILIIL.add(optionModel);
                }
            });
        }
    }

    @Override // X.C0WT7
    public final void LJII(KeyEvent keyEvent) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call onKeyCanceled, eventAction:");
        sb.append(keyEvent.getAction());
        sb.append(", keyCode:");
        sb.append(keyEvent.getKeyCode());
        LLog.LIZIZ("DirectorTask", StringBuilderCache.release(sb), new Object[0]);
    }

    @Override // X.C0WT7
    public final void LJIIIIZZ(MotionEvent motionEvent) {
        CmdManager.LJJI.getClass();
        if (CmdManager.LJ()) {
            LLog.LIZJ("CmdManager", "collectGraphOnTouchDownBefore", new Object[0]);
            GraphData graphData = new GraphData();
            CmdManager.LIZLLL.put(Long.valueOf(motionEvent.getDownTime()), graphData);
            InterfaceC857830XeE interfaceC857830XeE = CmdManager.LJIILJJIL;
            if (interfaceC857830XeE == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cmdCallback");
            }
            graphData.setDid(interfaceC857830XeE.LJJII());
            BaseInfo baseInfo = new BaseInfo();
            InterfaceC857830XeE interfaceC857830XeE2 = CmdManager.LJIILJJIL;
            if (interfaceC857830XeE2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cmdCallback");
            }
            baseInfo.setAppId(interfaceC857830XeE2.appId());
            InterfaceC857830XeE interfaceC857830XeE3 = CmdManager.LJIILJJIL;
            if (interfaceC857830XeE3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cmdCallback");
            }
            baseInfo.setAppVersion(interfaceC857830XeE3.versionName());
            InterfaceC857830XeE interfaceC857830XeE4 = CmdManager.LJIILJJIL;
            if (interfaceC857830XeE4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cmdCallback");
            }
            baseInfo.setDid(interfaceC857830XeE4.LJJII());
            InterfaceC857830XeE interfaceC857830XeE5 = CmdManager.LJIILJJIL;
            if (interfaceC857830XeE5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cmdCallback");
            }
            baseInfo.setUid(interfaceC857830XeE5.LJJ());
            InterfaceC857830XeE interfaceC857830XeE6 = CmdManager.LJIILJJIL;
            if (interfaceC857830XeE6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cmdCallback");
            }
            baseInfo.setUdid(interfaceC857830XeE6.LJJIIJZLJL());
            graphData.setBase_info(baseInfo);
            return;
        }
        if (!CmdManager.LJJIFFI()) {
            return;
        }
        final BDRRUIGesture bDRRUIGesture = new BDRRUIGesture();
        bDRRUIGesture.setType(-1);
        bDRRUIGesture.setAbsoluteTimeMs(System.currentTimeMillis());
        OscarDispatcher.LJI.getClass();
        OscarDispatcher.LIZ().execute(new Runnable() { // from class: X.0WTL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CmdManager.LJJI.getClass();
                CmdManager.LJI.add(bDRRUIGesture);
            }
        });
        CmdManager.LIZJ.put(Long.valueOf(motionEvent.getDownTime()), bDRRUIGesture);
    }

    @Override // X.C0WT7
    public void onKeyEvent(View view, KeyEvent keyEvent) {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call onKeyEvent: ");
        sb.append(keyEvent.getKeyCode());
        sb.append(", keyAction:");
        sb.append(keyEvent.getAction());
        LLog.LIZJ("DirectorTask", StringBuilderCache.release(sb), new Object[0]);
        DirectorModuleApi directorModuleApiLJIIJ = LJIIJ();
        if (directorModuleApiLJIIJ != null && directorModuleApiLJIIJ.isCapturing() && keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 4) {
            OscarDispatcher.LJI.getClass();
            OscarDispatcher.LIZ().execute(new Runnable() { // from class: X.0XeP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CmdManager cmdManager = CmdManager.LJJI;
                    cmdManager.getClass();
                    CmdManager.OscarOptionCopyOnWriteArrayList oscarOptionCopyOnWriteArrayList = CmdManager.LJIILIIL;
                    cmdManager.getClass();
                    LLog.LIZIZ("CmdManager", "insert generateBackKey", new Object[0]);
                    OptionModel optionModel = new OptionModel();
                    optionModel.setOperationType("key_back");
                    optionModel.setDelay(1);
                    oscarOptionCopyOnWriteArrayList.add(optionModel);
                }
            });
        }
        CmdManager.LJJI.getClass();
        if (CmdManager.LJ() && keyEvent.getAction() == 1) {
            WindowCallbackC1907240zcd windowCallbackC1907240zcdLJ = AppWindows.LJ();
            if (windowCallbackC1907240zcdLJ == null || (window = windowCallbackC1907240zcdLJ.b) == null || (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) == null || viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getRootView() == null) {
                Intrinsics.throwNpe();
            }
        }
    }

    @Override // X.C0WT7
    public final void LJI(View view, String str, String str2) {
        DirectorModuleApi directorModuleApiLJIIJ = LJIIJ();
        if (directorModuleApiLJIIJ != null && directorModuleApiLJIIJ.isCapturing()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPageOut:");
            sb.append(str);
            sb.append(", tag:");
            sb.append(str2);
            LLog.LIZIZ("DirectorTask", StringBuilderCache.release(sb), new Object[0]);
            if (view != null) {
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnWindowAttachListener(C857890XeK.LIZJ);
                }
                ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
                if (viewTreeObserver2 != null) {
                    viewTreeObserver2.removeOnGlobalFocusChangeListener(C857890XeK.LIZLLL);
                }
            }
            if (C858090Xee.LIZ.remove(view) != null) {
                LLog.LIZIZ("EditTextCapture", "解除了键盘弹起/消失的监听", new Object[0]);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.0XeV, java.lang.Object] */
    @Override // X.C0WT7
    public final void LJIIIZ(final View view, String str, String str2) {
        CmdManager.LJJI.getClass();
        if (CmdManager.LJIIZILJ) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageIn:");
        sb.append(str);
        sb.append(", tag:");
        sb.append(str2);
        LLog.LIZIZ("DirectorTask", StringBuilderCache.release(sb), new Object[0]);
        C857890XeK.LIZ = view;
        if (!ViewCompat.isAttachedToWindow(view)) {
            view.getViewTreeObserver().addOnWindowAttachListener(C857890XeK.LIZJ);
        } else {
            C857890XeK.LIZ(view.findFocus());
        }
        view.getViewTreeObserver().addOnGlobalFocusChangeListener(new ViewTreeObserver.OnGlobalFocusChangeListener() { // from class: X.0Xem
            @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
            public final void onGlobalFocusChanged(View view2, View view3) {
                C857890XeK.LIZ(view3);
            }
        });
        LLog.LIZIZ("EditTextCapture", "添加了键盘弹起/消失的监听", new Object[0]);
        final ?? r2 = new InterfaceC858220Xer() { // from class: X.0XeV
            @Override // X.InterfaceC858220Xer
            public final void onVisibilityChanged(boolean z) {
                CmdManager.LJJI.getClass();
                if (CmdManager.LJJIFFI() && !z) {
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0XeZ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            OscarDispatcher.LJI.getClass();
                            OscarDispatcher.LIZ().execute(new Runnable() { // from class: X.0XeX
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    OptionModel optionModel = new OptionModel();
                                    optionModel.setOperationType("hide_ime");
                                    optionModel.setDelay(1);
                                    CmdManager.LJJI.getClass();
                                    CmdManager.LJIILIIL.add(optionModel);
                                }
                            });
                        }
                    });
                }
                if (CmdManager.LJ() && !z) {
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0WG6
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            CmdManager cmdManager = CmdManager.LJJI;
                            AppLifeCircleMgr.g.getClass();
                            Activity topActivity = AppLifeCircleMgr.getTopActivity();
                            if (topActivity == null) {
                                Intrinsics.throwNpe();
                            }
                            Window window = topActivity.getWindow();
                            if (window == null) {
                                Intrinsics.throwNpe();
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                            Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "AppLifeCircleMgr.topActivity!!.window!!.decorView");
                            Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getRootView(), "AppLifeCircleMgr.topActi…ndow!!.decorView.rootView");
                            cmdManager.getClass();
                        }
                    });
                }
            }
        };
        Map<View, InterfaceC858220Xer> map = C858090Xee.LIZ;
        if (!map.containsKey(view)) {
            map.put(view, r2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0XeO
                public boolean a;
                public final int b = 148;
                public final Rect c = new Rect();

                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    float f = this.b;
                    Resources resources = view.getResources();
                    Intrinsics.checkExpressionValueIsNotNull(resources, "rootView.resources");
                    boolean z = true;
                    int iApplyDimension = (int) TypedValue.applyDimension(1, f, resources.getDisplayMetrics());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(view, this.c);
                    View rootView = view.getRootView();
                    Intrinsics.checkExpressionValueIsNotNull(rootView, "rootView.rootView");
                    int height = rootView.getHeight();
                    Rect rect = this.c;
                    if (height - (rect.bottom - rect.top) < iApplyDimension) {
                        z = false;
                    }
                    if (z == this.a) {
                        return;
                    }
                    this.a = z;
                    r2.onVisibilityChanged(z);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0162  */
    @Override // X.C0WT7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onTouchEvent(android.view.Window r25, android.view.View r26, android.view.MotionEvent r27) throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 1485
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.oscar.module.director.business.DirectorTask.onTouchEvent(android.view.Window, android.view.View, android.view.MotionEvent):void");
    }
}
