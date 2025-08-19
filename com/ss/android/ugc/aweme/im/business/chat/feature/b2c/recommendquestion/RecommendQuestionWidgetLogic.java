package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.recommendquestion;

import X.C1716810ufU;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.NestedRipsLogic;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class RecommendQuestionWidgetLogic extends NestedRipsLogic<C1716810ufU> {
    public final Lazy sessionInfo$delegate;

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
    }

    public final SessionInfo getSessionInfo() {
        return (SessionInfo) this.sessionInfo$delegate.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendQuestionWidgetLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.sessionInfo$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 183));
    }
}
