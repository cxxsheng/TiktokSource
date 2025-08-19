package kotlin.jvm.internal;

import X.C0QQO;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS0S0010200_16 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public long j2;
    public boolean z0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0010200_16 aLambdaS0S0010200_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS0S0010200_16.j1 - aLambdaS0S0010200_16.j2);
        creativeMobEvent.appendParam("ts_start", aLambdaS0S0010200_16.j2);
        creativeMobEvent.appendParam("ts_end", aLambdaS0S0010200_16.j1);
        creativeMobEvent.appendParam("is_cache", ObjectExtKt.toInt(aLambdaS0S0010200_16.z0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S0010200_16 aLambdaS0S0010200_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS0S0010200_16.j1 - aLambdaS0S0010200_16.j2);
        creativeMobEvent.appendParam("ts_start", aLambdaS0S0010200_16.j2);
        creativeMobEvent.appendParam("ts_end", aLambdaS0S0010200_16.j1);
        creativeMobEvent.appendParam("use_cache", ObjectExtKt.toInt(aLambdaS0S0010200_16.z0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0010200_16 aLambdaS0S0010200_16, Object obj) {
        String enterFrom;
        EditReportModel editReportModel;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS0S0010200_16.j1 - aLambdaS0S0010200_16.j2);
        creativeMobEvent.appendParam("is_livephoto", Boolean.valueOf(aLambdaS0S0010200_16.z0));
        creativeMobEvent.appendParam("shoot_way", C0QQO.LIZIZ);
        creativeMobEvent.appendParam("choose_scene", C0QQO.LIZ);
        ShortVideoContext shortVideoContext = C0QQO.LIZLLL;
        if (shortVideoContext != null && (editReportModel = shortVideoContext.getEditReportModel()) != null) {
            enterFrom = editReportModel.getEnterFrom();
        } else {
            enterFrom = null;
        }
        creativeMobEvent.appendParam("enter_from", enterFrom);
        creativeMobEvent.appendParam("in_white_list_case", Boolean.valueOf(C0QQO.LIZIZ(C0QQO.LIZ)));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0010200_16(long j, long j2, boolean z, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.j2 = j2;
        this.z0 = z;
    }
}
