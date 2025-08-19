package com.ss.android.ugc.aweme.search.api.mob;

import X.AbstractC20793016Ib;
import com.ss.android.ugc.aweme.search.api.mob.BaseMobEvent;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class BaseMobEvent<T extends BaseMobEvent<T>> extends AbstractC20793016Ib<T> {
    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseMobEvent(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }

    public final T enterFrom(String str) {
        this.LIZJ = str;
        appendCustomParams("enter_from", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.api.mob.BaseMobEvent");
        return this;
    }

    public final T groupId(String str) {
        appendCustomParams("group_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.api.mob.BaseMobEvent");
        return this;
    }

    public final T appendCustomParams(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, String> map = this.LJIILIIL;
        Intrinsics.checkNotNullExpressionValue(map, "getParams(...)");
        ((HashMap) map).put(key, str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.api.mob.BaseMobEvent");
        return this;
    }
}
