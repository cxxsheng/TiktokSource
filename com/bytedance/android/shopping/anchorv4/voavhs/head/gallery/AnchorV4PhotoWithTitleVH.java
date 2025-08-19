package com.bytedance.android.shopping.anchorv4.voavhs.head.gallery;

import X.C332840CuV;
import X.C333150Cv0;
import X.C333600Cvj;
import X.C357840Dtj;
import X.InterfaceC333500CvZ;
import X.InterfaceC333590Cvi;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4PhotoWithTitleVH extends C333600Cvj implements InterfaceC333500CvZ {
    public static final int k;
    public static final int l;
    public final View h;
    public final TextView i;
    public final Lazy j;

    @Override // X.C333600Cvj
    public final int h2() {
        return 2;
    }

    @Override // X.InterfaceC333500CvZ
    public final C332840CuV e2() {
        return (C332840CuV) this.j.getValue();
    }

    static {
        int iLIZ = C357840Dtj.LIZ(20);
        k = iLIZ;
        l = C357840Dtj.LIZ(15) + iLIZ;
    }

    @Override // X.InterfaceC333500CvZ
    public final void LLIIIJ() {
        this.h.setAlpha(1.0f);
        CharSequence text = this.i.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        if (text.length() > 0) {
            this.h.setVisibility(0);
        } else {
            this.h.setVisibility(8);
        }
    }

    public final void j2(String str) {
        if (str != null && str.length() != 0) {
            this.i.setText(str);
            this.h.setVisibility(0);
        } else {
            this.h.setVisibility(8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorV4PhotoWithTitleVH(View itemView, InterfaceC333590Cvi interfaceC333590Cvi) {
        FrameLayout.LayoutParams layoutParams;
        super(itemView, interfaceC333590Cvi);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ta6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ta5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.i = textView;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 447));
        if (C333150Cv0.LIZ()) {
            ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.gravity = 49;
                layoutParams.bottomMargin = 0;
                layoutParams.height = -2;
            }
            textView.setTextColor(-855638017);
            textView.setTextSize(1, 13.0f);
            textView.setVisibility(4);
            this.a.addBoundsChangeListener(new ALambdaS944S0100000_7(this, 94));
        }
    }
}
