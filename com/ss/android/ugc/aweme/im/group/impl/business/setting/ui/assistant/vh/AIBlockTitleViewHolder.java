package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.vh;

import X.C0FSC;
import X.C0FSH;
import X.C390960FEl;
import X.C394300FRh;
import X.C394310FRi;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class AIBlockTitleViewHolder extends C0FSC<C390960FEl> {
    public static final C394310FRi b = C394300FRh.LIZ(R.layout.__res_0x7f0d187a, AFLambdaS360S0000000_8.get$arr$(202));
    public final TextView a;

    @Override // X.C0FSC
    public final void h2(C0FSH c0fsh) {
        C390960FEl data = (C390960FEl) c0fsh;
        Intrinsics.checkNotNullParameter(data, "data");
        this.a.setText(data.LIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIBlockTitleViewHolder(View item) {
        super(item);
        Intrinsics.checkNotNullParameter(item, "item");
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(item, R.id.tv_title);
    }
}
