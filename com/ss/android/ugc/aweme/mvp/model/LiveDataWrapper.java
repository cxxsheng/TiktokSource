package com.ss.android.ugc.aweme.mvp.model;

/* loaded from: classes24.dex */
public final class LiveDataWrapper<M> {
    public M LIZ;
    public STATUS LIZIZ;
    public int LIZJ;
    public Throwable LIZLLL;
    public boolean LJ;

    /* loaded from: classes2.dex */
    public enum STATUS {
        INIT,
        SUCCESS,
        ERROR,
        LOADING,
        PROGRESS
    }

    public static <M> LiveDataWrapper<M> LIZJ() {
        LiveDataWrapper<M> liveDataWrapper = new LiveDataWrapper<>();
        liveDataWrapper.LIZIZ = STATUS.LOADING;
        return liveDataWrapper;
    }

    public static <T extends Throwable, M> LiveDataWrapper<M> LIZIZ(T t2) {
        LiveDataWrapper<M> liveDataWrapper = new LiveDataWrapper<>();
        liveDataWrapper.LIZIZ = STATUS.ERROR;
        liveDataWrapper.LIZLLL = t2;
        return liveDataWrapper;
    }

    public static <M> LiveDataWrapper<M> LJ(M m2) {
        LiveDataWrapper<M> liveDataWrapper = new LiveDataWrapper<>();
        liveDataWrapper.LIZIZ = STATUS.SUCCESS;
        liveDataWrapper.LIZ = m2;
        return liveDataWrapper;
    }

    public static <T extends Throwable, M> LiveDataWrapper<M> LIZ(STATUS status, T t2) {
        LiveDataWrapper<M> liveDataWrapper = new LiveDataWrapper<>();
        liveDataWrapper.LIZIZ = status;
        liveDataWrapper.LIZLLL = t2;
        return liveDataWrapper;
    }

    public static <M> LiveDataWrapper<M> LIZLLL(STATUS status, M m2) {
        LiveDataWrapper<M> liveDataWrapper = new LiveDataWrapper<>();
        liveDataWrapper.LIZIZ = status;
        liveDataWrapper.LIZ = m2;
        return liveDataWrapper;
    }
}
