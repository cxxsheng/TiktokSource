package com.ss.android.ugc.aweme.profile.quick;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.platform.collect.base.defaults.BaseIconCollectView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class FeedBottomCollectView extends BaseIconCollectView {
    public final View LJ;
    public final Function1<Function0<Unit>, Unit> LJFF;
    public String LJI;

    @Override // com.ss.android.ugc.aweme.platform.collect.base.defaults.BaseCollectView
    public final TextView textView() {
        return null;
    }

    @Override // X.InterfaceC1340780ksz
    public final View rootView() {
        return this.LJ;
    }

    @Override // X.InterfaceC1340780ksz
    public final Context context() {
        Context context = this.LJ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    @Override // com.ss.android.ugc.aweme.platform.collect.base.defaults.BaseIconCollectView
    public final ImageView LIZ() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJ, R.id.nkg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FeedBottomCollectView(View rootView, Function1<? super Function0<Unit>, Unit> function1) {
        super(R.drawable.__res_0x7f082f15, R.drawable.__res_0x7f082f15, AFLambdaS396S0000000_38.get$arr$(426), function1);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LJ = rootView;
        this.LJFF = function1;
        this.LJI = "";
    }
}
