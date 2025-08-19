package kotlin.jvm.internal;

import X.C761980To1;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.images.mob.ImageThumbsMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS2S2102000_18 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public int i4;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S2102000_18 aLambdaS2S2102000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZJ = ImageThumbsMobHelper.LIZJ((VideoPublishEditModel) aLambdaS2S2102000_18.l2, aLambdaS2S2102000_18.i3, false);
        eventMapBuilderLIZJ.appendParam("to_pic_location", aLambdaS2S2102000_18.i4 + 1);
        eventMapBuilderLIZJ.appendParam("enter_from", aLambdaS2S2102000_18.s0);
        eventMapBuilderLIZJ.appendParam("pic_order", aLambdaS2S2102000_18.s1);
        creativeMobEvent.appendParam(eventMapBuilderLIZJ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S2102000_18 aLambdaS2S2102000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZIZ = C761980To1.LIZIZ((CreationData) aLambdaS2S2102000_18.l2, aLambdaS2S2102000_18.i3, false);
        eventMapBuilderLIZIZ.appendParam("to_pic_location", aLambdaS2S2102000_18.i4 + 1);
        eventMapBuilderLIZIZ.appendParam("enter_from", aLambdaS2S2102000_18.s0);
        eventMapBuilderLIZIZ.appendParam("pic_order", aLambdaS2S2102000_18.s1);
        eventMapBuilderLIZIZ.appendParam("is_infini", 1);
        creativeMobEvent.appendParam(eventMapBuilderLIZIZ.builder());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S2102000_18(VideoPublishEditModel videoPublishEditModel, int i, int i2, String str, String str2, int i3) {
        super(1);
        this.$t = i3;
        this.l2 = videoPublishEditModel;
        this.i3 = i;
        this.i4 = i2;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S2102000_18(CreationData creationData, int i, int i2, String str, String str2, int i3) {
        super(1);
        this.$t = i3;
        this.l2 = creationData;
        this.i3 = i;
        this.i4 = i2;
        this.s0 = str;
        this.s1 = str2;
    }
}
