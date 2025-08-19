package com.bytedance.android.shopping.anchorv3.track;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes53.dex */
public final class AnchorV3TrackerHelper$postEvent$2 extends Lambda implements Function1<BaseMetricsEvent, Unit> {
    public AnchorV3TrackerHelper$postEvent$2() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(BaseMetricsEvent baseMetricsEvent) {
        baseMetricsEvent.newPost();
        return Unit.INSTANCE;
    }
}
