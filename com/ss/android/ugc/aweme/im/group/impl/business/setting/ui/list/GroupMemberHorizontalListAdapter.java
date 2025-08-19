package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.list;

import X.C395800FXb;
import X.C395810FXc;
import X.C395820FXd;
import X.C395830FXe;
import X.C395840FXf;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class GroupMemberHorizontalListAdapter extends RecyclerView.Adapter<C395820FXd> {
    public final C395840FXf a;
    public final String b;
    public List<IMMember> c;
    public Function0<Unit> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        IMMember iMMember = this.c.get(i);
        if (iMMember instanceof IMAddMemberItem) {
            return 0;
        }
        if (iMMember instanceof IMRemoveMemberItem) {
            return 1;
        }
        return 2;
    }

    public GroupMemberHorizontalListAdapter(C395840FXf config, String str) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        this.b = str;
        this.c = new ArrayList();
        this.d = AFLambdaS304S0000000_8.get$arr$(216);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C395820FXd holder = (C395820FXd) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.h2(this.c.get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 0) {
            if (i != 1) {
                int i2 = C395830FXe.f;
                C395840FXf config = this.a;
                Function0<Unit> callback = this.d;
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(callback, "callback");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d190c, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C395830FXe(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, config, callback);
            }
            int i3 = C395810FXc.b;
            C395840FXf config2 = this.a;
            Function0<Unit> callback2 = this.d;
            Intrinsics.checkNotNullParameter(config2, "config");
            Intrinsics.checkNotNullParameter(callback2, "callback");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d190b, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            return new C395810FXc(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, config2, callback2);
        }
        int i4 = C395800FXb.b;
        C395840FXf config3 = this.a;
        String str = this.b;
        Function0<Unit> callback3 = this.d;
        Intrinsics.checkNotNullParameter(config3, "config");
        Intrinsics.checkNotNullParameter(callback3, "callback");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d190a, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
        return new C395800FXb(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, config3, str, callback3);
    }
}
