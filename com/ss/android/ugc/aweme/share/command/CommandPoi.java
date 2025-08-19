package com.ss.android.ugc.aweme.share.command;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CommandPoi implements Serializable {

    @SerializedName("icon")
    public final UrlModel icon;

    @SerializedName("cover")
    public final UrlModel poiCover;

    @SerializedName("poi_name")
    public final String poiName;

    @SerializedName("track_params")
    public final PoiTrackerParams trackerParams;

    public final CommandPoi copy(String str, UrlModel urlModel, UrlModel urlModel2, PoiTrackerParams poiTrackerParams) {
        return new CommandPoi(str, urlModel, urlModel2, poiTrackerParams);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommandPoi)) {
            return false;
        }
        CommandPoi commandPoi = (CommandPoi) obj;
        return Intrinsics.areEqual(this.poiName, commandPoi.poiName) && Intrinsics.areEqual(this.icon, commandPoi.icon) && Intrinsics.areEqual(this.poiCover, commandPoi.poiCover) && Intrinsics.areEqual(this.trackerParams, commandPoi.trackerParams);
    }

    public int hashCode() {
        String str = this.poiName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UrlModel urlModel = this.icon;
        int iHashCode2 = (iHashCode + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        UrlModel urlModel2 = this.poiCover;
        int iHashCode3 = (iHashCode2 + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        PoiTrackerParams poiTrackerParams = this.trackerParams;
        return iHashCode3 + (poiTrackerParams != null ? poiTrackerParams.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommandPoi(poiName=");
        sb.append(this.poiName);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", poiCover=");
        sb.append(this.poiCover);
        sb.append(", trackerParams=");
        sb.append(this.trackerParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final UrlModel getPoiCover() {
        return this.poiCover;
    }

    public final String getPoiName() {
        return this.poiName;
    }

    public final PoiTrackerParams getTrackerParams() {
        return this.trackerParams;
    }

    public CommandPoi() {
        this("", null, null, null);
    }

    public CommandPoi(String str, UrlModel urlModel, UrlModel urlModel2, PoiTrackerParams poiTrackerParams) {
        this.poiName = str;
        this.icon = urlModel;
        this.poiCover = urlModel2;
        this.trackerParams = poiTrackerParams;
    }
}
