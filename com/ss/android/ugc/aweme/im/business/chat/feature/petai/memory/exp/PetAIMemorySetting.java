package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.exp;

import X.C529440Kip;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;

@SettingsKey("im_petai_memory_config")
/* loaded from: classes5.dex */
public final class PetAIMemorySetting {

    @Group(isDefault = true, value = "默认配置")
    public static final C529440Kip LIZ = new C529440Kip();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(192));

    public static C529440Kip LIZ() {
        return (C529440Kip) LIZIZ.getValue();
    }

    public static boolean LIZIZ() {
        if (LIZ().LJIILJJIL() == 1) {
            return true;
        }
        return false;
    }
}
