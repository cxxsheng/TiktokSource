package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.related;

import X.C032U;
import X.C13450058b;
import X.C1679790thm;
import X.C19UQ;
import X.InterfaceC21590319Us;
import Y.ACListenerS4S1400000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS131S0201000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class ChapterListAdapter extends RecyclerView.Adapter<C13450058b> {
    public final Context a;
    public final List<C19UQ> b;
    public final InterfaceC21590319Us c;
    public final int d;
    public final Function1<Integer, Unit> e;
    public int f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<C19UQ> list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final int LLLLL() {
        List<C19UQ> list = this.b;
        if (list != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C19UQ c19uq = (C19UQ) obj;
                if (c19uq.LIZIZ(hashCode())) {
                    c19uq.LIZJ(hashCode(), false);
                    return i;
                }
                i = i2;
            }
            return -1;
        }
        return -1;
    }

    public final void LLLLLIL(int i) {
        List<C19UQ> list;
        C19UQ c19uq;
        List<C19UQ> list2 = this.b;
        if ((list2 != null && (i < 0 || i >= list2.size())) || (list = this.b) == null || (c19uq = list.get(i)) == null || c19uq.LIZIZ(hashCode())) {
            return;
        }
        int iLLLLL = LLLLL();
        c19uq.LIZJ(hashCode(), true);
        if (iLLLLL != -1) {
            notifyItemChanged(iLLLLL, 1);
        }
        notifyItemChanged(i, 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d0803, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C13450058b(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public final void LLLLIL(int i, C19UQ c19uq) {
        LLLLLIL(i);
        int i2 = this.d;
        if (i2 == 0) {
            return;
        }
        InterfaceC21590319Us interfaceC21590319Us = this.c;
        if (interfaceC21590319Us != null) {
            interfaceC21590319Us.seek(((c19uq.LJFF + 1000.0f) / i2) * 100);
        }
        this.e.invoke(Integer.valueOf(i));
        if (this.f == 1) {
            C032U.LIZ = true;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLJI, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(C13450058b holder, int i) {
        C19UQ c19uq;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<C19UQ> list = this.b;
        if (list != null && (c19uq = list.get(i)) != null) {
            if (c19uq.LIZIZ(hashCode())) {
                holder.h2(this.a, c19uq.LJ);
            } else {
                holder.i2(i + 1, this.a, c19uq.LJ);
            }
            Context context = this.a;
            String str = c19uq.LJ;
            ALambdaS131S0201000_44 aLambdaS131S0201000_44 = new ALambdaS131S0201000_44(this, i, c19uq, 4);
            holder.getClass();
            View itemView = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS4S1400000_2(itemView, holder, context, aLambdaS131S0201000_44, str, 3));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        C19UQ c19uq;
        C13450058b holder = (C13450058b) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i);
            return;
        }
        List<C19UQ> list = this.b;
        if (list == null || (c19uq = list.get(i)) == null) {
            return;
        }
        if (Intrinsics.areEqual(payloads.get(0), (Object) 0)) {
            holder.h2(this.a, c19uq.LJ);
        } else {
            holder.i2(i + 1, this.a, c19uq.LJ);
        }
        Context context = this.a;
        String str = c19uq.LJ;
        ALambdaS131S0201000_44 aLambdaS131S0201000_44 = new ALambdaS131S0201000_44(this, i, c19uq, 3);
        holder.getClass();
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS4S1400000_2(itemView, holder, context, aLambdaS131S0201000_44, str, 3));
    }

    public ChapterListAdapter(Context context, List list, C1679790thm c1679790thm, int i, Function1 clickCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clickCallback, "clickCallback");
        this.a = context;
        this.b = list;
        this.c = c1679790thm;
        this.d = i;
        this.e = clickCallback;
    }
}
