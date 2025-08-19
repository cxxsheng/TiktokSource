package com.ss.android.ugc.aweme.im.ecom.ui;

import android.app.Activity;
import android.view.View;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class EnterEcomMessageListParams implements Serializable {
    public transient Activity a;
    public transient View b;
    public String conversationId;
    public String from;
    public String keys;
    public boolean pureUi;

    public final Activity getActivity() {
        return this.a;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getFrom() {
        return this.from;
    }

    public final String getKeys() {
        return this.keys;
    }

    public final boolean getPureUi() {
        return this.pureUi;
    }

    public final View getView() {
        return this.b;
    }

    public final void setConversationId(String str) {
        this.conversationId = str;
    }

    public final void setPureUi(boolean z) {
        this.pureUi = z;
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

    public final void setKeys(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.keys = str;
    }

    public EnterEcomMessageListParams(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.from = "";
        this.keys = "";
    }
}
