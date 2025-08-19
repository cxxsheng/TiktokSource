package com.ss.android.ugc.aweme.playlet.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.io.Serializable;

/* loaded from: classes13.dex */
public class PlayletCinemaCardFeedStruct implements Serializable {

    @SerializedName("aweme_id")
    public String aId;

    @SerializedName("aweme")
    public Aweme aweme;

    @SerializedName("card_scene")
    public int cardScene;

    @SerializedName("from_group_id")
    public String fromGroupId;

    @SerializedName("mix")
    public MixStruct mixInfo;

    @SerializedName("series")
    public SeriesStructV2 seriesInfo;
    public Boolean isRecentlyWatching = Boolean.FALSE;
    public float forceResumePlayVideoProgress = -1.0f;
}
