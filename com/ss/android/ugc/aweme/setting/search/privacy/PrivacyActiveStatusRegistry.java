package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760202rF;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PrivacyActiveStatusRegistry extends AbstractC760202rF {
    public static volatile PrivacyActiveStatusRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static PrivacyActiveStatusRegistry LJI() {
        if (LJ == null) {
            synchronized (PrivacyActiveStatusRegistry.class) {
                if (LJ == null) {
                    LJ = new PrivacyActiveStatusRegistry();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    public PrivacyActiveStatusRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117dfb);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "active_status";
        this.LIZLLL = title;
    }

    @Override // X.AbstractC760302rG, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        IExternalContactService contactService;
        IIMService iIMService = IMProxy.get();
        if (iIMService == null || (contactService = iIMService.getContactService()) == null) {
            return false;
        }
        contactService.LJJJJZ();
        return true;
    }
}
