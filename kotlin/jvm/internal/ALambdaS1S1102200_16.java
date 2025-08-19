package kotlin.jvm.internal;

import X.C1ANJ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS1S1102200_16 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public int i3;
    public long j4;
    public long j5;
    public Object l1;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S1102200_16 aLambdaS1S1102200_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status_code", aLambdaS1S1102200_16.i3);
        creativeMobEvent.appendParam("fps_time", String.valueOf(aLambdaS1S1102200_16.j5));
        creativeMobEvent.appendParam("compile_time", String.valueOf(aLambdaS1S1102200_16.j4));
        creativeMobEvent.appendParam("singleVideoAutoClip", ProfileManager.VERSION);
        creativeMobEvent.appendParam("is_hard_encode", String.valueOf(((C1ANJ) aLambdaS1S1102200_16.l1).LJI));
        creativeMobEvent.appendParam("fps", String.valueOf(((C1ANJ) aLambdaS1S1102200_16.l1).LJFF));
        creativeMobEvent.appendParam("errorCode", String.valueOf(aLambdaS1S1102200_16.i2));
        creativeMobEvent.appendParam(PushMessageHelper.ERROR_MESSAGE, aLambdaS1S1102200_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S1102200_16 aLambdaS1S1102200_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status_code", aLambdaS1S1102200_16.i3);
        creativeMobEvent.appendParam("fps_time", String.valueOf(aLambdaS1S1102200_16.j5));
        creativeMobEvent.appendParam("compile_time", String.valueOf(aLambdaS1S1102200_16.j4));
        creativeMobEvent.appendParam("singleVideoAutoClip", ProfileManager.VERSION);
        creativeMobEvent.appendParam("is_hard_encode", String.valueOf(((C1ANJ) aLambdaS1S1102200_16.l1).LJI));
        creativeMobEvent.appendParam("fps", String.valueOf(((C1ANJ) aLambdaS1S1102200_16.l1).LJFF));
        creativeMobEvent.appendParam("errorCode", String.valueOf(aLambdaS1S1102200_16.i2));
        creativeMobEvent.appendParam(PushMessageHelper.ERROR_MESSAGE, aLambdaS1S1102200_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1S1102200_16 aLambdaS1S1102200_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status_code", aLambdaS1S1102200_16.i3);
        creativeMobEvent.appendParam("fps_time", String.valueOf(aLambdaS1S1102200_16.j5));
        creativeMobEvent.appendParam("compile_time", String.valueOf(aLambdaS1S1102200_16.j4));
        creativeMobEvent.appendParam("singleVideoAutoClip", ProfileManager.VERSION);
        creativeMobEvent.appendParam("is_hard_encode", String.valueOf(((C1ANJ) aLambdaS1S1102200_16.l1).LJI));
        creativeMobEvent.appendParam("fps", String.valueOf(((C1ANJ) aLambdaS1S1102200_16.l1).LJFF));
        creativeMobEvent.appendParam("errorCode", String.valueOf(aLambdaS1S1102200_16.i2));
        creativeMobEvent.appendParam(PushMessageHelper.ERROR_MESSAGE, aLambdaS1S1102200_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1S1102200_16 aLambdaS1S1102200_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status_code", aLambdaS1S1102200_16.i3);
        creativeMobEvent.appendParam("fps_time", String.valueOf(aLambdaS1S1102200_16.j5));
        creativeMobEvent.appendParam("compile_time", String.valueOf(aLambdaS1S1102200_16.j4));
        creativeMobEvent.appendParam("singleVideoAutoClip", ProfileManager.VERSION);
        creativeMobEvent.appendParam("is_hard_encode", String.valueOf(((C1ANJ) aLambdaS1S1102200_16.l1).LJI));
        creativeMobEvent.appendParam("fps", String.valueOf(((C1ANJ) aLambdaS1S1102200_16.l1).LJFF));
        creativeMobEvent.appendParam("errorCode", String.valueOf(aLambdaS1S1102200_16.i2));
        creativeMobEvent.appendParam(PushMessageHelper.ERROR_MESSAGE, aLambdaS1S1102200_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS1S1102200_16 aLambdaS1S1102200_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status_code", aLambdaS1S1102200_16.i3);
        creativeMobEvent.appendParam("fps_time", String.valueOf(aLambdaS1S1102200_16.j5));
        creativeMobEvent.appendParam("compile_time", String.valueOf(aLambdaS1S1102200_16.j4));
        creativeMobEvent.appendParam("singleVideoAutoClip", ProfileManager.VERSION);
        creativeMobEvent.appendParam("is_hard_encode", String.valueOf(((C1ANJ) aLambdaS1S1102200_16.l1).LJI));
        creativeMobEvent.appendParam("fps", String.valueOf(((C1ANJ) aLambdaS1S1102200_16.l1).LJFF));
        creativeMobEvent.appendParam("errorCode", String.valueOf(aLambdaS1S1102200_16.i2));
        creativeMobEvent.appendParam(PushMessageHelper.ERROR_MESSAGE, aLambdaS1S1102200_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS1S1102200_16 aLambdaS1S1102200_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status_code", aLambdaS1S1102200_16.i3);
        creativeMobEvent.appendParam("fps_time", String.valueOf(aLambdaS1S1102200_16.j5));
        creativeMobEvent.appendParam("compile_time", String.valueOf(aLambdaS1S1102200_16.j4));
        creativeMobEvent.appendParam("singleVideoAutoClip", ProfileManager.VERSION);
        creativeMobEvent.appendParam("is_hard_encode", String.valueOf(((C1ANJ) aLambdaS1S1102200_16.l1).LJI));
        creativeMobEvent.appendParam("fps", String.valueOf(((C1ANJ) aLambdaS1S1102200_16.l1).LJFF));
        creativeMobEvent.appendParam("errorCode", String.valueOf(aLambdaS1S1102200_16.i2));
        creativeMobEvent.appendParam(PushMessageHelper.ERROR_MESSAGE, aLambdaS1S1102200_16.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1102200_16(int i, long j, long j2, C1ANJ c1anj, int i2, String str, int i3) {
        super(1);
        this.$t = i3;
        this.i3 = i;
        this.j5 = j;
        this.j4 = j2;
        this.l1 = c1anj;
        this.i2 = i2;
        this.s0 = str;
    }
}
