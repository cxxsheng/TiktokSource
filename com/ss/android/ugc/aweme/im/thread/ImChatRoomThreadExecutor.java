package com.ss.android.ugc.aweme.im.thread;

import java.util.LinkedList;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ImChatRoomThreadExecutor implements Executor {
    public final LinkedList<Runnable> a = new LinkedList<>();

    public ImChatRoomThreadExecutor() {
        new ALambdaS872S0100000_41(this, 187);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable command) {
        Intrinsics.checkNotNullParameter(command, "command");
        ImThreadManager.LIZ().execute(command);
    }
}
