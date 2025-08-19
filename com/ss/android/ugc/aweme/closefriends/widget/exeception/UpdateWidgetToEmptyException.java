package com.ss.android.ugc.aweme.closefriends.widget.exeception;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class UpdateWidgetToEmptyException extends CloseFriendsWidgetException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateWidgetToEmptyException(String message, Throwable th) {
        super(message, th);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
