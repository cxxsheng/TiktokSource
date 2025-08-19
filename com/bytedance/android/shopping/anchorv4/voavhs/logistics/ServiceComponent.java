package com.bytedance.android.shopping.anchorv4.voavhs.logistics;

import com.bytedance.android.shopping.anchorv4.dto.base.ShowEvent;
import com.bytedance.android.shopping.anchorv4.dto.components.LongContentLabelComponent;
import com.bytedance.android.shopping.anchorv4.dto.components.TagsScrollBoxComponent;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ServiceComponent implements Serializable {

    @SerializedName("additional_info")
    public final LogisticsAdditionalInfo additionalInfo;

    @SerializedName("detail_content")
    public final List<LongContentLabelComponent> detailContent;

    @SerializedName("header")
    public final TextWithOneIconElement header;

    @SerializedName("process_item")
    public final TagsScrollBoxComponent processItems;

    @SerializedName("service_type")
    public final int serviceType;

    @SerializedName("show_event")
    public final List<ShowEvent> showEvent;

    @SerializedName("space")
    public final int space;

    @SerializedName("suffix")
    public final TextWithOneIconElement suffix;

    public final ServiceComponent copy(TextWithOneIconElement textWithOneIconElement, List<LongContentLabelComponent> list, LogisticsAdditionalInfo logisticsAdditionalInfo, TagsScrollBoxComponent tagsScrollBoxComponent, TextWithOneIconElement textWithOneIconElement2, int i, List<ShowEvent> list2, int i2) {
        return new ServiceComponent(textWithOneIconElement, list, logisticsAdditionalInfo, tagsScrollBoxComponent, textWithOneIconElement2, i, list2, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServiceComponent)) {
            return false;
        }
        ServiceComponent serviceComponent = (ServiceComponent) obj;
        return Intrinsics.areEqual(this.header, serviceComponent.header) && Intrinsics.areEqual(this.detailContent, serviceComponent.detailContent) && Intrinsics.areEqual(this.additionalInfo, serviceComponent.additionalInfo) && Intrinsics.areEqual(this.processItems, serviceComponent.processItems) && Intrinsics.areEqual(this.suffix, serviceComponent.suffix) && this.space == serviceComponent.space && Intrinsics.areEqual(this.showEvent, serviceComponent.showEvent) && this.serviceType == serviceComponent.serviceType;
    }

    public int hashCode() {
        TextWithOneIconElement textWithOneIconElement = this.header;
        int iHashCode = (textWithOneIconElement == null ? 0 : textWithOneIconElement.hashCode()) * 31;
        List<LongContentLabelComponent> list = this.detailContent;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        LogisticsAdditionalInfo logisticsAdditionalInfo = this.additionalInfo;
        int iHashCode3 = (iHashCode2 + (logisticsAdditionalInfo == null ? 0 : logisticsAdditionalInfo.hashCode())) * 31;
        TagsScrollBoxComponent tagsScrollBoxComponent = this.processItems;
        int iHashCode4 = (iHashCode3 + (tagsScrollBoxComponent == null ? 0 : tagsScrollBoxComponent.hashCode())) * 31;
        TextWithOneIconElement textWithOneIconElement2 = this.suffix;
        int iHashCode5 = (((iHashCode4 + (textWithOneIconElement2 == null ? 0 : textWithOneIconElement2.hashCode())) * 31) + this.space) * 31;
        List<ShowEvent> list2 = this.showEvent;
        return ((iHashCode5 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.serviceType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ServiceComponent(header=");
        sb.append(this.header);
        sb.append(", detailContent=");
        sb.append(this.detailContent);
        sb.append(", additionalInfo=");
        sb.append(this.additionalInfo);
        sb.append(", processItems=");
        sb.append(this.processItems);
        sb.append(", suffix=");
        sb.append(this.suffix);
        sb.append(", space=");
        sb.append(this.space);
        sb.append(", showEvent=");
        sb.append(this.showEvent);
        sb.append(", serviceType=");
        sb.append(this.serviceType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final LogisticsAdditionalInfo getAdditionalInfo() {
        return this.additionalInfo;
    }

    public final List<LongContentLabelComponent> getDetailContent() {
        return this.detailContent;
    }

    public final TextWithOneIconElement getHeader() {
        return this.header;
    }

    public final TagsScrollBoxComponent getProcessItems() {
        return this.processItems;
    }

    public final int getServiceType() {
        return this.serviceType;
    }

    public final List<ShowEvent> getShowEvent() {
        return this.showEvent;
    }

    public final int getSpace() {
        return this.space;
    }

    public final TextWithOneIconElement getSuffix() {
        return this.suffix;
    }

    public ServiceComponent() {
        this(null, null, null, null, null, 0, null, 0);
    }

    public ServiceComponent(TextWithOneIconElement textWithOneIconElement, List<LongContentLabelComponent> list, LogisticsAdditionalInfo logisticsAdditionalInfo, TagsScrollBoxComponent tagsScrollBoxComponent, TextWithOneIconElement textWithOneIconElement2, int i, List<ShowEvent> list2, int i2) {
        this.header = textWithOneIconElement;
        this.detailContent = list;
        this.additionalInfo = logisticsAdditionalInfo;
        this.processItems = tagsScrollBoxComponent;
        this.suffix = textWithOneIconElement2;
        this.space = i;
        this.showEvent = list2;
        this.serviceType = i2;
    }
}
