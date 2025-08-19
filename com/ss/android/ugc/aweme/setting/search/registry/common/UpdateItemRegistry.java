package com.ss.android.ugc.aweme.setting.search.registry.common;

import X.AbstractC762602rd;
import X.C03BS;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.update.HomePageSideBarShowUpdateDotAB;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class UpdateItemRegistry extends AbstractC762602rd {
    public static volatile UpdateItemRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static UpdateItemRegistry LJI() {
        if (LJ == null) {
            synchronized (UpdateItemRegistry.class) {
                if (LJ == null) {
                    LJ = new UpdateItemRegistry();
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

    public UpdateItemRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f11135d);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "update_item";
        this.LIZLLL = title;
    }

    @Override // X.AbstractC761402rR, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        boolean z;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (!appContextManager.isPreinstall() && !appContextManager.isDouyinOS() && !HomePageSideBarShowUpdateDotAB.LIZ()) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }
}
