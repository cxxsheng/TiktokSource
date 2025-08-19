package com.ss.android.ugc.aweme.share.popview;

import X.AbstractC19824012aZ;
import X.C112J;
import X.C549160LYx;
import androidx.fragment.app.DialogFragment;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService;
import com.ss.android.ugc.aweme.service.MainActivityTabService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class AfterPublishAuthGuideTask extends AbstractC19824012aZ<DialogFragment> {
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(666));

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C549160LYx.LIZ(this, true);
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IAwemeHotsoonService iAwemeHotsoonService = (IAwemeHotsoonService) ServiceManager.get().getService(IAwemeHotsoonService.class);
        if (iAwemeHotsoonService != null) {
            iAwemeHotsoonService.LJI();
            return false;
        }
        return false;
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (((MainActivityTabService) this.e.getValue()).isUnderMainTab(context.LIZJ())) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                topTabAbility.currentShowTab();
            }
        } else {
            ((MainActivityTabService) this.e.getValue()).LLIIL(context.LIZJ());
        }
        IAwemeHotsoonService iAwemeHotsoonService = (IAwemeHotsoonService) ServiceManager.get().getService(IAwemeHotsoonService.class);
        if (iAwemeHotsoonService != null) {
            iAwemeHotsoonService.LJI();
            return null;
        }
        return null;
    }
}
