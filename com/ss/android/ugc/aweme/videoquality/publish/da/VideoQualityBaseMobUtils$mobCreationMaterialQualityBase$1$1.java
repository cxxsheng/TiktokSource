package com.ss.android.ugc.aweme.videoquality.publish.da;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* loaded from: classes11.dex */
public /* synthetic */ class VideoQualityBaseMobUtils$mobCreationMaterialQualityBase$1$1 extends AdaptedFunctionReference implements Function2<String, Object, Unit> {
    public VideoQualityBaseMobUtils$mobCreationMaterialQualityBase$1$1(Object obj) {
        super(2, obj, EventMapBuilder.class, "appendParam", "appendParam(Ljava/lang/String;Ljava/lang/Object;)Lcom/ss/android/ugc/aweme/app/event/EventMapBuilder;", 8);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, Object obj) {
        invoke2(str, obj);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String str, Object obj) {
        ((EventMapBuilder) this.receiver).appendParam(str, obj);
    }
}
