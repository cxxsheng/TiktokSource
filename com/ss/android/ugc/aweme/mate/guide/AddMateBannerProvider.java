package com.ss.android.ugc.aweme.mate.guide;

import X.C11B6;
import X.C11BC;
import X.C11BD;
import X.C19362310iI;
import X.C1DCZ;
import android.content.Context;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class AddMateBannerProvider implements ISocialTipBannerProvider {
    public static AddMateBannerProvider LIZJ() {
        return new AddMateBannerProvider();
    }

    @Override // com.ss.android.ugc.aweme.mate.guide.ISocialTipBannerProvider
    public final SocialTipBannerProviderPriority getPriority() {
        return SocialTipBannerProviderPriority.AddMateBanner;
    }

    @Override // com.ss.android.ugc.aweme.mate.guide.ISocialTipBannerProvider
    public final boolean LIZ(AddMateBannerScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!C19362310iI.LIZIZ.LJIIIIZZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(scene);
            sb.append(" not allow show, story2.0 exp");
            RelationLog.i("add_mate_banner", StringBuilderCache.release(sb));
            return false;
        }
        if (scene == AddMateBannerScene.STORY_TAB && (!ABManager.getInstance().getBooleanValue(true, "story_tab_mate_banner_enable", 31744, false) || PrivacyPermissionService.LIZIZ.LJJ())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(scene);
            sb2.append(" not allow show, scene exp");
            RelationLog.i("add_mate_banner", StringBuilderCache.release(sb2));
            return false;
        }
        C11BD c11bd = (C11BD) AddMateBannerSettings.LIZ.getValue();
        if (c11bd == null) {
            c11bd = (C11BD) AddMateBannerSettings.LIZIZ.getValue();
        }
        int iIntValue = ((Number) C1DCZ.LIZIZ.LIZLLL().LJ("mate_banner").value()).intValue();
        if (iIntValue > c11bd.LIZIZ()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(scene);
            sb3.append(" not allow show, mateCount:");
            sb3.append(iIntValue);
            C11BC.LIZIZ(StringBuilderCache.release(sb3));
            return false;
        }
        int i = C11BC.LIZ().getInt(C11BC.LIZJ("show_count", scene), 0);
        if (i >= c11bd.LIZJ()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(scene);
            sb4.append(" not allow show, showCount:");
            sb4.append(i);
            C11BC.LIZIZ(StringBuilderCache.release(sb4));
            return false;
        }
        int i2 = C11BC.LIZ().getInt(C11BC.LIZJ("close_count", scene), 0);
        if (i2 >= 1) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(scene);
            sb5.append(" not allow show, closeCount:");
            sb5.append(i2);
            C11BC.LIZIZ(StringBuilderCache.release(sb5));
            return false;
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(scene);
        sb6.append(" allow show, showCount:");
        sb6.append(i);
        sb6.append(", closeCount:");
        sb6.append(i2);
        C11BC.LIZIZ(StringBuilderCache.release(sb6));
        return true;
    }

    @Override // com.ss.android.ugc.aweme.mate.guide.ISocialTipBannerProvider
    public final C11B6 LIZIZ(Context context, AddMateBannerScene scene) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
        AddMateBanner addMateBanner = new AddMateBanner(context);
        addMateBanner.setAddScene(scene);
        return addMateBanner;
    }
}
