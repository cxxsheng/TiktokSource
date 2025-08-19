package kotlin.jvm.internal;

import X.C0GFD;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS1S0211000_9 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0211000_9 aLambdaS1S0211000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("count", aLambdaS1S0211000_9.i3);
        creativeMobEvent.appendParam("task_id", ((C0GFD) aLambdaS1S0211000_9.l0).LJFF());
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, ((C0GFD) aLambdaS1S0211000_9.l0).LIZLLL().LIZ);
        creativeMobEvent.appendParam("status", aLambdaS1S0211000_9.z2 ? 1 : 0);
        for (Map.Entry entry : ((Map) aLambdaS1S0211000_9.l1).entrySet()) {
            creativeMobEvent.appendParam((String) entry.getKey(), entry.getValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0211000_9 aLambdaS1S0211000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("count", aLambdaS1S0211000_9.i3);
        creativeMobEvent.appendParam("task_id", ((C0GFD) aLambdaS1S0211000_9.l0).LJFF());
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, ((C0GFD) aLambdaS1S0211000_9.l0).LIZLLL().LIZ);
        creativeMobEvent.appendParam("server_task_id", ((C0GFD) aLambdaS1S0211000_9.l0).LJ());
        creativeMobEvent.appendParam("status", aLambdaS1S0211000_9.z2 ? 1 : 0);
        for (Map.Entry entry : ((Map) aLambdaS1S0211000_9.l1).entrySet()) {
            creativeMobEvent.appendParam((String) entry.getKey(), entry.getValue());
        }
        Map<String, Object> mapLIZIZ = ((C0GFD) aLambdaS1S0211000_9.l0).LIZIZ();
        if (mapLIZIZ != null) {
            for (Map.Entry<String, Object> entry2 : mapLIZIZ.entrySet()) {
                creativeMobEvent.appendParam(entry2.getKey(), entry2.getValue());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S0211000_9(int i, int i2, C0GFD c0gfd, boolean z, Map<String, ? extends Object> map) {
        super(1);
        this.$t = map;
        this.i3 = i;
        this.l0 = i2;
        this.z2 = c0gfd;
        this.l1 = z;
    }
}
