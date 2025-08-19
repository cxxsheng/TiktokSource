package com.ss.android.ugc.aweme.search.ai.specificbiz.mob;

import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiTop1FoldViewShowEvent extends AiTop1FoldViewEvent<AiTop1FoldViewShowEvent> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiTop1FoldViewShowEvent(FeedStructModel top1Struct) {
        super("search_result_show", top1Struct, "click_view_more");
        Intrinsics.checkNotNullParameter(top1Struct, "top1Struct");
    }
}
