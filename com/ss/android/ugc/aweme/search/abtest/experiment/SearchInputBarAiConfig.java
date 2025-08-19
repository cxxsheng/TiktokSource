package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.ttm.player.MediaPlayer;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("search_input_bar_ai_config")
/* loaded from: classes20.dex */
public final class SearchInputBarAiConfig {

    @Group(isDefault = true, value = "线上")
    public static final Config LIZ = new Config();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));

    public static final class Config implements Serializable {

        @SerializedName("enable")
        public final boolean enable;

        @SerializedName("keyboard_only_ai")
        public final boolean keyboardOnlyAi;

        @SerializedName("keyboard_vos_ai")
        public final boolean keyboardVosAi;
        public final int buttonPos = 1;
        public final int maxLine = 1;

        @SerializedName("enable_page_height_ability")
        public final boolean enablePageHeightAbility = true;

        @SerializedName("vos_bug_log")
        public final boolean vosBugLog = true;

        @SerializedName("fix_null")
        public final boolean fixNull = true;

        @SerializedName("log_null")
        public final boolean logNull = true;

        @SerializedName("opt_inflate")
        public final boolean optInflate = true;

        @SerializedName("ai_icon_str")
        public final String aiIconStr = "问问AI";

        @SerializedName("ai_btn_stroke_width")
        public final float aiBtnStrokeWidth = 0.5f;

        @SerializedName("ai_btn_radius")
        public final float aiBtnRadius = 6.0f;

        @SerializedName("ai_icon_light")
        public final String aiIconLight = "https://lf3-static.bytednsdoc.com/obj/eden-cn/zkyvd_azlnnbz/ljhwZthlaukjlkulzlp/ai_search_bar/ic_ai_search_bar_btn_2_light.png";

        @SerializedName("ai_icon_dark")
        public final String aiIconDark = "https://lf3-static.bytednsdoc.com/obj/eden-cn/zkyvd_azlnnbz/ljhwZthlaukjlkulzlp/ai_search_bar/ic_ai_search_bar_btn_2.png";

        @SerializedName("ai_icon_selected")
        public final String aiIconSelected = "https://lf3-static.bytednsdoc.com/obj/eden-cn/zkyvd_azlnnbz/ljhwZthlaukjlkulzlp/ai_search_bar/ic_ai_search_bar_btn_2_select.png";

        @SerializedName("ai_icon_selected_light")
        public final String aiIconSelectedLight = "https://lf3-static.bytednsdoc.com/obj/eden-cn/zkyvd_azlnnbz/ljhwZthlaukjlkulzlp/ai_search_bar/ic_ai_search_bar_btn_2_select.png";

        @SerializedName("ai_btn_text_color_selected")
        public final String aiBtnTextColorSelected = "#FF4B7B";

        @SerializedName("ai_btn_text_color_selected_night")
        public final String aiBtnTextColorSelectedNight = "#FF4B7B";

        @SerializedName("ai_btn_text_color")
        public final String aiBtnTextColor = "#161823";

        @SerializedName("ai_btn_text_color_night")
        public final String aiBtnTextColorNight = "#E6FFFFFF";

        @SerializedName("ai_btn_bg_img_selected")
        public final String aiBtnBgImgSelected = "https://lf3-static.bytednsdoc.com/obj/eden-cn/zkyvd_azlnnbz/ljhwZthlaukjlkulzlp/ai_search_bar/search_btn_bg_deep_think_selected.png";

        @SerializedName("ai_btn_bg_img_unselected")
        public final String aiBtnBgImgUnselected = "https://lf3-static.bytednsdoc.com/obj/eden-cn/zkyvd_azlnnbz/ljhwZthlaukjlkulzlp/ai_search_bar/search_btn_bg_deep_think_unselected.png";

        @SerializedName("ai_btn_bg_img_selected_night")
        public final String aiBtnBgImgSelectedNight = "https://lf3-static.bytednsdoc.com/obj/eden-cn/zkyvd_azlnnbz/ljhwZthlaukjlkulzlp/ai_search_bar/search_btn_bg_deep_think_selected_night.png";

        @SerializedName("ai_btn_bg_img_unselected_night")
        public final String aiBtnBgImgUnselectedNight = "https://lf3-static.bytednsdoc.com/obj/eden-cn/zkyvd_azlnnbz/ljhwZthlaukjlkulzlp/ai_search_bar/search_btn_bg_deep_think_unselected_night.png";

        @SerializedName("ai_btn_bg_unselected")
        public final String aiBtnBgUnselectedColor = "#08161823";

        @SerializedName("ai_btn_bg_unselected_night")
        public final String aiBtnBgColorUnselectedNight = "#08161823";

        @SerializedName("ai_btn_bg_selected")
        public final String aiBtnBgColorSelected = "#0FFF4B7B";

        @SerializedName("ai_btn_bg_selected_night")
        public final String aiBtnBgColorSelectedNight = "#14000000";

        @SerializedName("ai_btn_stroke_bg_selected")
        public final String aiBtnStrokeBgSelected = "#00000000";

        @SerializedName("ai_btn_stroke_bg_selected_night")
        public final String aiBtnStrokeBgSelectedNight = "#00000000";

        @SerializedName("ai_btn_stroke_bg")
        public final String aiBtnStrokeBg = "#14000000";

        @SerializedName("ai_btn_stroke_bg_night")
        public final String aiBtnStrokeBgNight = "#00000000";

        public final String getAiBtnBgColorSelected() {
            return this.aiBtnBgColorSelected;
        }

        public final String getAiBtnBgColorSelectedNight() {
            return this.aiBtnBgColorSelectedNight;
        }

        public final String getAiBtnBgColorUnselectedNight() {
            return this.aiBtnBgColorUnselectedNight;
        }

        public final String getAiBtnBgImgSelected() {
            return this.aiBtnBgImgSelected;
        }

        public final String getAiBtnBgImgSelectedNight() {
            return this.aiBtnBgImgSelectedNight;
        }

        public final String getAiBtnBgImgUnselected() {
            return this.aiBtnBgImgUnselected;
        }

        public final String getAiBtnBgImgUnselectedNight() {
            return this.aiBtnBgImgUnselectedNight;
        }

        public final String getAiBtnBgUnselectedColor() {
            return this.aiBtnBgUnselectedColor;
        }

        public final float getAiBtnRadius() {
            return this.aiBtnRadius;
        }

        public final String getAiBtnStrokeBg() {
            return this.aiBtnStrokeBg;
        }

        public final String getAiBtnStrokeBgNight() {
            return this.aiBtnStrokeBgNight;
        }

        public final String getAiBtnStrokeBgSelected() {
            return this.aiBtnStrokeBgSelected;
        }

        public final String getAiBtnStrokeBgSelectedNight() {
            return this.aiBtnStrokeBgSelectedNight;
        }

        public final float getAiBtnStrokeWidth() {
            return this.aiBtnStrokeWidth;
        }

        public final String getAiBtnTextColor() {
            return this.aiBtnTextColor;
        }

        public final String getAiBtnTextColorNight() {
            return this.aiBtnTextColorNight;
        }

        public final String getAiBtnTextColorSelected() {
            return this.aiBtnTextColorSelected;
        }

        public final String getAiBtnTextColorSelectedNight() {
            return this.aiBtnTextColorSelectedNight;
        }

        public final String getAiIconDark() {
            return this.aiIconDark;
        }

        public final String getAiIconLight() {
            return this.aiIconLight;
        }

        public final String getAiIconSelected() {
            return this.aiIconSelected;
        }

        public final String getAiIconSelectedLight() {
            return this.aiIconSelectedLight;
        }

        public final String getAiIconStr() {
            return this.aiIconStr;
        }

        public final int getButtonPos() {
            return this.buttonPos;
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public final boolean getEnablePageHeightAbility() {
            return this.enablePageHeightAbility;
        }

        public final boolean getFixNull() {
            return this.fixNull;
        }

        public final boolean getKeyboardOnlyAi() {
            return this.keyboardOnlyAi;
        }

        public final boolean getKeyboardVosAi() {
            return this.keyboardVosAi;
        }

        public final boolean getLogNull() {
            return this.logNull;
        }

        public final int getMaxLine() {
            return this.maxLine;
        }

        public final boolean getOptInflate() {
            return this.optInflate;
        }

        public final boolean getVosBugLog() {
            return this.vosBugLog;
        }
    }

    public static Config LIZ() {
        return (Config) LIZIZ.getValue();
    }
}
