package com.ss.android.ugc.aweme.search.api.mob;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.search.api.mob.BaseSearchMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class BaseSearchMobEvent<T extends BaseSearchMobEvent<T>> extends BaseMobEvent<T> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseSearchMobEvent(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }

    public final void LJIL(String str) {
        appendCustomParams("search_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.api.mob.BaseSearchMobEvent");
    }

    public final void LJJ(String str) {
        appendCustomParams("search_result_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.api.mob.BaseSearchMobEvent");
    }

    public final void LJJI(String str) {
        appendCustomParams("search_type", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.api.mob.BaseSearchMobEvent");
    }

    public final T imprId(String str) {
        appendCustomParams("impr_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.api.mob.BaseSearchMobEvent");
        return this;
    }

    public final T rank(Integer num) {
        appendCustomParams("rank", String.valueOf(num));
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.api.mob.BaseSearchMobEvent");
        return this;
    }

    public final T searchKeyword(String str) {
        appendCustomParams("search_keyword", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.api.mob.BaseSearchMobEvent");
        return this;
    }

    public final void LJIJJLI(boolean z) {
        String str;
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        appendCustomParams("is_fullscreen", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.api.mob.BaseSearchMobEvent");
    }
}
