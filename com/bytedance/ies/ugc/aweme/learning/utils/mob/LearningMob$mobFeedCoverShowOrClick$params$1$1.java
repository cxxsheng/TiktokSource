package com.bytedance.ies.ugc.aweme.learning.utils.mob;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* loaded from: classes42.dex */
public /* synthetic */ class LearningMob$mobFeedCoverShowOrClick$params$1$1 extends AdaptedFunctionReference implements Function2<String, String, Unit> {
    public LearningMob$mobFeedCoverShowOrClick$params$1$1(Object obj) {
        super(2, obj, EventMapBuilder.class, "appendParam", "appendParam(Ljava/lang/String;Ljava/lang/String;)Lcom/ss/android/ugc/aweme/app/event/EventMapBuilder;", 8);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String str, String str2) {
        ((EventMapBuilder) this.receiver).appendParam(str, str2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
        invoke2(str, str2);
        return Unit.INSTANCE;
    }
}
