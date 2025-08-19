package com.ss.android.ugc.aweme.services.social.composer.slabs;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class HashTagSticker extends Sticker {
    public String name = "";

    public final String getName() {
        return this.name;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }
}
