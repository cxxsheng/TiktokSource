package com.bytedance.oscar.channel.model;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public final class UI {

    @SerializedName("UIElements")
    public ArrayList<BDRRUIElement> uiElements = new ArrayList<>();
    public String snapshot = "";
    public ScreenSize screenSize = new ScreenSize();

    public static final class ScreenSize {
        public int height;
        public int width;

        public final int getHeight() {
            return this.height;
        }

        public final int getWidth() {
            return this.width;
        }

        public final void setHeight(int i) {
            this.height = i;
        }

        public final void setWidth(int i) {
            this.width = i;
        }
    }

    public final ScreenSize getScreenSize() {
        return this.screenSize;
    }

    public final String getSnapshot() {
        return this.snapshot;
    }

    public final ArrayList<BDRRUIElement> getUiElements() {
        return this.uiElements;
    }

    public final void setScreenSize(ScreenSize screenSize) {
        this.screenSize = screenSize;
    }

    public final void setSnapshot(String str) {
        this.snapshot = str;
    }

    public final void setUiElements(ArrayList<BDRRUIElement> arrayList) {
        this.uiElements = arrayList;
    }
}
