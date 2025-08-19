package com.ss.android.ugc.aweme.setting.search.registry.common;

import X.AbstractC761502rS;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class WorksTitleSupportSearchOutRegistry extends AbstractC761502rS {
    public static volatile WorksTitleSupportSearchOutRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static WorksTitleSupportSearchOutRegistry LJI() {
        if (LJ == null) {
            synchronized (WorksTitleSupportSearchOutRegistry.class) {
                if (LJ == null) {
                    LJ = new WorksTitleSupportSearchOutRegistry();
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

    public WorksTitleSupportSearchOutRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117fb2);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "works_title_support_search_out";
        this.LIZLLL = title;
    }
}
