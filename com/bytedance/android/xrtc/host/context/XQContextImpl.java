package com.bytedance.android.xrtc.host.context;

import X.InterfaceC1277160jEN;
import X.InterfaceC1827230xXa;
import android.app.Activity;
import android.app.Application;
import com.bytedance.android.xrsdk.api.callback.INetworkStateChangeCallback;
import com.bytedance.android.xrsdk.api.host.context.IXQContextApi;
import com.bytedance.android.xrtc.host.alog.XrALogGlobal;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.antiaddic.AppStateReporter;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XQContextImpl implements IXQContextApi {
    public static volatile XQContextImpl LIZLLL;
    public final String LIZ = "XQContextImpl";
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(219));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(218));

    public static XQContextImpl LJIIIZ() {
        if (LIZLLL == null) {
            synchronized (XQContextImpl.class) {
                if (LIZLLL == null) {
                    LIZLLL = new XQContextImpl();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.bytedance.android.xrsdk.api.host.context.IXQContextApi
    public final void isDebugMode() {
    }

    @Override // com.bytedance.android.xrsdk.api.host.context.IXQContextApi
    public final Activity LJ() {
        return ActivityStack.getValidTopActivity();
    }

    @Override // com.bytedance.android.xrsdk.api.host.context.IXQContextApi
    public final Activity getCurrentActivity() {
        return ActivityStack.getTopActivity();
    }

    public final List<InterfaceC1827230xXa> LJIIJ() {
        return (List) this.LIZJ.getValue();
    }

    public final List<INetworkStateChangeCallback> LJIIJJI() {
        return (List) this.LIZIZ.getValue();
    }

    @Override // com.bytedance.android.xrsdk.api.host.context.IXQContextApi
    public final List<Activity> getActivityStack() {
        Activity[] activityStack = ActivityStack.getActivityStack();
        Intrinsics.checkNotNullExpressionValue(activityStack, "getActivityStack(...)");
        return ArraysKt___ArraysKt.toList(activityStack);
    }

    @Override // com.bytedance.android.xrsdk.api.host.context.IXQContextApi
    public final boolean isAppForeground() {
        return !AppMonitor.INSTANCE.isAppBackground();
    }

    @Override // com.bytedance.android.xrsdk.api.host.context.IXQContextApi
    public final boolean isNetworkAvailable() {
        return NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext());
    }

    public static IXQContextApi LJIIIIZZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IXQContextApi.class, false);
        if (serviceFromMap != null) {
            return (IXQContextApi) serviceFromMap;
        }
        return LJIIIZ();
    }

    @Override // com.bytedance.android.xrsdk.api.host.context.IXQContextApi
    public final boolean LJFF() {
        NetworkUtils.NetworkType networkType = NetworkUtils.getNetworkType(AppContextManager.INSTANCE.getApplicationContext());
        if (!networkType.is3GOrHigher() && !networkType.is2G()) {
            return false;
        }
        return true;
    }

    public XQContextImpl() {
        InterfaceC1277160jEN interfaceC1277160jEN = new InterfaceC1277160jEN() { // from class: X.0xXZ
            @Override // X.InterfaceC1277160jEN
            public final void onMainActivityResumed() {
            }

            @Override // X.InterfaceC1277160jEN
            public final void onAppEnterBackGround() {
                XrALogGlobal xrALogGlobal = XrALogGlobal.LIZ;
                String str = this.a.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAppEnterBackGround, appLifecycleCallback.size=");
                sb.append(this.a.LJIIJ().size());
                sb.append(", ");
                sb.append(this.a.LJIIJ());
                xrALogGlobal.LJFF(str, StringBuilderCache.release(sb), true);
                Iterator<T> it = this.a.LJIIJ().iterator();
                while (it.hasNext()) {
                    ((InterfaceC1827230xXa) it.next()).onAppEnterBackground();
                }
            }

            @Override // X.InterfaceC1277160jEN
            public final void onAppEnterForeground() {
                XrALogGlobal xrALogGlobal = XrALogGlobal.LIZ;
                String str = this.a.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAppEnterForeground, appLifecycleCallback.size=");
                sb.append(this.a.LJIIJ().size());
                sb.append(", ");
                sb.append(this.a.LJIIJ());
                xrALogGlobal.LJFF(str, StringBuilderCache.release(sb), true);
                Iterator<T> it = this.a.LJIIJ().iterator();
                while (it.hasNext()) {
                    ((InterfaceC1827230xXa) it.next()).onAppEnterForeground();
                }
            }
        };
        EventBusWrapper.register(this);
        AppStateReporter.LJI().LIZJ(interfaceC1277160jEN);
    }

    @Override // com.bytedance.android.xrsdk.api.host.context.IXQContextApi
    public final void LIZIZ(Application.ActivityLifecycleCallbacks callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ApplicationHolder.getApplication().unregisterActivityLifecycleCallbacks(callback);
    }

    @Override // com.bytedance.android.xrsdk.api.host.context.IXQContextApi
    public final void LIZLLL(Application.ActivityLifecycleCallbacks callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ApplicationHolder.getApplication().registerActivityLifecycleCallbacks(callback);
    }

    @Override // com.bytedance.android.xrsdk.api.host.context.IXQContextApi
    public final void LIZ(INetworkStateChangeCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        synchronized (LJIIJJI()) {
            LJIIJJI().add(callback);
        }
    }

    @Override // com.bytedance.android.xrsdk.api.host.context.IXQContextApi
    public final void LJI(INetworkStateChangeCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        synchronized (LJIIJJI()) {
            LJIIJJI().remove(callback);
        }
    }

    @Override // com.bytedance.android.xrsdk.api.host.context.IXQContextApi
    public final void LIZJ(InterfaceC1827230xXa interfaceC1827230xXa) {
        if (interfaceC1827230xXa != null && LJIIJ().contains(interfaceC1827230xXa)) {
            LJIIJ().remove(interfaceC1827230xXa);
        }
        XrALogGlobal xrALogGlobal = XrALogGlobal.LIZ;
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unregisterAppLifecycleCallback, callback=");
        sb.append(interfaceC1827230xXa);
        sb.append(", callbacks size=");
        sb.append(LJIIJ().size());
        xrALogGlobal.LJFF(str, StringBuilderCache.release(sb), true);
    }

    @Override // com.bytedance.android.xrsdk.api.host.context.IXQContextApi
    public final void LJII(InterfaceC1827230xXa interfaceC1827230xXa) {
        if (!LJIIJ().contains(interfaceC1827230xXa)) {
            LJIIJ().add(interfaceC1827230xXa);
        }
        XrALogGlobal xrALogGlobal = XrALogGlobal.LIZ;
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerAppLifecycleCallback, callback=");
        sb.append(interfaceC1827230xXa);
        sb.append(", callbacks size=");
        sb.append(LJIIJ().size());
        xrALogGlobal.LJFF(str, StringBuilderCache.release(sb), true);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0023  */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onEvent(X.C1297560jlH r5) {
        /*
            r4 = this;
            if (r5 == 0) goto L23
            int r0 = r5.LIZ
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            if (r2 == 0) goto L23
            int r1 = r2.intValue()
            r0 = 1
            if (r1 != r0) goto L19
            com.bytedance.android.xrsdk.api.callback.INetworkStateChangeCallback$NetworkType r3 = com.bytedance.android.xrsdk.api.callback.INetworkStateChangeCallback.NetworkType.MOBILE
        L13:
            java.util.List r2 = r4.LJIIJJI()
            monitor-enter(r2)
            goto L26
        L19:
            int r1 = r2.intValue()
            r0 = 2
            if (r1 != r0) goto L23
            com.bytedance.android.xrsdk.api.callback.INetworkStateChangeCallback$NetworkType r3 = com.bytedance.android.xrsdk.api.callback.INetworkStateChangeCallback.NetworkType.WIFI
            goto L13
        L23:
            com.bytedance.android.xrsdk.api.callback.INetworkStateChangeCallback$NetworkType r3 = com.bytedance.android.xrsdk.api.callback.INetworkStateChangeCallback.NetworkType.NONE
            goto L13
        L26:
            java.util.List r0 = r4.LJIIJJI()     // Catch: java.lang.Throwable -> L40
            java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Throwable -> L40
        L2e:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> L40
            if (r0 == 0) goto L3e
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Throwable -> L40
            com.bytedance.android.xrsdk.api.callback.INetworkStateChangeCallback r0 = (com.bytedance.android.xrsdk.api.callback.INetworkStateChangeCallback) r0     // Catch: java.lang.Throwable -> L40
            r0.LIZ(r3)     // Catch: java.lang.Throwable -> L40
            goto L2e
        L3e:
            monitor-exit(r2)
            return
        L40:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xrtc.host.context.XQContextImpl.onEvent(X.0jlH):void");
    }
}
