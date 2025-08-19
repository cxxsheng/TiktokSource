package com.ss.android.ugc.aweme.promotion.campaign.impl;

import X.InterfaceC1105610elg;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.promotion.api.campaign.service.ISocialCampaignManager;
import com.ss.android.ugc.aweme.promotion.api.campaign.service.ISocialCampaignService;
import com.ss.android.ugc.aweme.promotion.campaign.manager.SocialCampaignManager;
import com.ss.android.ugc.aweme.promotion.campaign.task.SwitchOnOuterPushTask;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class SocialCampaignServiceImpl implements ISocialCampaignService {
    public static volatile SocialCampaignServiceImpl LIZ;

    public static SocialCampaignServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (SocialCampaignServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SocialCampaignServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.promotion.api.campaign.service.ISocialCampaignService
    public final void LIZ() {
        SwitchOnOuterPushTask.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.promotion.api.campaign.service.ISocialCampaignService
    public final InterfaceC1105610elg LIZIZ() {
        return new InterfaceC1105610elg() { // from class: X.0elh
            public static WeakReference<Activity> LIZIZ;

            @Override // X.InterfaceC1105610elg
            public final Activity LIZ() {
                Activity activity;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getCampaignContainer: container=");
                WeakReference<Activity> weakReference = LIZIZ;
                if (weakReference != null) {
                    activity = weakReference.get();
                } else {
                    activity = null;
                }
                sb.append(activity);
                C1105550ela.LIZ(StringBuilderCache.release(sb));
                WeakReference<Activity> weakReference2 = LIZIZ;
                if (weakReference2 == null) {
                    return null;
                }
                return weakReference2.get();
            }

            @Override // X.InterfaceC1105610elg
            public final void LIZIZ(Activity activity) {
                Activity activity2;
                Intrinsics.checkNotNullParameter(activity, "activity");
                LIZIZ = new WeakReference<>(activity);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initTask: valid container=");
                WeakReference<Activity> weakReference = LIZIZ;
                if (weakReference != null) {
                    activity2 = weakReference.get();
                } else {
                    activity2 = null;
                }
                sb.append(activity2);
                C1105550ela.LIZ(StringBuilderCache.release(sb));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.promotion.api.campaign.service.ISocialCampaignService
    public final ISocialCampaignManager getSocialCampaignManager() {
        return SocialCampaignManager.LIZ;
    }
}
