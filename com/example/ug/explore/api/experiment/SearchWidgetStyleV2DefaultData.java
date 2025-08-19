package com.example.ug.explore.api.experiment;

import android.os.Build;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class SearchWidgetStyleV2DefaultData implements Serializable {

    @SerializedName("smart_entrance")
    public final SmartEntrance smartEntrance = new SmartEntrance();

    @SerializedName("tool_entrance")
    public final ToolEntrance toolEntrance = new ToolEntrance();

    public static final class SmartEntrance implements Serializable {

        @SerializedName("left_smart_data")
        public String leftSmartData = "{\"name\":\"weather\",\"widget_shown_icon\":\"https://lf3-static.bytednsdoc.com/obj/eden-cn/zkyvd_azlnnbz/ljhwZthlaukjlkulzlp/widget/weather.png\",\"widget_shown_title\":\"天气查询\",\"widget_shown_desc\":\"搜索实况信息\",\"landing_page_params\":{\"authority\":\"search\",\"query\":\"天气\"},\"bind_alasrc\":\"moji_weather\"}";

        @SerializedName("right_smart_data")
        public String rightSmartData = "{\"name\":\"short_tv_series\",\"widget_shown_icon\":\"https://lf3-static.bytednsdoc.com/obj/eden-cn/zkyvd_azlnnbz/ljhwZthlaukjlkulzlp/widget/tv_series.png\",\"widget_shown_title\":\"热播短剧\",\"widget_shown_desc\":\"搜短剧追更新\",\"landing_page_params\":{\"authority\":\"search\",\"query\":\"短剧\"},\"bind_alasrc\":\"douyin_playlet_aggr\"}";

        public final String getLeftSmartData() {
            return this.leftSmartData;
        }

        public final String getRightSmartData() {
            return this.rightSmartData;
        }

        public String toString() {
            String json = GsonProtectorUtils.toJson(new GsonBuilder().create(), this);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            return json;
        }

        public final void setLeftSmartData(String str) {
            this.leftSmartData = str;
        }

        public final void setRightSmartData(String str) {
            this.rightSmartData = str;
        }
    }

    public static final class ToolEntrance implements Serializable {

        @SerializedName("left_tool_data")
        public final String leftToolData = "{\"name\":\"photo_search\",\"widget_shown_icon\":\"https://lf3-static.bytednsdoc.com/obj/eden-cn/zkyvd_azlnnbz/ljhwZthlaukjlkulzlp/widget/photo_search.png\",\"widget_shown_title\":\"拍照搜索\",\"landing_page_params\":{\"authority\":\"scan\"}}";

        @SerializedName("mid_tool_data")
        public final String midToolData;

        @SerializedName("right_tool_data")
        public final String rightToolData;

        public final String getLeftToolData() {
            return this.leftToolData;
        }

        public final String getMidToolData() {
            return this.midToolData;
        }

        public final String getRightToolData() {
            return this.rightToolData;
        }

        public ToolEntrance() {
            String str;
            String str2;
            int i = Build.VERSION.SDK_INT;
            if (i >= 28) {
                str = "{\"name\":\"voice_search\",\"widget_shown_icon\":\"https://lf3-static.bytednsdoc.com/obj/eden-cn/zkyvd_azlnnbz/ljhwZthlaukjlkulzlp/widget/widget_transfer_voice_search.png\",\"widget_shown_title\":\"语音搜索\",\"widget_shown_desc\":\"智能识别语音，便捷搜索\",\"landing_page_params\":{\"authority\":\"voice_search\"}}";
            } else {
                str = "{\"name\":\"translation\",\"widget_shown_icon\":\"https://lf3-static.bytednsdoc.com/obj/eden-cn/zkyvd_azlnnbz/ljhwZthlaukjlkulzlp/widget/translation.png\",\"widget_shown_title\":\"词典翻译\",\"landing_page_params\":{\"authority\":\"search\",\"query\":\"翻译\"},\"bind_alasrc\":\"translate\"}";
            }
            this.midToolData = str;
            if (i >= 28) {
                str2 = "{\"name\":\"ai_search\",\"widget_shown_icon\":\"https://lf3-static.bytednsdoc.com/obj/eden-cn/zkyvd_azlnnbz/ljhwZthlaukjlkulzlp/widget/ai_search.png\",\"widget_shown_title\":\"AI搜索\",\"widget_shown_desc\":\"AI智能对话，极致搜索体验\",\"landing_page_params\":{\"authority\":\"aigc\"}}";
            } else {
                str2 = "{\"name\":\"message\",\"widget_shown_icon\":\"https://lf3-static.bytednsdoc.com/obj/eden-cn/zkyvd_azlnnbz/ljhwZthlaukjlkulzlp/widget/message_detail_tips.png\",\"widget_shown_title\":\"消息\",\"landing_page_params\":{\"authority\":\"notification\"}}";
            }
            this.rightToolData = str2;
        }

        public String toString() {
            String json = GsonProtectorUtils.toJson(new GsonBuilder().create(), this);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            return json;
        }
    }

    public final SmartEntrance getSmartEntrance() {
        return this.smartEntrance;
    }

    public final ToolEntrance getToolEntrance() {
        return this.toolEntrance;
    }

    public String toString() {
        String json = GsonProtectorUtils.toJson(new GsonBuilder().create(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }
}
