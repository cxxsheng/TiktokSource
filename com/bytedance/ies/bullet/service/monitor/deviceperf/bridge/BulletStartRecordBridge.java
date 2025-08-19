package com.bytedance.ies.bullet.service.monitor.deviceperf.bridge;

import X.C1526980pjJ;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.BulletContainerContext;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.BulletSettings;
import com.bytedance.ies.bullet.service.base.ISettingService;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback;
import com.bytedance.ies.bullet.service.monitor.deviceperf.CpuMemoryHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class BulletStartRecordBridge extends BridgeMethod implements StatefulMethod {
    public final ContextProviderFactory a;
    public IBridgeMethod.Access b;
    public final String c;

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final IBridgeMethod.Access getAccess() {
        return this.b;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.c;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
    public final void setAccess(IBridgeMethod.Access access) {
        Intrinsics.checkNotNullParameter(access, "<set-?>");
        this.b = access;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BulletStartRecordBridge(ContextProviderFactory providerFactory) {
        super(providerFactory);
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        this.a = providerFactory;
        this.b = IBridgeMethod.Access.PRIVATE;
        this.c = "bullet.startRecord";
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
    public final void handle(JSONObject params, IBridgeMethod.ICallback callback) throws JSONException {
        BulletContext bulletContext;
        final String sessionId;
        Map map;
        Object obj;
        C1526980pjJ c1526980pjJ;
        AtomicBoolean atomicBoolean;
        final C1526980pjJ c1526980pjJ2;
        AtomicBoolean atomicBoolean2;
        Number cpuMemRecordFrequency;
        BulletSettings bulletSettingsProvideBulletSettings;
        BulletContainerContext containerContext;
        BulletContainerContext containerContext2;
        BulletContext bulletContext2;
        AbsBulletMonitorCallback monitorCallback;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IBulletContainer iBulletContainer = (IBulletContainer) this.a.provideInstance(IBulletContainer.class);
        Object obj2 = null;
        if (iBulletContainer != null && (bulletContext = iBulletContainer.getBulletContext()) != null && (sessionId = bulletContext.getSessionId()) != null) {
            boolean zOptBoolean = params.optBoolean("once");
            String strOptString = params.optString("key");
            Object objOpt = params.opt("frequency");
            Object objOpt2 = params.opt("category");
            if (objOpt2 instanceof Map) {
                map = (Map) objOpt2;
            } else {
                map = null;
            }
            IBulletContainer iBulletContainer2 = (IBulletContainer) this.a.provideInstance(IBulletContainer.class);
            if (iBulletContainer2 != null && (bulletContext2 = iBulletContainer2.getBulletContext()) != null && (monitorCallback = bulletContext2.getMonitorCallback()) != null) {
                if (map != null) {
                    jSONObject = new JSONObject(map);
                } else {
                    jSONObject = null;
                }
                monitorCallback.LJIIJJI("", jSONObject, null);
            }
            if (strOptString != null) {
                CpuMemoryHelper cpuMemoryHelper = CpuMemoryHelper.INSTANCE;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("user_interactive_key", strOptString);
                if (objOpt != null) {
                    jSONObject2.put("frequency", objOpt);
                }
                jSONObject2.put("once", zOptBoolean);
                cpuMemoryHelper.getClass();
                BulletContextManager.Companion companion = BulletContextManager.Companion;
                BulletContext context = companion.getInstance().getContext(sessionId);
                if (context != null && (containerContext2 = context.getContainerContext()) != null) {
                    obj = containerContext2.LJIIJ;
                } else {
                    obj = null;
                }
                if (obj instanceof C1526980pjJ) {
                    c1526980pjJ = (C1526980pjJ) obj;
                } else {
                    c1526980pjJ = null;
                }
                if (c1526980pjJ != null && (atomicBoolean = c1526980pjJ.LIZJ) != null && atomicBoolean.get()) {
                    String userInteractiveKey = JSONObjectProtectorUtils.getString(jSONObject2, "user_interactive_key");
                    if (JSONObjectProtectorUtils.getBoolean(jSONObject2, "once")) {
                        Intrinsics.checkNotNullExpressionValue(userInteractiveKey, "userInteractiveKey");
                        CpuMemoryHelper.LIZLLL(sessionId, userInteractiveKey);
                    } else {
                        ScheduledExecutorService scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor();
                        if (scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor != null) {
                            ConcurrentHashMap<String, ScheduledExecutorService> concurrentHashMap = CpuMemoryHelper.LIZIZ;
                            Intrinsics.checkNotNullExpressionValue(userInteractiveKey, "userInteractiveKey");
                            concurrentHashMap.put(userInteractiveKey, scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor);
                            BulletContext context2 = companion.getInstance().getContext(sessionId);
                            if (context2 != null && (containerContext = context2.getContainerContext()) != null) {
                                obj2 = containerContext.LJIIJ;
                            }
                            if ((obj2 instanceof C1526980pjJ) && (c1526980pjJ2 = (C1526980pjJ) obj2) != null && ((atomicBoolean2 = c1526980pjJ2.LIZJ) == null || atomicBoolean2.get())) {
                                long j = CpuMemoryHelper.LIZ;
                                if (j != -1) {
                                    c1526980pjJ2.LIZIZ(j, sessionId, "memory_warning");
                                }
                                if (jSONObject2.opt("frequency") != null) {
                                    Object objOpt3 = jSONObject2.opt("frequency");
                                    Intrinsics.checkNotNull(objOpt3, "null cannot be cast to non-null type kotlin.Number");
                                    cpuMemRecordFrequency = (Number) objOpt3;
                                } else {
                                    ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
                                    if (iSettingService == null || (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) == null || (cpuMemRecordFrequency = bulletSettingsProvideBulletSettings.getCpuMemRecordFrequency()) == null) {
                                        cpuMemRecordFrequency = 0;
                                    }
                                }
                                if (!Intrinsics.areEqual((Object) cpuMemRecordFrequency, (Object) 0)) {
                                    final String strOptString2 = jSONObject2.optString("user_interactive_key");
                                    final Ref.IntRef intRef = new Ref.IntRef();
                                    scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor.scheduleAtFixedRate(new Runnable() { // from class: X.0piV
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            Long l;
                                            Map<String, Long> memory = CpuMemoryHelper.INSTANCE.getMemory();
                                            if (memory != null && (l = memory.get("mem_java_used")) != null) {
                                                C1526980pjJ c1526980pjJ3 = c1526980pjJ2;
                                                String str = sessionId;
                                                String str2 = strOptString2;
                                                Ref.IntRef intRef2 = intRef;
                                                long jLongValue = l.longValue();
                                                if (c1526980pjJ3 != null) {
                                                    StringBuilder sb = StringBuilderCache.get();
                                                    sb.append(str2);
                                                    sb.append('_');
                                                    sb.append(intRef2.element);
                                                    c1526980pjJ3.LIZIZ(jLongValue, str, StringBuilderCache.release(sb));
                                                }
                                            }
                                            Double d = (Double) ((HashMap) CpuMemoryHelper.LIZIZ()).get("cpu_rate");
                                            if (d != null) {
                                                C1526980pjJ c1526980pjJ4 = c1526980pjJ2;
                                                String str3 = sessionId;
                                                String str4 = strOptString2;
                                                Ref.IntRef intRef3 = intRef;
                                                double dDoubleValue = d.doubleValue();
                                                if (c1526980pjJ4 != null) {
                                                    StringBuilder sb2 = StringBuilderCache.get();
                                                    sb2.append(str4);
                                                    sb2.append('_');
                                                    sb2.append(intRef3.element);
                                                    c1526980pjJ4.LIZ(str3, StringBuilderCache.release(sb2), dDoubleValue);
                                                }
                                            }
                                            intRef.element++;
                                        }
                                    }, cpuMemRecordFrequency.longValue(), cpuMemRecordFrequency.longValue(), TimeUnit.SECONDS);
                                }
                            }
                        }
                    }
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("code", 1);
                callback.onComplete(jSONObject3);
                return;
            }
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("code", 0);
            callback.onComplete(jSONObject4);
            return;
        }
        callback.onError(-1, "no sessionId");
    }
}
