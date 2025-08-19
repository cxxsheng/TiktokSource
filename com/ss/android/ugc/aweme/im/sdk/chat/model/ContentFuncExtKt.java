package com.ss.android.ugc.aweme.im.sdk.chat.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ContentFuncExtKt {
    public static final boolean isLongArticle(ShareAwemeContent shareAwemeContent) {
        Intrinsics.checkNotNullParameter(shareAwemeContent, "<this>");
        if (shareAwemeContent.awemeType == 163) {
            return true;
        }
        return false;
    }
}
