package com.bytedance.oscar.channel.adbmodel;

import com.bytedance.oscar.channel.model.BDRRUIElement;
import com.bytedance.oscar.channel.model.Toolchain;
import com.bytedance.oscar.channel.model.UI;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public final class ResponseData {
    public InfoData info;
    public String screenshot;
    public Toolchain toolchain;

    @SerializedName("UI")
    public UI ui;
    public ArrayList<BDRRUIElement> uiTree;

    public final InfoData getInfo() {
        return this.info;
    }

    public final String getScreenshot() {
        return this.screenshot;
    }

    public final Toolchain getToolchain() {
        return this.toolchain;
    }

    public final UI getUi() {
        return this.ui;
    }

    public final ArrayList<BDRRUIElement> getUiTree() {
        return this.uiTree;
    }

    public final void setInfo(InfoData infoData) {
        this.info = infoData;
    }

    public final void setScreenshot(String str) {
        this.screenshot = str;
    }

    public final void setToolchain(Toolchain toolchain) {
        this.toolchain = toolchain;
    }

    public final void setUi(UI ui) {
        this.ui = ui;
    }

    public final void setUiTree(ArrayList<BDRRUIElement> arrayList) {
        this.uiTree = arrayList;
    }
}
