package com.ss.android.ugc.aweme.compliance.business.recommend;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes40.dex */
public final class PersonalRecommendConfig {

    @SerializedName("need_recommend_title")
    public final String title = "了解个性化内容推荐";

    @SerializedName("url")
    public final String url = "https://api.amemv.com/falcon/douyin/personal_recommend/index.html?hide_nav_bar=1";

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }
}
