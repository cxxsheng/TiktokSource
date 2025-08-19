package com.bytedance.creativex.mediaimport.view.internal.bindhandler;

import X.C1FV6;
import X.InterfaceC547080LQx;
import X.InterfaceC568000M9j;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public abstract class ViewHolderDurationHandler<DATA, STATE> implements C1FV6<DATA, STATE>, InterfaceC547080LQx<DATA> {
    public final View a;
    public final Lazy b;

    public ViewHolderDurationHandler(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = itemView;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50((ViewHolderDurationHandler) this, 77));
    }

    public TextView LIZLLL(View content) {
        Intrinsics.checkNotNullParameter(content, "content");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.ge8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1FV6
    public final void LIZ(int i, InterfaceC568000M9j interfaceC568000M9j, Object obj) {
        if (nz0(interfaceC568000M9j)) {
            ((View) this.b.getValue()).setVisibility(0);
            ((TextView) this.b.getValue()).setText(R91(interfaceC568000M9j));
        } else {
            ((View) this.b.getValue()).setVisibility(8);
        }
    }
}
