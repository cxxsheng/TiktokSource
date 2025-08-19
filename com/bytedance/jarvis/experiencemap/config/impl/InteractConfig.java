package com.bytedance.jarvis.experiencemap.config.impl;

import com.bytedance.jarvis.experiencemap.config.SwitchConfig;

/* loaded from: classes21.dex */
public class InteractConfig extends SwitchConfig {
    public double clickSamplingRate;
    public double clickTextSamplingRate;
    public double scrollSamplingRate;

    public double getClickSamplingRate() {
        return this.clickSamplingRate;
    }

    public double getClickTextSamplingRate() {
        return this.clickTextSamplingRate;
    }

    public double getScrollSamplingRate() {
        return this.scrollSamplingRate;
    }

    public void setClickSamplingRate(double d) {
        this.clickSamplingRate = d;
    }

    public void setClickTextSamplingRate(double d) {
        this.clickTextSamplingRate = d;
    }

    public void setScrollSamplingRate(double d) {
        this.scrollSamplingRate = d;
    }
}
