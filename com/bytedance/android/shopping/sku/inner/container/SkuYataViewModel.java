package com.bytedance.android.shopping.sku.inner.container;

import X.C349920Dgx;
import X.C351400DjL;
import X.C351410DjM;
import X.C351460DjR;
import X.C351520DjX;
import X.C351610Djg;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonLog;
import com.bytedance.android.shopping.sku.inner.repo.SkuYataQueryFetcher;
import com.bytedance.android.shopping.sku.inner.tracker.SkuYataTracker;
import com.bytedance.android.shopping.sku.params.schema.SkuSchemaParams;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;

/* loaded from: classes53.dex */
public final class SkuYataViewModel extends JediViewModel<SkuYataState> {
    public SkuSchemaParams b;
    public SkuYataQueryFetcher d;
    public SkuParams a = new SkuParams(null, null, null, Boolean.FALSE, null, -1, null, null, null, false, false, "", 0, false, "", "", null, true, null, null, "", "", "", null, null, false, 0, 101, null, null, 0, null, null, null, null, null, 0, null, null, null, null, 0, null, null, null, null, false, 0, null, null, 0, null, 0, null, 0.5f, null, null, null, null, null, null, null, null, MapsKt__MapsKt.emptyMap(), null, "", null, 0, "SkuYataViewModel", null, null, null, null, null, false, null, null, null, null, null, null, MapsKt__MapsKt.emptyMap(), 0, 0, false, null, "", "", false, null, null, null, null, null, null, null, null);
    public final C351610Djg c = new C351610Djg(0);

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new SkuYataState(null, null);
    }

    public final C349920Dgx Yk1() {
        SkuYataQueryFetcher skuYataQueryFetcher = this.d;
        if (skuYataQueryFetcher != null) {
            return skuYataQueryFetcher.LIZ();
        }
        return null;
    }

    public final SkuYataTracker Zk1() {
        SkuYataTracker skuYataTracker;
        SkuYataQueryFetcher skuYataQueryFetcher = this.d;
        if (skuYataQueryFetcher == null || (skuYataTracker = skuYataQueryFetcher.LJFF) == null) {
            return new SkuYataTracker(this.a);
        }
        return skuYataTracker;
    }

    public final void al1(C351410DjM c351410DjM) {
        SkuYataSkeletonLoadingStatus skuYataSkeletonLoadingStatus;
        C351520DjX c351520DjX = c351410DjM.LIZIZ;
        if (c351520DjX != null && (skuYataSkeletonLoadingStatus = c351520DjX.LIZ) != null) {
            int i = C351460DjR.LIZ[skuYataSkeletonLoadingStatus.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        setState(AFLambdaS359S0000000_7.get$arr$(278));
                        return;
                    }
                } else {
                    C351400DjL c351400DjL = c351410DjM.LIZ;
                    if (c351400DjL == null) {
                        return;
                    }
                    setState(new ALambdaS891S0100000_7(c351400DjL, 465));
                    return;
                }
            } else {
                setState(new ALambdaS891S0100000_7(this, 464));
                return;
            }
        }
        SkuCommonLog.LIZJ("SkuYataViewModel", "errorStatus");
    }
}
