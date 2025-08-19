package com.ss.android.ugc.aweme.playlet.model;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import com.ss.ugc.aweme.SeriesStructV2;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes19.dex */
public final class PlayletDesktopSeries implements Serializable {

    @SerializedName("aweme_str")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public Aweme aweme;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("item_id")
    public Long itemId;

    @SerializedName("native_series")
    public SeriesStructV2 series;

    @SerializedName("series_type")
    public int seriesType;

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final Long getItemId() {
        return this.itemId;
    }

    public final SeriesStructV2 getSeries() {
        return this.series;
    }

    public final int getSeriesType() {
        return this.seriesType;
    }

    public final boolean isNativeHistoryRecord() {
        if (this.seriesType == PlayletDesktopSeriesType.NATIVE_HISTORY.getValue()) {
            return true;
        }
        return false;
    }

    public final void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public final void setExtra(String str) {
        this.extra = str;
    }

    public final void setItemId(Long l) {
        this.itemId = l;
    }

    public final void setSeries(SeriesStructV2 seriesStructV2) {
        this.series = seriesStructV2;
    }

    public final void setSeriesType(int i) {
        this.seriesType = i;
    }
}
