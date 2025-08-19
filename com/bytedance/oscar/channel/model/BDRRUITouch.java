package com.bytedance.oscar.channel.model;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public final class BDRRUITouch {
    public String windowSnapShot = "";
    public String windowFrame = "";

    @SerializedName("UIElements")
    public ArrayList<BDRRUIElement> uiElements = new ArrayList<>();
    public BDRRUIElement targetElement = new BDRRUIElement();
    public String pointInView = "";

    public final String getPointInView() {
        return this.pointInView;
    }

    public final BDRRUIElement getTargetElement() {
        return this.targetElement;
    }

    public final ArrayList<BDRRUIElement> getUiElements() {
        return this.uiElements;
    }

    public final String getWindowFrame() {
        return this.windowFrame;
    }

    public final String getWindowSnapShot() {
        return this.windowSnapShot;
    }

    public final void setPointInView(String str) {
        this.pointInView = str;
    }

    public final void setTargetElement(BDRRUIElement bDRRUIElement) {
        this.targetElement = bDRRUIElement;
    }

    public final void setUiElements(ArrayList<BDRRUIElement> arrayList) {
        this.uiElements = arrayList;
    }

    public final void setWindowFrame(String str) {
        this.windowFrame = str;
    }

    public final void setWindowSnapShot(String str) {
        this.windowSnapShot = str;
    }
}
