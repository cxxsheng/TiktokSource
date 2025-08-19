package com.ss.android.ugc.aweme.commercialize.depend.rifle;

import X.InterfaceC1541270q6M;
import com.bytedance.ies.abmock.ConfigurationCallbacks;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.android.rifle.IRifleAdConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class RifleAdConfigImpl implements IRifleAdConfig {
    public static RifleAdConfigImpl LIZ() {
        return new RifleAdConfigImpl();
    }

    @Override // com.bytedance.ies.android.rifle.IRifleAdConfig
    public final InterfaceC1541270q6M getSettingDepend() {
        return new InterfaceC1541270q6M() { // from class: X.01pQ
            /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
            @Override // X.InterfaceC1541270q6M
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.String LIZIZ() {
                /*
                    r5 = this;
                    com.bytedance.ies.abmock.SettingsManager r3 = com.bytedance.ies.abmock.SettingsManager.getInstance()     // Catch: java.lang.Throwable -> L19
                    java.lang.String r2 = "rifle_ad_settings"
                    java.lang.Class<com.google.gson.JsonObject> r1 = com.google.gson.JsonObject.class
                    r0 = 0
                    java.lang.Object r0 = r3.getValueSafely(r2, r1, r0)     // Catch: java.lang.Throwable -> L19
                    com.google.gson.JsonObject r0 = (com.google.gson.JsonObject) r0     // Catch: java.lang.Throwable -> L19
                    if (r0 == 0) goto L25
                    java.lang.String r1 = r0.toString()     // Catch: java.lang.Throwable -> L19
                    if (r1 == 0) goto L25
                    goto L27
                L19:
                    r4 = move-exception
                    java.lang.String r3 = "java/lang/Throwable"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.s.a.u.aw.com1.dep.rif.rif8"
                    java.lang.String r0 = "g"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                L25:
                    java.lang.String r1 = ""
                L27:
                    java.lang.String r0 = X.C01SP.LIZ()
                    java.lang.String r0 = X.C494001pP.LIZ(r1, r0)
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C494101pQ.LIZIZ():java.lang.String");
            }

            @Override // X.InterfaceC1541270q6M
            public final void LIZ(final InterfaceC494501pU callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                SettingsManager.getInstance().registerConfigurationCallbacks(new ConfigurationCallbacks() { // from class: X.01pS
                    @Override // com.bytedance.ies.abmock.ConfigurationCallbacks
                    public final void onChanged() {
                        callback.callback();
                    }
                });
            }
        };
    }
}
