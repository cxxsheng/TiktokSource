package com.ss.android.ugc.aweme.bigcard.component;

import X.InterfaceC1659530tB6;
import X.InterfaceC1676850td2;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RecUserBigCardFetchCardComponentFactory implements IRecUserBigCardComponentFactory {
    public static RecUserBigCardFetchCardComponentFactory LIZJ() {
        return new RecUserBigCardFetchCardComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.bigcard.component.IRecUserBigCardComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.component.IRecUserBigCardComponentFactory
    public final InterfaceC1676850td2 LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new RecUserBigCardFetchCardComponent(context);
    }
}
