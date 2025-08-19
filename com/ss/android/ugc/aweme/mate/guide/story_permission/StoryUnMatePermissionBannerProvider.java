package com.ss.android.ugc.aweme.mate.guide.story_permission;

import X.C11B6;
import android.content.Context;
import com.ss.android.ugc.aweme.mate.guide.AddMateBannerScene;
import com.ss.android.ugc.aweme.mate.guide.ISocialTipBannerProvider;
import com.ss.android.ugc.aweme.mate.guide.SocialTipBannerProviderPriority;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class StoryUnMatePermissionBannerProvider implements ISocialTipBannerProvider {
    public static StoryUnMatePermissionBannerProvider LIZJ() {
        return new StoryUnMatePermissionBannerProvider();
    }

    @Override // com.ss.android.ugc.aweme.mate.guide.ISocialTipBannerProvider
    public final SocialTipBannerProviderPriority getPriority() {
        return SocialTipBannerProviderPriority.StoryUnMatePermissionBanner;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006d  */
    @Override // com.ss.android.ugc.aweme.mate.guide.ISocialTipBannerProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(com.ss.android.ugc.aweme.mate.guide.AddMateBannerScene r7) {
        /*
            r6 = this;
            java.lang.String r0 = "scene"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.ss.android.ugc.aweme.mate.guide.AddMateBannerScene r4 = com.ss.android.ugc.aweme.mate.guide.AddMateBannerScene.STORY_TAB
            r3 = 0
            if (r7 != r4) goto L6d
            X.10iI r0 = X.C19362310iI.LIZIZ
            boolean r0 = r0.LJIIIIZZ()
            r2 = 1
            if (r0 == 0) goto L6d
            X.1164 r0 = X.AnonymousClass1164.LIZIZ
            X.0W5j r0 = r0.LJIIJJI()
            boolean r0 = r0.LJFF()
            if (r0 == 0) goto L6d
            X.118W r0 = X.C118W.LIZIZ
            boolean r0 = r0.LJFF()
            if (r0 == 0) goto L6d
            com.bytedance.keva.Keva r1 = X.C11BA.LIZ()
            java.lang.String r0 = "is_publish_story"
            boolean r0 = r1.getBoolean(r0, r3)
            if (r0 == 0) goto L6d
            com.bytedance.keva.Keva r1 = X.C11BA.LIZ()
            java.lang.String r0 = "publish_permission_show_time"
            int r1 = r1.getInt(r0, r3)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.mate.guide.story_permission.StoryUnMatePermissionBannerConfigSettings.LIZ
            java.lang.Object r0 = r0.getValue()
            X.11B9 r0 = (X.C11B9) r0
            if (r0 != 0) goto L4f
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.mate.guide.story_permission.StoryUnMatePermissionBannerConfigSettings.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.11B9 r0 = (X.C11B9) r0
        L4f:
            int r0 = r0.LIZIZ()
            if (r1 >= r0) goto L6d
            com.bytedance.keva.Keva r1 = X.C11BA.LIZ()
            java.lang.String r0 = "publish_permission_close_time"
            boolean r0 = r1.getBoolean(r0, r3)
            if (r0 != 0) goto L6d
            com.bytedance.keva.Keva r1 = X.C11BA.LIZ()
            java.lang.String r0 = "publish_permission_set_to_mate"
            boolean r0 = r1.getBoolean(r0, r3)
            if (r0 == 0) goto L6e
        L6d:
            r2 = 0
        L6e:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r7)
            java.lang.String r0 = " StoryUnMatePermissionBanner need show= "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r5 = "add_mate_banner"
            com.ss.android.ugc.aweme.utils.RelationLog.i(r5, r0)
            if (r7 != r4) goto La4
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r0 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            boolean r0 = r0.LJJ()
            if (r0 == 0) goto La4
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r7)
            java.lang.String r0 = " StoryUnMatePermissionBanner not show for StoryAddFriendsPermissionExperiment"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.utils.RelationLog.i(r5, r0)
            return r3
        La4:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mate.guide.story_permission.StoryUnMatePermissionBannerProvider.LIZ(com.ss.android.ugc.aweme.mate.guide.AddMateBannerScene):boolean");
    }

    @Override // com.ss.android.ugc.aweme.mate.guide.ISocialTipBannerProvider
    public final C11B6 LIZIZ(Context context, AddMateBannerScene scene) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
        return new StoryUnMatePermissionBanner(context);
    }
}
