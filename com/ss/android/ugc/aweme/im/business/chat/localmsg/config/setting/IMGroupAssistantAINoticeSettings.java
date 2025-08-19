package com.ss.android.ugc.aweme.im.business.chat.localmsg.config.setting;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.text.StringsKt__StringsJVMKt;

@SettingsKey("im_group_ai_assistant_guide_notice")
/* loaded from: classes6.dex */
public final class IMGroupAssistantAINoticeSettings {

    @Group(isDefault = true)
    public static final GroupAssistantAINoticeConfigModel LIZ = new GroupAssistantAINoticeConfigModel();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(197));

    public static GroupAssistantAINoticeConfigModel LIZIZ() {
        return (GroupAssistantAINoticeConfigModel) LIZIZ.getValue();
    }

    public static SystemContent LIZ(int i, String str, String str2, String str3, String str4, String str5) {
        if (str2 == null || str3 == null) {
            return null;
        }
        String strReplace$default = StringsKt__StringsJVMKt.replace$default(str3, "CONVERSATION_ID", str4, false, 4, (Object) null);
        SystemContent systemContent = new SystemContent();
        systemContent.setType(i);
        systemContent.setTips(str);
        SystemContent.Key key = new SystemContent.Key();
        key.setAction(4);
        key.setLink(strReplace$default);
        key.setKey(ProfileManager.VERSION);
        key.setName(str2);
        systemContent.setTemplate(new SystemContent.Key[]{key});
        systemContent.setScene(str5);
        return systemContent;
    }
}
