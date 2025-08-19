package com.bytedance.sdk.account.monitor.settings;

import X.AbstractC20319214Vv;
import X.AbstractC20319314Vw;
import X.C20319014Vt;
import X.C20319514Vy;
import java.util.concurrent.ThreadLocalRandom;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class MonitorControlSettings extends AbstractC20319314Vw {
    public static final /* synthetic */ KProperty[] LJI;
    public static final Lazy LJII;
    public static final C20319514Vy LJIIIIZZ;
    public static final C20319014Vt LJIIIZ;
    public static final MonitorControlSettings LJIIJ;

    @Override // X.AbstractC20319314Vw
    public final void LIZIZ() {
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.14Vt] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(MonitorControlSettings.class), "defaultSeed", "getDefaultSeed()I");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(MonitorControlSettings.class), "defaultConfig", "getDefaultConfig()Lcom/bytedance/sdk/account/monitor/settings/IAccountMonitorDefaultConfigService;");
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(MonitorControlSettings.class), "monitorConfig", "getMonitorConfig()Lcom/bytedance/sdk/account/monitor/settings/MonitorConfig;");
        Reflection.property1(propertyReference1Impl3);
        LJI = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        MonitorControlSettings monitorControlSettings = new MonitorControlSettings();
        LJIIJ = monitorControlSettings;
        LJII = LazyKt__LazyJVMKt.lazy((MonitorControlSettings$defaultSeed$2) new Function0<Integer>() { // from class: com.bytedance.sdk.account.monitor.settings.MonitorControlSettings$defaultSeed$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(ThreadLocalRandom.current().nextInt());
            }
        });
        LJIIIIZZ = new C20319514Vy(IAccountMonitorDefaultConfigService.class);
        final MonitorControlSettings$monitorConfig$2 monitorControlSettings$monitorConfig$2 = new MonitorControlSettings$monitorConfig$2(monitorControlSettings);
        LJIIIZ = new AbstractC20319214Vv<T>(monitorControlSettings$monitorConfig$2) { // from class: X.14Vt
            public JSONObject b;
            public final Function1<JSONObject, T> c;
            public final boolean d = false;
            public Object a = C20319114Vu.LIZ;

            @Override // X.AbstractC20319214Vv
            public final boolean LIZ() {
                return this.d;
            }

            {
                this.c = monitorControlSettings$monitorConfig$2;
            }

            @Override // X.AbstractC20319214Vv
            public final T LIZIZ(JSONObject jSONObject) {
                T t2;
                T t3;
                if ((this.d || this.b == jSONObject) && (t2 = (T) this.a) != C20319114Vu.LIZ) {
                    return t2;
                }
                synchronized (this) {
                    if ((this.d || this.b == jSONObject) && (t3 = (T) this.a) != C20319114Vu.LIZ) {
                        return t3;
                    }
                    T tInvoke = this.c.invoke(jSONObject);
                    this.a = tInvoke;
                    this.b = jSONObject;
                    return tInvoke;
                }
            }
        };
    }
}
