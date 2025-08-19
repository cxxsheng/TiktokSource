package com.ss.android.ugc.aweme.services.social.memories.sharememories;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public interface IMemoryLoadCallback {

    public static final class DefaultImpls {
        public static void onEmpty(IMemoryLoadCallback iMemoryLoadCallback) {
        }

        public static void onError(IMemoryLoadCallback iMemoryLoadCallback, Throwable e) {
            Intrinsics.checkNotNullParameter(e, "e");
        }

        public static void onResult(IMemoryLoadCallback iMemoryLoadCallback, List<? extends Memory> result) {
            Intrinsics.checkNotNullParameter(result, "result");
        }
    }

    void onEmpty();

    void onError(Throwable th);

    void onResult(List<? extends Memory> list);
}
