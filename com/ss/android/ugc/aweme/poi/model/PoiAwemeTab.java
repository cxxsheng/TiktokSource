package com.ss.android.ugc.aweme.poi.model;

import X.C616580O0f;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class PoiAwemeTab implements Serializable {
    public static final C616580O0f Companion = new Object() { // from class: X.0O0f
    };

    @SerializedName("default_tab")
    public final Integer defaultTab;

    @SerializedName("icon")
    public final UrlModel icon;

    @SerializedName("tab_id")
    public final Long id;

    @SerializedName("tab_mob_name")
    public final String mobName;

    @SerializedName("tab_name")
    public final String name;

    @SerializedName("scene_type")
    public final Integer sceneType;

    @SerializedName("schema_url")
    public final String schemaUrl;

    @SerializedName("tab_type")
    public final Integer tabType;

    public final PoiAwemeTab copy(Long l, String str, String str2, String str3, UrlModel urlModel, Integer num, Integer num2, Integer num3) {
        return new PoiAwemeTab(l, str, str2, str3, urlModel, num, num2, num3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiAwemeTab)) {
            return false;
        }
        PoiAwemeTab poiAwemeTab = (PoiAwemeTab) obj;
        return Intrinsics.areEqual(this.id, poiAwemeTab.id) && Intrinsics.areEqual(this.name, poiAwemeTab.name) && Intrinsics.areEqual(this.mobName, poiAwemeTab.mobName) && Intrinsics.areEqual(this.schemaUrl, poiAwemeTab.schemaUrl) && Intrinsics.areEqual(this.icon, poiAwemeTab.icon) && Intrinsics.areEqual(this.tabType, poiAwemeTab.tabType) && Intrinsics.areEqual(this.sceneType, poiAwemeTab.sceneType) && Intrinsics.areEqual(this.defaultTab, poiAwemeTab.defaultTab);
    }

    public int hashCode() {
        Long l = this.id;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.mobName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.schemaUrl;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        UrlModel urlModel = this.icon;
        int iHashCode5 = (iHashCode4 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        Integer num = this.tabType;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.sceneType;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.defaultTab;
        return iHashCode7 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiAwemeTab(id=");
        sb.append(this.id);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", mobName=");
        sb.append(this.mobName);
        sb.append(", schemaUrl=");
        sb.append(this.schemaUrl);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", tabType=");
        sb.append(this.tabType);
        sb.append(", sceneType=");
        sb.append(this.sceneType);
        sb.append(", defaultTab=");
        sb.append(this.defaultTab);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getDefaultTab() {
        return this.defaultTab;
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final Long getId() {
        return this.id;
    }

    public final String getMobName() {
        return this.mobName;
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getSceneType() {
        return this.sceneType;
    }

    public final String getSchemaUrl() {
        return this.schemaUrl;
    }

    public final Integer getTabType() {
        return this.tabType;
    }

    public PoiAwemeTab(Long l, String str, String str2, String str3, UrlModel urlModel, Integer num, Integer num2, Integer num3) {
        this.id = l;
        this.name = str;
        this.mobName = str2;
        this.schemaUrl = str3;
        this.icon = urlModel;
        this.tabType = num;
        this.sceneType = num2;
        this.defaultTab = num3;
    }
}
