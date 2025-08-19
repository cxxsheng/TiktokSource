package com.ss.android.ugc.aweme.notification.adapter.general;

import X.AnonymousClass0584;
import X.C1350505Ae;
import X.C15AJ;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C2227308hI;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeFoldStruct;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class GeneralNotificationFoldAdapter extends RecyclerView.Adapter<AnonymousClass0584> {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(157));
    public List<NoticeFoldStruct> b;
    public Function1<? super NoticeFoldStruct, Unit> c;
    public String d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<NoticeFoldStruct> list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        boolean z = C15AJ.LIZ;
        Context context = parent.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        return new AnonymousClass0584(C15AJ.LIZ((Activity) context, R.layout.__res_0x7f0d051d, new ALambdaS832S0100000_1(parent, 363)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        NoticeFoldStruct noticeFoldStruct;
        int i2;
        String str;
        AnonymousClass0584 holder = (AnonymousClass0584) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<NoticeFoldStruct> list = this.b;
        if (list != null && (noticeFoldStruct = list.get(i)) != null) {
            holder.getClass();
            holder.f = noticeFoldStruct;
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(noticeFoldStruct.LJ()));
            lightenImageRequestBuilderLoad.callerId("GeneralNotificationFoldAdaptericon");
            lightenImageRequestBuilderLoad.into(holder.c);
            lightenImageRequestBuilderLoad.display();
            holder.d.setText(noticeFoldStruct.getName());
            View view = holder.e;
            if (noticeFoldStruct.LIZLLL()) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            view.setVisibility(i2);
            C1350505Ae.LIZIZ(holder.b, noticeFoldStruct.getName());
            if (!((Set) this.a.getValue()).contains(Integer.valueOf(noticeFoldStruct.LIZJ()))) {
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("account_type", noticeFoldStruct.getName());
                c1849320y7D.LJIL(noticeFoldStruct.LIZJ(), "group_id");
                if (noticeFoldStruct.LIZLLL()) {
                    str = "yellow_dot";
                } else {
                    str = "";
                }
                c1849320y7D.LJJIFFI("notice_type", str);
                c1849320y7D.LJJIFFI("enter_from", this.d);
                c1849320y7D.LJJIFFI("status_version", IMInternalProxy.get().getB2CService().LJII());
                C1866710yZG.LJFF("fold_official_business_message_show", c1849320y7D.builder());
                ((Set) this.a.getValue()).add(Integer.valueOf(noticeFoldStruct.LIZJ()));
            }
        }
        holder.a = this.c;
    }
}
