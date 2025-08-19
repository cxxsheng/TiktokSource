package com.bytedance.android.shopping.commentv3.uitree.list.rvkit;

import X.AbstractC342640DOp;
import X.C0E4D;
import X.C15RD;
import X.C15RF;
import X.C15RI;
import X.C15RL;
import X.C15RP;
import X.C20559515Qg;
import X.C20561015Qv;
import X.C20562015Rf;
import X.C359160Dvr;
import X.C359170Dvs;
import android.content.Context;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentExtras;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.api.video.ECVideoPlayerView;
import com.bytedance.android.shopping.commentv3.data.ComponentType;
import com.bytedance.android.shopping.commentv3.data.ComponentViewType;
import com.bytedance.android.shopping.commentv3.data.DataType;
import com.bytedance.android.shopping.commentv3.data.FetchFrom;
import com.bytedance.android.shopping.commentv3.data.ItemViewType;
import com.bytedance.android.shopping.commentv3.data.interfaces.CommentLynxComponent;
import com.bytedance.android.shopping.commentv3.data.interfaces.CommentSliceComponent;
import com.bytedance.android.shopping.commentv3.data.interfaces.ICommentComponent;
import com.bytedance.android.shopping.commentv3.uitree.list.rvkit.CommentAdapter;
import com.bytedance.android.shopping.commentv3.uitree.list.rvkit.viewholder.CommentMediaViewHolder;
import com.bytedance.android.shopping.commentv3.uitree.list.rvkit.viewholder.FilterCardViewHolder;
import com.bytedance.android.shopping.commentv3.utils.InteractionPerfMonitor;
import com.bytedance.android.shopping.commentv3.view.CommentLynxView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class CommentAdapter extends AbstractC342640DOp {

    /* renamed from: t, reason: collision with root package name */
    public final C20559515Qg f7099t;
    public final RecyclerView u;
    public final List<ICommentComponent> v;
    public int w;
    public final Lazy x;
    public FetchFrom y;
    public boolean z;

    @Override // com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return ((ArrayList) this.v).size();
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
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.u.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
            if (viewHolderFindViewHolderForAdapterPosition instanceof CommentMediaViewHolder) {
                ((CommentMediaViewHolder) viewHolderFindViewHolderForAdapterPosition).o2();
            }
            if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                iFindFirstVisibleItemPosition++;
            } else {
                return;
            }
        }
    }

    @Override // X.AbstractC342640DOp, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        C0E4D c0e4dP2;
        ECVideoPlayerView eCVideoPlayerView;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if ((holder instanceof CommentMediaViewHolder) && (c0e4dP2 = ((CommentMediaViewHolder) holder).p2()) != null && (eCVideoPlayerView = c0e4dP2.g) != null) {
            eCVideoPlayerView.stop();
        }
    }

    @Override // com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (i >= 0 && i < ((ArrayList) this.v).size()) {
            ICommentComponent iCommentComponent = (ICommentComponent) CollectionsKt___CollectionsKt.getOrNull(this.v, i);
            String viewType = null;
            if (C15RD.LIZJ()) {
                if (iCommentComponent != null) {
                    if (iCommentComponent instanceof CommentSliceComponent) {
                        String componentType = iCommentComponent.getComponentType();
                        if (componentType == null) {
                            return 1000;
                        }
                        ConcurrentHashMap<String, Integer> concurrentHashMap = C15RF.LIZ;
                        if (!concurrentHashMap.containsKey(componentType)) {
                            if (Intrinsics.areEqual(componentType, ComponentType.TAB_FILTER.getType())) {
                                concurrentHashMap.put(componentType, 1001);
                            } else if (Intrinsics.areEqual(componentType, ComponentType.SORT_HEADER.getType())) {
                                concurrentHashMap.put(componentType, 1002);
                            } else if (StringsKt__StringsJVMKt.startsWith$default(componentType, ComponentType.COMMENT_MEDIA.getType(), false, 2, null)) {
                                concurrentHashMap.put(componentType, 1003);
                            } else {
                                int i2 = C15RF.LIZIZ;
                                C15RF.LIZIZ = i2 + 1;
                                concurrentHashMap.put(componentType, Integer.valueOf(i2 + 1000));
                            }
                        }
                        Integer num = concurrentHashMap.get(componentType);
                        if (num == null) {
                            return 1000;
                        }
                        return num.intValue();
                    }
                    if (iCommentComponent instanceof CommentLynxComponent) {
                        String componentType2 = iCommentComponent.getComponentType();
                        if (componentType2 == null) {
                            return Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
                        }
                        ConcurrentHashMap<String, Integer> concurrentHashMap2 = C15RF.LIZ;
                        if (!concurrentHashMap2.containsKey(componentType2)) {
                            int i3 = C15RF.LIZJ;
                            C15RF.LIZJ = i3 + 1;
                            concurrentHashMap2.put(componentType2, Integer.valueOf(i3 + Constants.ASSEMBLE_PUSH_RETRY_INTERVAL));
                        }
                        Integer num2 = concurrentHashMap2.get(componentType2);
                        if (num2 == null) {
                            return Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
                        }
                        return num2.intValue();
                    }
                    return 3000;
                }
                return 3000;
            }
            if (iCommentComponent != null) {
                viewType = iCommentComponent.getViewType();
            }
            if (Intrinsics.areEqual(viewType, ComponentViewType.SLICE.getType())) {
                String componentType3 = iCommentComponent.getComponentType();
                if (Intrinsics.areEqual(componentType3, ComponentType.TAB_FILTER.getType())) {
                    return ItemViewType.SLICE_TAB_FILTER.getType();
                }
                if (Intrinsics.areEqual(componentType3, ComponentType.SORT_HEADER.getType())) {
                    return ItemViewType.SLICE_SORT_HEADER.getType();
                }
                if (Intrinsics.areEqual(componentType3, ComponentType.COMMENT_HEAD.getType())) {
                    return ItemViewType.SLICE_COMMENT_HEAD.getType();
                }
                if (Intrinsics.areEqual(componentType3, ComponentType.COMMENT_MEDIA.getType())) {
                    return ItemViewType.SLICE_COMMENT_MEDIA.getType();
                }
                return ItemViewType.SLICE.getType();
            }
            if (Intrinsics.areEqual(viewType, ComponentViewType.LYNX.getType())) {
                return ItemViewType.LYNX.getType();
            }
            if (Intrinsics.areEqual(viewType, ComponentViewType.NATIVE.getType())) {
                return ItemViewType.NATIVE.getType();
            }
            return ItemViewType.NATIVE.getType();
        }
        return ItemViewType.NATIVE.getType();
    }

    public CommentAdapter(C20559515Qg c20559515Qg, RecyclerView listRv) {
        Intrinsics.checkNotNullParameter(listRv, "listRv");
        this.f7099t = c20559515Qg;
        this.u = listRv;
        this.v = new ArrayList();
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 57));
    }

    @Override // com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(final RecyclerView.ViewHolder holder, final int i) {
        ICommentComponent iCommentComponent;
        CommentLynxComponent commentLynxComponent;
        CommentSliceComponent commentSliceComponent;
        CommentSliceComponent commentSliceComponent2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C15RP c15rp = null;
        if (i >= 0 && i < ((ArrayList) this.v).size()) {
            iCommentComponent = (ICommentComponent) CollectionsKt___CollectionsKt.getOrNull(this.v, i);
        } else {
            iCommentComponent = null;
        }
        if (holder instanceof FilterCardViewHolder) {
            if ((iCommentComponent instanceof CommentSliceComponent) && (commentSliceComponent2 = (CommentSliceComponent) iCommentComponent) != null) {
                ((FilterCardViewHolder) holder).o2(commentSliceComponent2, (Function1) this.x.getValue(), this.y);
            }
        } else if (holder instanceof C20562015Rf) {
            if ((iCommentComponent instanceof CommentSliceComponent) && (commentSliceComponent = (CommentSliceComponent) iCommentComponent) != null) {
                C20562015Rf c20562015Rf = (C20562015Rf) holder;
                ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42(this, 58);
                int height = this.u.getHeight();
                c20562015Rf.getClass();
                c20562015Rf.f = aLambdaS873S0100000_42;
                c20562015Rf.g = height;
                c20562015Rf.k2(commentSliceComponent.getTemplate());
                c20562015Rf.l2(commentSliceComponent);
            }
        } else if ((holder instanceof C15RI) && (iCommentComponent instanceof CommentLynxComponent) && (commentLynxComponent = (CommentLynxComponent) iCommentComponent) != null) {
            C15RI c15ri = (C15RI) holder;
            c15ri.getClass();
            CommentLynxView commentLynxView = c15ri.b;
            if (commentLynxView != null) {
                C20559515Qg c20559515Qg = c15ri.a;
                if (c20559515Qg != null) {
                    c15rp = c20559515Qg.LJ;
                }
                commentLynxView.LIZ(commentLynxComponent, c15rp);
            }
            if (Intrinsics.areEqual(commentLynxComponent.getComponentType(), ComponentType.COMMENT_NPS.getType())) {
                String str = C359160Dvr.LIZ;
                ECSPService.INSTANCE.setLong(C359160Dvr.LIZIZ, System.currentTimeMillis() + C359170Dvs.LIZIZ());
            }
        }
        if (this.z && this.y == null) {
            return;
        }
        TimonTransmit.android_view_View_post(holder.itemView, new Runnable() { // from class: X.15RH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LinearLayoutManager linearLayoutManager;
                int type;
                String str2;
                C15RP c15rp2;
                String commentMonitorName;
                C15RP c15rp3;
                CommentParams commentParams;
                CommentExtras commentExtras;
                RecyclerView.LayoutManager layoutManager = this.a.u.getLayoutManager();
                if ((layoutManager instanceof GridLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null && linearLayoutManager.findLastVisibleItemPosition() == i) {
                    CommentAdapter commentAdapter = this.a;
                    if (!commentAdapter.z) {
                        commentAdapter.z = true;
                        C20559515Qg c20559515Qg2 = commentAdapter.f7099t;
                        if (c20559515Qg2 == null || (c15rp3 = c20559515Qg2.LJ) == null || (commentParams = c15rp3.LIZ) == null || (commentExtras = commentParams.getCommentExtras()) == null || (commentMonitorName = commentExtras.getCommentMonitorName()) == null) {
                            commentMonitorName = "";
                        }
                        C0DOI.LJFF(commentMonitorName).LJII();
                    }
                    FetchFrom fetchFrom = this.a.y;
                    if (fetchFrom != null) {
                        String perfMobKey = fetchFrom.getPerfMobKey();
                        CommentAdapter commentAdapter2 = this.a;
                        commentAdapter2.y = null;
                        if (perfMobKey != null) {
                            C20559515Qg c20559515Qg3 = commentAdapter2.f7099t;
                            if (c20559515Qg3 != null && (c15rp2 = c20559515Qg3.LJ) != null) {
                                type = c15rp2.LIZ();
                            } else {
                                type = DataType.PRODUCT.getType();
                            }
                            C0DMN.LIZ.getClass();
                            if (C0DMN.LIZIZ()) {
                                str2 = "goods";
                            } else {
                                str2 = "shop";
                            }
                            Lazy<Map<String, InteractionPerfMonitor>> lazy = InteractionPerfMonitor.LJIIIIZZ;
                            InteractionPerfMonitor interactionPerfMonitorLIZ = C15RL.LIZ(perfMobKey);
                            Context context = holder.itemView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            interactionPerfMonitorLIZ.LIZ(context, type, str2, perfMobKey);
                        }
                    }
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    @Override // com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.recyclerview.widget.RecyclerView.ViewHolder onCreateBasicViewHolder(android.view.ViewGroup r9, int r10) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.commentv3.uitree.list.rvkit.CommentAdapter.onCreateBasicViewHolder(android.view.ViewGroup, int):androidx.recyclerview.widget.RecyclerView$ViewHolder");
    }

    public final void LLLLLJLJLL(final List<ICommentComponent> data, boolean z, FetchFrom fetchFrom) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(fetchFrom, "fetchFrom");
        ((ArrayList) this.v).clear();
        ((ArrayList) this.v).addAll(data);
        setShowFooter(z);
        LLLLIL();
        List<CommentMediaViewHolder> list = CommentMediaViewHolder.j;
        C20561015Qv.LIZ();
        notifyDataSetChanged();
        TimonTransmit.android_view_View_post(this.u, new Runnable() { // from class: X.15RC
            public CallbackRunnable _d_p;

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0037, code lost:
            
                ((kotlin.jvm.functions.Function1) r5.a.x.getValue()).invoke(0);
             */
            /* JADX WARN: Code restructure failed: missing block: B:15:0x0048, code lost:
            
                return;
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    r5 = this;
                    com.bytedance.android.shopping.commentv3.uitree.list.rvkit.CommentAdapter r0 = r5.a
                    X.15Qg r0 = r0.f7099t
                    r4 = 0
                    if (r0 == 0) goto L49
                    X.15RP r0 = r0.LJ
                    if (r0 == 0) goto L49
                    boolean r1 = r0.LIZJ()
                    r0 = 1
                    if (r1 != r0) goto L49
                L12:
                    java.util.List<com.bytedance.android.shopping.commentv3.data.interfaces.ICommentComponent> r0 = r2
                    java.util.Iterator r3 = r0.iterator()
                L18:
                    boolean r0 = r3.hasNext()
                    if (r0 == 0) goto L37
                    java.lang.Object r2 = r3.next()
                    r0 = r2
                    com.bytedance.android.shopping.commentv3.data.interfaces.ICommentComponent r0 = (com.bytedance.android.shopping.commentv3.data.interfaces.ICommentComponent) r0
                    java.lang.String r1 = r0.getComponentType()
                    com.bytedance.android.shopping.commentv3.data.ComponentType r0 = com.bytedance.android.shopping.commentv3.data.ComponentType.TAB_FILTER
                    java.lang.String r0 = r0.getType()
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L18
                    if (r2 != 0) goto L48
                L37:
                    com.bytedance.android.shopping.commentv3.uitree.list.rvkit.CommentAdapter r0 = r5.a
                    kotlin.Lazy r0 = r0.x
                    java.lang.Object r1 = r0.getValue()
                    kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
                    r1.invoke(r0)
                L48:
                    return
                L49:
                    com.bytedance.android.shopping.commentv3.uitree.list.rvkit.CommentAdapter r0 = r5.a
                    r0.LLLLLJIL()
                    goto L12
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C15RC.run():void");
            }
        });
        this.y = fetchFrom;
        Lazy<Map<String, InteractionPerfMonitor>> lazy = InteractionPerfMonitor.LJIIIIZZ;
        C15RL.LIZ(fetchFrom.getPerfMobKey()).LJII = System.currentTimeMillis();
    }
}
