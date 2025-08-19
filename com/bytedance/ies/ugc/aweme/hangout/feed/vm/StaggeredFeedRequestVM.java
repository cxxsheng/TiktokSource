package com.bytedance.ies.ugc.aweme.hangout.feed.vm;

import X.AbstractC1632670sTm;
import X.C1334770kjI;
import X.C20293314Lw;
import X.C395500FVx;
import android.os.Bundle;
import com.bytedance.ies.ugc.aweme.hangout.cache.HangoutCardDataManager;
import com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedRequestParam;
import com.bytedance.ies.ugc.aweme.hangout.service.HangoutRouteService;
import com.ss.android.ugc.aweme.experiment.HangoutShowButtonAB;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class StaggeredFeedRequestVM extends C1334770kjI {
    public volatile boolean f;
    public final AtomicReference<C20293314Lw> b = new AtomicReference<>();
    public final AtomicReference<Bundle> c = new AtomicReference<>();
    public final AtomicReference<String> d = new AtomicReference<>(null);
    public final AtomicBoolean e = new AtomicBoolean(true);
    public final AtomicInteger g = new AtomicInteger(-1);
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(61));
    public final boolean i = true;
    public volatile boolean j = true;
    public final C395500FVx<Boolean> k = new C395500FVx<>(Boolean.FALSE);

    @Override // X.C1334770kjI, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        AbstractC1632670sTm abstractC1632670sTm = (AbstractC1632670sTm) ((AtomicReference) this.h.getValue()).getAndSet(null);
        if (abstractC1632670sTm != null) {
            abstractC1632670sTm.dispose();
        }
        if (this.i) {
            HangoutCardDataManager hangoutCardDataManager = HangoutCardDataManager.LIZ;
            HangoutCardDataManager.LIZLLL.getAndSet(null);
        }
    }

    public final void Zk1(HangoutFeedRequestParam hangoutFeedRequestParam) {
        hangoutFeedRequestParam.searchGid(this.d.getAndSet(null));
        C20293314Lw andSet = this.b.getAndSet(null);
        if (((Boolean) HangoutShowButtonAB.LIZ.getValue()).booleanValue()) {
            HangoutRouteService hangoutRouteService = HangoutRouteService.a;
            hangoutFeedRequestParam.fromGid(HangoutRouteService.e.LIZ());
            if (andSet == null) {
                return;
            }
        } else if (andSet == null) {
            return;
        } else {
            hangoutFeedRequestParam.fromGid(andSet.LIZ());
        }
        Bundle bundle = andSet.LIZ;
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        hangoutFeedRequestParam.insertItems(bundle.getString("insert_items"));
    }
}
