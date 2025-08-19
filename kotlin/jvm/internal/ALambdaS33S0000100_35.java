package kotlin.jvm.internal;

import X.C1771900w6L;
import X.C1792090wcu;
import X.C942780aX3;
import android.os.SystemClock;
import com.bytedance.sonic.audio.SonicAudioServiceContext;
import com.bytedance.sonic.camera.SonicCameraContext;
import com.bytedance.sonic.vecamera.SonicVeCameraContext;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes30.dex */
public class ALambdaS33S0000100_35 extends Lambda implements Function1 {
    public final int $t;
    public long j0;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S0000100_35(long j, int i) {
        super(1);
        this.$t = i;
        this.j0 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS33S0000100_35 aLambdaS33S0000100_35, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        SonicAudioServiceContext.Companion companion = SonicAudioServiceContext.LIZ;
        long j = aLambdaS33S0000100_35.j0;
        companion.getClass();
        SonicAudioServiceContext.nativeCallbackPermission(zBooleanValue, j);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS33S0000100_35 aLambdaS33S0000100_35, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        SonicCameraContext.Companion companion = SonicCameraContext.LIZJ;
        long j = aLambdaS33S0000100_35.j0;
        companion.getClass();
        SonicCameraContext.nativeCallbackPermission(zBooleanValue, j);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS33S0000100_35 aLambdaS33S0000100_35, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C1792090wcu.LIZIZ("SonicVeCameraContext", "before native callback permission");
        SonicVeCameraContext.Companion companion = SonicVeCameraContext.LIZJ;
        long j = aLambdaS33S0000100_35.j0;
        companion.getClass();
        SonicVeCameraContext.nativeCallbackPermission(zBooleanValue, j);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS33S0000100_35 aLambdaS33S0000100_35, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("crop_encode_duration", aLambdaS33S0000100_35.j0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS33S0000100_35 aLambdaS33S0000100_35, Object obj) {
        C942780aX3 c942780aX3 = new C942780aX3();
        c942780aX3.LIZIZ(SystemClock.elapsedRealtime() - aLambdaS33S0000100_35.j0, "duration");
        c942780aX3.LIZ(((List) obj).size(), "filter_count");
        C1771900w6L.LIZ("rd_moment_load_filter_finish", c942780aX3.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS33S0000100_35 aLambdaS33S0000100_35, Object obj) {
        C942780aX3 c942780aX3 = new C942780aX3();
        c942780aX3.LIZIZ(SystemClock.elapsedRealtime() - aLambdaS33S0000100_35.j0, "duration");
        c942780aX3.LIZ(((List) obj).size(), "filter_count");
        C1771900w6L.LIZ("rd_moment_load_filter_finish", c942780aX3.LIZ);
        return Unit.INSTANCE;
    }
}
