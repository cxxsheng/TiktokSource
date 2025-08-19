package com.ss.android.ugc.aweme.cmtmanager.adapter;

import X.C1046950dF4;
import Y.ACListenerS25S0300000_24;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class SelectAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public List<C1046950dF4> a = new ArrayList();
    public final Function2<? super Boolean, ? super Integer, Unit> b = new ALambdaS961S0100000_24(this, 6);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        SelectViewHolder selectViewHolder = (SelectViewHolder) holder;
        C1046950dF4 item = this.a.get(i);
        selectViewHolder.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(selectViewHolder.a, R.id.k0x);
        boolean z = item.LIZJ;
        Intrinsics.checkNotNull(textView);
        selectViewHolder.i2(textView, z);
        textView.setText(item.LIZ());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS25S0300000_24(selectViewHolder, item, textView, 5));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d049c, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        SelectViewHolder selectViewHolder = new SelectViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        selectViewHolder.c = this.b;
        return selectViewHolder;
    }
}
