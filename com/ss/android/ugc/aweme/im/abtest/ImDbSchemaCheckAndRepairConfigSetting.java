package com.ss.android.ugc.aweme.im.abtest;

import X.C20446314sk;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@SettingsKey("im_db_schema_check_and_repair_config")
/* loaded from: classes37.dex */
public final class ImDbSchemaCheckAndRepairConfigSetting {

    @Group(isDefault = true, value = "默认配置")
    public static final C20446314sk LIZ = new C20446314sk(0, TimeUnit.DAYS.toMillis(1), TimeUnit.SECONDS.toMillis(15), 5);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(343));
}
