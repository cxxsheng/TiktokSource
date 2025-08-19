package com.ss.android.ugc.aweme.im.share.impl;

import X.C098S;
import X.C1082780eAr;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMSharePanelListRefactorExp;
import com.ss.android.ugc.aweme.im.sdk.share.utils.IIMSharePanelRemoveRecoverApi;
import com.ss.android.ugc.aweme.im.share.sharelist.data.UpdateContactHelper;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes45.dex */
public final class IMSharePanelRemoveRecoverImpl implements IIMSharePanelRemoveRecoverApi {
    public static volatile IMSharePanelRemoveRecoverImpl LIZ;

    public static IMSharePanelRemoveRecoverImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (IMSharePanelRemoveRecoverImpl.class) {
                if (LIZ == null) {
                    LIZ = new IMSharePanelRemoveRecoverImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.utils.IIMSharePanelRemoveRecoverApi
    public final void LIZ(List<C1082780eAr> list) {
        IMSharePanelListRefactorExp.LIZ.getClass();
        if (C098S.LIZ(Boolean.valueOf(IMSharePanelListRefactorExp.LIZ()))) {
            return;
        }
        if (list == null) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        UpdateContactHelper.LIZJ(list);
    }
}
