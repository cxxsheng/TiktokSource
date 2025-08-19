package com.ss.android.ugc.aweme.homepage.ui.view.dot;

import com.ss.android.ugc.aweme.main.dot.IHomepageDotService;

/* loaded from: classes12.dex */
public final class HomepageDotServiceImp implements IHomepageDotService {
    public static volatile HomepageDotServiceImp LIZ;

    public static HomepageDotServiceImp LIZIZ() {
        if (LIZ == null) {
            synchronized (HomepageDotServiceImp.class) {
                if (LIZ == null) {
                    LIZ = new HomepageDotServiceImp();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.main.dot.IHomepageDotService
    public final void LIZ() {
    }
}
