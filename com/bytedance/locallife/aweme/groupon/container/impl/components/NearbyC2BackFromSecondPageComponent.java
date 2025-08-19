package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.AbstractC981210bX2;
import X.C1002310c54;
import X.C1690660tzJ;
import X.C868703Kw;
import X.InterfaceC973680bKt;
import X.InterfaceC980940bWb;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import bytekn.foundation.logger.Log;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2BackFromSecondPageComponent extends AbstractC981210bX2 {
    public boolean i;

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        Integer numValueOf;
        super.handlePauseP(c1690660tzJ);
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pause");
        if (c1690660tzJ != null) {
            numValueOf = Integer.valueOf(c1690660tzJ.LIZ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        log.d("NearbyC2Recognition", StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        Integer numValueOf;
        super.handleResumeP(c1690660tzJ);
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resume:");
        if (c1690660tzJ != null) {
            numValueOf = Integer.valueOf(c1690660tzJ.LIZ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        log.d("NearbyC2Recognition", StringBuilderCache.release(sb));
        if (this.i && c1690660tzJ != null && (c1690660tzJ.LIZ == -1 || c1690660tzJ.LIZ == 1)) {
            log.d("NearbyC2Recognition", "mob back");
            C1002310c54.LIZJ("life_back_to_homepage", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("page", "homepage_life")));
        }
        this.i = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2BackFromSecondPageComponent(InterfaceC973680bKt nearbyC2Context, InterfaceC980940bWb pageAbility) {
        super(nearbyC2Context, pageAbility);
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<String> onC2FullPageClick;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        NearbyContainerViewModel nearbyContainerViewModelLJII = this.a.LJII();
        if (nearbyContainerViewModelLJII != null && (onC2FullPageClick = nearbyContainerViewModelLJII.getOnC2FullPageClick()) != null) {
            onC2FullPageClick.observe(this.d, new C868703Kw(new ALambdaS885S0100000_1(this, 40)));
        }
    }
}
