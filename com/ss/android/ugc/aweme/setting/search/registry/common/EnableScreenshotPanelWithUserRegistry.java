package com.ss.android.ugc.aweme.setting.search.registry.common;

import X.AbstractC761502rS;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.screenshot_panel.config.ScreenshotPanelWithUserExperiment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class EnableScreenshotPanelWithUserRegistry extends AbstractC761502rS {
    public static volatile EnableScreenshotPanelWithUserRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static EnableScreenshotPanelWithUserRegistry LJI() {
        if (LJ == null) {
            synchronized (EnableScreenshotPanelWithUserRegistry.class) {
                if (LJ == null) {
                    LJ = new EnableScreenshotPanelWithUserRegistry();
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

    @Override // X.AbstractC761402rR, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return ScreenshotPanelWithUserExperiment.LIZ();
    }

    public EnableScreenshotPanelWithUserRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117d9a);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "enable_screenshot_panel_with_user";
        this.LIZLLL = title;
    }
}
