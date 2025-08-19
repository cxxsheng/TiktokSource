package com.ss.android.ugc.aweme.opt;

import X.C787702vg;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FpsControlFeedComponentFactory implements IBaseListFragmentComponentFactory {
    public static volatile FpsControlFeedComponentFactory a;

    public static FpsControlFeedComponentFactory LJJIIJ() {
        if (a == null) {
            synchronized (FpsControlFeedComponentFactory.class) {
                if (a == null) {
                    a = new FpsControlFeedComponentFactory();
                }
            }
        }
        return a;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new FpsControlFeedComponent(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0041  */
    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(com.ss.android.ugc.aweme.feed.param.FeedParam r8) {
        /*
            r7 = this;
            java.lang.String r0 = "feedParam"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.FpsControlMainSwitch.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r6 = 0
            if (r0 != 0) goto L15
            return r6
        L15:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.FpsControlFeedScope.LIZ
            java.lang.String r5 = r8.getEventType()
            if (r5 != 0) goto L1f
            java.lang.String r5 = ""
        L1f:
            kotlin.Lazy r4 = com.ss.android.ugc.aweme.experiment.FpsControlFeedScope.LIZ
            java.lang.Object r3 = r4.getValue()
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            r2 = 1
            if (r3 == 0) goto L41
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "_shield_"
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            boolean r0 = kotlin.collections.ArraysKt.contains(r3, r0)
            if (r0 != r2) goto L41
        L40:
            return r6
        L41:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.FpsControlFeedScope.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L5d
            java.lang.Object r0 = r4.getValue()
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            if (r0 == 0) goto L40
            boolean r0 = kotlin.collections.ArraysKt.contains(r0, r5)
            if (r0 != r2) goto L40
        L5d:
            X.01C3 r0 = X.C01C3.LIZ
            java.util.List r2 = r0.value()
            if (r2 == 0) goto L8a
            int r1 = r2.size()
            r0 = 3
            if (r1 != r0) goto L8a
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L8a
            java.util.Iterator r2 = r2.iterator()
        L76:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L8a
            java.lang.Object r0 = r2.next()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            r0 = -1
            if (r1 == r0) goto L76
            r6 = 1
        L8a:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.opt.FpsControlFeedComponentFactory.LIZ(com.ss.android.ugc.aweme.feed.param.FeedParam):boolean");
    }
}
