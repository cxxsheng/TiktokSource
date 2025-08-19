package com.ss.android.ugc.awemepushapi;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PushGuideSelection implements Serializable {

    @SerializedName("action_map")
    public Map<String, Integer> actionMap;

    @SerializedName("push_groups")
    public List<PushGuideGroups> pushGroups;

    @SerializedName("selected")
    public int selected;

    @SerializedName("setting_actions")
    public List<SettingAction> settingActions;

    @SerializedName("selection_type")
    public String selectionType = "";

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title = "";

    @SerializedName("icon_url")
    public String iconUrl = "";

    @SerializedName("confirm_btn_text")
    public String confirmBtnText = "";

    public final Map<String, Integer> getActionMap() {
        return this.actionMap;
    }

    public final String getConfirmBtnText() {
        return this.confirmBtnText;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final List<PushGuideGroups> getPushGroups() {
        return this.pushGroups;
    }

    public final int getSelected() {
        return this.selected;
    }

    public final String getSelectionType() {
        return this.selectionType;
    }

    public final List<SettingAction> getSettingActions() {
        return this.settingActions;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Map<String, Integer> getActionMapCompat() {
        HashMap map = new HashMap();
        Map<String, Integer> map2 = this.actionMap;
        if (map2 != null) {
            map.putAll(map2);
        }
        List<SettingAction> list = this.settingActions;
        if (list != null) {
            for (SettingAction settingAction : list) {
                map.put(settingAction.getKey(), Integer.valueOf(settingAction.getValue()));
            }
        }
        return map;
    }

    public final void setActionMap(Map<String, Integer> map) {
        this.actionMap = map;
    }

    public final void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public final void setPushGroups(List<PushGuideGroups> list) {
        this.pushGroups = list;
    }

    public final void setSelected(int i) {
        this.selected = i;
    }

    public final void setSelectionType(String str) {
        this.selectionType = str;
    }

    public final void setSettingActions(List<SettingAction> list) {
        this.settingActions = list;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setConfirmBtnText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.confirmBtnText = str;
    }
}
