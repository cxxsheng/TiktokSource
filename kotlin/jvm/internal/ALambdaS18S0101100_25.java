package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.shortvideo.edit.chapter.VideoChapterManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes19.dex */
public class ALambdaS18S0101100_25 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public long j2;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS18S0101100_25 aLambdaS18S0101100_25) {
        ((VideoChapterManager.ChapterPlayerImpl) aLambdaS18S0101100_25.l0).LJIIIZ(aLambdaS18S0101100_25.i1, aLambdaS18S0101100_25.j2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS18S0101100_25 aLambdaS18S0101100_25) {
        ((VideoChapterManager.ChapterPlayerImpl) aLambdaS18S0101100_25.l0).LJIIIZ(aLambdaS18S0101100_25.i1, aLambdaS18S0101100_25.j2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S0101100_25(VideoChapterManager.ChapterPlayerImpl chapterPlayerImpl, long j, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = chapterPlayerImpl;
        this.j2 = j;
        this.i1 = i;
    }
}
