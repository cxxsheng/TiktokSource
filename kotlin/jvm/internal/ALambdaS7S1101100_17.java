package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.sticker.text.CoverEffectTextMob;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ALambdaS7S1101100_17 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public long j3;
    public Object l1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS7S1101100_17 aLambdaS7S1101100_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLJIILIIL = ((CoverEffectTextMob) aLambdaS7S1101100_17.l1).LJIILIIL();
        eventMapBuilderLJIILIIL.appendParam("rank", aLambdaS7S1101100_17.i2);
        eventMapBuilderLJIILIIL.appendParam(MiPushMessage.KEY_TITLE, aLambdaS7S1101100_17.s0);
        eventMapBuilderLJIILIIL.appendParam("title_id", aLambdaS7S1101100_17.j3);
        if (aLambdaS7S1101100_17.i2 == 0) {
            eventMapBuilderLJIILIIL.appendParam("title_source", "default");
        } else {
            eventMapBuilderLJIILIIL.appendParam("title_source", "recommend");
        }
        creativeMobEvent.appendParam(eventMapBuilderLJIILIIL.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS7S1101100_17 aLambdaS7S1101100_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLJIILIIL = ((CoverEffectTextMob) aLambdaS7S1101100_17.l1).LJIILIIL();
        eventMapBuilderLJIILIIL.appendParam("rank", aLambdaS7S1101100_17.i2);
        eventMapBuilderLJIILIIL.appendParam(MiPushMessage.KEY_TITLE, aLambdaS7S1101100_17.s0);
        eventMapBuilderLJIILIIL.appendParam("title_id", aLambdaS7S1101100_17.j3);
        if (aLambdaS7S1101100_17.i2 == 0) {
            eventMapBuilderLJIILIIL.appendParam("title_source", "default");
        } else {
            eventMapBuilderLJIILIIL.appendParam("title_source", "recommend");
        }
        creativeMobEvent.appendParam(eventMapBuilderLJIILIIL.builder());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S1101100_17(CoverEffectTextMob coverEffectTextMob, int i, String str, long j, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = coverEffectTextMob;
        this.i2 = i;
        this.s0 = str;
        this.j3 = j;
    }
}
