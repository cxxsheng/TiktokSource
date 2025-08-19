package com.ss.android.ugc.aweme.property;

import X.C0GSS;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@SettingsKey("lora_multi_portrait_config")
/* loaded from: classes2.dex */
public final class LoraMultiPortraitConfig {

    @Group(isDefault = true, value = "默认")
    public static final C0GSS LIZ = new C0GSS(3, CollectionsKt__CollectionsKt.emptyList());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(441));

    public static final C0GSS LIZ() {
        return (C0GSS) LIZIZ.getValue();
    }
}
