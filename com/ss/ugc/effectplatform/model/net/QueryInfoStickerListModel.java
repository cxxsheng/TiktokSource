package com.ss.ugc.effectplatform.model.net;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class QueryInfoStickerListModel implements Serializable {
    public List<? extends EffectCategoryModel> category;
    public List<InfoStickerEffect> collection;
    public List<InfoStickerEffect> effects;
    public String front_effect_id;
    public PanelDesc panel;
    public String rear_effect_id;
    public List<String> url_prefix;
    public String version;

    public final QueryInfoStickerListModel copy(String str, PanelDesc panelDesc, List<InfoStickerEffect> list, List<InfoStickerEffect> list2, List<? extends EffectCategoryModel> list3, String str2, String str3, List<String> list4) {
        return new QueryInfoStickerListModel(str, panelDesc, list, list2, list3, str2, str3, list4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QueryInfoStickerListModel)) {
            return false;
        }
        QueryInfoStickerListModel queryInfoStickerListModel = (QueryInfoStickerListModel) obj;
        return Intrinsics.areEqual(this.version, queryInfoStickerListModel.version) && Intrinsics.areEqual(this.panel, queryInfoStickerListModel.panel) && Intrinsics.areEqual(this.effects, queryInfoStickerListModel.effects) && Intrinsics.areEqual(this.collection, queryInfoStickerListModel.collection) && Intrinsics.areEqual(this.category, queryInfoStickerListModel.category) && Intrinsics.areEqual(this.front_effect_id, queryInfoStickerListModel.front_effect_id) && Intrinsics.areEqual(this.rear_effect_id, queryInfoStickerListModel.rear_effect_id) && Intrinsics.areEqual(this.url_prefix, queryInfoStickerListModel.url_prefix);
    }

    public int hashCode() {
        String str = this.version;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        PanelDesc panelDesc = this.panel;
        int iHashCode2 = (iHashCode + (panelDesc == null ? 0 : panelDesc.hashCode())) * 31;
        List<InfoStickerEffect> list = this.effects;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<InfoStickerEffect> list2 = this.collection;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<? extends EffectCategoryModel> list3 = this.category;
        int iHashCode5 = (iHashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str2 = this.front_effect_id;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.rear_effect_id;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list4 = this.url_prefix;
        return iHashCode7 + (list4 != null ? list4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QueryInfoStickerListModel(version=");
        sb.append((Object) this.version);
        sb.append(", panel=");
        sb.append(this.panel);
        sb.append(", effects=");
        sb.append(this.effects);
        sb.append(", collection=");
        sb.append(this.collection);
        sb.append(", category=");
        sb.append(this.category);
        sb.append(", front_effect_id=");
        sb.append((Object) this.front_effect_id);
        sb.append(", rear_effect_id=");
        sb.append((Object) this.rear_effect_id);
        sb.append(", url_prefix=");
        sb.append(this.url_prefix);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<EffectCategoryModel> getCategory() {
        return this.category;
    }

    public final List<InfoStickerEffect> getCollection() {
        return this.collection;
    }

    public final List<InfoStickerEffect> getEffects() {
        return this.effects;
    }

    public final String getFront_effect_id() {
        return this.front_effect_id;
    }

    public final PanelDesc getPanel() {
        return this.panel;
    }

    public final String getRear_effect_id() {
        return this.rear_effect_id;
    }

    public final List<String> getUrl_prefix() {
        return this.url_prefix;
    }

    public final String getVersion() {
        return this.version;
    }

    public QueryInfoStickerListModel() {
        this(null, null, null, null, null, null, null, null);
    }

    public final void setCategory(List<? extends EffectCategoryModel> list) {
        this.category = list;
    }

    public final void setCollection(List<InfoStickerEffect> list) {
        this.collection = list;
    }

    public final void setEffects(List<InfoStickerEffect> list) {
        this.effects = list;
    }

    public final void setFront_effect_id(String str) {
        this.front_effect_id = str;
    }

    public final void setPanel(PanelDesc panelDesc) {
        this.panel = panelDesc;
    }

    public final void setRear_effect_id(String str) {
        this.rear_effect_id = str;
    }

    public final void setUrl_prefix(List<String> list) {
        this.url_prefix = list;
    }

    public final void setVersion(String str) {
        this.version = str;
    }

    public QueryInfoStickerListModel(String str, PanelDesc panelDesc, List<InfoStickerEffect> list, List<InfoStickerEffect> list2, List<? extends EffectCategoryModel> list3, String str2, String str3, List<String> list4) {
        this.version = str;
        this.panel = panelDesc;
        this.effects = list;
        this.collection = list2;
        this.category = list3;
        this.front_effect_id = str2;
        this.rear_effect_id = str3;
        this.url_prefix = list4;
    }
}
