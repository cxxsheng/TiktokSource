package com.ss.android.ugc.aweme.favorites.ui;

import X.AbstractC1331840keZ;
import X.C0BMY;
import X.C10IV;
import X.C19267410Jh;
import X.C1DXP;
import X.C2253308lU;
import X.InterfaceC1017920cUF;
import X.InterfaceC1477705jg;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FavoritesVideoListAdapter extends AbstractC1331840keZ<Aweme> {
    public final InterfaceC1477705jg B;
    public final C0BMY C;
    public final Lazy D;
    public C10IV E;
    public boolean F;
    public boolean G;
    public boolean H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public RecyclerView f9758J;
    public boolean K;
    public long L;
    public InterfaceC1017920cUF M;
    public boolean N;

    public final void onDestroy() {
        RecyclerView recyclerView = this.f9758J;
        if (recyclerView != null) {
            for (RecyclerView.ViewHolder viewHolder : C2253308lU.LIZ(recyclerView)) {
                if (viewHolder instanceof C19267410Jh) {
                    viewHolder.getClass();
                    EventBusWrapper.unregister(viewHolder);
                }
            }
        }
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.f9758J = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        onDestroy();
        this.f9758J = null;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if (holder instanceof C19267410Jh) {
            holder.getClass();
            EventBusWrapper.unregister(holder);
        }
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        if ((layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) && Intrinsics.areEqual(this.x, holder.itemView)) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
        }
        if (holder instanceof C19267410Jh) {
            EventBusWrapper.register(holder);
        }
    }

    public FavoritesVideoListAdapter(InterfaceC1477705jg onAwemeClickListener, C0BMY action) {
        Intrinsics.checkNotNullParameter(onAwemeClickListener, "onAwemeClickListener");
        Intrinsics.checkNotNullParameter(action, "action");
        this.B = onAwemeClickListener;
        this.C = action;
        this.D = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(333));
        this.I = "";
        this.N = true;
    }

    @Override // X.AbstractC1331840keZ
    public final RecyclerView.ViewHolder LLLLZLLIL(int i, ViewGroup viewGroup) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Context context = null;
        if (this.K) {
            if (viewGroup != null) {
                context = viewGroup.getContext();
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d32c9, viewGroup, false);
        } else {
            if (viewGroup != null) {
                context = viewGroup.getContext();
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d32ca, viewGroup, false);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        C19267410Jh c19267410Jh = new C19267410Jh(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.B, this.C);
        c19267410Jh.T1 = this.K;
        c19267410Jh.P0 = this.G;
        c19267410Jh.V0 = this.E;
        return c19267410Jh;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0289  */
    @Override // X.AbstractC1331840keZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLZLL(final int r18, androidx.recyclerview.widget.RecyclerView.ViewHolder r19) {
        /*
            Method dump skipped, instructions count: 669
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.favorites.ui.FavoritesVideoListAdapter.LLLLZLL(int, androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i);
            return;
        }
        Object obj = payloads.get(0);
        if ((obj instanceof Integer) && Intrinsics.areEqual(obj, (Object) 101) && getItemViewType(i) == 0) {
            C1DXP c1dxp = (C1DXP) holder;
            List<T> list = this.mItems;
            if (list != 0) {
                aweme = (Aweme) list.get(i - (LLLLZIL() ? 1 : 0));
            } else {
                aweme = null;
            }
            c1dxp.F2(aweme);
        }
    }
}
