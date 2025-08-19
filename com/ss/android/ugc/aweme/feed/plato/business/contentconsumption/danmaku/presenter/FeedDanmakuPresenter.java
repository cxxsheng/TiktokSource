package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.danmaku.presenter;

import X.C818150VwQ;
import X.C949103gc;
import Y.AObjectS141S0100000_1;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes12.dex */
public final class FeedDanmakuPresenter extends C818150VwQ {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 219));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 218));

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        if (!ViewLeakFixV3.LIZ()) {
            fragment = this.videoItemParams.fragment;
        }
        Fragment fragment2 = this.videoItemParams.fragment;
        if (fragment2 != null && fragment2.isAdded() && fragment2.getActivity() != null) {
            C949103gc c949103gc = (C949103gc) ViewModelProviders.of(fragment2).get(Reflection.getOrCreateKotlinClass(C949103gc.class));
            if (fragment != null) {
                c949103gc.a.observe(fragment, new AObjectS141S0100000_1(this, 32), true);
            }
        }
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        super.onBindSafe(qModel);
        Object parent = getView().getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) parent, R.id.ig__res_0x7f0a3aac);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.addOnLayoutChangeListener((View.OnLayoutChangeListener) this.b.getValue());
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getTop() != 0) {
                ((View.OnLayoutChangeListener) this.b.getValue()).onLayoutChange(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLeft(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getTop(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getRight(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getBottom(), 0, 0, 0, 0);
            }
        }
    }
}
