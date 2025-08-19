package com.ss.android.ugc.aweme.familiar;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class EditButtonConfig extends BasicButtonConfig {
    public EditActionHook actionHook;
    public String text;

    public final EditActionHook getActionHook() {
        return this.actionHook;
    }

    public final String getText() {
        return this.text;
    }

    public final void setActionHook(EditActionHook editActionHook) {
        this.actionHook = editActionHook;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void actionHook(Function2<Object, Object, Unit> hook) {
        Intrinsics.checkNotNullParameter(hook, "hook");
        EditActionHook editActionHook = new EditActionHook();
        editActionHook.setHook(hook);
        this.actionHook = editActionHook;
    }
}
