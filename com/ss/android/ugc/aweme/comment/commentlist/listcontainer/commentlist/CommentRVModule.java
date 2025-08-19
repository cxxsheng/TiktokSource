package com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist;

import X.AbstractC1040100d41;
import X.C1037980d0b;
import X.C1039470d30;
import X.C1040620d4r;
import X.C1041300d5x;
import X.C1041590d6Q;
import X.C1042460d7p;
import X.C1043750d9u;
import X.C1043990dAI;
import X.C1044040dAN;
import X.C1044690dBQ;
import X.C1044710dBS;
import X.C1044720dBT;
import X.C1045560dCp;
import X.C1046090dDg;
import X.C1047160dFP;
import X.C1052020dNF;
import X.C1053000dOp;
import X.C1053420dPV;
import X.C1079290e5E;
import X.C2038307ru;
import X.C644350P9a;
import X.InterfaceC1041790d6k;
import X.InterfaceC1064490dhM;
import X.InterfaceC1512505pI;
import X.ViewOnClickListenerC1040410d4W;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter;
import com.ss.android.ugc.aweme.comment.adapter.CommentAdapter;
import com.ss.android.ugc.aweme.comment.adapter.CommentPreBindWrapper;
import com.ss.android.ugc.aweme.comment.adapter.CommentPreCreateViewOptHolderManager;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListRecyclerViewModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentFeedbackStruct;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel;
import com.ss.android.ugc.aweme.commerce.AwemeCommerceStruct;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForPublishTips;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.ISearchService;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

@Deprecated(message = "后续会废弃，有修改请同步CommentListScrollModule")
/* loaded from: classes18.dex */
public final class CommentRVModule {
    public final RecyclerView LIZ;
    public final CommentListRecyclerViewModel LIZIZ;
    public final Context LIZJ;
    public final int LIZLLL;
    public final CommentOrientationViewModel LJ;
    public final C1043750d9u LJFF;
    public CommentPreBindWrapper LJI;
    public int LJII;
    public C1044690dBQ LJIIIIZZ;
    public C1043990dAI LJIIIZ;
    public boolean LJIIJ;

    public final int[] LIZ() {
        int iFindFirstCompletelyVisibleItemPosition;
        int iFindLastCompletelyVisibleItemPosition;
        RecyclerView.LayoutManager layoutManager = this.LIZ.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            iFindFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
            iFindLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
        } else {
            iFindFirstCompletelyVisibleItemPosition = -1;
            iFindLastCompletelyVisibleItemPosition = -1;
        }
        return new int[]{iFindFirstCompletelyVisibleItemPosition, iFindLastCompletelyVisibleItemPosition};
    }

    public final int[] LIZIZ() {
        int iFindFirstVisibleItemPosition;
        int iFindLastCompletelyVisibleItemPosition;
        RecyclerView.LayoutManager layoutManager = this.LIZ.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            iFindLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
        } else {
            iFindFirstVisibleItemPosition = -1;
            iFindLastCompletelyVisibleItemPosition = -1;
        }
        return new int[]{iFindFirstVisibleItemPosition, iFindLastCompletelyVisibleItemPosition};
    }

    public final int[] LJ() {
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        RecyclerView.LayoutManager layoutManager = this.LIZ.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        } else {
            iFindFirstVisibleItemPosition = -1;
            iFindLastVisibleItemPosition = -1;
        }
        return new int[]{iFindFirstVisibleItemPosition, iFindLastVisibleItemPosition};
    }

    public final Rect LIZJ(int i) {
        View viewFindViewByPosition;
        RecyclerView.LayoutManager layoutManager = this.LIZ.getLayoutManager();
        if (!(layoutManager instanceof LinearLayoutManager)) {
            layoutManager = null;
        }
        if (i == -1 || layoutManager == null || (viewFindViewByPosition = layoutManager.findViewByPosition(i)) == null) {
            return null;
        }
        Rect rect = new Rect();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(viewFindViewByPosition, rect);
        return rect;
    }

    public final boolean LJI(Comment comment) {
        int[] iArrLJ = LJ();
        int i = iArrLJ[0];
        int i2 = iArrLJ[1];
        int position = C1047160dFP.LIZ.getPosition(comment);
        if (position != -1 && i >= 0 && i2 >= 0 && position >= i && position <= i2) {
            return false;
        }
        return true;
    }

    public final void LJII(int i) {
        ChainLifecycleOwner chainLifecycleOwner;
        FragmentActivity fragmentActivity;
        try {
            ISearchService iSearchService = (ISearchService) AsyncService.Companion.from(ISearchService.class).ensureReady();
            Context context = this.LIZJ;
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            } else {
                fragmentActivity = null;
            }
            iSearchService.LJLL(fragmentActivity);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.com33.lis17.com33.CommentRVModule", "onSlidesCommentInserted", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(e.getMessage());
        }
        VideoCommentPageParam value = this.LJFF.b.getValue();
        int iHeight = 0;
        if (value != null && value.isSlidesDetail()) {
            Object obj = this.LIZJ;
            if ((obj instanceof ChainLifecycleOwner) && (chainLifecycleOwner = (ChainLifecycleOwner) obj) != null) {
                Rect rectLIZJ = LIZJ(i);
                InterfaceC1064490dhM interfaceC1064490dhM = (InterfaceC1064490dhM) C1079290e5E.LIZIZ.LJ(Reflection.getOrCreateKotlinClass(InterfaceC1064490dhM.class), new ALambdaS855S0100000_24(chainLifecycleOwner, 288)).getValue();
                if (rectLIZJ != null) {
                    iHeight = rectLIZJ.height();
                }
                interfaceC1064490dhM.xX0(iHeight);
            }
        }
    }

    public final void LJFF(CommentFeedbackStruct commentFeedbackStruct) {
        int i;
        int size = this.LIZIZ.bl1().LIZ.size();
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        if (LIZ()[0] < 0) {
            i = LJ()[0];
        } else {
            i = LIZ()[0];
        }
        if (i < 0 || size == 0) {
            return;
        }
        int i2 = i + 1;
        while (true) {
            if (i2 >= size) {
                break;
            }
            if ((this.LIZIZ.bl1().LIZ.get(i2).getViewType() == 1 || this.LIZIZ.bl1().LIZ.get(i2).getViewType() == 0) && i2 >= 1) {
                int i3 = i2 - 1;
                if (this.LIZIZ.bl1().LIZ.get(i3).getViewType() != 504 && this.LIZIZ.bl1().LIZ.get(i3).getViewType() != 507 && this.LIZIZ.bl1().LIZ.get(i3).getViewType() != 221) {
                    intRef.element = i2;
                    break;
                }
            }
            i2++;
        }
        if (intRef.element == -1) {
            intRef.element = size;
        }
        if (intRef.element != size) {
            if (C1045560dCp.LIZ((ICommentItem) CollectionsKt___CollectionsKt.getOrNull(this.LIZIZ.bl1().LIZ, intRef.element - 1))) {
                this.LIZIZ.ll1(new ALambdaS908S0100000_24(intRef, 182));
            }
            if (CommentFeatureSettingsForPublishTips.LIZ() && C1045560dCp.LIZJ((ICommentItem) CollectionsKt___CollectionsKt.getOrNull(this.LIZIZ.bl1().LIZ, intRef.element))) {
                intRef.element++;
            }
        }
        int i4 = intRef.element;
        CommentListRecyclerViewModel commentListRecyclerViewModel = this.LIZIZ;
        C1044720dBT c1044720dBT = new C1044720dBT(i4, commentFeedbackStruct);
        commentListRecyclerViewModel.getClass();
        commentListRecyclerViewModel.cl1(c1044720dBT);
    }

    public final void LJIIIIZZ(int i, Rect rect) {
        LinearLayoutManager linearLayoutManager;
        RecyclerView.LayoutManager layoutManager = this.LIZ.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) layoutManager;
        } else {
            linearLayoutManager = null;
        }
        if (i == -1 || rect == null || linearLayoutManager == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this.LIZIZ), null, null, new CommentRVModule$scrollToNextVisibleIfNeed$1(linearLayoutManager, i, rect, null), 3, null);
    }

    public static void LJIIJ(RecyclerView.ViewHolder viewHolder, boolean z) {
        View rootView;
        AbstractC1040100d41 abstractC1040100d41;
        AbstractC1040100d41 abstractC1040100d412;
        if (viewHolder == null) {
            return;
        }
        List<Integer> list = VHSharedDataComponent.LJIILJJIL;
        boolean zLIZJ = C1039470d30.LIZJ(viewHolder);
        int i = R.drawable.__res_0x7f0807ec;
        if (zLIZJ) {
            if ((viewHolder instanceof AbstractC1040100d41) && (abstractC1040100d412 = (AbstractC1040100d41) viewHolder) != null) {
                rootView = abstractC1040100d412.getRootView();
            } else {
                return;
            }
        } else if (C1039470d30.LJFF(viewHolder)) {
            if (!(viewHolder instanceof AbstractC1040100d41) || (abstractC1040100d41 = (AbstractC1040100d41) viewHolder) == null) {
                return;
            }
            rootView = abstractC1040100d41.getRootView();
            i = R.drawable.__res_0x7f0807e8;
        } else if (!(viewHolder instanceof ViewOnClickListenerC1040410d4W)) {
            return;
        } else {
            rootView = ((ViewOnClickListenerC1040410d4W) viewHolder).g;
        }
        if (rootView != null && i != 0) {
            if (z) {
                rootView.setBackgroundResource(R.drawable.__res_0x7f0807ee);
            } else {
                rootView.setBackgroundResource(i);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.recyclerview.widget.RecyclerView.ViewHolder LIZLLL(com.ss.android.ugc.aweme.comment.model.Comment r9, boolean r10) {
        /*
            r8 = this;
            r7 = 0
            if (r9 != 0) goto L4
            return r7
        L4:
            androidx.recyclerview.widget.RecyclerView r0 = r8.LIZ
            androidx.core.util.Pair r4 = X.C0MF9.LIZIZ(r0)
            F r0 = r4.first
            if (r0 == 0) goto La7
            S r0 = r4.second
            if (r0 == 0) goto La7
            int r0 = r9.getCommentType()
            if (r0 != 0) goto L9c
            androidx.recyclerview.widget.RecyclerView r0 = r8.LIZ
            androidx.recyclerview.widget.RecyclerView$Adapter r1 = r0.getAdapter()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter
            if (r0 == 0) goto L99
            com.ss.android.ugc.aweme.common.adapter.BaseAdapter r1 = (com.ss.android.ugc.aweme.common.adapter.BaseAdapter) r1
            if (r1 == 0) goto L99
            java.util.List r6 = r1.getData()
        L2a:
            if (r6 == 0) goto L9a
            int r5 = r6.size()
        L30:
            F r0 = r4.first
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L97
            int r3 = r0.intValue()
        L3a:
            S r0 = r4.second
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L95
            int r0 = r0.intValue()
        L44:
            if (r3 > r0) goto La7
            if (r3 >= r5) goto La7
            if (r3 < 0) goto La7
            if (r6 == 0) goto L6c
            java.lang.Object r2 = r6.get(r3)
            com.ss.android.ugc.aweme.comment.api.ICommentItem r2 = (com.ss.android.ugc.aweme.comment.api.ICommentItem) r2
            if (r2 == 0) goto L6d
            X.C1043910dAA.LIZ(r2)
            java.lang.String r1 = X.C1043910dAA.LIZ(r2)
            java.lang.String r0 = r9.getCid()
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L6d
            androidx.recyclerview.widget.RecyclerView r0 = r8.LIZ
            androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = r0.findViewHolderForAdapterPosition(r3)
            return r0
        L6c:
            r2 = r7
        L6d:
            if (r10 == 0) goto L92
            boolean r0 = r2 instanceof X.InterfaceC1040120d43
            if (r0 == 0) goto L92
            X.0d43 r2 = (X.InterfaceC1040120d43) r2
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r2.getComment()
            if (r0 == 0) goto L90
            java.lang.String r1 = r0.getFakeId()
        L7f:
            java.lang.String r0 = r9.getFakeId()
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L92
            androidx.recyclerview.widget.RecyclerView r0 = r8.LIZ
            androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = r0.findViewHolderForAdapterPosition(r3)
            return r0
        L90:
            r1 = r7
            goto L7f
        L92:
            int r3 = r3 + 1
            goto L3a
        L95:
            r0 = 0
            goto L44
        L97:
            r3 = 0
            goto L3a
        L99:
            r6 = r7
        L9a:
            r5 = 0
            goto L30
        L9c:
            com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListRecyclerViewModel r0 = r8.LIZIZ
            X.0Ees r0 = r0.bl1()
            com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState r0 = (com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState) r0
            java.util.List<com.ss.android.ugc.aweme.comment.api.ICommentItem> r6 = r0.LIZ
            goto L2a
        La7:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentRVModule.LIZLLL(com.ss.android.ugc.aweme.comment.model.Comment, boolean):androidx.recyclerview.widget.RecyclerView$ViewHolder");
    }

    public CommentRVModule(int i, FragmentActivity mContext, Fragment fragment, RecyclerView recyclerView, CommentListRecyclerViewModel viewModel) {
        C1043750d9u c1043750d9uLIZIZ;
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.LIZ = recyclerView;
        this.LIZIZ = viewModel;
        this.LIZJ = mContext;
        this.LIZLLL = i;
        Intrinsics.checkNotNull(mContext, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.LJ = C1041300d5x.LIZ(mContext);
        if (fragment != null) {
            c1043750d9uLIZIZ = C1037980d0b.LIZ(fragment);
        } else {
            Intrinsics.checkNotNull(mContext, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            c1043750d9uLIZIZ = C1037980d0b.LIZIZ(mContext);
        }
        this.LJFF = c1043750d9uLIZIZ;
        if (fragment != null && (activity = fragment.getActivity()) != null) {
            ViewModelProviders.of(activity).get(C2038307ru.class);
        }
        if (recyclerView.getItemAnimator() instanceof SimpleItemAnimator) {
            RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
            Intrinsics.checkNotNull(itemAnimator, "null cannot be cast to non-null type androidx.recyclerview.widget.SimpleItemAnimator");
            ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
        }
    }

    public final void LJIIIZ(CommentRoot commentRoot, VideoCommentPageParam videoCommentPageParam, InterfaceC1512505pI interfaceC1512505pI, C1046090dDg c1046090dDg, Fragment fragment, C644350P9a c644350P9a) {
        BaseCommentAdapter commentAdapter;
        boolean z;
        AwemeCommerceStruct commerceVideoAuthInfo;
        boolean z2;
        Aweme awemeLIZIZ;
        if (videoCommentPageParam == null) {
            C1053000dOp.LJFF("CommentViewDelegate: setupAdapter, pageParam = null");
            return;
        }
        CommentPreBindWrapper commentPreBindWrapper = this.LJI;
        if (commentPreBindWrapper != null) {
            commentPreBindWrapper.LIZ();
            CommentPreBindWrapper commentPreBindWrapper2 = this.LJI;
            if (commentPreBindWrapper2 != null) {
                if (commentRoot != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot)) != null && awemeLIZIZ.isAd()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                commentPreBindWrapper2.LJIIL = z2;
            }
        }
        RecyclerView.Adapter adapter = this.LIZ.getAdapter();
        FragmentActivity fragmentActivity = null;
        C1042460d7p c1042460d7p = null;
        if (adapter instanceof BaseCommentAdapter) {
            commentAdapter = (BaseCommentAdapter) adapter;
        } else {
            commentAdapter = null;
        }
        RecyclerView.LayoutManager layoutManager = this.LIZ.getLayoutManager();
        if (layoutManager != null) {
            layoutManager.setItemPrefetchEnabled(true);
        }
        if (commentAdapter != null) {
            C1041590d6Q c1041590d6QLLLZI = commentAdapter.LLLZI();
            CommentPreCreateViewOptHolderManager commentPreCreateViewOptHolderManager = c1041590d6QLLLZI.LJ;
            if (commentPreCreateViewOptHolderManager != null) {
                VideoCommentPageParam videoCommentPageParamLLLZIL = c1041590d6QLLLZI.LIZ.LLLZIL();
                if (videoCommentPageParamLLLZIL != null) {
                    videoCommentPageParamLLLZIL.getCommentCount();
                }
                commentPreCreateViewOptHolderManager.LIZ();
            }
            z = false;
        } else {
            commentAdapter = new CommentAdapter(videoCommentPageParam, this.LIZ, fragment, c644350P9a, this.LIZLLL);
            z = true;
        }
        commentAdapter.LLZZZIL(fragment);
        commentAdapter.setData(new ArrayList());
        commentAdapter.LLZZLLIL();
        commentAdapter.o = interfaceC1512505pI;
        commentAdapter.b(this.LIZIZ);
        if (z) {
            commentAdapter.LLZZ(this.LJFF);
        }
        if (commentRoot != null) {
            User userLIZIZ = commentRoot.LIZIZ();
            Aweme awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRoot);
            if (awemeLIZIZ2 != null) {
                commerceVideoAuthInfo = awemeLIZIZ2.getCommerceVideoAuthInfo();
            } else {
                commerceVideoAuthInfo = null;
            }
            if ((userLIZIZ != null && userLIZIZ.getCommentFilterStatus() == 1) || (commerceVideoAuthInfo != null && commerceVideoAuthInfo.isWithCommentFilterWords())) {
                commentAdapter.LLLLLJIL(R.string.__res_0x7f1150c9);
                this.LJIIJ = true;
            } else if (this.LJIIJ && !z) {
                commentAdapter.LLLLLJIL(R.string.__res_0x7f11226e);
                this.LJIIJ = false;
            }
        }
        if (z) {
            if (this.LIZ.getContext() instanceof FragmentActivity) {
                C1044710dBS c1044710dBS = new C1044710dBS();
                Context context = this.LIZ.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                c1044710dBS.LIZ.LIZ((FragmentActivity) context);
                RecyclerView recyclerView = this.LIZ;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                c1044710dBS.LIZ.LIZIZ(recyclerView);
                c1044710dBS.LIZ.getClass();
                this.LJIIIIZZ = c1044710dBS.LIZ;
                C1041590d6Q c1041590d6QLLLZI2 = commentAdapter.LLLZI();
                C1044690dBQ c1044690dBQ = this.LJIIIIZZ;
                if (c1044690dBQ != null) {
                    c1042460d7p = c1044690dBQ.LJI;
                }
                c1041590d6QLLLZI2.LJFF = c1042460d7p;
            }
            this.LIZ.setAdapter(commentAdapter);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CommentViewDelegate: setup adapter, aid = ");
            sb.append(videoCommentPageParam.getGroupId());
            sb.append(" size = ");
            sb.append(commentAdapter.getData().size());
            C1053000dOp.LJI(StringBuilderCache.release(sb));
            commentAdapter.LLLZL();
        } else {
            C1044690dBQ c1044690dBQ2 = this.LJIIIIZZ;
            if (c1044690dBQ2 != null) {
                RecyclerView recyclerView2 = this.LIZ;
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                Context context2 = recyclerView2.getContext();
                if (context2 instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) context2;
                }
                c1044690dBQ2.LIZ(fragmentActivity);
                c1044690dBQ2.LIZIZ(recyclerView2);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("CommentViewDelegate: reuse adapter, aid = ");
            sb2.append(videoCommentPageParam.getGroupId());
            sb2.append(" size = ");
            sb2.append(commentAdapter.getData().size());
            C1053000dOp.LJI(StringBuilderCache.release(sb2));
        }
        InterfaceC1041790d6k interfaceC1041790d6kLLLLZLLIL = commentAdapter.LLLLZLLIL();
        if (interfaceC1041790d6kLLLLZLLIL != null && this.LJIIIZ == null) {
            C1043990dAI c1043990dAI = new C1043990dAI(new C1044040dAN(interfaceC1041790d6kLLLLZLLIL, this.LJI, this.LIZLLL));
            this.LJIIIZ = c1043990dAI;
            c1043990dAI.LJIIIIZZ(this.LIZ);
        }
        commentAdapter.LLZZJLIL(commentRoot);
        ((LinkedHashMap) C1040620d4r.LIZ).clear();
        ((ArrayList) C1053420dPV.LIZ).clear();
        ((ArrayList) C1053420dPV.LIZIZ).clear();
        ((ArrayList) C1053420dPV.LIZJ).clear();
    }
}
