package com.ss.android.ugc.push.permission_dialog.optionalview;

import X.C08OE;
import Y.ACListenerS9S0101000_4;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.awemepushapi.PushGuideSelection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PushGuideAdapter extends RecyclerView.Adapter<C08OE> {
    public final List<PushGuideSelection> a;
    public int b;
    public Function1<? super Integer, Unit> c = AFLambdaS356S0000000_4.get$arr$(663);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<PushGuideSelection> list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final PushGuideSelection LLLLIL() {
        List<PushGuideSelection> list;
        int i = this.b;
        if (i <= -1 || (list = this.a) == null) {
            return null;
        }
        return list.get(i);
    }

    public PushGuideAdapter(List<PushGuideSelection> list) {
        this.a = list;
        this.b = -1;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                PushGuideSelection pushGuideSelection = list.get(i);
                if (pushGuideSelection.getSelected() == 1) {
                    if (this.b != -1) {
                        pushGuideSelection.setSelected(0);
                    }
                    this.b = i;
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2c4a, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C08OE(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2;
        PushGuideSelection pushGuideSelection;
        int i3;
        C08OE holder = (C08OE) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<PushGuideSelection> list = this.a;
        if (list != null && (pushGuideSelection = list.get(i)) != null) {
            holder.a.setText(pushGuideSelection.getTitle());
            ImageView imageView = holder.b;
            if (pushGuideSelection.getSelected() == 1) {
                i3 = R.drawable.__res_0x7f0851be;
            } else {
                i3 = R.drawable.__res_0x7f0851bd;
            }
            imageView.setImageResource(i3);
            if (pushGuideSelection.getSelected() == 1) {
                this.c.invoke(Integer.valueOf(i));
            }
        }
        View view = holder.c;
        if (i == 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        view.setVisibility(i2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS9S0101000_4(i, this, 10));
    }
}
