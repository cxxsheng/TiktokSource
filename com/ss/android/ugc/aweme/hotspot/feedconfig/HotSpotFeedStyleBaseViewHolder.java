package com.ss.android.ugc.aweme.hotspot.feedconfig;

import X.C1319970kLQ;
import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class HotSpotFeedStyleBaseViewHolder extends RecyclerView.ViewHolder {
    public HotSearchItem a;
    public String b;
    public final Lazy c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSpotFeedStyleBaseViewHolder(View itemView) {
        FragmentActivity fragmentActivity;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(itemView, 303));
        Context context = itemView.getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            C1319970kLQ.LIZ(fragmentActivity, fragmentActivity, new ALambdaS888S0100000_4(this, 256));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS18S0200000_4(this, itemView, 177));
    }
}
