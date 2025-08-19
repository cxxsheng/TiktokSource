package com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.adapter;

import X.C1371205Id;
import X.C1371305Ie;
import X.C1371405If;
import X.C1371605Ih;
import X.C1371705Ii;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS7S0101000_2;
import Y.ATListenerS613S0100000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class KeyWordListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(142));

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((List) this.a.getValue()).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (((List) this.a.getValue()).get(i) instanceof C1371705Ii) {
            return 0;
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 0) {
            if (i != 1) {
                int i2 = C1371305Ie.c;
                return C1371405If.LIZ(parent);
            }
            int i3 = C1371305Ie.c;
            return C1371405If.LIZ(parent);
        }
        int i4 = C1371205Id.a;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a69, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1371205Id(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C1371305Ie) {
            C1371305Ie c1371305Ie = (C1371305Ie) holder;
            C1371605Ih keyWord = (C1371605Ih) ((List) this.a.getValue()).get(i);
            c1371305Ie.getClass();
            Intrinsics.checkNotNullParameter(keyWord, "keyWord");
            c1371305Ie.a.setText(keyWord.LIZ);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(c1371305Ie.b, new ATListenerS613S0100000_2(c1371305Ie, 15));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1371305Ie.b, new ACListenerS7S0101000_2(i, c1371305Ie, 63));
            return;
        }
        if (!(holder instanceof C1371205Id)) {
            return;
        }
        C1371205Id c1371205Id = (C1371205Id) holder;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1371205Id.itemView, new ACListenerS40S0100000_2(c1371205Id, 4562));
    }
}
