package kotlin.jvm.internal;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS0S2122000_18 extends Lambda implements Function1 {
    public final int $t;
    public int i5;
    public int i6;
    public Object l2;
    public String s0;
    public String s1;
    public boolean z3;
    public boolean z4;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S2122000_18 aLambdaS0S2122000_18, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = ((ChapterMob) aLambdaS0S2122000_18.l2).LIZ();
        eventMapBuilderLIZ.appendParam("action_type", aLambdaS0S2122000_18.s0);
        if (aLambdaS0S2122000_18.z3) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderLIZ.appendParam("is_knowledge_point", str);
        eventMapBuilderLIZ.appendParam("chapter_index_click", aLambdaS0S2122000_18.i5 + 1);
        eventMapBuilderLIZ.appendParam("chapter_num", aLambdaS0S2122000_18.i6);
        eventMapBuilderLIZ.appendParam("group_id", aLambdaS0S2122000_18.s1);
        eventMapBuilderLIZ.appendParam("is_with_chapter_summary", aLambdaS0S2122000_18.z4 ? 1 : 0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S2122000_18 aLambdaS0S2122000_18, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = ((ChapterMob) aLambdaS0S2122000_18.l2).LIZ();
        eventMapBuilderLIZ.appendParam("action_type", aLambdaS0S2122000_18.s0);
        if (aLambdaS0S2122000_18.z3) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderLIZ.appendParam("is_knowledge_point", str);
        eventMapBuilderLIZ.appendParam("chapter_index_click", aLambdaS0S2122000_18.i5 + 1);
        eventMapBuilderLIZ.appendParam("chapter_num", aLambdaS0S2122000_18.i6);
        eventMapBuilderLIZ.appendParam("group_id", aLambdaS0S2122000_18.s1);
        eventMapBuilderLIZ.appendParam("is_with_chapter_summary", aLambdaS0S2122000_18.z4 ? 1 : 0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2122000_18(ChapterMob chapterMob, String str, boolean z, int i, int i2, String str2, boolean z2, int i3) {
        super(1);
        this.$t = i3;
        this.l2 = chapterMob;
        this.s0 = str;
        this.z3 = z;
        this.i5 = i;
        this.i6 = i2;
        this.s1 = str2;
        this.z4 = z2;
    }
}
