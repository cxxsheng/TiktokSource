package com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder;

import X.C20182513rI;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public /* synthetic */ class LearningMidVideoCardHolder$playMob$2$1$1 extends AdaptedFunctionReference implements Function2<String, String, Unit> {
    public LearningMidVideoCardHolder$playMob$2$1$1(Object obj) {
        super(2, obj, C20182513rI.class, "appendParams", "appendParams(Ljava/lang/String;Ljava/lang/String;)Lcom/bytedance/ies/ugc/aweme/learning/feed/scrollplay/MediaPlayMob$MobParam;", 8);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
        invoke2(str, str2);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0, String p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        ((C20182513rI) this.receiver).LIZ(p0, p1);
    }
}
