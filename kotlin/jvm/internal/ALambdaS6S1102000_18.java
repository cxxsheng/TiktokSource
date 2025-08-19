package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS6S1102000_18 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S1102000_18 aLambdaS6S1102000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = ((ChapterMob) aLambdaS6S1102000_18.l1).LIZ();
        eventMapBuilderLIZ.appendParam("chapter_index_click", String.valueOf(aLambdaS6S1102000_18.i2 + 1));
        eventMapBuilderLIZ.appendParam("chapter_num", String.valueOf(aLambdaS6S1102000_18.i3));
        eventMapBuilderLIZ.appendParam("group_id", aLambdaS6S1102000_18.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S1102000_18 aLambdaS6S1102000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = ((ChapterMob) aLambdaS6S1102000_18.l1).LIZ();
        eventMapBuilderLIZ.appendParam("chapter_index_click", String.valueOf(aLambdaS6S1102000_18.i2 + 1));
        eventMapBuilderLIZ.appendParam("chapter_num", String.valueOf(aLambdaS6S1102000_18.i3));
        eventMapBuilderLIZ.appendParam("group_id", aLambdaS6S1102000_18.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S1102000_18(ChapterMob chapterMob, int i, int i2, String str, int i3) {
        super(1);
        this.$t = i3;
        this.l1 = chapterMob;
        this.i2 = i;
        this.i3 = i2;
        this.s0 = str;
    }
}
