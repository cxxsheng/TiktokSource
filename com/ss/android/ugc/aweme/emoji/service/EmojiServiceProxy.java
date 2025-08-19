package com.ss.android.ugc.aweme.emoji.service;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class EmojiServiceProxy {
    static {
        new EmojiServiceProxy();
    }

    @JvmStatic
    public static final IEmojiService get() {
        IEmojiService iEmojiServiceLJJJJI = EmojiServiceImpl.LJJJJI();
        Intrinsics.checkNotNullExpressionValue(iEmojiServiceLJJJJI, "getService(...)");
        return iEmojiServiceLJJJJI;
    }
}
