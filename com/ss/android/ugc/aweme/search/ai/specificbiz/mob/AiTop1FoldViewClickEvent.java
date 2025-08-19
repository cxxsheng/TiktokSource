package com.ss.android.ugc.aweme.search.ai.specificbiz.mob;

import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiTop1FoldViewClickEvent extends AiTop1FoldViewEvent<AiTop1FoldViewClickEvent> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiTop1FoldViewClickEvent(FeedStructModel top1Struct, String str) {
        super("search_result_click", top1Struct, str);
        Intrinsics.checkNotNullParameter(top1Struct, "top1Struct");
    }
}
