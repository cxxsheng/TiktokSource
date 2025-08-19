package com.bytedance.oscar.common.view;

import X.C0G0J;
import X.C0WSV;
import X.C0WSY;
import X.C0WT7;
import X.C0WTS;
import X.C633702Sm;
import X.C823970WDw;
import X.WindowCallbackC1907240zcd;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.InputQueue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.common.lifecircle.AppLifeCircleMgr;
import com.bytedance.oscar.common.view.AppWindows;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes14.dex */
public final class AppWindows {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final Map<Object, WindowCallbackC1907240zcd> LIZIZ;
    public static List<Object> LIZJ;
    public static final CopyOnWriteArrayList<C0WT7> LIZLLL;
    public static final List<String> LJ;
    public static final Lazy LJFF;
    public static final AppWindows LJI;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppWindows.class), "actorApi", "getActorApi()Lcom/bytedance/oscar/api/actor/ActorModuleApi;");
        Reflection.property1(propertyReference1Impl);
        LIZ = new KProperty[]{propertyReference1Impl};
        LJI = new AppWindows();
        LIZIZ = new LinkedHashMap();
        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.WindowManagerGlobal");
        LIZJ = new ArrayList();
        LIZLLL = new CopyOnWriteArrayList<>();
        LJ = CollectionsKt__CollectionsKt.mutableListOf("com.bytedance.oscar.common.view.ui.case_.OscarCaseListActivity", "com.bytedance.oscar.channel.ZxingActivity", "com.bytedance.oscar.common.view.ui.settings.SettingsActivity");
        LJFF = C0G0J.LIZ(AFLambdaS318S0000000_20.get$arr$(113));
    }

    @JvmStatic
    public static final WindowCallbackC1907240zcd LJ() {
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("viewRoots size:");
        sb.append(LIZJ.size());
        LLog.LIZIZ("AppWindows", StringBuilderCache.release(sb), new Object[0]);
        List<Object> list = LIZJ;
        ListIterator<Object> listIterator = list.listIterator(list.size());
        loop0: while (listIterator.hasPrevious()) {
            Object objPrevious = listIterator.previous();
            WindowCallbackC1907240zcd windowCallbackC1907240zcd = (WindowCallbackC1907240zcd) ((LinkedHashMap) LIZIZ).get(objPrevious);
            if (windowCallbackC1907240zcd == null) {
                LLog.LIZJ("AppWindows", "viewRoot2WindowCallback[it] is null!", new Object[0]);
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(objPrevious);
                sb2.append(" window不为空\nname:");
                AppWindows appWindows = LJI;
                Window window = windowCallbackC1907240zcd.b;
                appWindows.getClass();
                sb2.append(LIZIZ(window));
                sb2.append("\ntag:");
                Window window2 = windowCallbackC1907240zcd.b;
                appWindows.getClass();
                sb2.append(LIZLLL(window2));
                sb2.append("\nwindow类型 ");
                int i2 = windowCallbackC1907240zcd.b.getAttributes().type;
                if (i2 != 1) {
                    i = 2;
                    if (i2 != 2) {
                        i = 0;
                    }
                } else {
                    i = 1;
                }
                sb2.append(i);
                sb2.append("\n当前window是否有焦点:");
                sb2.append(windowCallbackC1907240zcd.c.hasWindowFocus());
                sb2.append("\n当前window是否在屏幕内");
                sb2.append(C0WTS.LIZ(windowCallbackC1907240zcd.c));
                LLog.LIZIZ("AppWindows", sb2.toString(), new Object[0]);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("hasWindowFocus:");
                sb3.append(windowCallbackC1907240zcd.c.hasWindowFocus());
                sb3.append(", ");
                sb3.append("isDisplayedOnScreen:");
                sb3.append(C0WTS.LIZ(windowCallbackC1907240zcd.c));
                LLog.LIZIZ("AppWindows", StringBuilderCache.release(sb3), new Object[0]);
                Window window3 = windowCallbackC1907240zcd.b;
                Iterator it = ((LinkedHashMap) AppLifeCircleMgr.e).entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break loop0;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    if (((C823970WDw) entry.getValue()).LIZ == window3) {
                        C823970WDw c823970WDw = (C823970WDw) entry.getValue();
                        if (c823970WDw != null) {
                            if (c823970WDw.LIZIZ) {
                            }
                        }
                    }
                }
                LLog.LIZIZ("AppWindows", "得到非activity window", new Object[0]);
                if (objPrevious != null) {
                    LinkedHashMap linkedHashMap = (LinkedHashMap) LIZIZ;
                    if (linkedHashMap.get(objPrevious) == null) {
                        LLog.LIZJ("AppWindows", "getTopWindow获取到空的window viewRoot2WindowCallback[topViewRoot] == null", new Object[0]);
                        return null;
                    }
                    return (WindowCallbackC1907240zcd) linkedHashMap.get(objPrevious);
                }
                LLog.LIZJ("AppWindows", "getTopWindow获取到空的window topViewRoot == null", new Object[0]);
                return null;
            }
        }
        LLog.LIZJ("AppWindows", "getTopWindow获取到空的window topViewRoot == null", new Object[0]);
        return null;
    }

    public static String LIZIZ(Window window) {
        Context context = window.getContext();
        if (context instanceof Activity) {
            String simpleName = context.getClass().getSimpleName();
            Intrinsics.checkExpressionValueIsNotNull(simpleName, "context.javaClass.simpleName");
            return simpleName;
        }
        return "";
    }

    public static String LIZLLL(Window window) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(window.getAttributes().flags);
        sb.append('_');
        sb.append(window.getAttributes().type);
        return StringBuilderCache.release(sb);
    }

    public static void LJFF(Object obj) {
        try {
            LIZ(obj);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.os.com.v.app22", "ovrooadd4tdis1", "java/lang/Exception", ProfileManager.VERSION);
            LLog.LJIIIZ.getClass();
            LLog.LJFF("AppWindows", e, "onViewRootAddedToDisplay:", new Object[0]);
        }
    }

    public static void LJI(Object obj) {
        WindowCallbackC1907240zcd windowCallbackC1907240zcdRemove = LIZIZ.remove(obj);
        if (windowCallbackC1907240zcdRemove != null) {
            Window window = windowCallbackC1907240zcdRemove.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("页面删除 ");
            sb.append(LIZJ(window));
            LLog.LIZIZ("AppWindows", StringBuilderCache.release(sb), new Object[0]);
            Iterator<C0WT7> it = LIZLLL.iterator();
            while (it.hasNext()) {
                C0WT7 next = it.next();
                View view = windowCallbackC1907240zcdRemove.c;
                LJI.getClass();
                next.LJI(view, LIZIZ(window), LIZLLL(window));
            }
        }
    }

    public static String LIZJ(Window window) {
        try {
            if (window instanceof C0WSV) {
                return "popupwindow";
            }
            if (window.getContext() instanceof Activity) {
                String simpleName = window.getContext().getClass().getSimpleName();
                Intrinsics.checkExpressionValueIsNotNull(simpleName, "window.context.javaClass.simpleName");
                return simpleName;
            }
            if (window.getCallback() instanceof WindowCallbackC1907240zcd) {
                AppLifeCircleMgr.g.getClass();
                String simpleName2 = null;
                Class<?> cls = null;
                if (AppLifeCircleMgr.getTopActivity() != null) {
                    Activity topActivity = AppLifeCircleMgr.getTopActivity();
                    if (topActivity != null) {
                        cls = topActivity.getClass();
                    }
                    if (cls == null) {
                        Intrinsics.throwNpe();
                    }
                    simpleName2 = cls.getSimpleName();
                }
                Window.Callback callback = window.getCallback();
                if (callback != null) {
                    return Intrinsics.stringPlus(simpleName2, ((WindowCallbackC1907240zcd) callback).a.getClass().getSimpleName());
                }
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.oscar.common.view.AppWindows.WindowCallback");
            }
            return "";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.os.com.v.app22", "getRealWindowName", "java/lang/Exception", ProfileManager.VERSION);
            LLog.LJIIIZ.getClass();
            LLog.LJFF("AppWindows", e, "getRealWindowName failed", new Object[0]);
            return "";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(Object obj) {
        Window window;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("触发新window添加 ");
        sb.append(obj);
        LLog.LIZIZ("AppWindows", StringBuilderCache.release(sb), new Object[0]);
        View view = (View) C633702Sm.LIZ(obj.getClass(), obj, "mView");
        if (view != null) {
            String name = view.getClass().getName();
            Intrinsics.checkExpressionValueIsNotNull(name, "decorView.javaClass.name");
            if (StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "DecorView", false, 2, (Object) null) && !Intrinsics.areEqual(view.getTag(), "ignore_window")) {
                try {
                    String name2 = view.getClass().getName();
                    Intrinsics.checkExpressionValueIsNotNull(name2, "decorView.javaClass.name");
                    if (StringsKt__StringsKt.contains$default((CharSequence) name2, (CharSequence) "PopupDecorView", false, 2, (Object) null)) {
                        LLog.LIZIZ("AppWindows", "popwindow不是window，需要特殊处理", new Object[0]);
                        Object tag = view.getTag(-3);
                        if (tag != null) {
                            window = (Window) tag;
                        } else {
                            final FrameLayout frameLayout = (FrameLayout) view;
                            window = new C0WSY(frameLayout) { // from class: X.0WSV
                                public static final /* synthetic */ int LIZJ = 0;
                                public final View LIZ;
                                public final FrameLayout LIZIZ;

                                @Override // android.view.Window
                                public final View getDecorView() {
                                    return this.LIZIZ;
                                }

                                @Override // android.view.Window
                                public final View peekDecorView() {
                                    return this.LIZIZ;
                                }

                                /* JADX WARN: Illegal instructions before constructor call */
                                {
                                    final Context context = frameLayout.getContext();
                                    Intrinsics.checkExpressionValueIsNotNull(context, "decorView.context");
                                    new Window(context) { // from class: X.0WSY
                                        @Override // android.view.Window
                                        public final void addContentView(View view2, ViewGroup.LayoutParams layoutParams) {
                                        }

                                        @Override // android.view.Window
                                        public final void closeAllPanels() {
                                        }

                                        @Override // android.view.Window
                                        public final void closePanel(int i) {
                                        }

                                        @Override // android.view.Window
                                        public final View getCurrentFocus() {
                                            return null;
                                        }

                                        @Override // android.view.Window
                                        public final int getNavigationBarColor() {
                                            return 0;
                                        }

                                        @Override // android.view.Window
                                        public final int getStatusBarColor() {
                                            return 0;
                                        }

                                        @Override // android.view.Window
                                        public final int getVolumeControlStream() {
                                            return 0;
                                        }

                                        @Override // android.view.Window
                                        public final void invalidatePanelMenu(int i) {
                                        }

                                        @Override // android.view.Window
                                        public final boolean isFloating() {
                                            return false;
                                        }

                                        @Override // android.view.Window
                                        public final boolean isShortcutKey(int i, KeyEvent keyEvent) {
                                            return false;
                                        }

                                        @Override // android.view.Window
                                        public final void onActive() {
                                        }

                                        @Override // android.view.Window
                                        public final void onConfigurationChanged(Configuration configuration) {
                                        }

                                        @Override // android.view.Window
                                        public final void openPanel(int i, KeyEvent keyEvent) {
                                        }

                                        @Override // android.view.Window
                                        public final boolean performContextMenuIdentifierAction(int i, int i2) {
                                            return true;
                                        }

                                        @Override // android.view.Window
                                        public final boolean performPanelIdentifierAction(int i, int i2, int i3) {
                                            return true;
                                        }

                                        @Override // android.view.Window
                                        public final boolean performPanelShortcut(int i, int i2, KeyEvent keyEvent, int i3) {
                                            return true;
                                        }

                                        @Override // android.view.Window
                                        public final void restoreHierarchyState(Bundle bundle) {
                                        }

                                        @Override // android.view.Window
                                        public final void setBackgroundDrawable(Drawable drawable) {
                                        }

                                        @Override // android.view.Window
                                        public final void setChildDrawable(int i, Drawable drawable) {
                                        }

                                        @Override // android.view.Window
                                        public final void setChildInt(int i, int i2) {
                                        }

                                        @Override // android.view.Window
                                        public final void setContentView(int i) {
                                        }

                                        @Override // android.view.Window
                                        public final void setContentView(View view2) {
                                        }

                                        @Override // android.view.Window
                                        public final void setContentView(View view2, ViewGroup.LayoutParams layoutParams) {
                                        }

                                        @Override // android.view.Window
                                        public final void setDecorCaptionShade(int i) {
                                        }

                                        @Override // android.view.Window
                                        public final void setFeatureDrawable(int i, Drawable drawable) {
                                        }

                                        @Override // android.view.Window
                                        public final void setFeatureDrawableAlpha(int i, int i2) {
                                        }

                                        @Override // android.view.Window
                                        public final void setFeatureDrawableResource(int i, int i2) {
                                        }

                                        @Override // android.view.Window
                                        public final void setFeatureDrawableUri(int i, Uri uri) {
                                        }

                                        @Override // android.view.Window
                                        public final void setFeatureInt(int i, int i2) {
                                        }

                                        @Override // android.view.Window
                                        public final void setNavigationBarColor(int i) {
                                        }

                                        @Override // android.view.Window
                                        public final void setResizingCaptionDrawable(Drawable drawable) {
                                        }

                                        @Override // android.view.Window
                                        public final void setStatusBarColor(int i) {
                                        }

                                        @Override // android.view.Window
                                        public final void setTitle(CharSequence charSequence) {
                                        }

                                        @Override // android.view.Window
                                        public final void setTitleColor(int i) {
                                        }

                                        @Override // android.view.Window
                                        public final void setVolumeControlStream(int i) {
                                        }

                                        @Override // android.view.Window
                                        public final boolean superDispatchGenericMotionEvent(MotionEvent motionEvent) {
                                            return false;
                                        }

                                        @Override // android.view.Window
                                        public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                                            return false;
                                        }

                                        @Override // android.view.Window
                                        public final boolean superDispatchKeyShortcutEvent(KeyEvent keyEvent) {
                                            return false;
                                        }

                                        @Override // android.view.Window
                                        public final boolean superDispatchTouchEvent(MotionEvent motionEvent) {
                                            return false;
                                        }

                                        @Override // android.view.Window
                                        public final boolean superDispatchTrackballEvent(MotionEvent motionEvent) {
                                            return false;
                                        }

                                        @Override // android.view.Window
                                        public final void takeInputQueue(InputQueue.Callback callback) {
                                        }

                                        @Override // android.view.Window
                                        public final void takeKeyEvents(boolean z) {
                                        }

                                        @Override // android.view.Window
                                        public final void takeSurface(SurfaceHolder.Callback2 callback2) {
                                        }

                                        @Override // android.view.Window
                                        public final void togglePanel(int i, KeyEvent keyEvent) {
                                        }

                                        @Override // android.view.Window
                                        public final Bundle saveHierarchyState() {
                                            return new Bundle();
                                        }

                                        @Override // android.view.Window
                                        public final LayoutInflater getLayoutInflater() {
                                            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
                                            Intrinsics.checkExpressionValueIsNotNull(layoutInflaterFrom, "LayoutInflater.from(context)");
                                            return layoutInflaterFrom;
                                        }
                                    };
                                    this.LIZIZ = frameLayout;
                                    if (frameLayout.getChildCount() == 1) {
                                        C633702Sm.LIZ(frameLayout.getClass(), frameLayout, "this$0");
                                        final View childAt = frameLayout.getChildAt(0);
                                        Intrinsics.checkExpressionValueIsNotNull(childAt, "decorView.getChildAt(0)");
                                        this.LIZ = childAt;
                                        setCallback(new WindowCallbackC840990WsA(this, childAt, frameLayout) { // from class: X.0WT8
                                            public int a;
                                            public final Window b;
                                            public final View c;
                                            public final View d;

                                            @Override // android.view.Window.Callback
                                            public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
                                                int i = this.a;
                                                if (i > 3) {
                                                    this.a = 0;
                                                    return false;
                                                }
                                                if (i == 0 && keyEvent.getKeyCode() == 4) {
                                                    View view2 = this.d;
                                                    this.a++;
                                                    this.a--;
                                                    return view2.dispatchKeyEvent(keyEvent);
                                                }
                                                View view3 = this.c;
                                                this.a++;
                                                this.a--;
                                                return view3.dispatchKeyEvent(keyEvent);
                                            }

                                            @Override // android.view.Window.Callback
                                            public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
                                                AppWindows.LJI.getClass();
                                                Iterator<C0WT7> it = AppWindows.LIZLLL.iterator();
                                                while (it.hasNext()) {
                                                    C0WT7 next = it.next();
                                                    if (motionEvent.getAction() == 0) {
                                                        next.LJIIIIZZ(motionEvent);
                                                    }
                                                    next.onTouchEvent(this.b, this.d, motionEvent);
                                                }
                                                return this.c.dispatchTouchEvent(motionEvent);
                                            }

                                            {
                                                this.b = this;
                                                this.c = childAt;
                                                this.d = frameLayout;
                                            }
                                        });
                                        Context context2 = getContext();
                                        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                                        Window.Callback callback = getCallback();
                                        Intrinsics.checkExpressionValueIsNotNull(callback, "callback");
                                        FrameLayout frameLayout2 = new FrameLayout(context2, callback) { // from class: X.0W7Q
                                            public final Window.Callback a;

                                            @Override // android.view.ViewGroup, android.view.View
                                            public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
                                                return this.a.dispatchKeyEvent(keyEvent);
                                            }

                                            @Override // android.view.ViewGroup, android.view.View
                                            public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
                                                try {
                                                    return this.a.dispatchTouchEvent(motionEvent);
                                                } catch (Exception e) {
                                                    CatcherTrace.reportThrowable(e, "c.b.os.com.v.InterceptorView", "dis2toe", "java/lang/Exception", ProfileManager.VERSION);
                                                    return false;
                                                }
                                            }

                                            @Override // android.view.View
                                            public final boolean onTouchEvent(MotionEvent motionEvent) {
                                                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                                                if (boolValueOf != null) {
                                                    boolean zBooleanValue = boolValueOf.booleanValue();
                                                    try {
                                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                            v2.LIZJ(zBooleanValue, motionEvent, this);
                                                            return zBooleanValue;
                                                        }
                                                    } catch (Exception e) {
                                                        CatcherTrace.reportThrowable(e, "c.b.os.com.v.InterceptorView", "com_bytedance_oscar_common_view_InterceptorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                                    }
                                                    return zBooleanValue;
                                                }
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                            }

                                            {
                                                this.a = callback;
                                            }
                                        };
                                        ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
                                        frameLayout2.addView(childAt, new FrameLayout.LayoutParams(layoutParams));
                                        frameLayout.addView(frameLayout2, layoutParams);
                                        return;
                                    }
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("exactly one child expected, but got ");
                                    sb2.append(frameLayout.getChildCount());
                                    throw new RuntimeException(StringBuilderCache.release(sb2));
                                }
                            };
                            view.setTag(-3, window);
                        }
                    } else {
                        window = (Window) C633702Sm.LIZ(view.getClass(), view, "mWindow");
                    }
                    if (window != null) {
                        Context context = window.getContext();
                        if ((context instanceof Activity) && LJ.contains(context.getClass().getName())) {
                            LLog.LIZJ("AppWindows", "return isWindowOfOscar", new Object[0]);
                            return;
                        }
                        Window.Callback originCallback = window.getCallback();
                        if (originCallback instanceof WindowCallbackC1907240zcd) {
                            LIZIZ.put(obj, originCallback);
                        } else {
                            Intrinsics.checkExpressionValueIsNotNull(originCallback, "originCallback");
                            WindowCallbackC1907240zcd windowCallbackC1907240zcd = new WindowCallbackC1907240zcd(originCallback, window, view);
                            LIZIZ.put(obj, windowCallbackC1907240zcd);
                            window.setCallback(windowCallbackC1907240zcd);
                        }
                        StringBuilder sb2 = new StringBuilder("页面添加 ");
                        sb2.append(LIZJ(window));
                        sb2.append(" size: ");
                        Map<Object, WindowCallbackC1907240zcd> map = LIZIZ;
                        sb2.append(map.size());
                        sb2.append(" 页面回调列表:");
                        sb2.append(map);
                        LLog.LIZIZ("AppWindows", sb2.toString(), new Object[0]);
                        Iterator<C0WT7> it = LIZLLL.iterator();
                        while (it.hasNext()) {
                            C0WT7 next = it.next();
                            LJI.getClass();
                            next.LJIIIZ(view, LIZIZ(window), LIZLLL(window));
                        }
                        return;
                    }
                } catch (NoSuchFieldException e) {
                    CatcherTrace.reportThrowable(e, "c.b.os.com.v.app22", "gwifdec2v", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                    LLog.LJIIIZ.getClass();
                    LLog.LJFF("AppWindows", e, "getWindowFromDecorView failed:", new Object[0]);
                }
                LLog.LIZJ("AppWindows", "return getWindowFromDecorView", new Object[0]);
                return;
            }
            LLog.LIZJ("AppWindows", "return isDecorViewValid", new Object[0]);
            return;
        }
        LLog.LIZJ("AppWindows", "return decorView reflect null!", new Object[0]);
    }
}
