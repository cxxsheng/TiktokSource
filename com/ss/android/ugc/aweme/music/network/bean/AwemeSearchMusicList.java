package com.ss.android.ugc.aweme.music.network.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes44.dex */
public class AwemeSearchMusicList extends BaseResponse {

    @SerializedName("music")
    public List<Music> a;

    @SerializedName("music_info_list")
    public List<SearchMusic> b;

    @SerializedName("cursor")
    public int c;

    @SerializedName("has_more")
    public int d;

    @SerializedName("log_pb")
    public LogPbBean e;

    @SerializedName("query_correct_info")
    public MusicSearchCorrectInfo f;

    @SerializedName("global_doodle_config")
    public GlobalDoodleConfig g;

    public static class GlobalDoodleConfig implements Serializable {

        @SerializedName("feedback_entrance_subtitle")
        public String feedbackEntranceSubtitle;

        @SerializedName("feedback_entrance_title")
        public String feedbackEntranceTitle;

        @SerializedName("keyword")
        public String requestKeyword;

        @SerializedName("show_feedback_entrance")
        public boolean showFeedbackEntrance;

        public String getFeedbackEntranceSubtitle() {
            return this.feedbackEntranceSubtitle;
        }

        public String getFeedbackEntranceTitle() {
            return this.feedbackEntranceTitle;
        }

        public String getRequestKeyword() {
            return this.requestKeyword;
        }

        public boolean isShowFeedbackEntrance() {
            return this.showFeedbackEntrance;
        }

        public void setFeedbackEntranceSubtitle(String str) {
            this.feedbackEntranceSubtitle = str;
        }

        public void setFeedbackEntranceTitle(String str) {
            this.feedbackEntranceTitle = str;
        }

        public void setRequestKeyword(String str) {
            this.requestKeyword = str;
        }

        public void setShowFeedbackEntrance(boolean z) {
            this.showFeedbackEntrance = z;
        }
    }

    public static class MusicSearchCorrectInfo extends MusicModel {
        public static final long serialVersionUID = 1;

        @SerializedName("corrected_query")
        public String correctedKeyword;

        @SerializedName("correct_level")
        public int correctedLevel;

        public int getCorrectedLevel() {
            return this.correctedLevel;
        }

        public String getCorrectedKeyword() {
            String str = this.correctedKeyword;
            if (str == null) {
                return "";
            }
            return str;
        }

        public void setCorrectedKeyword(String str) {
            this.correctedKeyword = str;
        }

        public void setCorrectedLevel(int i) {
            this.correctedLevel = i;
        }
    }

    public final List<SearchMusic> LJJLIIIJLJLI() {
        return this.b;
    }

    public final int getCursor() {
        return this.c;
    }

    public final int getHasMore() {
        return this.d;
    }

    public final LogPbBean getLogPb() {
        return this.e;
    }

    public final boolean isHasMore() {
        if (this.d == 1) {
            return true;
        }
        return false;
    }
}
