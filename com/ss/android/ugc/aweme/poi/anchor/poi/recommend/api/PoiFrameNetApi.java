package com.ss.android.ugc.aweme.poi.anchor.poi.recommend.api;

import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes2.dex */
public final class PoiFrameNetApi {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1333));

    public static Observable LIZ(String str) {
        return ((API) LIZ.getValue()).getUploadConfig(str);
    }

    public static Observable LIZIZ(String str, String str2) {
        return ((API) LIZ.getValue()).sendPoiFrameResult(str, str2);
    }
}
