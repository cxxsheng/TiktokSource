package com.ss.android.ugc.aweme.tools.beauty.adapter;

import X.C1369810ldo;
import X.C1369850lds;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.beauty.api.config.BeautyListViewConfig;
import com.ss.android.ugc.aweme.tools.beauty.views.SwitchButton;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class BeautyListSwitchHolder extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int j = 0;
    public final C1369810ldo a;
    public final BeautyListViewConfig b;
    public final SwitchButton c;
    public final Lazy d;
    public final View e;
    public Function2<? super String, ? super Boolean, Unit> f;
    public C1369850lds g;
    public final Lazy h;
    public final Lazy i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BeautyListSwitchHolder(View itemView, C1369810ldo adapter, BeautyListViewConfig config) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = adapter;
        this.b = config;
        this.c = (SwitchButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wt__res_0x7f0a954b);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS554S0200000_29(itemView, this, 74));
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ivc);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS554S0200000_29(this, itemView, 73));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS554S0200000_29(this, itemView, 72));
    }
}
