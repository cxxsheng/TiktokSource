package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760202rF;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.im.IMProxy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PrivacyPrivateMessagePermissionRegistry extends AbstractC760202rF {
    public static volatile PrivacyPrivateMessagePermissionRegistry LJFF;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static PrivacyPrivateMessagePermissionRegistry LJI() {
        if (LJFF == null) {
            synchronized (PrivacyPrivateMessagePermissionRegistry.class) {
                if (LJFF == null) {
                    LJFF = new PrivacyPrivateMessagePermissionRegistry();
                }
            }
        }
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // X.AbstractC760302rG, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getPageUrl() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    public PrivacyPrivateMessagePermissionRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117e27);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "private_message_permission";
        this.LIZLLL = title;
        this.LJ = "//setting/chat_permission";
    }

    @Override // X.AbstractC760302rG, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        Integer cache = SharePrefCache.inst().getCanIm().getCache();
        if (cache == null || cache.intValue() != 1 || IMProxy.get().isImReduction() || !ComplianceServiceProvider.parentalService().showChatLockEntrance()) {
            return false;
        }
        return true;
    }
}
