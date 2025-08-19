package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitorAddParamHelperKt;
import com.ss.android.ugc.aweme.sticker.entrance.RecordStickerEntrancePresenter;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarEffectSlotItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS0S2120100_16 extends Lambda implements Function1 {
    public final int $t;
    public long j5;
    public Object l2;
    public String s0;
    public String s1;
    public boolean z3;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S2120100_16 aLambdaS0S2120100_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("prop_id", aLambdaS0S2120100_16.s0);
        creativeMobEvent.appendParam("is_success", Boolean.valueOf(aLambdaS0S2120100_16.z4));
        creativeMobEvent.appendParam("show_image_origin", ((RecordStickerEntrancePresenter) aLambdaS0S2120100_16.l2).LJIIJ);
        creativeMobEvent.appendParam("is_have_cache", Boolean.valueOf(aLambdaS0S2120100_16.z3));
        creativeMobEvent.appendParam("duration", aLambdaS0S2120100_16.j5);
        creativeMobEvent.appendParam("error_msg", aLambdaS0S2120100_16.s1);
        PerfStepMonitorAddParamHelperKt.LJFF(creativeMobEvent, ((RecordStickerEntrancePresenter) aLambdaS0S2120100_16.l2).LIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S2120100_16 aLambdaS0S2120100_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("prop_id", aLambdaS0S2120100_16.s0);
        creativeMobEvent.appendParam("is_success", Boolean.valueOf(aLambdaS0S2120100_16.z4));
        creativeMobEvent.appendParam("show_image_origin", ((RecordDockBarEffectSlotItem) aLambdaS0S2120100_16.l2).f13991m);
        creativeMobEvent.appendParam("is_have_cache", Boolean.valueOf(aLambdaS0S2120100_16.z3));
        creativeMobEvent.appendParam("duration", aLambdaS0S2120100_16.j5);
        creativeMobEvent.appendParam("error_msg", aLambdaS0S2120100_16.s1);
        PerfStepMonitorAddParamHelperKt.LJFF(creativeMobEvent, ((RecordDockBarEffectSlotItem) aLambdaS0S2120100_16.l2).LJIILLIIL());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2120100_16(String str, boolean z, RecordDockBarEffectSlotItem recordDockBarEffectSlotItem, boolean z2, long j, String str2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.z4 = z;
        this.l2 = recordDockBarEffectSlotItem;
        this.z3 = z2;
        this.j5 = j;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2120100_16(String str, boolean z, RecordStickerEntrancePresenter recordStickerEntrancePresenter, boolean z2, long j, String str2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.z4 = z;
        this.l2 = recordStickerEntrancePresenter;
        this.z3 = z2;
        this.j5 = j;
        this.s1 = str2;
    }
}
