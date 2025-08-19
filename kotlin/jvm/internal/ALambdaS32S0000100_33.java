package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.mix.api.CompilationFlow;
import com.ss.ugc.aweme.creative.ChapterBarColorModel;
import kotlin.jvm.functions.Function1;

/* loaded from: classes28.dex */
public class ALambdaS32S0000100_33 extends Lambda implements Function1 {
    public final int $t;
    public long j0;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S0000100_33(long j, int i) {
        super(1);
        this.$t = i;
        this.j0 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS32S0000100_33 aLambdaS32S0000100_33, Object obj) {
        boolean z;
        ChapterBarColorModel it = (ChapterBarColorModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getTimestamp() == aLambdaS32S0000100_33.j0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS32S0000100_33 aLambdaS32S0000100_33, Object obj) {
        int i;
        CompilationFlow it = (CompilationFlow) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.Ql1(aLambdaS32S0000100_33.j0)) {
            i = 0;
        } else if (aLambdaS32S0000100_33.j0 < it.Ll1()) {
            i = 1;
        } else {
            i = -1;
        }
        return Integer.valueOf(i);
    }
}
