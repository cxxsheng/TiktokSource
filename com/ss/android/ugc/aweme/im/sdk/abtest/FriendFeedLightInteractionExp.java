package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@ABKey("AWEIMDiggFeedGuideToIM")
/* loaded from: classes18.dex */
public final class FriendFeedLightInteractionExp {

    @Group(isDefault = true, value = "默认配置")
    public static final Config LIZ = new Config();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(496));

    public static final class Config {

        @SerializedName("im_digg_feed_guide_style")
        public final int style = 3;

        @SerializedName("im_digg_feed_guide_enable_scene")
        public final List<String> enableScene = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot", "homepage_familiar"});

        @SerializedName("im_digg_feed_guide_condition")
        public final int condition = 1;

        @SerializedName("im_digg_feed_guide_exit_show_count")
        public final int exitShowCount = 100;

        @SerializedName("im_digg_feed_guide_exit_hours")
        public final double exitHours = 0.1d;

        public final int getCondition() {
            return this.condition;
        }

        public final List<String> getEnableScene() {
            return this.enableScene;
        }

        public final double getExitHours() {
            return this.exitHours;
        }

        public final int getExitShowCount() {
            return this.exitShowCount;
        }

        public final int getStyle() {
            return this.style;
        }
    }

    public static Config LIZ() {
        return (Config) LIZIZ.getValue();
    }

    public static boolean LIZIZ(String str) {
        if (str == null || LIZ().getStyle() == 0) {
            return false;
        }
        return LIZ().getEnableScene().contains(str);
    }
}
