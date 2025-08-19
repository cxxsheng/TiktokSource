package com.ss.android.ugc.aweme.view;

import X.C091X;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes2.dex */
public /* synthetic */ class RemoteResourceDownloadingPage$Companion$ensureNeedShowLoading$2$2$localPath$1$localPath$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public RemoteResourceDownloadingPage$Companion$ensureNeedShowLoading$2$2$localPath$1$localPath$1(Object obj) {
        super(1, obj, C091X.class, "onProgress", "onProgress(I)V", 0);
    }

    public final void invoke(int i) {
        ((C091X) this.receiver).onProgress(i);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }
}
