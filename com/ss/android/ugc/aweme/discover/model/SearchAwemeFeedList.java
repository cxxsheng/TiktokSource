package com.ss.android.ugc.aweme.discover.model;

import X.InterfaceC1183860gnt;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes15.dex */
public class SearchAwemeFeedList extends SearchApiResult implements InterfaceC1183860gnt {

    @SerializedName("data")
    public List<SearchAwemeFeed> awemeFeeds;

    @SerializedName("aweme_list")
    public List<Aweme> awemeList;

    @SerializedName("backtrace")
    public String backtrace;

    @SerializedName("challenge_list")
    public List<SearchChallenge> challengeList;

    @SerializedName("cursor")
    public int cursor;

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("has_top_user")
    public boolean hasTopUser;

    @SerializedName("modules")
    public List<String> modulesList;

    @SerializedName("music_list")
    public List<Music> musicLists;

    @SerializedName("poi_info_list")
    public List<SearchPoi> poiList;

    @SerializedName("user_list")
    public List<SearchUser> users;

    public final int getCursor() {
        return this.cursor;
    }

    @Override // X.InterfaceC1183860gnt
    public final boolean hasMore() {
        return this.hasMore;
    }

    @Override // X.InterfaceC1183860gnt
    public final int getListCount() {
        List<Aweme> list = this.awemeList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final List<Aweme> getAwemeList() {
        if (this.awemeList == null && this.awemeFeeds != null) {
            this.awemeList = new LinkedList();
            for (SearchAwemeFeed searchAwemeFeed : this.awemeFeeds) {
                if (searchAwemeFeed.getAweme() != null) {
                    this.awemeList.add(searchAwemeFeed.getAweme());
                }
            }
        }
        return this.awemeList;
    }

    public final void setAwemeList(List<Aweme> list) {
        this.awemeList = list;
    }

    public final void setCursor(int i) {
        this.cursor = i;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }
}
