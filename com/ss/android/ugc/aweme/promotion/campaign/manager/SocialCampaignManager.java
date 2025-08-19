package com.ss.android.ugc.aweme.promotion.campaign.manager;

import X.C010U;
import X.C1105550ela;
import X.C1105690elo;
import X.C1105700elp;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.promotion.api.campaign.service.ISocialCampaignManager;
import com.ss.android.ugc.aweme.promotion.campaign.task.AbsSocialCampaignTask;
import com.ss.android.ugc.aweme.promotion.campaign.task.PublishTask;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.AFLambdaS438S0000000_25;
import kotlin.jvm.internal.ALambdaS76S1000000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public final class SocialCampaignManager implements ISocialCampaignManager {
    public static final SocialCampaignManager LIZ = new SocialCampaignManager();
    public static final Set<AbsSocialCampaignTask> LIZIZ = new LinkedHashSet();
    public static final Map<String, String> LIZJ = new LinkedHashMap();
    public static final Map<String, String> LIZLLL = new LinkedHashMap();
    public static String LJ;

    @Override // com.ss.android.ugc.aweme.promotion.api.campaign.service.ISocialCampaignManager
    public final String LIZLLL() {
        String str = LJ;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.promotion.api.campaign.service.ISocialCampaignManager
    public final void LIZIZ(String buriedInfo) {
        Intrinsics.checkNotNullParameter(buriedInfo, "buriedInfo");
        LIZLLL.put("f2f_activity_follow", buriedInfo);
    }

    public static void LJI(String activityId) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        CollectionsKt__MutableCollectionsKt.removeAll(LIZIZ, new ALambdaS76S1000000_25(activityId, 6));
    }

    @Override // com.ss.android.ugc.aweme.promotion.api.campaign.service.ISocialCampaignManager
    public final boolean LIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isSocialCampaignPublishTask: activityVideoType=");
        sb.append(i);
        C1105550ela.LIZ(StringBuilderCache.release(sb));
        int[] iArr = C010U.LIZ;
        try {
            int[] iArr2 = (int[]) SettingsManager.getInstance().getValueSafely("social_campaign_publish_task_activity_video_type_array", int[].class, iArr);
            if (iArr2 != null) {
                iArr = iArr2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro17.cam.ta.soc33", "gtyar", "java/lang/Exception", ProfileManager.VERSION);
        }
        return ArraysKt___ArraysKt.contains(iArr, i);
    }

    @Override // com.ss.android.ugc.aweme.promotion.api.campaign.service.ISocialCampaignManager
    public final void LIZJ(Bundle bundle) {
        String string;
        C1105700elp c1105700elpLIZ;
        if (bundle == null || (c1105700elpLIZ = C1105690elo.LIZ(bundle)) == null || c1105700elpLIZ.LIZ.length() <= 0 || c1105700elpLIZ.LIZIZ.length() <= 0 || c1105700elpLIZ.LIZJ.length() <= 0 || (string = bundle.getString("enter_from")) == null) {
            string = "";
        }
        LJ = string;
    }

    @Override // com.ss.android.ugc.aweme.promotion.api.campaign.service.ISocialCampaignManager
    public final String getEnterFrom(Bundle bundle) {
        String string;
        if (bundle == null || (string = bundle.getString(MiPushMessage.KEY_TOPIC)) == null || StringsKt__StringsKt.isBlank(string)) {
            return null;
        }
        Iterator<AbsSocialCampaignTask> it = LIZIZ.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(string, it.next().a.LIZIZ)) {
                return (String) ((LinkedHashMap) LIZJ).get(string);
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.promotion.api.campaign.service.ISocialCampaignManager
    public final void LJFF(Bundle bundle) {
        AbsSocialCampaignTask next;
        if (bundle == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finishTask: bundle=");
        sb.append(bundle);
        C1105550ela.LIZ(StringBuilderCache.release(sb));
        if (bundle.getInt("activity_video_type", -1) != -1) {
            PublishTask.LIZ(bundle);
            return;
        }
        String string = bundle.getString(MiPushMessage.KEY_TOPIC);
        if (string != null && !StringsKt__StringsKt.isBlank(string)) {
            Iterator<AbsSocialCampaignTask> it = LIZIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next.a.LIZIZ, string)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            AbsSocialCampaignTask absSocialCampaignTask = next;
            if (absSocialCampaignTask == null) {
                return;
            }
            absSocialCampaignTask.LIZIZ(bundle, AFLambdaS438S0000000_25.get$arr$(15), new ALambdaS856S0100000_25(absSocialCampaignTask, 286));
        }
    }

    @Override // com.ss.android.ugc.aweme.promotion.api.campaign.service.ISocialCampaignManager
    public final boolean isTaskActive(Bundle bundle) {
        int i;
        if (bundle == null) {
            return false;
        }
        if (bundle.getInt("activity_video_type", -1) != -1) {
            int i2 = bundle.getInt("activity_video_type", -1);
            if (i2 == -1 || (i = PublishTask.LIZIZ(i2).getInt("activity_video_type", -1)) == -1 || i != i2) {
                return false;
            }
            return true;
        }
        Iterator<AbsSocialCampaignTask> it = LIZIZ.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().a.LIZIZ, bundle.getString(MiPushMessage.KEY_TOPIC))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.promotion.api.campaign.service.ISocialCampaignManager
    public final void initTask(Bundle bundle, Map<String, String> map) {
        LJ(bundle, null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:66:0x013b  */
    @Override // com.ss.android.ugc.aweme.promotion.api.campaign.service.ISocialCampaignManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(android.os.Bundle r8, final androidx.lifecycle.LifecycleOwner r9) {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.promotion.campaign.manager.SocialCampaignManager.LJ(android.os.Bundle, androidx.lifecycle.LifecycleOwner):void");
    }
}
