package com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DoubleCardTextEntranceConfig extends BaseEntranceConfig {
    public final DoubleCardEntranceConfig LJI;
    public final String LJII;

    @Override // com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data.BaseEntranceConfig
    public final void LJFF() {
        LIZLLL(new ALambdaS904S0100000_20(this, 101));
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data.BaseEntranceConfig
    public final boolean LJ() {
        String str;
        if (!this.LJI.LJ() || (str = this.LJII) == null || str.length() == 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data.BaseEntranceConfig
    public final void LJI(String str) {
        this.LJI.LIZJ = str;
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data.BaseEntranceConfig
    public final void LIZLLL(final Function1<? super Boolean, Unit> isReady) {
        Intrinsics.checkNotNullParameter(isReady, "isReady");
        if (!LJ()) {
            isReady.invoke(Boolean.FALSE);
        } else {
            this.LJI.LIZLLL(new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data.DoubleCardTextEntranceConfig$isConfigReadyInner$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    isReady.invoke(Boolean.valueOf(bool.booleanValue()));
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public DoubleCardTextEntranceConfig(String str, Map<String, ? extends Object> map) {
        Object obj;
        super(str, map);
        this.LJI = new DoubleCardEntranceConfig(str, map);
        if (map != null) {
            obj = map.get("text");
        } else {
            obj = null;
        }
        this.LJII = obj instanceof String ? (String) obj : null;
    }
}
