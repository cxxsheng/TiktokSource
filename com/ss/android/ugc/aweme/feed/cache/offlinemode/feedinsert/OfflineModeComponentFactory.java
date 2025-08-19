package com.ss.android.ugc.aweme.feed.cache.offlinemode.feedinsert;

import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class OfflineModeComponentFactory implements IBaseListFragmentComponentFactory {
    public static OfflineModeComponentFactory LJJIIJ() {
        return new OfflineModeComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.feed.cache.offlinemode.feedinsert.OfflineModeComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new OfflineModeComponent(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0049  */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(com.ss.android.ugc.aweme.feed.param.FeedParam r5) {
        /*
            r4 = this;
            java.lang.String r0 = "feedParam"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.ss.aweme.paas.CallScope r3 = new com.ss.aweme.paas.CallScope
            r3.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            boolean r0 = r3.getHasMatched()
            if (r0 != 0) goto L3c
            com.ss.aweme.paas.CallResult r2 = r3.getCallResult()
            java.lang.String r1 = r5.getEventType()
            java.lang.String r0 = "homepage_hot"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L2f
            java.lang.String r1 = r5.getEventType()
            java.lang.String r0 = "offline_mode"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L49
        L2f:
            boolean r0 = X.C793202wZ.LIZ
            boolean r0 = X.C793202wZ.LIZ
            if (r0 == 0) goto L49
            r0 = 1
        L36:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r2.value = r0
        L3c:
            com.ss.aweme.paas.CallResult r0 = r3.getCallResult()
            T r0 = r0.value
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
        L49:
            r0 = 0
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.cache.offlinemode.feedinsert.OfflineModeComponentFactory.LIZ(com.ss.android.ugc.aweme.feed.param.FeedParam):boolean");
    }
}
