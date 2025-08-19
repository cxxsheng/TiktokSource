package com.bytedance.ies.ugc.aweme.evil.lifecycle;

import X.C1868690ycS;
import X.C1868710ycU;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public abstract class Lifecycle {
    public Lifecycle() {
        new AtomicReference();
    }

    public enum Event {
        ON_LOAD,
        ON_SHOW,
        ON_HIDE,
        ON_OFFLOAD,
        ON_ANY;

        public static final C1868710ycU Companion = new Object() { // from class: X.0ycU
        };

        public final State getTargetState() {
            int i = C1868690ycS.LIZ[ordinal()];
            if (i != 1 && i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return State.UNLOADED;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this);
                    sb.append(" has no target state");
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
                return State.SHOWED;
            }
            return State.LOADED;
        }
    }

    public enum State {
        UNLOADED,
        INITIALIZED,
        LOADED,
        SHOWED;

        public final boolean isAtLeast(State state) {
            Intrinsics.checkNotNullParameter(state, "state");
            if (compareTo(state) >= 0) {
                return true;
            }
            return false;
        }
    }
}
