package com.ss.android.ugc.aweme.o.share.iconstyle;

import X.C1345850l1A;
import X.C1345860l1B;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class IconShareUIModule extends QUIModule {
    public final C1345850l1A a;
    public final Lazy b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "IconShareUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return (QAsyncPresenter) this.b.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IconShareUIModule(C1345850l1A config) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 479));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        int iIntValue;
        Intrinsics.checkNotNullParameter(context, "context");
        C1345850l1A c1345850l1A = this.a;
        Integer num = c1345850l1A.LJI;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            int i = C1345860l1B.LIZ[c1345850l1A.LIZ.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    iIntValue = R.layout.__res_0x7f0d09c1;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                iIntValue = R.layout.__res_0x7f0d09c2;
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), iIntValue, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
