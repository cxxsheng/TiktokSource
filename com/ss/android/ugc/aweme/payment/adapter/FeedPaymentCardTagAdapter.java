package com.ss.android.ugc.aweme.payment.adapter;

import X.C1352105Au;
import X.C1352205Av;
import Y.ACListenerS1S0201000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.payment.experiment.FeedPaymentCouponUIExp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public final class FeedPaymentCardTagAdapter extends RecyclerView.Adapter<C1352105Au> {
    public final List<C1352205Av> a;
    public final RecyclerView b;
    public final int c;
    public final Function2<Integer, Integer, Unit> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    /* loaded from: classes28.dex */
    public static final class FeedPaymentCardTagLayoutManager extends LinearLayoutManager {
        public boolean a;

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final boolean canScrollHorizontally() {
            if (this.a && super.canScrollHorizontally()) {
                return true;
            }
            return false;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FeedPaymentCardTagLayoutManager(Context context) {
            super(context, 0, false);
            Intrinsics.checkNotNullParameter(context, "context");
            this.a = true;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.a.get(i).LIZ;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        final C1352105Au holder = (C1352105Au) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1352205Av c1352205Av = this.a.get(i);
        holder.a.setText(c1352205Av.LIZIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.a, new ACListenerS1S0201000_2(i, this, c1352205Av, 37));
        TimonTransmit.android_view_View_post(this.b, new Runnable() { // from class: X.05At
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View viewFindViewByPosition;
                int iLIZJ = (C1621630sBy.LIZJ(171.0f) - this.a.c) - C1621630sBy.LIZJ(4.0f);
                int width = 0;
                for (int i2 = 0; i2 < i; i2++) {
                    RecyclerView.LayoutManager layoutManager = this.a.b.getLayoutManager();
                    if (layoutManager != null && (viewFindViewByPosition = layoutManager.findViewByPosition(i2)) != null) {
                        width += viewFindViewByPosition.getWidth();
                    }
                }
                float fLIZIZ = (iLIZJ - width) - C1621630sBy.LIZIZ(20.0f);
                if (fLIZIZ <= 0.0f) {
                    TextView textView = holder.a;
                    if (textView != null) {
                        textView.setVisibility(8);
                        return;
                    }
                    return;
                }
                TextView textView2 = holder.a;
                if (textView2 != null) {
                    textView2.measure(0, 0);
                }
                TextView textView3 = holder.a;
                if (textView3 != null) {
                    textView3.setMaxWidth((int) fLIZIZ);
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        int i2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 1) {
            if (((Boolean) FeedPaymentCouponUIExp.LIZ.getValue()).booleanValue()) {
                i2 = R.layout.__res_0x7f0d0986;
            } else {
                i2 = R.layout.__res_0x7f0d0985;
            }
        } else {
            i2 = R.layout.__res_0x7f0d0984;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i2, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1352105Au(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public FeedPaymentCardTagAdapter(int i, RecyclerView recyclerView, List mData, Function2 onClick) {
        Intrinsics.checkNotNullParameter(mData, "mData");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.a = mData;
        this.b = recyclerView;
        this.c = i;
        this.d = onClick;
    }
}
