package com.bytedance.android.shopping.anchorv3.comment.adapter;

import X.AbstractC342640DOp;
import X.C02YP;
import X.C0BCR;
import X.C0DU5;
import X.C0DU7;
import X.C15PV;
import X.C15RE;
import X.C15SC;
import X.C15SJ;
import X.C15SL;
import X.C15SP;
import X.C15SS;
import X.C15T2;
import X.C15T5;
import X.C15T7;
import X.C15TC;
import X.C15TD;
import X.C15TE;
import X.C15TF;
import X.C15TH;
import X.C15TI;
import X.C15TJ;
import X.C15TL;
import X.C15TZ;
import X.C20565715Sq;
import X.C20565815Sr;
import X.C20566015St;
import X.C20566115Su;
import X.C20566215Sv;
import X.C20566315Sw;
import X.C20566415Sx;
import X.C20566515Sy;
import X.C20567515Ti;
import X.C20568215Tp;
import X.C344460DVp;
import X.C357840Dtj;
import X.C359180Dvt;
import X.C359210Dvw;
import X.InterfaceC20558415Pv;
import X.InterfaceC20565515So;
import X.InterfaceC549920Lal;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.widget.LoadMoreStatusView;
import com.bytedance.android.ec.model.response.PromotionProductCommentSurveyDTO;
import com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater;
import com.bytedance.android.ec.sdk.helper.ECommerceLogUtil;
import com.bytedance.android.shopping.anchorv3.comment.LoadState;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentHeaderUiVersion;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentMeaninglessUiVersion;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentRefreshFrom;
import com.bytedance.android.shopping.anchorv3.commentv2.monitor.CommentPerformanceMonitor;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.ALambdaS979S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class CommentAdapter extends AbstractC342640DOp {
    public boolean A;
    public int B;
    public InterfaceC549920Lal C;
    public final String D;
    public PromotionProductCommentSurveyDTO E;
    public JSONObject F;
    public CommentRefreshFrom G;
    public Function1<? super Integer, Unit> H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f7002J;
    public final Function2<Integer, Integer, Unit> K;
    public final Function0<Unit> L;

    /* renamed from: t, reason: collision with root package name */
    public final InterfaceC20565515So f7003t;
    public final RecyclerView u;
    public final C15PV v;
    public final InterfaceC20558415Pv w;
    public final List<C0DU7> x;
    public int y;
    public boolean z;

    /* JADX WARN: Removed duplicated region for block: B:158:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x06b4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:298:0x06c4  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x06c7  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x06df  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0771  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x077a  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x078a  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0799  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x07a1  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x07a3  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x07a5  */
    @Override // com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindBasicViewHolder(final androidx.recyclerview.widget.RecyclerView.ViewHolder r24, final int r25) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 2257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv3.comment.adapter.CommentAdapter.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    @Override // com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return ((ArrayList) this.x).size();
    }

    public final void LLLLLJIL() {
        LinearLayoutManager linearLayoutManager;
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        RecyclerView.LayoutManager layoutManager = this.u.getLayoutManager();
        if (!(layoutManager instanceof LinearLayoutManager) || (linearLayoutManager = (LinearLayoutManager) layoutManager) == null || (iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition()) > (iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition())) {
            return;
        }
        while (true) {
            View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
            if ((viewFindViewByPosition instanceof C15TZ) && ((C15TZ) viewFindViewByPosition).LIZ()) {
                this.z = true;
                if (iFindFirstVisibleItemPosition != this.y) {
                    LLLLLLJ();
                    this.y = iFindFirstVisibleItemPosition;
                    return;
                }
                return;
            }
            if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                return;
            } else {
                iFindFirstVisibleItemPosition++;
            }
        }
    }

    public final int LLLLLJLJLL() {
        if (!C359210Dvw.LIZ()) {
            return 1;
        }
        int i = 0;
        if ((CollectionsKt___CollectionsKt.getOrNull(this.x, 0) instanceof C20566015St) || (CollectionsKt___CollectionsKt.getOrNull(this.x, 0) instanceof C20566115Su)) {
            i = 1;
        }
        if (!(CollectionsKt___CollectionsKt.getOrNull(this.x, 1) instanceof C20566015St) && !(CollectionsKt___CollectionsKt.getOrNull(this.x, 1) instanceof C20566115Su)) {
            return i;
        }
        return i + 1;
    }

    public final void LLLLLLJ() {
        C15TZ c15tz;
        if (this.y < 0) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = this.u.getLayoutManager();
        View viewFindViewByPosition = null;
        if ((layoutManager instanceof GridLayoutManager) && layoutManager != null) {
            viewFindViewByPosition = layoutManager.findViewByPosition(this.y);
        }
        if ((viewFindViewByPosition instanceof C15TZ) && (c15tz = (C15TZ) viewFindViewByPosition) != null) {
            c15tz.LIZLLL();
        }
        this.y = -1;
    }

    public final void LLLLLLL() {
        C15TZ c15tz;
        for (View view : ViewKt.getChildren(this.u)) {
            if ((view instanceof C15TZ) && (c15tz = (C15TZ) view) != null) {
                Iterator it = ((ArrayList) c15tz.o).iterator();
                while (it.hasNext()) {
                    ((C20567515Ti) it.next()).a.release();
                }
                c15tz.p = -1;
            }
        }
    }

    @Override // X.AbstractC342640DOp, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        C15T2 c15t2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if ((holder instanceof C15T2) && (c15t2 = (C15T2) holder) != null) {
            c15t2.onViewDetachedFromWindow();
        }
    }

    @Override // X.AbstractC342640DOp, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        GridLayoutManager gridLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        if (!C359210Dvw.LIZ()) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if ((layoutManager instanceof GridLayoutManager) && (gridLayoutManager = (GridLayoutManager) layoutManager) != null) {
                gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.15T8
                    @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                    public final int getSpanSize(int i) {
                        if (i == 0) {
                            return 3;
                        }
                        if (((ArrayList) this.LIZ.x).size() >= 1 && (CollectionsKt___CollectionsKt.getOrNull(this.LIZ.x, i) instanceof C20565815Sr)) {
                            return 3;
                        }
                        if ((this.LIZ.isShowFooter() && i == this.LIZ.getBasicItemCount()) || !this.LIZ.f7003t.LJIIL()) {
                            return 3;
                        }
                        return 1;
                    }
                });
            }
        }
    }

    @Override // com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        C0DU7 c0du7 = (C0DU7) CollectionsKt___CollectionsKt.getOrNull(this.x, i);
        if (c0du7 instanceof CommentNodeVO) {
            return 1;
        }
        if (c0du7 instanceof C20565815Sr) {
            if (((C20565815Sr) c0du7).j == CommentMeaninglessUiVersion.VERSION_V2) {
                return 21;
            }
            return 2;
        }
        if (!(c0du7 instanceof C15TF) && !(c0du7 instanceof C15TE)) {
            if (c0du7 instanceof C15RE) {
                return 6;
            }
            if (c0du7 instanceof C20566015St) {
                if (((C20566015St) c0du7).g == CommentHeaderUiVersion.VERSION_V2) {
                    return 51;
                }
                return 5;
            }
            if (c0du7 instanceof C20566115Su) {
                return 8;
            }
            if (c0du7 instanceof C15SP) {
                return 9;
            }
            if (c0du7 instanceof C15T5) {
                return 10;
            }
            if (c0du7 instanceof C0DU5) {
                C0DU5 c0du5 = (C0DU5) c0du7;
                if (c0du5.a.isAiSummary()) {
                    return 11;
                }
                if (!c0du5.a.isNewNps()) {
                    return 1;
                }
                return 12;
            }
            if (c0du7 instanceof C15SL) {
                if (!((C15SL) c0du7).LIZ()) {
                    return 1;
                }
                return 13;
            }
            if (!(c0du7 instanceof C15SS)) {
                return 1;
            }
            return 14;
        }
        return 3;
    }

    @Override // X.AbstractC342640DOp, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        C20566415Sx c20566415Sx;
        C15T5 c15t5;
        C20565815Sr c20565815Sr;
        StatTagItem statTagItem;
        C20565815Sr c20565815Sr2;
        StatTagItem statTagItem2;
        ViewGroup viewGroup;
        C20568215Tp c20568215Tp;
        C15TJ c15tj;
        StatTagItem statTagItem3;
        StatTagItem statTagItem4;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        C20566515Sy c20566515Sy = null;
        if (holder instanceof C20566515Sy) {
            c20566515Sy = (C20566515Sy) holder;
        }
        if (c20566515Sy != null) {
            C20565815Sr c20565815Sr3 = c20566515Sy.d;
            if (c20565815Sr3 != null && c20565815Sr3.h) {
                c20566515Sy.h2(String.valueOf(c20565815Sr3.i));
            } else if (C359210Dvw.LIZ()) {
                C20565815Sr c20565815Sr4 = c20566515Sy.d;
                if (c20565815Sr4 != null && (statTagItem4 = c20565815Sr4.e) != null) {
                    c20566515Sy.h2(String.valueOf(statTagItem4.getId()));
                }
            } else {
                C20565815Sr c20565815Sr5 = c20566515Sy.d;
                if (c20565815Sr5 != null && (statTagItem3 = c20565815Sr5.f) != null) {
                    c20566515Sy.h2(String.valueOf(statTagItem3.getId()));
                }
            }
        }
        if ((holder instanceof C15TJ) && (c15tj = (C15TJ) holder) != null) {
            c15tj.a.LIZJ();
        }
        if (holder instanceof C15TC) {
            View view = holder.itemView;
            if ((view instanceof LinearLayout) && (viewGroup = (ViewGroup) view) != null) {
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if ((childAt instanceof C20568215Tp) && (c20568215Tp = (C20568215Tp) childAt) != null && c20568215Tp.getVisibility() == 0) {
                        c20568215Tp.LIZJ();
                    }
                }
            }
        }
        if ((holder instanceof C20566415Sx) && (c20566415Sx = (C20566415Sx) holder) != null && (c15t5 = c20566415Sx.g) != null && c15t5.b != null) {
            if (C359210Dvw.LIZ()) {
                C15T5 c15t52 = c20566415Sx.g;
                if (c15t52 != null && (c20565815Sr2 = c15t52.b) != null && (statTagItem2 = c20565815Sr2.e) != null) {
                    c20566415Sx.h2(String.valueOf(statTagItem2.getId()));
                    return;
                }
                return;
            }
            C15T5 c15t53 = c20566415Sx.g;
            if (c15t53 == null || (c20565815Sr = c15t53.b) == null || (statTagItem = c20565815Sr.f) == null) {
                return;
            }
            c20566415Sx.h2(String.valueOf(statTagItem.getId()));
        }
    }

    public final void LLLLLL(C15SJ commentListInfo) {
        Integer numValueOf;
        final List<C0DU7> list;
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        GridLayoutManager gridLayoutManager;
        GridLayoutManager gridLayoutManager2;
        GridLayoutManager gridLayoutManager3;
        Intrinsics.checkNotNullParameter(commentListInfo, "commentListInfo");
        ECommerceLogUtil eCommerceLogUtil = ECommerceLogUtil.INSTANCE;
        String str = this.D;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyData(),size:");
        List<C0DU7> list2 = commentListInfo.LIZ;
        GridLayoutManager.SpanSizeLookup spanSizeLookup = null;
        if (list2 != null) {
            numValueOf = Integer.valueOf(list2.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        eCommerceLogUtil.iForCommentScene(str, StringBuilderCache.release(sb));
        if (C359210Dvw.LIZ()) {
            RecyclerView.LayoutManager layoutManager = this.u.getLayoutManager();
            if ((layoutManager instanceof GridLayoutManager) && (gridLayoutManager3 = (GridLayoutManager) layoutManager) != null) {
                spanSizeLookup = gridLayoutManager3.getSpanSizeLookup();
            }
            if (this.f7003t.LJIIL() && !Intrinsics.areEqual(spanSizeLookup, this.I.getValue())) {
                RecyclerView.LayoutManager layoutManager2 = this.u.getLayoutManager();
                if ((layoutManager2 instanceof GridLayoutManager) && (gridLayoutManager2 = (GridLayoutManager) layoutManager2) != null) {
                    gridLayoutManager2.setSpanSizeLookup((GridLayoutManager.SpanSizeLookup) this.I.getValue());
                }
            }
            if (!this.f7003t.LJIIL() && !Intrinsics.areEqual(spanSizeLookup, this.f7002J.getValue())) {
                RecyclerView.LayoutManager layoutManager3 = this.u.getLayoutManager();
                if ((layoutManager3 instanceof GridLayoutManager) && (gridLayoutManager = (GridLayoutManager) layoutManager3) != null) {
                    gridLayoutManager.setSpanSizeLookup((GridLayoutManager.SpanSizeLookup) this.f7002J.getValue());
                }
            }
        }
        setShowFooter(commentListInfo.LJII);
        this.E = commentListInfo.LJIIIIZZ;
        LoadState loadState = commentListInfo.LJ;
        boolean z2 = true;
        if (loadState == LoadState.LOADING) {
            showLoadMoreLoading();
        } else if (loadState == LoadState.FAIL) {
            C0BCR c0bcr = this.q;
            if (c0bcr != null) {
                View view = c0bcr.itemView;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.ec.core.widget.LoadMoreStatusView");
                ((LoadMoreStatusView) view).showECError();
            }
            this.a = 2;
        } else if (loadState == LoadState.LOADED) {
            CommentParams commentParamsLJI = this.f7003t.LJI();
            if (commentParamsLJI != null && commentParamsLJI.enableTagRevision()) {
                resetLoadMoreState();
            } else if (!commentListInfo.LIZ.isEmpty() && commentListInfo.LIZLLL) {
                resetLoadMoreState();
            } else {
                LLLLLILLIL();
            }
        }
        if (commentListInfo.LJIIIZ) {
            if (C359210Dvw.LIZ()) {
                list = commentListInfo.LIZJ;
            } else {
                list = commentListInfo.LIZIZ;
            }
        } else {
            list = commentListInfo.LIZ;
        }
        C0DU7 c0du7 = (C0DU7) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        if ((c0du7 instanceof C15SL) && ((C15SL) c0du7).LIZ()) {
            z = true;
        } else {
            z = false;
        }
        if (!(c0du7 instanceof C20565815Sr) || ((C20565815Sr) c0du7).j != CommentMeaninglessUiVersion.VERSION_V2) {
            z2 = false;
        }
        if (!z && !z2) {
            RecyclerView recyclerView = this.u;
            ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams2.topMargin = C357840Dtj.LIZIZ(6);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, marginLayoutParams2);
            }
        } else {
            RecyclerView recyclerView2 = this.u;
            ViewGroup.LayoutParams layoutParams2 = recyclerView2.getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams.topMargin = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView2, marginLayoutParams);
            }
        }
        if (!C02YP.LIZ()) {
            final List<C0DU7> list3 = this.x;
            DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback(list3, list) { // from class: X.15Sz
                public final List<C0DU7> a;
                public final List<C0DU7> b;

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final int getNewListSize() {
                    return this.b.size();
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final int getOldListSize() {
                    return this.a.size();
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(list3, "oldList");
                    Intrinsics.checkNotNullParameter(list, "newList");
                    this.a = list3;
                    this.b = list;
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final boolean areItemsTheSame(int i, int i2) {
                    Object orNull = CollectionsKt___CollectionsKt.getOrNull(this.a, i);
                    Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(this.b, i2);
                    if ((orNull instanceof CommentNodeVO) && (orNull2 instanceof CommentNodeVO)) {
                        return true;
                    }
                    if ((orNull instanceof C20566015St) && (orNull2 instanceof C20566015St)) {
                        return true;
                    }
                    if ((orNull instanceof C15RE) && (orNull2 instanceof C15RE)) {
                        return true;
                    }
                    if ((orNull instanceof C20565815Sr) && (orNull2 instanceof C20565815Sr)) {
                        return true;
                    }
                    if ((orNull instanceof C15TE) && (orNull2 instanceof C15TE)) {
                        return true;
                    }
                    if ((orNull instanceof C15TF) && (orNull2 instanceof C15TF)) {
                        return true;
                    }
                    if ((orNull instanceof C20566115Su) && (orNull2 instanceof C20566115Su)) {
                        return true;
                    }
                    return false;
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final boolean areContentsTheSame(int i, int i2) {
                    Long lValueOf;
                    Long lValueOf2;
                    Long lValueOf3;
                    C0DU7 c0du72 = (C0DU7) CollectionsKt___CollectionsKt.getOrNull(this.a, i);
                    C0DU7 c0du73 = (C0DU7) CollectionsKt___CollectionsKt.getOrNull(this.b, i2);
                    if ((c0du72 instanceof CommentNodeVO) && (c0du73 instanceof CommentNodeVO)) {
                        CommentNodeVO commentNodeVO = (CommentNodeVO) c0du72;
                        CommentNodeVO commentNodeVO2 = (CommentNodeVO) c0du73;
                        if (commentNodeVO.getId() == commentNodeVO2.getId() && commentNodeVO.getLikes() == commentNodeVO2.getLikes()) {
                            return true;
                        }
                        return false;
                    }
                    if ((c0du72 instanceof C20566015St) && (c0du73 instanceof C20566015St)) {
                        if (((C20566015St) c0du72).b == ((C20566015St) c0du73).b) {
                            return true;
                        }
                        return false;
                    }
                    if ((c0du72 instanceof C15RE) && (c0du73 instanceof C15RE)) {
                        return Intrinsics.areEqual(((C15RE) c0du72).a.getSurveyId(), ((C15RE) c0du73).a.getSurveyId());
                    }
                    if ((c0du72 instanceof C20565815Sr) && (c0du73 instanceof C20565815Sr)) {
                        C20565815Sr c20565815Sr = (C20565815Sr) c0du72;
                        C20565815Sr c20565815Sr2 = (C20565815Sr) c0du73;
                        if (c20565815Sr.g == c20565815Sr2.g) {
                            StatTagItem statTagItem = c20565815Sr.f;
                            Long lValueOf4 = null;
                            if (statTagItem != null) {
                                lValueOf = Long.valueOf(statTagItem.getId());
                            } else {
                                lValueOf = null;
                            }
                            StatTagItem statTagItem2 = c20565815Sr2.f;
                            if (statTagItem2 != null) {
                                lValueOf2 = Long.valueOf(statTagItem2.getId());
                            } else {
                                lValueOf2 = null;
                            }
                            if (Intrinsics.areEqual(lValueOf, lValueOf2)) {
                                StatTagItem statTagItem3 = c20565815Sr.e;
                                if (statTagItem3 != null) {
                                    lValueOf3 = Long.valueOf(statTagItem3.getId());
                                } else {
                                    lValueOf3 = null;
                                }
                                StatTagItem statTagItem4 = c20565815Sr2.e;
                                if (statTagItem4 != null) {
                                    lValueOf4 = Long.valueOf(statTagItem4.getId());
                                }
                                if (Intrinsics.areEqual(lValueOf3, lValueOf4)) {
                                    return true;
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }
                    if ((c0du72 instanceof C15TF) && (c0du73 instanceof C15TF)) {
                        C15TF c15tf = (C15TF) c0du72;
                        C15TF c15tf2 = (C15TF) c0du73;
                        if (Intrinsics.areEqual(c15tf.LIZIZ(), c15tf2.LIZIZ()) && c15tf.g == c15tf2.g) {
                            return true;
                        }
                        return false;
                    }
                    if ((c0du72 instanceof C15TE) && (c0du73 instanceof C15TE)) {
                        C15TE c15te = (C15TE) c0du72;
                        C15TE c15te2 = (C15TE) c0du73;
                        if (Intrinsics.areEqual(c15te.LIZIZ(), c15te2.LIZIZ()) && c15te.g == c15te2.g) {
                            return true;
                        }
                        return false;
                    }
                    if ((c0du72 instanceof C20566115Su) && (c0du73 instanceof C20566115Su) && ((C20566115Su) c0du72).c == ((C20566115Su) c0du73).c) {
                        return true;
                    }
                    return false;
                }
            });
            Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
            diffResultCalculateDiff.dispatchUpdatesTo(this);
        }
        ((ArrayList) this.x).clear();
        ((ArrayList) this.x).addAll(list);
        if (C02YP.LIZ()) {
            notifyDataSetChanged();
        }
        TimonTransmit.android_view_View_post(this.u, new Runnable() { // from class: X.15TK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LLLLLJIL();
            }
        });
        CommentRefreshFrom commentRefreshFrom = commentListInfo.LJFF;
        this.G = commentRefreshFrom;
        if (commentRefreshFrom != null) {
            Lazy<Map<String, CommentPerformanceMonitor>> lazy = CommentPerformanceMonitor.LJIIJ;
            C15SC.LIZ(commentRefreshFrom.getPerfMobKey()).LJIIIZ = System.currentTimeMillis();
        }
        this.u.setVisibility(0);
    }

    @Override // com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Exception {
        C20568215Tp c20568215Tp;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 1) {
            int i2 = 0;
            if (i != 2) {
                if (i != 3) {
                    if (i != 5) {
                        if (i != 6) {
                            if (i != 21) {
                                if (i != 51) {
                                    switch (i) {
                                        case 8:
                                            Context context = parent.getContext();
                                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                            return new C20566215Sv(PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0c92, parent, false));
                                        case 9:
                                            int i3 = C15TC.b;
                                            Context context2 = parent.getContext();
                                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                            View viewInflate = PluginResourcesKt.inflate(context2, R.layout.__res_0x7f0d0c81, parent, false);
                                            do {
                                                Context context3 = parent.getContext();
                                                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                                                C20568215Tp c20568215Tp2 = new C20568215Tp(context3);
                                                if ((viewInflate instanceof ViewGroup) && (viewGroup = (ViewGroup) viewInflate) != null) {
                                                    viewGroup.addView(c20568215Tp2);
                                                }
                                                i2++;
                                            } while (i2 < 3);
                                            return new C15TC(viewInflate);
                                        case 10:
                                            Context context4 = parent.getContext();
                                            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                                            return new C20566415Sx(PluginResourcesKt.inflate(context4, R.layout.__res_0x7f0d0cf0, parent, false), this.f7003t);
                                        case 11:
                                            int i4 = C15TL.b;
                                            Context context5 = parent.getContext();
                                            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                                            return new C15TL(PluginResourcesKt.inflate(context5, R.layout.__res_0x7f0d0c7c, parent, false));
                                        case 12:
                                            int i5 = C359180Dvt.b;
                                            Context context6 = parent.getContext();
                                            Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                                            return new C359180Dvt(PluginResourcesKt.inflate(context6, R.layout.__res_0x7f0d0c7c, parent, false));
                                        case 13:
                                            boolean z = C20565715Sq.o;
                                            InterfaceC20565515So vm = this.f7003t;
                                            C15PV c15pv = this.v;
                                            InterfaceC20558415Pv interfaceC20558415Pv = this.w;
                                            Intrinsics.checkNotNullParameter(vm, "vm");
                                            Context context7 = parent.getContext();
                                            Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                                            return new C20565715Sq(vm, c15pv, PluginResourcesKt.inflate(context7, R.layout.__res_0x7f0d0c70, null, false), interfaceC20558415Pv);
                                        case 14:
                                            int i6 = C15TI.a;
                                            Context context8 = parent.getContext();
                                            Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
                                            return new C15TI(PluginResourcesKt.inflate(context8, R.layout.__res_0x7f0d0c82, null, false));
                                        default:
                                            Context context9 = parent.getContext();
                                            Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
                                            return new C15T2(new C15TZ(context9));
                                    }
                                }
                                int i7 = C15TH.a;
                                Context context10 = parent.getContext();
                                Intrinsics.checkNotNullExpressionValue(context10, "getContext(...)");
                                return new C15TH(PluginResourcesKt.inflate(context10, R.layout.__res_0x7f0d0c7a, null, false));
                            }
                            int i8 = C15T7.d;
                            InterfaceC20565515So viewModel = this.f7003t;
                            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                            Context context11 = parent.getContext();
                            Intrinsics.checkNotNullExpressionValue(context11, "getContext(...)");
                            return new C15T7(PluginResourcesKt.inflate(context11, R.layout.__res_0x7f0d0c7e, null, false), viewModel);
                        }
                        Context context12 = parent.getContext();
                        Intrinsics.checkNotNullExpressionValue(context12, "getContext(...)");
                        return new C15TD(PluginResourcesKt.inflate(context12, R.layout.__res_0x7f0d0c83, parent, false));
                    }
                    Context context13 = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context13, "getContext(...)");
                    return new C20566315Sw(PluginResourcesKt.inflate(context13, R.layout.__res_0x7f0d0c91, parent, false));
                }
                Context context14 = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context14, "getContext(...)");
                C344460DVp.LIZ.getClass();
                if (C344460DVp.LIZJ) {
                    View view = ShoppingAsyncCacheInflater.Companion.get(context14).getView("ec_commerce_comment_media_item_view", new ICachedAsyncInflater.ViewCreator() { // from class: X.0DVu
                        @Override // com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater.ViewCreator
                        public final View createView(Activity activity) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            return new C20568215Tp(activity, null, 0);
                        }
                    });
                    Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv3.comment.widget.AnchorV3CommentMediaView");
                    c20568215Tp = (C20568215Tp) view;
                } else {
                    c20568215Tp = new C20568215Tp(context14);
                }
                return new C15TJ(c20568215Tp);
            }
            Context context15 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context15, "getContext(...)");
            return new C20566515Sy(PluginResourcesKt.inflate(context15, R.layout.__res_0x7f0d0d04, parent, false), this.f7003t);
        }
        Context context16 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context16, "getContext(...)");
        Function1<? super Integer, Unit> aLambdaS926S0100000_42 = this.H;
        if (aLambdaS926S0100000_42 == null) {
            aLambdaS926S0100000_42 = new ALambdaS926S0100000_42(this, 19);
            this.H = aLambdaS926S0100000_42;
        }
        C15TZ c15tz = new C15TZ(context16);
        c15tz.setRvScrollListener(aLambdaS926S0100000_42);
        return new C15T2(c15tz);
    }

    public CommentAdapter(InterfaceC20565515So mViewModel, RecyclerView recyclerView, C15PV c15pv, InterfaceC20558415Pv interfaceC20558415Pv) {
        Intrinsics.checkNotNullParameter(mViewModel, "mViewModel");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.f7003t = mViewModel;
        this.u = recyclerView;
        this.v = c15pv;
        this.w = interfaceC20558415Pv;
        this.x = new ArrayList();
        this.y = -1;
        this.D = "ECCommentCommentAdapter";
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 10));
        this.f7002J = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 11));
        this.K = new ALambdaS979S0100000_42(this, 1);
        this.L = new ALambdaS873S0100000_42(this, 9);
    }
}
