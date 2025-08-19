package com.ss.android.ugc.aweme.viewmodel;

import com.ss.android.ugc.aweme.profile.model.NewUserCount;

/* loaded from: classes13.dex */
public final class Resource<T> {
    public final Status LIZ;
    public final T LIZIZ;

    public enum Status {
        SUCCESS,
        ERROR,
        LOADING
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Resource(Status status, NewUserCount newUserCount) {
        this.LIZ = status;
        this.LIZIZ = newUserCount;
    }
}
