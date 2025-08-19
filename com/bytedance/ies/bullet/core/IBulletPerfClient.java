package com.bytedance.ies.bullet.core;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public interface IBulletPerfClient {

    public static final class DefaultImpls {
        public static void onUpdate(IBulletPerfClient iBulletPerfClient, JSONObject engineMetrics, JSONObject bulletMetrics, String str) {
            Intrinsics.checkNotNullParameter(engineMetrics, "engineMetrics");
            Intrinsics.checkNotNullParameter(bulletMetrics, "bulletMetrics");
        }
    }

    void onSetup(JSONObject jSONObject, JSONObject jSONObject2);

    void onUpdate(JSONObject jSONObject, JSONObject jSONObject2);

    void onUpdate(JSONObject jSONObject, JSONObject jSONObject2, String str);

    /* loaded from: classes15.dex */
    public static class Base implements IBulletPerfClient {
        @Override // com.bytedance.ies.bullet.core.IBulletPerfClient
        public void onSetup(JSONObject engineMetrics, JSONObject bulletMetrics) {
            Intrinsics.checkNotNullParameter(engineMetrics, "engineMetrics");
            Intrinsics.checkNotNullParameter(bulletMetrics, "bulletMetrics");
        }

        @Override // com.bytedance.ies.bullet.core.IBulletPerfClient
        public void onUpdate(JSONObject engineMetrics, JSONObject bulletMetrics) {
            Intrinsics.checkNotNullParameter(engineMetrics, "engineMetrics");
            Intrinsics.checkNotNullParameter(bulletMetrics, "bulletMetrics");
        }

        @Override // com.bytedance.ies.bullet.core.IBulletPerfClient
        public void onUpdate(JSONObject engineMetrics, JSONObject bulletMetrics, String str) {
            Intrinsics.checkNotNullParameter(engineMetrics, "engineMetrics");
            Intrinsics.checkNotNullParameter(bulletMetrics, "bulletMetrics");
            onUpdate(engineMetrics, bulletMetrics);
        }
    }
}
