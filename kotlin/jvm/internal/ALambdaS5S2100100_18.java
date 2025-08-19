package kotlin.jvm.internal;

import X.C0T7I;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS5S2100100_18 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S2100100_18 aLambdaS5S2100100_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = ((ChapterMob) aLambdaS5S2100100_18.l2).LIZ();
        eventMapBuilderLIZ.appendParam("action_type", aLambdaS5S2100100_18.s0);
        eventMapBuilderLIZ.appendParam("duration", aLambdaS5S2100100_18.j3);
        eventMapBuilderLIZ.appendParam("from_page", aLambdaS5S2100100_18.s1);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S2100100_18 aLambdaS5S2100100_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", aLambdaS5S2100100_18.s0);
        creativeMobEvent.appendParam("photo_mv_id", aLambdaS5S2100100_18.s1);
        creativeMobEvent.appendParam("duration", aLambdaS5S2100100_18.j3);
        int i = C0T7I.LIZ[((PreviewApiComponent.ExecuteTemplateResult) aLambdaS5S2100100_18.l2).ordinal()];
        int i2 = 1;
        if (i != 1) {
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    if (i != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    i2 = 2;
                }
            }
        } else {
            i2 = 0;
        }
        creativeMobEvent.appendParam("result", i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S2100100_18(String str, String str2, long j, PreviewApiComponent.ExecuteTemplateResult executeTemplateResult, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.j3 = j;
        this.l2 = executeTemplateResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S2100100_18(ChapterMob chapterMob, String str, long j, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = chapterMob;
        this.s0 = str;
        this.j3 = j;
        this.s1 = str2;
    }
}
