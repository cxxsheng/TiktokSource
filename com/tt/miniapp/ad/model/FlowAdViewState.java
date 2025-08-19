package com.tt.miniapp.ad.model;

import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;

/* loaded from: classes43.dex */
public enum FlowAdViewState {
    Load(TrackLoadSettingsAtom.TYPE),
    Block("block"),
    Resume("resume"),
    ViewAppear("viewAppear"),
    ViewDisappear("viewDisappear"),
    ReboundBlock("reboundBlock");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    FlowAdViewState(String str) {
        this.value = str;
    }
}
