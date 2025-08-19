package com.bytedance.android.shopping.store.moments.dto;

import X.C0NJF;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;

@Deprecated(message = "商城混排别用这个了,统一下数据处理 @see ECHybridListSectionDTO")
/* loaded from: classes7.dex */
public final class HybridListDTO implements Serializable {
    public static final C0NJF Companion = new C0NJF();

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> extra;

    @SerializedName("item_configs")
    public Map<String, ItemConfigDTO> itemConfigs;

    @SerializedName("list_style")
    public StyleDTO listStyle;

    @SerializedName("sections")
    public List<SectionDTO> sections;

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final Map<String, ItemConfigDTO> getItemConfigs() {
        return this.itemConfigs;
    }

    public final StyleDTO getListStyle() {
        return this.listStyle;
    }

    public final List<SectionDTO> getSections() {
        return this.sections;
    }

    public final void setExtra(Map<String, String> map) {
        this.extra = map;
    }

    public final void setItemConfigs(Map<String, ItemConfigDTO> map) {
        this.itemConfigs = map;
    }

    public final void setListStyle(StyleDTO styleDTO) {
        this.listStyle = styleDTO;
    }

    public final void setSections(List<SectionDTO> list) {
        this.sections = list;
    }
}
