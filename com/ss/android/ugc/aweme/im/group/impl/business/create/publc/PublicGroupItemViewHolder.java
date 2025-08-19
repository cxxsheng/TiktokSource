package com.ss.android.ugc.aweme.im.group.impl.business.create.publc;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class PublicGroupItemViewHolder extends RecyclerView.ViewHolder {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublicGroupItemViewHolder(ViewGroup parent) {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d174c, parent, false));
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 497));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 499));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 498));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 496));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, LivePhotoEditExperiments.DEFAULT));
    }
}
