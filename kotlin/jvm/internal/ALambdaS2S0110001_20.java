package kotlin.jvm.internal;

import X.C0XC1;
import X.C848730XBc;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.normal.RenderItemAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes14.dex */
public class ALambdaS2S0110001_20 extends Lambda implements Function1 {
    public final int $t;
    public float f2;
    public Object l0;
    public boolean z1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S0110001_20 aLambdaS2S0110001_20, Object obj) {
        int itemPaddingEnd;
        C0XC1 Box = (C0XC1) obj;
        Intrinsics.checkNotNullParameter(Box, "$this$Box");
        if (aLambdaS2S0110001_20.z1) {
            C0XC1.LIZJ(Box, "bg", Integer.valueOf(R.id.if8), -1, -1, 0, 0, 0, 0, 0, 0, 0, 0, null, 4088);
        }
        if (aLambdaS2S0110001_20.z1) {
            itemPaddingEnd = (int) ((RenderItemAdapter) aLambdaS2S0110001_20.l0).LJIILIIL.LIZ.getItemPaddingEnd();
        } else {
            itemPaddingEnd = 0;
        }
        C0XC1.LIZJ(Box, "row", null, 0, 0, (int) ((RenderItemAdapter) aLambdaS2S0110001_20.l0).LJIILIIL.LIZ.getItemPaddingStart(), 0, itemPaddingEnd, 0, 0, 0, 0, 0, new ALambdaS23S0100001_20((RenderItemAdapter) aLambdaS2S0110001_20.l0, aLambdaS2S0110001_20.f2, 0), 2007);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S0110001_20 aLambdaS2S0110001_20, Object obj) {
        int itemPaddingEnd;
        C848730XBc Box = (C848730XBc) obj;
        Intrinsics.checkNotNullParameter(Box, "$this$Box");
        if (aLambdaS2S0110001_20.z1) {
            C848730XBc.LIZJ(Box, "bg", Integer.valueOf(R.id.if8), -1, -1, 0, 0, 0, 0, 0, 0, 0, 0, null, 4088);
        }
        if (aLambdaS2S0110001_20.z1) {
            itemPaddingEnd = (int) ((com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.RenderItemAdapter) aLambdaS2S0110001_20.l0).LJIILIIL.LIZ.getItemPaddingEnd();
        } else {
            itemPaddingEnd = 0;
        }
        C848730XBc.LIZJ(Box, "row", null, 0, 0, (int) ((com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.RenderItemAdapter) aLambdaS2S0110001_20.l0).LJIILIIL.LIZ.getItemPaddingStart(), 0, itemPaddingEnd, 0, 0, 0, 0, 0, new ALambdaS23S0100001_20((com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.RenderItemAdapter) aLambdaS2S0110001_20.l0, aLambdaS2S0110001_20.f2, 1), 2007);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0110001_20(boolean z, com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.RenderItemAdapter renderItemAdapter, float f, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = renderItemAdapter;
        this.f2 = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0110001_20(boolean z, RenderItemAdapter renderItemAdapter, float f, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = renderItemAdapter;
        this.f2 = f;
    }
}
