package com.bytedance.lynx.hybrid.param;

import X.C1562700qev;
import X.C1562830qf8;
import X.InterfaceC1563170qfg;
import com.bytedance.lynx.hybrid.HybridEnvironment;
import com.bytedance.lynx.hybrid.IKitInitParam;
import com.bytedance.lynx.hybrid.base.IKitView;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class HybridContext {
    public final String LIZ;
    public String LIZIZ;
    public final String LIZJ;
    public IKitInitParam LIZLLL;
    public final RuntimeInfo LJ;
    public JSONObject LJFF;
    public final String LJI;
    public final String LJII;
    public String LJIIIIZZ;

    public final String getContainerId() {
        return this.LIZ;
    }

    public final IKitView LIZIZ() {
        return C1562700qev.LIZIZ(this.LIZ);
    }

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public HybridContext() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(String.valueOf(System.currentTimeMillis()));
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(UUID.randomUUID().toString());
        this.LIZ = StringBuilderCache.release(sb);
        this.LIZIZ = "hybridkit_default_bid";
        this.LIZJ = "";
        this.LJ = new RuntimeInfo();
        this.LJFF = new JSONObject();
        this.LJI = "hybridkit_default_bid";
        this.LJII = "";
    }

    public final void setHybridParams(IKitInitParam iKitInitParam) {
        this.LIZLLL = iKitInitParam;
    }

    public final <T> T LIZ(Class<T> cls) {
        HybridEnvironment.LJI.getClass();
        HybridEnvironment hybridEnvironmentLIZ = C1562830qf8.LIZ();
        InterfaceC1563170qfg interfaceC1563170qfg = hybridEnvironmentLIZ.LIZJ.get(this.LIZ);
        if (interfaceC1563170qfg != null) {
            return (T) interfaceC1563170qfg.get(cls);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof HybridContext) {
            return Intrinsics.areEqual(((HybridContext) obj).LIZ, this.LIZ);
        }
        return false;
    }

    public final void LIZJ(long j) throws JSONException {
        JSONObject jSONObject = this.LJFF;
        if (jSONObject.length() == 0) {
            jSONObject.put("container_init_cost", j);
            return;
        }
        if ((jSONObject.length() != 1 || jSONObject.optLong("container_init_cost") != 0) && jSONObject.length() <= 1) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("container_init_cost", j);
        this.LJFF = jSONObject2;
    }

    public final <T> void putDependency(Class<T> cls, T t2) {
        HybridEnvironment.LJI.getClass();
        HybridEnvironment hybridEnvironmentLIZ = C1562830qf8.LIZ();
        String str = this.LIZ;
        if (hybridEnvironmentLIZ.LIZJ.get(str) == null) {
            hybridEnvironmentLIZ.LIZJ.put(str, new InterfaceC1563170qfg() { // from class: X.0qrS
                public final ConcurrentHashMap<Class<?>, InterfaceC1570500qrV<?>> LIZ = new ConcurrentHashMap<>();

                @Override // X.InterfaceC1563170qfg
                public final void release() {
                    Iterator<Map.Entry<Class<?>, InterfaceC1570500qrV<?>>> it = this.LIZ.entrySet().iterator();
                    while (it.hasNext()) {
                        Object objProvideInstance = it.next().getValue().provideInstance();
                        if (objProvideInstance instanceof InterfaceC1570510qrW) {
                            ((InterfaceC1570510qrW) objProvideInstance).release();
                        } else {
                            it.remove();
                        }
                    }
                }

                @Override // X.InterfaceC1563170qfg
                public final <T> T get(Class<T> cls2) {
                    T t3;
                    InterfaceC1570500qrV<?> interfaceC1570500qrV = this.LIZ.get(cls2);
                    if (interfaceC1570500qrV == null || (t3 = (T) interfaceC1570500qrV.provideInstance()) == null || !cls2.isAssignableFrom(t3.getClass())) {
                        return null;
                    }
                    return t3;
                }

                @Override // X.InterfaceC1563170qfg
                public final <T> void LIZ(Class<T> cls2, final T t3) {
                    if (t3 != null) {
                        if (t3 instanceof InterfaceC1570490qrU) {
                            if (this.LIZ.get(cls2) == null) {
                                this.LIZ.put(cls2, new InterfaceC1570500qrV<T>(t3) { // from class: X.0qrT
                                    public final T LIZ;

                                    @Override // X.InterfaceC1570500qrV
                                    public final T provideInstance() {
                                        return this.LIZ;
                                    }

                                    {
                                        this.LIZ = t3;
                                    }
                                });
                                return;
                            }
                            Object next = get(cls2);
                            while (next instanceof InterfaceC1570490qrU) {
                                InterfaceC1570490qrU interfaceC1570490qrU = (InterfaceC1570490qrU) next;
                                if (interfaceC1570490qrU.next() == null) {
                                    ((InterfaceC1570490qrU) next).m18next();
                                    return;
                                }
                                next = interfaceC1570490qrU.next();
                            }
                            return;
                        }
                        this.LIZ.put(cls2, new InterfaceC1570500qrV<T>(t3) { // from class: X.0qrT
                            public final T LIZ;

                            @Override // X.InterfaceC1570500qrV
                            public final T provideInstance() {
                                return this.LIZ;
                            }

                            {
                                this.LIZ = t3;
                            }
                        });
                        return;
                    }
                    final Object obj = null;
                    this.LIZ.put(cls2, new InterfaceC1570500qrV<T>(obj) { // from class: X.0qrT
                        public final T LIZ;

                        @Override // X.InterfaceC1570500qrV
                        public final T provideInstance() {
                            return this.LIZ;
                        }

                        {
                            this.LIZ = obj;
                        }
                    });
                }
            });
        }
        InterfaceC1563170qfg interfaceC1563170qfg = hybridEnvironmentLIZ.LIZJ.get(str);
        if (interfaceC1563170qfg != null) {
            interfaceC1563170qfg.LIZ(cls, t2);
        }
    }
}
