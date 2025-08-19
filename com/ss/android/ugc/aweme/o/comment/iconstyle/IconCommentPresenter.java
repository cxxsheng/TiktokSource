package com.ss.android.ugc.aweme.o.comment.iconstyle;

import X.C1289590jYQ;
import X.C1341530kuC;
import X.C1355820lHF;
import X.C14C6;
import X.C19452010wl;
import X.C20289514Kk;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS177S0100000_40;
import Y.ATListenerS630S0100000_24;
import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.services.ICommonFeedService;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.o.comment.core.presenter.BaseCommentPresenter;
import com.ss.android.ugc.aweme.o.comment.core.viewmodel.CommentViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class IconCommentPresenter extends BaseCommentPresenter {
    public final C20289514Kk j;
    public final Lazy k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS177S0100000_40 f11460m;
    public final AObjectS177S0100000_40 n;

    public final void LJJIJL() {
        int iHashCode;
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        CommentViewModel commentViewModel = this.i;
        if (commentViewModel != null) {
            C14C6 c14c6 = commentViewModel.h;
            if (c14c6 == null) {
                C1341530kuC.LIZIZ(commentViewModel.a, "CommentViewModel", "commentParam null, must call bind before show comment panel.");
                return;
            }
            commentViewModel.e.LIZLLL(commentViewModel.g, c14c6);
            if (commentViewModel.e.LIZJ(commentViewModel.g, c14c6)) {
                C1341530kuC c1341530kuC = commentViewModel.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("intercept show comment panel. aid ");
                sb.append(c14c6.getAweme().getAid());
                C1341530kuC.LIZJ(c1341530kuC, "CommentViewModel", StringBuilderCache.release(sb));
                return;
            }
            Object value = commentViewModel.c.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((CommentService) value).LJLLJ();
            CommentListScene commentListSceneLIZ = c14c6.LIZ();
            if (commentListSceneLIZ == null) {
                commentListSceneLIZ = CommentListScene.CHANNEL;
            }
            String aid = c14c6.getAweme().getAid();
            if (aid == null) {
                aid = "";
            }
            VideoCommentPageParam videoCommentPageParam = new VideoCommentPageParam(aid, c14c6.getEnterFrom(), c14c6.getPageType(), commentListSceneLIZ);
            videoCommentPageParam.setEnterCommentMethod("click_comment_button");
            videoCommentPageParam.setLocatePageType(1);
            ((ICommonFeedService) commentViewModel.d.getValue()).LJIJJLI(fragmentActivityActivity, commentViewModel.g, c14c6.getAweme(), videoCommentPageParam, null, true);
            Object value2 = commentViewModel.c.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ((CommentService) value2).LLIILZL(fragmentActivityActivity, commentViewModel.f, videoCommentPageParam);
            commentViewModel.e.LIZIZ(commentViewModel.g, c14c6, videoCommentPageParam);
            C1289590jYQ.LJII();
            if (fragmentActivityActivity != null) {
                iHashCode = fragmentActivityActivity.hashCode();
            } else {
                iHashCode = 0;
            }
            commentViewModel.b = iHashCode;
            if (C19452010wl.LIZIZ.LJFF().LIZIZ(commentViewModel.f) && !videoCommentPageParam.isForceOpenReply()) {
                videoCommentPageParam.setInsertCids(null, false, true);
            }
            Object value3 = commentViewModel.c.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            commentViewModel.e.LIZ(commentViewModel.g, c14c6, ((CommentService) value3).LJJJJ(fragmentActivityActivity, c14c6.getAweme(), videoCommentPageParam));
        }
    }

    public IconCommentPresenter(C20289514Kk config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.j = config;
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(707));
        this.f11460m = new AObjectS177S0100000_40(this, 71);
        this.n = new AObjectS177S0100000_40(this, 72);
    }

    @Override // com.ss.android.ugc.aweme.o.comment.core.presenter.BaseCommentPresenter
    public final void LJJIJIL(QModel model, C14C6 commentParams) {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<C1355820lHF> mutableLiveData2;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(commentParams, "commentParams");
        CommentViewModel commentViewModel = this.i;
        if (commentViewModel != null && (mutableLiveData2 = commentViewModel.i) != null) {
            mutableLiveData2.removeObserver(this.f11460m);
        }
        CommentViewModel commentViewModel2 = this.i;
        if (commentViewModel2 != null && (mutableLiveData = commentViewModel2.j) != null) {
            mutableLiveData.removeObserver(this.n);
        }
        getQuery().LJIIJ(R.id.eki).LJJIJLIJ(0);
        this.l = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJJIJLIJ(com.ss.android.ugc.aweme.kiwi.model.QModel r7, X.C14C6 r8) {
        /*
            r6 = this;
            X.07hW r0 = com.ss.android.ugc.aweme.comment.services.CommentService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.comment.services.CommentService r1 = com.ss.android.ugc.aweme.comment.CommentServiceImpl.LLLL()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.getAweme()
            boolean r0 = r1.LLII(r0)
            r4 = 0
            if (r0 != 0) goto L33
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.getAweme()
            boolean r0 = X.C2026907q4.LIZIZ(r0)
            if (r0 != 0) goto L33
            kotlin.Lazy r0 = r6.k
            java.lang.Object r1 = r0.getValue()
            com.ss.android.ugc.aweme.feed.services.ICommonFeedService r1 = (com.ss.android.ugc.aweme.feed.services.ICommonFeedService) r1
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.getAweme()
            long r2 = r1.LJIIIIZZ(r0)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 >= 0) goto L35
        L33:
            r2 = 0
        L35:
            X.14Kk r0 = r6.j
            kotlin.jvm.functions.Function2<com.ss.android.ugc.aweme.kiwi.model.QModel, java.lang.Long, java.lang.String> r1 = r0.LJ
            if (r1 == 0) goto L49
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            java.lang.Object r0 = r1.invoke(r7, r0)
            java.lang.String r0 = (java.lang.String) r0
        L45:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            return r0
        L49:
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 > 0) goto L50
            java.lang.String r0 = "评论"
            goto L45
        L50:
            java.lang.String r0 = X.C1HGI.LIZIZ(r2)
            goto L45
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.o.comment.iconstyle.IconCommentPresenter.LJJIJLIJ(com.ss.android.ugc.aweme.kiwi.model.QModel, X.14C6):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.o.comment.core.presenter.BaseCommentPresenter
    public final void LJJIJIIJIL(QModel model, C14C6 commentParams) {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<C1355820lHF> mutableLiveData2;
        DuxTextView.TextSpec textSpecInvoke;
        DuxTextView duxTextView;
        Drawable drawableInvoke;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(commentParams, "commentParams");
        getQuery().LJIIJ(R.id.ekk).LJFF(new ACListenerS40S0100000_2(this, 3282));
        getQuery().LJIIJ(R.id.ekj).LJFF(new ACListenerS40S0100000_2(this, 3283));
        Function1<QModel, Boolean> function1 = this.j.LIZJ;
        if (function1 == null || !function1.invoke(model).booleanValue()) {
            AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.ekj);
            ATListenerS630S0100000_24 aTListenerS630S0100000_24LJIIIIZZ = ViewUtils.LJIIIIZZ();
            Intrinsics.checkNotNullExpressionValue(aTListenerS630S0100000_24LJIIIIZZ, "newClickScaleTouchListener(...)");
            asyncQueryLJIIJ.LJJIJIIJI(aTListenerS630S0100000_24LJIIIIZZ);
        }
        Function1<QModel, Boolean> function12 = this.j.LIZIZ;
        if (function12 != null) {
            boolean zBooleanValue = function12.invoke(model).booleanValue();
            this.l = zBooleanValue;
            if (zBooleanValue) {
                getQuery().LJIIJ(R.id.eki).LJJIJLIJ(8);
            }
        }
        Function2<QModel, Context, Drawable> function2 = this.j.LIZLLL;
        if (function2 != null && (drawableInvoke = function2.invoke(model, getQContext().context())) != null) {
            getQuery().LJIIJ(R.id.ekj).LJIILL(drawableInvoke);
        }
        Function1<QModel, DuxTextView.TextSpec> function13 = this.j.LJFF;
        if (function13 != null && (textSpecInvoke = function13.invoke(model)) != null && (duxTextView = (DuxTextView) getQuery().LJIIJ(R.id.eki).LJJIJL()) != null) {
            duxTextView.setTextSpec(textSpecInvoke);
        }
        Function4<QModel, ConstraintLayout, DuxImageView, DuxTextView, Unit> function4 = this.j.LJI;
        if (function4 != 0) {
            function4.invoke(model, getQuery().LJIIJ(R.id.ekk).LJJIJL(), getQuery().LJIIJ(R.id.ekj).LJJIJL(), getQuery().LJIIJ(R.id.eki).LJJIJL());
        }
        CommentViewModel commentViewModel = this.i;
        if (commentViewModel != null && (mutableLiveData2 = commentViewModel.i) != null) {
            mutableLiveData2.observeForever(this.f11460m);
        }
        CommentViewModel commentViewModel2 = this.i;
        if (commentViewModel2 != null && (mutableLiveData = commentViewModel2.j) != null) {
            mutableLiveData.observeForever(this.n);
        }
    }
}
