package com.bytedance.android.livesdkapi.feed;

/* loaded from: classes52.dex */
public interface ILoadMore {

    public interface ILoadMoreCallback {
        void LIZ(int i, boolean z, boolean z2);

        void onError(Throwable th, boolean z);
    }

    void setLoadMoreCallback(ILoadMoreCallback iLoadMoreCallback);
}
