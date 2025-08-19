package com.ss.android.ugc.aweme.awemepaas_adapt;

import X.C0HZA;
import android.app.Application;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.huawei.agconnect.AGConnectInstance;
import com.huawei.agconnect.AGConnectOptionsBuilder;
import com.ss.android.ugc.aweme.lancet.AwarenessInitLancet;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayInputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class DefaultInitLancetFlavorService implements IInitLancetFlavorService {
    public static volatile DefaultInitLancetFlavorService LIZ;

    public static DefaultInitLancetFlavorService LIZJ() {
        if (LIZ == null) {
            synchronized (DefaultInitLancetFlavorService.class) {
                if (LIZ == null) {
                    LIZ = new DefaultInitLancetFlavorService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IInitLancetFlavorService
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IInitLancetFlavorService
    public final void LIZ() {
        if (AwarenessInitLancet.mStarted.compareAndSet(false, true)) {
            C0HZA.LIZIZ("AwarenessInitHelper", "start initHuaweiConfig");
            try {
                String huaweiConfigFromFile = AwarenessInitLancet.getHuaweiConfigFromFile();
                if (huaweiConfigFromFile == null) {
                    return;
                }
                JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(new JSONObject(huaweiConfigFromFile), "client");
                Application application = ApplicationHolder.getApplication();
                AGConnectOptionsBuilder aGConnectOptionsBuilder = new AGConnectOptionsBuilder();
                byte[] bytes = huaweiConfigFromFile.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                aGConnectOptionsBuilder.setInputStream(new ByteArrayInputStream(bytes));
                aGConnectOptionsBuilder.setClientId(jSONObject.optString("client_id"));
                aGConnectOptionsBuilder.setClientSecret(jSONObject.optString("client_secret"));
                aGConnectOptionsBuilder.setApiKey(jSONObject.optString("api_key"));
                aGConnectOptionsBuilder.setCPId(jSONObject.optString("cp_id"));
                aGConnectOptionsBuilder.setProductId(jSONObject.optString("product_id"));
                aGConnectOptionsBuilder.setAppId(jSONObject.optString(Constants.APP_ID));
                AGConnectInstance.initialize(application, aGConnectOptionsBuilder);
                C0HZA.LIZIZ("AwarenessInitHelper", "success initHuaweiConfig");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.awemepaas_adapt.DefaultInitLancetFlavorService", "inhuacon", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error when initHuaweiConfig:");
                sb.append(th.getLocalizedMessage());
                C0HZA.LJ("AwarenessInitHelper", StringBuilderCache.release(sb));
            }
        }
    }
}
