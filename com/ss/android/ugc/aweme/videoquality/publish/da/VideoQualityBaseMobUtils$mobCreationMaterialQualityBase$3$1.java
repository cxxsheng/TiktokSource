package com.ss.android.ugc.aweme.videoquality.publish.da;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class VideoQualityBaseMobUtils$mobCreationMaterialQualityBase$3$1 extends AdaptedFunctionReference implements Function2<String, Object, Unit> {
    public VideoQualityBaseMobUtils$mobCreationMaterialQualityBase$3$1(Object obj) {
        super(2, obj, Map.class, "put", "put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 8);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, Object obj) {
        invoke2(str, obj);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0, Object obj) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((Map) this.receiver).put(p0, obj);
    }
}
