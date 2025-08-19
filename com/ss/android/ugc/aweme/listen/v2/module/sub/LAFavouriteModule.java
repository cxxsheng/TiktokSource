package com.ss.android.ugc.aweme.listen.v2.module.sub;

import X.C1348560l5X;
import X.C14KV;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemeLargeFontExperiment;
import com.ss.android.ugc.aweme.listen.utils.ListenAwemeCommonExtKt;
import com.ss.android.ugc.aweme.listen.v2.module.root.RootType;
import com.ss.android.ugc.aweme.listen.v2.presenter.action.ListenAwemeFavouritePresenter;
import com.ss.android.ugc.aweme.listen.v2.presenter.compilation.LACompilationFavouritePresenter;
import com.ss.android.ugc.aweme.listen.v2.presenter.musiccard.LAMusicCardFavouritePresenter;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes22.dex */
public class LAFavouriteModule extends QUIModule {
    public final Fragment a;
    public final RootType b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LAFavouriteModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        int i = C1348560l5X.LIZ[this.b.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    qGroupPresenter.add(R.id.n4k, new LAMusicCardFavouritePresenter(this.a));
                    return qGroupPresenter;
                }
                throw new NoWhenBranchMatchedException();
            }
            qGroupPresenter.add(R.id.n4k, new LACompilationFavouritePresenter(this.a));
            return qGroupPresenter;
        }
        qGroupPresenter.add(R.id.n4k, new ListenAwemeFavouritePresenter(this.a));
        return qGroupPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LAFavouriteModule(Fragment fragment, RootType rootType) {
        super(R.id.n4j);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootType, "rootType");
        this.a = fragment;
        this.b = rootType;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(context, "context");
        if (C14KV.LIZLLL()) {
            i = R.layout.__res_0x7f0d21ba;
        } else {
            i = R.layout.__res_0x7f0d21b9;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, viewGroup, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.n4l)) != null) {
            ViewCompat.setAccessibilityDelegate(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new AccessibilityDelegateCompat() { // from class: X.0m1Q
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setClassName("com.bytedance.ies.dmt.ui.widget.DmtTextView");
                }
            });
        }
        float f = ListenAwemeCommonExtKt.LIZ;
        if (ListenAwemeLargeFontExperiment.LIZ() && !C14KV.LIZLLL() && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.n4k);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                ListenAwemeCommonExtKt.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, Float.valueOf(RangesKt___RangesKt.coerceAtMost(ListenAwemeCommonExtKt.LIZJ(), ListenAwemeCommonExtKt.LIZ)), null, null);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.n4l);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                ListenAwemeCommonExtKt.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, Float.valueOf(RangesKt___RangesKt.coerceAtMost(ListenAwemeCommonExtKt.LIZJ(), ListenAwemeCommonExtKt.LIZ)), null, null);
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.n4q);
            if (textView != null) {
                ListenAwemeCommonExtKt.LJI(textView, Float.valueOf(RangesKt___RangesKt.coerceAtMost(ListenAwemeCommonExtKt.LIZJ(), ListenAwemeCommonExtKt.LIZ)), null);
            }
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
