package com.bytedance.android.shopping.anchorv4.dto.business;

import com.bytedance.android.ecom.arch.slice.BaseSlice;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.style.SlcStyle;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes53.dex */
public final class ComponentDTO extends BaseSlice implements Serializable {

    @SerializedName("component_id")
    public final String componentId;

    @SerializedName("is_hide")
    public Boolean isHide;

    @SerializedName("track")
    public final JsonObject track;

    @SerializedName("ui")
    public final UI ui;

    @SerializedName("version")
    public final int version;

    @SerializedName("vo")
    public final VO vo;

    public final String getComponentId() {
        return this.componentId;
    }

    public final JsonObject getTrack() {
        return this.track;
    }

    public final UI getUi() {
        return this.ui;
    }

    public final int getVersion() {
        return this.version;
    }

    public final VO getVo() {
        return this.vo;
    }

    public final Boolean isHide() {
        return this.isHide;
    }

    public ComponentDTO() {
        this(null, null, 0, null, null, Boolean.FALSE, "", null, null, null, null, null, null);
    }

    public final void setHide(Boolean bool) {
        this.isHide = bool;
    }

    public final ComponentDTO copy(String str, VO vo, int i, UI ui, JsonObject jsonObject, Boolean bool, String str2, String str3, String str4, SlcStyle slcStyle, IAction iAction, Map<String, String> map, Map<String, ? extends Object> map2) {
        return new ComponentDTO(str, vo, i, ui, jsonObject, bool, str2, str3, str4, slcStyle, iAction, map, map2);
    }

    public ComponentDTO(String str, VO vo, int i, UI ui, JsonObject jsonObject, Boolean bool, String str2, String str3, String str4, SlcStyle slcStyle, IAction iAction, Map<String, String> map, Map<String, ? extends Object> map2) {
        super(str2, str3, str4, slcStyle, iAction, map, map2);
        this.componentId = str;
        this.vo = vo;
        this.version = i;
        this.ui = ui;
        this.track = jsonObject;
        this.isHide = bool;
    }
}
