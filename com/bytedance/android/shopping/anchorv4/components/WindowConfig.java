package com.bytedance.android.shopping.anchorv4.components;

import X.C324210Cga;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class WindowConfig implements Serializable {
    public static final C324210Cga Companion = new C324210Cga();
    public boolean existFullModeLiveWindow;
    public final WindowConfigExtra extraParams;
    public boolean forceMute;
    public final Integer previousLiveWindowMargin;
    public final boolean videoPriority;

    public final boolean getExistFullModeLiveWindow() {
        return this.existFullModeLiveWindow;
    }

    public final WindowConfigExtra getExtraParams() {
        return this.extraParams;
    }

    public final boolean getForceMute() {
        return this.forceMute;
    }

    public final Integer getPreviousLiveWindowMargin() {
        return this.previousLiveWindowMargin;
    }

    public final boolean getVideoPriority() {
        return this.videoPriority;
    }

    public final void setExistFullModeLiveWindow(boolean z) {
        this.existFullModeLiveWindow = z;
    }

    public final void setForceMute(boolean z) {
        this.forceMute = z;
    }

    public WindowConfig(boolean z, boolean z2, Integer num, boolean z3, WindowConfigExtra windowConfigExtra) {
        this.forceMute = z;
        this.existFullModeLiveWindow = z2;
        this.previousLiveWindowMargin = num;
        this.videoPriority = z3;
        this.extraParams = windowConfigExtra;
    }
}
