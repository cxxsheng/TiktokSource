package com.ss.android.ugc.aweme.setting.search.registry;

import X.C03BL;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LogoutRegistry extends C03BL {
    public static volatile LogoutRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static LogoutRegistry LJI() {
        if (LJ == null) {
            synchronized (LogoutRegistry.class) {
                if (LJ == null) {
                    LJ = new LogoutRegistry();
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

    public LogoutRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f1154db);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "logout";
        this.LIZLLL = title;
    }
}
