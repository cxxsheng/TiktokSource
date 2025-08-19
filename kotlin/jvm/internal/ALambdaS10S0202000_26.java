package kotlin.jvm.internal;

import X.C1219210hiu;
import android.graphics.drawable.GradientDrawable;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.detail_page_panel.constant.DetailPagePanelLifecycle;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.c2feed.DPPC2FeedOptComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes20.dex */
public class ALambdaS10S0202000_26 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public int i3;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS10S0202000_26 aLambdaS10S0202000_26, Object obj) {
        GradientDrawable gradientDrawable = (GradientDrawable) obj;
        if (gradientDrawable != null) {
            gradientDrawable.setColors(new int[]{aLambdaS10S0202000_26.i3, aLambdaS10S0202000_26.i2, ((C1219210hiu) aLambdaS10S0202000_26.l1).LIZLLL()});
            float f = ((Ref.FloatRef) aLambdaS10S0202000_26.l0).element;
            gradientDrawable.setGradientCenter(f, f);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS10S0202000_26 aLambdaS10S0202000_26, Object obj) {
        if (DetailPagePanelLifecycle.SHOW == ((DetailPagePanelLifecycle) obj)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            DPPC2FeedOptComponent dPPC2FeedOptComponent = (DPPC2FeedOptComponent) aLambdaS10S0202000_26.l1;
            RecyclerView recyclerView = (RecyclerView) aLambdaS10S0202000_26.l0;
            int i = aLambdaS10S0202000_26.i3;
            dPPC2FeedOptComponent.getClass();
            DPPC2FeedOptComponent.LJJIIJZLJL(recyclerView, i, 4);
            DPPC2FeedOptComponent dPPC2FeedOptComponent2 = (DPPC2FeedOptComponent) aLambdaS10S0202000_26.l1;
            RecyclerView recyclerView2 = (RecyclerView) aLambdaS10S0202000_26.l0;
            int i2 = aLambdaS10S0202000_26.i2;
            dPPC2FeedOptComponent2.getClass();
            DPPC2FeedOptComponent.LJJIIJZLJL(recyclerView2, i2, 4);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPanelExpend preCreateViewHolder cost: ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            StringBuilderCache.release(sb);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S0202000_26(DPPC2FeedOptComponent dPPC2FeedOptComponent, RecyclerView recyclerView, int i, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l1 = dPPC2FeedOptComponent;
        this.l0 = recyclerView;
        this.i3 = i;
        this.i2 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S0202000_26(int i, int i2, C1219210hiu c1219210hiu, Ref.FloatRef floatRef, int i3) {
        super(1);
        this.$t = i3;
        this.i3 = i;
        this.i2 = i2;
        this.l1 = c1219210hiu;
        this.l0 = floatRef;
    }
}
