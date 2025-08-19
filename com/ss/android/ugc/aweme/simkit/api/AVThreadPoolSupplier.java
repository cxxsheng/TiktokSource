package com.ss.android.ugc.aweme.simkit.api;

import java.util.concurrent.ExecutorService;

/* loaded from: classes36.dex */
public interface AVThreadPoolSupplier {
    public static final AVThreadPoolSupplier DEF = new AVThreadPoolSupplier() { // from class: com.ss.android.ugc.aweme.simkit.api.AVThreadPoolSupplier.1
        @Override // com.ss.android.ugc.aweme.simkit.api.AVThreadPoolSupplier
        public final /* synthetic */ ExecutorService get() {
            return CC.$default$get(this);
        }
    };

    /* renamed from: com.ss.android.ugc.aweme.simkit.api.AVThreadPoolSupplier$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static ExecutorService $default$get(AVThreadPoolSupplier aVThreadPoolSupplier) {
            return null;
        }
    }

    ExecutorService get();
}
