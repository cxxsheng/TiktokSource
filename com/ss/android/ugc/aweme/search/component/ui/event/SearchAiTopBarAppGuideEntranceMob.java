package com.ss.android.ugc.aweme.search.component.ui.event;

import com.ss.android.ugc.aweme.search.component.ui.event.SearchAiTopBarAppGuideEntranceMob;
import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class SearchAiTopBarAppGuideEntranceMob<T extends SearchAiTopBarAppGuideEntranceMob<T>> extends BaseSearchMobEvent<T> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAiTopBarAppGuideEntranceMob(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public final void LJLJL(Integer num) {
        LJJI(Constants.APP_ID, String.valueOf(num));
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.SearchAiTopBarAppGuideEntranceMob");
    }
}
