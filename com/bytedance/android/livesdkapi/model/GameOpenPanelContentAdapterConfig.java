package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes48.dex */
public final class GameOpenPanelContentAdapterConfig {

    @SerializedName("hide_interact")
    public final boolean hideInteract;

    @SerializedName("landscape_adapt")
    public final boolean landscapeAdapt;

    /* renamed from: switch, reason: not valid java name */
    @SerializedName("switch")
    public final boolean f6switch;

    @SerializedName("panel_list")
    public final List<String> panelList = new ArrayList();

    @SerializedName("block_scene_list")
    public final List<String> blockUrlPanelList = new ArrayList();

    public final List<String> getBlockUrlPanelList() {
        return this.blockUrlPanelList;
    }

    public final boolean getHideInteract() {
        return this.hideInteract;
    }

    public final boolean getLandscapeAdapt() {
        return this.landscapeAdapt;
    }

    public final List<String> getPanelList() {
        return this.panelList;
    }

    public final boolean getSwitch() {
        return this.f6switch;
    }
}
