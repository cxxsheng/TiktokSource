package com.ss.android.ugc.aweme.im.sdk.chatprofile.ui;

import X.C395790FXa;
import Y.ACListenerS45S0100000_8;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class SpecificMsgViewHolder extends RecyclerView.ViewHolder {
    public final C395790FXa a;
    public final Lazy b;
    public final Lazy c;
    public Message d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpecificMsgViewHolder(View itemView, C395790FXa config) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS533S0200000_8(itemView, this, 36));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(itemView, 294));
        ViewGroup.LayoutParams layoutParams = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cover).getLayoutParams();
        layoutParams.width = config.LIZJ;
        layoutParams.height = config.LIZLLL;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cover), layoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS45S0100000_8(this, 50));
    }
}
