package kotlin.jvm.internal;

import X.C1310040k5P;
import X.C1338990kq6;
import X.C1665620tKv;
import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.StickersContainerUnify;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.sticker.reply.comment.ConsumeCommentStickerOldView;
import com.ss.android.ugc.aweme.teen.search.general.recyclerview.GeneralFeedRecyclerViewHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes22.dex */
public class ALambdaS5S0402000_28 extends Lambda implements Function0 {
    public final int $t;
    public int i4;
    public int i5;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S0402000_28 aLambdaS5S0402000_28) {
        Object tag;
        if (((RecyclerView) aLambdaS5S0402000_28.l2).hasPendingAdapterUpdates()) {
            C1310040k5P.LIZIZ("GeneralFeedRecyclerViewHelper", "scrollToPosition hasPendingAdapterUpdates in ScrollToPositionLayoutChangeListener");
            return Boolean.FALSE;
        }
        GeneralFeedRecyclerViewHelper generalFeedRecyclerViewHelper = (GeneralFeedRecyclerViewHelper) aLambdaS5S0402000_28.l3;
        RecyclerView recyclerView = (RecyclerView) aLambdaS5S0402000_28.l2;
        int i = aLambdaS5S0402000_28.i4;
        generalFeedRecyclerViewHelper.getClass();
        if (!GeneralFeedRecyclerViewHelper.LIZLLL(recyclerView, true, i)) {
            C1310040k5P.LIZIZ("GeneralFeedRecyclerViewHelper", "scrollToPosition stop at wrong position in ScrollToPositionLayoutChangeListener");
            return Boolean.TRUE;
        }
        View viewFindViewByPosition = ((LinearLayoutManager) aLambdaS5S0402000_28.l1).findViewByPosition(aLambdaS5S0402000_28.i4);
        GeneralFeedRecyclerViewHelper generalFeedRecyclerViewHelper2 = (GeneralFeedRecyclerViewHelper) aLambdaS5S0402000_28.l3;
        generalFeedRecyclerViewHelper2.getClass();
        RecyclerView recyclerView2 = null;
        if (viewFindViewByPosition != null) {
            tag = viewFindViewByPosition.getTag(R.id.z92);
        } else {
            tag = null;
        }
        if (tag instanceof RecyclerView) {
            recyclerView2 = (RecyclerView) tag;
        }
        generalFeedRecyclerViewHelper2.LIZJ(recyclerView2, aLambdaS5S0402000_28.i5, (Function0) aLambdaS5S0402000_28.l0);
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S0402000_28 aLambdaS5S0402000_28) {
        float x = ((NormalTrackTimeStamp) aLambdaS5S0402000_28.l1).getX();
        float y = ((NormalTrackTimeStamp) aLambdaS5S0402000_28.l1).getY();
        if (StickersContainerUnify.useNewStickerPosition((InteractStickerStruct) aLambdaS5S0402000_28.l2)) {
            x = ((NormalTrackTimeStamp) aLambdaS5S0402000_28.l1).getGlobalX();
            y = ((NormalTrackTimeStamp) aLambdaS5S0402000_28.l1).getGlobalY();
        }
        ConsumeCommentStickerOldView consumeCommentStickerOldView = (ConsumeCommentStickerOldView) aLambdaS5S0402000_28.l3;
        Float scale = ((NormalTrackTimeStamp) aLambdaS5S0402000_28.l1).getScale();
        Intrinsics.checkNotNullExpressionValue(scale, "getScale(...)");
        consumeCommentStickerOldView.setScaleX(scale.floatValue());
        ConsumeCommentStickerOldView consumeCommentStickerOldView2 = (ConsumeCommentStickerOldView) aLambdaS5S0402000_28.l3;
        Float scale2 = ((NormalTrackTimeStamp) aLambdaS5S0402000_28.l1).getScale();
        Intrinsics.checkNotNullExpressionValue(scale2, "getScale(...)");
        consumeCommentStickerOldView2.setScaleY(scale2.floatValue());
        PointF pointF = new PointF(((aLambdaS5S0402000_28.i5 * x) + ((C1665620tKv) aLambdaS5S0402000_28.l0).LIZJ) - ((((ConsumeCommentStickerOldView) aLambdaS5S0402000_28.l3).getWidth() * ((ConsumeCommentStickerOldView) aLambdaS5S0402000_28.l3).getScaleX()) / 2.0f), ((aLambdaS5S0402000_28.i4 * y) + ((C1665620tKv) aLambdaS5S0402000_28.l0).LIZLLL) - ((((ConsumeCommentStickerOldView) aLambdaS5S0402000_28.l3).getHeight() * ((ConsumeCommentStickerOldView) aLambdaS5S0402000_28.l3).getScaleY()) / 2.0f));
        ((ConsumeCommentStickerOldView) aLambdaS5S0402000_28.l3).setX(pointF.x);
        ((ConsumeCommentStickerOldView) aLambdaS5S0402000_28.l3).setY(pointF.y);
        ((ConsumeCommentStickerOldView) aLambdaS5S0402000_28.l3).setPivotX(0.0f);
        ((ConsumeCommentStickerOldView) aLambdaS5S0402000_28.l3).setPivotY(0.0f);
        ((ConsumeCommentStickerOldView) aLambdaS5S0402000_28.l3).setRotation(((NormalTrackTimeStamp) aLambdaS5S0402000_28.l1).getRotation());
        ConsumeCommentStickerOldView consumeCommentStickerOldView3 = (ConsumeCommentStickerOldView) aLambdaS5S0402000_28.l3;
        consumeCommentStickerOldView3.getClass();
        C1338990kq6.LIZIZ(consumeCommentStickerOldView3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS5S0402000_28(RecyclerView recyclerView, RecyclerView recyclerView2, GeneralFeedRecyclerViewHelper generalFeedRecyclerViewHelper, int i, LinearLayoutManager linearLayoutManager, int i2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l2 = recyclerView;
        this.l3 = recyclerView2;
        this.i4 = generalFeedRecyclerViewHelper;
        this.l1 = i;
        this.i5 = linearLayoutManager;
        this.l0 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S0402000_28(NormalTrackTimeStamp normalTrackTimeStamp, InteractStickerStruct interactStickerStruct, ConsumeCommentStickerOldView consumeCommentStickerOldView, int i, C1665620tKv c1665620tKv, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l1 = normalTrackTimeStamp;
        this.l2 = interactStickerStruct;
        this.l3 = consumeCommentStickerOldView;
        this.i5 = i;
        this.l0 = c1665620tKv;
        this.i4 = i2;
    }
}
