package com.ss.android.ugc.aweme.invite.multiselect;

import X.C20603415cz;
import X.C20605015dF;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.invite.model.InvitePanelConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public abstract class BaseViewHolder extends RecyclerView.ViewHolder {
    public InvitePanelConfig a;
    public Fragment b;
    public final Lazy c;

    public abstract void h2(C20605015dF c20605015dF);

    public abstract void j2();

    public final C20603415cz i2() {
        return (C20603415cz) this.c.getValue();
    }

    public final void init() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.itemView, new ViewGroup.LayoutParams(-1, -2));
        j2();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 397));
    }
}
