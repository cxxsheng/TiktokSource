package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.aggregation.repository.InfiniteMixFeedRepository;
import com.ss.android.ugc.aweme.aggregation.repository.StoryFeedPagedRepo;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import kotlin.jvm.functions.Function1;

/* loaded from: classes28.dex */
public class ALambdaS7S1102000_33 extends Lambda implements Function1 {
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS7S1102000_33 aLambdaS7S1102000_33, Object obj) {
        StoryGroupStruct it = (StoryGroupStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ((StoryFeedPagedRepo) aLambdaS7S1102000_33.l1).LJIJ(aLambdaS7S1102000_33.i2, aLambdaS7S1102000_33.i3 + 1, it, aLambdaS7S1102000_33.s0);
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x02a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS7S1102000_33 r16, java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 726
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS7S1102000_33.invoke$0(kotlin.jvm.internal.ALambdaS7S1102000_33, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S1102000_33(InfiniteMixFeedRepository infiniteMixFeedRepository, int i, int i2, String str, int i3) {
        super(1);
        this.$t = i3;
        this.l1 = infiniteMixFeedRepository;
        this.i3 = i;
        this.i2 = i2;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S1102000_33(StoryFeedPagedRepo storyFeedPagedRepo, int i, int i2, String str, int i3) {
        super(1);
        this.$t = i3;
        this.l1 = storyFeedPagedRepo;
        this.i2 = i;
        this.i3 = i2;
        this.s0 = str;
    }
}
