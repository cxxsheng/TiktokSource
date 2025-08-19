package com.ss.android.ugc.aweme.forward.editdialog.quick;

import X.C1656140t5d;
import X.C2238531Cci;
import X.C763260Tq5;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class QuickShareConfirmPresenter extends C2238531Cci {
    @Override // X.C2238531Cci
    public final void initView(View rootView) {
        C763260Tq5 c763260Tq5;
        Integer num;
        C763260Tq5 c763260Tq52;
        Integer num2;
        String str;
        C763260Tq5 c763260Tq53;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ewf);
        if (textView != null) {
            C1656140t5d c1656140t5d = this.c;
            if (c1656140t5d == null || (c763260Tq53 = c1656140t5d.b) == null || (str = c763260Tq53.LJFF) == null) {
                str = "转发";
            }
            textView.setText(str);
        }
        C1656140t5d c1656140t5d2 = this.c;
        if (c1656140t5d2 != null && (c763260Tq52 = c1656140t5d2.b) != null && (num2 = c763260Tq52.LJIIIZ) != null) {
            ((AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ewb)).setImageResource(num2.intValue());
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ewd);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            C1656140t5d c1656140t5d3 = this.c;
            if (c1656140t5d3 != null && (c763260Tq5 = c1656140t5d3.b) != null && (num = c763260Tq5.LJIIIIZZ) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(ContextCompat.getDrawable(rootView.getContext(), num.intValue()));
            }
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS932S0100000_48(this, 139));
        }
    }
}
