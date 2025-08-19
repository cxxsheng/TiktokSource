package com.ss.android.ugc.aweme.search.component.ui.input.keyboard.opt.view;

import X.C1214240hat;
import X.HandlerC1215470hcs;
import X.InterfaceC1215450hcq;
import X.InterfaceC1215460hcr;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Message;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.widget.PopupWindow;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.apimetric.WindowCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.search.component.ui.input.keyboard.opt.view.KeyboardStatePopupWindow;
import com.ss.android.ugc.aweme.search.component.ui.utils.SearchAiFoldAndPadUtils;
import com.ss.android.ugc.aweme.utils.imm.RomUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class KeyboardStatePopupWindow extends PopupWindow implements ViewTreeObserver.OnGlobalLayoutListener {
    public final Context a;
    public final View b;
    public final Window c;
    public final Boolean d;
    public final int e;
    public final String f;
    public int g;
    public Boolean h;
    public final int i;
    public int j;
    public boolean k;
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f12084m;
    public final HandlerC1215470hcs n;
    public final Rect o;
    public final int p;
    public Boolean q;
    public InterfaceC1215460hcr r;
    public InterfaceC1215450hcq s;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        if (this.q == null) {
            this.q = this.h;
        }
        Boolean bool = this.d;
        Boolean bool2 = Boolean.TRUE;
        if (!Intrinsics.areEqual(bool, bool2) || !Intrinsics.areEqual(this.q, bool2)) {
            Message messageObtainMessage = obtainMessage(this.p);
            Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
            QmiHandler.removeMessages2(this.n, this.p);
            sendMessageDelayed(messageObtainMessage, 40L);
        }
    }

    public static int LIZ(Context context, Window window) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (window != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), R.id.content);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getHeight();
            }
            return UIUtils.getScreenHeight(context);
        }
        if (context instanceof Activity) {
            Window window2 = ((Activity) context).getWindow();
            if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.content)) != null) {
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
            }
            return UIUtils.getScreenHeight(context);
        }
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        if (appMonitor.getCurrentActivity() != null) {
            Activity currentActivity = appMonitor.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(currentActivity.getWindow()), R.id.content).getHeight();
        }
        return UIUtils.getScreenHeight(context);
    }

    public KeyboardStatePopupWindow(Context context, View anchorView, Window window, Boolean bool, final boolean z) {
        Object objCreateFailure;
        LifecycleOwner lifecycleOwner;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        this.a = context;
        this.b = anchorView;
        this.c = window;
        this.d = bool;
        this.e = ScreenUtils.getStatusBarHeight();
        this.f = "KeyboardStatePopupWindow";
        View view = new View(context);
        setContentView(view);
        setWidth(0);
        setHeight(-1);
        setBackgroundDrawable(new ColorDrawable(0));
        setSoftInputMode(16);
        setInputMethodMode(1);
        int i = Build.VERSION.SDK_INT;
        setWindowLayoutType(1003);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), this);
        if (anchorView.getWindowToken() != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this, anchorView, 0, 0, 0);
        } else {
            anchorView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.ss.android.ugc.aweme.search.component.ui.input.keyboard.opt.view.KeyboardStatePopupWindow.1
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    if (KeyboardStatePopupWindow.this.b.getWindowToken() != null) {
                        final KeyboardStatePopupWindow keyboardStatePopupWindow = KeyboardStatePopupWindow.this;
                        TimonTransmit.android_view_View_post(v, new Runnable() { // from class: com.ss.android.ugc.aweme.search.component.ui.input.keyboard.opt.view.KeyboardStatePopupWindow$1$onViewAttachedToWindow$1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C1214240hat.LIZ(new ALambdaS857S0100000_26(keyboardStatePopupWindow, 858));
                            }
                        });
                    }
                }
            });
        }
        TimonTransmit.android_view_View_post(anchorView, new Runnable() { // from class: com.ss.android.ugc.aweme.search.component.ui.input.keyboard.opt.view.KeyboardStatePopupWindow.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (KeyboardStatePopupWindow.this.b.getWindowToken() != null) {
                    C1214240hat.LIZ(new ALambdaS857S0100000_26(KeyboardStatePopupWindow.this, 859));
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(KeyboardStatePopupWindow.this);
                }
            }
        });
        if (Intrinsics.areEqual(bool, Boolean.TRUE) && i >= 30 && window != null) {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setWindowInsetsAnimationCallback(new WindowInsetsAnimation.Callback() { // from class: X.0hcp
                    public long LIZ;

                    {
                        super(1);
                    }

                    @Override // android.view.WindowInsetsAnimation.Callback
                    public final void onEnd(WindowInsetsAnimation animation) {
                        boolean z2;
                        LifecycleOwner lifecycleOwner2;
                        Lifecycle lifecycle;
                        Lifecycle.State currentState;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        String str = this.LIZIZ.f;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("addWindowCallback onEnd startTime ");
                        sb.append(this.LIZ);
                        C1181130gjU.LIZJ(str, StringBuilderCache.release(sb));
                        if (this.LIZ != 0) {
                            long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ;
                            this.LIZ = 0L;
                            InterfaceC1215450hcq interfaceC1215450hcq = this.LIZIZ.s;
                            if (interfaceC1215450hcq != null) {
                                interfaceC1215450hcq.LIZ(jCurrentTimeMillis);
                            }
                            KeyboardStatePopupWindow keyboardStatePopupWindow = this.LIZIZ;
                            int iLIZ = keyboardStatePopupWindow.g - C2296061EnJ.LIZ(keyboardStatePopupWindow.a);
                            if (iLIZ > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            AppMonitor.INSTANCE.getCurrentActivity();
                            Object obj = keyboardStatePopupWindow.a;
                            if (!(obj instanceof LifecycleOwner) || (lifecycleOwner2 = (LifecycleOwner) obj) == null || (lifecycle = lifecycleOwner2.getLifecycle()) == null || (currentState = lifecycle.getCurrentState()) == null || currentState.isAtLeast(Lifecycle.State.RESUMED) || (keyboardStatePopupWindow.k && !z2)) {
                                C1181130gjU.LIZJ(keyboardStatePopupWindow.f, "handleKeyBoardChange keyboardHeight:" + iLIZ + ",navigationBarHeight = " + C2296061EnJ.LIZ(keyboardStatePopupWindow.a));
                                if (z2) {
                                    keyboardStatePopupWindow.k = true;
                                    InterfaceC1215460hcr interfaceC1215460hcr = keyboardStatePopupWindow.r;
                                    if (interfaceC1215460hcr != null) {
                                        interfaceC1215460hcr.onOpened(iLIZ);
                                    }
                                } else if (keyboardStatePopupWindow.k) {
                                    keyboardStatePopupWindow.k = false;
                                    InterfaceC1215460hcr interfaceC1215460hcr2 = keyboardStatePopupWindow.r;
                                    if (interfaceC1215460hcr2 != null) {
                                        interfaceC1215460hcr2.onClosed();
                                    }
                                }
                            }
                        }
                        super.onEnd(animation);
                    }

                    @Override // android.view.WindowInsetsAnimation.Callback
                    public final WindowInsets onProgress(WindowInsets windowInsets, List<WindowInsetsAnimation> runningAnimations) {
                        Intrinsics.checkNotNullParameter(windowInsets, "windowInsets");
                        Intrinsics.checkNotNullParameter(runningAnimations, "runningAnimations");
                        int i2 = windowInsets.getInsets(WindowInsetsCompat.Type.ime()).bottom;
                        int i3 = windowInsets.getInsets(WindowInsetsCompat.Type.navigationBars()).bottom;
                        KeyboardStatePopupWindow keyboardStatePopupWindow = this.LIZIZ;
                        keyboardStatePopupWindow.g = i2;
                        String str = keyboardStatePopupWindow.f;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("addWindowCallback onProgress height = ");
                        sb.append(i2);
                        sb.append("  nativeBarHeight = ");
                        sb.append(i3);
                        C1181130gjU.LIZ(str, StringBuilderCache.release(sb));
                        InterfaceC1215450hcq interfaceC1215450hcq = this.LIZIZ.s;
                        if (interfaceC1215450hcq != null) {
                            interfaceC1215450hcq.LIZIZ(i2, i3);
                        }
                        return windowInsets;
                    }

                    @Override // android.view.WindowInsetsAnimation.Callback
                    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation animation, WindowInsetsAnimation.Bounds bounds) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        Intrinsics.checkNotNullParameter(bounds, "bounds");
                        String str = this.LIZIZ.f;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("addWindowCallback onStart startTime ");
                        sb.append(this.LIZ);
                        C1181130gjU.LIZ(str, StringBuilderCache.release(sb));
                        if (this.LIZ == 0) {
                            InterfaceC1215450hcq interfaceC1215450hcq = this.LIZIZ.s;
                            if (interfaceC1215450hcq != null) {
                                animation.getTypeMask();
                                interfaceC1215450hcq.LIZJ();
                            }
                            this.LIZ = System.currentTimeMillis();
                        }
                        WindowInsetsAnimation.Bounds boundsOnStart = super.onStart(animation, bounds);
                        Intrinsics.checkNotNullExpressionValue(boundsOnStart, "onStart(...)");
                        return boundsOnStart;
                    }
                });
            }
            Window.Callback callback = window.getCallback();
            if (callback != null) {
                ALambdaS910S0100000_26 aLambdaS910S0100000_26 = new ALambdaS910S0100000_26(this, 482);
                WindowCallback windowCallback = new WindowCallback(callback);
                windowCallback.b = new ALambdaS907S0100000_23(aLambdaS910S0100000_26, (Function1<Object, ? extends Object>) 456);
                window.setCallback(windowCallback);
            }
        }
        Lazy lazy = SearchAiFoldAndPadUtils.LIZ;
        try {
            objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("search_ai_xiaomi_fold_keyboard_height", true));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ab.ex.key9", "gva", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (((Boolean) (Result.m1869exceptionOrNullimpl(objCreateFailure) != null ? Boolean.TRUE : objCreateFailure)).booleanValue()) {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            Object obj = this.a;
            if (obj instanceof LifecycleOwner) {
                lifecycleOwner = (LifecycleOwner) obj;
            } else {
                lifecycleOwner = null;
            }
            BreakPointConfig breakPointConfig = new BreakPointConfig(lifecycleOwner);
            breakPointConfig.setOrientation(2);
            OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.0hct
                /* JADX WARN: Removed duplicated region for block: B:29:0x006f  */
                @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onChange(com.bytedance.dux.window.bean.BreakPointUpdate r6) {
                    /*
                        r5 = this;
                        java.lang.String r0 = "breakPointUpdate"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                        com.ss.android.ugc.aweme.search.component.ui.input.keyboard.opt.view.KeyboardStatePopupWindow r0 = r5.a
                        android.content.Context r1 = r0.a
                        android.view.Window r0 = r0.c
                        int r3 = com.ss.android.ugc.aweme.search.component.ui.input.keyboard.opt.view.KeyboardStatePopupWindow.LIZ(r1, r0)
                        int r0 = android.os.Build.VERSION.SDK_INT
                        r2 = 24
                        r4 = 0
                        if (r0 < r2) goto L6f
                        com.ss.android.ugc.aweme.search.component.ui.input.keyboard.opt.view.KeyboardStatePopupWindow r0 = r5.a
                        android.content.Context r1 = r0.a
                        java.lang.String r0 = "<this>"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                    L1f:
                        boolean r0 = r1 instanceof android.app.Activity
                        if (r0 == 0) goto L60
                        android.app.Activity r1 = (android.app.Activity) r1
                        if (r1 != 0) goto L2d
                    L27:
                        android.app.Activity r1 = com.ss.android.ugc.aweme.utils.ActivityStack.getTopActivity()
                        if (r1 == 0) goto L6f
                    L2d:
                        boolean r1 = r1.isInMultiWindowMode()
                    L31:
                        int r0 = android.os.Build.VERSION.SDK_INT
                        if (r0 < r2) goto L40
                        if (r1 != 0) goto L40
                        boolean r0 = r2
                        if (r0 == 0) goto L40
                        com.ss.android.ugc.aweme.search.component.ui.input.keyboard.opt.view.KeyboardStatePopupWindow r0 = r5.a
                        int r0 = r0.e
                        int r3 = r3 + r0
                    L40:
                        com.ss.android.ugc.aweme.search.component.ui.input.keyboard.opt.view.KeyboardStatePopupWindow r0 = r5.a
                        java.lang.String r2 = r0.f
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "addBreakPointChangeListener computeMaxHeight "
                        r1.append(r0)
                        r1.append(r3)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        X.C1181130gjU.LIZIZ(r2, r0, r4)
                        com.ss.android.ugc.aweme.search.component.ui.input.keyboard.opt.view.KeyboardStatePopupWindow r1 = r5.a
                        int r0 = r1.j
                        if (r3 == r0) goto L5f
                        r1.j = r3
                    L5f:
                        return
                    L60:
                        boolean r0 = r1 instanceof android.view.ContextThemeWrapper
                        if (r0 == 0) goto L27
                        android.content.ContextWrapper r1 = (android.content.ContextWrapper) r1
                        if (r1 == 0) goto L27
                        android.content.Context r1 = r1.getBaseContext()
                        if (r1 == 0) goto L27
                        goto L1f
                    L6f:
                        r1 = 0
                        goto L31
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1215480hct.onChange(com.bytedance.dux.window.bean.BreakPointUpdate):void");
                }
            };
            duxWindowAdaptManager.getClass();
            DuxWindowAdaptManager.LIZ(breakPointConfig, onBreakPointChangeListener);
        }
        Lazy lazy2 = SearchAiFoldAndPadUtils.LIZ;
        int intValue = SettingsManager.getInstance().getIntValue("search_as_keyboard_height_range", 6);
        this.i = intValue > 0 ? intValue : 6;
        this.l = DeviceUtils.isMiui() || RomUtils.isMiuiRom();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) { // from class: X.0hcs
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:46:0x014c  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJI(android.os.Message r12) {
                /*
                    Method dump skipped, instructions count: 341
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.HandlerC1215470hcs.LJI(android.os.Message):void");
            }
        };
        QmiHandler.setName2(transmitHandler, "KeyboardStatePopupWindow_<init>");
        this.n = (HandlerC1215470hcs) transmitHandler;
        this.o = new Rect();
        this.p = 1000;
    }
}
