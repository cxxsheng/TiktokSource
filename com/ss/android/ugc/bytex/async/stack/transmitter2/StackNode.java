package com.ss.android.ugc.bytex.async.stack.transmitter2;

import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes21.dex */
public final class StackNode extends AsyncContext {
    public static final Companion Companion = new Companion();
    public final int depth;
    public final Throwable stack;

    public static final class Companion {
    }

    @Override // com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext
    public int compressTailCount() {
        return 10;
    }

    public final int getDepth() {
        return this.depth;
    }

    public final Throwable getStack() {
        return this.stack;
    }

    @Override // com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext
    public AsyncContext copy() {
        return new StackNode(this.depth, this.stack);
    }

    public StackNode(int i, Throwable th) {
        super("stack");
        this.depth = i;
        this.stack = th;
    }
}
