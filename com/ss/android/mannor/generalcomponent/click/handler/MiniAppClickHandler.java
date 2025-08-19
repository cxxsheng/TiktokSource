package com.ss.android.mannor.generalcomponent.click.handler;

import X.AbstractC21490618wn;
import X.C21490718wo;
import android.content.Context;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class MiniAppClickHandler extends AbstractC21490618wn {
    @Override // X.AbstractC21490618wn
    public List<String> getMatchedUriHost() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"microapp", "microgame"});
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

    /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
    @Override // X.AbstractC21490618wn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean meetCondition(com.ss.android.mannor_data.model.AdData r4, android.content.Context r5) {
        /*
            r3 = this;
            java.lang.String r0 = "adData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = r4.getMicroAppUrl()
            r2 = 0
            if (r0 == 0) goto L23
            int r0 = r0.length()
            if (r0 == 0) goto L23
            java.lang.String r1 = r4.getMicroAppUrl()
        L16:
            if (r1 == 0) goto L37
        L18:
            int r0 = r1.length()
            if (r0 == 0) goto L37
            boolean r0 = X.C08DX.LIZ(r1, r3)
            return r0
        L23:
            java.lang.String r0 = r4.getOpenUrl()
            if (r0 == 0) goto L34
            int r0 = r0.length()
            if (r0 == 0) goto L34
            java.lang.String r1 = r4.getOpenUrl()
            goto L16
        L34:
            java.lang.String r1 = ""
            goto L18
        L37:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.mannor.generalcomponent.click.handler.MiniAppClickHandler.meetCondition(com.ss.android.mannor_data.model.AdData, android.content.Context):boolean");
    }
}
