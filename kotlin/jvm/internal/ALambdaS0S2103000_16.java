package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.adjust.config.ImageAdjustMobClick;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS0S2103000_16 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public int i4;
    public int i5;
    public Object l2;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S2103000_16 aLambdaS0S2103000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLJI = ImageAdjustMobClick.LJI(aLambdaS0S2103000_16.i5, (VideoPublishEditModel) aLambdaS0S2103000_16.l2);
        eventMapBuilderLJI.appendParam("change_photo_ratio", aLambdaS0S2103000_16.i3);
        eventMapBuilderLJI.appendParam("photo_ratio", aLambdaS0S2103000_16.s1);
        eventMapBuilderLJI.appendParam("original_ratio", aLambdaS0S2103000_16.s0);
        eventMapBuilderLJI.appendParam("is_pinch", aLambdaS0S2103000_16.i4);
        creativeMobEvent.appendParam(eventMapBuilderLJI.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S2103000_16 aLambdaS0S2103000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLJII = ImageAdjustMobClick.LJII((CreationData) aLambdaS0S2103000_16.l2, aLambdaS0S2103000_16.i5);
        eventMapBuilderLJII.appendParam("change_photo_ratio", aLambdaS0S2103000_16.i3);
        eventMapBuilderLJII.appendParam("photo_ratio", aLambdaS0S2103000_16.s1);
        eventMapBuilderLJII.appendParam("original_ratio", aLambdaS0S2103000_16.s0);
        eventMapBuilderLJII.appendParam("is_pinch", aLambdaS0S2103000_16.i4);
        creativeMobEvent.appendParam(eventMapBuilderLJII.builder());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2103000_16(CreationData creationData, int i, int i2, String str, String str2, int i3, int i4) {
        super(1);
        this.$t = i4;
        this.l2 = creationData;
        this.i5 = i;
        this.i3 = i2;
        this.s1 = str;
        this.s0 = str2;
        this.i4 = i3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2103000_16(VideoPublishEditModel videoPublishEditModel, int i, int i2, String str, String str2, int i3, int i4) {
        super(1);
        this.$t = i4;
        this.l2 = videoPublishEditModel;
        this.i5 = i;
        this.i3 = i2;
        this.s1 = str;
        this.s0 = str2;
        this.i4 = i3;
    }
}
