package com.ss.android.ugc.aweme.forward.editdialog.quick;

import X.C1170904bI;
import X.C19452010wl;
import X.C2238421CcX;
import X.C2238431CcY;
import X.C2238531Cci;
import X.InterfaceC1383690m0C;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.forward.editdialog.quick.common.ContentState;
import com.ss.android.ugc.aweme.interaction.api.service.LargeFontRule;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class QuickShareSwitchPresenter extends C2238531Cci {
    public LinearLayout g;
    public ImageView h;
    public ImageView i;

    @Override // X.C2238531Cci
    public final void observeVM(Fragment fragment) {
        MutableLiveData<ContentState> mutableLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C2238431CcY c2238431CcY = this.f;
        if (c2238431CcY != null && (mutableLiveData = c2238431CcY.e) != null) {
            mutableLiveData.observe(fragment, new C1170904bI(new ALambdaS932S0100000_48(this, 152)));
        }
    }

    @Override // X.C2238531Cci
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.g = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.b8v);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.mn1);
        this.h = imageView;
        if (imageView != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, imageView, new ALambdaS932S0100000_48(this, 150));
        }
        if (C2238421CcX.LIZ(this.c)) {
            ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.mny);
            this.i = imageView2;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            ImageView imageView3 = this.i;
            if (imageView3 != null) {
                ViewExtensionFunctionsKt.onDebounceClick(500L, imageView3, new ALambdaS932S0100000_48(this, 151));
            }
        }
        C19452010wl c19452010wl = C19452010wl.LIZIZ;
        InterfaceC1383690m0C interfaceC1383690m0CLIZIZ = c19452010wl.LIZIZ();
        ImageView imageView4 = this.h;
        LargeFontRule largeFontRule = LargeFontRule.MAX_115;
        interfaceC1383690m0CLIZIZ.LIZLLL(imageView4, 42, 42, largeFontRule);
        c19452010wl.LIZIZ().LIZLLL(this.i, 42, 42, largeFontRule);
    }
}
