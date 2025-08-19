package com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.refactor;

import X.AbstractC1040100d41;
import X.AbstractC1041720d6d;
import X.C0MF9;
import X.C1037980d0b;
import X.C1038650d1g;
import X.C1038870d22;
import X.C1039260d2f;
import X.C1039470d30;
import X.C1040090d40;
import X.C1040620d4r;
import X.C1041300d5x;
import X.C1041590d6Q;
import X.C1042460d7p;
import X.C1043210d92;
import X.C1043750d9u;
import X.C1043990dAI;
import X.C1044040dAN;
import X.C1044690dBQ;
import X.C1044710dBS;
import X.C1044720dBT;
import X.C1045560dCp;
import X.C1046080dDf;
import X.C1047160dFP;
import X.C1050390dKc;
import X.C1052020dNF;
import X.C1053000dOp;
import X.C1053420dPV;
import X.C1063240dfL;
import X.C1079290e5E;
import X.C10XR;
import X.C644350P9a;
import X.InterfaceC1039160d2V;
import X.InterfaceC1041790d6k;
import X.InterfaceC1043310d9C;
import X.InterfaceC1044830dBe;
import X.InterfaceC1064490dhM;
import X.InterfaceC1512505pI;
import X.ViewOnClickListenerC1040410d4W;
import Y.AObjectS162S0100000_24;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter;
import com.ss.android.ugc.aweme.comment.adapter.CommentAdapter;
import com.ss.android.ugc.aweme.comment.adapter.CommentPreBindWrapper;
import com.ss.android.ugc.aweme.comment.adapter.CommentPreCreateViewOptHolderManager;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentFeedbackStruct;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.CommentListPageRouter;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel;
import com.ss.android.ugc.aweme.commerce.AwemeCommerceStruct;
import com.ss.android.ugc.aweme.experiment.CommentBugfixSettingsForInflowGoneComment;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForPublishTips;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class CommentListScrollModule extends C1038650d1g<C1038870d22, C1039260d2f> implements InterfaceC1044830dBe {
    public final FragmentActivity e;
    public final Fragment f;
    public final int g;
    public final CommentOrientationViewModel h;
    public final C1043750d9u i;
    public RecyclerView j;
    public CommentPreBindWrapper k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public C1044690dBQ f8974m;
    public C1043990dAI n;
    public boolean o;

    @Override // X.InterfaceC1044830dBe
    public final int[] gJ0() {
        return LJJIJ();
    }

    public final InterfaceC1043310d9C LJJIIJZLJL() {
        C1043210d92 c1043210d92 = InterfaceC1043310d9C.F2;
        LifecycleOwner lifecycleOwner = this.f;
        if (lifecycleOwner == null) {
            lifecycleOwner = this.e;
        }
        c1043210d92.getClass();
        return C1043210d92.LIZ(lifecycleOwner);
    }

    @Override // X.InterfaceC1044830dBe
    public final void Vd0() {
        C1044690dBQ c1044690dBQ = this.f8974m;
        if (c1044690dBQ != null) {
            C10XR c10xr = c1044690dBQ.LIZ;
            if (c10xr != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c10xr);
            }
            c1044690dBQ.LIZ = null;
            c1044690dBQ.LIZJ = null;
            c1044690dBQ.LIZLLL = null;
            c1044690dBQ.LIZIZ = null;
        }
    }

    @Override // X.InterfaceC1044830dBe
    public final int bQ0() {
        LinearLayoutManager linearLayoutManager;
        RecyclerView recyclerView = this.j;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            return linearLayoutManager.findFirstVisibleItemPosition();
        }
        return -1;
    }

    public final int[] LJJIIJ() {
        int iFindFirstCompletelyVisibleItemPosition;
        int iFindLastCompletelyVisibleItemPosition;
        RecyclerView recyclerView = this.j;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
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

    public final int[] LJJIJ() {
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        RecyclerView recyclerView = this.j;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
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

    @Override // X.InterfaceC1044830dBe
    public final int[] hH() {
        int iFindFirstVisibleItemPosition;
        int iFindLastCompletelyVisibleItemPosition;
        RecyclerView recyclerView = this.j;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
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

    @Override // X.InterfaceC1044830dBe
    public final void Id0(CommentPreBindWrapper commentPreBindWrapper) {
        this.k = commentPreBindWrapper;
    }

    @Override // X.InterfaceC1044830dBe
    public final boolean PG(Comment comment) {
        int[] iArrLJJIJ = LJJIJ();
        int i = iArrLJJIJ[0];
        int i2 = iArrLJJIJ[1];
        int position = C1047160dFP.LIZ.getPosition(comment);
        if (position != -1 && i >= 0 && i2 >= 0 && position >= i && position <= i2) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1044830dBe
    public final Rect Ue0(int i) {
        View viewFindViewByPosition;
        RecyclerView recyclerView = this.j;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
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

    @Override // X.InterfaceC1044830dBe
    public final void Vu0(Comment comment) {
        InterfaceC1043310d9C interfaceC1043310d9CLJJIIJZLJL;
        List<ICommentItem> listIm;
        if (comment != null) {
            InterfaceC1043310d9C interfaceC1043310d9CLJJIIJZLJL2 = LJJIIJZLJL();
            if ((interfaceC1043310d9CLJJIIJZLJL2 == null || (listIm = interfaceC1043310d9CLJJIIJZLJL2.im()) == null || !listIm.isEmpty()) && (interfaceC1043310d9CLJJIIJZLJL = LJJIIJZLJL()) != null) {
                int iHt = interfaceC1043310d9CLJJIIJZLJL.ht(comment.getCommentType(), comment.getCid());
                if (iHt >= 0) {
                    RecyclerView recyclerView = this.j;
                    if (recyclerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                        recyclerView = null;
                    }
                    recyclerView.scrollToPosition(iHt);
                }
            }
        }
    }

    @Override // X.InterfaceC1044830dBe
    public final void FG0(boolean z) {
        LinearLayoutManager linearLayoutManager;
        int iFindFirstVisibleItemPosition;
        RecyclerView recyclerView = this.j;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        if (!(recyclerView.getLayoutManager() instanceof LinearLayoutManager)) {
            return;
        }
        RecyclerView recyclerView2 = this.j;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) layoutManager;
        } else {
            linearLayoutManager = null;
        }
        int iFindLastVisibleItemPosition = 0;
        if (linearLayoutManager != null) {
            iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            if (iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
                return;
            }
        } else {
            iFindFirstVisibleItemPosition = 0;
        }
        while (true) {
            RecyclerView recyclerView3 = this.j;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView3 = null;
            }
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView3.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
            if (viewHolderFindViewHolderForAdapterPosition instanceof AbstractC1041720d6d) {
                ((AbstractC1041720d6d) viewHolderFindViewHolderForAdapterPosition).j2();
                return;
            } else if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                iFindFirstVisibleItemPosition++;
            } else {
                return;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        RecyclerView recyclerView;
        SimpleItemAnimator simpleItemAnimator;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        if (rootView instanceof RecyclerView) {
            this.j = (RecyclerView) rootView;
        } else {
            InterfaceC1039160d2V interfaceC1039160d2V = (InterfaceC1039160d2V) this.a.al1(InterfaceC1039160d2V.class);
            if (interfaceC1039160d2V != null && (recyclerView = interfaceC1039160d2V.getRecyclerView()) != null) {
                this.j = recyclerView;
            }
        }
        RecyclerView recyclerView2 = this.j;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        RecyclerView.ItemAnimator itemAnimator = recyclerView2.getItemAnimator();
        if ((itemAnimator instanceof SimpleItemAnimator) && (simpleItemAnimator = (SimpleItemAnimator) itemAnimator) != null) {
            simpleItemAnimator.setSupportsChangeAnimations(false);
        }
    }

    @Override // X.InterfaceC1044830dBe
    public final void Mu0(int i) {
        ChainLifecycleOwner chainLifecycleOwner;
        try {
            ISearchService iSearchService = (ISearchService) AsyncService.Companion.from(ISearchService.class).ensureReady();
            FragmentActivity fragmentActivity = this.e;
            if (!(fragmentActivity instanceof FragmentActivity)) {
                fragmentActivity = null;
            }
            iSearchService.LJLL(fragmentActivity);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.com33.lis17.com33.re.CommentListScrollModule", "onSlidesCommentInserted", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(e.getMessage());
        }
        VideoCommentPageParam value = this.i.b.getValue();
        int iHeight = 0;
        if (value != null && value.isSlidesDetail()) {
            KeyEventDispatcher.Component component = this.e;
            if ((component instanceof ChainLifecycleOwner) && (chainLifecycleOwner = (ChainLifecycleOwner) component) != null) {
                Rect rectUe0 = Ue0(i);
                InterfaceC1064490dhM interfaceC1064490dhM = (InterfaceC1064490dhM) C1079290e5E.LIZIZ.LJ(Reflection.getOrCreateKotlinClass(InterfaceC1064490dhM.class), new ALambdaS855S0100000_24(chainLifecycleOwner, 298)).getValue();
                if (rectUe0 != null) {
                    iHeight = rectUe0.height();
                }
                interfaceC1064490dhM.xX0(iHeight);
            }
        }
    }

    @Override // X.InterfaceC1044830dBe
    public final void o20(CommentResponse commentResponse) {
        Comment comment;
        FragmentActivity fragmentActivity;
        if (commentResponse != null && (comment = commentResponse.comment) != null) {
            if (((Boolean) CommentBugfixSettingsForInflowGoneComment.LIZ.getValue()).booleanValue()) {
                if (PG(comment)) {
                    Context contextLJJ = LJJ();
                    if (contextLJJ instanceof FragmentActivity) {
                        fragmentActivity = (FragmentActivity) contextLJJ;
                    } else {
                        fragmentActivity = null;
                    }
                    if (C1040090d40.LIZ(fragmentActivity)) {
                        return;
                    }
                } else {
                    return;
                }
            } else if (!PG(comment)) {
                return;
            }
            if (CommentListPageRouter.LJ(this.e)) {
                if (CommentFeatureSettingsForPublishTips.LIZ() && StringExtKt.isNotNullOrEmpty(commentResponse.LJJZZIII())) {
                    DmtToast.makePositiveToast(LJJ(), commentResponse.LJJZZIII()).show();
                } else {
                    DmtToast.makePositiveToast(this.e, R.string.__res_0x7f1116a2).show();
                }
            }
        }
    }

    @Override // X.InterfaceC1044830dBe
    public final void n91(CommentFeedbackStruct commentFeedbackStruct) {
        List<ICommentItem> listIm;
        int i;
        InterfaceC1043310d9C interfaceC1043310d9CLJJIIJZLJL;
        InterfaceC1043310d9C interfaceC1043310d9CLJJIIJZLJL2;
        List<ICommentItem> listIm2;
        InterfaceC1043310d9C interfaceC1043310d9CLJJIIJZLJL3 = LJJIIJZLJL();
        if (interfaceC1043310d9CLJJIIJZLJL3 != null && (listIm = interfaceC1043310d9CLJJIIJZLJL3.im()) != null) {
            int size = listIm.size();
            if (LJJIIJ()[0] < 0) {
                i = LJJIJ()[0];
            } else {
                i = LJJIIJ()[0];
            }
            if (i < 0 || size == 0) {
                return;
            }
            int i2 = i + 1;
            while (true) {
                if (i2 < size) {
                    if ((listIm.get(i2).getViewType() == 1 || listIm.get(i2).getViewType() == 0) && (interfaceC1043310d9CLJJIIJZLJL2 = LJJIIJZLJL()) != null && (listIm2 = interfaceC1043310d9CLJJIIJZLJL2.im()) != null && i2 >= 1) {
                        int i3 = i2 - 1;
                        if (listIm2.get(i3).getViewType() != 504 && listIm2.get(i3).getViewType() != 507 && listIm2.get(i3).getViewType() != 221) {
                            break;
                        }
                    }
                    i2++;
                } else {
                    i2 = size;
                    break;
                }
            }
            if (i2 != size) {
                int i4 = i2 - 1;
                if (C1045560dCp.LIZ((ICommentItem) CollectionsKt___CollectionsKt.getOrNull(listIm, i4)) && (interfaceC1043310d9CLJJIIJZLJL = LJJIIJZLJL()) != null) {
                    List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listIm);
                    mutableList.remove(i4);
                    CommentListModuleState commentListModuleState = new CommentListModuleState(mutableList);
                    commentListModuleState.LIZIZ(CommentListModuleState.ActionType.DELETE);
                    commentListModuleState.LIZJ = i4;
                    commentListModuleState.LIZLLL = 1;
                    interfaceC1043310d9CLJJIIJZLJL.tD(commentListModuleState);
                    i2 = i4;
                }
                if (CommentFeatureSettingsForPublishTips.LIZ() && C1045560dCp.LIZJ((ICommentItem) CollectionsKt___CollectionsKt.getOrNull(listIm, i2))) {
                    i2++;
                }
            }
            InterfaceC1043310d9C interfaceC1043310d9CLJJIIJZLJL4 = LJJIIJZLJL();
            if (interfaceC1043310d9CLJJIIJZLJL4 != null) {
                interfaceC1043310d9CLJJIIJZLJL4.v6(new C1044720dBT(i2, commentFeedbackStruct));
            }
        }
    }

    @Override // X.InterfaceC1044830dBe
    public final void fP0(int i, final boolean z) {
        RecyclerView recyclerView = this.j;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.0dBR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RecyclerView recyclerView2 = this.a.j;
                C1364110lUc c1364110lUc = null;
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView2 = null;
                }
                if (z) {
                    c1364110lUc = new C1364110lUc();
                }
                recyclerView2.setItemAnimator(c1364110lUc);
            }
        }, i);
    }

    @Override // X.InterfaceC1038370d1E
    public final void mi(int i, boolean z) {
        RecyclerView recyclerView = null;
        if (z) {
            RecyclerView recyclerView2 = this.j;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            } else {
                recyclerView = recyclerView2;
            }
            recyclerView.smoothScrollToPosition(i);
            return;
        }
        RecyclerView recyclerView3 = this.j;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        } else {
            recyclerView = recyclerView3;
        }
        recyclerView.scrollToPosition(i);
    }

    @Override // X.InterfaceC1044830dBe
    public final void scrollToPositionWithOffset(int i, int i2) {
        RecyclerView recyclerView = this.j;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(i, 0);
        }
    }

    @Override // X.InterfaceC1044830dBe
    public final void FT(int i, Rect rect) {
        LinearLayoutManager linearLayoutManager;
        RecyclerView recyclerView = this.j;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) layoutManager;
        } else {
            linearLayoutManager = null;
        }
        if (i == -1 || rect == null || linearLayoutManager == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this.a), null, null, new CommentListScrollModule$scrollToNextVisibleIfNeed$1(linearLayoutManager, i, rect, null), 3, null);
    }

    public static void LJJIJIIJI(RecyclerView.ViewHolder viewHolder, boolean z) {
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

    /* JADX WARN: Removed duplicated region for block: B:23:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0054 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c2 A[PHI: r6
      0x00c2: PHI (r6v2 java.util.List<com.ss.android.ugc.aweme.comment.api.ICommentItem>) = 
      (r6v1 java.util.List<com.ss.android.ugc.aweme.comment.api.ICommentItem>)
      (r6v4 java.util.List<com.ss.android.ugc.aweme.comment.api.ICommentItem>)
     binds: [B:66:0x00c1, B:22:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c5 A[ADDED_TO_REGION, EDGE_INSN: B:72:0x00c5->B:68:0x00c5 BREAK  A[LOOP:0: B:27:0x0048->B:60:0x00ae], REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.recyclerview.widget.RecyclerView.ViewHolder LJJIIZI(com.ss.android.ugc.aweme.comment.model.Comment r10, boolean r11) {
        /*
            r9 = this;
            r3 = 0
            if (r10 != 0) goto L4
            return r3
        L4:
            androidx.recyclerview.widget.RecyclerView r0 = r9.j
            java.lang.String r8 = "recyclerView"
            if (r0 != 0) goto Le
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r8)
            r0 = r3
        Le:
            androidx.core.util.Pair r5 = X.C0MF9.LIZIZ(r0)
            F r0 = r5.first
            if (r0 == 0) goto Lc5
            S r0 = r5.second
            if (r0 == 0) goto Lc5
            int r0 = r10.getCommentType()
            if (r0 != 0) goto Lb5
            androidx.recyclerview.widget.RecyclerView r0 = r9.j
            if (r0 != 0) goto L28
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r8)
            r0 = r3
        L28:
            androidx.recyclerview.widget.RecyclerView$Adapter r1 = r0.getAdapter()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter
            if (r0 == 0) goto Lc1
            com.ss.android.ugc.aweme.common.adapter.BaseAdapter r1 = (com.ss.android.ugc.aweme.common.adapter.BaseAdapter) r1
            if (r1 == 0) goto Lc1
            java.util.List r6 = r1.getData()
        L38:
            if (r6 == 0) goto Lc2
            int r4 = r6.size()
        L3e:
            F r0 = r5.first
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto Lb3
            int r2 = r0.intValue()
        L48:
            S r0 = r5.second
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto Lb1
            int r0 = r0.intValue()
        L52:
            if (r2 > r0) goto Lc5
            if (r2 >= r4) goto Lc5
            if (r2 < 0) goto Lc5
            if (r6 == 0) goto L81
            java.lang.Object r7 = r6.get(r2)
            com.ss.android.ugc.aweme.comment.api.ICommentItem r7 = (com.ss.android.ugc.aweme.comment.api.ICommentItem) r7
            if (r7 == 0) goto L82
            X.C1043910dAA.LIZ(r7)
            java.lang.String r1 = X.C1043910dAA.LIZ(r7)
            java.lang.String r0 = r10.getCid()
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L82
            androidx.recyclerview.widget.RecyclerView r0 = r9.j
            if (r0 != 0) goto L7f
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r8)
        L7a:
            androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = r3.findViewHolderForAdapterPosition(r2)
            return r0
        L7f:
            r3 = r0
            goto L7a
        L81:
            r7 = r3
        L82:
            if (r11 == 0) goto Lae
            boolean r0 = r7 instanceof X.InterfaceC1040120d43
            if (r0 == 0) goto Lae
            X.0d43 r7 = (X.InterfaceC1040120d43) r7
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r7.getComment()
            if (r0 == 0) goto Lac
            java.lang.String r1 = r0.getFakeId()
        L94:
            java.lang.String r0 = r10.getFakeId()
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto Lae
            androidx.recyclerview.widget.RecyclerView r0 = r9.j
            if (r0 != 0) goto Laa
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r8)
        La5:
            androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = r3.findViewHolderForAdapterPosition(r2)
            return r0
        Laa:
            r3 = r0
            goto La5
        Lac:
            r1 = r3
            goto L94
        Lae:
            int r2 = r2 + 1
            goto L48
        Lb1:
            r0 = 0
            goto L52
        Lb3:
            r2 = 0
            goto L48
        Lb5:
            X.0d9C r0 = r9.LJJIIJZLJL()
            if (r0 == 0) goto Lc1
            java.util.List r6 = r0.im()
            goto L38
        Lc1:
            r6 = r3
        Lc2:
            r4 = 0
            goto L3e
        Lc5:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.refactor.CommentListScrollModule.LJJIIZI(com.ss.android.ugc.aweme.comment.model.Comment, boolean):androidx.recyclerview.widget.RecyclerView$ViewHolder");
    }

    @Override // X.InterfaceC1044830dBe
    public final void a50(int i, Comment comment, boolean z) {
        int iCoerceAtLeast;
        if (z && comment == null) {
            return;
        }
        RecyclerView recyclerView = null;
        if (z) {
            RecyclerView.ViewHolder viewHolderLJJIIZI = LJJIIZI(comment, false);
            if (!this.h.dl1()) {
                LJJIJIIJI(viewHolderLJJIIZI, true);
            }
            Rect rectLIZ = C0MF9.LIZ(viewHolderLJJIIZI);
            if (rectLIZ != null) {
                int[] iArr = new int[2];
                RecyclerView recyclerView2 = this.j;
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView2 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(recyclerView2, iArr);
                iCoerceAtLeast = rectLIZ.top - RangesKt___RangesKt.coerceAtLeast(iArr[1], 0);
                RecyclerView recyclerView3 = this.j;
                if (recyclerView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView3 = null;
                }
                int iComputeVerticalScrollRange = recyclerView3.computeVerticalScrollRange();
                RecyclerView recyclerView4 = this.j;
                if (recyclerView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView4 = null;
                }
                int iComputeVerticalScrollOffset = iComputeVerticalScrollRange - recyclerView4.computeVerticalScrollOffset();
                RecyclerView recyclerView5 = this.j;
                if (recyclerView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView5 = null;
                }
                int iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(0, iComputeVerticalScrollOffset - recyclerView5.getHeight());
                if (iCoerceAtLeast > iCoerceAtLeast2) {
                    RecyclerView recyclerView6 = this.j;
                    if (recyclerView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                        recyclerView6 = null;
                    }
                    recyclerView6.animate().translationY(iCoerceAtLeast2 - iCoerceAtLeast).setDuration(300L).start();
                    iCoerceAtLeast = iCoerceAtLeast2;
                }
            } else {
                iCoerceAtLeast = 0;
            }
            this.l = iCoerceAtLeast;
        } else {
            RecyclerView recyclerView7 = this.j;
            if (recyclerView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView7 = null;
            }
            recyclerView7.animate().translationY(0.0f).setDuration(300L).start();
            iCoerceAtLeast = -this.l;
            this.l = 0;
            if (!this.h.dl1()) {
                LJJIJIIJI(LJJIIZI(comment, false), false);
            }
        }
        RecyclerView recyclerView8 = this.j;
        if (recyclerView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        } else {
            recyclerView = recyclerView8;
        }
        recyclerView.smoothScrollBy(0, iCoerceAtLeast + i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CommentListScrollModule(FragmentActivity activity, Fragment fragment, int i, C1039260d2f viewModel) {
        C1043750d9u c1043750d9uLIZIZ;
        super(viewModel);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.e = activity;
        this.f = fragment;
        this.g = i;
        this.h = C1041300d5x.LIZ(activity);
        if (fragment != 0) {
            c1043750d9uLIZIZ = C1037980d0b.LIZ(fragment);
        } else {
            c1043750d9uLIZIZ = C1037980d0b.LIZIZ(activity);
        }
        this.i = c1043750d9uLIZIZ;
        StateViewModel.jl1(InterfaceC1044830dBe.class, this, fragment == 0 ? activity : fragment);
        C1050390dKc c1050390dKcLIZ = C1063240dfL.LIZ(activity);
        AObjectS162S0100000_24 aObjectS162S0100000_24 = new AObjectS162S0100000_24(this, 33);
        c1050390dKcLIZ.getClass();
        c1050390dKcLIZ.q.observe(activity, aObjectS162S0100000_24);
    }

    @Override // X.InterfaceC1044830dBe
    public final void K10(CommentRoot commentRoot, VideoCommentPageParam videoCommentPageParam, InterfaceC1512505pI interfaceC1512505pI, C1046080dDf c1046080dDf, Fragment fragment, C644350P9a c644350P9a) {
        BaseCommentAdapter commentAdapter;
        boolean z;
        FragmentActivity fragmentActivity;
        C1042460d7p c1042460d7p;
        AwemeCommerceStruct commerceVideoAuthInfo;
        boolean z2;
        Aweme awemeLIZIZ;
        if (videoCommentPageParam == null) {
            C1053000dOp.LJFF("CommentViewDelegate: setupAdapter, pageParam = null");
            return;
        }
        CommentPreBindWrapper commentPreBindWrapper = this.k;
        if (commentPreBindWrapper != null) {
            commentPreBindWrapper.LIZ();
            CommentPreBindWrapper commentPreBindWrapper2 = this.k;
            if (commentPreBindWrapper2 != null) {
                if (commentRoot != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot)) != null && awemeLIZIZ.isAd()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                commentPreBindWrapper2.LJIIL = z2;
            }
        }
        RecyclerView recyclerView = this.j;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter instanceof BaseCommentAdapter) {
            commentAdapter = (BaseCommentAdapter) adapter;
        } else {
            commentAdapter = null;
        }
        RecyclerView recyclerView3 = this.j;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView3.getLayoutManager();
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
            RecyclerView recyclerView4 = this.j;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView4 = null;
            }
            commentAdapter = new CommentAdapter(videoCommentPageParam, recyclerView4, fragment, c644350P9a, this.g);
            z = true;
        }
        commentAdapter.LLZZZIL(fragment);
        commentAdapter.setData(new ArrayList());
        commentAdapter.LLZZLLIL();
        commentAdapter.o = interfaceC1512505pI;
        InterfaceC1043310d9C interfaceC1043310d9CLJJIIJZLJL = LJJIIJZLJL();
        if (interfaceC1043310d9CLJJIIJZLJL != null) {
            commentAdapter.b(interfaceC1043310d9CLJJIIJZLJL);
        }
        if (z) {
            commentAdapter.LLZZ(this.i);
            LifecycleOwner lifecycleOwner = this.f;
            if (lifecycleOwner == null) {
                lifecycleOwner = this.e;
            }
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            commentAdapter.F = lifecycleOwner;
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
                this.o = true;
            } else if (this.o && !z) {
                commentAdapter.LLLLLJIL(R.string.__res_0x7f11226e);
                this.o = false;
            }
        }
        if (z) {
            RecyclerView recyclerView5 = this.j;
            if (recyclerView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView5 = null;
            }
            if (recyclerView5.getContext() instanceof FragmentActivity) {
                C1044710dBS c1044710dBS = new C1044710dBS();
                RecyclerView recyclerView6 = this.j;
                if (recyclerView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView6 = null;
                }
                Context context = recyclerView6.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                c1044710dBS.LIZ.LIZ((FragmentActivity) context);
                RecyclerView recyclerView7 = this.j;
                if (recyclerView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView7 = null;
                }
                Intrinsics.checkNotNullParameter(recyclerView7, "recyclerView");
                c1044710dBS.LIZ.LIZIZ(recyclerView7);
                c1044710dBS.LIZ.getClass();
                this.f8974m = c1044710dBS.LIZ;
                C1041590d6Q c1041590d6QLLLZI2 = commentAdapter.LLLZI();
                C1044690dBQ c1044690dBQ = this.f8974m;
                if (c1044690dBQ != null) {
                    c1042460d7p = c1044690dBQ.LJI;
                } else {
                    c1042460d7p = null;
                }
                c1041590d6QLLLZI2.LJFF = c1042460d7p;
            }
            RecyclerView recyclerView8 = this.j;
            if (recyclerView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView8 = null;
            }
            recyclerView8.setAdapter(commentAdapter);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CommentViewDelegate: setup adapter, aid = ");
            sb.append(videoCommentPageParam.getGroupId());
            sb.append(" size = ");
            sb.append(commentAdapter.getData().size());
            C1053000dOp.LJI(StringBuilderCache.release(sb));
            commentAdapter.LLLZL();
        } else {
            C1044690dBQ c1044690dBQ2 = this.f8974m;
            if (c1044690dBQ2 != null) {
                RecyclerView recyclerView9 = this.j;
                if (recyclerView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView9 = null;
                }
                Intrinsics.checkNotNullParameter(recyclerView9, "recyclerView");
                Context context2 = recyclerView9.getContext();
                if (context2 instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) context2;
                } else {
                    fragmentActivity = null;
                }
                c1044690dBQ2.LIZ(fragmentActivity);
                c1044690dBQ2.LIZIZ(recyclerView9);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("CommentViewDelegate: reuse adapter, aid = ");
            sb2.append(videoCommentPageParam.getGroupId());
            sb2.append(" size = ");
            sb2.append(commentAdapter.getData().size());
            C1053000dOp.LJI(StringBuilderCache.release(sb2));
        }
        InterfaceC1041790d6k interfaceC1041790d6kLLLLZLLIL = commentAdapter.LLLLZLLIL();
        if (interfaceC1041790d6kLLLLZLLIL != null && this.n == null) {
            C1043990dAI c1043990dAI = new C1043990dAI(new C1044040dAN(interfaceC1041790d6kLLLLZLLIL, this.k, this.g));
            this.n = c1043990dAI;
            RecyclerView recyclerView10 = this.j;
            if (recyclerView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            } else {
                recyclerView2 = recyclerView10;
            }
            c1043990dAI.LJIIIIZZ(recyclerView2);
        }
        commentAdapter.LLZZJLIL(commentRoot);
        ((LinkedHashMap) C1040620d4r.LIZ).clear();
        ((ArrayList) C1053420dPV.LIZ).clear();
        ((ArrayList) C1053420dPV.LIZIZ).clear();
        ((ArrayList) C1053420dPV.LIZJ).clear();
    }
}
