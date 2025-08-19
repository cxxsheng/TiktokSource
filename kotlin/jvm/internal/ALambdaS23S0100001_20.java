package kotlin.jvm.internal;

import X.C0XC1;
import X.C848730XBc;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.normal.RenderItemAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes14.dex */
public class ALambdaS23S0100001_20 extends Lambda implements Function1 {
    public final int $t;
    public float f1;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS23S0100001_20 aLambdaS23S0100001_20, Object obj) {
        C0XC1 Row = (C0XC1) obj;
        Intrinsics.checkNotNullParameter(Row, "$this$Row");
        if (((RenderItemAdapter) aLambdaS23S0100001_20.l0).LJ) {
            int i = (int) (aLambdaS23S0100001_20.f1 * 0.85d);
            C0XC1.LIZJ(Row, "official_icon", Integer.valueOf(R.id.iga), i, i, 0, 0, RenderItemAdapter.LJIILLIIL, 0, 0, 0, 0, 0, null, 4056);
        }
        if (((RenderItemAdapter) aLambdaS23S0100001_20.l0).LJFF) {
            C0XC1.LIZJ(Row, "sticker_icon", Integer.valueOf(R.id.igf), -1, -1, 0, 0, RenderItemAdapter.LJIIZILJ, 0, 0, 0, 0, 0, null, 4056);
        }
        RenderItemAdapter renderItemAdapter = (RenderItemAdapter) aLambdaS23S0100001_20.l0;
        if (renderItemAdapter.LJI) {
            C0XC1.LIZJ(Row, "author_tag", null, -2, -2, 0, (int) renderItemAdapter.LJIILIIL.LIZ.getItemPaddingTop(), RenderItemAdapter.LJIJ, (int) ((RenderItemAdapter) aLambdaS23S0100001_20.l0).LJIILIIL.LIZ.getItemPaddingBottom(), 0, 0, 0, 0, null, 3977);
        }
        C0XC1.LIZJ(Row, "content_text", Integer.valueOf(R.id.igg), 0, 0, 0, (int) ((RenderItemAdapter) aLambdaS23S0100001_20.l0).LJIILIIL.LIZ.getItemPaddingTop(), 0, (int) ((RenderItemAdapter) aLambdaS23S0100001_20.l0).LJIILIIL.LIZ.getItemPaddingBottom(), 0, 0, 0, 0, new ALambdaS904S0100000_20((RenderItemAdapter) aLambdaS23S0100001_20.l0, 154), 1966);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS23S0100001_20 aLambdaS23S0100001_20, Object obj) {
        C848730XBc Row = (C848730XBc) obj;
        Intrinsics.checkNotNullParameter(Row, "$this$Row");
        if (((com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.RenderItemAdapter) aLambdaS23S0100001_20.l0).LJ) {
            int i = (int) (aLambdaS23S0100001_20.f1 * 0.85d);
            C848730XBc.LIZJ(Row, "official_icon", Integer.valueOf(R.id.iga), i, i, 0, 0, com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.RenderItemAdapter.LJIIZILJ, 0, 0, 0, 0, 0, null, 4056);
        }
        if (((com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.RenderItemAdapter) aLambdaS23S0100001_20.l0).LJFF) {
            C848730XBc.LIZJ(Row, "sticker_icon", Integer.valueOf(R.id.igf), -1, -1, 0, 0, com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.RenderItemAdapter.LJIJ, 0, 0, 0, 0, 0, null, 4056);
        }
        com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.RenderItemAdapter renderItemAdapter = (com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.RenderItemAdapter) aLambdaS23S0100001_20.l0;
        if (renderItemAdapter.LJI) {
            C848730XBc.LIZJ(Row, "author_tag", null, -2, -2, 0, (int) renderItemAdapter.LJIILIIL.LIZ.getItemPaddingTop(), com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.RenderItemAdapter.LJIJI, (int) ((com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.RenderItemAdapter) aLambdaS23S0100001_20.l0).LJIILIIL.LIZ.getItemPaddingBottom(), 0, 0, 0, 0, null, 3977);
        }
        C848730XBc.LIZJ(Row, "content_text", Integer.valueOf(R.id.igg), 0, 0, 0, (int) ((com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.RenderItemAdapter) aLambdaS23S0100001_20.l0).LJIILIIL.LIZ.getItemPaddingTop(), 0, (int) ((com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.RenderItemAdapter) aLambdaS23S0100001_20.l0).LJIILIIL.LIZ.getItemPaddingBottom(), 0, 0, 0, 0, new ALambdaS904S0100000_20((com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.RenderItemAdapter) aLambdaS23S0100001_20.l0, 155), 1966);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S0100001_20(RenderItemAdapter renderItemAdapter, float f, int i) {
        super(1);
        this.$t = i;
        this.l0 = renderItemAdapter;
        this.f1 = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S0100001_20(com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.RenderItemAdapter renderItemAdapter, float f, int i) {
        super(1);
        this.$t = i;
        this.l0 = renderItemAdapter;
        this.f1 = f;
    }
}
