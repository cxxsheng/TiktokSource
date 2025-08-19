package com.ss.android.ugc.aweme.miniapp.anchor.adapter;

import Y.ACListenerS9S0101000_4;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes45.dex */
public abstract class ElementAdapter<E, T extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<T> {
    public final List<E> a = new ArrayList();
    public OnItemClickListener<E> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<E> list = this.a;
        if (list == null) {
            return 0;
        }
        return ((ArrayList) list).size();
    }

    public final void setData(List<E> list) {
        ((ArrayList) this.a).clear();
        ((ArrayList) this.a).addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(T t2, int i) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(t2.itemView, new ACListenerS9S0101000_4(i, this, 12));
    }
}
