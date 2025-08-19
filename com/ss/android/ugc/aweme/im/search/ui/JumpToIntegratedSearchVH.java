package com.ss.android.ugc.aweme.im.search.ui;

import X.AbstractC1857320yK7;
import X.C1857310yK6;
import Y.ACListenerS48S0200000_36;
import Y.AObjectS173S0100000_36;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class JumpToIntegratedSearchVH extends RecyclerView.ViewHolder {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final C1857310yK6 d;
    public boolean e;
    public final ImSearchViewModel f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0yK6] */
    public JumpToIntegratedSearchVH(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(itemView, 794));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(itemView, 792));
        this.b = lazy;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(itemView, 793));
        this.d = new AbstractC1857320yK7() { // from class: X.0yK6
        };
        Context context = itemView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        ImSearchViewModel imSearchViewModel = (ImSearchViewModel) ViewModelProviders.of((FragmentActivity) context).get(ImSearchViewModel.class);
        this.f = imSearchViewModel;
        Object value = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((TextView) value).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f060f0d));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS48S0200000_36(itemView, this, 24));
        MutableLiveData<String> mutableLiveData = imSearchViewModel.b;
        Object context2 = itemView.getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        mutableLiveData.observe((LifecycleOwner) context2, new AObjectS173S0100000_36(this, 68));
    }
}
