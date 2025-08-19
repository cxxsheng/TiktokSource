package com.ss.android.ugc.route_monitor.impl;

import X.C1251070iYI;
import X.C1251080iYJ;
import X.C1251250iYa;
import X.InterfaceC1251260iYb;
import X.InterfaceC1251280iYd;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.route_monitor.utils.Logger;
import java.util.LinkedList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;

/* loaded from: classes21.dex */
public final class ViewEventTracker {
    public static final ViewEventTracker LIZJ = new ViewEventTracker();
    public static final LinkedList<C1251080iYJ> LIZ = new LinkedList<>();
    public static final C1251250iYa<InterfaceC1251280iYd> LIZIZ = new C1251250iYa<>();

    @JvmStatic
    public static final void onViewClick(final View view) {
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewClick() called with: v = ");
        sb.append(view);
        logger.i("ViewEventTracker", StringBuilderCache.release(sb));
        if (view == null) {
            return;
        }
        try {
            LinkedList<C1251080iYJ> linkedList = LIZ;
            if (linkedList.size() >= 20) {
                linkedList.removeLast();
            }
            linkedList.addFirst(C1251070iYI.LIZ(System.currentTimeMillis(), view));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.im.ViewEventTracker", "onViewClick", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZJ.LIZ(th);
        }
        LIZIZ.LIZIZ(new InterfaceC1251260iYb<InterfaceC1251280iYd>() { // from class: X.0iYc
            @Override // X.InterfaceC1251260iYb
            public final void LIZ(InterfaceC454280Hkt interfaceC454280Hkt) {
                View view2 = view;
                ViewEventTracker.LIZJ.getClass();
                CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) ViewEventTracker.LIZ);
                ((InterfaceC1251280iYd) interfaceC454280Hkt).onViewClick(view2);
            }
        });
    }
}
