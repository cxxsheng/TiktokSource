package com.ss.android.ugc.aweme.setting.search.registry.common;

import X.C03BP;
import X.C03BS;
import X.C1516605px;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class SettingManageChapterAIShowDirectlyRegistry extends C03BP {
    public static volatile SettingManageChapterAIShowDirectlyRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static SettingManageChapterAIShowDirectlyRegistry LJI() {
        if (LJ == null) {
            synchronized (SettingManageChapterAIShowDirectlyRegistry.class) {
                if (LJ == null) {
                    LJ = new SettingManageChapterAIShowDirectlyRegistry();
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

    public SettingManageChapterAIShowDirectlyRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117f96);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "manage_video_chapter_ai_show_directly";
        this.LIZLLL = title;
    }

    @Override // X.C03BP, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if (IExternalService.Companion.getOrNull() != null && C1516605px.LIZ()) {
            return true;
        }
        return false;
    }
}
