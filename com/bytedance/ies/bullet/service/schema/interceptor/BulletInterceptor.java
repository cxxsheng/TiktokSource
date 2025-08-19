package com.bytedance.ies.bullet.service.schema.interceptor;

import X.C1526010phk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.settings.ForestSettingsConfig;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.schema.ISchemaMutableData;
import com.bytedance.ies.bullet.service.sdk.SchemaInterceptor;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BulletInterceptor extends SchemaInterceptor {
    public static final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"packages", "__x_session_id", "web_domain_party", "enable_third_party_web_ui"});
    public final String LIZ;
    public final C1526010phk LIZIZ;
    public final String LIZJ;

    @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
    public final String getName() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0phk] */
    public BulletInterceptor(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        this.LIZ = bid;
        this.LIZIZ = new SchemaInterceptor() { // from class: X.0phk
            @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
            public final String getName() {
                return "forest";
            }

            @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
            public final boolean convert(ISchemaMutableData schemaData) {
                ForestSettingsConfig forestSettingsConfig;
                Intrinsics.checkNotNullParameter(schemaData, "schemaData");
                Map<String, String> queryItems = schemaData.getQueryItems();
                if (!Intrinsics.areEqual(queryItems.get("enable_preload"), "main_ssr")) {
                    queryItems = null;
                }
                if (queryItems != null) {
                    schemaData.addParam("loader_name", new StringParam("forest"), false);
                    schemaData.addParam("streaming_load", new IntegerParam(1), false);
                    schemaData.addParam("enable_preload", new StringParam("main"), true);
                }
                Map<String, String> queryItems2 = schemaData.getQueryItems();
                String str = queryItems2.get("enable_preload");
                if (str == null) {
                    str = "disable";
                }
                if ((!Intrinsics.areEqual(str, "disable")) && (Intrinsics.areEqual(queryItems2.get("append_common_params"), ProfileManager.VERSION) || LoaderUtil.INSTANCE.isNotNullOrEmpty(queryItems2.get("append_global_props")))) {
                    schemaData.addParam("delay_preload", new IntegerParam(1), false);
                }
                String str2 = schemaData.getQueryItems().get("enable_preload");
                if (str2 != null && str2.length() > 0 && (!Intrinsics.areEqual(str2, "disable"))) {
                    schemaData.addParam("forest_max_age", new IntegerParam(5), false);
                }
                IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
                if (iBulletSettingsService != null && (forestSettingsConfig = (ForestSettingsConfig) iBulletSettingsService.obtainSettings(ForestSettingsConfig.class)) != null && Intrinsics.areEqual(schemaData.getQueryItems().get("loader_name"), "forest")) {
                    String strLIZJ = forestSettingsConfig.LIZJ();
                    if (Intrinsics.areEqual(strLIZJ, "concurrent") && strLIZJ != null) {
                        schemaData.addParam("forest_buffer_mode", new StringParam(strLIZJ), false);
                    }
                }
                return true;
            }
        };
        this.LIZJ = "Bullet";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x014e  */
    @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean convert(com.bytedance.ies.bullet.service.schema.ISchemaMutableData r22) {
        /*
            Method dump skipped, instructions count: 936
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.service.schema.interceptor.BulletInterceptor.convert(com.bytedance.ies.bullet.service.schema.ISchemaMutableData):boolean");
    }
}
