package kotlin.jvm.internal;

import X.C1897960zNf;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterPointKnowledgeViewHolder;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterPointViewHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes32.dex */
public class ALambdaS126S0201000_37 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS126S0201000_37 aLambdaS126S0201000_37) {
        ((ChapterPointKnowledgeViewHolder) aLambdaS126S0201000_37.l1).c.LJFF.invoke(Integer.valueOf(aLambdaS126S0201000_37.i2), (C1897960zNf) aLambdaS126S0201000_37.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS126S0201000_37 aLambdaS126S0201000_37) {
        ((ChapterPointViewHolder) aLambdaS126S0201000_37.l1).c.LJFF.invoke(Integer.valueOf(aLambdaS126S0201000_37.i2), (C1897960zNf) aLambdaS126S0201000_37.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS126S0201000_37(ChapterPointViewHolder chapterPointViewHolder, int i, C1897960zNf c1897960zNf, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = chapterPointViewHolder;
        this.i2 = i;
        this.l0 = c1897960zNf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS126S0201000_37(ChapterPointKnowledgeViewHolder chapterPointKnowledgeViewHolder, int i, C1897960zNf c1897960zNf, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = chapterPointKnowledgeViewHolder;
        this.i2 = i;
        this.l0 = c1897960zNf;
    }
}
