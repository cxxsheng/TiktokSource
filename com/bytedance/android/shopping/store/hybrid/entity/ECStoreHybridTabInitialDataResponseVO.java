package com.bytedance.android.shopping.store.hybrid.entity;

import X.C0NS9;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ECStoreHybridTabInitialDataResponseVO implements Serializable {
    public static final C0NS9 Companion = new Object() { // from class: X.0NS9
    };
    public String bundleUrl;
    public ComponentsWrapper componentsWrapper;
    public String passThrough2FE;
    public String raw;

    public final String getBundleUrl() {
        return this.bundleUrl;
    }

    public final ComponentsWrapper getComponentsWrapper() {
        return this.componentsWrapper;
    }

    public final String getPassThrough2FE() {
        return this.passThrough2FE;
    }

    public final String getRaw() {
        return this.raw;
    }

    public final boolean hasComponents() {
        ComponentsWrapper componentsWrapper = this.componentsWrapper;
        if (componentsWrapper == null || !componentsWrapper.hasComponents()) {
            return false;
        }
        return true;
    }

    public final void setBundleUrl(String str) {
        this.bundleUrl = str;
    }

    public final void setComponentsWrapper(ComponentsWrapper componentsWrapper) {
        this.componentsWrapper = componentsWrapper;
    }

    public final void setPassThrough2FE(String str) {
        this.passThrough2FE = str;
    }

    public final void setRaw(String str) {
        this.raw = str;
    }
}
