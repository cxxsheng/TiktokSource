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
public final class IMChatClickHandler extends AbstractC21490618wn {
    @Override // X.AbstractC21490618wn
    public List<String> getMatchedUriHost() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"chat", "chatting"});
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

    @Override // X.AbstractC21490618wn
    public boolean meetCondition(AdData adData, Context context) {
        Intrinsics.checkNotNullParameter(adData, "adData");
        String openUrl = adData.getOpenUrl();
        if (openUrl == null || openUrl.length() == 0 || !C08DX.LIZ(adData.getOpenUrl(), this)) {
            String openId = adData.getOpenId();
            if (openId == null || openId.length() == 0) {
                return false;
            }
            return true;
        }
        return true;
    }
}
