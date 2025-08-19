package com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting;

import X.C817760Vvn;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes54.dex */
public final class GroupAssistantAIGreetingConfigModel extends GroupAssistantAIDialogConfigModel {

    @SerializedName("greeting_text")
    public final String greetingText;

    public final String getGreetingText() {
        return this.greetingText;
    }

    public GroupAssistantAIGreetingConfigModel() {
        this(C817760Vvn.LJFF(R.string.__res_0x7f11407d));
    }

    public GroupAssistantAIGreetingConfigModel(String str) {
        super(C817760Vvn.LJFF(R.string.__res_0x7f11407c), C817760Vvn.LJFF(R.string.__res_0x7f11407e), C817760Vvn.LJFF(R.string.__res_0x7f11407c));
        this.greetingText = str;
    }
}
