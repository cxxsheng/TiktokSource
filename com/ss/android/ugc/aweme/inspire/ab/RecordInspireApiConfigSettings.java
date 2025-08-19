package com.ss.android.ugc.aweme.inspire.ab;

import X.C424380Gdl;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@SettingsKey("tool_record_inspire_api_config")
/* loaded from: classes2.dex */
public final class RecordInspireApiConfigSettings {

    @Group(isDefault = true, value = "默认配置")
    public static final C424380Gdl LIZ = new C424380Gdl("mix", 43034, 43017, 43018, 43019, 43334, 43335, 8, 12);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(304));

    public static C424380Gdl LIZ() {
        return (C424380Gdl) LIZIZ.getValue();
    }
}
