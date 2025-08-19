package com.ss.android.ugc.bytex.pthread.base.convergence.hook;

/* loaded from: classes21.dex */
public interface IThreadProxyProvider {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    IThreadProxy getProxy();

    boolean isEnable();

    void setEnable(int i);

    void setPriorityAffinity(int i);
}
