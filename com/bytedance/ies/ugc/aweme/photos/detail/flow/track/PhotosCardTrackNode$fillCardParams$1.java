package com.bytedance.ies.ugc.aweme.photos.detail.flow.track;

import X.C03B7;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final /* synthetic */ class PhotosCardTrackNode$fillCardParams$1 extends AdaptedFunctionReference implements Function2<String, Object, Boolean> {
    public PhotosCardTrackNode$fillCardParams$1(Object obj) {
        super(2, obj, C03B7.class, "put", "put(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Z)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Boolean invoke(String p0, Object obj) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(((C03B7) this.receiver).LIZJ(obj, p0, false, "default"));
    }
}
