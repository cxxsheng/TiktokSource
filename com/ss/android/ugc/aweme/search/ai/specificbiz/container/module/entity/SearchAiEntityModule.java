package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.entity;

import X.C03ED;
import X.C0ZHL;
import X.C518740KFx;
import X.C518750KFy;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchAiEntityModule extends BaseModule {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 690));

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        FragmentActivity fragmentActivity;
        C518750KFy c518750KFyLIZ;
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null && (c518750KFyLIZ = C518740KFx.LIZ(fragmentActivity)) != null && (mutableLiveData = c518750KFyLIZ.a) != null) {
            mutableLiveData.observe(moduleContext.LIZJ, new C03ED(new ALambdaS910S0100000_26(this, 343)));
        }
    }
}
