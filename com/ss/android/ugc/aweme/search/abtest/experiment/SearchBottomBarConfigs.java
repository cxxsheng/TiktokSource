package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@SettingsKey("search_bottom_bar_config")
/* loaded from: classes15.dex */
public final class SearchBottomBarConfigs {

    @Group(isDefault = true, value = "默认空")
    public static final BottomBarConfig LIZ = new BottomBarConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(415));

    public static final class BottomBarConfig implements Serializable {

        @SerializedName("config_list")
        public List<Config> configList;

        public static final class Config implements Serializable {

            @SerializedName("background_color")
            public final String backgroundColor;

            @SerializedName("border_color")
            public final String borderColor;

            @SerializedName("config_name")
            public String configName;

            @SerializedName("header_text_color")
            public final String headerTextColor;

            @SerializedName("night_background_color")
            public final String nightBackgroundColor;

            @SerializedName("night_border_color")
            public final String nightBorderColor;

            @SerializedName("night_header_text_color")
            public final String nightHeaderTextColor;

            @SerializedName("night_tail_text_color")
            public final String nightTailTextColor;

            @SerializedName("tail_text_color")
            public final String tailTextColor;

            public final String getBackgroundColor() {
                return this.backgroundColor;
            }

            public final String getBorderColor() {
                return this.borderColor;
            }

            public final String getConfigName() {
                return this.configName;
            }

            public final String getHeaderTextColor() {
                return this.headerTextColor;
            }

            public final String getNightBackgroundColor() {
                return this.nightBackgroundColor;
            }

            public final String getNightBorderColor() {
                return this.nightBorderColor;
            }

            public final String getNightHeaderTextColor() {
                return this.nightHeaderTextColor;
            }

            public final String getNightTailTextColor() {
                return this.nightTailTextColor;
            }

            public final String getTailTextColor() {
                return this.tailTextColor;
            }

            public final void setConfigName(String str) {
                this.configName = str;
            }
        }

        public final List<Config> getConfigList() {
            return this.configList;
        }

        public final void setConfigList(List<Config> list) {
            this.configList = list;
        }
    }
}
