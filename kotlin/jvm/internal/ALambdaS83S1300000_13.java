package kotlin.jvm.internal;

import X.C0MK6;
import X.C1724700usD;
import X.C1BTL;
import X.C569790MGg;
import X.InterfaceC1659530tB6;
import android.content.Context;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.card.NewShootTogetherViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.NewShootTogetherHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.view.IMNewShootTogetherDetailDialog;
import com.ss.android.ugc.aweme.im.service.service.IExternalSTService;
import com.ss.android.ugc.aweme.pad_impl.detail_feed.PadDetailPageAutoPlayComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes6.dex */
public class ALambdaS83S1300000_13 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS83S1300000_13 aLambdaS83S1300000_13) {
        InterfaceC1659530tB6 feedContextNullable;
        IDetailFeedContext<FeedParam> detailFeedContext = ((PadDetailPageAutoPlayComponent) aLambdaS83S1300000_13.l3).getDetailFeedContext();
        if (detailFeedContext != null && (feedContextNullable = detailFeedContext.getFeedContextNullable()) != null && feedContextNullable.getContextP() != null) {
            C1BTL.LIZIZ.LIZIZ((Context) aLambdaS83S1300000_13.l2, aLambdaS83S1300000_13.s0, "detail_page", (RelativeLayout) aLambdaS83S1300000_13.l1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [T, com.ss.android.ugc.aweme.im.sdk.chat.view.IMNewShootTogetherDetailDialog] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS83S1300000_13 aLambdaS83S1300000_13) {
        FragmentActivity fragmentActivity;
        C1724700usD.LJIIL(((NewShootTogetherViewHolder) aLambdaS83S1300000_13.l3).Z2());
        Context context = ((NewShootTogetherViewHolder) aLambdaS83S1300000_13.l3).itemView.getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            C0MK6 c0mk6 = (C0MK6) aLambdaS83S1300000_13.l2;
            IExternalSTService.AIPhotoDetailParticipateParams aIPhotoDetailParticipateParamsLIZ = NewShootTogetherHelper.LIZ(fragmentActivity, c0mk6.LIZ, (NewShootTogetherContent) c0mk6.LIZIZ, "chat", "click_group_photo_card", new ALambdaS844S0100000_13((NewShootTogetherViewHolder) aLambdaS83S1300000_13.l3, 556), new ALambdaS182S1200000_13((NewShootTogetherViewHolder) aLambdaS83S1300000_13.l3, (NewShootTogetherViewHolder) aLambdaS83S1300000_13.s0, (String) aLambdaS83S1300000_13.l1, (Ref.ObjectRef<IMNewShootTogetherDetailDialog>) 1), new ALambdaS844S0100000_13((NewShootTogetherViewHolder) aLambdaS83S1300000_13.l3, 557), null);
            if (aIPhotoDetailParticipateParamsLIZ != null) {
                Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS83S1300000_13.l1;
                IMNewShootTogetherDetailDialog.Companion.getClass();
                objectRef.element = C569790MGg.LIZ(fragmentActivity, aIPhotoDetailParticipateParamsLIZ);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS83S1300000_13(NewShootTogetherViewHolder newShootTogetherViewHolder, NewShootTogetherViewHolder newShootTogetherViewHolder2, C0MK6 c0mk6, Ref.ObjectRef<IMNewShootTogetherDetailDialog> objectRef, String str) {
        super(0);
        this.$t = str;
        this.l3 = newShootTogetherViewHolder;
        this.l2 = newShootTogetherViewHolder2;
        this.l1 = c0mk6;
        this.s0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS83S1300000_13(PadDetailPageAutoPlayComponent padDetailPageAutoPlayComponent, RelativeLayout relativeLayout, Context context, String str, int i) {
        super(0);
        this.$t = i;
        this.l3 = padDetailPageAutoPlayComponent;
        this.l1 = relativeLayout;
        this.l2 = context;
        this.s0 = str;
    }
}
