package com.ss.android.ugc.aweme.im.sdk.chat.rips.title.report;

import X.C1720740ulp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.title.ConsultTitleLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ConsultReportTitleLogic extends ConsultTitleLogic {
    public final C1720740ulp delegate;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.title.ConsultTitleLogic
    public void clickRight() {
        this.delegate.LIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConsultReportTitleLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.delegate = new C1720740ulp((SessionInfo) getInjectionAware().get(SessionInfo.class, null), injectionAware);
    }
}
