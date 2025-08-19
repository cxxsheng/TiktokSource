package com.ss.android.ugc.aweme.services.superentrance;

/* loaded from: classes22.dex */
public final class SuperEntranceEvent {
    public static final Companion Companion = new Companion();
    public String iconUrl;
    public boolean show;
    public String tipText;
    public int type;

    public static final class Companion {
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final boolean getShow() {
        return this.show;
    }

    public final String getTipText() {
        return this.tipText;
    }

    public final int getType() {
        return this.type;
    }

    public final void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public final void setShow(boolean z) {
        this.show = z;
    }

    public final void setTipText(String str) {
        this.tipText = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public SuperEntranceEvent(int i, boolean z) {
        this.type = i;
        this.show = z;
    }
}
