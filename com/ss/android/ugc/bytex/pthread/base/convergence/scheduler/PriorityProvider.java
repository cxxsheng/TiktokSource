package com.ss.android.ugc.bytex.pthread.base.convergence.scheduler;

/* loaded from: classes21.dex */
public interface PriorityProvider {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final int progressive(int i) {
            return i + 5;
        }
    }

    int priorityAffinity();
}
