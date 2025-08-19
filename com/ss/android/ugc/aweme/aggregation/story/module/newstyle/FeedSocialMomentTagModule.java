package com.ss.android.ugc.aweme.aggregation.story.module.newstyle;

import X.C14L0;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.story.fusion.quick.StoryMomentTagModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedSocialMomentTagModule extends StoryMomentTagModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedSocialMomentTagModule";
    }

    public FeedSocialMomentTagModule() {
        super(-1);
    }

    @Override // com.ss.android.ugc.aweme.story.fusion.quick.StoryMomentTagModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C14L0.LIZ(context, R.layout.__res_0x7f0d08f1);
    }
}
