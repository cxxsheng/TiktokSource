package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes53.dex */
public final class SwitchButtonTabConfig implements Serializable {

    @SerializedName("switcher_button_fold_id")
    public String switcherButtonFoldId;

    @SerializedName("switcher_buttons")
    public List<SwitchButtonConfig> switcherButtons;

    public final String getSwitcherButtonFoldId() {
        return this.switcherButtonFoldId;
    }

    public final List<SwitchButtonConfig> getSwitcherButtons() {
        return this.switcherButtons;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{switcherButtonFoldId=");
        sb.append(this.switcherButtonFoldId);
        sb.append(", switcherButtons=");
        sb.append(this.switcherButtons);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setSwitcherButtonFoldId(String str) {
        this.switcherButtonFoldId = str;
    }

    public final void setSwitcherButtons(List<SwitchButtonConfig> list) {
        this.switcherButtons = list;
    }
}
