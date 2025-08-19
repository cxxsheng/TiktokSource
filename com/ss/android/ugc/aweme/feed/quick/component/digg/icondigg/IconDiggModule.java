package com.ss.android.ugc.aweme.feed.quick.component.digg.icondigg;

import X.C14C1;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class IconDiggModule extends QUIModule {
    public final C14C1 a;
    public final Lazy b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "IconDiggModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return (QPresenter) this.b.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IconDiggModule(C14C1 config) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, NitaOptAB.OPEN_ALL));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        int iIntValue;
        Intrinsics.checkNotNullParameter(context, "context");
        C14C1 c14c1 = this.a;
        Integer num = c14c1.LJIIJ;
        if (num != null) {
            iIntValue = num.intValue();
        } else if (c14c1.LIZIZ == IconDiggOrientation.HORIZONTAL) {
            iIntValue = R.layout.__res_0x7f0d0840;
        } else {
            iIntValue = R.layout.__res_0x7f0d0841;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), iIntValue, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
