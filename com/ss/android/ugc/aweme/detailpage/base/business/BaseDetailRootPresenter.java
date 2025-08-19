package com.ss.android.ugc.aweme.detailpage.base.business;

import X.AbstractC2239808jJ;
import X.C1355705Ce;
import X.C923603cV;
import Y.ACListenerS40S0100000_2;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class BaseDetailRootPresenter extends AbstractC2239808jJ {
    public final Function0<Unit> a;

    @Override // X.AbstractC2239808jJ, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final DmtStatusView V() {
        return (DmtStatusView) getQuery().find(R.id.uje).view();
    }

    @Override // X.AbstractC2239808jJ
    public final void T() {
        C1355705Ce c1355705Ce = (C1355705Ce) getQContext().vmOfActivity(C1355705Ce.class);
        c1355705Ce.d.observe(getQContext().lifecycleOwner(), new C923603cV(new ALambdaS885S0100000_1(this, 95)));
        c1355705Ce.f.observe(getQContext().lifecycleOwner(), new C923603cV(new ALambdaS911S0100000_27(this, 26)));
    }

    @Override // X.AbstractC2239808jJ
    public final void U() {
        ((AppBarLayout) getQuery().find(R.id.a04).view()).addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: X.05Cg
            @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
            public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
                ((C1355705Ce) this.a.getQContext().vmOfActivity(C1355705Ce.class)).a.setValue(Float.valueOf(Math.abs(i / this.a.getQuery().find(R.id.g0h).view().getMeasuredHeight())));
            }
        });
        DmtStatusView dmtStatusViewV = V();
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getQContext().context());
        builderCreateDefaultBuilder.LIZIZ("网络错误", "请检查网络后重试");
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getQContext().context());
        builder.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 1832));
        builderCreateDefaultBuilder.setErrorViewStatus(builder.build());
        dmtStatusViewV.setBuilder(builderCreateDefaultBuilder);
        W(true);
    }

    public BaseDetailRootPresenter(Function0<Unit> initData) {
        Intrinsics.checkNotNullParameter(initData, "initData");
        this.a = initData;
    }

    public final void W(boolean z) {
        ((C1355705Ce) getQContext().vmOfActivity(C1355705Ce.class)).Yk1(0);
        if (!NetworkUtils.isNetworkAvailable(getQContext().context())) {
            ((C1355705Ce) getQContext().vmOfActivity(C1355705Ce.class)).Yk1(2);
        } else if (!z) {
            this.a.invoke();
        }
    }
}
