package com.ss.android.ugc.aweme.setting.search.registry.common;

import X.C03BP;
import X.C03BS;
import X.C19UD;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class SettingManageChapterAIAutoApplyRegistry extends C03BP {
    public static volatile SettingManageChapterAIAutoApplyRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static SettingManageChapterAIAutoApplyRegistry LJI() {
        if (LJ == null) {
            synchronized (SettingManageChapterAIAutoApplyRegistry.class) {
                if (LJ == null) {
                    LJ = new SettingManageChapterAIAutoApplyRegistry();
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

    public SettingManageChapterAIAutoApplyRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117f95);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "manage_video_chapter_ai_auto_apply";
        this.LIZLLL = title;
    }

    @Override // X.C03BP, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if (IExternalService.Companion.getOrNull() != null) {
            C19UD.LIZ.getClass();
            if (C19UD.LIZJ()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
