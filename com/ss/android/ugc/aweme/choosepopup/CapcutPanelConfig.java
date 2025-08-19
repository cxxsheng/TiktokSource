package com.ss.android.ugc.aweme.choosepopup;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class CapcutPanelConfig implements Serializable {

    @SerializedName("cancel_text")
    public final String cancelText;

    @SerializedName("enter_method")
    public final String enterMethod;

    @SerializedName("items")
    public final List<ItemConfig> items;

    @SerializedName("show_event")
    public final EventConfig showEvent;

    @SerializedName("source_aweme_id")
    public final String sourceAwemeId;

    public final CapcutPanelConfig copy(List<? extends ItemConfig> list, String str, String str2, String str3, EventConfig eventConfig) {
        return new CapcutPanelConfig(list, str, str2, str3, eventConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CapcutPanelConfig)) {
            return false;
        }
        CapcutPanelConfig capcutPanelConfig = (CapcutPanelConfig) obj;
        return Intrinsics.areEqual(this.items, capcutPanelConfig.items) && Intrinsics.areEqual(this.sourceAwemeId, capcutPanelConfig.sourceAwemeId) && Intrinsics.areEqual(this.enterMethod, capcutPanelConfig.enterMethod) && Intrinsics.areEqual(this.cancelText, capcutPanelConfig.cancelText) && Intrinsics.areEqual(this.showEvent, capcutPanelConfig.showEvent);
    }

    public int hashCode() {
        List<ItemConfig> list = this.items;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.sourceAwemeId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.enterMethod;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.cancelText;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        EventConfig eventConfig = this.showEvent;
        return iHashCode4 + (eventConfig != null ? eventConfig.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CapcutPanelConfig(items=");
        sb.append(this.items);
        sb.append(", sourceAwemeId=");
        sb.append(this.sourceAwemeId);
        sb.append(", enterMethod=");
        sb.append(this.enterMethod);
        sb.append(", cancelText=");
        sb.append(this.cancelText);
        sb.append(", showEvent=");
        sb.append(this.showEvent);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCancelText() {
        return this.cancelText;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final List<ItemConfig> getItems() {
        return this.items;
    }

    public final EventConfig getShowEvent() {
        return this.showEvent;
    }

    public final String getSourceAwemeId() {
        return this.sourceAwemeId;
    }

    public CapcutPanelConfig() {
        this(null, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CapcutPanelConfig(List<? extends ItemConfig> list, String str, String str2, String str3, EventConfig eventConfig) {
        this.items = list;
        this.sourceAwemeId = str;
        this.enterMethod = str2;
        this.cancelText = str3;
        this.showEvent = eventConfig;
    }
}
