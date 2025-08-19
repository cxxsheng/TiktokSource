package com.ss.android.ugc.aweme.im.sdk.chat.menu.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.pluspanel.PlusPanelStruct;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.MenuItemOtherStruct;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class DynamicComponentInfo implements Serializable {

    @SerializedName("component_group")
    public String componentGroup;

    @SerializedName("component_id")
    public String componentId;

    @SerializedName("menu_item")
    public MenuItemOtherStruct menuItems;

    @SerializedName("plus_panel_item")
    public PlusPanelStruct panelItem;

    public final String getComponentGroup() {
        return this.componentGroup;
    }

    public final String getComponentId() {
        return this.componentId;
    }

    public final MenuItemOtherStruct getMenuItems() {
        return this.menuItems;
    }

    public final PlusPanelStruct getPanelItem() {
        return this.panelItem;
    }

    public final void setComponentGroup(String str) {
        this.componentGroup = str;
    }

    public final void setComponentId(String str) {
        this.componentId = str;
    }

    public final void setMenuItems(MenuItemOtherStruct menuItemOtherStruct) {
        this.menuItems = menuItemOtherStruct;
    }

    public final void setPanelItem(PlusPanelStruct plusPanelStruct) {
        this.panelItem = plusPanelStruct;
    }
}
