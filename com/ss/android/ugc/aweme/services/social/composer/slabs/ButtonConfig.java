package com.ss.android.ugc.aweme.services.social.composer.slabs;

/* loaded from: classes50.dex */
public abstract class ButtonConfig extends BasicButtonConfig {
    public ActionHook actionHook;
    public String text;

    public final ActionHook getActionHook() {
        return this.actionHook;
    }

    public final String getText() {
        return this.text;
    }

    public final void setActionHook(ActionHook actionHook) {
        this.actionHook = actionHook;
    }

    public final void setText(String str) {
        this.text = str;
    }
}
