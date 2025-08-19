package com.ss.android.ugc.aweme.text;

import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;

@SettingsKey("text_record_mode_backgrounds")
/* loaded from: classes9.dex */
public final class TextBackgroundConfigSetting {
    public static final /* synthetic */ int LIZ = 0;

    public static final class TextBackgroundConfig {

        @SerializedName("bg_colors")
        public final String[] bgColors;

        @SerializedName("bg_image")
        public final UrlModel bgImageUrls;

        @SerializedName("font_color")
        public final String fontColor;

        @SerializedName("hint_color")
        public final String hintColor;

        @SerializedName("is_color_bg")
        public final Boolean isColorBg = Boolean.FALSE;

        public final String[] getBgColors() {
            return this.bgColors;
        }

        public final UrlModel getBgImageUrls() {
            return this.bgImageUrls;
        }

        public final String getFontColor() {
            return this.fontColor;
        }

        public final String getHintColor() {
            return this.hintColor;
        }

        public final Boolean isColorBg() {
            return this.isColorBg;
        }
    }
}
