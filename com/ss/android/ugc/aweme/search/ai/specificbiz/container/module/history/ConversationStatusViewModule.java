package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history;

import X.C0ZHL;
import X.C1203750hJy;
import X.C874103My;
import X.C899440ZAd;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ConversationStatusViewModule extends StatusViewModule {
    public final Lazy n;

    public ConversationStatusViewModule(StatusViewConfig statusViewConfig) {
        super(statusViewConfig);
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 860));
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        NextLiveData<C899440ZAd> nextLiveData;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        C1203750hJy c1203750hJy = (C1203750hJy) this.n.getValue();
        if (c1203750hJy != null && (nextLiveData = c1203750hJy.c) != null) {
            nextLiveData.observe(moduleContext.LIZIZ, new C874103My(new ALambdaS905S0100000_21(this, 164)));
        }
    }
}
