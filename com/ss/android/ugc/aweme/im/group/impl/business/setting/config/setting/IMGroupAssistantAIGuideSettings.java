package com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;

@SettingsKey("im_group_ai_assistant_guide_panel")
/* loaded from: classes54.dex */
public final class IMGroupAssistantAIGuideSettings {

    @Group(isDefault = true)
    public static final GroupAssistantAIConfigModel LIZ = new GroupAssistantAIConfigModel();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(210));

    public static GroupAssistantAIConfigModel LIZ() {
        return (GroupAssistantAIConfigModel) LIZIZ.getValue();
    }
}
