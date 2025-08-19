package com.ss.android.ugc.aweme.im.service;

import X.C1838190xpG;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class CreateGroupChatData {
    public static final C1838190xpG Companion = new Object() { // from class: X.0xpG
    };
    public Bundle extra = new Bundle();
    public int status;

    public final Bundle getExtra() {
        return this.extra;
    }

    public final int getStatus() {
        return this.status;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final void setExtra(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<set-?>");
        this.extra = bundle;
    }
}
