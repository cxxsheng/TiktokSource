package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760202rF;
import X.C03BS;
import X.C8285035k;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MentionRegistry extends AbstractC760202rF {
    public static volatile MentionRegistry LJFF;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static MentionRegistry LJI() {
        if (LJFF == null) {
            synchronized (MentionRegistry.class) {
                if (LJFF == null) {
                    LJFF = new MentionRegistry();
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

    @Override // X.AbstractC760302rG, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return C8285035k.LIZ();
    }

    public MentionRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117d5c);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "mention";
        this.LIZLLL = title;
        this.LJ = "aweme://privacy/setting?sub_page=mention";
    }
}
