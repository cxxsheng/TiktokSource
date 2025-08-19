package com.ss.android.ugc.aweme.listen.v2.module.root;

import X.C853520XTn;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemePlayerUIShootOptExperiment;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemePlayerUISimplityOptExperiment;
import com.ss.android.ugc.aweme.listen.utils.ListenAwemeCommonExtKt;
import com.ss.android.ugc.aweme.listen.v2.widget.LACoverContainer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class LABaseRootModule extends QUIModule {
    public final RootType a;

    public RootType LJIIZILJ() {
        return this.a;
    }

    public LABaseRootModule() {
        super(-1, null);
        this.a = RootType.COMMON;
    }

    public void LJIJ(View view) {
        if (view != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3_1_res_0x7f0ac430);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            C853520XTn.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n3__res_0x7f0a5e39);
            viewStub.setLayoutResource(R.layout.__res_0x7f0d21c3);
            viewStub.inflate();
            ViewStub viewStub2 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n4s);
            viewStub2.setLayoutResource(R.layout.__res_0x7f0d21c4);
            viewStub2.inflate();
            ListenAwemeCommonExtKt.LIZ(view);
            LACoverContainer lACoverContainer = (LACoverContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n3__res_0x7f0a5e39);
            if (lACoverContainer != null) {
                lACoverContainer.setExpectedContentRatio(Float.valueOf(0.75f));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        if (((Boolean) ListenAwemePlayerUISimplityOptExperiment.LIZJ.getValue()).booleanValue()) {
            i = R.layout.__res_0x7f0d21c7;
        } else if (ListenAwemePlayerUISimplityOptExperiment.LIZIZ()) {
            i = R.layout.__res_0x7f0d21c8;
        } else if (ListenAwemePlayerUIShootOptExperiment.LIZ()) {
            i = R.layout.__res_0x7f0d21c6;
        } else {
            i = R.layout.__res_0x7f0d21c5;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, viewGroup, false);
        LJIJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
