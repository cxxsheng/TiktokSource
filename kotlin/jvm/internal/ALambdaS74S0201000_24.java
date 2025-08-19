package kotlin.jvm.internal;

import X.C01XB;
import X.C1026570ciC;
import X.C1026620ciH;
import X.C1026790ciY;
import X.C1042320d7b;
import X.C1045560dCp;
import X.C1074320dxD;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.article.ArticleDetailParams;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentDividerItem;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.bubble.BubbleInfo;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum.BizType;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.widget.MallGuideBubbleWidget;
import com.ss.android.ugc.aweme.searcharticle.detail.presenter.ArticleBottomDiggBtnPresenter;
import com.ss.android.ugc.awemepushapi.DefaultHubbleIHubblePushGuideServiceImpl;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes18.dex */
public class ALambdaS74S0201000_24 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS74S0201000_24 aLambdaS74S0201000_24, Object obj) {
        C1074320dxD it = (C1074320dxD) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((ArticleBottomDiggBtnPresenter) aLambdaS74S0201000_24.l1).b = false;
        if (aLambdaS74S0201000_24.i2 == 1) {
            DefaultHubbleIHubblePushGuideServiceImpl.LIZJ().LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS74S0201000_24 aLambdaS74S0201000_24, Object obj) {
        CommentListModuleState updateViewState = (CommentListModuleState) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) aLambdaS74S0201000_24.l1);
        mutableList.add(aLambdaS74S0201000_24.i2, new CommentItemViewState((Comment) aLambdaS74S0201000_24.l0));
        updateViewState.getClass();
        CommentListModuleState commentListModuleStateLIZ = CommentListModuleState.LIZ(mutableList);
        int i = aLambdaS74S0201000_24.i2;
        commentListModuleStateLIZ.LIZIZ(CommentListModuleState.ActionType.INSERT);
        commentListModuleStateLIZ.LIZJ = i;
        commentListModuleStateLIZ.LIZLLL = 1;
        commentListModuleStateLIZ.LJFF = i + 1;
        return commentListModuleStateLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS74S0201000_24 aLambdaS74S0201000_24, Object obj) {
        CommentListModuleState updateViewState = (CommentListModuleState) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) aLambdaS74S0201000_24.l0);
        int i = aLambdaS74S0201000_24.i2;
        mutableList.add(i, (CommentItemViewState) aLambdaS74S0201000_24.l1);
        int i2 = 1;
        if (C1042320d7b.LIZ() && i != mutableList.size() - 1) {
            int i3 = i + 1;
            if (!C1045560dCp.LIZIZ((ICommentItem) CollectionsKt___CollectionsKt.getOrNull(mutableList, i3))) {
                mutableList.add(i3, new CommentDividerItem());
            }
        }
        updateViewState.getClass();
        CommentListModuleState commentListModuleStateLIZ = CommentListModuleState.LIZ(mutableList);
        int i4 = aLambdaS74S0201000_24.i2;
        commentListModuleStateLIZ.LIZIZ(CommentListModuleState.ActionType.INSERT);
        commentListModuleStateLIZ.LIZJ = i4;
        if (C1045560dCp.LIZ((ICommentItem) CollectionsKt___CollectionsKt.getOrNull(commentListModuleStateLIZ.LIZ, i4 + 1))) {
            i2 = 2;
        }
        commentListModuleStateLIZ.LIZLLL = i2;
        return commentListModuleStateLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS74S0201000_24 aLambdaS74S0201000_24, Object obj) {
        CommentListModuleState updateViewState = (CommentListModuleState) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) aLambdaS74S0201000_24.l1);
        int i = aLambdaS74S0201000_24.i2;
        mutableList.add(i, (CommentItemViewState) aLambdaS74S0201000_24.l0);
        int i2 = 1;
        if (C1042320d7b.LIZ() && i != mutableList.size() - 1) {
            int i3 = i + 1;
            if (!C1045560dCp.LIZIZ((ICommentItem) CollectionsKt___CollectionsKt.getOrNull(mutableList, i3))) {
                mutableList.add(i3, new CommentDividerItem());
            }
        }
        updateViewState.getClass();
        CommentListModuleState commentListModuleStateLIZ = CommentListModuleState.LIZ(mutableList);
        int i4 = aLambdaS74S0201000_24.i2;
        List list = (List) aLambdaS74S0201000_24.l1;
        commentListModuleStateLIZ.LIZIZ(CommentListModuleState.ActionType.INSERT);
        commentListModuleStateLIZ.LIZJ = i4;
        if (C1045560dCp.LIZ((ICommentItem) CollectionsKt___CollectionsKt.getOrNull(list, i4 + 1))) {
            i2 = 2;
        }
        commentListModuleStateLIZ.LIZLLL = i2;
        return commentListModuleStateLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS74S0201000_24 aLambdaS74S0201000_24, Object obj) {
        C1026790ciY c1026790ciYLIZ;
        BubbleInfo bubbleInfoLIZ;
        C1026570ciC c1026570ciC;
        C01XB c01xb = (C01XB) obj;
        try {
            try {
                if (aLambdaS74S0201000_24.i2 == BizType.BUBBLE_INFO.getType() && (c1026790ciYLIZ = c01xb.LIZ()) != null && (bubbleInfoLIZ = c1026790ciYLIZ.LIZ()) != null && (c1026570ciC = ((C1026620ciH) aLambdaS74S0201000_24.l0).LIZJ) != null) {
                    c1026570ciC.LJJIJIL = bubbleInfoLIZ;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.vid16.w.MallGuideBubbleWidget$requestGuideMallTabInfo$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
            ((MallGuideBubbleWidget) aLambdaS74S0201000_24.l1).LJIIJJI();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            ((MallGuideBubbleWidget) aLambdaS74S0201000_24.l1).LJIIJJI();
            throw th;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS74S0201000_24(ArticleBottomDiggBtnPresenter articleBottomDiggBtnPresenter, int i, ArticleDetailParams articleDetailParams, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = articleBottomDiggBtnPresenter;
        this.i2 = i;
        this.l0 = articleDetailParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS74S0201000_24(List list, List<? extends ICommentItem> list2, int i, Comment comment) {
        super(1);
        this.$t = comment;
        this.l1 = list;
        this.i2 = list2;
        this.l0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS74S0201000_24(int i, C1026620ciH c1026620ciH, MallGuideBubbleWidget mallGuideBubbleWidget, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.l0 = c1026620ciH;
        this.l1 = mallGuideBubbleWidget;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS74S0201000_24(java.util.List r3, java.util.List<? extends com.ss.android.ugc.aweme.comment.api.ICommentItem> r4, int r5, com.ss.android.ugc.aweme.comment.model.CommentItemViewState r6) {
        /*
            r2 = this;
            r2.$t = r6
            if (r6 == 0) goto L10
            r1 = r2
            r1.l1 = r3
            r1.i2 = r4
            r1.l0 = r5
            r0 = 1
        Lc:
            r1.<init>(r0)
            return
        L10:
            r1 = r2
            r1.l0 = r3
            r1.i2 = r4
            r1.l1 = r5
            r0 = 1
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS74S0201000_24.<init>(java.util.List, int, com.ss.android.ugc.aweme.comment.model.CommentItemViewState, int):void");
    }
}
