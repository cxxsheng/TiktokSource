package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.core;

import X.AbstractC1071370dsS;
import X.C1068520dnr;
import X.C506750JnK;
import X.InterfaceC1068150dnG;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes28.dex */
public final class ScreenshotPresenter extends AbstractC1071370dsS {
    public final OwnerViewModelLazy h = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1068520dnr.class), new ALambdaS864S0100000_33((InterfaceC1068150dnG) this, 96), null);
    public final Lazy i = FeedDescExternalKt.LIZLLL(AFLambdaS331S0000000_33.get$arr$(49));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 95));
    public Function0<Unit> k;

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        ((C1068520dnr) this.h.getValue()).a.LIZLLL(getOwner(), new C506750JnK(new ALambdaS917S0100000_33(this, 85)));
    }
}
