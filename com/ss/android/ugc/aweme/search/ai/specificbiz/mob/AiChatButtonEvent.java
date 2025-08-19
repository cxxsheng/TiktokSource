package com.ss.android.ugc.aweme.search.ai.specificbiz.mob;

import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiChatButtonEvent;
import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class AiChatButtonEvent<T extends AiChatButtonEvent<T>> extends BaseSearchMobEvent<T> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiChatButtonEvent(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public final void LJLJL(String str) {
        LJJI("ai_chat_button_position", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiChatButtonEvent");
    }
}
