package com.ss.android.ugc.aweme.property;

import X.C419000GOh;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@SettingsKey("tools_ai_creation_lora_upload_config")
/* loaded from: classes2.dex */
public final class AICreationLoraUploadConfig {

    @Group(isDefault = true, value = "默认")
    public static final C419000GOh LIZ = new C419000GOh(15, 5);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(392));

    public static C419000GOh LIZ() {
        return (C419000GOh) LIZIZ.getValue();
    }
}
