package com.bytedance.ies.ugc.aweme.learning.presenter;

import X.C10FX;
import X.C18NZ;
import X.C1AHP;
import X.C20222813xn;
import X.C506560Jn1;
import X.InterfaceC2180981AHd;
import com.bytedance.ies.ugc.aweme.learning.utils.mob.LearningMob;
import com.bytedance.ies.ugc.aweme.learning.view.LearningRefreshLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;

/* loaded from: classes42.dex */
public final class LearningRefreshPresenter extends C10FX implements C18NZ {
    public LearningRefreshLayout b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS877S0100000_46(this, 87));
    public boolean d;

    public final C1AHP Z() {
        return (C1AHP) this.c.getValue();
    }

    @Override // X.C10FX, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        ComplianceServiceProvider.businessService().removePersonalRecommendStatusListener(this);
    }

    public final void b0() {
        LearningRefreshLayout learningRefreshLayout = this.b;
        if (learningRefreshLayout != null) {
            learningRefreshLayout.setRefresh(false);
        }
        EventBusWrapper.post(new C20222813xn());
    }

    @Override // X.C18NZ
    public final void LJJLL(boolean z) {
        LearningRefreshLayout learningRefreshLayout;
        a0(z);
        if (!z && (learningRefreshLayout = this.b) != null) {
            learningRefreshLayout.LJ();
        }
    }

    public final void a0(boolean z) {
        LearningRefreshLayout learningRefreshLayout = (LearningRefreshLayout) V(R.id.ol__res_0x7f0a61b7);
        learningRefreshLayout.z = z;
        learningRefreshLayout.C = new InterfaceC2180981AHd() { // from class: X.1AHN
            @Override // X.InterfaceC2180981AHd
            public final void onRefresh() {
                C1AH4 value = this.LIZ.Z().b.getValue();
                if (value != null && value.LIZ) {
                    return;
                }
                this.LIZ.Z().b.setValue(C1AH6.LIZIZ);
                if (!this.LIZ.d) {
                    LearningMob.LJI("slide");
                }
                this.LIZ.d = false;
            }
        };
        this.b = learningRefreshLayout;
        ComplianceServiceProvider.businessService().addPersonalRecommendStatusListener(this);
    }

    @Override // X.C10FX, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        a0(false);
        Z().b.observe(getFragment(), new C506560Jn1(new ALambdaS930S0100000_46(this, 43)));
    }
}
