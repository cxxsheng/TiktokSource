package com.ss.android.ugc.aweme.im.b2c.tab.ui;

import X.C1861990yRe;
import X.C1862450ySO;
import X.C1863970yUq;
import X.InterfaceC1728110uxi;
import X.InterfaceC1863990yUs;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.HalfPageMultiTabPagerUI;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use B2CBusinessTabPagerUI2 instead")
/* loaded from: classes31.dex */
public final class B2CBusinessTabPagerUI extends HalfPageMultiTabPagerUI implements InterfaceC1863990yUs {
    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.HalfPageMultiTabPagerUI, com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.BasicMultiTabPagerUI, com.ss.android.ugc.aweme.rips.RipsViewPagerUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1863990yUs
    public void setupTabPageList(List<C1863970yUq> infoList) {
        Intrinsics.checkNotNullParameter(infoList, "infoList");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.HalfPageMultiTabPagerUI, com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.BasicMultiTabPagerUI
    public List<C1863970yUq> attachTabPages() {
        return attachTabPageInEnterpriseMode();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B2CBusinessTabPagerUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.HalfPageMultiTabPagerUI, com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.BasicMultiTabPagerUI, com.ss.android.ugc.aweme.rips.RipsViewPagerUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        if (EnterpriseModeManager.LIZJ()) {
            if (C1861990yRe.LJFF().LIZJ(null) > 0) {
                C1862450ySO.LIZIZ = Integer.valueOf(changeToPagTag(112));
            } else {
                C1862450ySO.LIZIZ = Integer.valueOf(changeToPagTag(113));
            }
        }
    }
}
