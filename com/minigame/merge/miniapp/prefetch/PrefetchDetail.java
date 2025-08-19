package com.minigame.merge.miniapp.prefetch;

/* loaded from: classes4.dex */
public enum PrefetchDetail {
    NO_FILE(-1, "success hit but no file "),
    DEFAULT(0, null),
    PREFETCH_LOADING(1, "prefetch loading"),
    PREFETCH_SUCCESS(2, "prefetch success"),
    PREFETCH_FAIL(3, "prefetch fail");

    public final int detail;
    public String mismatchReason;

    PrefetchDetail(int i, String str) {
        this.detail = i;
        this.mismatchReason = str;
    }
}
