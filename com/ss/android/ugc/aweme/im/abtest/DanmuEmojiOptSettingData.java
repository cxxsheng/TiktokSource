package com.ss.android.ugc.aweme.im.abtest;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes48.dex */
public final class DanmuEmojiOptSettingData implements Serializable {

    @SerializedName("enable_font_opt")
    public final boolean enableFontOpt = true;

    @SerializedName("enable_state_change_opt")
    public final boolean enableStateChangeOpt = true;

    @SerializedName("enable_configuration_change_opt")
    public final boolean enableConfigurationChangeOpt = true;

    @SerializedName("enable_animate_view_layout_param_opt")
    public final boolean enableAnimateViewLayoutParamOpt = true;

    @SerializedName("enable_keyboard_opt")
    public final boolean enableKeyBoardOpt = true;

    @SerializedName("enable_keyboard_memory_leak_opt")
    public final boolean enableKeyBoardMemoryLeakOpt = true;

    public final boolean getEnableAnimateViewLayoutParamOpt() {
        return this.enableAnimateViewLayoutParamOpt;
    }

    public final boolean getEnableConfigurationChangeOpt() {
        return this.enableConfigurationChangeOpt;
    }

    public final boolean getEnableFontOpt() {
        return this.enableFontOpt;
    }

    public final boolean getEnableKeyBoardMemoryLeakOpt() {
        return this.enableKeyBoardMemoryLeakOpt;
    }

    public final boolean getEnableKeyBoardOpt() {
        return this.enableKeyBoardOpt;
    }

    public final boolean getEnableStateChangeOpt() {
        return this.enableStateChangeOpt;
    }
}
