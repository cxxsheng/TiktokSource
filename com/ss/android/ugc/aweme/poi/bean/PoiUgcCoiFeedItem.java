package com.ss.android.ugc.aweme.poi.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.poi.coi.model.RelationPoiCommonItem;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiUgcCoiFeedItem implements Serializable {
    public final String coiDividerDesc;
    public final RelationPoiCommonItem coiFeedItem;
    public final PoiUgcFeedItem ugcFeedItem;

    public final PoiUgcCoiFeedItem copy(PoiUgcFeedItem poiUgcFeedItem, RelationPoiCommonItem relationPoiCommonItem, String str) {
        return new PoiUgcCoiFeedItem(poiUgcFeedItem, relationPoiCommonItem, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiUgcCoiFeedItem)) {
            return false;
        }
        PoiUgcCoiFeedItem poiUgcCoiFeedItem = (PoiUgcCoiFeedItem) obj;
        return Intrinsics.areEqual(this.ugcFeedItem, poiUgcCoiFeedItem.ugcFeedItem) && Intrinsics.areEqual(this.coiFeedItem, poiUgcCoiFeedItem.coiFeedItem) && Intrinsics.areEqual(this.coiDividerDesc, poiUgcCoiFeedItem.coiDividerDesc);
    }

    public int hashCode() {
        PoiUgcFeedItem poiUgcFeedItem = this.ugcFeedItem;
        int iHashCode = (poiUgcFeedItem == null ? 0 : poiUgcFeedItem.hashCode()) * 31;
        RelationPoiCommonItem relationPoiCommonItem = this.coiFeedItem;
        int iHashCode2 = (iHashCode + (relationPoiCommonItem == null ? 0 : relationPoiCommonItem.hashCode())) * 31;
        String str = this.coiDividerDesc;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiUgcCoiFeedItem(ugcFeedItem=");
        sb.append(this.ugcFeedItem);
        sb.append(", coiFeedItem=");
        sb.append(this.coiFeedItem);
        sb.append(", coiDividerDesc=");
        sb.append(this.coiDividerDesc);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCoiDividerDesc() {
        return this.coiDividerDesc;
    }

    public final RelationPoiCommonItem getCoiFeedItem() {
        return this.coiFeedItem;
    }

    public final PoiUgcFeedItem getUgcFeedItem() {
        return this.ugcFeedItem;
    }

    public PoiUgcCoiFeedItem() {
        this(null, null, null);
    }

    public PoiUgcCoiFeedItem(PoiUgcFeedItem poiUgcFeedItem, RelationPoiCommonItem relationPoiCommonItem, String str) {
        this.ugcFeedItem = poiUgcFeedItem;
        this.coiFeedItem = relationPoiCommonItem;
        this.coiDividerDesc = str;
    }
}
