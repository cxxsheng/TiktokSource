package com.ss.android.ugc.aweme.view;

import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes45.dex */
public final class RemoteResourceDownloadingPageKt {
    public static final <T> void LIZ(MutableSharedFlow<T> mutableSharedFlow, T t2) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain().getImmediate(), null, new RemoteResourceDownloadingPageKt$sendValue$1(mutableSharedFlow, t2, null), 2, null);
    }
}
