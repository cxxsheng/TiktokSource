package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes15.dex */
public class SearchRecommendLiveList {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Extra extra;

    @SerializedName("data")
    public List<SearchRecommendLive> lives;

    public static class Extra {

        @SerializedName("has_more")
        public boolean hasMore;

        @SerializedName("log_pb")
        public LogPbBean logPb;

        @SerializedName("max_time")
        public long maxTime;
    }

    public final SearchLiveList LIZ() {
        long id;
        Object objValueOf;
        SearchLiveList searchLiveList = new SearchLiveList();
        Extra extra = this.extra;
        searchLiveList.cursor = extra.maxTime;
        searchLiveList.hasMore = extra.hasMore;
        searchLiveList.setLogPb(extra.logPb);
        ArrayList arrayList = new ArrayList();
        List<SearchRecommendLive> list = this.lives;
        if (list != null) {
            for (SearchRecommendLive searchRecommendLive : list) {
                if (searchRecommendLive.type == 1) {
                    SearchLiveStruct searchLiveStruct = new SearchLiveStruct();
                    searchLiveStruct.type = searchRecommendLive.type;
                    searchLiveStruct.rid = searchRecommendLive.rid;
                    searchLiveStruct.setDataSource(1);
                    Aweme aweme = new Aweme();
                    Room room = searchRecommendLive.liveRoomStruct;
                    if (room == null) {
                        id = 0;
                    } else {
                        id = room.getId();
                    }
                    aweme.setAid(Long.toString(id));
                    aweme.setAwemeType(101);
                    aweme.setLiveRoom(searchRecommendLive.liveRoomStruct);
                    Room room2 = searchRecommendLive.liveRoomStruct;
                    if (room2 == null) {
                        objValueOf = "";
                    } else {
                        objValueOf = Long.valueOf(room2.mGroupId);
                    }
                    aweme.setGroupId(String.valueOf(objValueOf));
                    searchLiveStruct.liveAweme = aweme;
                    searchLiveStruct.resultSource = "live_recommend";
                    searchLiveStruct.setLogPbBean(this.extra.logPb);
                    arrayList.add(searchLiveStruct);
                }
            }
        }
        searchLiveList.liveList = arrayList;
        return searchLiveList;
    }
}
