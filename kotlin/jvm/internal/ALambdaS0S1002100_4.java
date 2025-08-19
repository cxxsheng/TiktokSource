package kotlin.jvm.internal;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes45.dex */
public class ALambdaS0S1002100_4 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public int i2;
    public long j3;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1002100_4 aLambdaS0S1002100_4, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", 0);
        creativeMobEvent.appendParam("duration", aLambdaS0S1002100_4.j3);
        creativeMobEvent.appendParam("count", aLambdaS0S1002100_4.i1);
        creativeMobEvent.appendParam("type", aLambdaS0S1002100_4.i2);
        creativeMobEvent.appendParam("album_id", aLambdaS0S1002100_4.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1002100_4 aLambdaS0S1002100_4, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS0S1002100_4.j3);
        creativeMobEvent.appendParam("result_count", aLambdaS0S1002100_4.i1);
        creativeMobEvent.appendParam("index", aLambdaS0S1002100_4.i2);
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, aLambdaS0S1002100_4.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1002100_4(long j, int i, int i2, String str, int i3) {
        super(1);
        this.$t = i3;
        this.j3 = j;
        this.i1 = i;
        this.i2 = i2;
        this.s0 = str;
    }
}
