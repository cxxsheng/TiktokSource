package com.ss.android.ugc.aweme.im.sdk.chatprofile.block.data;

import X.AbstractC1832210xfc;
import X.C1832220xfd;
import androidx.lifecycle.ViewModel;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class BlockViewModel extends ViewModel {
    public C1832220xfd a;
    public final Lazy<Map<Object, List<AbstractC1832210xfc<? extends Object>>>> b = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(331));

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        if (this.b.isInitialized()) {
            for (Map.Entry<Object, List<AbstractC1832210xfc<? extends Object>>> entry : this.b.getValue().entrySet()) {
                Object key = entry.getKey();
                for (AbstractC1832210xfc<? extends Object> abstractC1832210xfc : entry.getValue()) {
                    C1832220xfd c1832220xfd = this.a;
                    if (c1832220xfd == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sharedData");
                        c1832220xfd = null;
                    }
                    c1832220xfd.LJII(key, abstractC1832210xfc);
                }
            }
            this.b.getValue().clear();
        }
        super.onCleared();
    }
}
