package com.ss.android.ugc.aweme.external.ability;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public /* synthetic */ class OpenPhotoNextServiceImpl$gotoMusicShare$checkResultListener$2 extends FunctionReferenceImpl implements Function1<InternalCheckErrResult, Integer> {
    public OpenPhotoNextServiceImpl$gotoMusicShare$checkResultListener$2(Object obj) {
        super(1, obj, OpenPhotoNextServiceImpl.class, "errCodeConverter", "errCodeConverter(Lcom/ss/android/ugc/aweme/external/ability/InternalCheckErrResult;)I", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Integer invoke(InternalCheckErrResult p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        return Integer.valueOf(OpenPhotoNextServiceImpl.LIZ(p0));
    }
}
