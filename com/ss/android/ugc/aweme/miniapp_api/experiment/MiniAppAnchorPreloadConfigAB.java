package com.ss.android.ugc.aweme.miniapp_api.experiment;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("miniapp_anchor_preload_config")
/* loaded from: classes45.dex */
public final class MiniAppAnchorPreloadConfigAB {
    public static final MiniAppAnchorPreloadConfigAB INSTANCE = new MiniAppAnchorPreloadConfigAB();

    @Group
    public static final MiniAppAnchorPreloadConfig VALUE = new MiniAppAnchorPreloadConfig(null, null);

    public static final class MiniAppAnchorPreloadConfig {

        @SerializedName("miniapp_comment_anchor_preload_disable_config")
        public List<String> commentAnchorPreloadDisableList;

        @SerializedName("miniapp_feed_anchor_preload_disable_config")
        public List<String> feedAnchorPreloadDisableList;

        public final MiniAppAnchorPreloadConfig copy(List<String> list, List<String> list2) {
            return new MiniAppAnchorPreloadConfig(list, list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MiniAppAnchorPreloadConfig)) {
                return false;
            }
            MiniAppAnchorPreloadConfig miniAppAnchorPreloadConfig = (MiniAppAnchorPreloadConfig) obj;
            return Intrinsics.areEqual(this.feedAnchorPreloadDisableList, miniAppAnchorPreloadConfig.feedAnchorPreloadDisableList) && Intrinsics.areEqual(this.commentAnchorPreloadDisableList, miniAppAnchorPreloadConfig.commentAnchorPreloadDisableList);
        }

        public int hashCode() {
            List<String> list = this.feedAnchorPreloadDisableList;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            List<String> list2 = this.commentAnchorPreloadDisableList;
            return iHashCode + (list2 != null ? list2.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MiniAppAnchorPreloadConfig(feedAnchorPreloadDisableList=");
            sb.append(this.feedAnchorPreloadDisableList);
            sb.append(", commentAnchorPreloadDisableList=");
            sb.append(this.commentAnchorPreloadDisableList);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final List<String> getCommentAnchorPreloadDisableList() {
            return this.commentAnchorPreloadDisableList;
        }

        public final List<String> getFeedAnchorPreloadDisableList() {
            return this.feedAnchorPreloadDisableList;
        }

        public MiniAppAnchorPreloadConfig() {
            this(null, null);
        }

        public final void setCommentAnchorPreloadDisableList(List<String> list) {
            this.commentAnchorPreloadDisableList = list;
        }

        public final void setFeedAnchorPreloadDisableList(List<String> list) {
            this.feedAnchorPreloadDisableList = list;
        }

        public MiniAppAnchorPreloadConfig(List<String> list, List<String> list2) {
            this.feedAnchorPreloadDisableList = list;
            this.commentAnchorPreloadDisableList = list2;
        }
    }

    public final MiniAppAnchorPreloadConfig getVALUE() {
        return VALUE;
    }

    public final boolean getCommentAnchorPreloadDisable(String launchFrom) {
        Intrinsics.checkNotNullParameter(launchFrom, "launchFrom");
        SettingsManager settingsManager = SettingsManager.getInstance();
        MiniAppAnchorPreloadConfig miniAppAnchorPreloadConfig = VALUE;
        MiniAppAnchorPreloadConfig miniAppAnchorPreloadConfig2 = (MiniAppAnchorPreloadConfig) settingsManager.getValueSafely("miniapp_anchor_preload_config", MiniAppAnchorPreloadConfig.class, miniAppAnchorPreloadConfig);
        if (miniAppAnchorPreloadConfig2 != null) {
            miniAppAnchorPreloadConfig = miniAppAnchorPreloadConfig2;
        }
        List<String> commentAnchorPreloadDisableList = miniAppAnchorPreloadConfig.getCommentAnchorPreloadDisableList();
        if (commentAnchorPreloadDisableList != null) {
            Iterator<T> it = commentAnchorPreloadDisableList.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next(), launchFrom)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final boolean getFeedAnchorPreloadDisable(String launchFrom) {
        Intrinsics.checkNotNullParameter(launchFrom, "launchFrom");
        SettingsManager settingsManager = SettingsManager.getInstance();
        MiniAppAnchorPreloadConfig miniAppAnchorPreloadConfig = VALUE;
        MiniAppAnchorPreloadConfig miniAppAnchorPreloadConfig2 = (MiniAppAnchorPreloadConfig) settingsManager.getValueSafely("miniapp_anchor_preload_config", MiniAppAnchorPreloadConfig.class, miniAppAnchorPreloadConfig);
        if (miniAppAnchorPreloadConfig2 != null) {
            miniAppAnchorPreloadConfig = miniAppAnchorPreloadConfig2;
        }
        List<String> feedAnchorPreloadDisableList = miniAppAnchorPreloadConfig.getFeedAnchorPreloadDisableList();
        if (feedAnchorPreloadDisableList != null) {
            Iterator<T> it = feedAnchorPreloadDisableList.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next(), launchFrom)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
}
