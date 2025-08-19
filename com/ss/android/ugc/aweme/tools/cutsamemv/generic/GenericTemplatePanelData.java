package com.ss.android.ugc.aweme.tools.cutsamemv.generic;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class GenericTemplatePanelData {
    public final String app_id;
    public final List<GenericTemplateCategory> categories;
    public final String icon_uri;
    public final String name;
    public final long panel_id;
    public final String panel_key;
    public final String region_key;

    public final GenericTemplatePanelData copy(String str, String str2, long j, String str3, String str4, String str5, List<GenericTemplateCategory> list) {
        return new GenericTemplatePanelData(str, str2, j, str3, str4, str5, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GenericTemplatePanelData)) {
            return false;
        }
        GenericTemplatePanelData genericTemplatePanelData = (GenericTemplatePanelData) obj;
        return Intrinsics.areEqual(this.app_id, genericTemplatePanelData.app_id) && Intrinsics.areEqual(this.region_key, genericTemplatePanelData.region_key) && this.panel_id == genericTemplatePanelData.panel_id && Intrinsics.areEqual(this.panel_key, genericTemplatePanelData.panel_key) && Intrinsics.areEqual(this.name, genericTemplatePanelData.name) && Intrinsics.areEqual(this.icon_uri, genericTemplatePanelData.icon_uri) && Intrinsics.areEqual(this.categories, genericTemplatePanelData.categories);
    }

    public int hashCode() {
        String str = this.app_id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.region_key;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        long j = this.panel_id;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str3 = this.panel_key;
        int iHashCode3 = (i + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.name;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.icon_uri;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<GenericTemplateCategory> list = this.categories;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenericTemplatePanelData(app_id=");
        sb.append(this.app_id);
        sb.append(", region_key=");
        sb.append(this.region_key);
        sb.append(", panel_id=");
        sb.append(this.panel_id);
        sb.append(", panel_key=");
        sb.append(this.panel_key);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", icon_uri=");
        sb.append(this.icon_uri);
        sb.append(", categories=");
        sb.append(this.categories);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getApp_id() {
        return this.app_id;
    }

    public final List<GenericTemplateCategory> getCategories() {
        return this.categories;
    }

    public final String getIcon_uri() {
        return this.icon_uri;
    }

    public final String getName() {
        return this.name;
    }

    public final long getPanel_id() {
        return this.panel_id;
    }

    public final String getPanel_key() {
        return this.panel_key;
    }

    public final String getRegion_key() {
        return this.region_key;
    }

    public GenericTemplatePanelData() {
        this(null, null, 0L, null, null, null, null);
    }

    public GenericTemplatePanelData(String str, String str2, long j, String str3, String str4, String str5, List<GenericTemplateCategory> list) {
        this.app_id = str;
        this.region_key = str2;
        this.panel_id = j;
        this.panel_key = str3;
        this.name = str4;
        this.icon_uri = str5;
        this.categories = list;
    }
}
