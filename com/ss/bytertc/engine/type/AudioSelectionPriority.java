package com.ss.bytertc.engine.type;

/* loaded from: classes45.dex */
public enum AudioSelectionPriority {
    AUDIO_SELECTION_PRIORITY_NORMAL(0),
    AUDIO_SELECTION_PRIORITY_HIGIH(1);

    public int value;

    public int value() {
        return this.value;
    }

    AudioSelectionPriority(int i) {
        this.value = i;
    }
}
