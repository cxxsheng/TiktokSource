package com.ss.android.ugc.aweme.o.comment.iconstyle;

import X.C1761010vom;
import X.C20289514Kk;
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
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class IconCommentUIModule extends QUIModule {
    public final C20289514Kk a;
    public final Lazy b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "IconCommentUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return (QAsyncPresenter) this.b.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IconCommentUIModule(C20289514Kk config) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 204));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        int iIntValue;
        Intrinsics.checkNotNullParameter(context, "context");
        C20289514Kk c20289514Kk = this.a;
        Integer num = c20289514Kk.LJII;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            int i = C1761010vom.LIZ[c20289514Kk.LIZ.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    iIntValue = R.layout.__res_0x7f0d0821;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                iIntValue = R.layout.__res_0x7f0d0822;
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), iIntValue, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
