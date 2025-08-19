package kotlin.jvm.internal;

import X.C0R30;
import com.bytedance.jedi.arch.JediIntEvent;
import com.bytedance.jedi.arch.JediTripeEvent;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.ss.android.ugc.aweme.adjust.ImageAdjustState;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.images.ImageAdjustInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.subtitle.mob.InfiniSubtitleMobKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ALambdaS6S2101000_17 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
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
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S2101000_17 aLambdaS6S2101000_17, Object obj) {
        ImageAdjustState setState = (ImageAdjustState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        C0R30 c0r30 = new C0R30();
        JediTripeEvent<Integer, String, ImageAdjustInfo> jediTripeEvent = new JediTripeEvent<>(new Triple(Integer.valueOf(aLambdaS6S2101000_17.i3), aLambdaS6S2101000_17.s1, (ImageAdjustInfo) aLambdaS6S2101000_17.l2));
        JediIntEvent jediIntEvent = new JediIntEvent(aLambdaS6S2101000_17.i3);
        JediUnitEvent jediUnitEvent = new JediUnitEvent();
        return setState.copy(c0r30, setState.exportParams, jediTripeEvent, setState.showPanelEvent, jediIntEvent, aLambdaS6S2101000_17.s0, jediUnitEvent, setState.containerLayoutParams);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S2101000_17 aLambdaS6S2101000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZIZ = ((NewCoverMob) aLambdaS6S2101000_17.l2).LIZIZ();
        eventMapBuilderLIZIZ.appendParam("pic_cnt", aLambdaS6S2101000_17.i3);
        eventMapBuilderLIZIZ.appendParam("is_recommend_overlap", aLambdaS6S2101000_17.s1);
        eventMapBuilderLIZIZ.appendParam("pic_locations", aLambdaS6S2101000_17.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS6S2101000_17 aLambdaS6S2101000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = InfiniSubtitleMobKt.LIZ((CreationData) aLambdaS6S2101000_17.l2);
        eventMapBuilderLIZ.appendParam("mv_id", aLambdaS6S2101000_17.s0);
        eventMapBuilderLIZ.appendParam("effect_name", aLambdaS6S2101000_17.s1);
        eventMapBuilderLIZ.appendParam("subtitle_cnt", aLambdaS6S2101000_17.i3);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS6S2101000_17 aLambdaS6S2101000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = InfiniSubtitleMobKt.LIZ((CreationData) aLambdaS6S2101000_17.l2);
        eventMapBuilderLIZ.appendParam("mv_id", aLambdaS6S2101000_17.s0);
        eventMapBuilderLIZ.appendParam("effect_name", aLambdaS6S2101000_17.s1);
        eventMapBuilderLIZ.appendParam("subtitle_cnt", aLambdaS6S2101000_17.i3);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S2101000_17(CreationData creationData, String str, String str2, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = creationData;
        this.s0 = str;
        this.s1 = str2;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S2101000_17(NewCoverMob newCoverMob, int i, String str, String str2, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = newCoverMob;
        this.i3 = i;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S2101000_17(int i, String str, ImageAdjustInfo imageAdjustInfo, String str2, int i2) {
        super(1);
        this.$t = i2;
        this.i3 = i;
        this.s1 = str;
        this.l2 = imageAdjustInfo;
        this.s0 = str2;
    }
}
