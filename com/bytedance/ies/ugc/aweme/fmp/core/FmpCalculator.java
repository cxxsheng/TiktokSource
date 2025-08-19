package com.bytedance.ies.ugc.aweme.fmp.core;

import X.C099C;
import X.C0BTI;
import X.C1906820zbx;
import X.C1906830zby;
import X.C1907570zdA;
import X.C1907680zdL;
import X.C2269608o7;
import X.C2269808o9;
import X.C502090Jfo;
import X.InterfaceC1907640zdH;
import X.InterfaceC1907670zdK;
import X.RunnableC1907460zcz;
import X.RunnableC1907470zd0;
import X.ViewTreeObserverOnPreDrawListenerC1907480zd1;
import X.WindowCallbackC1907450zcy;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.ies.ugc.aweme.fmp.core.FmpCalculator;
import com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback;
import com.bytedance.ies.ugc.aweme.fmp.core.diff.DiffCalMode;
import com.bytedance.ies.ugc.aweme.fmp.core.diff.DiffResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.FadeDrawable;
import com.facebook.drawee.drawable.ForwardingDrawable;
import com.facebook.drawee.generic.RootDrawable;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function10;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public final class FmpCalculator {
    public static final Lazy LJJJJZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(35));
    public static final Lazy LJJJJZI = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(24));
    public static final SparseArray<WindowCallbackC1907450zcy> LJJJLIIL = new SparseArray<>();
    public boolean LIZ;
    public WindowCallbackC1907450zcy LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public boolean LJFF;
    public final StringBuffer LJI;
    public C2269608o7 LJII;
    public FmpCallback LJIIIIZZ;
    public final int LJIIIZ;
    public final TransmitHandler LJIIJ;
    public volatile boolean LJIIJJI;
    public final int LJIIL;
    public final int LJIILIIL;
    public int LJIILJJIL;
    public final byte[][] LJIILL;
    public final byte[][] LJIILLIIL;
    public final C1906830zby[] LJIIZILJ;
    public final C1906830zby[] LJIJ;
    public final C1907680zdL LJIJI;
    public final byte[] LJIJJ;
    public final byte[] LJIJJLI;
    public final List<Integer> LJIL;
    public final List<Integer> LJJ;
    public final List<Float> LJJI;
    public final List<Float> LJJIFFI;
    public final List<Long> LJJII;
    public InterfaceC1907670zdK LJJIII;
    public volatile boolean LJJIIJ;
    public final Map<Object, Function0<Boolean>> LJJIIJZLJL;
    public ViewTreeObserverOnPreDrawListenerC1907480zd1 LJJIIZ;
    public final CopyOnWriteArrayList<InterfaceC1907640zdH> LJJIIZI;
    public final Lazy LJJIJ;
    public final CopyOnWriteArrayList<View> LJJIJIIJI;
    public final C1907570zdA LJJIJIIJIL;
    public final FmpCalculator$onLayoutListener$1 LJJIJIL;
    public long LJJIJL;
    public final RunnableC1907460zcz LJJIJLIJ;
    public final RunnableC1907470zd0 LJJIL;
    public final int[] LJJIZ;
    public final String LJJJ;
    public final View LJJJI;
    public final Window LJJJIL;
    public final long LJJJJ;
    public final int LJJJJI;
    public final float LJJJJIZL;
    public final long LJJJJJ;
    public final boolean LJJJJJL;
    public final boolean LJJJJL;
    public final DiffCalMode LJJJJLI;
    public final boolean LJJJJLL;

    public static final class LynxNotRenderException extends RuntimeException {
    }

    public final void LJIL() {
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            this.LJJIJIL.onGlobalLayout();
        } else {
            this.LJIIJ.post(new Runnable() { // from class: X.0zd2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJIJIL.onGlobalLayout();
                }
            });
        }
    }

    public final void LJ() {
        byte[] bArr = this.LJIILL[this.LJIILJJIL & 1];
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            bArr[i] = 0;
        }
        byte[] bArr2 = this.LJIILLIIL[this.LJIILJJIL & 1];
        int length2 = bArr2.length;
        for (int i2 = 0; i2 < length2; i2++) {
            bArr2[i2] = 0;
        }
        if (this.LJJJJLI != DiffCalMode.CLOSE) {
            C1906830zby c1906830zby = this.LJIIZILJ[this.LJIILJJIL & 1];
            ((LinkedHashMap) c1906830zby.LIZ).clear();
            c1906830zby.LIZIZ = this.LJIILJJIL;
        }
    }

    public final void LJFF() {
        if (this.LJJJJLI == DiffCalMode.CLOSE) {
            return;
        }
        C1906830zby[] c1906830zbyArr = this.LJIIZILJ;
        int length = c1906830zbyArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            C1906830zby leafViewsSnapshot = c1906830zbyArr[i];
            int i3 = i2 + 1;
            C1906830zby c1906830zby = this.LJIJ[i2];
            c1906830zby.getClass();
            Intrinsics.checkNotNullParameter(leafViewsSnapshot, "leafViewsSnapshot");
            c1906830zby.LIZIZ = leafViewsSnapshot.LIZIZ;
            ((LinkedHashMap) c1906830zby.LIZ).clear();
            Map<String, Pair<Rect, C1906820zbx>> map = leafViewsSnapshot.LIZ;
            if (map != null) {
                c1906830zby.LIZ.putAll(map);
            }
            i++;
            i2 = i3;
        }
    }

    public final DiffResult LJIIL() {
        long j;
        if (this.LJJJJLI == DiffCalMode.CLOSE) {
            return null;
        }
        C1906830zby[] c1906830zbyArr = this.LJIJ;
        C1906830zby c1906830zby = c1906830zbyArr[0];
        C1906830zby c1906830zby2 = c1906830zbyArr[1];
        int i = this.LJIIL;
        int i2 = this.LJIILIIL;
        C1907680zdL c1907680zdL = this.LJIJI;
        int i3 = c1907680zdL.LIZJ;
        if (i3 != 0 && i3 != 1) {
            int i4 = c1907680zdL.LIZIZ;
            long[] jArr = c1907680zdL.LIZ;
            j = jArr[(i4 + 1) % 2] - jArr[i4];
        } else {
            j = 0;
        }
        return c1906830zby.LIZ(c1906830zby2, i, i2, j);
    }

    public final int LJIILIIL() {
        byte b;
        byte[][] bArr = this.LJIILLIIL;
        byte[] bArr2 = bArr[0];
        byte[] bArr3 = bArr[1];
        int i = this.LJIILIIL;
        for (int i2 = 0; i2 < i; i2++) {
            byte[] bArr4 = this.LJIJJLI;
            if (bArr2[i2] != bArr3[i2]) {
                b = 1;
            } else {
                b = 0;
            }
            bArr4[i2] = b;
        }
        int i3 = this.LJIILIIL;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            if (this.LJIJJLI[i5] == 1) {
                i4++;
            }
        }
        return i4;
    }

    public final int LJIILJJIL() {
        byte b;
        byte[][] bArr = this.LJIILL;
        byte[] bArr2 = bArr[0];
        byte[] bArr3 = bArr[1];
        int i = this.LJIIL;
        for (int i2 = 0; i2 < i; i2++) {
            byte[] bArr4 = this.LJIJJ;
            if (bArr2[i2] != bArr3[i2]) {
                b = 1;
            } else {
                b = 0;
            }
            bArr4[i2] = b;
        }
        int i3 = this.LJIIL;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            if (this.LJIJJ[i5] == 1) {
                i4++;
            }
        }
        return i4;
    }

    public final void LJIJ() {
        Object objCreateFailure;
        this.LJFF = true;
        this.LIZ = true;
        try {
            LJIIIIZZ(true);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.fmp.co.FmpCalculator", "openDebugMode", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            TimonTransmit.android_view_View_post(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.LJJJIL), new Runnable() { // from class: X.0Jfn
                public CallbackRunnable _d_p;
                public final /* synthetic */ boolean b = true;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        this.a.LJIIIIZZ(this.b);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.fmp.co.FmpCalculator$openDebugMode$$inlined$getOrElse$lambda$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                }
            });
        }
    }

    public final void startMonitorFmp() {
        this.LJJIIZI.add(this.LJJIJIIJIL);
        ViewTreeObserver viewTreeObserver = this.LJJJI.getViewTreeObserver();
        if (viewTreeObserver != null) {
            synchronized (this.LJJIJIL) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.LJJIJIL);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this.LJJIJIL);
            }
        }
        if (this.LJJJJLL) {
            Window window = this.LJJJIL;
            SparseArray<WindowCallbackC1907450zcy> sparseArray = LJJJLIIL;
            WindowCallbackC1907450zcy windowCallbackC1907450zcy = sparseArray.get(window.hashCode());
            if (windowCallbackC1907450zcy == null) {
                int iHashCode = window.hashCode();
                Window.Callback callback = window.getCallback();
                Intrinsics.checkNotNullExpressionValue(callback, "window.callback");
                windowCallbackC1907450zcy = new WindowCallbackC1907450zcy(iHashCode, callback);
                sparseArray.put(window.hashCode(), windowCallbackC1907450zcy);
                window.setCallback(windowCallbackC1907450zcy);
            }
            windowCallbackC1907450zcy.a.add(this);
            this.LIZIZ = windowCallbackC1907450zcy;
        } else {
            Window.Callback originCallback = this.LJJJIL.getCallback();
            if (!Intrinsics.areEqual(originCallback, this.LIZIZ)) {
                int iHashCode2 = this.LJJJIL.hashCode();
                Intrinsics.checkNotNullExpressionValue(originCallback, "originCallback");
                WindowCallbackC1907450zcy windowCallbackC1907450zcy2 = new WindowCallbackC1907450zcy(iHashCode2, originCallback);
                windowCallbackC1907450zcy2.a.add(this);
                this.LIZIZ = windowCallbackC1907450zcy2;
                this.LJJJIL.setCallback(windowCallbackC1907450zcy2);
            }
        }
        this.LJJIIJ = true;
        InterfaceC1907670zdK interfaceC1907670zdK = this.LJJIII;
        if (interfaceC1907670zdK != null) {
            interfaceC1907670zdK.onFmpStart(this.LJJJIL, this.LJJJ);
        }
    }

    public final void stopMonitorFmp() {
        this.LJIIJJI = true;
        this.LJJIIZI.remove(this.LJJIJIIJIL);
        ViewTreeObserver viewTreeObserver = this.LJJJI.getViewTreeObserver();
        if (viewTreeObserver != null && this.LJJIIZI.size() == 0) {
            synchronized (this.LJJIJIL) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.LJJIJIL);
            }
        }
        TransmitHandler transmitHandler = this.LJIIJ;
        QmiHandler.removeCallbacks2(transmitHandler, this.LJJIJLIJ);
        QmiHandler.removeCallbacks2(transmitHandler, this.LJJIL);
        ((LinkedHashMap) this.LJJIIJZLJL).clear();
        ViewTreeObserverOnPreDrawListenerC1907480zd1 viewTreeObserverOnPreDrawListenerC1907480zd1 = this.LJJIIZ;
        if (viewTreeObserverOnPreDrawListenerC1907480zd1 != null) {
            ViewTreeObserver viewTreeObserver2 = this.LJJJI.getViewTreeObserver();
            Intrinsics.checkNotNullExpressionValue(viewTreeObserver2, "viewTreeObserver");
            if (viewTreeObserver2.isAlive()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver2, viewTreeObserverOnPreDrawListenerC1907480zd1);
            }
        }
        this.LJJIJIIJI.clear();
        if (this.LJJIIJ) {
            this.LJJIIJ = false;
            InterfaceC1907670zdK interfaceC1907670zdK = this.LJJIII;
            if (interfaceC1907670zdK != null) {
                interfaceC1907670zdK.onFmpFinish(this.LJJJIL, this.LJJJ);
            }
        }
        if (this.LJJJJLL) {
            WindowCallbackC1907450zcy windowCallbackC1907450zcy = this.LIZIZ;
            if (windowCallbackC1907450zcy != null) {
                windowCallbackC1907450zcy.a.remove(this);
                return;
            }
            return;
        }
        Runnable runnable = new Runnable() { // from class: X.0zd9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FmpCalculator fmpCalculator;
                WindowCallbackC1907450zcy windowCallbackC1907450zcy2;
                if (Intrinsics.areEqual(this.a.LJJJIL.getCallback(), this.a.LIZIZ) && (windowCallbackC1907450zcy2 = (fmpCalculator = this.a).LIZIZ) != null) {
                    Window window = fmpCalculator.LJJJIL;
                    Intrinsics.checkNotNull(windowCallbackC1907450zcy2);
                    window.setCallback(windowCallbackC1907450zcy2.c);
                }
            }
        };
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            runnable.run();
        } else {
            this.LJIIJ.post(runnable);
        }
    }

    public final void setFmpCallback(FmpCallback fmpCallback) {
        Intrinsics.checkNotNullParameter(fmpCallback, "fmpCallback");
        this.LJIIIIZZ = fmpCallback;
    }

    public static boolean LJIIJJI(LynxBaseUI lynxBaseUI) {
        Rect bound = lynxBaseUI.getBound();
        if (bound != null) {
            if (lynxBaseUI.getTop() <= bound.bottom && lynxBaseUI.getLeft() <= bound.right && lynxBaseUI.getLeft() + lynxBaseUI.getWidth() >= bound.left && lynxBaseUI.getTop() + lynxBaseUI.getHeight() >= bound.top) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final boolean LIZJ(Drawable drawable) {
        if (this.LJJJJL && (drawable instanceof RootDrawable)) {
            Drawable drawable2 = ((ForwardingDrawable) drawable).getDrawable();
            if (drawable2 instanceof FadeDrawable) {
                FadeDrawable fadeDrawable = (FadeDrawable) drawable2;
                if (fadeDrawable.getNumberOfLayers() > 2) {
                    return fadeDrawable.isLayerOn(2);
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final void LJII(boolean z) {
        C2269608o7 c2269608o7;
        if (this.LJFF && (c2269608o7 = this.LJII) != null) {
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(c2269608o7.e);
                c2269608o7.b = arrayList;
                ((ArrayList) c2269608o7.c).clear();
                Iterator<C2269808o9> it = c2269608o7.b.iterator();
                while (it.hasNext()) {
                    ((ArrayList) c2269608o7.c).add(it.next());
                }
            } else {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(c2269608o7.c);
                c2269608o7.b = arrayList2;
            }
            c2269608o7.invalidate();
        }
    }

    public final void LJIIIIZZ(boolean z) {
        int i;
        if (this.LJII == null) {
            Context context = this.LJJJIL.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "window.context");
            C2269608o7 c2269608o7 = new C2269608o7(context);
            c2269608o7.a = true;
            c2269608o7.setTextColor(-65536);
            c2269608o7.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            c2269608o7.setAlpha(0.3f);
            c2269608o7.setTextSize(14.0f);
            c2269608o7.setGravity(80);
            c2269608o7.setPadding((int) C099C.LIZ(this.LJJJIL.getContext(), 5.0f), (int) C099C.LIZ(this.LJJJIL.getContext(), 5.0f), (int) C099C.LIZ(this.LJJJIL.getContext(), 5.0f), (int) C099C.LIZ(this.LJJJIL.getContext(), 44.0f));
            this.LJII = c2269608o7;
        }
        WindowManager windowManager = this.LJJJIL.getWindowManager();
        if (z) {
            i = 536;
        } else {
            i = 24;
        }
        C2269608o7 c2269608o72 = this.LJII;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(1000, i);
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.LJJJIL);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "window.decorView");
        layoutParams.token = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getWindowToken();
        layoutParams.format = 1;
        layoutParams.gravity = 8388659;
        layoutParams.height = -1;
        layoutParams.width = -1;
        layoutParams.x = 0;
        layoutParams.y = 0;
        WindowViewHook.onWindowViewAdded(new Object[]{c2269608o72, layoutParams});
        windowManager.addView(c2269608o72, layoutParams);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0zd1] */
    public final void LIZ(Object obj, Function0<Boolean> function0) {
        if (function0.invoke().booleanValue()) {
            this.LJJIIJZLJL.remove(obj);
            return;
        }
        if (!this.LJJIIJZLJL.containsKey(obj)) {
            this.LJJIIJZLJL.put(obj, function0);
        }
        if (this.LJJIIZ == null) {
            this.LJJIIZ = new ViewTreeObserver.OnPreDrawListener() { // from class: X.0zd1
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    Map<Object, Function0<Boolean>> map = this.a.LJJIIJZLJL;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                        if (((Boolean) ((Function0) entry.getValue()).invoke()).booleanValue()) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    if (!linkedHashMap.isEmpty()) {
                        Iterator it = linkedHashMap.keySet().iterator();
                        while (it.hasNext()) {
                            this.a.LJJIIJZLJL.remove(it.next());
                        }
                        this.a.LJJIJIL.onGlobalLayout();
                    }
                    if (this.a.LJJIIJZLJL.isEmpty()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.a.LJJJI.getViewTreeObserver(), this.a.LJJIIZ);
                        this.a.LJJIIZ = null;
                    }
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            };
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(this.LJJJI.getViewTreeObserver(), this.LJJIIZ);
        }
    }

    public final boolean LJIILLIIL(int i, int i2, View view) {
        if (!view.isAttachedToWindow() || view.getVisibility() != 0 || view.getWidth() <= 0 || view.getHeight() <= 0 || view.getAlpha() <= 0) {
            return false;
        }
        int measuredWidth = view.getMeasuredWidth() + i;
        int measuredHeight = view.getMeasuredHeight() + i2;
        if (i >= this.LJIIL || measuredWidth <= 0 || i2 >= this.LJIILIIL || measuredHeight <= 0) {
            return false;
        }
        return true;
    }

    public final void LJIIZILJ(final FmpCallback.Type type, final long j, final long j2) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final long j3 = this.LIZLLL;
        final long j4 = this.LJ;
        if (this.LJFF) {
            TimonTransmit.android_view_View_post(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.LJJJIL), new Runnable() { // from class: X.0zdD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    StringBuffer stringBuffer = this.a.LJI;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("\n");
                    sb.append("FMP finish! CurrentTimestamps=");
                    sb.append(jElapsedRealtime);
                    sb.append(",FMP finish Timestamps=");
                    sb.append(j2);
                    sb.append(",duration=");
                    sb.append(j);
                    sb.append(",type=");
                    sb.append(type);
                    sb.append(",total cost=");
                    sb.append(j3);
                    sb.append(",total count=");
                    sb.append(j4);
                    sb.append(",single cost=");
                    long j5 = 0;
                    if (this.a.LJ != 0) {
                        j5 = j3 / j4;
                    }
                    sb.append(j5);
                    stringBuffer.append(StringBuilderCache.release(sb));
                    FmpCalculator fmpCalculator = this.a;
                    C2269608o7 c2269608o7 = fmpCalculator.LJII;
                    if (c2269608o7 != null) {
                        c2269608o7.setText(fmpCalculator.LJI.toString());
                    }
                }
            });
        }
        FmpCallback fmpCallback = this.LJIIIIZZ;
        if (fmpCallback != null) {
            long j5 = this.LIZLLL;
            long j6 = this.LJ;
            long j7 = 0;
            if (j6 != 0) {
                j7 = j5 / j6;
            }
            fmpCallback.onFmpResult(type, j, j2, new FmpCallback.Metrics(j5, j6, j7));
        }
    }

    public final void LIZIZ(long j, Function10<? super Long, ? super Long, ? super Integer, ? super Integer, ? super Integer, ? super Integer, ? super Float, ? super Float, ? super C502090Jfo, ? super DiffResult, Unit> function10, Function0<Unit> function0) {
        View view;
        int[] iArr;
        String viewGroupName;
        long jLongValue;
        synchronized (this) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.LJJJI, this.LJJIZ);
                view = this.LJJJI;
                iArr = this.LJJIZ;
            } catch (LynxNotRenderException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.fmp.co.FmpCalculator", "calculateChangeRate", "com/bytedance/ies/ugc/aweme/fmp/core/FmpCalculator$LynxNotRenderException", ProfileManager.VERSION);
                function0.invoke();
            }
            if (!LJIILLIIL(iArr[0], iArr[1], view)) {
                return;
            }
            this.LJJIJIIJI.clear();
            View view2 = this.LJJJI;
            int[] iArr2 = this.LJJIZ;
            int i = iArr2[0];
            int i2 = iArr2[1];
            byte[][] bArr = this.LJIILL;
            int i3 = this.LJIILJJIL & 1;
            byte[] bArr2 = bArr[i3];
            byte[] bArr3 = this.LJIILLIIL[i3];
            FmpCallback fmpCallback = this.LJIIIIZZ;
            if (fmpCallback != null) {
                viewGroupName = fmpCallback.getViewGroupName(view2);
            } else {
                viewGroupName = null;
            }
            DiffResult diffResultLIZ = null;
            LJI(view2, i, i2, bArr2, bArr3, null, null, viewGroupName);
            if (this.LJIILJJIL == 0) {
                jLongValue = this.LJJJJ;
            } else {
                jLongValue = ((Number) CollectionsKt___CollectionsKt.last((List) this.LJJII)).longValue();
            }
            int iLJIILJJIL = LJIILJJIL();
            float f = j - jLongValue;
            float f2 = iLJIILJJIL / f;
            ((ArrayList) this.LJIL).add(Integer.valueOf(iLJIILJJIL));
            ((ArrayList) this.LJJI).add(Float.valueOf(f2));
            int iLJIILIIL = LJIILIIL();
            float f3 = iLJIILIIL / f;
            ((ArrayList) this.LJJ).add(Integer.valueOf(iLJIILIIL));
            ((ArrayList) this.LJJIFFI).add(Float.valueOf(f3));
            ((ArrayList) this.LJJII).add(Long.valueOf(j));
            int i4 = 0;
            for (byte b : this.LJIILL[this.LJIILJJIL & 1]) {
                if (b == 1) {
                    i4++;
                }
            }
            int i5 = 0;
            for (byte b2 : this.LJIILLIIL[this.LJIILJJIL & 1]) {
                if (b2 == 1) {
                    i5++;
                }
            }
            C502090Jfo c502090JfoLJIILL = LJIILL(f2, f3, iLJIILJJIL, iLJIILIIL);
            if (!c502090JfoLJIILL.LIZ) {
                C1907680zdL c1907680zdL = this.LJIJI;
                long[] jArr = c1907680zdL.LIZ;
                int i6 = c1907680zdL.LIZIZ;
                jArr[i6] = j;
                c1907680zdL.LIZIZ = (i6 + 1) % 2;
                int i7 = c1907680zdL.LIZJ;
                if (i7 < 2) {
                    c1907680zdL.LIZJ = i7 + 1;
                }
                LJFF();
            }
            if (this.LJJJJLI == DiffCalMode.CAL_EACH_CALLBACK) {
                C1906830zby[] c1906830zbyArr = this.LJIIZILJ;
                diffResultLIZ = c1906830zbyArr[0].LIZ(c1906830zbyArr[1], this.LJIIL, this.LJIILIIL, 0L);
            }
            function10.invoke(Long.valueOf(j - this.LJJJJ), Long.valueOf(j), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(iLJIILJJIL), Integer.valueOf(iLJIILIIL), Float.valueOf(f2), Float.valueOf(f3), c502090JfoLJIILL, diffResultLIZ);
            this.LJIILJJIL++;
            LJ();
        }
    }

    public static void LJIIIZ(FmpCalculator fmpCalculator, int i, int i2, byte[] bArr) {
        int i3 = fmpCalculator.LJIILIIL;
        fmpCalculator.getClass();
        if (i < 0) {
            i = 0;
        }
        if (i2 >= i3) {
            i2 = i3 - 1;
        }
        while (i < i2) {
            bArr[i] = 1;
            i++;
        }
    }

    public static void LJIIJ(FmpCalculator fmpCalculator, int i, int i2, byte[] bArr) {
        int i3 = fmpCalculator.LJIIL;
        fmpCalculator.getClass();
        if (i < 0) {
            i = 0;
        }
        if (i2 >= i3) {
            i2 = i3 - 1;
        }
        while (i < i2) {
            bArr[i] = 1;
            i++;
        }
    }

    public final void LJIJJLI(int i, int i2, int i3, int i4) {
        int i5;
        if (!this.LJIIJJI) {
            i5 = -16711681;
        } else {
            i5 = -65536;
        }
        C2269608o7 c2269608o7 = this.LJII;
        if (c2269608o7 != null) {
            c2269608o7.e.add(new C2269808o9(i5, new Rect(i, i2, i3, i4)));
        }
    }

    public final C502090Jfo LJIILL(float f, float f2, int i, int i2) {
        float f3 = this.LJJJJIZL;
        if (f < f3 && f2 < f3) {
            int i3 = this.LJJJJI;
            if (i < i3 && i2 < i3) {
                return new C502090Jfo(true, 0, "");
            }
            return new C502090Jfo(false, 1, String.valueOf(Math.max(i, i2)));
        }
        return new C502090Jfo(false, 2, String.valueOf(Math.max(f, f2)));
    }

    public final void LJIJJ(final int i, final int i2, final int i3, final int i4) {
        if (!this.LJFF) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.LJJJIL);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "window.decorView");
        if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.isAttachedToWindow()) {
            LJIJJLI(i, i2, i3, i4);
        } else {
            TimonTransmit.android_view_View_post(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.LJJJIL), new Runnable() { // from class: X.0zdJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIJJLI(i, i2, i3, i4);
                }
            });
        }
    }

    public final void LJIJI(long j, long j2, long j3, int i, float f, int i2, float f2) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        StringBuffer stringBuffer = this.LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\nFMP calculating:  currentTimestamps=");
        sb.append(j2 + jElapsedRealtime);
        sb.append(",diff=");
        sb.append(jElapsedRealtime);
        sb.append(" duration=");
        sb.append(j3);
        sb.append(",widthXor=");
        sb.append(i);
        sb.append(",widthRate:");
        sb.append(f);
        sb.append(",heightXor=");
        sb.append(i2);
        sb.append(",heightRate:");
        sb.append(f2);
        stringBuffer.append(StringBuilderCache.release(sb));
        C2269608o7 c2269608o7 = this.LJII;
        if (c2269608o7 != null) {
            c2269608o7.setText(this.LJI.toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0102, code lost:
    
        if (LIZJ(r5) == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01a2, code lost:
    
        if (((android.widget.TextView) r37).getText() == null) goto L56;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01a6  */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v15, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(android.view.View r37, int r38, int r39, byte[] r40, byte[] r41, byte[] r42, byte[] r43, java.lang.String r44) {
        /*
            Method dump skipped, instructions count: 1031
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.fmp.core.FmpCalculator.LJI(android.view.View, int, int, byte[], byte[], byte[], byte[], java.lang.String):void");
    }

    /* JADX WARN: Type inference failed for: r0v44, types: [X.0zdA] */
    /* JADX WARN: Type inference failed for: r0v46, types: [X.0zcz] */
    /* JADX WARN: Type inference failed for: r0v47, types: [X.0zd0] */
    public FmpCalculator(String page, View mLayout, Window window, long j, int i, float f, long j2, boolean z, int i2, boolean z2, DiffCalMode calDiffMode, boolean z3) {
        boolean z4;
        int i3;
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(mLayout, "mLayout");
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(calDiffMode, "calDiffMode");
        this.LJJJ = page;
        this.LJJJI = mLayout;
        this.LJJJIL = window;
        this.LJJJJ = j;
        this.LJJJJI = i;
        this.LJJJJIZL = f;
        this.LJJJJJ = j2;
        this.LJJJJJL = z;
        this.LJJJJL = z2;
        this.LJJJJLI = calDiffMode;
        this.LJJJJLL = z3;
        if (i == Integer.MIN_VALUE) {
            this.LJJJJI = (int) C099C.LIZ(mLayout.getContext(), 50.0f);
        }
        this.LJI = new StringBuffer();
        this.LJIIIZ = i2;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FmpCalculator_<init>_mainHandler");
        this.LJIIJ = transmitHandler;
        if (mLayout.getContext().getResources().getConfiguration().orientation == 2) {
            z4 = true;
        } else {
            z4 = false;
        }
        Context context = mLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "mLayout.context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "mLayout.context.applicationContext");
        int i4 = C0BTI.LIZIZ;
        if (i4 <= 0) {
            C0BTI.LIZ(applicationContext);
            i4 = C0BTI.LIZIZ;
            if (i4 <= 0) {
                i4 = 0;
            }
        }
        Context context2 = mLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "mLayout.context");
        Context applicationContext2 = context2.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "mLayout.context.applicationContext");
        int i5 = C0BTI.LIZ;
        if (i5 <= 0) {
            C0BTI.LIZ(applicationContext2);
            i5 = C0BTI.LIZ;
            if (i5 <= 0) {
                i5 = 0;
            }
        }
        if (z4) {
            i3 = i5;
        } else {
            i3 = i4;
        }
        this.LJIIL = i3;
        i4 = z4 ? i4 : i5;
        this.LJIILIIL = i4;
        this.LJIILL = new byte[][]{new byte[i3], new byte[i3]};
        this.LJIILLIIL = new byte[][]{new byte[i4], new byte[i4]};
        this.LJIIZILJ = new C1906830zby[]{new C1906830zby(), new C1906830zby()};
        this.LJIJ = new C1906830zby[]{new C1906830zby(), new C1906830zby()};
        this.LJIJI = new C1907680zdL();
        this.LJIJJ = new byte[i3];
        this.LJIJJLI = new byte[i4];
        this.LJIL = new ArrayList();
        this.LJJ = new ArrayList();
        this.LJJI = new ArrayList();
        this.LJJIFFI = new ArrayList();
        this.LJJII = new ArrayList();
        this.LJJIIJ = true;
        this.LJJIIJZLJL = new LinkedHashMap();
        this.LJJIIZI = new CopyOnWriteArrayList<>();
        this.LJJIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(22));
        this.LJJIJIIJI = new CopyOnWriteArrayList<>();
        this.LJJIJIIJIL = new InterfaceC1907640zdH() { // from class: X.0zdA
            public long LIZ = SystemClock.elapsedRealtime();
            public boolean LIZIZ;

            @Override // X.InterfaceC1907640zdH
            public final void LIZ() {
                C2269608o7 c2269608o7;
                if (!this.LIZJ.LJIIJJI) {
                    FmpCalculator fmpCalculator = this.LIZJ;
                    if (fmpCalculator.LJFF && (c2269608o7 = fmpCalculator.LJII) != null) {
                        c2269608o7.e.clear();
                        ((ArrayList) c2269608o7.b).clear();
                        c2269608o7.invalidate();
                    }
                    this.LIZ = SystemClock.elapsedRealtime();
                }
            }

            @Override // X.InterfaceC1907640zdH
            public final void LIZJ() {
                if (!this.LIZJ.LJIIJJI) {
                    if (!this.LIZJ.LJIIJJI) {
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        FmpCalculator fmpCalculator = this.LIZJ;
                        fmpCalculator.LJ++;
                        fmpCalculator.LIZLLL += jElapsedRealtime - this.LIZ;
                    }
                    this.LIZJ.getClass();
                    FmpCalculator fmpCalculator2 = this.LIZJ;
                    fmpCalculator2.LJIIJ.postDelayed(fmpCalculator2.LJJIL, fmpCalculator2.LJJJJJ);
                }
            }

            @Override // X.InterfaceC1907640zdH
            public final void LIZLLL() {
                if (!this.LIZJ.LJIIJJI) {
                    this.LIZIZ = true;
                    FmpCalculator fmpCalculator = this.LIZJ;
                    QmiHandler.removeCallbacks2(fmpCalculator.LJIIJ, fmpCalculator.LJJIJLIJ);
                    if (!this.LIZJ.LJIIJJI) {
                        FmpCalculator fmpCalculator2 = this.LIZJ;
                        if (fmpCalculator2.LJFF) {
                            StringBuffer stringBuffer = fmpCalculator2.LJI;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("\n LynxView还没开始渲染，本次计算作废，currentTimestamps=");
                            sb.append(SystemClock.elapsedRealtime());
                            stringBuffer.append(StringBuilderCache.release(sb));
                            C2269608o7 c2269608o7 = fmpCalculator2.LJII;
                            if (c2269608o7 != null) {
                                c2269608o7.setText(fmpCalculator2.LJI.toString());
                            }
                        }
                    }
                }
            }

            @Override // X.InterfaceC1907640zdH
            public final void LIZIZ(final long j3, long j4, byte[] widthResult, byte[] heightResult, int i6, int i7, final int i8, final int i9, final float f2, final float f3, C502090Jfo changeInfo, DiffResult diffResult) {
                Intrinsics.checkNotNullParameter(widthResult, "widthResult");
                Intrinsics.checkNotNullParameter(heightResult, "heightResult");
                Intrinsics.checkNotNullParameter(changeInfo, "changeInfo");
                if (!this.LIZJ.LJIIJJI) {
                    FmpCallback fmpCallback = this.LIZJ.LJIIIIZZ;
                    if (fmpCallback != null) {
                        fmpCallback.onCalculateLayoutChange(j4, j3, i6, i7, i8, i9, f2, f3, changeInfo.LIZ);
                    }
                    FmpCallback fmpCallback2 = this.LIZJ.LJIIIIZZ;
                    if (fmpCallback2 != null) {
                        fmpCallback2.onCalculateLayoutChange(j4, j3, widthResult, heightResult, i6, i7, i8, i9, f2, f3, changeInfo.LIZ, diffResult);
                    }
                    if (!changeInfo.LIZ) {
                        this.LIZIZ = false;
                        FmpCalculator fmpCalculator = this.LIZJ;
                        long j5 = this.LIZ;
                        QmiHandler.removeCallbacks2(fmpCalculator.LJIIJ, fmpCalculator.LJJIJLIJ);
                        fmpCalculator.LJJIJL = j3;
                        fmpCalculator.LJIIJ.postDelayed(fmpCalculator.LJJIJLIJ, fmpCalculator.LJIIIZ - (j5 - j3));
                        if (!this.LIZJ.LJIIJJI) {
                            final FmpCalculator fmpCalculator2 = this.LIZJ;
                            final long j6 = j3 - fmpCalculator2.LJJJJ;
                            if (fmpCalculator2.LJFF) {
                                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(fmpCalculator2.LJJJIL);
                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "window.decorView");
                                if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.isAttachedToWindow()) {
                                    fmpCalculator2.LJIJI(jElapsedRealtime, j3, j6, i8, f2, i9, f3);
                                } else {
                                    TimonTransmit.android_view_View_post(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(fmpCalculator2.LJJJIL), new Runnable() { // from class: X.0zdI
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            fmpCalculator2.LJIJI(jElapsedRealtime, j3, j6, i8, f2, i9, f3);
                                        }
                                    });
                                }
                            }
                        }
                        this.LIZJ.LJII(true);
                        return;
                    }
                    if (this.LIZIZ) {
                        FmpCalculator fmpCalculator3 = this.LIZJ;
                        long j7 = this.LIZ;
                        QmiHandler.removeCallbacks2(fmpCalculator3.LJIIJ, fmpCalculator3.LJJIJLIJ);
                        fmpCalculator3.LJJIJL = j3;
                        fmpCalculator3.LJIIJ.postDelayed(fmpCalculator3.LJJIJLIJ, fmpCalculator3.LJIIIZ - (j7 - j3));
                        this.LIZIZ = false;
                    }
                    this.LIZJ.LJII(false);
                }
            }
        };
        this.LJJIJIL = new FmpCalculator$onLayoutListener$1(this);
        this.LJJIJLIJ = new Runnable() { // from class: X.0zcz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                synchronized (this.a) {
                    if (this.a.LJIIJJI) {
                        return;
                    }
                    FmpCalculator fmpCalculator = this.a;
                    long j3 = fmpCalculator.LJJIJL;
                    if (j3 != 0) {
                        fmpCalculator.LIZJ = j3 - fmpCalculator.LJJJJ;
                        SystemClock.elapsedRealtime();
                        fmpCalculator.getClass();
                        FmpCalculator fmpCalculator2 = this.a;
                        fmpCalculator2.LJIIZILJ(FmpCallback.Type.Normal, fmpCalculator2.LIZJ, fmpCalculator2.LJJIJL);
                        this.a.stopMonitorFmp();
                    }
                }
            }
        };
        this.LJJIL = new Runnable() { // from class: X.0zd0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                synchronized (this.a) {
                    if (this.a.LJIIJJI) {
                        return;
                    }
                    FmpCalculator fmpCalculator = this.a;
                    FmpCallback.Type type = FmpCallback.Type.Timeout;
                    fmpCalculator.getClass();
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (!this.a.LJIIJJI) {
                        this.a.LJIIJJI = true;
                        FmpCalculator fmpCalculator2 = this.a;
                        fmpCalculator2.LIZJ = jElapsedRealtime - fmpCalculator2.LJJJJ;
                        fmpCalculator2.getClass();
                        FmpCalculator fmpCalculator3 = this.a;
                        fmpCalculator3.LJIIZILJ(type, jElapsedRealtime - fmpCalculator3.LJJJJ, jElapsedRealtime);
                    }
                    this.a.stopMonitorFmp();
                }
            }
        };
        this.LJJIZ = new int[2];
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x026c, code lost:
    
        if (LJIIJJI(r32) != false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x02cf, code lost:
    
        if (LIZJ(r10) != false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x02de, code lost:
    
        if (r0.getDrawable() != null) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0347, code lost:
    
        if (LIZJ(r10) != false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0356, code lost:
    
        if (r0.getDrawable() != null) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x03ac, code lost:
    
        if (LIZJ(r3) != false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x03ca, code lost:
    
        if (r0.length() != 0) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0402, code lost:
    
        if (r0.getBackground() != null) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0181, code lost:
    
        if (r0.isAttachedToWindow() != false) goto L81;
     */
    /* JADX WARN: Removed duplicated region for block: B:228:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.lynx.tasm.behavior.ui.LynxBaseUI r32, int r33, int r34, int r35, int r36, int r37, int r38, byte[] r39, byte[] r40, byte[] r41, byte[] r42, java.lang.String r43, java.lang.String r44) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 1074
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.fmp.core.FmpCalculator.LIZLLL(com.lynx.tasm.behavior.ui.LynxBaseUI, int, int, int, int, int, int, byte[], byte[], byte[], byte[], java.lang.String, java.lang.String):void");
    }
}
