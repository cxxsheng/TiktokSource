package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.dialog;

import X.C0FRZ;
import X.C1723450uqC;
import X.C394370FRo;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting.GroupAssistantAIAutoTalkConfigModel;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting.IMGroupAssistantAIAutoTalkSettings;
import com.ss.android.ugc.aweme.im.group.impl.common.util.report.common.GroupBaseEvent;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class GroupAIAssistantAutoTalkDialog extends GroupAIAssistantBaseDialog {
    public static final C0FRZ Companion = new C0FRZ();
    public final Lazy mobMap$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 221));
    public final Lazy convShortId$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 220));

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.dialog.GroupAIAssistantBaseDialog
    public String getGroupAISettingKey() {
        return "a:ai_lead_spk";
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.dialog.GroupAIAssistantBaseDialog
    public Integer getIconDrawable() {
        return Integer.valueOf(R.drawable.im_group_assistant_ai_icon_auto_talk);
    }

    private final Map<String, String> getMobMap() {
        return (Map) this.mobMap$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.dialog.GroupAIAssistantBaseDialog
    public GroupAssistantAIAutoTalkConfigModel getConfigModel() {
        IMGroupAssistantAIAutoTalkSettings.LIZ.getClass();
        return (GroupAssistantAIAutoTalkConfigModel) IMGroupAssistantAIAutoTalkSettings.LIZJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.dialog.GroupAIAssistantBaseDialog
    public long getConvShortId() {
        return ((Number) this.convShortId$delegate.getValue()).longValue();
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.dialog.GroupAIAssistantBaseDialog
    public void onSwitchChange(final boolean z) {
        final String str;
        super.onSwitchChange(z);
        final Conversation conversationLJI = C1723450uqC.LIZ().LJI(Long.valueOf(getConvShortId()));
        Map<String, String> mobMap = getMobMap();
        final String str2 = null;
        if (mobMap != null) {
            str = mobMap.get("enter_from");
        } else {
            str = null;
        }
        Map<String, String> mobMap2 = getMobMap();
        if (mobMap2 != null) {
            str2 = mobMap2.get("enter_method");
        }
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        new GroupBaseEvent<C394370FRo>(conversationLJI, str, str2, z) { // from class: X.0FRo
            @Override // com.ss.android.ugc.aweme.im.group.impl.common.util.report.common.GroupBaseEvent
            public final GroupBaseEvent LJIIJJI() {
                return this;
            }

            {
                String str3;
                Intrinsics.checkNotNullParameter(str, "enterFrom");
                Intrinsics.checkNotNullParameter(str2, "enterMethod");
                if (z) {
                    str3 = "on";
                } else {
                    str3 = "off";
                }
                LJI("status", str3);
            }
        }.report();
    }
}
