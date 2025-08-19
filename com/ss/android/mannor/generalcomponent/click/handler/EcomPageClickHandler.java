package com.ss.android.mannor.generalcomponent.click.handler;

import X.AbstractC21490618wn;
import X.C08DX;
import X.C21490718wo;
import android.content.Context;
import com.ss.android.mannor_data.model.AdData;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class EcomPageClickHandler extends AbstractC21490618wn {
    @Override // X.AbstractC21490618wn
    public List<String> getMatchedUriHost() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"ec_goods_detail", "goods/store", "goods/shop", "ec_goods_pdp", "ec_goods_sku"});
    }

    @Override // X.AbstractC21490618wn
    public boolean meetCondition(AdData adData, Context context) {
        Intrinsics.checkNotNullParameter(adData, "adData");
        String openUrl = adData.getOpenUrl();
        if (openUrl == null || openUrl.length() == 0 || !C08DX.LIZ(adData.getOpenUrl(), this)) {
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
