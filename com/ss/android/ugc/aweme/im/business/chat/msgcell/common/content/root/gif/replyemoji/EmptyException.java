package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.replyemoji;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class EmptyException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmptyException(String msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
