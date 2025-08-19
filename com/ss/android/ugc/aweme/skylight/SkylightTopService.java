package com.ss.android.ugc.aweme.skylight;

import X.C1IJ9;
import X.C2183751ARu;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class SkylightTopService implements ISkylightTopService {
    public static final SkylightTopService INSTANCE = new SkylightTopService();
    public final /* synthetic */ ISkylightTopService LIZ;

    @Override // com.ss.android.ugc.aweme.skylight.ISkylightTopService
    public final C1IJ9 LIZ(String tabId, C2183751ARu params) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(params, "params");
        return this.LIZ.LIZ(tabId, params);
    }

    @Override // com.ss.android.ugc.aweme.skylight.ISkylightTopService
    public boolean isSkylightShowing(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return this.LIZ.isSkylightShowing(tabId);
    }

    public SkylightTopService() {
        ISkylightTopService iSkylightTopServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISkylightTopService.class, false);
        if (serviceFromMap != null) {
            iSkylightTopServiceLIZIZ = (ISkylightTopService) serviceFromMap;
        } else {
            iSkylightTopServiceLIZIZ = SkylightTopServiceImpl.LIZIZ();
        }
        this.LIZ = iSkylightTopServiceLIZIZ;
    }
}
