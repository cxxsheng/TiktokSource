package com.ss.android.ugc.aweme.search.component.ui.event;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageEvent;
import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class SearchAiPageEvent<T extends SearchAiPageEvent<T>> extends BaseSearchMobEvent<T> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAiPageEvent(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public final void LJLJL(String str) {
        LJJI("button_type", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageEvent");
    }

    public final void LJLJLLL(String str) {
        LJJI("page_name", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageEvent");
    }

    public final void LJLL(String str) {
        LJJI("pre_search_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageEvent");
    }

    public final void LJLJLJ(String str) {
        if (StringExtKt.isNotNullOrEmpty(str)) {
            str = ProfileManager.VERSION;
        }
        LJJI("is_aladdin", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageEvent");
    }
}
