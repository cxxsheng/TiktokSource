package com.ss.android.ugc.aweme.services.publish.anchor;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes11.dex */
public final class AnchorBusinessIDKt {
    public static final boolean enterFromIsMusicDetailOrTrendsPage(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (!StringsKt__StringsJVMKt.endsWith$default(enterFrom, "music_detail", false, 2, null) && !StringsKt__StringsJVMKt.endsWith$default(enterFrom, "trends_page", false, 2, null)) {
            return false;
        }
        return true;
    }
}
