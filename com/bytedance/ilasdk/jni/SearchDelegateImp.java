package com.bytedance.ilasdk.jni;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public abstract class SearchDelegateImp extends SearchDelegate {
    public abstract void onProgress(SearchResultEx searchResultEx);

    @Override // com.bytedance.ilasdk.jni.SearchDelegate
    public void SearchCallback(SearchResultEx origin_result) {
        Intrinsics.checkNotNullParameter(origin_result, "origin_result");
        onProgress(origin_result);
    }
}
