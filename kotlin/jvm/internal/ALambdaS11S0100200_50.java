package kotlin.jvm.internal;

import X.C1G45;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.gamora.editor.sticker.read.ReadTextEffectScene;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes47.dex */
public class ALambdaS11S0100200_50 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public long j2;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS11S0100200_50 aLambdaS11S0100200_50, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS11S0100200_50.j2 - aLambdaS11S0100200_50.j1);
        creativeMobEvent.appendParam("ts_click_entrance", aLambdaS11S0100200_50.j1);
        creativeMobEvent.appendParam("ts_show", aLambdaS11S0100200_50.j2);
        creativeMobEvent.appendParam("is_first_enter", ObjectExtKt.toInt(((C1G45) aLambdaS11S0100200_50.l0).p));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS11S0100200_50 aLambdaS11S0100200_50, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS11S0100200_50.j1 - aLambdaS11S0100200_50.j2);
        creativeMobEvent.appendParam("ts_click_entrance", aLambdaS11S0100200_50.j2);
        creativeMobEvent.appendParam("ts_show", aLambdaS11S0100200_50.j1);
        creativeMobEvent.appendParam("is_first_enter", ObjectExtKt.toInt(((ReadTextEffectScene) aLambdaS11S0100200_50.l0).j));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S0100200_50(long j, long j2, C1G45 c1g45, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.j1 = j2;
        this.l0 = c1g45;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S0100200_50(long j, long j2, ReadTextEffectScene readTextEffectScene, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.j2 = j2;
        this.l0 = readTextEffectScene;
    }
}
