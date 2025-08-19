package kotlin.jvm.internal;

import X.C320320CaJ;
import X.C591650N2i;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt;
import com.bytedance.android.shopping.mall.homepage.card.common.feedback.FeedBackWidget;
import com.bytedance.android.shopping.mall.homepage.card.common.feedback.FeedbackData;
import com.bytedance.android.shopping.mall.homepage.card.common.feedback.FeedbackModel;
import com.bytedance.android.shopping.mall.homepage.card.common.feedback.FeedbackView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public class ALambdaS19S0100001_14 extends Lambda implements Function1 {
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
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS19S0100001_14 aLambdaS19S0100001_14, Object obj) {
        BaseViewHolder it = (BaseViewHolder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        float playAreaTop = ((ECHybridRecyclerView) aLambdaS19S0100001_14.l0).getPlayAreaTop();
        float y = it.itemView.getY();
        boolean z = false;
        if (playAreaTop <= y && y <= aLambdaS19S0100001_14.f1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS19S0100001_14 aLambdaS19S0100001_14, Object obj) {
        BaseViewHolder it = (BaseViewHolder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        float playAreaBottom = ((ECHybridRecyclerView) aLambdaS19S0100001_14.l0).getPlayAreaBottom();
        float y = it.itemView.getY();
        boolean z = false;
        if (aLambdaS19S0100001_14.f1 <= y && y <= playAreaBottom) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS19S0100001_14 aLambdaS19S0100001_14, Object obj) {
        FeedbackData feedbackData = (FeedbackData) obj;
        Intrinsics.checkNotNullParameter(feedbackData, "feedbackData");
        FeedbackModel feedbackModelLIZ = C320320CaJ.LIZ(feedbackData, ((FeedBackWidget) aLambdaS19S0100001_14.l0).LIZIZ);
        feedbackModelLIZ.LJII = new ALambdaS539S0200000_14((FeedBackWidget) aLambdaS19S0100001_14.l0, feedbackData, 60);
        feedbackModelLIZ.LJI = new ALambdaS237S0300000_14((FeedBackWidget) aLambdaS19S0100001_14.l0, feedbackModelLIZ, feedbackData, 31);
        feedbackModelLIZ.LJIIIZ = new ALambdaS539S0200000_14((FeedBackWidget) aLambdaS19S0100001_14.l0, feedbackData, 61);
        feedbackModelLIZ.LJIIJ = new ALambdaS539S0200000_14((FeedBackWidget) aLambdaS19S0100001_14.l0, feedbackData, 62);
        feedbackModelLIZ.LJIIIIZZ = new ALambdaS539S0200000_14((FeedBackWidget) aLambdaS19S0100001_14.l0, feedbackData, 63);
        FeedbackView feedbackView = ((FeedBackWidget) aLambdaS19S0100001_14.l0).LIZLLL;
        if (feedbackView != null) {
            feedbackView.T1(feedbackModelLIZ, aLambdaS19S0100001_14.f1);
        }
        BaseViewHolder baseViewHolder = ((FeedBackWidget) aLambdaS19S0100001_14.l0).LIZ;
        Intrinsics.checkNotNullParameter(baseViewHolder, "<this>");
        ToolsKt.LJIJJLI(baseViewHolder, "show_ecom_dislike", "c9582.d09069", C591650N2i.LIZIZ(baseViewHolder, feedbackData), null);
        if (feedbackModelLIZ.LJ) {
            BaseViewHolder baseViewHolder2 = ((FeedBackWidget) aLambdaS19S0100001_14.l0).LIZ;
            Intrinsics.checkNotNullParameter(baseViewHolder2, "<this>");
            ToolsKt.LJIJJLI(baseViewHolder2, "show_ecom_similar", "c9582.d1455", C591650N2i.LIZIZ(baseViewHolder2, feedbackData), null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S0100001_14(FeedBackWidget feedBackWidget, float f, int i) {
        super(1);
        this.$t = i;
        this.l0 = feedBackWidget;
        this.f1 = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S0100001_14(ECHybridRecyclerView eCHybridRecyclerView, float f, int i) {
        super(1);
        this.$t = i;
        this.l0 = eCHybridRecyclerView;
        this.f1 = f;
    }
}
