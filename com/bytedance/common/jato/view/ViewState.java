package com.bytedance.common.jato.view;

/* loaded from: classes49.dex */
public enum ViewState {
    Created(0),
    Attached(1),
    Detached(2),
    Destroyed(3),
    Unknown(4);

    public final int value;

    public int getValue() {
        return this.value;
    }

    public boolean lessThan(ViewState viewState) {
        if (this.value < viewState.value) {
            return true;
        }
        return false;
    }

    public boolean notGreaterThan(ViewState viewState) {
        if (this.value <= viewState.value) {
            return true;
        }
        return false;
    }

    ViewState(int i) {
        this.value = i;
    }
}
