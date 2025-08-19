package com.bytedance.android.livesdkapi.feed;

import X.C0AOG;
import java.util.List;

/* loaded from: classes5.dex */
public interface FeedLoadingCallback {
    void onFailed(Throwable th);

    void onSuccess(List<C0AOG> list, boolean z, String str);
}
