package com.ss.android.ugc.aweme.setting.search.registry;

import X.C03BL;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class OpenSourceRegistry extends C03BL {
    public static volatile OpenSourceRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static OpenSourceRegistry LJI() {
        if (LJ == null) {
            synchronized (OpenSourceRegistry.class) {
                if (LJ == null) {
                    LJ = new OpenSourceRegistry();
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

    public OpenSourceRegistry() {
        String title = C03BS.LIZ(R.string.open_source_declare);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "open_source";
        this.LIZLLL = title;
    }
}
