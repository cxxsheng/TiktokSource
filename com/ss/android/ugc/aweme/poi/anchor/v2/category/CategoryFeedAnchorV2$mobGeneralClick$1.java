package com.ss.android.ugc.aweme.poi.anchor.v2.category;

import X.C207688168t;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final /* synthetic */ class CategoryFeedAnchorV2$mobGeneralClick$1 extends AdaptedFunctionReference implements Function2<String, Object, Unit> {
    public CategoryFeedAnchorV2$mobGeneralClick$1(Object obj) {
        super(2, obj, C207688168t.class, "with", "with(Ljava/lang/String;Ljava/lang/Object;)Lcom/bytedance/event/tag/core/EventTag;", 8);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, Object obj) {
        invoke2(str, obj);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0, Object obj) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((C207688168t) this.receiver).LJI(obj, p0);
    }
}
