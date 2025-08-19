package kotlin.jvm.internal;

import X.C1043240d95;
import X.C1043250d96;
import X.C1043750d9u;
import X.C1043910dAA;
import X.C1053000dOp;
import X.C1056400dUJ;
import X.C1657060t77;
import X.InterfaceC1047640dGB;
import X.InterfaceC1049520dJD;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.refactor.CommentListRecyclerUiModule;
import com.ss.android.ugc.aweme.comment.model.CommentZeroPanelInfo;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.comment.ui.page.ability.impl.CommentPageAbilityImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes18.dex */
public class ALambdaS200S1100000_24 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS200S1100000_24 aLambdaS200S1100000_24) {
        InterfaceC1047640dGB interfaceC1047640dGB = (InterfaceC1047640dGB) C1056400dUJ.LIZ(InterfaceC1047640dGB.class, (LifecycleOwner) aLambdaS200S1100000_24.l1);
        if (interfaceC1047640dGB != null) {
            interfaceC1047640dGB.DL0(aLambdaS200S1100000_24.s0, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS200S1100000_24 aLambdaS200S1100000_24) {
        String aid;
        if (((C1657060t77) aLambdaS200S1100000_24.l1).b0()) {
            Aweme aweme = ((C1657060t77) aLambdaS200S1100000_24.l1).j;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (TextUtils.equals(aid, aLambdaS200S1100000_24.s0)) {
                ((C1657060t77) aLambdaS200S1100000_24.l1).c0();
                ((C1657060t77) aLambdaS200S1100000_24.l1).d0();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS200S1100000_24 aLambdaS200S1100000_24) {
        ((CommentPageAbilityImpl) aLambdaS200S1100000_24.l1).jz(aLambdaS200S1100000_24.s0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideByAction delay end:");
        sb.append(System.currentTimeMillis());
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS200S1100000_24 aLambdaS200S1100000_24) {
        int iIntValue;
        InterfaceC1049520dJD interfaceC1049520dJD = ((CommentListRecyclerUiModule) aLambdaS200S1100000_24.l1).i.G;
        String enterFrom = null;
        if (interfaceC1049520dJD != null) {
            interfaceC1049520dJD.LJII("click_comment_guide_footer", null, null);
        }
        CommentListRecyclerUiModule commentListRecyclerUiModule = (CommentListRecyclerUiModule) aLambdaS200S1100000_24.l1;
        CommentZeroPanelInfo commentZeroPanelInfo = commentListRecyclerUiModule.i.V;
        Integer numValueOf = Integer.valueOf(C1043910dAA.LIZJ(commentListRecyclerUiModule.im()));
        Integer num = ((CommentListRecyclerUiModule) aLambdaS200S1100000_24.l1).i.W;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        CommentRoot<?> value = ((CommentListRecyclerUiModule) aLambdaS200S1100000_24.l1).i.a.getValue();
        VideoCommentPageParam videoCommentPageParamLJJIJ = ((CommentListRecyclerUiModule) aLambdaS200S1100000_24.l1).LJJIJ();
        if (videoCommentPageParamLJJIJ != null) {
            enterFrom = videoCommentPageParamLJJIJ.getEnterFrom();
        }
        C1043240d95.LIZ(new C1043250d96("click", "link", commentZeroPanelInfo, numValueOf, iIntValue, value, enterFrom, aLambdaS200S1100000_24.s0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS200S1100000_24 aLambdaS200S1100000_24) {
        CommentZeroPanelInfo commentZeroPanelInfo;
        int iIntValue;
        CommentRoot<?> value;
        MutableLiveData<CommentRoot<?>> mutableLiveData;
        Integer num;
        InterfaceC1049520dJD interfaceC1049520dJD;
        C1043750d9u c1043750d9u = ((CommentViewDelegate) aLambdaS200S1100000_24.l1).g;
        String enterFrom = null;
        if (c1043750d9u != null && (interfaceC1049520dJD = c1043750d9u.G) != null) {
            interfaceC1049520dJD.LJII("click_comment_guide_footer", null, null);
        }
        CommentViewDelegate commentViewDelegate = (CommentViewDelegate) aLambdaS200S1100000_24.l1;
        C1043750d9u c1043750d9u2 = commentViewDelegate.g;
        if (c1043750d9u2 != null) {
            commentZeroPanelInfo = c1043750d9u2.V;
        } else {
            commentZeroPanelInfo = null;
        }
        Integer numValueOf = Integer.valueOf(C1043910dAA.LIZJ(commentViewDelegate.LIZJ()));
        C1043750d9u c1043750d9u3 = ((CommentViewDelegate) aLambdaS200S1100000_24.l1).g;
        if (c1043750d9u3 != null && (num = c1043750d9u3.W) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        C1043750d9u c1043750d9u4 = ((CommentViewDelegate) aLambdaS200S1100000_24.l1).g;
        if (c1043750d9u4 != null && (mutableLiveData = c1043750d9u4.a) != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        VideoCommentPageParam videoCommentPageParamLIZLLL = ((CommentViewDelegate) aLambdaS200S1100000_24.l1).LIZLLL();
        if (videoCommentPageParamLIZLLL != null) {
            enterFrom = videoCommentPageParamLIZLLL.getEnterFrom();
        }
        C1043240d95.LIZ(new C1043250d96("click", "link", commentZeroPanelInfo, numValueOf, iIntValue, value, enterFrom, aLambdaS200S1100000_24.s0));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS200S1100000_24(CommentListRecyclerUiModule commentListRecyclerUiModule, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = commentListRecyclerUiModule;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS200S1100000_24(C1657060t77 c1657060t77, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1657060t77;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS200S1100000_24(CommentPageAbilityImpl commentPageAbilityImpl, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = commentPageAbilityImpl;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS200S1100000_24(LifecycleOwner lifecycleOwner, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = lifecycleOwner;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS200S1100000_24(CommentViewDelegate commentViewDelegate, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = commentViewDelegate;
        this.s0 = str;
    }
}
