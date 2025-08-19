package com.bytedance.android.shopping.anchorv4.voavhs.headv2;

import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class HeaderSliceModel implements Serializable {

    @SerializedName("slice")
    public final ISlice geckoSlice;
    public boolean hasReportedShowEvent;

    @SerializedName("show_actions")
    public final IAction showActions;

    @SerializedName("slice_id")
    public final String sliceId;

    @SerializedName("slice_template")
    public final SlcElement sliceTemplate;

    @SerializedName("slice_template_data")
    public final Map<String, Object> sliceTemplateData;

    public final HeaderSliceModel copy(String str, SlcElement slcElement, Map<String, ? extends Object> map, IAction iAction, ISlice iSlice) {
        return new HeaderSliceModel(str, slcElement, map, iAction, iSlice);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HeaderSliceModel)) {
            return false;
        }
        HeaderSliceModel headerSliceModel = (HeaderSliceModel) obj;
        return Intrinsics.areEqual(this.sliceId, headerSliceModel.sliceId) && Intrinsics.areEqual(this.sliceTemplate, headerSliceModel.sliceTemplate) && Intrinsics.areEqual(this.sliceTemplateData, headerSliceModel.sliceTemplateData) && Intrinsics.areEqual(this.showActions, headerSliceModel.showActions) && Intrinsics.areEqual(this.geckoSlice, headerSliceModel.geckoSlice);
    }

    public int hashCode() {
        String str = this.sliceId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        SlcElement slcElement = this.sliceTemplate;
        int iHashCode2 = (iHashCode + (slcElement == null ? 0 : slcElement.hashCode())) * 31;
        Map<String, Object> map = this.sliceTemplateData;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        IAction iAction = this.showActions;
        int iHashCode4 = (iHashCode3 + (iAction == null ? 0 : iAction.hashCode())) * 31;
        ISlice iSlice = this.geckoSlice;
        return iHashCode4 + (iSlice != null ? iSlice.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HeaderSliceModel(sliceId=");
        sb.append(this.sliceId);
        sb.append(", sliceTemplate=");
        sb.append(this.sliceTemplate);
        sb.append(", sliceTemplateData=");
        sb.append(this.sliceTemplateData);
        sb.append(", showActions=");
        sb.append(this.showActions);
        sb.append(", geckoSlice=");
        sb.append(this.geckoSlice);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ISlice getGeckoSlice() {
        return this.geckoSlice;
    }

    public final boolean getHasReportedShowEvent() {
        return this.hasReportedShowEvent;
    }

    public final IAction getShowActions() {
        return this.showActions;
    }

    public final String getSliceId() {
        return this.sliceId;
    }

    public final SlcElement getSliceTemplate() {
        return this.sliceTemplate;
    }

    public final Map<String, Object> getSliceTemplateData() {
        return this.sliceTemplateData;
    }

    public HeaderSliceModel() {
        this(null, null, null, null, null);
    }

    public final void setHasReportedShowEvent(boolean z) {
        this.hasReportedShowEvent = z;
    }

    public HeaderSliceModel(String str, SlcElement slcElement, Map<String, ? extends Object> map, IAction iAction, ISlice iSlice) {
        this.sliceId = str;
        this.sliceTemplate = slcElement;
        this.sliceTemplateData = map;
        this.showActions = iAction;
        this.geckoSlice = iSlice;
    }
}
