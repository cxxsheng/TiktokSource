package com.ss.android.ugc.aweme.search.common.result.instant;

import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.common.ECSearchResultFragment;
import com.ss.android.ugc.aweme.search.common.result.ECSearchResultGroupModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ECSearchInstantStoreGroupModule extends ECSearchResultGroupModule {
    public ECSearchInstantStoreModule f;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECSearchInstantStoreGroupModule";
    }

    @Override // com.ss.android.ugc.aweme.search.common.result.ECSearchResultGroupModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        List<QUIModule> listSubModules = super.subModules();
        if (listSubModules != null) {
            arrayList.addAll(listSubModules);
        }
        ECSearchInstantStoreModule eCSearchInstantStoreModule = this.f;
        if (eCSearchInstantStoreModule == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.xfj);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            eCSearchInstantStoreModule = new ECSearchInstantStoreModule(this.c, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            this.f = eCSearchInstantStoreModule;
        }
        arrayList.add(eCSearchInstantStoreModule);
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECSearchInstantStoreGroupModule(View instantContainer, ECSearchResultFragment instantFragment) {
        super(instantContainer, instantFragment);
        Intrinsics.checkNotNullParameter(instantContainer, "instantContainer");
        Intrinsics.checkNotNullParameter(instantFragment, "instantFragment");
    }
}
