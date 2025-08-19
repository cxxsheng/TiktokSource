package com.ss.android.ugc.aweme.listen.v2.module.sub;

import X.C0YTH;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemeLargeFontExperiment;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemePlayerUIShootOptExperiment;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemePlayerUISimplityOptExperiment;
import com.ss.android.ugc.aweme.listen.utils.ListenAwemeCommonExtKt;
import com.ss.android.ugc.aweme.listen.v2.module.root.RootType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes22.dex */
public class LASpeedModule extends QUIModule {
    public final Fragment a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LASpeedModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new C0YTH(this.a));
        return qGroupPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LASpeedModule(Fragment fragment, RootType rootType) {
        super(R.id.n5l);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootType, "rootType");
        this.a = fragment;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        if (ListenAwemePlayerUISimplityOptExperiment.LIZ()) {
            i = R.layout.__res_0x7f0d21d7;
        } else if (ListenAwemePlayerUIShootOptExperiment.LIZ()) {
            i = R.layout.__res_0x7f0d21d8;
        } else {
            i = R.layout.__res_0x7f0d21d6;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, viewGroup, false);
        float f = ListenAwemeCommonExtKt.LIZ;
        if (ListenAwemeLargeFontExperiment.LIZ() && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            if (ListenAwemePlayerUISimplityOptExperiment.LIZ()) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.n5n);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ListenAwemeCommonExtKt.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, Float.valueOf(RangesKt___RangesKt.coerceAtMost(ListenAwemeCommonExtKt.LIZJ(), ListenAwemeCommonExtKt.LIZ)), null, null);
                }
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.n5p);
                if (textView != null) {
                    ListenAwemeCommonExtKt.LJI(textView, Float.valueOf(RangesKt___RangesKt.coerceAtMost(ListenAwemeCommonExtKt.LIZJ(), ListenAwemeCommonExtKt.LIZ)), null);
                }
            } else {
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.n5o);
                if (textView2 != null) {
                    ListenAwemeCommonExtKt.LJI(textView2, Float.valueOf(RangesKt___RangesKt.coerceAtMost(ListenAwemeCommonExtKt.LIZJ(), ListenAwemeCommonExtKt.LIZ)), null);
                }
            }
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
