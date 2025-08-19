package kotlin.jvm.internal;

import X.C1037420czh;
import X.C1037630d02;
import X.C1038530d1U;
import X.C1039380d2r;
import X.C1040170d48;
import X.C1059610dZU;
import X.C1063160dfD;
import X.C1063740dg9;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.comment.CommentActionParams;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState;
import com.ss.android.ugc.aweme.comment.model.CommentDividerItem;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.model.TranslateStatus;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes18.dex */
public class ALambdaS38S0001000_24 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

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
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S0001000_24(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS38S0001000_24 aLambdaS38S0001000_24, Object obj) {
        CommentActionParams it = (CommentActionParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJIILL = aLambdaS38S0001000_24.i0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS38S0001000_24 aLambdaS38S0001000_24, Object obj) {
        C1038530d1U setState = (C1038530d1U) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        int i = aLambdaS38S0001000_24.i0;
        String ipText = setState.LIZ;
        setState.getClass();
        Intrinsics.checkNotNullParameter(ipText, "ipText");
        return new C1038530d1U(ipText, i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS38S0001000_24 aLambdaS38S0001000_24, Object obj) {
        CommentListModuleState updateViewState = (CommentListModuleState) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        CommentListModuleState commentListModuleStateLIZ = CommentListModuleState.LIZ(CollectionsKt___CollectionsKt.toList(updateViewState.LIZ));
        int i = aLambdaS38S0001000_24.i0;
        commentListModuleStateLIZ.LIZIZ(CommentListModuleState.ActionType.CHANGED);
        commentListModuleStateLIZ.LIZJ = i;
        commentListModuleStateLIZ.LIZLLL = 1;
        return commentListModuleStateLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS38S0001000_24 aLambdaS38S0001000_24, Object obj) {
        C1063740dg9 updateViewState = (C1063740dg9) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        return new C1063740dg9(null, null, null, null, false, null, Integer.valueOf(aLambdaS38S0001000_24.i0), updateViewState.LJII + 1, 62);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS38S0001000_24 aLambdaS38S0001000_24, Object obj) {
        CommentActionParams it = (CommentActionParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJIJ = CommentActionParams.ShareDialogShowFrom.LONG_PRESS;
        it.LJIILL = aLambdaS38S0001000_24.i0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS38S0001000_24 aLambdaS38S0001000_24, Object obj) {
        C1039380d2r setState = (C1039380d2r) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        int i = aLambdaS38S0001000_24.i0;
        String timeText = setState.LIZ;
        int i2 = setState.LIZJ;
        Intrinsics.checkNotNullParameter(timeText, "timeText");
        return new C1039380d2r(timeText, i, i2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS38S0001000_24 aLambdaS38S0001000_24, Object obj) {
        C1040170d48 setState = (C1040170d48) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        int i = aLambdaS38S0001000_24.i0;
        TranslateStatus translateStatus = setState.LIZIZ;
        CommentItemViewState commentItemViewState = setState.LIZJ;
        setState.getClass();
        return new C1040170d48(i, translateStatus, commentItemViewState);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS38S0001000_24 aLambdaS38S0001000_24, Object obj) {
        C1037420czh updateViewState = (C1037420czh) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        return new C1037420czh(new C1063160dfD(Integer.valueOf(aLambdaS38S0001000_24.i0)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS38S0001000_24 aLambdaS38S0001000_24, Object obj) {
        C1037630d02 updateViewState = (C1037630d02) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        return new C1037630d02(new C1063160dfD(Integer.valueOf(aLambdaS38S0001000_24.i0)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS38S0001000_24 aLambdaS38S0001000_24, Object obj) {
        CommentListModuleState updateViewState = (CommentListModuleState) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) updateViewState.LIZ);
        mutableList.remove(aLambdaS38S0001000_24.i0);
        CommentListModuleState commentListModuleStateLIZ = CommentListModuleState.LIZ(CollectionsKt___CollectionsKt.toList(mutableList));
        commentListModuleStateLIZ.LIZIZ(CommentListModuleState.ActionType.AUTO_DIFF);
        return commentListModuleStateLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS38S0001000_24 aLambdaS38S0001000_24, Object obj) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View view = (View) obj;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m9u)) != null) {
            int i2 = aLambdaS38S0001000_24.i0;
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                i = marginLayoutParams.rightMargin;
            } else {
                i = 0;
            }
            if (i != i2) {
                ViewExKt.updateMarginRight(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, i2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS38S0001000_24 aLambdaS38S0001000_24, Object obj) {
        if (((BaseResponse) obj).status_code == 0) {
            boolean z = C1059610dZU.LIZ;
            AccountProxyService.userService().getCurUser().setAiCmtExposure(aLambdaS38S0001000_24.i0);
            C1059610dZU.LIZJ.clear();
            C1059610dZU.LIZLLL.clear();
        } else {
            boolean z2 = C1059610dZU.LIZ;
            C1059610dZU.LIZ = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS38S0001000_24 aLambdaS38S0001000_24, Object obj) {
        CommentListModuleState updateViewState = (CommentListModuleState) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) updateViewState.LIZ);
        int i = aLambdaS38S0001000_24.i0;
        mutableList.remove(i);
        mutableList.remove(i);
        CommentListModuleState commentListModuleStateLIZ = CommentListModuleState.LIZ(mutableList);
        int i2 = aLambdaS38S0001000_24.i0;
        commentListModuleStateLIZ.LIZIZ(CommentListModuleState.ActionType.DELETE);
        commentListModuleStateLIZ.LIZJ = i2;
        commentListModuleStateLIZ.LIZLLL = 2;
        return commentListModuleStateLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS38S0001000_24 aLambdaS38S0001000_24, Object obj) {
        CommentListModuleState updateViewState = (CommentListModuleState) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) updateViewState.LIZ);
        mutableList.remove(aLambdaS38S0001000_24.i0);
        CommentListModuleState commentListModuleStateLIZ = CommentListModuleState.LIZ(mutableList);
        int i = aLambdaS38S0001000_24.i0;
        commentListModuleStateLIZ.LIZIZ(CommentListModuleState.ActionType.DELETE);
        commentListModuleStateLIZ.LIZJ = i;
        commentListModuleStateLIZ.LIZLLL = 1;
        return commentListModuleStateLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS38S0001000_24 aLambdaS38S0001000_24, Object obj) {
        CommentListModuleState updateViewState = (CommentListModuleState) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) updateViewState.LIZ);
        mutableList.add(aLambdaS38S0001000_24.i0, new CommentDividerItem());
        CommentListModuleState commentListModuleStateLIZ = CommentListModuleState.LIZ(mutableList);
        int i = aLambdaS38S0001000_24.i0;
        commentListModuleStateLIZ.LIZIZ(CommentListModuleState.ActionType.INSERT);
        commentListModuleStateLIZ.LIZJ = i;
        commentListModuleStateLIZ.LIZLLL = 1;
        return commentListModuleStateLIZ;
    }
}
