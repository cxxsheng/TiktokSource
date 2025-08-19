package com.ss.android.mannor.generalcomponent.click.handler;

import X.AbstractC21490618wn;
import X.C21490718wo;
import android.content.Context;
import com.ss.android.mannor_data.model.AdData;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class MultiOpenUrlsClickHandler extends AbstractC21490618wn {
    @Override // X.AbstractC21490618wn
    public boolean meetCondition(AdData adData, Context context) {
        boolean z;
        Intrinsics.checkNotNullParameter(adData, "adData");
        String openUrls = adData.getOpenUrls();
        if (openUrls != null && openUrls.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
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
