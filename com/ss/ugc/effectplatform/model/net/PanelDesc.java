package com.ss.ugc.effectplatform.model.net;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PanelDesc implements Serializable {
    public String extra;
    public UrlModel icon;
    public List<String> tags;
    public String tags_updated_at;
    public String text;

    public final PanelDesc copy(String str, UrlModel urlModel, String str2, String str3, List<String> list) {
        return new PanelDesc(str, urlModel, str2, str3, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PanelDesc)) {
            return false;
        }
        PanelDesc panelDesc = (PanelDesc) obj;
        return Intrinsics.areEqual(this.text, panelDesc.text) && Intrinsics.areEqual(this.icon, panelDesc.icon) && Intrinsics.areEqual(this.tags_updated_at, panelDesc.tags_updated_at) && Intrinsics.areEqual(this.extra, panelDesc.extra) && Intrinsics.areEqual(this.tags, panelDesc.tags);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UrlModel urlModel = this.icon;
        int iHashCode2 = (iHashCode + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str2 = this.tags_updated_at;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.extra;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.tags;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PanelDesc(text=");
        sb.append((Object) this.text);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", tags_updated_at=");
        sb.append((Object) this.tags_updated_at);
        sb.append(", extra=");
        sb.append((Object) this.extra);
        sb.append(", tags=");
        sb.append(this.tags);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getExtra() {
        return this.extra;
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final List<String> getTags() {
        return this.tags;
    }

    public final String getTags_updated_at() {
        return this.tags_updated_at;
    }

    public final String getText() {
        return this.text;
    }

    public PanelDesc() {
        this(null, null, null, null, null);
    }

    public final void setExtra(String str) {
        this.extra = str;
    }

    public final void setIcon(UrlModel urlModel) {
        this.icon = urlModel;
    }

    public final void setTags(List<String> list) {
        this.tags = list;
    }

    public final void setTags_updated_at(String str) {
        this.tags_updated_at = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public PanelDesc(String str, UrlModel urlModel, String str2, String str3, List<String> list) {
        this.text = str;
        this.icon = urlModel;
        this.tags_updated_at = str2;
        this.extra = str3;
        this.tags = list;
    }
}
