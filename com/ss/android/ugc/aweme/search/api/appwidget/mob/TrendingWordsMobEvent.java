package com.ss.android.ugc.aweme.search.api.appwidget.mob;

import com.ss.android.ugc.aweme.search.api.appwidget.mob.TrendingWordsMobEvent;
import com.ss.android.ugc.aweme.search.api.mob.BaseSearchMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class TrendingWordsMobEvent<T extends TrendingWordsMobEvent<T>> extends BaseSearchMobEvent<T> {
    public static final /* synthetic */ int LJIJJ = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrendingWordsMobEvent(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }
}
