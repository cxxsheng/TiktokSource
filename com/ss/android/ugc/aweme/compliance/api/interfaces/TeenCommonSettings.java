package com.ss.android.ugc.aweme.compliance.api.interfaces;

import X.C1313720kBL;
import java.io.Serializable;

/* loaded from: classes22.dex */
public final class TeenCommonSettings implements Serializable {
    public static final C1313720kBL Companion = new Object() { // from class: X.0kBL
    };
    public int timeForWeekday = 40;
    public int timeForWeekend = 40;
    public boolean useLocalTimeZone;

    public final int getTimeForWeekday() {
        return this.timeForWeekday;
    }

    public final int getTimeForWeekend() {
        return this.timeForWeekend;
    }

    public final boolean getUseLocalTimeZone() {
        return this.useLocalTimeZone;
    }

    public final void setTimeForWeekday(int i) {
        this.timeForWeekday = i;
    }

    public final void setTimeForWeekend(int i) {
        this.timeForWeekend = i;
    }

    public final void setUseLocalTimeZone(boolean z) {
        this.useLocalTimeZone = z;
    }
}
