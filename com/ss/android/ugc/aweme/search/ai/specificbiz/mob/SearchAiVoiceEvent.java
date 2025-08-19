package com.ss.android.ugc.aweme.search.ai.specificbiz.mob;

import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiVoiceEvent;
import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class SearchAiVoiceEvent<T extends SearchAiVoiceEvent<T>> extends BaseSearchMobEvent<T> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAiVoiceEvent(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public final void LJLJL(String str) {
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(str)) {
            LJJI("voice_scene", str);
        } else {
            LJJI("voice_scene", "default");
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiVoiceEvent");
    }
}
