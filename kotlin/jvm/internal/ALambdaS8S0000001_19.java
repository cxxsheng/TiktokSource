package kotlin.jvm.internal;

import X.C799900VJh;
import com.ss.android.ugc.aweme.feed.widget.ChapterOuterSeekBar;
import kotlin.jvm.functions.Function1;

/* loaded from: classes13.dex */
public class ALambdaS8S0000001_19 extends Lambda implements Function1 {
    public final int $t;
    public float f0;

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
    public ALambdaS8S0000001_19(float f, int i) {
        super(1);
        this.$t = i;
        this.f0 = f;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S0000001_19 aLambdaS8S0000001_19, Object obj) {
        C799900VJh state = (C799900VJh) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        return C799900VJh.LIZ(state, Float.valueOf(aLambdaS8S0000001_19.f0), null, null, null, null, 61);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S0000001_19 aLambdaS8S0000001_19, Object obj) {
        boolean z;
        ChapterOuterSeekBar.ChapterBean it = (ChapterOuterSeekBar.ChapterBean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ == aLambdaS8S0000001_19.f0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
