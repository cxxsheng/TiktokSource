package com.ss.android.ugc.aweme.continueplay;

import X.C1693320u3b;
import X.C787702vg;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ContinuePlayComponentFactory implements IBaseListFragmentComponentFactory {
    public static volatile ContinuePlayComponentFactory a;

    public static ContinuePlayComponentFactory LJJIIJ() {
        if (a == null) {
            synchronized (ContinuePlayComponentFactory.class) {
                if (a == null) {
                    a = new ContinuePlayComponentFactory();
                }
            }
        }
        return a;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return ComponentCreateType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ContinuePlayComponent(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        boolean z = true;
        if (ContinuePlayConditionOpt.LIZ() && ((Boolean) ContinuePlayPageResumeOpt.LIZ.getValue()).booleanValue()) {
            return true;
        }
        if (Intrinsics.areEqual(feedParam.getEventType(), "homepage_hot")) {
            return false;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (!Intrinsics.areEqual(feedParam.getEventType(), "personal_homepage") && !C1693320u3b.LIZ.LJ().contains(feedParam.getEventType())) {
                z = false;
            }
            callResult.value = Boolean.valueOf(z);
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }
}
