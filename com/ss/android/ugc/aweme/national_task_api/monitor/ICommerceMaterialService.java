package com.ss.android.ugc.aweme.national_task_api.monitor;

import X.C199I;
import X.InterfaceC762820TpN;
import java.util.HashMap;

/* loaded from: classes9.dex */
public interface ICommerceMaterialService {
    void checkCommercePostParams(HashMap<String, String> map);

    void cleanCommerceMaterial();

    void fillOriginalCommerceMaterial(InterfaceC762820TpN interfaceC762820TpN);

    boolean isMaterialToastDebugEnable();

    void onDraftRecover();

    void onDraftStart();

    void onMaterialChangedByUser(CommerceMaterialType commerceMaterialType, String str);

    void onPageReady(CommercePostStage commercePostStage, InterfaceC762820TpN interfaceC762820TpN);

    void setCommerceMaterialMonitorParams(C199I c199i);

    void setMaterialToastDebugEnable(boolean z);
}
