package com.ss.android.ugc.aweme.social.camera.publish.basic;

import X.C0TC6;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.publishcheck.publicationexamine.PublicationExamineController;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.utils.SocialLog;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS39S1400000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class QuickStoryPublishManager {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(FragmentActivity fragmentActivity, Intent intent, IAVPublishService.QuickPublishFrom quickPublishFrom, String enterFrom) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(quickPublishFrom, "quickPublishFrom");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("infiniQuickPublish enterFrom:");
        sb.append(enterFrom);
        C0TC6.LIZ(StringBuilderCache.release(sb));
        if (fragmentActivity == null) {
            SocialLog.LIZ.LIZIZ("SOCIAL_PUBLISH", "activity is null");
            return;
        }
        CreationData creationData = (CreationData) intent.getParcelableExtra("extra_infini_publish_args");
        if (creationData == null) {
            SocialLog.LIZ.LIZIZ("SOCIAL_PUBLISH", "creationData is null");
        } else {
            PublicationExamineController.LIZIZ(fragmentActivity, creationData, true, new ALambdaS39S1400000_18(fragmentActivity, intent, creationData, quickPublishFrom, enterFrom, 0), AFLambdaS316S0000000_18.get$arr$(481));
        }
    }
}
