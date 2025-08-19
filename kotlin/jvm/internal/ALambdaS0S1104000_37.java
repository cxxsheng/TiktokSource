package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.servicimpl.pixelplastic.smart.AlbumAutoFilmChosenResultImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes32.dex */
public class ALambdaS0S1104000_37 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public int i3;
    public int i4;
    public int i5;
    public Object l1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1104000_37 aLambdaS0S1104000_37, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("event_status", 4);
        creativeMobEvent.appendParam("error_code", aLambdaS0S1104000_37.i2);
        creativeMobEvent.appendParam("error_msg", aLambdaS0S1104000_37.s0);
        creativeMobEvent.appendParam("error_stage", aLambdaS0S1104000_37.i3);
        creativeMobEvent.appendParam("video_cnt", aLambdaS0S1104000_37.i5);
        creativeMobEvent.appendParam("pic_cnt", aLambdaS0S1104000_37.i4);
        creativeMobEvent.appendParam("template_resource_size", ((AlbumAutoFilmChosenResultImpl) aLambdaS0S1104000_37.l1).LJIIIZ().getResourceSize());
        ((AlbumAutoFilmChosenResultImpl) aLambdaS0S1104000_37.l1).LJ(creativeMobEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1104000_37 aLambdaS0S1104000_37, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("event_status", 3);
        creativeMobEvent.appendParam("error_code", aLambdaS0S1104000_37.i2);
        creativeMobEvent.appendParam("error_msg", aLambdaS0S1104000_37.s0);
        creativeMobEvent.appendParam("error_stage", aLambdaS0S1104000_37.i3);
        creativeMobEvent.appendParam("video_cnt", aLambdaS0S1104000_37.i5);
        creativeMobEvent.appendParam("pic_cnt", aLambdaS0S1104000_37.i4);
        creativeMobEvent.appendParam("template_resource_size", ((AlbumAutoFilmChosenResultImpl) aLambdaS0S1104000_37.l1).LJIIIZ().getResourceSize());
        ((AlbumAutoFilmChosenResultImpl) aLambdaS0S1104000_37.l1).LJ(creativeMobEvent);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1104000_37(int i, String str, int i2, int i3, int i4, AlbumAutoFilmChosenResultImpl albumAutoFilmChosenResultImpl, int i5) {
        super(1);
        this.$t = i5;
        this.i2 = i;
        this.s0 = str;
        this.i3 = i2;
        this.i5 = i3;
        this.i4 = i4;
        this.l1 = albumAutoFilmChosenResultImpl;
    }
}
