package com.ss.android.ugc.aweme.tools.moment.smartvideo.custom;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes9.dex */
public final class UploadLoadingViewModel$mobResultCount$1 extends Lambda implements Function1<EventMapBuilder, Unit> {
    public final /* synthetic */ int $count;
    public final /* synthetic */ String $errorMsg;
    public final /* synthetic */ int $status;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadLoadingViewModel$mobResultCount$1(int i, int i2, String str) {
        super(1);
        this.$status = i;
        this.$count = i2;
        this.$errorMsg = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
        EventMapBuilder creativeMobEvent = eventMapBuilder;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", this.$status);
        creativeMobEvent.appendParam("count", this.$count);
        creativeMobEvent.appendParam("error_msg", this.$errorMsg);
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, "cutsame");
        return Unit.INSTANCE;
    }
}
