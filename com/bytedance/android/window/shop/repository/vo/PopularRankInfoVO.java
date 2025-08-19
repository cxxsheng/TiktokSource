package com.bytedance.android.window.shop.repository.vo;

import X.C610330Nq0;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class PopularRankInfoVO implements Serializable {
    public static final C610330Nq0 Companion = new Object() { // from class: X.0Nq0
    };
    public Integer rankId;
    public String rankSchema;
    public String rankText;
    public Integer trackId;

    public final Integer getRankId() {
        return this.rankId;
    }

    public final String getRankSchema() {
        return this.rankSchema;
    }

    public final String getRankText() {
        return this.rankText;
    }

    public final Integer getTrackId() {
        return this.trackId;
    }

    public final void setRankId(Integer num) {
        this.rankId = num;
    }

    public final void setRankSchema(String str) {
        this.rankSchema = str;
    }

    public final void setRankText(String str) {
        this.rankText = str;
    }

    public final void setTrackId(Integer num) {
        this.trackId = num;
    }
}
