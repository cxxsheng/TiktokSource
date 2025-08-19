package com.ss.android.ugc.aweme.openplatform.share;

import X.C0LFF;
import X.C0LGR;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ShareException extends Exception {
    public static final C0LGR Companion = new Object() { // from class: X.0LGR
    };
    public final int code;
    public final C0LFF shareData;

    public final int getCode() {
        return this.code;
    }

    public final C0LFF getShareData() {
        return this.shareData;
    }

    public ShareException(int i, C0LFF shareData) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        this.code = i;
        this.shareData = shareData;
    }
}
