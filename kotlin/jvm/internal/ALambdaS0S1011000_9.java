package kotlin.jvm.internal;

import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS0S1011000_9 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public String s0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S1011000_9 aLambdaS0S1011000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("impr_position", aLambdaS0S1011000_9.i2);
        creativeMobEvent.appendParam("role_id", aLambdaS0S1011000_9.s0);
        creativeMobEvent.appendParam("is_choosed_role", aLambdaS0S1011000_9.z1 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1011000_9 aLambdaS0S1011000_9, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("file_path", aLambdaS0S1011000_9.s0);
        if (aLambdaS0S1011000_9.z1) {
            str = UGCMonitor.TYPE_VIDEO;
        } else {
            str = "image";
        }
        creativeMobEvent.appendParam("type", str);
        creativeMobEvent.appendParam("tag", "all");
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, aLambdaS0S1011000_9.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1011000_9 aLambdaS0S1011000_9, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("file_path", aLambdaS0S1011000_9.s0);
        if (aLambdaS0S1011000_9.z1) {
            str = UGCMonitor.TYPE_VIDEO;
        } else {
            str = "image";
        }
        creativeMobEvent.appendParam("type", str);
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, aLambdaS0S1011000_9.i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1011000_9(String str, boolean z, int i, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.z1 = z;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1011000_9(int i, String str, boolean z, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.s0 = str;
        this.z1 = z;
    }
}
