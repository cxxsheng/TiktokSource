package com.ss.android.ugc.aweme.services.external.ability;

/* loaded from: classes30.dex */
public interface IAVLoaderService {

    public interface ILoaderCallback<T> {
        void finish(T t2);
    }

    void setLoader(ILoaderCallback<Boolean> iLoaderCallback);

    void setLoaderOnly();
}
