package com.ss.android.ugc.aweme.base.common;

import X.AnonymousClass0698;
import X.C02O1;
import X.InterfaceC925600a5L;
import X.InterfaceC925620a5N;
import X.InterfaceC925640a5P;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class ServiceCache {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(711));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(710));

    public static AnonymousClass0698 LIZIZ(Class clz) {
        Intrinsics.checkNotNullParameter(clz, "clz");
        Lazy lazy = LIZ;
        AnonymousClass0698 anonymousClass0698 = (AnonymousClass0698) ((ConcurrentHashMap) lazy.getValue()).get(clz);
        if (anonymousClass0698 == null) {
            anonymousClass0698 = (AnonymousClass0698) LIZ(clz);
            if (anonymousClass0698 != null) {
                ((ConcurrentHashMap) lazy.getValue()).put(clz, anonymousClass0698);
            } else {
                anonymousClass0698 = (AnonymousClass0698) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(clz.getClassLoader(), new Class[]{clz}, new C02O1());
            }
        }
        Intrinsics.checkNotNull(anonymousClass0698, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.base.common.ServiceCache.getService");
        return anonymousClass0698;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.0aNb] */
    public static Object LIZ(Class cls) throws JSONException {
        String strValue;
        Object objNewInstance;
        ?? Cast = 0;
        try {
            ServiceImpl serviceImpl = (ServiceImpl) cls.getAnnotation(ServiceImpl.class);
            if (serviceImpl == null || (strValue = serviceImpl.value()) == null || (objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(strValue).newInstance()) == null) {
                return null;
            }
            Cast = cls.cast(objNewInstance);
            return Cast;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.com.ser29", "ggen3ann3", "java/lang/Exception", ProfileManager.VERSION);
            if (!Intrinsics.areEqual(cls, InterfaceC925600a5L.class)) {
                ?? liveMonitorService = ((InterfaceC925600a5L) LIZIZ(InterfaceC925600a5L.class)).getLiveMonitorService();
                if (liveMonitorService != 0) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("clazz", cls.getName());
                    jSONObject.put("trace", new Throwable());
                    liveMonitorService.monitorEvent("ttlive_live_servicecache_generatedAnnotation_error", jSONObject, Cast, Cast);
                }
                InterfaceC925620a5N aLogService = ((InterfaceC925600a5L) LIZIZ(InterfaceC925600a5L.class)).getALogService();
                if (aLogService != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("clazz(");
                    sb.append(cls.getName());
                    sb.append(") trace(");
                    sb.append(new Throwable().getStackTrace());
                    sb.append(')');
                    aLogService.e("ServiceCache:getGeneratedAnnotation_error", StringBuilderCache.release(sb), e);
                }
            }
            return Cast;
        }
    }

    public static InterfaceC925640a5P LIZJ(Class clz, boolean z) {
        Intrinsics.checkNotNullParameter(clz, "clz");
        Lazy lazy = LIZIZ;
        InterfaceC925640a5P interfaceC925640a5P = (InterfaceC925640a5P) ((ConcurrentHashMap) lazy.getValue()).get(clz);
        if (interfaceC925640a5P == null) {
            interfaceC925640a5P = (InterfaceC925640a5P) LIZ(clz);
            if (interfaceC925640a5P != null) {
                ((ConcurrentHashMap) lazy.getValue()).put(clz, interfaceC925640a5P);
            } else {
                interfaceC925640a5P = (InterfaceC925640a5P) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(clz.getClassLoader(), new Class[]{clz}, new C02O1());
            }
        }
        interfaceC925640a5P.withLiveInit(z);
        Intrinsics.checkNotNull(interfaceC925640a5P, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.base.common.ServiceCache.getService");
        return interfaceC925640a5P;
    }
}
