package com.ss.android.mannor.generalcomponent.click.handler;

import X.AbstractC21490618wn;
import X.C21490718wo;
import android.content.Context;
import com.ss.android.mannor_data.model.AdData;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class LivePageClickHandler extends AbstractC21490618wn {
    @Override // X.AbstractC21490618wn
    public List<String> getMatchedUriHost() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"webcast_room", "webcast_vs_draw", "webcast_vs_room"});
    }

    @Override // X.AbstractC21490618wn
    public boolean meetCondition(AdData adData, Context context) {
        Intrinsics.checkNotNullParameter(adData, "adData");
        if (adData.getGroupType() != 303 && adData.getGroupType() != 304) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC21490618wn
    public boolean realHandle(C21490718wo clickDataModel, Context context) {
        Boolean boolInvoke;
        Intrinsics.checkNotNullParameter(clickDataModel, "clickDataModel");
        Function1<C21490718wo, Boolean> action = getAction();
        if (action == null || (boolInvoke = action.invoke(clickDataModel)) == null) {
            return false;
        }
        return boolInvoke.booleanValue();
    }
}
