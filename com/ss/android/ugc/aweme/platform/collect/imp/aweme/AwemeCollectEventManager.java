package com.ss.android.ugc.aweme.platform.collect.imp.aweme;

import X.C1341050ktQ;
import X.C1341400ktz;
import X.C1341480ku7;
import X.InterfaceC1121400fB9;
import android.os.Handler;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeCollectEventDispatcher;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.platform.collect.base.ICollectEventManager;
import com.ss.android.ugc.aweme.platform.collect.base.defaults.CollectEventManager;
import com.ss.android.ugc.aweme.platform.collect.imp.aweme.AwemeCollectEventManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class AwemeCollectEventManager extends CollectEventManager<C1341050ktQ> {
    public static final AwemeCollectEventManager LIZLLL = new AwemeCollectEventManager();
    public static final Lazy LJ;
    public static final Lazy LJFF;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(453));
        LJ = lazy;
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(446));
        ((IAwemeCollectEventDispatcher) lazy.getValue()).LIZ(new InterfaceC1121400fB9() { // from class: X.0kty
            @Override // X.InterfaceC1121400fB9
            public final void po(final IAwemeCollectEventDispatcher.CollectEventReason collectEventReason, final Aweme aweme, final boolean z) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                AwemeCollectEventManager.LIZLLL.getClass();
                ((Handler) AwemeCollectEventManager.LJFF.getValue()).post(new Runnable() { // from class: X.0ktx
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ICollectEventManager.CollectEventReason collectEventReason2;
                        AwemeCollectEventManager awemeCollectEventManager = AwemeCollectEventManager.LIZLLL;
                        C1341050ktQ c1341050ktQ = new C1341050ktQ(aweme);
                        IAwemeCollectEventDispatcher.CollectEventReason collectEventReason3 = collectEventReason;
                        boolean z2 = z;
                        awemeCollectEventManager.getClass();
                        if (collectEventReason3 == null) {
                            if (z2) {
                                collectEventReason2 = ICollectEventManager.CollectEventReason.COLLECT;
                            } else {
                                collectEventReason2 = ICollectEventManager.CollectEventReason.UN_COLLECT;
                            }
                        } else {
                            switch (C1341370ktw.LIZ[collectEventReason3.ordinal()]) {
                                case 1:
                                    collectEventReason2 = ICollectEventManager.CollectEventReason.COLLECT;
                                    break;
                                case 2:
                                    collectEventReason2 = ICollectEventManager.CollectEventReason.UN_COLLECT;
                                    break;
                                case 3:
                                    collectEventReason2 = ICollectEventManager.CollectEventReason.COLLECT_SUCCESS;
                                    break;
                                case 4:
                                    collectEventReason2 = ICollectEventManager.CollectEventReason.UN_COLLECT_SUCCESS;
                                    break;
                                case 5:
                                    collectEventReason2 = ICollectEventManager.CollectEventReason.COLLECT_FAIL;
                                    break;
                                case 6:
                                    collectEventReason2 = ICollectEventManager.CollectEventReason.UN_COLLECT_FAIL;
                                    break;
                                default:
                                    throw new NoWhenBranchMatchedException();
                            }
                        }
                        awemeCollectEventManager.LIZIZ(c1341050ktQ, collectEventReason2, "old");
                    }
                });
            }
        }, ProcessLifecycleOwner.Companion.get());
    }

    @Override // com.ss.android.ugc.aweme.platform.collect.base.defaults.CollectEventManager, com.ss.android.ugc.aweme.platform.collect.base.ICollectEventManager
    /* renamed from: LJI, reason: merged with bridge method [inline-methods] */
    public final void LIZIZ(C1341050ktQ collectData, ICollectEventManager.CollectEventReason reason, String from) {
        C1341400ktz c1341400ktz;
        C1341050ktQ c1341050ktQ;
        Intrinsics.checkNotNullParameter(collectData, "collectData");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(from, "from");
        C1341400ktz c1341400ktz2 = (C1341400ktz) this.LIZ.getValue();
        String strId = null;
        if (c1341400ktz2 != null && (c1341050ktQ = (C1341050ktQ) c1341400ktz2.LIZ) != null) {
            strId = c1341050ktQ.id();
        }
        if (Intrinsics.areEqual(strId, collectData.id()) && (c1341400ktz = (C1341400ktz) this.LIZ.getValue()) != null && reason == c1341400ktz.LIZIZ) {
            return;
        }
        super.LIZIZ(collectData, reason, from);
        if (Intrinsics.areEqual(from, "old")) {
            return;
        }
        if (reason == ICollectEventManager.CollectEventReason.COLLECT_SUCCESS || reason == ICollectEventManager.CollectEventReason.UN_COLLECT_SUCCESS) {
            EventBusWrapper.post(new C1341480ku7());
        }
    }
}
