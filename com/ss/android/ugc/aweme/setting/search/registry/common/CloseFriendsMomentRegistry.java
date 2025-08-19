package com.ss.android.ugc.aweme.setting.search.registry.common;

import X.AbstractC761502rS;
import X.C194921117s;
import X.C1ISK;
import X.InterfaceC1658650t9g;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.im.IMProxy;

/* loaded from: classes24.dex */
public final class CloseFriendsMomentRegistry extends AbstractC761502rS {
    public static volatile CloseFriendsMomentRegistry LJ;
    public final String LIZJ = "close_friends_moment_in_common";
    public final String LIZLLL = "close_friends_moment";

    public static CloseFriendsMomentRegistry LJI() {
        if (LJ == null) {
            synchronized (CloseFriendsMomentRegistry.class) {
                if (LJ == null) {
                    LJ = new CloseFriendsMomentRegistry();
                }
            }
        }
        return LJ;
    }

    @Override // X.AbstractC761402rR, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LIZLLL() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // X.AbstractC761402rR, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if (C194921117s.LIZIZ.isExperimentOn()) {
            IMProxy.get().getExperimentService().LJIIJ();
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        InterfaceC1658650t9g interfaceC1658650t9gLJIILIIL = C1ISK.LIZIZ.LJIILIIL();
        BrandService brandService = BrandService.INSTANCE;
        brandService.getClass();
        String string = brandService.getString(R.string.__res_0x7f117b92, BrandService.LIZIZ);
        if (interfaceC1658650t9gLJIILIIL != null) {
            return interfaceC1658650t9gLJIILIIL.LIZJ(string);
        }
        return string;
    }
}
