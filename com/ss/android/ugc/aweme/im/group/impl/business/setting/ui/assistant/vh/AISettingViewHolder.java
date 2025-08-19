package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.vh;

import X.C0FSC;
import X.C0FSH;
import X.C390970FEm;
import X.C394300FRh;
import X.C394310FRi;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class AISettingViewHolder extends C0FSC<C390970FEm> {
    public static final C394310FRi d = C394300FRh.LIZ(R.layout.__res_0x7f0d187d, AFLambdaS360S0000000_8.get$arr$(206));
    public final TextView a;
    public final TextView b;
    public final SwitchCompat c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AISettingViewHolder(View item) {
        super(item);
        Intrinsics.checkNotNullParameter(item, "item");
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(item, R.id.tv_title);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(item, R.id.tv_tips);
        this.c = (SwitchCompat) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(item, R.id.zpa);
    }

    @Override // X.C0FSC
    public final void h2(C0FSH c0fsh) {
        C390970FEm data = (C390970FEm) c0fsh;
        Intrinsics.checkNotNullParameter(data, "data");
        this.a.setText(data.LIZ);
        this.a.setVisibility(0);
        this.c.setChecked(data.LIZJ);
        SwitchCompat switchCompat = this.c;
        Intrinsics.checkNotNullExpressionValue(switchCompat, "switch");
        ViewExtensionFunctionsKt.onDebounceClick(500L, switchCompat, new ALambdaS892S0100000_8(this, 220));
        if (!data.LIZJ) {
            this.b.setText(data.LIZIZ);
            this.b.setVisibility(0);
        } else {
            this.b.setVisibility(8);
        }
    }
}
