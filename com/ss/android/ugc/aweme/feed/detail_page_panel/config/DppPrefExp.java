package com.ss.android.ugc.aweme.feed.detail_page_panel.config;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("dpp_pref_optimize_config")
/* loaded from: classes20.dex */
public final class DppPrefExp {

    @Group(isDefault = true, value = "线上")
    public static final Config LIZ = new Config();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(305));

    public static final class Config {

        @SerializedName("allow_event_type")
        public List<String> allowEventTypes = CollectionsKt__CollectionsJVMKt.listOf("homepage_hot");

        @SerializedName("enable")
        public final Integer enable;

        @SerializedName("enable_anim_delay")
        public final Integer enableAnimDelay;

        @SerializedName("enable_nest_scroll_opt")
        public final Integer enableNestScrollOpt;

        @SerializedName("enable_preload_holder")
        public final Integer enablePreloadHolder;

        @SerializedName("enable_touch_nita")
        public final Integer enableTouchPreload;

        public final List<String> getAllowEventTypes() {
            return this.allowEventTypes;
        }

        public final Integer getEnable() {
            return this.enable;
        }

        public final Integer getEnableAnimDelay() {
            return this.enableAnimDelay;
        }

        public final Integer getEnableNestScrollOpt() {
            return this.enableNestScrollOpt;
        }

        public final Integer getEnablePreloadHolder() {
            return this.enablePreloadHolder;
        }

        public final Integer getEnableTouchPreload() {
            return this.enableTouchPreload;
        }

        public final void setAllowEventTypes(List<String> list) {
            this.allowEventTypes = list;
        }
    }

    public static boolean LIZ() {
        Integer enable = ((Config) LIZIZ.getValue()).getEnable();
        if (enable != null && enable.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        Integer enableAnimDelay;
        if (LIZ() && (enableAnimDelay = ((Config) LIZIZ.getValue()).getEnableAnimDelay()) != null && enableAnimDelay.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        Integer enableTouchPreload;
        if (LIZ() && (enableTouchPreload = ((Config) LIZIZ.getValue()).getEnableTouchPreload()) != null && enableTouchPreload.intValue() == 1) {
            return true;
        }
        return false;
    }
}
