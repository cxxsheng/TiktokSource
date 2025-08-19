package kotlin.jvm.internal;

import X.C1789860wZJ;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes30.dex */
public class ALambdaS86S1000000_35 extends Lambda implements Function1 {
    public final int $t;
    public String s0;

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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S1000000_35(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS86S1000000_35 aLambdaS86S1000000_35, Object obj) {
        SharedPreferences.Editor edit = (SharedPreferences.Editor) obj;
        Intrinsics.checkNotNullParameter(edit, "$this$edit");
        edit.remove(aLambdaS86S1000000_35.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS86S1000000_35 aLambdaS86S1000000_35, Object obj) {
        Map.Entry it = (Map.Entry) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(((C1789860wZJ) it.getValue()).LIZ.LIZIZ, aLambdaS86S1000000_35.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS86S1000000_35 aLambdaS86S1000000_35, Object obj) {
        Map.Entry it = (Map.Entry) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(((C1789860wZJ) it.getValue()).LIZ.LJ, aLambdaS86S1000000_35.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS86S1000000_35 aLambdaS86S1000000_35, Object obj) {
        Map.Entry it = (Map.Entry) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(((C1789860wZJ) it.getValue()).LIZ.LIZLLL, aLambdaS86S1000000_35.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS86S1000000_35 aLambdaS86S1000000_35, Object obj) {
        Map.Entry it = (Map.Entry) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(((C1789860wZJ) it.getValue()).LIZ.LIZJ, aLambdaS86S1000000_35.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS86S1000000_35 aLambdaS86S1000000_35, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("type", 14);
        creativeMobEvent.appendParam("creation_id", "now_camera");
        creativeMobEvent.appendParam("extra_msg", aLambdaS86S1000000_35.s0);
        creativeMobEvent.appendParam("online", Boolean.TRUE);
        creativeMobEvent.appendParam("camera_type", "tab_moment");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS86S1000000_35 aLambdaS86S1000000_35, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("type", 13);
        creativeMobEvent.appendParam("creation_id", "now_camera");
        creativeMobEvent.appendParam("extra_msg", aLambdaS86S1000000_35.s0);
        creativeMobEvent.appendParam("online", Boolean.TRUE);
        return Unit.INSTANCE;
    }
}
