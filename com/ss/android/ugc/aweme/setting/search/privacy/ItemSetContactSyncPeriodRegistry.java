package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC759402r7;
import X.C03BS;
import X.C19343610fH;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ItemSetContactSyncPeriodRegistry extends AbstractC759402r7 {
    public static volatile ItemSetContactSyncPeriodRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static ItemSetContactSyncPeriodRegistry LJI() {
        if (LJ == null) {
            synchronized (ItemSetContactSyncPeriodRegistry.class) {
                if (LJ == null) {
                    LJ = new ItemSetContactSyncPeriodRegistry();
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

    public ItemSetContactSyncPeriodRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117de4);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "item_set_contact_sync_period";
        this.LIZLLL = title;
    }

    @Override // X.AbstractC759402r7, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        C19343610fH c19343610fH = C19343610fH.LIZIZ;
        boolean zLIZJ = c19343610fH.LIZLLL().LIZLLL().LIZJ();
        if (c19343610fH.LIZIZ().LIZ() && !zLIZJ) {
            return true;
        }
        return false;
    }
}
