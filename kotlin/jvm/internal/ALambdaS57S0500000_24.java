package kotlin.jvm.internal;

import X.C0FEA;
import X.C1064410dhE;
import X.C1069070dok;
import X.C1069500dpR;
import X.C1069510dpS;
import X.C1093720eSV;
import X.C2253641D2p;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.bytedance.sdk.account.utils.ToastUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.feed.share.long_click.FeedQuickSharePopupWindow;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.IMShareAction;
import com.ss.android.ugc.aweme.im.sdk.comment.CommentLongPressImModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes18.dex */
public class ALambdaS57S0500000_24 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS57S0500000_24 aLambdaS57S0500000_24) {
        FeedQuickSharePopupWindow feedQuickSharePopupWindow = (FeedQuickSharePopupWindow) aLambdaS57S0500000_24.l4;
        SharePackage sharePackage = (SharePackage) aLambdaS57S0500000_24.l2;
        feedQuickSharePopupWindow.getClass();
        Intrinsics.checkNotNullParameter(sharePackage, "<this>");
        Bundle bundle = new Bundle();
        bundle.putString("platform", "chat_head");
        bundle.putString("enter_method", "press_share_button");
        sharePackage.getExtras().putBundle("multi_share_panel_model", bundle);
        new IMShareAction((ActionsManager) aLambdaS57S0500000_24.l0, (IMContact) aLambdaS57S0500000_24.l1, false, (SharePackage) aLambdaS57S0500000_24.l2, null, 20).LIZ((View) aLambdaS57S0500000_24.l3);
        C2253641D2p c2253641D2p = C2253641D2p.LIZIZ;
        C1093720eSV c1093720eSV = ((FeedQuickSharePopupWindow) aLambdaS57S0500000_24.l4).a;
        c2253641D2p.LJJZZIII(c1093720eSV.LIZJ, c1093720eSV.LIZIZ, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS57S0500000_24 aLambdaS57S0500000_24) {
        Map<String, Object> linkedHashMap;
        VideoCommentPageParam videoCommentPageParam = C1064410dhE.LIZ((C1069070dok) aLambdaS57S0500000_24.l0).LJIIL;
        if (videoCommentPageParam == null || (linkedHashMap = videoCommentPageParam.getExtra()) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        C1069500dpR c1069500dpR = (C1069500dpR) aLambdaS57S0500000_24.l4;
        CommentLongPressImModel commentLongPressImModel = (CommentLongPressImModel) aLambdaS57S0500000_24.l1;
        View view = (View) aLambdaS57S0500000_24.l3;
        c1069500dpR.getClass();
        if (C1069510dpS.LJI(c1069500dpR, commentLongPressImModel, view, linkedHashMap)) {
            ((CommentLongPressImModel) aLambdaS57S0500000_24.l1).getClass();
            C1069500dpR c1069500dpR2 = (C1069500dpR) aLambdaS57S0500000_24.l4;
            CommentLongPressImModel commentLongPressImModel2 = (CommentLongPressImModel) aLambdaS57S0500000_24.l1;
            c1069500dpR2.LIZ(commentLongPressImModel2.l, commentLongPressImModel2.k, commentLongPressImModel2.f10671m, commentLongPressImModel2.j, "click_share_comment", linkedHashMap);
            ToastUtils.showToast(((View) aLambdaS57S0500000_24.l3).getContext(), C0FEA.LIZ(R.string.__res_0x7f117ac9));
            ((C1069500dpR) aLambdaS57S0500000_24.l4).getClass();
            C1069500dpR c1069500dpR3 = (C1069500dpR) aLambdaS57S0500000_24.l4;
            TextView textView = (TextView) aLambdaS57S0500000_24.l2;
            c1069500dpR3.getClass();
            C1069500dpR.LIZLLL(textView, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS57S0500000_24(C1069070dok c1069070dok, C1069500dpR c1069500dpR, CommentLongPressImModel commentLongPressImModel, View view, TextView textView, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1069070dok;
        this.l4 = c1069500dpR;
        this.l1 = commentLongPressImModel;
        this.l3 = view;
        this.l2 = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS57S0500000_24(FeedQuickSharePopupWindow feedQuickSharePopupWindow, SharePackage sharePackage, ActionsManager actionsManager, IMContact iMContact, View view, int i) {
        super(0);
        this.$t = i;
        this.l4 = feedQuickSharePopupWindow;
        this.l2 = sharePackage;
        this.l0 = actionsManager;
        this.l1 = iMContact;
        this.l3 = view;
    }
}
