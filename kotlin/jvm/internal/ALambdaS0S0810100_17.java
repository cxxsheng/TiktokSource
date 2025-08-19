package kotlin.jvm.internal;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.tools.infini.core.undo.UndoRedoComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public class ALambdaS0S0810100_17 extends Lambda implements Function1 {
    public final int $t;
    public long j9;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public boolean z8;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0810100_17 aLambdaS0S0810100_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ((UndoRedoComponent) aLambdaS0S0810100_17.l7).s0(creativeMobEvent);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        creativeMobEvent.appendParam("duration", jElapsedRealtime - aLambdaS0S0810100_17.j9);
        creativeMobEvent.appendParam("t_touch_start", aLambdaS0S0810100_17.j9);
        creativeMobEvent.appendParam("t_touch_end", jElapsedRealtime);
        UndoRedoComponent undoRedoComponent = (UndoRedoComponent) aLambdaS0S0810100_17.l7;
        boolean z = aLambdaS0S0810100_17.z8;
        undoRedoComponent.getClass();
        creativeMobEvent.appendParam("is_success", z ? 1 : 0);
        UndoRedoComponent undoRedoComponent2 = (UndoRedoComponent) aLambdaS0S0810100_17.l7;
        boolean z2 = ((Ref.BooleanRef) aLambdaS0S0810100_17.l4).element;
        undoRedoComponent2.getClass();
        creativeMobEvent.appendParam("is_editor_success", z2 ? 1 : 0);
        creativeMobEvent.appendParam("before_action_duration", ((Ref.LongRef) aLambdaS0S0810100_17.l1).element);
        creativeMobEvent.appendParam("before_callback_duration", ((Ref.LongRef) aLambdaS0S0810100_17.l2).element);
        creativeMobEvent.appendParam("after_callback_duration", ((Ref.LongRef) aLambdaS0S0810100_17.l0).element);
        creativeMobEvent.appendParam("core_action_duration", ((Ref.LongRef) aLambdaS0S0810100_17.l3).element);
        creativeMobEvent.appendParam("processed_callback_duration", ((Ref.LongRef) aLambdaS0S0810100_17.l5).element);
        creativeMobEvent.appendParam("seek_time_duration", ((Ref.LongRef) aLambdaS0S0810100_17.l6).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0810100_17 aLambdaS0S0810100_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ((UndoRedoComponent) aLambdaS0S0810100_17.l7).s0(creativeMobEvent);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        creativeMobEvent.appendParam("duration", jElapsedRealtime - aLambdaS0S0810100_17.j9);
        creativeMobEvent.appendParam("t_touch_start", aLambdaS0S0810100_17.j9);
        creativeMobEvent.appendParam("t_touch_end", jElapsedRealtime);
        UndoRedoComponent undoRedoComponent = (UndoRedoComponent) aLambdaS0S0810100_17.l7;
        boolean z = aLambdaS0S0810100_17.z8;
        undoRedoComponent.getClass();
        creativeMobEvent.appendParam("is_success", z ? 1 : 0);
        UndoRedoComponent undoRedoComponent2 = (UndoRedoComponent) aLambdaS0S0810100_17.l7;
        boolean z2 = ((Ref.BooleanRef) aLambdaS0S0810100_17.l4).element;
        undoRedoComponent2.getClass();
        creativeMobEvent.appendParam("is_editor_success", z2 ? 1 : 0);
        creativeMobEvent.appendParam("before_action_duration", ((Ref.LongRef) aLambdaS0S0810100_17.l1).element);
        creativeMobEvent.appendParam("before_callback_duration", ((Ref.LongRef) aLambdaS0S0810100_17.l2).element);
        creativeMobEvent.appendParam("after_callback_duration", ((Ref.LongRef) aLambdaS0S0810100_17.l0).element);
        creativeMobEvent.appendParam("core_action_duration", ((Ref.LongRef) aLambdaS0S0810100_17.l3).element);
        creativeMobEvent.appendParam("processed_callback_duration", ((Ref.LongRef) aLambdaS0S0810100_17.l5).element);
        creativeMobEvent.appendParam("seek_time_duration", ((Ref.LongRef) aLambdaS0S0810100_17.l6).element);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0810100_17(UndoRedoComponent undoRedoComponent, long j, boolean z, Ref.BooleanRef booleanRef, Ref.LongRef longRef, Ref.LongRef longRef2, Ref.LongRef longRef3, Ref.LongRef longRef4, Ref.LongRef longRef5, Ref.LongRef longRef6, int i) {
        super(1);
        this.$t = i;
        this.l7 = undoRedoComponent;
        this.j9 = j;
        this.z8 = z;
        this.l4 = booleanRef;
        this.l1 = longRef;
        this.l2 = longRef2;
        this.l0 = longRef3;
        this.l3 = longRef4;
        this.l5 = longRef5;
        this.l6 = longRef6;
    }
}
