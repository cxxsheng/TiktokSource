package com.ss.android.ugc.aweme.payment.service;

import com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendBottomActionUIModuleExtension;
import com.ss.android.ugc.aweme.payment.repurchase.bottom.IAPRePurchaseBottomActionModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes12.dex */
public final class PaymentExtendBottomActionUIModuleExtension implements IExtendBottomActionUIModuleExtension {
    public static volatile PaymentExtendBottomActionUIModuleExtension LIZ;

    public static PaymentExtendBottomActionUIModuleExtension LIZLLL() {
        if (LIZ == null) {
            synchronized (PaymentExtendBottomActionUIModuleExtension.class) {
                if (LIZ == null) {
                    LIZ = new PaymentExtendBottomActionUIModuleExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendBottomActionUIModuleExtension
    public final List LIZ(String str) {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendBottomActionUIModuleExtension
    public final List LIZIZ(String str) {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendBottomActionUIModuleExtension
    public final List LIZJ(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new IAPRePurchaseBottomActionModule());
        return arrayList;
    }
}
