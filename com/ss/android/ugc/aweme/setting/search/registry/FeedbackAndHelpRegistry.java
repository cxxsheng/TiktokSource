package com.ss.android.ugc.aweme.setting.search.registry;

import X.C03BL;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedbackAndHelpRegistry extends C03BL {
    public static volatile FeedbackAndHelpRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static FeedbackAndHelpRegistry LJI() {
        if (LJ == null) {
            synchronized (FeedbackAndHelpRegistry.class) {
                if (LJ == null) {
                    LJ = new FeedbackAndHelpRegistry();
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

    public FeedbackAndHelpRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f113050);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "feedback_and_help";
        this.LIZLLL = title;
    }
}
