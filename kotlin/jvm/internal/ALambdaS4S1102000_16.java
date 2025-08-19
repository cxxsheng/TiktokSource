package kotlin.jvm.internal;

import X.C0R8G;
import X.C691930QyK;
import com.ss.android.ugc.aweme.adjust.config.ImageAdjustMobClick;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS4S1102000_16 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public int i3;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S1102000_16 aLambdaS4S1102000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLJI = ImageAdjustMobClick.LJI(aLambdaS4S1102000_16.i3, (VideoPublishEditModel) aLambdaS4S1102000_16.l1);
        eventMapBuilderLJI.appendParam("photo_ratio", aLambdaS4S1102000_16.s0);
        eventMapBuilderLJI.appendParam("is_default", aLambdaS4S1102000_16.i2);
        creativeMobEvent.appendParam(eventMapBuilderLJI.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S1102000_16 aLambdaS4S1102000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLJII = ImageAdjustMobClick.LJII((CreationData) aLambdaS4S1102000_16.l1, aLambdaS4S1102000_16.i3);
        eventMapBuilderLJII.appendParam("photo_ratio", aLambdaS4S1102000_16.s0);
        eventMapBuilderLJII.appendParam("is_default", aLambdaS4S1102000_16.i2);
        creativeMobEvent.appendParam(eventMapBuilderLJII.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS4S1102000_16 aLambdaS4S1102000_16, Object obj) {
        ((C691930QyK) aLambdaS4S1102000_16.l1).c.LIZ(new C0R8G(aLambdaS4S1102000_16.i3, aLambdaS4S1102000_16.i2, "", null, aLambdaS4S1102000_16.s0, -1, false, null, null, null, 960));
        ((C691930QyK) aLambdaS4S1102000_16.l1).d = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S1102000_16(C691930QyK c691930QyK, int i, int i2, String str, int i3) {
        super(1);
        this.$t = i3;
        this.l1 = c691930QyK;
        this.i3 = i;
        this.i2 = i2;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S1102000_16(VideoPublishEditModel videoPublishEditModel, int i, String str, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l1 = videoPublishEditModel;
        this.i3 = i;
        this.s0 = str;
        this.i2 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S1102000_16(CreationData creationData, int i, String str, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l1 = creationData;
        this.i3 = i;
        this.s0 = str;
        this.i2 = i2;
    }
}
