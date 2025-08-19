package com.ss.android.ugc.aweme.share.command;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CommandPoiGoods implements Serializable {

    @SerializedName("cover")
    public final UrlModel goodsCover;

    @SerializedName("goods_name")
    public final String goodsName;

    @SerializedName("icon")
    public final UrlModel icon;

    @SerializedName("track_params")
    public final PoiTrackerParams trackerParams;

    public final CommandPoiGoods copy(UrlModel urlModel, String str, UrlModel urlModel2, PoiTrackerParams poiTrackerParams) {
        return new CommandPoiGoods(urlModel, str, urlModel2, poiTrackerParams);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommandPoiGoods)) {
            return false;
        }
        CommandPoiGoods commandPoiGoods = (CommandPoiGoods) obj;
        return Intrinsics.areEqual(this.icon, commandPoiGoods.icon) && Intrinsics.areEqual(this.goodsName, commandPoiGoods.goodsName) && Intrinsics.areEqual(this.goodsCover, commandPoiGoods.goodsCover) && Intrinsics.areEqual(this.trackerParams, commandPoiGoods.trackerParams);
    }

    public int hashCode() {
        UrlModel urlModel = this.icon;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.goodsName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        UrlModel urlModel2 = this.goodsCover;
        int iHashCode3 = (iHashCode2 + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        PoiTrackerParams poiTrackerParams = this.trackerParams;
        return iHashCode3 + (poiTrackerParams != null ? poiTrackerParams.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommandPoiGoods(icon=");
        sb.append(this.icon);
        sb.append(", goodsName=");
        sb.append(this.goodsName);
        sb.append(", goodsCover=");
        sb.append(this.goodsCover);
        sb.append(", trackerParams=");
        sb.append(this.trackerParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getGoodsCover() {
        return this.goodsCover;
    }

    public final String getGoodsName() {
        return this.goodsName;
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final PoiTrackerParams getTrackerParams() {
        return this.trackerParams;
    }

    public CommandPoiGoods() {
        this(null, "", null, null);
    }

    public CommandPoiGoods(UrlModel urlModel, String str, UrlModel urlModel2, PoiTrackerParams poiTrackerParams) {
        this.icon = urlModel;
        this.goodsName = str;
        this.goodsCover = urlModel2;
        this.trackerParams = poiTrackerParams;
    }
}
