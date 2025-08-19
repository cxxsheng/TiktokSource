package com.bytedance.android.livesdk.livecommerce.utils;

import X.C187V;
import java.io.Serializable;

/* loaded from: classes39.dex */
public abstract class LogRule implements Serializable {
    public static final C187V Companion = new C187V();
    public int involveLive;
    public String on;
    public String require;

    public abstract String getIntrinsicOn();

    public abstract LogRule parse();

    public final int getInvolveLive() {
        return this.involveLive;
    }

    public final String getOn() {
        return this.on;
    }

    public final String getRequire() {
        return this.require;
    }

    public final void setInvolveLive(int i) {
        this.involveLive = i;
    }

    public final void setOn(String str) {
        this.on = str;
    }

    public final void setRequire(String str) {
        this.require = str;
    }
}
