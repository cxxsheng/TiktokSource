package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes24.dex */
public class ALambdaS74S2100000_29 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS74S2100000_29 aLambdaS74S2100000_29) {
        ((TextStickerInputLayoutV3.Template) aLambdaS74S2100000_29.l2).LIZ(aLambdaS74S2100000_29.s0, aLambdaS74S2100000_29.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS74S2100000_29 aLambdaS74S2100000_29) {
        ((TextStickerInputLayoutV3.Template) aLambdaS74S2100000_29.l2).LIZ(aLambdaS74S2100000_29.s0, aLambdaS74S2100000_29.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS74S2100000_29 aLambdaS74S2100000_29) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("btm = ");
        sb.append(aLambdaS74S2100000_29.s1);
        sb.append(", value = ");
        sb.append(aLambdaS74S2100000_29.s0);
        sb.append(", expect = ");
        sb.append((List) aLambdaS74S2100000_29.l2);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS74S2100000_29(String str, String str2, List list, int i) {
        super(0);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS74S2100000_29(TextStickerInputLayoutV3.Template template, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = template;
        this.s0 = str;
        this.s1 = str2;
    }
}
