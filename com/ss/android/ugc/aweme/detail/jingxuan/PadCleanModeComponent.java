package com.ss.android.ugc.aweme.detail.jingxuan;

import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PadCleanModeComponent extends AbsFeedComponent {
    public final Lazy j;
    public final Lazy k;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "PadCleanModeComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        IPadCommonService iPadCommonService = (IPadCommonService) this.j.getValue();
        if (iPadCommonService != null) {
            iPadCommonService.LJIIIZ(0);
        }
        CleanModeServiceImpl.LJJIIJ().removeHolderCleanObserver(getFragment(), getEventType(), (Observer) this.k.getValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadCleanModeComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(177));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 153));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        CleanModeServiceImpl.LJJIIJ().observeHolderClean(getFragment(), getEventType(), (Observer<CleanModeCommand>) this.k.getValue());
    }
}
