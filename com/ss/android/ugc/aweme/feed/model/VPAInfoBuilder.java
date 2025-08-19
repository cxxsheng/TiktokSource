package com.ss.android.ugc.aweme.feed.model;

/* loaded from: classes49.dex */
public final class VPAInfoBuilder {
    public int infoBarType;
    public boolean showOptOut;

    public final VPAInfo LIZ() {
        return new VPAInfo(this.showOptOut, this.infoBarType);
    }

    public final void LIZIZ(int i) {
        this.infoBarType = i;
    }

    public final void LIZJ(boolean z) {
        this.showOptOut = z;
    }
}
