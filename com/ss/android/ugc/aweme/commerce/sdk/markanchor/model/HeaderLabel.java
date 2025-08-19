package com.ss.android.ugc.aweme.commerce.sdk.markanchor.model;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class HeaderLabel implements Serializable {

    @SerializedName("icon")
    public final ECUrlModel icon;

    @SerializedName("text")
    public final String text;

    public final HeaderLabel copy(ECUrlModel eCUrlModel, String str) {
        return new HeaderLabel(eCUrlModel, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HeaderLabel)) {
            return false;
        }
        HeaderLabel headerLabel = (HeaderLabel) obj;
        return Intrinsics.areEqual(this.icon, headerLabel.icon) && Intrinsics.areEqual(this.text, headerLabel.text);
    }

    public int hashCode() {
        ECUrlModel eCUrlModel = this.icon;
        int iHashCode = (eCUrlModel == null ? 0 : eCUrlModel.hashCode()) * 31;
        String str = this.text;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HeaderLabel(icon=");
        sb.append(this.icon);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECUrlModel getIcon() {
        return this.icon;
    }

    public final String getText() {
        return this.text;
    }

    public HeaderLabel() {
        this(null, null);
    }

    public HeaderLabel(ECUrlModel eCUrlModel, String str) {
        this.icon = eCUrlModel;
        this.text = str;
    }
}
