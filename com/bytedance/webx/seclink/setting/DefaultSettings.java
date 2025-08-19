package com.bytedance.webx.seclink.setting;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes26.dex */
public final class DefaultSettings {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final String LIZIZ;
    public static final Lazy LIZJ;
    public static final DefaultSettings LIZLLL;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(DefaultSettings.class), "SETTINGS", "getSETTINGS()Lcom/bytedance/webx/seclink/setting/SettingConfig;");
        Reflection.property1(propertyReference1Impl);
        LIZ = new KProperty[]{propertyReference1Impl};
        LIZLLL = new DefaultSettings();
        LIZIZ = "{\n    \"config\": {\n        \"custom_settings_biz_first\": true,\n        \"error_overwhelming_count\": 100,\n        \"error_overwhelming_duration\": 1800,\n        \"period\": 86400,\n        \"safe_duration_after_overwhelming\": 1800,\n        \"seclink_settings_version\": \"B350AFCAB4F3218AF5D74ADC624143E2\",\n        \"settings_url_array\": [\n            \"https://rc.zijieapi.com/seclink/setting/v1\",\n            \"https://seclink.bytedance.com/setting/v1\",\n            \"https://link.wtturl.cn/setting/v1\",\n            \"https://api.xseclink.cn/setting/v1\",\n            \"https://api.xseclink.com/setting/v1\"\n        ],\n        \"sync_check_time_limit\": 1,\n        \"use_cache\": true,\n        \"verify_host_array\": [\n            \"https://seclink.bytedance.com\",\n            \"https://api.xseclink.cn\",\n            \"https://link.wtturl.cn\"\n        ]\n    },\n    \"global\": {\n        \"async_mode\": true,\n        \"enable\": true,\n        \"scheme\": [\n            \"https\",\n            \"http\"\n        ],\n        \"use_verify_mode_v2\": true\n    }\n}\n ";
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(217));
    }
}
