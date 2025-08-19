package com.ss.android.ugc.gamora.editor.effectsticker.ab;

import X.C0UAO;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@SettingsKey("edit_page_effect_use_ai_recommend_config")
/* loaded from: classes11.dex */
public final class EditPageEffectUseAIRecommendConfig {

    @Group(isDefault = true, value = "默认值")
    public static final C0UAO LIZ = new C0UAO("editing_recommend", 4, 5.0f, 20, 2.0f);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(883));

    public static C0UAO LIZ() {
        return (C0UAO) LIZIZ.getValue();
    }
}
