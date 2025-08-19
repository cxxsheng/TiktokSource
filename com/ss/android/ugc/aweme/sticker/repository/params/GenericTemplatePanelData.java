package com.ss.android.ugc.aweme.sticker.repository.params;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class GenericTemplatePanelData {
    public final String app_id;
    public List<GenericTemplateCategory> categories;
    public final List<GenericTemplateCategory> children_categories;
    public DataInfos default_data;
    public final String icon_uri;
    public final String name;
    public final long panel_id;
    public final String panel_key;
    public final String region_key;

    public final GenericTemplatePanelData copy(String str, String str2, long j, String str3, String str4, String str5, List<GenericTemplateCategory> list, List<GenericTemplateCategory> list2, DataInfos dataInfos) {
        return new GenericTemplatePanelData(str, str2, j, str3, str4, str5, list, list2, dataInfos);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GenericTemplatePanelData)) {
            return false;
        }
        GenericTemplatePanelData genericTemplatePanelData = (GenericTemplatePanelData) obj;
        return Intrinsics.areEqual(this.app_id, genericTemplatePanelData.app_id) && Intrinsics.areEqual(this.region_key, genericTemplatePanelData.region_key) && this.panel_id == genericTemplatePanelData.panel_id && Intrinsics.areEqual(this.panel_key, genericTemplatePanelData.panel_key) && Intrinsics.areEqual(this.name, genericTemplatePanelData.name) && Intrinsics.areEqual(this.icon_uri, genericTemplatePanelData.icon_uri) && Intrinsics.areEqual(this.categories, genericTemplatePanelData.categories) && Intrinsics.areEqual(this.children_categories, genericTemplatePanelData.children_categories) && Intrinsics.areEqual(this.default_data, genericTemplatePanelData.default_data);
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
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        List<GenericTemplateCategory> list2 = this.children_categories;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        DataInfos dataInfos = this.default_data;
        return iHashCode7 + (dataInfos != null ? dataInfos.hashCode() : 0);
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
        sb.append(", children_categories=");
        sb.append(this.children_categories);
        sb.append(", default_data=");
        sb.append(this.default_data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getApp_id() {
        return this.app_id;
    }

    public final List<GenericTemplateCategory> getCategories() {
        return this.categories;
    }

    public final List<GenericTemplateCategory> getChildren_categories() {
        return this.children_categories;
    }

    public final DataInfos getDefault_data() {
        return this.default_data;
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
        this(null, null, 0L, null, null, null, null, null, null);
    }

    public final void setCategories(List<GenericTemplateCategory> list) {
        this.categories = list;
    }

    public final void setDefault_data(DataInfos dataInfos) {
        this.default_data = dataInfos;
    }

    public GenericTemplatePanelData(String str, String str2, long j, String str3, String str4, String str5, List<GenericTemplateCategory> list, List<GenericTemplateCategory> list2, DataInfos dataInfos) {
        this.app_id = str;
        this.region_key = str2;
        this.panel_id = j;
        this.panel_key = str3;
        this.name = str4;
        this.icon_uri = str5;
        this.categories = list;
        this.children_categories = list2;
        this.default_data = dataInfos;
    }
}
