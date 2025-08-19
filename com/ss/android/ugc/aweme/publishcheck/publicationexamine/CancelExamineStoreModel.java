package com.ss.android.ugc.aweme.publishcheck.publicationexamine;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CancelExamineStoreModel {
    public final String cancelToken;
    public final String creationId;

    public final String getCancelToken() {
        return this.cancelToken;
    }

    public final String getCreationId() {
        return this.creationId;
    }

    public CancelExamineStoreModel(String str, String cancelToken) {
        Intrinsics.checkNotNullParameter(cancelToken, "cancelToken");
        this.creationId = str;
        this.cancelToken = cancelToken;
    }
}
