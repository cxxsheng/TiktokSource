package com.ss.android.ugc.aweme.search.component.ui.event;

import com.ss.android.ugc.aweme.search.component.ui.event.AiInputButtonEvent;
import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class AiInputButtonEvent<T extends AiInputButtonEvent<T>> extends BaseSearchMobEvent<T> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiInputButtonEvent(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public final void LJLJLJ(String str) {
        LJJI("ai_search_model", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.AiInputButtonEvent");
    }

    public final void LJLJLLL(String str) {
        LJJI("button_position", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.AiInputButtonEvent");
    }

    public final void LJLL(String str) {
        LJJI("button_type", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.AiInputButtonEvent");
    }

    public final void LJLJL(Boolean bool) {
        String string;
        if (bool != null) {
            string = bool.toString();
        } else {
            string = null;
        }
        LJJI("ai_search_is_deep_mode", string);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.AiInputButtonEvent");
    }
}
