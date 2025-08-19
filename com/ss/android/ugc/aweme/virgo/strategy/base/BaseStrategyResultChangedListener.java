package com.ss.android.ugc.aweme.virgo.strategy.base;

import X.InterfaceC1125120fH9;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.poi.virgo.VirgoStrategyType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS316S0300000_42;
import kotlin.jvm.internal.ALambdaS567S0200000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public abstract class BaseStrategyResultChangedListener implements InterfaceC1125120fH9 {
    public final Map<LiveData<Object>, Observer<Object>> LIZ = new LinkedHashMap();

    public abstract LiveData<Object> LIZ(String str);

    public final boolean LIZLLL(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        LiveData<Object> liveDataLIZ = LIZ(key);
        if (liveDataLIZ == null) {
            return false;
        }
        AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS567S0200000_42(this, (BaseStrategyResultChangedListener) liveDataLIZ, (LiveData<Object>) 57));
        return true;
    }

    public final boolean LIZJ(final String key, VirgoStrategyType type, final Function1<? super Map<String, Object>, Unit> callback) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LiveData<Object> liveDataLIZ = LIZ(key);
        if (liveDataLIZ == null) {
            return false;
        }
        AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS316S0300000_42((LiveData) liveDataLIZ, (LiveData<Object>) new Observer() { // from class: X.01WN
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                callback.invoke(MapsKt__MapsKt.mutableMapOf(TuplesKt.to(key, obj)));
            }
        }, (Observer<Object>) this, (BaseStrategyResultChangedListener) 23));
        return true;
    }
}
