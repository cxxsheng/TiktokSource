package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes37.dex */
public final class RecommendAIDoubleInfo implements Serializable {

    @SerializedName("bots")
    public final List<AIDoubleBotInfo> botLists;

    @SerializedName("has_next")
    public final Boolean hasNext;

    @SerializedName("next_cursor")
    public final String nextCursor;

    public final List<AIDoubleBotInfo> getBotLists() {
        return this.botLists;
    }

    public final Boolean getHasNext() {
        return this.hasNext;
    }

    public final String getNextCursor() {
        return this.nextCursor;
    }
}
