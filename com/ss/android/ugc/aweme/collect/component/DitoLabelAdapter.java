package com.ss.android.ugc.aweme.collect.component;

import X.C288780BDl;
import Y.ACListenerS4S0400000_6;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class DitoLabelAdapter extends RecyclerView.Adapter<C288780BDl> {
    public final List<DitoLabelGroup> a = new ArrayList();
    public Function1<? super DitoLabel, Boolean> b = AFLambdaS358S0000000_6.get$arr$(269);
    public Function1<? super DitoLabel, Unit> c = AFLambdaS358S0000000_6.get$arr$(270);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int size;
        Iterator<DitoLabelGroup> it = this.a.iterator();
        int i = 0;
        while (it.hasNext()) {
            List<DitoLabel> items = it.next().getItems();
            if (items != null) {
                size = items.size();
            } else {
                size = 0;
            }
            i += size;
        }
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2923, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C288780BDl(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int size;
        DitoLabel ditoLabel;
        C288780BDl holder = (C288780BDl) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            DitoLabelGroup ditoLabelGroup = (DitoLabelGroup) it.next();
            List<DitoLabel> items = ditoLabelGroup.getItems();
            if (items != null) {
                size = items.size();
            } else {
                size = 0;
            }
            if (size > i) {
                Function1<? super DitoLabel, Unit> function1 = this.c;
                List<DitoLabel> items2 = ditoLabelGroup.getItems();
                DitoLabel ditoLabel2 = null;
                if (items2 != null) {
                    ditoLabel = items2.get(i);
                } else {
                    ditoLabel = null;
                }
                function1.invoke(ditoLabel);
                List<DitoLabel> items3 = ditoLabelGroup.getItems();
                if (items3 != null) {
                    ditoLabel2 = items3.get(i);
                }
                Function1<? super DitoLabel, Boolean> onLabelClickListener = this.b;
                holder.getClass();
                Intrinsics.checkNotNullParameter(onLabelClickListener, "onLabelClickListener");
                if (ditoLabel2 != null) {
                    if (ditoLabel2.getImageUrl() == null) {
                        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.tz5)).setVisibility(8);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.tz6).setVisibility(0);
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.tz6)).setText(ditoLabel2.getText());
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.tz6).setVisibility(8);
                        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.tz5)).setVisibility(0);
                        FrescoHelper.LJIIJJI(ditoLabel2.getImageUrl(), (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.tz5));
                    }
                    holder.h2(ditoLabelGroup, ditoLabel2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS4S0400000_6(onLabelClickListener, ditoLabel2, holder, ditoLabelGroup, 11));
                    return;
                }
                return;
            }
            i -= size;
        }
    }
}
