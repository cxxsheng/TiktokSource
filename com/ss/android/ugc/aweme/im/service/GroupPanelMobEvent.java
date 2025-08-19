package com.ss.android.ugc.aweme.im.service;

import java.util.HashMap;

/* loaded from: classes31.dex */
public final class GroupPanelMobEvent {
    public String enterFrom;
    public String enterMethod;
    public HashMap<String, String> ext;

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final HashMap<String, String> getExt() {
        return this.ext;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setExt(HashMap<String, String> map) {
        this.ext = map;
    }
}
