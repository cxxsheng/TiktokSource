package dmt.av.video.task;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class PrefetchEffectModelTask$mobPreFetchEffectModel$1 extends Lambda implements Function1<EventMapBuilder, Unit> {
    public final /* synthetic */ long $duration;
    public final /* synthetic */ String $errorCode;
    public final /* synthetic */ String $errorMsg;
    public final /* synthetic */ int $isSuccess;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrefetchEffectModelTask$mobPreFetchEffectModel$1(int i, long j, String str, String str2) {
        super(1);
        this.$isSuccess = i;
        this.$duration = j;
        this.$errorMsg = str;
        this.$errorCode = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
        EventMapBuilder creativeMobEvent = eventMapBuilder;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("is_success", this.$isSuccess);
        creativeMobEvent.appendParam("duration", this.$duration);
        creativeMobEvent.appendParam("error_msg", this.$errorMsg);
        creativeMobEvent.appendParam("error_code", this.$errorCode);
        return Unit.INSTANCE;
    }
}
