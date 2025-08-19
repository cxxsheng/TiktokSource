package com.ss.android.ugc.aweme.cmtmanager.adapter;

import X.C1046950dF4;
import X.C1046960dF5;
import X.InterfaceC1046940dF3;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CmtManagerFilterItemAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final InterfaceC1046940dF3 a;
    public C1046960dF5 b;
    public final Function2<? super Boolean, ? super Integer, Unit> c = new ALambdaS961S0100000_24(this, 5);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<C1046950dF4> listLIZIZ;
        C1046960dF5 c1046960dF5 = this.b;
        if (c1046960dF5 != null && (listLIZIZ = c1046960dF5.LIZIZ()) != null) {
            return listLIZIZ.size();
        }
        return 0;
    }

    public CmtManagerFilterItemAdapter(InterfaceC1046940dF3 interfaceC1046940dF3) {
        this.a = interfaceC1046940dF3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d04ab, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        CmtManagerFilterItemViewHolder cmtManagerFilterItemViewHolder = new CmtManagerFilterItemViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a);
        cmtManagerFilterItemViewHolder.e = this.c;
        return cmtManagerFilterItemViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        List<C1046950dF4> listLIZIZ;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof CmtManagerFilterItemViewHolder) {
            CmtManagerFilterItemViewHolder cmtManagerFilterItemViewHolder = (CmtManagerFilterItemViewHolder) holder;
            C1046960dF5 c1046960dF5 = this.b;
            C1046950dF4 c1046950dF4 = null;
            if (c1046960dF5 != null && (listLIZIZ = c1046960dF5.LIZIZ()) != null) {
                c1046950dF4 = listLIZIZ.get(i);
            }
            C1046960dF5 c1046960dF52 = this.b;
            cmtManagerFilterItemViewHolder.getClass();
            if (c1046950dF4 != null) {
                if (c1046960dF52 != null && c1046960dF52.LIZ() != null && c1046960dF52.LIZJ() != null) {
                    String strLIZ = c1046960dF52.LIZ();
                    String str = "";
                    if (strLIZ == null) {
                        strLIZ = "";
                    }
                    c1046950dF4.LJ = strLIZ;
                    String strLIZJ = c1046960dF52.LIZJ();
                    if (strLIZJ != null) {
                        str = strLIZJ;
                    }
                    c1046950dF4.LJFF = str;
                }
                DuxTextView duxTextView = cmtManagerFilterItemViewHolder.b;
                if (duxTextView != null) {
                    CmtManagerFilterItemViewHolder.h2(duxTextView, Boolean.valueOf(c1046950dF4.LIZJ));
                    duxTextView.setText(c1046950dF4.LIZ());
                }
                cmtManagerFilterItemViewHolder.d = c1046950dF4;
                ViewGroup viewGroup = cmtManagerFilterItemViewHolder.c;
                if (viewGroup != null) {
                    viewGroup.setBackground(ContextCompat.getDrawable(cmtManagerFilterItemViewHolder.itemView.getContext(), R.drawable.__res_0x7f08082a));
                }
            }
        }
    }
}
