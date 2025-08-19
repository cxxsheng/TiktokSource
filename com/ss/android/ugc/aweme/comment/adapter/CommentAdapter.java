package com.ss.android.ugc.aweme.comment.adapter;

import X.AbstractC1041720d6d;
import X.AbstractC1043110d8s;
import X.AbstractC1043350d9G;
import X.AbstractC1045160dCB;
import X.C1040760d55;
import X.C1040810d5A;
import X.C1041590d6Q;
import X.C1041710d6c;
import X.C1042900d8X;
import X.C1043100d8r;
import X.C1043270d98;
import X.C1043300d9B;
import X.C1043360d9H;
import X.C1043380d9J;
import X.C1043390d9K;
import X.C1043400d9L;
import X.C1043430d9O;
import X.C1043750d9u;
import X.C1043800d9z;
import X.C1043910dAA;
import X.C1044620dBJ;
import X.C1045080dC3;
import X.C1051100dLl;
import X.C1052020dNF;
import X.C1052960dOl;
import X.C1059710dZe;
import X.C1334180kiL;
import X.C644350P9a;
import X.C889680YoV;
import X.InterfaceC1040120d43;
import X.InterfaceC1041550d6M;
import X.InterfaceC1041790d6k;
import X.InterfaceC1042970d8e;
import X.InterfaceC1043310d9C;
import X.InterfaceC1043320d9D;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.arch.core.util.Function;
import androidx.core.util.Consumer;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.adapter.CommentAdapter;
import com.ss.android.ugc.aweme.comment.api.CmtVhUiUpdateEvent;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.event.CommentEventDiggParam;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.model.CommentLoginButtonStruct;
import com.ss.android.ugc.aweme.comment.model.CommentVideoDescStruct;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.commentlist.CommentListStatus;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.replytree.replylist.ReplyTreeListFragment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class CommentAdapter extends BaseCommentAdapter<ICommentItem> {
    public final RecyclerView H;
    public final Fragment I;

    /* renamed from: J, reason: collision with root package name */
    public final C644350P9a f8949J;
    public final int K;
    public final C1043430d9O L;
    public CommentRoot<?> M;
    public VideoCommentPageParam N;

    /* renamed from: O, reason: collision with root package name */
    public DmtStatusView f8950O;
    public boolean P;
    public Fragment Q;
    public final Context R;
    public final C1043100d8r S;
    public final Lazy T;
    public C1043270d98 U;

    @Override // com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter
    public final void LLZZLLIL() {
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void addData(List<ICommentItem> list) {
    }

    @Override // com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter
    public final CommentRoot<?> LLLZ() {
        return this.M;
    }

    @Override // com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter
    public final VideoCommentPageParam LLLZIL() {
        return this.N;
    }

    @Override // com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter
    public final InterfaceC1041790d6k LLLLZLLIL() {
        return g();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final List<ICommentItem> getData() {
        List mItems = this.mItems;
        Intrinsics.checkNotNullExpressionValue(mItems, "mItems");
        return mItems;
    }

    @Override // com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter
    public final CommentAdapterMobs LLLLZIL() {
        RecyclerView recyclerView = this.H;
        Fragment fragment = this.I;
        if (fragment == null) {
            fragment = this.Q;
        }
        return new CommentAdapterMobs(this, recyclerView, fragment);
    }

    @Override // com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter
    public final C1041590d6Q LLLLZLL() {
        return new C1041590d6Q(this, this.H, this.I, this.f8949J);
    }

    @Override // com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter
    public final boolean LLZ() {
        DmtStatusView dmtStatusView = this.f8950O;
        if (dmtStatusView == null || !dmtStatusView.isShowingEmpty()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter
    public final void LLZLLLL() {
        g().zd().LIZIZ(C1043400d9L.LIZ);
    }

    public final InterfaceC1041790d6k g() {
        return (InterfaceC1041790d6k) this.T.getValue();
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return getBasicItemCount() + (this.mShowFooter ? 1 : 0) + (this.P ? 1 : 0);
    }

    @Override // com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter
    public final boolean LLLZLL() {
        CommentRoot<?> commentRoot;
        VideoCommentPageParam videoCommentPageParam = this.N;
        if (videoCommentPageParam != null && !videoCommentPageParam.isLandscape() && !C1045080dC3.LIZ(this.R) && !(this.Q instanceof ReplyTreeListFragment) && (commentRoot = this.M) != null && C1052020dNF.LJIILJJIL(commentRoot)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter
    public final boolean LLLZLZ() {
        Collection collection;
        if (C1052960dOl.LJFF() && (collection = this.mItems) != null) {
            if ((collection instanceof Collection) && collection.isEmpty()) {
                return false;
            }
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (it.next() instanceof CommentLoginButtonStruct) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter
    public final void LLLZL() {
        C1043100d8r c1043100d8r = this.S;
        int i = this.K;
        InterfaceC1041790d6k context = g();
        c1043100d8r.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        final AbstractC1043110d8s abstractC1043110d8s = c1043100d8r.LIZ.get(Integer.valueOf(i));
        if (abstractC1043110d8s != null) {
            for (InterfaceC1042970d8e interfaceC1042970d8e : abstractC1043110d8s.LIZJ()) {
                Intrinsics.checkNotNullParameter(interfaceC1042970d8e, "<this>");
                Iterator<T> it = interfaceC1042970d8e.LIZIZ().iterator();
                while (it.hasNext()) {
                    abstractC1043110d8s.LIZ.put(Integer.valueOf(((Number) it.next()).intValue()), interfaceC1042970d8e);
                }
                ((ArrayList) abstractC1043110d8s.LIZIZ).add(interfaceC1042970d8e);
            }
            InterfaceC1043320d9D interfaceC1043320d9DLIZIZ = abstractC1043110d8s.LIZIZ();
            if (interfaceC1043320d9DLIZIZ != null) {
                ((ArrayList) abstractC1043110d8s.LIZIZ).add(interfaceC1043320d9DLIZIZ);
            }
            for (Object obj : abstractC1043110d8s.LIZ()) {
                Intrinsics.checkNotNullParameter(obj, "<this>");
                ((ArrayList) abstractC1043110d8s.LIZIZ).add(obj);
            }
            Iterator it2 = ((ArrayList) abstractC1043110d8s.LIZIZ).iterator();
            while (it2.hasNext()) {
                ((InterfaceC1043320d9D) it2.next()).LIZLLL(context);
            }
            final CommentAdapter adapter = context.getAdapter();
            final C1040810d5A c1040810d5A = new C1040810d5A();
            c1040810d5A.LIZLLL(context);
            C1059710dZe.LIZIZ(adapter, C1042900d8X.class, new Function() { // from class: X.0d8Z
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj2) {
                    C1042900d8X c1042900d8X = (C1042900d8X) obj2;
                    int i2 = c1042900d8X.LIZJ;
                    ViewGroup viewGroup = c1042900d8X.LIZIZ;
                    if (viewGroup == null) {
                        return null;
                    }
                    InterfaceC1042970d8e interfaceC1042970d8e2 = (InterfaceC1042970d8e) ((LinkedHashMap) abstractC1043110d8s.LIZ).get(Integer.valueOf(i2));
                    if (interfaceC1042970d8e2 == null) {
                        return c1040810d5A.LIZJ(viewGroup, i2);
                    }
                    return interfaceC1042970d8e2.LIZJ(viewGroup, i2);
                }
            });
            C1059710dZe.LIZ(adapter, C1041710d6c.class, new Consumer() { // from class: X.0d8f
                @Override // androidx.core.util.Consumer
                public final void accept(Object obj2) {
                    C1041710d6c c1041710d6c = (C1041710d6c) obj2;
                    RecyclerView.ViewHolder viewHolder = c1041710d6c.LIZIZ;
                    if (viewHolder != null) {
                        int i2 = c1041710d6c.LIZJ;
                        InterfaceC1042970d8e interfaceC1042970d8e2 = (InterfaceC1042970d8e) ((LinkedHashMap) abstractC1043110d8s.LIZ).get(Integer.valueOf(adapter.getItemViewType(i2)));
                        if (interfaceC1042970d8e2 != null) {
                            interfaceC1042970d8e2.LIZ(viewHolder, i2);
                        } else {
                            c1040810d5A.LIZ(viewHolder, i2);
                        }
                    }
                }
            });
            C1059710dZe.LIZIZ(adapter, C1040760d55.class, new Function() { // from class: X.0d8g
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj2) {
                    C1040760d55 c1040760d55 = (C1040760d55) obj2;
                    RecyclerView.ViewHolder viewHolder = c1040760d55.LIZIZ;
                    if (viewHolder == null) {
                        return Boolean.FALSE;
                    }
                    int i2 = c1040760d55.LIZJ;
                    int itemViewType = adapter.getItemViewType(i2);
                    InterfaceC1042970d8e interfaceC1042970d8e2 = (InterfaceC1042970d8e) ((LinkedHashMap) abstractC1043110d8s.LIZ).get(Integer.valueOf(itemViewType));
                    if (interfaceC1042970d8e2 != null) {
                        return Boolean.valueOf(interfaceC1042970d8e2.mo16LIZ(viewHolder, i2));
                    }
                    return Boolean.FALSE;
                }
            });
            Iterator it3 = ((ArrayList) abstractC1043110d8s.LIZIZ).iterator();
            while (it3.hasNext()) {
                ((InterfaceC1043320d9D) it3.next()).LJ(context);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter
    public final void LLZZ(C1043750d9u c1043750d9u) {
        this.G = c1043750d9u;
    }

    @Override // com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter
    public final boolean LLLZZ(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        return holder instanceof C1334180kiL;
    }

    @Override // com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter
    public final void b(InterfaceC1043310d9C recyclerAbility) {
        Intrinsics.checkNotNullParameter(recyclerAbility, "recyclerAbility");
        this.E = recyclerAbility;
    }

    @Override // com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter
    public final void LLZZZIL(Fragment fragment) {
        this.Q = fragment;
        LLLZI().LIZIZ = fragment;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        return getData().get(i).getViewType();
    }

    @Override // X.AbstractC1042930d8a, X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) {
        RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(viewGroup);
        View view = viewHolderOnCreateFooterViewHolder.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtStatusView");
        this.f8950O = (DmtStatusView) view;
        return viewHolderOnCreateFooterViewHolder;
    }

    @Override // X.AbstractC1334170kiK
    public final int LLLLIL(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return (int) UIUtils.dip2Px(view.getContext(), 45.0f);
    }

    @Override // com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter
    public final void LLZLI(Comment item) {
        Intrinsics.checkNotNullParameter(item, "item");
        g().zd().LIZIZ(new C1043380d9J(item));
    }

    @Override // com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter
    public final void LLZLL(boolean z) {
        g().zd().LIZIZ(new C1043390d9K(z));
    }

    @Override // com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter
    public final void LLZZJLIL(CommentRoot<?> commentRoot) {
        this.M = commentRoot;
        g().zd().LIZIZ(new C1043360d9H(commentRoot));
    }

    @Override // com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter
    public final void a(final VideoCommentPageParam videoCommentPageParam) {
        this.N = videoCommentPageParam;
        LLLLZLLLI().LJIIIIZZ = true;
        g().zd().LIZIZ(new AbstractC1043350d9G(videoCommentPageParam) { // from class: X.0d9I
            public final VideoCommentPageParam LIZ;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C1043370d9I) && Intrinsics.areEqual(this.LIZ, ((C1043370d9I) obj).LIZ);
            }

            public final int hashCode() {
                VideoCommentPageParam videoCommentPageParam2 = this.LIZ;
                if (videoCommentPageParam2 == null) {
                    return 0;
                }
                return videoCommentPageParam2.hashCode();
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PageParamChanged(pageParam=");
                sb.append(this.LIZ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            {
                this.LIZ = videoCommentPageParam;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void setShowFooter(boolean z) {
        if (LLLZLZ()) {
            C1052960dOl.LJI("showFooter: false");
            super.setShowFooter(false);
        } else {
            C1052960dOl.LJI("showFooter: true");
            super.setShowFooter(z);
        }
    }

    @Override // X.AbstractC1334170kiK
    public final void LLLLLLLLL(DmtStatusView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (C1045080dC3.LIZ(view.getContext())) {
            view.setPadding(view.getPaddingLeft(), (int) (view.getPaddingTop() + UIUtils.dip2Px(view.getContext(), 8.0f)), view.getPaddingRight(), (int) (view.getPaddingBottom() + UIUtils.dip2Px(view.getContext(), 8.0f)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter
    public final ICommentItem LLLZIIL(RecyclerView.ViewHolder holder) {
        InterfaceC1041550d6M interfaceC1041550d6M;
        Intrinsics.checkNotNullParameter(holder, "holder");
        ICommentItem iCommentItemLLJJ = null;
        if ((holder instanceof InterfaceC1041550d6M) && (interfaceC1041550d6M = (InterfaceC1041550d6M) holder) != null) {
            iCommentItemLLJJ = interfaceC1041550d6M.LLJJ();
        }
        if (holder instanceof AbstractC1041720d6d) {
            AbstractC1041720d6d abstractC1041720d6d = (AbstractC1041720d6d) holder;
            if (C1044620dBJ.LJJIIZI(abstractC1041720d6d.i2())) {
                return new CommentItemViewState(abstractC1041720d6d.i2());
            }
            return iCommentItemLLJJ;
        }
        return iCommentItemLLJJ;
    }

    @Override // com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter
    public final void LLZLLIL(String str) {
        VideoCommentPageParam videoCommentPageParam = this.N;
        if (videoCommentPageParam != null) {
            HashMap map = new HashMap();
            map.put("cid", str);
            EventBusWrapper.post(new C889680YoV(videoCommentPageParam.getGroupId(), "comment_delete", videoCommentPageParam.getEnterFrom(), new JSONObject(map)));
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter
    public final void LLZZZZ(C1043270d98 c1043270d98) {
        Activity activity;
        C1043270d98 c1043270d982 = this.U;
        final boolean z = true;
        if (c1043270d982 != null && c1043270d982.equals(c1043270d98)) {
            return;
        }
        this.U = c1043270d98;
        if (c1043270d98 == null || c1043270d98.LIZ == CommentListStatus.IDLE) {
            z = false;
        }
        Context context = this.R;
        if ((context instanceof FragmentActivity) && (activity = (Activity) context) != null) {
            TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable() { // from class: X.0d99
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int itemCount;
                    int itemCount2;
                    int itemCount3;
                    final CommentAdapter commentAdapter = this.a;
                    if (commentAdapter.P) {
                        if (z) {
                            if (commentAdapter.mShowFooter) {
                                itemCount3 = commentAdapter.getItemCount() - 2;
                            } else {
                                itemCount3 = commentAdapter.getItemCount() - 1;
                            }
                            commentAdapter.notifyItemChanged(itemCount3);
                            return;
                        }
                        if (commentAdapter.mShowFooter) {
                            itemCount2 = commentAdapter.getItemCount() - 2;
                        } else {
                            itemCount2 = commentAdapter.getItemCount() - 1;
                        }
                        commentAdapter.notifyItemRemoved(itemCount2);
                        return;
                    }
                    if (!z) {
                        return;
                    }
                    RecyclerView recyclerView = commentAdapter.H;
                    if (recyclerView != null && recyclerView.isComputingLayout()) {
                        TimonTransmit.android_view_View_post(commentAdapter.H, new Runnable() { // from class: X.0d9A
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                int itemCount4;
                                CommentAdapter commentAdapter2 = commentAdapter;
                                if (commentAdapter2.mShowFooter) {
                                    itemCount4 = commentAdapter2.getItemCount() - 1;
                                } else {
                                    itemCount4 = commentAdapter2.getItemCount();
                                }
                                commentAdapter2.notifyItemInserted(itemCount4);
                            }
                        });
                        return;
                    }
                    if (commentAdapter.mShowFooter) {
                        itemCount = commentAdapter.getItemCount() - 1;
                    } else {
                        itemCount = commentAdapter.getItemCount();
                    }
                    commentAdapter.notifyItemInserted(itemCount);
                }
            });
        }
        this.P = z;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.mShowFooter && i == getItemCount() - 1) {
            return Integer.MIN_VALUE;
        }
        if (this.P) {
            if (!this.mShowFooter || i != getItemCount() - 2) {
                if (!this.mShowFooter && i == getItemCount() - 1) {
                    return -1;
                }
            } else {
                return -1;
            }
        }
        return getBasicItemViewType(i);
    }

    @Override // com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter
    public final void LLZILL(String str) throws JSONException {
        String groupId;
        Object next;
        InterfaceC1040120d43 interfaceC1040120d43;
        Comment comment;
        if (getBasicItemCount() == 0) {
            return;
        }
        Collection mItems = this.mItems;
        Intrinsics.checkNotNullExpressionValue(mItems, "mItems");
        Iterator it = mItems.iterator();
        while (true) {
            groupId = null;
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(C1043910dAA.LIZ((ICommentItem) next), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        ICommentItem iCommentItem = (ICommentItem) next;
        if (iCommentItem != null && (iCommentItem instanceof InterfaceC1040120d43) && (interfaceC1040120d43 = (InterfaceC1040120d43) iCommentItem) != null && (comment = interfaceC1040120d43.getComment()) != null) {
            CommentEventDiggParam commentEventDiggParam = new CommentEventDiggParam(comment.getCid(), comment.getDiggCount(), comment.getUserDigged());
            int i = 2;
            Object[] objArr = new Object[2];
            VideoCommentPageParam videoCommentPageParam = this.N;
            if (videoCommentPageParam != null) {
                groupId = videoCommentPageParam.getGroupId();
            }
            objArr[0] = groupId;
            objArr[1] = commentEventDiggParam;
            EventBusWrapper.post(new C1051100dLl(2, objArr));
            if (comment.getUserDigged() == 1) {
                i = 1;
            }
            C1043800d9z.LIZ(i, comment.getCid());
            h(iCommentItem);
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter
    public final void c(String str) {
        String sessionId;
        Object next;
        CommentItemViewState commentItemViewState;
        Comment comment;
        AbstractC1045160dCB abstractC1045160dCBTc1;
        if (getBasicItemCount() == 0) {
            return;
        }
        Collection mItems = this.mItems;
        Intrinsics.checkNotNullExpressionValue(mItems, "mItems");
        Iterator it = mItems.iterator();
        while (true) {
            sessionId = null;
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(C1043910dAA.LIZ((ICommentItem) next), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        ICommentItem iCommentItem = (ICommentItem) next;
        if (iCommentItem != null && (iCommentItem instanceof CommentItemViewState) && (commentItemViewState = (CommentItemViewState) iCommentItem) != null && (comment = commentItemViewState.getComment()) != null) {
            CmtVhUiUpdateEvent cmtVhUiUpdateEvent = CmtVhUiUpdateEvent.BURY;
            InterfaceC1043310d9C interfaceC1043310d9C = this.E;
            if (interfaceC1043310d9C != null && (abstractC1045160dCBTc1 = interfaceC1043310d9C.Tc1()) != null) {
                sessionId = abstractC1045160dCBTc1.getSessionId();
            }
            new C1043300d9B(comment, cmtVhUiUpdateEvent, sessionId).LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter
    public final void e(User user) {
        Aweme aweme;
        InterfaceC1040120d43 interfaceC1040120d43;
        Intrinsics.checkNotNullParameter(user, "user");
        int size = this.mItems.size();
        for (int i = 0; i < size; i++) {
            Object obj = this.mItems.get(i);
            Comment comment = null;
            if ((obj instanceof InterfaceC1040120d43) && (interfaceC1040120d43 = (InterfaceC1040120d43) obj) != null) {
                comment = interfaceC1040120d43.getComment();
            }
            if ((comment instanceof CommentVideoDescStruct) && (aweme = ((CommentVideoDescStruct) comment).getAweme()) != null && aweme.getAuthor() != null) {
                User author = aweme.getAuthor();
                if (author != null) {
                    author.setFollowStatus(user.getFollowStatus());
                }
                notifyItemChanged(i);
            }
        }
    }

    public final void h(ICommentItem iCommentItem) {
        String str;
        String cid;
        Integer numValueOf;
        String groupId;
        if ((iCommentItem instanceof InterfaceC1040120d43) && this.N != null) {
            Comment comment = ((InterfaceC1040120d43) iCommentItem).getComment();
            if (comment != null && comment.getUserDigged() == 1) {
                str = "comment_digg";
            } else {
                str = "comment_digg_cancel";
            }
            HashMap map = new HashMap();
            String enterFrom = null;
            if (comment != null) {
                cid = comment.getCid();
            } else {
                cid = null;
            }
            map.put("cid", cid);
            if (comment != null) {
                numValueOf = Integer.valueOf(comment.getUserDigged());
            } else {
                numValueOf = null;
            }
            map.put("is_digged", numValueOf);
            VideoCommentPageParam videoCommentPageParam = this.N;
            if (videoCommentPageParam != null) {
                groupId = videoCommentPageParam.getGroupId();
            } else {
                groupId = null;
            }
            VideoCommentPageParam videoCommentPageParam2 = this.N;
            if (videoCommentPageParam2 != null) {
                enterFrom = videoCommentPageParam2.getEnterFrom();
            }
            EventBusWrapper.post(new C889680YoV(groupId, str, enterFrom, new JSONObject(map)));
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter
    public final void LLZIL(String str) throws JSONException {
        String groupId;
        Object next;
        InterfaceC1040120d43 interfaceC1040120d43;
        Comment comment;
        if (getBasicItemCount() == 0) {
            return;
        }
        Collection mItems = this.mItems;
        Intrinsics.checkNotNullExpressionValue(mItems, "mItems");
        Iterator it = mItems.iterator();
        while (true) {
            groupId = null;
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(C1043910dAA.LIZ((ICommentItem) next), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        ICommentItem iCommentItem = (ICommentItem) next;
        if (iCommentItem != null && (iCommentItem instanceof InterfaceC1040120d43) && (interfaceC1040120d43 = (InterfaceC1040120d43) iCommentItem) != null && (comment = interfaceC1040120d43.getComment()) != null) {
            if (!comment.getUserBuried() && comment.getUserDigged() == 1) {
                CommentEventDiggParam commentEventDiggParam = new CommentEventDiggParam(comment.getCid(), comment.getDiggCount(), comment.getUserDigged());
                Object[] objArr = new Object[2];
                VideoCommentPageParam videoCommentPageParam = this.N;
                if (videoCommentPageParam != null) {
                    groupId = videoCommentPageParam.getGroupId();
                }
                objArr[0] = groupId;
                objArr[1] = commentEventDiggParam;
                EventBusWrapper.post(new C1051100dLl(2, objArr));
                C1043800d9z.LIZ(1, comment.getCid());
            }
            h(iCommentItem);
        }
    }

    public CommentAdapter(VideoCommentPageParam mPageParam, RecyclerView recyclerView, Fragment fragment, C644350P9a c644350P9a, int i) {
        String customLoadEmptyText;
        Intrinsics.checkNotNullParameter(mPageParam, "mPageParam");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.H = recyclerView;
        this.I = fragment;
        this.f8949J = c644350P9a;
        this.K = i;
        this.L = new C1043430d9O();
        this.S = new C1043100d8r();
        this.T = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 208));
        a(mPageParam);
        this.R = recyclerView.getContext();
        this.Q = fragment;
        VideoCommentPageParam videoCommentPageParam = this.N;
        if (videoCommentPageParam != null && (customLoadEmptyText = videoCommentPageParam.getCustomLoadEmptyText()) != null) {
            LLLLLIL(customLoadEmptyText);
        } else {
            LLLLLJIL(R.string.__res_0x7f11226e);
        }
    }
}
