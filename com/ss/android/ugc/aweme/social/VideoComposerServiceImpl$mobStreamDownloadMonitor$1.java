package com.ss.android.ugc.aweme.social;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes5.dex */
public final class VideoComposerServiceImpl$mobStreamDownloadMonitor$1 extends Lambda implements Function1<EventMapBuilder, Unit> {
    public final /* synthetic */ int $errorType;
    public final /* synthetic */ boolean $isSuccess;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoComposerServiceImpl$mobStreamDownloadMonitor$1(boolean z, int i) {
        super(1);
        this.$isSuccess = z;
        this.$errorType = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
        EventMapBuilder creativeMobEvent = eventMapBuilder;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("isSuccess", this.$isSuccess ? 1 : 0);
        creativeMobEvent.appendParam(PushMessageHelper.ERROR_TYPE, this.$errorType);
        return Unit.INSTANCE;
    }
}
