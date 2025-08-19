package com.bytedance.android.shopping.anchorv4.voavhs.offerrecord;

import com.bytedance.android.shopping.anchorv4.dto.components.LongContentLabelComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4OfferRecordsDisplay implements Serializable {

    @SerializedName("records")
    public final List<AnchorV4OfferRecordItemVO> records;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final LongContentLabelComponent title;

    public final AnchorV4OfferRecordsDisplay copy(LongContentLabelComponent longContentLabelComponent, List<AnchorV4OfferRecordItemVO> list) {
        return new AnchorV4OfferRecordsDisplay(longContentLabelComponent, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4OfferRecordsDisplay)) {
            return false;
        }
        AnchorV4OfferRecordsDisplay anchorV4OfferRecordsDisplay = (AnchorV4OfferRecordsDisplay) obj;
        return Intrinsics.areEqual(this.title, anchorV4OfferRecordsDisplay.title) && Intrinsics.areEqual(this.records, anchorV4OfferRecordsDisplay.records);
    }

    public int hashCode() {
        LongContentLabelComponent longContentLabelComponent = this.title;
        int iHashCode = (longContentLabelComponent == null ? 0 : longContentLabelComponent.hashCode()) * 31;
        List<AnchorV4OfferRecordItemVO> list = this.records;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4OfferRecordsDisplay(title=");
        sb.append(this.title);
        sb.append(", records=");
        sb.append(this.records);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<AnchorV4OfferRecordItemVO> getRecords() {
        return this.records;
    }

    public final LongContentLabelComponent getTitle() {
        return this.title;
    }

    public AnchorV4OfferRecordsDisplay() {
        this(null, null);
    }

    public AnchorV4OfferRecordsDisplay(LongContentLabelComponent longContentLabelComponent, List<AnchorV4OfferRecordItemVO> list) {
        this.title = longContentLabelComponent;
        this.records = list;
    }
}
