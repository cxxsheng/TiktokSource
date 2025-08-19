package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.presenter;

import X.C1169304b2;
import X.C2325231FtG;
import X.C374220Ef3;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.list.widget.ECSmartImageView;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes17.dex */
public final class CartPresenter {
    public boolean LIZ;
    public ShoppingGuideViewModel LIZIZ;
    public ECSmartImageView LIZJ;
    public TextView LIZLLL;
    public boolean LJ;

    public final void LIZ(View rootView, ShoppingGuideViewModel vm, LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZIZ = vm;
        this.LIZJ = (ECSmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.x_v_res_0x7f0a9e47);
        this.LIZLLL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._1uw_res_0x7f0ab50b);
        C374220Ef3.LIZJ(vm, owner, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.commerce.sdk.aiassistant.presenter.CartPresenter$bind$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C2325231FtG) obj).LJIIIZ;
            }
        }, new CartPresenter$bind$2(this, rootView, null));
        vm.h.observe(owner, new C1169304b2(new ALambdaS907S0100000_23(this, 306)));
    }
}
