package kotlin.jvm.internal;

import X.C0XBW;
import X.C0XC1;
import X.C0XCK;
import X.C848730XBc;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuCellLayoutMarginFix;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.normal.RenderItemAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes14.dex */
public class ALambdaS0S0110002_20 extends Lambda implements Function1 {
    public final int $t;
    public float f2;
    public float f3;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0110002_20 aLambdaS0S0110002_20, Object obj) {
        C0XCK render = (C0XCK) obj;
        Intrinsics.checkNotNullParameter(render, "$this$render");
        Integer numValueOf = Integer.valueOf(R.id.if__res_0x7f0a3a85);
        ALambdaS0S0110002_20 aLambdaS0S0110002_202 = new ALambdaS0S0110002_20(aLambdaS0S0110002_20.f3, aLambdaS0S0110002_20.f2, (RenderItemAdapter) aLambdaS0S0110002_20.l0, aLambdaS0S0110002_20.z1, 0);
        render.getClass();
        if (render.LIZJ == null) {
            C0XC1 c0xc1 = new C0XC1(render.LIZ, render.LIZIZ, "row");
            aLambdaS0S0110002_202.invoke(c0xc1);
            c0xc1.LIZIZ(-2, -2, 0, 0, 0, 0, 0, 0, 0, 0, numValueOf);
            render.LIZJ = c0xc1.LIZ();
            return Unit.INSTANCE;
        }
        "Only one root element allowed".toString();
        throw new IllegalArgumentException("Only one root element allowed");
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS0S0110002_20 aLambdaS0S0110002_20, Object obj) {
        C0XBW render = (C0XBW) obj;
        Intrinsics.checkNotNullParameter(render, "$this$render");
        Integer numValueOf = Integer.valueOf(R.id.if__res_0x7f0a3a85);
        ALambdaS0S0110002_20 aLambdaS0S0110002_202 = new ALambdaS0S0110002_20(aLambdaS0S0110002_20.f3, aLambdaS0S0110002_20.f2, (com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.RenderItemAdapter) aLambdaS0S0110002_20.l0, aLambdaS0S0110002_20.z1, 2);
        render.getClass();
        if (render.LIZJ == null) {
            C848730XBc c848730XBc = new C848730XBc(render.LIZ, render.LIZIZ, "row");
            aLambdaS0S0110002_202.invoke(c848730XBc);
            c848730XBc.LIZIZ(-2, -2, 0, 0, 0, 0, 0, 0, 0, 0, numValueOf);
            render.LIZJ = c848730XBc.LIZ();
            return Unit.INSTANCE;
        }
        "Only one root element allowed".toString();
        throw new IllegalArgumentException("Only one root element allowed");
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0110002_20 aLambdaS0S0110002_20, Object obj) {
        int itemPaddingTop;
        C0XC1 Row = (C0XC1) obj;
        Intrinsics.checkNotNullParameter(Row, "$this$Row");
        C0XC1.LIZJ(Row, "box", null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new ALambdaS2S0110001_20(aLambdaS0S0110002_20.z1, (RenderItemAdapter) aLambdaS0S0110002_20.l0, aLambdaS0S0110002_20.f3, 0), 2047);
        double d = (aLambdaS0S0110002_20.f2 - (aLambdaS0S0110002_20.f3 * 0.78d)) / 2;
        if (((Boolean) DanmakuCellLayoutMarginFix.LIZ.getValue()).booleanValue()) {
            itemPaddingTop = (int) ((RenderItemAdapter) aLambdaS0S0110002_20.l0).LJIILIIL.LIZ.getItemPaddingTop();
        } else {
            itemPaddingTop = 0;
        }
        int i = (int) aLambdaS0S0110002_20.f2;
        int i2 = (int) d;
        C0XC1.LIZJ(Row, "digg", Integer.valueOf(R.id.if_), i, i, RenderItemAdapter.LJIJI, itemPaddingTop, 0, 0, i2, i2, i2, i2, null, 2144);
        if (((RenderItemAdapter) aLambdaS0S0110002_20.l0).LIZLLL) {
            C0XC1.LIZJ(Row, "digg_text", Integer.valueOf(R.id.if__res_0x7f0a3a82), 0, 0, (int) RenderItemAdapter.LJIJJ, itemPaddingTop, 0, 0, 0, 0, 0, 0, null, 4070);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S0110002_20 aLambdaS0S0110002_20, Object obj) {
        int itemPaddingTop;
        C848730XBc Row = (C848730XBc) obj;
        Intrinsics.checkNotNullParameter(Row, "$this$Row");
        C848730XBc.LIZJ(Row, "box", null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new ALambdaS2S0110001_20(aLambdaS0S0110002_20.z1, (com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.RenderItemAdapter) aLambdaS0S0110002_20.l0, aLambdaS0S0110002_20.f3, 1), 2047);
        double d = (aLambdaS0S0110002_20.f2 - (aLambdaS0S0110002_20.f3 * 0.78d)) / 2;
        if (((Boolean) DanmakuCellLayoutMarginFix.LIZ.getValue()).booleanValue()) {
            itemPaddingTop = (int) ((com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.RenderItemAdapter) aLambdaS0S0110002_20.l0).LJIILIIL.LIZ.getItemPaddingTop();
        } else {
            itemPaddingTop = 0;
        }
        int i = (int) aLambdaS0S0110002_20.f2;
        int i2 = (int) d;
        C848730XBc.LIZJ(Row, "digg", Integer.valueOf(R.id.if_), i, i, com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.RenderItemAdapter.LJIJJ, itemPaddingTop, 0, 0, i2, i2, i2, i2, null, 2144);
        if (((com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.RenderItemAdapter) aLambdaS0S0110002_20.l0).LIZLLL) {
            C848730XBc.LIZJ(Row, "digg_text", Integer.valueOf(R.id.if__res_0x7f0a3a82), 0, 0, (int) com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.RenderItemAdapter.LJIJJLI, itemPaddingTop, 0, 0, 0, 0, 0, 0, null, 4070);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0110002_20(float f, float f2, RenderItemAdapter renderItemAdapter, boolean z, int i) {
        super(1);
        this.$t = i;
        this.f3 = f;
        this.f2 = f2;
        this.l0 = renderItemAdapter;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0110002_20(float f, float f2, com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.RenderItemAdapter renderItemAdapter, boolean z, int i) {
        super(1);
        this.$t = i;
        this.f3 = f;
        this.f2 = f2;
        this.l0 = renderItemAdapter;
        this.z1 = z;
    }
}
