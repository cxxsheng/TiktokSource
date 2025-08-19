package com.ss.android.ugc.aweme.search.component.ui.mob;

import com.ss.android.ugc.aweme.search.component.ui.mob.AiVoiceInputEvent;
import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class AiVoiceInputEvent<T extends AiVoiceInputEvent<T>> extends BaseSearchMobEvent<T> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiVoiceInputEvent(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public final void LJLJL(String str) {
        LJJI("board_type", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.mob.AiVoiceInputEvent");
    }

    public final void LJLJLJ(String str) {
        LJJI("voice_button_position", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.mob.AiVoiceInputEvent");
    }
}
