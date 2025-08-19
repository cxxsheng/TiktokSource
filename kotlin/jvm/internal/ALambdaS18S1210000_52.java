package kotlin.jvm.internal;

import android.content.Context;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.memories.MemoriesEditMob;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes49.dex */
public class ALambdaS18S1210000_52 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS18S1210000_52 aLambdaS18S1210000_52, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        MemoriesEditMob.LIZ(creativeMobEvent, (CreationData) aLambdaS18S1210000_52.l2, (Context) aLambdaS18S1210000_52.l1);
        if (aLambdaS18S1210000_52.z3) {
            creativeMobEvent.appendParam("sync_mode", "sync_on");
        } else {
            creativeMobEvent.appendParam("sync_mode", "sync_off");
        }
        String str = aLambdaS18S1210000_52.s0;
        if (str != null) {
            creativeMobEvent.appendParam("mv_id", str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS18S1210000_52 aLambdaS18S1210000_52, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        MemoriesEditMob.LIZ(creativeMobEvent, (CreationData) aLambdaS18S1210000_52.l2, (Context) aLambdaS18S1210000_52.l1);
        if (aLambdaS18S1210000_52.z3) {
            creativeMobEvent.appendParam("sync_mode", "sync_on");
        } else {
            creativeMobEvent.appendParam("sync_mode", "sync_off");
        }
        String str = aLambdaS18S1210000_52.s0;
        if (str != null) {
            creativeMobEvent.appendParam("mv_id", str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS18S1210000_52 aLambdaS18S1210000_52, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        MemoriesEditMob.LIZ(creativeMobEvent, (CreationData) aLambdaS18S1210000_52.l2, (Context) aLambdaS18S1210000_52.l1);
        if (aLambdaS18S1210000_52.z3) {
            creativeMobEvent.appendParam("sync_mode", "sync_on");
        } else {
            creativeMobEvent.appendParam("sync_mode", "sync_off");
        }
        String str = aLambdaS18S1210000_52.s0;
        if (str != null) {
            creativeMobEvent.appendParam("mv_id", str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS18S1210000_52 aLambdaS18S1210000_52, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        MemoriesEditMob.LIZ(creativeMobEvent, (CreationData) aLambdaS18S1210000_52.l2, (Context) aLambdaS18S1210000_52.l1);
        creativeMobEvent.appendParam("action_type", "cancel");
        if (aLambdaS18S1210000_52.z3) {
            creativeMobEvent.appendParam("sync_mode", "sync_on");
        } else {
            creativeMobEvent.appendParam("sync_mode", "sync_off");
        }
        String str = aLambdaS18S1210000_52.s0;
        if (str != null) {
            creativeMobEvent.appendParam("mv_id", str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS18S1210000_52 aLambdaS18S1210000_52, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        MemoriesEditMob.LIZ(creativeMobEvent, (CreationData) aLambdaS18S1210000_52.l2, (Context) aLambdaS18S1210000_52.l1);
        creativeMobEvent.appendParam("action_type", "confirm");
        if (aLambdaS18S1210000_52.z3) {
            creativeMobEvent.appendParam("sync_mode", "sync_on");
        } else {
            creativeMobEvent.appendParam("sync_mode", "sync_off");
        }
        String str = aLambdaS18S1210000_52.s0;
        if (str != null) {
            creativeMobEvent.appendParam("mv_id", str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS18S1210000_52 aLambdaS18S1210000_52, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        MemoriesEditMob.LIZ(creativeMobEvent, (CreationData) aLambdaS18S1210000_52.l2, (Context) aLambdaS18S1210000_52.l1);
        if (aLambdaS18S1210000_52.z3) {
            creativeMobEvent.appendParam("sync_mode", "sync_on");
        } else {
            creativeMobEvent.appendParam("sync_mode", "sync_off");
        }
        String str = aLambdaS18S1210000_52.s0;
        if (str != null) {
            creativeMobEvent.appendParam("mv_id", str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS18S1210000_52 aLambdaS18S1210000_52, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        MemoriesEditMob.LIZ(creativeMobEvent, (CreationData) aLambdaS18S1210000_52.l2, (Context) aLambdaS18S1210000_52.l1);
        if (aLambdaS18S1210000_52.z3) {
            creativeMobEvent.appendParam("sync_mode", "sync_on");
        } else {
            creativeMobEvent.appendParam("sync_mode", "sync_off");
        }
        String str = aLambdaS18S1210000_52.s0;
        if (str != null) {
            creativeMobEvent.appendParam("mv_id", str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS18S1210000_52 aLambdaS18S1210000_52, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        MemoriesEditMob.LIZ(creativeMobEvent, (CreationData) aLambdaS18S1210000_52.l2, (Context) aLambdaS18S1210000_52.l1);
        if (aLambdaS18S1210000_52.z3) {
            creativeMobEvent.appendParam("sync_mode", "sync_on");
        } else {
            creativeMobEvent.appendParam("sync_mode", "sync_off");
        }
        String str = aLambdaS18S1210000_52.s0;
        if (str != null) {
            creativeMobEvent.appendParam("mv_id", str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS18S1210000_52 aLambdaS18S1210000_52, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        MemoriesEditMob.LIZ(creativeMobEvent, (CreationData) aLambdaS18S1210000_52.l2, (Context) aLambdaS18S1210000_52.l1);
        if (aLambdaS18S1210000_52.z3) {
            creativeMobEvent.appendParam("sync_mode", "sync_on");
        } else {
            creativeMobEvent.appendParam("sync_mode", "sync_off");
        }
        String str = aLambdaS18S1210000_52.s0;
        if (str != null) {
            creativeMobEvent.appendParam("mv_id", str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS18S1210000_52 aLambdaS18S1210000_52, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        MemoriesEditMob.LIZ(creativeMobEvent, (CreationData) aLambdaS18S1210000_52.l2, (Context) aLambdaS18S1210000_52.l1);
        if (aLambdaS18S1210000_52.z3) {
            creativeMobEvent.appendParam("sync_mode", "sync_on");
        } else {
            creativeMobEvent.appendParam("sync_mode", "sync_off");
        }
        String str = aLambdaS18S1210000_52.s0;
        if (str != null) {
            creativeMobEvent.appendParam("mv_id", str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS18S1210000_52 aLambdaS18S1210000_52, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        MemoriesEditMob.LIZ(creativeMobEvent, (CreationData) aLambdaS18S1210000_52.l2, (Context) aLambdaS18S1210000_52.l1);
        if (aLambdaS18S1210000_52.z3) {
            creativeMobEvent.appendParam("sync_mode", "sync_on");
        } else {
            creativeMobEvent.appendParam("sync_mode", "sync_off");
        }
        String str = aLambdaS18S1210000_52.s0;
        if (str != null) {
            creativeMobEvent.appendParam("mv_id", str);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S1210000_52(CreationData creationData, Context context, boolean z, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = creationData;
        this.l1 = context;
        this.z3 = z;
        this.s0 = str;
    }
}
