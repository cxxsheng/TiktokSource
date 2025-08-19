package com.ss.android.ugc.aweme.ad.comment.fragment;

import X.C0QSZ;
import X.C0YVN;
import X.C1051840dMx;
import X.C1060580db3;
import X.C1060600db5;
import X.C1060660dbB;
import X.C1069200dox;
import X.InterfaceC1027710ck2;
import X.InterfaceC1050040dK3;
import X.InterfaceC1050640dL1;
import X.InterfaceC1060590db4;
import X.InterfaceC1060610db6;
import X.InterfaceC1060620db7;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.comment.fragment.model.FeedBackModel;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class AdCommentFragmentAdapter extends RecyclerViewWithFooterAdapter implements InterfaceC1050040dK3 {
    public final Fragment a;
    public final RecyclerView b;
    public final boolean c;
    public final VideoCommentPageParam d;
    public final Long e;
    public final Long f;
    public List<? extends C1060600db5> g;
    public InterfaceC1050640dL1 h;
    public C1060580db3 i;
    public InterfaceC1060620db7 j;
    public String k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public Aweme f8467m;
    public String n;
    public Function1<? super FeedBackModel, Unit> o;
    public Function1<? super String, Unit> p;
    public C1051840dMx q;
    public final Lazy r;

    @Override // X.InterfaceC1050040dK3
    public final List<C1060600db5> getItems() {
        return this.g;
    }

    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return this.g.size();
    }

    public final C0QSZ LLLLIL() {
        return (C0QSZ) this.r.getValue();
    }

    public final void LLLLL() {
        C1060580db3 c1060580db3 = this.i;
        if (c1060580db3 != null) {
            c1060580db3.b.reset();
            c1060580db3.b.setVisibility(8);
            c1060580db3.c.setVisibility(0);
            c1060580db3.c.setText("暂时没有更多了");
        }
    }

    public final void LLLLLIL() {
        C1060580db3 c1060580db3 = this.i;
        if (c1060580db3 != null) {
            c1060580db3.b.reset();
            c1060580db3.b.setVisibility(8);
            c1060580db3.c.setText("暂时没有更多了");
            c1060580db3.c.setVisibility(0);
        }
    }

    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        return this.g.get(i).LIZ;
    }

    public final void LLLLJI(List<? extends C1060600db5> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.g = list;
        C0QSZ c0qszLLLLIL = LLLLIL();
        if (c0qszLLLLIL != null) {
            c0qszLLLLIL.LIZIZ();
        }
        notifyDataSetChanged();
    }

    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final void onBindFooterViewHolder(RecyclerView.ViewHolder viewHolder) {
        C1060580db3 c1060580db3;
        if ((viewHolder instanceof C1060580db3) && (c1060580db3 = (C1060580db3) viewHolder) != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(c1060580db3.a.getContext());
            builderCreateDefaultBuilder.setColorMode(0);
            c1060580db3.b.setBuilder(builderCreateDefaultBuilder);
        }
    }

    @Override // X.InterfaceC1050040dK3
    public final void LLILIL(List<? extends Object> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        ArrayList arrayList = new ArrayList();
        for (Object obj : items) {
            if ((obj instanceof C1060600db5) && obj != null) {
                arrayList.add(obj);
            }
        }
        this.g = arrayList;
    }

    public final void LLLLLILLIL(boolean z) {
        if (z) {
            C1060580db3 c1060580db3 = this.i;
            if (c1060580db3 != null) {
                c1060580db3.b.showLoading();
                c1060580db3.b.setVisibility(0);
                c1060580db3.c.setVisibility(8);
                return;
            }
            return;
        }
        C1060580db3 c1060580db32 = this.i;
        if (c1060580db32 == null) {
            return;
        }
        c1060580db32.b.reset();
        c1060580db32.b.setVisibility(8);
    }

    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0708, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        C1060580db3 c1060580db3 = new C1060580db3(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.i = c1060580db3;
        return c1060580db3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C0QSZ c0qszLLLLIL = LLLLIL();
        if (c0qszLLLLIL != null && c0qszLLLLIL.LJFF(getBasicItemViewType(i))) {
            C0QSZ c0qszLLLLIL2 = LLLLIL();
            if (c0qszLLLLIL2 != null) {
                c0qszLLLLIL2.LIZJ(i, viewHolder);
            }
        } else if (viewHolder instanceof InterfaceC1060610db6) {
            InterfaceC1060610db6 interfaceC1060610db6 = (InterfaceC1060610db6) viewHolder;
            interfaceC1060610db6.O1(this.g.get(i).LIZIZ, this.h, i);
            interfaceC1060610db6.X1();
        } else if (viewHolder instanceof InterfaceC1060590db4) {
            InterfaceC1060590db4 interfaceC1060590db4 = (InterfaceC1060590db4) viewHolder;
            interfaceC1060590db4.S1(this.g.get(i), i);
            interfaceC1060590db4.L0(this.o);
            interfaceC1060590db4.U(this.p);
        } else if (viewHolder instanceof C1060660dbB) {
            C0YVN c0yvn = new C0YVN();
            c0yvn.LIZLLL = this.k;
            c0yvn.LIZ = this.g.get(i).LIZLLL;
            c0yvn.LIZIZ = this.g.get(i).LIZJ;
            c0yvn.LJFF = true;
            c0yvn.LJI = this.n;
            c0yvn.LJII = false;
            C1060660dbB c1060660dbB = (C1060660dbB) viewHolder;
            c1060660dbB.itemView.getContext();
            c1060660dbB.k2(c0yvn);
        }
        InterfaceC1060620db7 interfaceC1060620db7 = this.j;
        if (interfaceC1060620db7 != null) {
            interfaceC1060620db7.LIZ(i);
        }
    }

    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        int i2;
        C0QSZ c0qszLLLLIL;
        RecyclerView.ViewHolder viewHolderLIZ;
        Intrinsics.checkNotNullParameter(parent, "parent");
        C0QSZ c0qszLLLLIL2 = LLLLIL();
        if (c0qszLLLLIL2 != null && c0qszLLLLIL2.LJFF(i) && (c0qszLLLLIL = LLLLIL()) != null && (viewHolderLIZ = c0qszLLLLIL.LIZ(i, parent)) != null) {
            return viewHolderLIZ;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    Object objLIZJ = ((InterfaceC1027710ck2) this.l.getValue()).LIZJ(parent);
                    Intrinsics.checkNotNull(objLIZJ, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.ViewHolder");
                    return (RecyclerView.ViewHolder) objLIZJ;
                }
                if (this.c) {
                    i2 = R.layout.__res_0x7f0d1d94;
                } else {
                    i2 = R.layout.__res_0x7f0d1d93;
                }
                Fragment fragment = this.a;
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                boolean z = this.c;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i2, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new AdCommentViewHolder(fragment, context, z, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, LLLLIL());
            }
            C0YVN c0yvn = new C0YVN();
            c0yvn.LJII = false;
            C1060660dbB c1060660dbB = new C1060660dbB(new C1069200dox(parent.getContext(), 0), c0yvn.LJIIIIZZ);
            c1060660dbB.a.setEventType(this.k);
            return c1060660dbB;
        }
        Object objLIZJ2 = ((InterfaceC1027710ck2) this.l.getValue()).LIZJ(parent);
        Intrinsics.checkNotNull(objLIZJ2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.ViewHolder");
        return (RecyclerView.ViewHolder) objLIZJ2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        InterfaceC1060590db4 interfaceC1060590db4;
        InterfaceC1060590db4 interfaceC1060590db42;
        C0QSZ c0qszLLLLIL;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Boolean boolValueOf = null;
        if ((!this.g.isEmpty()) && i < this.g.size() && (c0qszLLLLIL = LLLLIL()) != null && c0qszLLLLIL.LJFF(getBasicItemViewType(i))) {
            C0QSZ c0qszLLLLIL2 = LLLLIL();
            if (c0qszLLLLIL2 != null) {
                boolValueOf = Boolean.valueOf(c0qszLLLLIL2.LJ(holder, i, payloads));
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                return;
            }
            super.onBindViewHolder(holder, i, payloads);
            return;
        }
        if ((!payloads.isEmpty()) && Intrinsics.areEqual("is_payload", payloads.get(0))) {
            if ((holder instanceof InterfaceC1060590db4) && (interfaceC1060590db42 = (InterfaceC1060590db4) holder) != null) {
                interfaceC1060590db42.LJJIIJ();
                return;
            }
            return;
        }
        if ((!payloads.isEmpty()) && Intrinsics.areEqual("comment_highlight_text", payloads.get(0))) {
            if (!(holder instanceof InterfaceC1060590db4) || (interfaceC1060590db4 = (InterfaceC1060590db4) holder) == null) {
                return;
            }
            interfaceC1060590db4.z(this.g.get(i));
            return;
        }
        super.onBindViewHolder(holder, i, payloads);
    }

    public AdCommentFragmentAdapter(Fragment fragment, RecyclerView recyclerView, boolean z, VideoCommentPageParam videoCommentPageParam, Long l, Long l2) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.a = fragment;
        this.b = recyclerView;
        this.c = z;
        this.d = videoCommentPageParam;
        this.e = l;
        this.f = l2;
        this.g = new ArrayList();
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(43));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 174));
    }
}
