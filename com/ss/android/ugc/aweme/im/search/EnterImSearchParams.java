package com.ss.android.ugc.aweme.im.search;

import android.app.Activity;
import android.view.View;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class EnterImSearchParams implements Serializable {
    public transient Activity a;
    public transient View b;
    public String conversationId;
    public String from;
    public String hint;
    public boolean isFromFamiliar;
    public String keys;
    public boolean needAnim;
    public boolean pureUi;
    public int type;

    public final Activity getActivity() {
        return this.a;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getFrom() {
        return this.from;
    }

    public final String getHint() {
        return this.hint;
    }

    public final String getKeys() {
        return this.keys;
    }

    public final boolean getNeedAnim() {
        return this.needAnim;
    }

    public final boolean getPureUi() {
        return this.pureUi;
    }

    public final int getType() {
        return this.type;
    }

    public final View getView() {
        return this.b;
    }

    public final boolean isFromFamiliar() {
        return this.isFromFamiliar;
    }

    public final void setConversationId(String str) {
        this.conversationId = str;
    }

    public final void setFromFamiliar(boolean z) {
        this.isFromFamiliar = z;
    }

    public final void setNeedAnim(boolean z) {
        this.needAnim = z;
    }

    public final void setPureUi(boolean z) {
        this.pureUi = z;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setView(View view) {
        this.b = view;
    }

    public final void setActivity(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<set-?>");
        this.a = activity;
    }

    public final void setFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.from = str;
    }

    public final void setHint(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.hint = str;
    }

    public final void setKeys(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.keys = str;
    }

    public EnterImSearchParams(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.from = "";
        this.keys = "";
        this.hint = "";
    }
}
