package com.ss.android.ugc.aweme.net_protector;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.safemode.SmartProtected.utils.logger.LLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.net_protector.INetProtectorCallback;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class NetProtectorServiceImpl implements INetProtectorCallback {
    public static volatile NetProtectorServiceImpl LIZ;

    public static NetProtectorServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (NetProtectorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new NetProtectorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static INetProtectorCallback LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INetProtectorCallback.class, false);
        if (serviceFromMap != null) {
            return (INetProtectorCallback) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.bytedance.mt.protector.net_protector.INetProtectorCallback
    public final void ensureNotReachHere(Exception exc, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ensureNotReachHere ");
        sb.append(str);
        LLog.LIZ("NetInterceptor", StringBuilderCache.release(sb), new Object[0]);
        Ensure.ensureNotReachHere(exc, str);
    }

    @Override // com.bytedance.mt.protector.net_protector.INetProtectorCallback
    public final void onMobEventResponse(String url, String from, int i) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(from, "from");
        try {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("url", url);
            eventMapBuilderNewBuilder.appendParam("from", from);
            eventMapBuilderNewBuilder.appendParam("error_code", i);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("net_protector_event", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.net_protector.NetProtectorServiceImpl", "com.ss.android.ugc.aweme.net_protector.NetProtectorServiceImpl", "onMobEventResponse", "(Ljava/lang/String;Ljava/lang/String;I)V", "0");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.net27.net28", "omeres1", "java/lang/Throwable", ProfileManager.VERSION);
            LLog.LIZJ("NetInterceptor", th, "MobClickHelper upload net_protector_event", new Object[0]);
        }
    }

    @Override // com.bytedance.mt.protector.net_protector.INetProtectorCallback
    public final void onMobEvent431(String url, String from, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(from, "from");
        try {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("url", url);
            eventMapBuilderNewBuilder.appendParam("from", from);
            eventMapBuilderNewBuilder.appendParam("header_size", i);
            eventMapBuilderNewBuilder.appendParam("url_size", i2);
            eventMapBuilderNewBuilder.appendParam("total_size", i3);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("net_protector_431_event", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.net_protector.NetProtectorServiceImpl", "com.ss.android.ugc.aweme.net_protector.NetProtectorServiceImpl", "onMobEvent431", "(Ljava/lang/String;Ljava/lang/String;III)V", "0");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.net27.net28", "omeve6", "java/lang/Throwable", ProfileManager.VERSION);
            LLog.LIZJ("NetInterceptor", th, "MobClickHelper upload net_protector_431_event", new Object[0]);
        }
    }
}
