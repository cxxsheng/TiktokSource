package kotlin.jvm.internal;

import X.C1115310f1K;
import X.C1869320ydT;
import X.C1897980zNh;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.widget.ChapterOuterSeekBar;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.view.VideoChapterProgressBar;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes32.dex */
public class ALambdaS14S0100200_37 extends Lambda implements Function0 {
    public final int $t;
    public long j1;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS14S0100200_37 aLambdaS14S0100200_37) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((C1869320ydT) aLambdaS14S0100200_37.l0).LJIIJJI);
        sb.append(":await replaceContext  duration:");
        sb.append(aLambdaS14S0100200_37.j1 - aLambdaS14S0100200_37.j2);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS14S0100200_37 aLambdaS14S0100200_37) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlyTimeline ");
        sb.append(aLambdaS14S0100200_37.j1);
        C1115310f1K.LIZ("ChapterPreviewScene", StringBuilderCache.release(sb));
        VideoChapterProgressBar videoChapterProgressBar = ((C1897980zNh) aLambdaS14S0100200_37.l0).h;
        if (videoChapterProgressBar != null) {
            videoChapterProgressBar.h = aLambdaS14S0100200_37.j1;
            videoChapterProgressBar.invalidate();
        }
        float f = (aLambdaS14S0100200_37.j1 / aLambdaS14S0100200_37.j2) * 100;
        ChapterOuterSeekBar chapterOuterSeekBar = ((C1897980zNh) aLambdaS14S0100200_37.l0).i;
        if (chapterOuterSeekBar != null) {
            chapterOuterSeekBar.setProgress(f);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S0100200_37(C1869320ydT c1869320ydT, long j, long j2, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1869320ydT;
        this.j1 = j;
        this.j2 = j2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S0100200_37(long j, C1897980zNh c1897980zNh, long j2, int i) {
        super(0);
        this.$t = i;
        this.j1 = j;
        this.l0 = c1897980zNh;
        this.j2 = j2;
    }
}
