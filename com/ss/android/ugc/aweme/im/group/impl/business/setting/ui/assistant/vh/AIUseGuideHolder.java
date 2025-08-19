package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.vh;

import X.C0FSC;
import X.C0FSH;
import X.C390980FEn;
import X.C394300FRh;
import X.C394310FRi;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class AIUseGuideHolder extends C0FSC<C390980FEn> {
    public static final C394310FRi b = C394300FRh.LIZ(R.layout.__res_0x7f0d187e, AFLambdaS360S0000000_8.get$arr$(207));
    public final TextView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIUseGuideHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3ik_res_0x7f0abfb1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.C0FSC
    public final void h2(C0FSH c0fsh) {
        C390980FEn data = (C390980FEn) c0fsh;
        Intrinsics.checkNotNullParameter(data, "data");
        ViewExtensionFunctionsKt.onDebounceClick(500L, this.a, new ALambdaS481S0200000_8(this, data, 80));
    }
}
