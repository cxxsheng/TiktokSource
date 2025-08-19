package kotlin.jvm.internal;

import X.C1264804qR;
import X.C1867610yai;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.voiceclone.LengthLimitTextWatcher;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes23.dex */
public class ALambdaS179S1100000_2 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS179S1100000_2 aLambdaS179S1100000_2) {
        C1867610yai.LIZJ(((C1264804qR) aLambdaS179S1100000_2.l1).getAccountType(), aLambdaS179S1100000_2.s0, ((C1264804qR) aLambdaS179S1100000_2.l1).getResources().getString(R.string.__res_0x7f110110));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS179S1100000_2 aLambdaS179S1100000_2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS179S1100000_2.s0);
        sb.append(" startChar ");
        sb.append((Character) aLambdaS179S1100000_2.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS179S1100000_2 aLambdaS179S1100000_2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS179S1100000_2.s0);
        sb.append(" endChar ");
        sb.append((Character) aLambdaS179S1100000_2.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS179S1100000_2 aLambdaS179S1100000_2) {
        int iCharCount;
        LengthLimitTextWatcher lengthLimitTextWatcher = (LengthLimitTextWatcher) aLambdaS179S1100000_2.l1;
        String str = aLambdaS179S1100000_2.s0;
        int i = lengthLimitTextWatcher.b;
        lengthLimitTextWatcher.getClass();
        int i2 = 0;
        int i3 = 0;
        while (i2 < str.length() && i3 < i && (iCharCount = Character.charCount(str.codePointAt(i2)) + i2) <= i) {
            i3++;
            i2 = iCharCount;
        }
        String strSubstring = str.substring(0, i2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS179S1100000_2(String str, Character ch, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = ch;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS179S1100000_2(C1264804qR c1264804qR, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1264804qR;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS179S1100000_2(LengthLimitTextWatcher lengthLimitTextWatcher, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = lengthLimitTextWatcher;
        this.s0 = str;
    }
}
