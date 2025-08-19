package com.bytedance.android.xr.common.notification;

import X.AbstractC1820110xM6;
import X.C1817510xHu;
import X.C1819860xLh;
import X.C1820160xMB;
import X.C1820170xMC;
import X.C1822560xQ3;
import X.C1822620xQ9;
import X.InterfaceC1819490xL6;
import X.InterfaceC1820120xM7;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import com.bytedance.android.xr.business.manager.xr.RoomInfoUtils;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.common.notification.XrNotificationRequestManager;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.env.XrAppEnvImpl;
import com.bytedance.android.xr.impl.env.XrEnvImpl;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.XrHostInquireUtils;
import com.bytedance.android.xr.utils.XrHostUtils;
import com.bytedance.android.xr.xrsdkapi.base.setting.XrMissCallSafeSetting;
import com.bytedance.android.xrsdk.api.host.IXrtcHostInquireService;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrNotificationRequestManager {
    public static volatile C1819860xLh LIZJ;
    public static final XrNotificationRequestManager LIZ = new XrNotificationRequestManager();
    public static final CopyOnWriteArrayList<C1819860xLh> LIZIZ = new CopyOnWriteArrayList<>();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(30));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(106));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(31));
    public static final XrNotificationRequestManager$checkSceneRunnable$1 LJI = XrNotificationRequestManager$checkSceneRunnable$1.a;
    public static final XrNotificationRequestManager$showNotificationRunnable$1 LJII = XrNotificationRequestManager$showNotificationRunnable$1.a;
    public static final XrNotificationRequestManager$reShowNotificationRunnable$1 LJIIIIZZ = XrNotificationRequestManager$reShowNotificationRunnable$1.a;
    public static final C1820160xMB LJIIIZ = new InterfaceC1820120xM7() { // from class: X.0xMB
        @Override // X.InterfaceC1820120xM7
        public final void onShow() {
            C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "XrNotificationRequestManager", "notificationStatusListener, onShow", 1);
            XQContextImpl.LJIIIIZZ().LIZLLL(XrNotificationRequestManager.LJIIJJI);
        }

        @Override // X.InterfaceC1820120xM7
        public final void LIZ(AbstractC1820110xM6 widget) {
            AbstractC1820110xM6 abstractC1820110xM6;
            Intrinsics.checkNotNullParameter(widget, "widget");
            C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "XrNotificationRequestManager", "notificationStatusListener, onDismiss", 1);
            XQContextImpl.LJIIIIZZ().LIZIZ(XrNotificationRequestManager.LJIIJJI);
            if (XrMissCallSafeSetting.LIZ()) {
                widget.LJIJJ(this);
                XrNotificationRequestManager.LIZ.getClass();
                C1819860xLh c1819860xLh = XrNotificationRequestManager.LIZJ;
                if (c1819860xLh != null) {
                    abstractC1820110xM6 = c1819860xLh.LIZ;
                } else {
                    abstractC1820110xM6 = null;
                }
                if (Intrinsics.areEqual(abstractC1820110xM6, widget)) {
                    XrNotificationRequestManager.LIZJ = null;
                }
                if (XrNotificationRequestManager.LJIIL.get() == 0) {
                    ((Handler) XrNotificationRequestManager.LJFF.getValue()).postDelayed(XrNotificationRequestManager.LJI, 300L);
                    return;
                }
                return;
            }
            XrNotificationRequestManager.LJFF(XrNotificationRequestManager.LIZ);
        }
    };
    public static int LJIIJ = -1;
    public static final C1820170xMC LJIIJJI = new Application.ActivityLifecycleCallbacks() { // from class: X.0xMC
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(outState, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (XrNotificationRequestManager.LJIIJ != activity.hashCode()) {
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("activityLifecycleCallback, onActivityResumed, activity = ");
                sb.append(activity);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrNotificationRequestManager", StringBuilderCache.release(sb), 1);
                XrNotificationRequestManager.LJIIJ = activity.hashCode();
                XrNotificationRequestManager.LIZ.getClass();
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrNotificationRequestManager", "dealActivityResumed ", 1);
                XrNotificationRequestManager.LJ();
            }
        }
    };
    public static final AtomicInteger LJIIL = new AtomicInteger(0);

    public final synchronized C1819860xLh LJII() {
        C1819860xLh c1819860xLh;
        CopyOnWriteArrayList<C1819860xLh> copyOnWriteArrayList = LIZIZ;
        if (!copyOnWriteArrayList.isEmpty()) {
            c1819860xLh = (C1819860xLh) CollectionsKt__MutableCollectionsKt.removeFirst(copyOnWriteArrayList);
        } else {
            c1819860xLh = null;
        }
        return c1819860xLh;
    }

    public static XrPushStashReason LIZJ() {
        XrEvnModel xrEvnModel;
        AtomicBoolean useStatus;
        if (!XQContextImpl.LJIIIIZZ().isAppForeground()) {
            return XrPushStashReason.BACKGROUND;
        }
        if (XrHostInquireUtils.LIZ().LJIILIIL()) {
            return XrPushStashReason.SPLASH;
        }
        Lazy lazy = RoomInfoUtils.LIZ;
        if (RoomInfoUtils.LJFF()) {
            return XrPushStashReason.LIVE;
        }
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
        if ((xrRoomInfoLIZJ != null && (xrEvnModel = xrRoomInfoLIZJ.LJI) != null && (useStatus = xrEvnModel.getUseStatus()) != null && useStatus.get()) || XrAppEnvImpl.LIZ().LIZJ(XQContextImpl.LJIIIIZZ().getCurrentActivity())) {
            return XrPushStashReason.VOIP;
        }
        return XrPushStashReason.OTHERS;
    }

    public static void LJ() {
        C1819860xLh c1819860xLh;
        AbstractC1820110xM6 abstractC1820110xM6;
        C1819860xLh c1819860xLh2;
        AbstractC1820110xM6 abstractC1820110xM62;
        AbstractC1820110xM6 abstractC1820110xM63;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("manualShowCallingPushIf, currentRequest = ");
        sb.append(LIZJ);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrNotificationRequestManager", StringBuilderCache.release(sb), 1);
        if (LIZJ != null && (c1819860xLh = LIZJ) != null && (abstractC1820110xM6 = c1819860xLh.LIZ) != null && abstractC1820110xM6.isShowing() && (c1819860xLh2 = LIZJ) != null && (abstractC1820110xM62 = c1819860xLh2.LIZ) != null) {
            Function0<Boolean> function0 = abstractC1820110xM62.d;
            if (function0 == null || !function0.invoke().booleanValue()) {
                C1819860xLh c1819860xLh3 = LIZJ;
                if (c1819860xLh3 != null && (abstractC1820110xM63 = c1819860xLh3.LIZ) != null) {
                    abstractC1820110xM63.LJIJJ(LJIIIZ);
                }
                C1822620xQ9.LIZLLL(AFLambdaS334S0000000_36.get$arr$(105));
                ((Handler) LIZLLL.getValue()).post(LJIIIIZZ);
            }
        }
    }

    public final synchronized boolean LIZIZ() {
        boolean z;
        boolean z2;
        boolean z3;
        XrEvnModel xrEvnModel;
        AtomicBoolean useStatus;
        AbstractC1820110xM6 abstractC1820110xM6;
        C1819860xLh c1819860xLh = (C1819860xLh) CollectionsKt___CollectionsKt.firstOrNull((List) LIZIZ);
        z = true;
        if (c1819860xLh != null && (abstractC1820110xM6 = c1819860xLh.LIZ) != null && abstractC1820110xM6.i) {
            z2 = true;
        } else {
            z2 = false;
        }
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
        if ((xrRoomInfoLIZJ == null || (xrEvnModel = xrRoomInfoLIZJ.LJI) == null || (useStatus = xrEvnModel.getUseStatus()) == null || !useStatus.get()) && !XrAppEnvImpl.LIZ().LIZJ(XQContextImpl.LJIIIIZZ().getCurrentActivity())) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (XQContextImpl.LJIIIIZZ().isAppForeground() && ((!z3 || z2) && !XrHostInquireUtils.LIZ().LJIILIIL())) {
            Lazy lazy = RoomInfoUtils.LIZ;
            if (!RoomInfoUtils.LJFF()) {
                InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
                Activity currentActivity = XQContextImpl.LJIIIIZZ().getCurrentActivity();
                Object value = XrHostUtils.LIZJ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                Class<? extends Activity> clsLJIIIIZZ = ((IXrtcHostInquireService) value).LJIIIIZZ();
                if (currentActivity == null || clsLJIIIIZZ == null || !currentActivity.getClass().isAssignableFrom(clsLJIIIIZZ)) {
                    if (!XrHostInquireUtils.LIZ().LJIILLIIL()) {
                        z = false;
                    }
                }
            }
        }
        return z;
    }

    public final void LIZ(final Function1<? super Boolean, Unit> function1) {
        if (LIZIZ()) {
            function1.invoke(Boolean.TRUE);
            return;
        }
        Lazy lazy = RoomInfoUtils.LIZ;
        XrEnvImpl.LIZ.isBroadcastScene(new Function1<Boolean, Unit>() { // from class: com.bytedance.android.xr.common.notification.XrNotificationRequestManager$checkSceneShouldBlock$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                function1.invoke(Boolean.valueOf(bool.booleanValue()));
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJFF(XrNotificationRequestManager xrNotificationRequestManager) {
        AbstractC1820110xM6 abstractC1820110xM6;
        xrNotificationRequestManager.getClass();
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("postShowRunnable, delay = ");
        sb.append(0L);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrNotificationRequestManager", StringBuilderCache.release(sb), 1);
        C1819860xLh c1819860xLh = LIZJ;
        if (c1819860xLh != null && (abstractC1820110xM6 = c1819860xLh.LIZ) != null) {
            abstractC1820110xM6.LJIJJ(LJIIIZ);
        }
        LIZJ = null;
        LJIIL.getAndIncrement();
        ((Handler) LIZLLL.getValue()).postDelayed(LJII, 0L);
    }

    public final synchronized void LJIIIIZZ(C1819860xLh request) {
        Intrinsics.checkNotNullParameter(request, "request");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeNotificationRequest, request = ");
        sb.append(request);
        sb.append(", contain = ");
        CopyOnWriteArrayList<C1819860xLh> copyOnWriteArrayList = LIZIZ;
        sb.append(copyOnWriteArrayList.contains(request));
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrNotificationRequestManager", StringBuilderCache.release(sb), 1);
        if (Intrinsics.areEqual(request, LIZJ)) {
            C1822620xQ9.LIZLLL(new ALambdaS867S0100000_36(request, 75));
            LIZJ = null;
        }
        if (copyOnWriteArrayList.contains(request)) {
            copyOnWriteArrayList.remove(request);
        }
    }

    public final synchronized void LJIIIZ(C1819860xLh request) {
        boolean z;
        C1819860xLh c1819860xLh;
        Intrinsics.checkNotNullParameter(request, "request");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendNotificationRequest, request = ");
        sb.append(request);
        sb.append(", notificationRunnableCount = ");
        AtomicInteger atomicInteger = LJIIL;
        sb.append(atomicInteger.get());
        sb.append(", requestList.isNotEmpty = ");
        CopyOnWriteArrayList<C1819860xLh> copyOnWriteArrayList = LIZIZ;
        if (!copyOnWriteArrayList.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrNotificationRequestManager", StringBuilderCache.release(sb), 1);
        if (LIZJ == null && atomicInteger.get() == 0) {
            LIZLLL(request, false);
            LJFF(this);
        } else {
            if (LIZJ == null) {
                c1819860xLh = (C1819860xLh) CollectionsKt___CollectionsKt.firstOrNull((List) copyOnWriteArrayList);
            } else {
                c1819860xLh = LIZJ;
            }
            if (c1819860xLh == null) {
                LIZLLL(request, false);
                LJFF(this);
            } else if (request.LIZ.compareTo(c1819860xLh.LIZ) < 0) {
                LIZLLL(request, false);
                request.LIZIZ.LIZJ(XrPushStashReason.OTHER_PUSH);
            } else {
                AbstractC1820110xM6 abstractC1820110xM6 = request.LIZ;
                AbstractC1820110xM6 other = c1819860xLh.LIZ;
                abstractC1820110xM6.getClass();
                Intrinsics.checkNotNullParameter(other, "other");
                if (abstractC1820110xM6.h[0] == other.h[0]) {
                    LIZLLL(request, false);
                    request.LIZIZ.LIZJ(XrPushStashReason.OTHER_PUSH);
                } else if (c1819860xLh.LIZ.isShowing()) {
                    c1819860xLh.LIZ.LJIJJ(LJIIIZ);
                    c1819860xLh.LIZ.LIZIZ(false);
                    LIZLLL(request, false);
                    LJFF(this);
                } else {
                    LIZLLL(request, false);
                    if (Intrinsics.areEqual(LIZJ, c1819860xLh)) {
                        LJFF(this);
                    }
                }
            }
        }
    }

    public static void LJI(XrNotificationRequestManager xrNotificationRequestManager, List sameUserRequests) {
        synchronized (xrNotificationRequestManager) {
            Intrinsics.checkNotNullParameter(sameUserRequests, "sameUserRequests");
            C1819860xLh c1819860xLh = LIZJ;
            LIZIZ.removeAll(sameUserRequests);
        }
    }

    public final synchronized void LIZLLL(C1819860xLh c1819860xLh, boolean z) {
        int size;
        CopyOnWriteArrayList<C1819860xLh> copyOnWriteArrayList = LIZIZ;
        if (copyOnWriteArrayList.contains(c1819860xLh)) {
            return;
        }
        if (z) {
            ArrayList arrayList = new ArrayList();
            Iterator<C1819860xLh> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                C1819860xLh next = it.next();
                if (next.LIZ.compareTo(c1819860xLh.LIZ) > 0) {
                    arrayList.add(next);
                }
            }
            size = arrayList.size();
        } else {
            ArrayList arrayList2 = new ArrayList();
            Iterator<C1819860xLh> it2 = copyOnWriteArrayList.iterator();
            while (it2.hasNext()) {
                C1819860xLh next2 = it2.next();
                if (next2.LIZ.compareTo(c1819860xLh.LIZ) >= 0) {
                    arrayList2.add(next2);
                }
            }
            size = arrayList2.size();
        }
        LIZIZ.add(size, c1819860xLh);
    }
}
