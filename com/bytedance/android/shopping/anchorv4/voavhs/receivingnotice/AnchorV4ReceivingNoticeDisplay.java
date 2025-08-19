package com.bytedance.android.shopping.anchorv4.voavhs.receivingnotice;

import com.bytedance.android.shopping.anchorv4.dto.components.LongContentLabelComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4ReceivingNoticeDisplay implements Serializable {

    @SerializedName("tabs")
    public final List<AnchorV4Tab> tabs;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final LongContentLabelComponent title;

    public final AnchorV4ReceivingNoticeDisplay copy(LongContentLabelComponent longContentLabelComponent, List<AnchorV4Tab> list) {
        return new AnchorV4ReceivingNoticeDisplay(longContentLabelComponent, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4ReceivingNoticeDisplay)) {
            return false;
        }
        AnchorV4ReceivingNoticeDisplay anchorV4ReceivingNoticeDisplay = (AnchorV4ReceivingNoticeDisplay) obj;
        return Intrinsics.areEqual(this.title, anchorV4ReceivingNoticeDisplay.title) && Intrinsics.areEqual(this.tabs, anchorV4ReceivingNoticeDisplay.tabs);
    }

    public int hashCode() {
        LongContentLabelComponent longContentLabelComponent = this.title;
        int iHashCode = (longContentLabelComponent == null ? 0 : longContentLabelComponent.hashCode()) * 31;
        List<AnchorV4Tab> list = this.tabs;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4ReceivingNoticeDisplay(title=");
        sb.append(this.title);
        sb.append(", tabs=");
        sb.append(this.tabs);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<AnchorV4Tab> getTabs() {
        return this.tabs;
    }

    public final LongContentLabelComponent getTitle() {
        return this.title;
    }

    public AnchorV4ReceivingNoticeDisplay() {
        this(null, null);
    }

    public AnchorV4ReceivingNoticeDisplay(LongContentLabelComponent longContentLabelComponent, List<AnchorV4Tab> list) {
        this.title = longContentLabelComponent;
        this.tabs = list;
    }
}
