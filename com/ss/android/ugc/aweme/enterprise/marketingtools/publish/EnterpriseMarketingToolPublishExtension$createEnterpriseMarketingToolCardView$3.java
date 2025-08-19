package com.ss.android.ugc.aweme.enterprise.marketingtools.publish;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes23.dex */
public final /* synthetic */ class EnterpriseMarketingToolPublishExtension$createEnterpriseMarketingToolCardView$3 extends FunctionReferenceImpl implements Function0<Unit> {
    public EnterpriseMarketingToolPublishExtension$createEnterpriseMarketingToolCardView$3(Object obj) {
        super(0, obj, EnterpriseMarketingToolPublishExtension.class, "onLookMoreClick", "onLookMoreClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        EnterpriseMarketingToolPublishExtension enterpriseMarketingToolPublishExtension = (EnterpriseMarketingToolPublishExtension) this.receiver;
        if (!enterpriseMarketingToolPublishExtension.LIZIZ()) {
            enterpriseMarketingToolPublishExtension.LIZJ("marketing_tool_bubble");
        }
    }
}
