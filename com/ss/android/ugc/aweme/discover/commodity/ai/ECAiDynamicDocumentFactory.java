package com.ss.android.ugc.aweme.discover.commodity.ai;

import X.C0YDX;
import X.C893280YuJ;
import X.C893390YuU;
import X.C893470Yuc;
import X.C893570Yum;
import X.InterfaceC889500YoD;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.search.dynamic.business.GenericCardLayoutProvider;
import com.ss.android.ugc.aweme.search.dynamic.business.config.TabDynamicDocumentFactory;
import com.ss.android.ugc.aweme.search.dynamic.business.ecommerce.ECGenericDynamicDataProvider;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ECAiDynamicDocumentFactory {
    public static final /* synthetic */ int LIZ = 0;

    public static DynamicDocument LIZ(C893280YuJ data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String str = data.LIZIZ;
        ECGenericDynamicDataProvider eCGenericDynamicDataProvider = new ECGenericDynamicDataProvider();
        InterfaceC889500YoD interfaceC889500YoD = data.LJFF;
        Fragment fragment = data.LIZLLL;
        C893390YuU c893390YuU = new C893390YuU(null, str, null, AFLambdaS379S0000000_21.get$arr$(17), eCGenericDynamicDataProvider, null, null, new C893570Yum(false, false, true, 0, true, null, false, false, false, false, false, true, 134209279), false, fragment, null, interfaceC889500YoD, null, false, null, null, false, null, 2094437);
        TabDynamicDocumentFactory.LJI(c893390YuU.LJFF);
        DynamicDocument dynamicDocument = new DynamicDocument(data.LJ, c893390YuU);
        dynamicDocument.h = new C893470Yuc(dynamicDocument);
        ECSearchHybridService.LIZ.getClass();
        ECSearchHybridService eCSearchHybridServiceLIZ = C0YDX.LIZ();
        GenericCardLayoutProvider genericCardLayoutProvider = null;
        if (eCSearchHybridServiceLIZ != null) {
            genericCardLayoutProvider = eCSearchHybridServiceLIZ.LJJIIZI(data.LJ, dynamicDocument);
        }
        if (!(genericCardLayoutProvider instanceof GenericCardLayoutProvider) || genericCardLayoutProvider == null) {
            genericCardLayoutProvider = new GenericCardLayoutProvider(data.LJ, dynamicDocument);
        }
        dynamicDocument.g = genericCardLayoutProvider;
        dynamicDocument.c.LJFF.add("ECAiCardEventAbility");
        dynamicDocument.j = true;
        return dynamicDocument;
    }
}
