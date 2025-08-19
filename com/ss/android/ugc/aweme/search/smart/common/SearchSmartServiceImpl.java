package com.ss.android.ugc.aweme.search.smart.common;

import X.C519701tY;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.search.smart.api.ISearchFeatureCenterManager;
import com.ss.android.ugc.aweme.search.smart.api.ISearchSmartService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchSmartServiceImpl implements ISearchSmartService {
    public static volatile SearchSmartServiceImpl LIZ;

    public static SearchSmartServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (SearchSmartServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SearchSmartServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static ISearchSmartService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchSmartService.class, false);
        if (serviceFromMap != null) {
            return (ISearchSmartService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.search.smart.api.ISearchSmartService
    public final ISearchFeatureCenterManager getSearchFeatureCenterManager(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        return (C519701tY) ViewModelProviders.of(fragmentActivity).get(C519701tY.class);
    }
}
