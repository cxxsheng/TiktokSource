package com.ss.android.ugc.aweme.im.sdk.chat.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class BaseRedEnvelopeContent extends BaseContent {
    public String redEnvelopeTitle = "";

    public final String getRedEnvelopeTitle() {
        return this.redEnvelopeTitle;
    }

    public final void setRedEnvelopeTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.redEnvelopeTitle = str;
    }
}
