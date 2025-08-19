package com.bytedance.android.livesdkapi.feed.tabviewmodel;

import X.C274900AjF;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;

/* loaded from: classes52.dex */
public final class LiveInnerMultiTabConfig {
    public static final Companion LJIIIIZZ = new Companion();
    public static final LiveInnerMultiTabConfig LJIIIZ = new LiveInnerMultiTabConfig();
    public static final List<String> LJIIJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot_live_cell", "homepage_hot_video_head", "homepage_follow_live_cell", "homepage_follow_video_head"});
    public static final List<String> LJIIJJI = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot_live_cell", "homepage_hot_video_head"});
    public static final List<String> LJIIL = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_follow_live_cell", "homepage_follow_video_head"});
    public static final List<Integer> LJIILIIL = CollectionsKt__CollectionsJVMKt.listOf(2);

    @SerializedName("use_multi_tab")
    public int LIZ;

    @SerializedName("multi_tab_support_entrance")
    public List<String> LIZIZ;

    @SerializedName("multi_tab_need_replace_recommend_feed")
    public List<String> LIZJ;

    @SerializedName("multi_tab_need_replace_follow_feed")
    public List<String> LIZLLL;

    @SerializedName("multi_tab_trigger_method")
    public int LJ;

    @SerializedName("multi_tab_clean_screen_method")
    public int LJFF;

    @SerializedName("multi_tab_support_preload")
    public int LJI;

    @SerializedName("replace_rec_draw_tab_list")
    public List<Integer> LJII;

    public final List<String> LIZ() {
        return this.LIZLLL;
    }

    public final List<Integer> LIZIZ() {
        return this.LJII;
    }

    public final List<String> LIZJ() {
        return this.LIZJ;
    }

    public final List<String> LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LJI;
    }

    public final int LJFF() {
        return this.LJFF;
    }

    public final int LJI() {
        return this.LJ;
    }

    public final int LJII() {
        return this.LIZ;
    }

    public static final class Companion {
        @JvmStatic
        public static int LIZ() {
            return LIZIZ().LJFF();
        }

        @JvmStatic
        public static boolean LIZJ() {
            if (LIZIZ().LJI() != 1) {
                return true;
            }
            return false;
        }

        public static LiveInnerMultiTabConfig LIZIZ() {
            LiveInnerMultiTabConfig liveInnerMultiTabConfig;
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService == null || (liveInnerMultiTabConfig = (LiveInnerMultiTabConfig) liveService.getLiveSettingValue("live_inner_multitab_config", LiveInnerMultiTabConfig.LJIIIZ)) == null) {
                return LiveInnerMultiTabConfig.LJIIIZ;
            }
            return liveInnerMultiTabConfig;
        }

        @JvmStatic
        public final boolean isSupportMultiTab(String str, String str2) {
            LiveInnerMultiTabConfig liveInnerMultiTabConfigLIZIZ = LIZIZ();
            if (liveInnerMultiTabConfigLIZIZ.LJII() == 0) {
                return false;
            }
            List<String> listLIZLLL = liveInnerMultiTabConfigLIZIZ.LIZLLL();
            if (listLIZLLL == null) {
                listLIZLLL = LiveInnerMultiTabConfig.LJIIJ;
            }
            return C274900AjF.LIZIZ(str, str2, listLIZLLL);
        }
    }
}
