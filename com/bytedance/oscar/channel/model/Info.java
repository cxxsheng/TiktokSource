package com.bytedance.oscar.channel.model;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes14.dex */
public final class Info {
    public NewBDRRUIElement component;

    @SerializedName("screen_size")
    public List<Integer> screenSize;

    @SerializedName("UIElems")
    public ArrayList<NewBDRRUIElement> uiElems;

    @SerializedName("image_url")
    public String imageUrl = "";

    @SerializedName("action_type")
    public String actionType = "";

    @SerializedName("action_data")
    public Map<String, ? extends List<Float>> actionData = MapsKt__MapsKt.emptyMap();

    @SerializedName("client_scene")
    public String clientScene = "";

    @SerializedName("client_scene_path")
    public String clientSensePath = "";

    public final Map<String, List<Float>> getActionData() {
        return this.actionData;
    }

    public final String getActionType() {
        return this.actionType;
    }

    public final String getClientScene() {
        return this.clientScene;
    }

    public final String getClientSensePath() {
        return this.clientSensePath;
    }

    public final NewBDRRUIElement getComponent() {
        return this.component;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final List<Integer> getScreenSize() {
        return this.screenSize;
    }

    public final ArrayList<NewBDRRUIElement> getUiElems() {
        return this.uiElems;
    }

    public final void setActionData(Map<String, ? extends List<Float>> map) {
        this.actionData = map;
    }

    public final void setActionType(String str) {
        this.actionType = str;
    }

    public final void setClientScene(String str) {
        this.clientScene = str;
    }

    public final void setClientSensePath(String str) {
        this.clientSensePath = str;
    }

    public final void setComponent(NewBDRRUIElement newBDRRUIElement) {
        this.component = newBDRRUIElement;
    }

    public final void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public final void setScreenSize(List<Integer> list) {
        this.screenSize = list;
    }

    public final void setUiElems(ArrayList<NewBDRRUIElement> arrayList) {
        this.uiElems = arrayList;
    }
}
