package com.ss.android.ugc.aweme.lancet;

import X.InterfaceC821940W6b;
import android.graphics.Matrix;
import android.graphics.Rect;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes14.dex */
public class ViewLancet {
    public static volatile Boolean hookEnabled;

    @ABKey("open_view_lancet_hook")
    public interface OpenViewLancetHook {

        @Group(isDefault = true, value = "默认")
        public static final boolean DEFAULT = false;
    }

    public Matrix getMatrix() {
        check();
        return (Matrix) Origin.call();
    }

    public static boolean isHookEnabled() {
        if (hookEnabled == null) {
            hookEnabled = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "open_view_lancet_hook", 31744, false));
        }
        return hookEnabled.booleanValue();
    }

    public int getScrollY() {
        if (isFakeScrollY(This.get())) {
            return getFakeScrollY(This.get());
        }
        return ((Integer) Origin.call()).intValue();
    }

    public static void check() {
        Thread threadCurrentThread;
        if (isHookEnabled() && (threadCurrentThread = ThreadMethodProxy.currentThread()) != ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            Throwable th = new Throwable();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getMatrix in sub thread!!!   ");
            sb.append(threadCurrentThread.getName());
            ALog.e("ViewLancet", StringBuilderCache.release(sb), th);
        }
    }

    public static boolean isFakeScrollY(Object obj) {
        return obj instanceof InterfaceC821940W6b;
    }

    public static int getFakeScrollY(Object obj) {
        return ((InterfaceC821940W6b) obj).getFakeScrollY();
    }

    public void getHitRect(Rect rect) {
        check();
        Origin.callVoid();
    }

    public void getLocationInSurface(int[] iArr) {
        check();
        Origin.callVoid();
    }

    public void getLocationInWindow(int[] iArr) {
        check();
        Origin.callVoid();
    }

    public void getLocationOnScreen(int[] iArr) {
        check();
        Origin.callVoid();
    }

    public void transformMatrixToGlobal(Matrix matrix) {
        check();
        Origin.callVoid();
    }
}
