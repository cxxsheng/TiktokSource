package kotlin.jvm.internal;

import android.content.SharedPreferences;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes52.dex */
public class ALambdaS20S2000000_6 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS20S2000000_6 aLambdaS20S2000000_6, Object obj) {
        SharedPreferences.Editor edit = (SharedPreferences.Editor) obj;
        Intrinsics.checkNotNullParameter(edit, "$this$edit");
        edit.putString(aLambdaS20S2000000_6.s0, aLambdaS20S2000000_6.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS20S2000000_6 aLambdaS20S2000000_6, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
        creativeMobEvent.appendParam("error_msg", aLambdaS20S2000000_6.s0);
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, aLambdaS20S2000000_6.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS20S2000000_6 aLambdaS20S2000000_6, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("click_type", aLambdaS20S2000000_6.s0);
        String str = aLambdaS20S2000000_6.s1;
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("prop_id", str);
        creativeMobEvent.appendParam("enter_from", "homepage_hot");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S2000000_6(String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
    }
}
