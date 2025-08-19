package com.bytedance.oscar.channel.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.channel.adbmodel.InfoData;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public final class BDRRUIGesture {

    @SerializedName("absolute_time_ms")
    public long absoluteTimeMs;
    public double beginTime;
    public BDRRUITouch beginTouch;
    public double gestureDelay;
    public InfoData info;
    public boolean isHistory;
    public String screenshot;
    public Toolchain toolchain;
    public ArrayList<BDRRUIGestureTouchDirections> touchDirections = new ArrayList<>();
    public int type;

    @SerializedName("UI")
    public UI ui;
    public ArrayList<BDRRUIElement> uitree;

    public final long getAbsoluteTimeMs() {
        return this.absoluteTimeMs;
    }

    public final double getBeginTime() {
        return this.beginTime;
    }

    public final BDRRUITouch getBeginTouch() {
        return this.beginTouch;
    }

    public final double getGestureDelay() {
        return this.gestureDelay;
    }

    public final InfoData getInfo() {
        return this.info;
    }

    public final String getScreenshot() {
        return this.screenshot;
    }

    public final Toolchain getToolchain() {
        return this.toolchain;
    }

    public final ArrayList<BDRRUIGestureTouchDirections> getTouchDirections() {
        return this.touchDirections;
    }

    public final int getType() {
        return this.type;
    }

    public final UI getUi() {
        return this.ui;
    }

    public final ArrayList<BDRRUIElement> getUitree() {
        return this.uitree;
    }

    public final boolean isHistory() {
        return this.isHistory;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BDRRUIGesture(beginTime=");
        sb.append(this.beginTime);
        sb.append(", gestureDelay=");
        sb.append(this.gestureDelay);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setAbsoluteTimeMs(long j) {
        this.absoluteTimeMs = j;
    }

    public final void setBeginTime(double d) {
        this.beginTime = d;
    }

    public final void setBeginTouch(BDRRUITouch bDRRUITouch) {
        this.beginTouch = bDRRUITouch;
    }

    public final void setGestureDelay(double d) {
        this.gestureDelay = d;
    }

    public final void setHistory(boolean z) {
        this.isHistory = z;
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

    public final void setTouchDirections(ArrayList<BDRRUIGestureTouchDirections> arrayList) {
        this.touchDirections = arrayList;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setUi(UI ui) {
        this.ui = ui;
    }

    public final void setUitree(ArrayList<BDRRUIElement> arrayList) {
        this.uitree = arrayList;
    }
}
