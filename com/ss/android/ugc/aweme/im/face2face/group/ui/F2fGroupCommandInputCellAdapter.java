package com.ss.android.ugc.aweme.im.face2face.group.ui;

import X.C1239704mO;
import X.C13442057t;
import X.C13443057u;
import X.C1353705Bk;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class F2fGroupCommandInputCellAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final C1353705Bk a;
    public final List<C13443057u> b;
    public int c;
    public Integer d;
    public Integer e;
    public int f;
    public Function0<Unit> g;
    public Function1<? super String, Unit> h;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        C13443057u c13443057u = (C13443057u) CollectionsKt___CollectionsKt.getOrNull(this.b, i);
        if (c13443057u != null) {
            return c13443057u.LIZ;
        }
        return 0;
    }

    public F2fGroupCommandInputCellAdapter(C1353705Bk inputCommandData) {
        Intrinsics.checkNotNullParameter(inputCommandData, "inputCommandData");
        this.a = inputCommandData;
        this.b = new ArrayList();
        this.c = 40;
        this.f = 80;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        C13442057t c13442057t;
        boolean z;
        float f;
        C1239704mO c1239704mO;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C13443057u c13443057u = (C13443057u) CollectionsKt___CollectionsKt.getOrNull(this.b, i);
        if (c13443057u == null) {
            return;
        }
        View view = holder.itemView;
        if ((view instanceof C1239704mO) && (c1239704mO = (C1239704mO) view) != null) {
            c1239704mO.setPassword(c13443057u.LIZIZ);
        }
        View view2 = holder.itemView;
        if ((view2 instanceof C13442057t) && (c13442057t = (C13442057t) view2) != null) {
            if (((ArrayList) this.a.LIZ).size() > 0) {
                z = true;
            } else {
                z = false;
            }
            View root = c13442057t.getRoot();
            if (root != null) {
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                root.setAlpha(f);
            }
            c13442057t.setEnabled(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.04mO, android.view.View] */
    /* JADX WARN: Type inference failed for: r4v3, types: [android.view.View] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        final C13442057t view;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        int i2 = this.f;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(i2, i2);
        if (i != 1) {
            if (i != 2) {
                view = new View(context);
            } else {
                Intrinsics.checkNotNull(context);
                ?? c1239704mO = new C1239704mO(context);
                TextView tvNumber = c1239704mO.getTvNumber();
                if (tvNumber != null) {
                    tvNumber.setTextSize(0, this.c);
                }
                Integer num = this.d;
                if (num != null) {
                    int iIntValue = num.intValue();
                    TextView tvNumber2 = c1239704mO.getTvNumber();
                    if (tvNumber2 != null) {
                        tvNumber2.setTextColor(iIntValue);
                    }
                }
                Integer num2 = this.e;
                if (num2 != null) {
                    c1239704mO.setBackgroundResource(num2.intValue());
                }
                c1239704mO.setOnCellClick(new ALambdaS886S0100000_2(this, 247));
                view = c1239704mO;
            }
        } else {
            Intrinsics.checkNotNull(context);
            C13442057t c13442057t = new C13442057t(context);
            TextView tvNumber3 = c13442057t.getTvNumber();
            if (tvNumber3 != null) {
                tvNumber3.setTextSize(0, this.c * 0.4f);
            }
            Integer num3 = this.d;
            if (num3 != null) {
                int iIntValue2 = num3.intValue();
                TextView tvNumber4 = c13442057t.getTvNumber();
                if (tvNumber4 != null) {
                    tvNumber4.setTextColor(iIntValue2);
                }
            }
            Integer num4 = this.e;
            if (num4 != null) {
                c13442057t.setBackgroundResource(num4.intValue());
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c13442057t, new ACListenerS40S0100000_2(this, 2553));
            view = c13442057t;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        return new RecyclerView.ViewHolder(view) { // from class: X.057v
        };
    }
}
