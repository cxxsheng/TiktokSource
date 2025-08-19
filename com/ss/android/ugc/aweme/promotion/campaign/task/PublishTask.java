package com.ss.android.ugc.aweme.promotion.campaign.task;

import X.C1105550ela;
import X.C1105660ell;
import android.os.Bundle;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.promotion.campaign.task.AbsSocialCampaignTask;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS438S0000000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public final class PublishTask {
    public static final List<String> LIZ = new ArrayList();

    public static Keva LIZIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("social_campaign_publish_task_");
        sb.append(i);
        sb.append('_');
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }

    public static void LIZ(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        int i = bundle.getInt("activity_video_type", -1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishTask.finishTask: bundleType=");
        sb.append(i);
        C1105550ela.LIZ(StringBuilderCache.release(sb));
        if (i == -1) {
            return;
        }
        String string = bundle.getString(MiPushMessage.KEY_TOPIC);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("PublishTask.finishTask: bundleTopic=");
        sb2.append(string);
        C1105550ela.LIZ(StringBuilderCache.release(sb2));
        if (string != null && !StringsKt__StringsKt.isBlank(string)) {
            String string2 = bundle.getString("item_id");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("PublishTask.finishTask: itemId=");
            sb3.append(string2);
            C1105550ela.LIZ(StringBuilderCache.release(sb3));
            if (string2 != null && !StringsKt__StringsKt.isBlank(string2)) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("PublishTask.finishTask: mRequestedItemIds=");
                List<String> list = LIZ;
                sb4.append(list);
                C1105550ela.LIZ(StringBuilderCache.release(sb4));
                ArrayList arrayList = (ArrayList) list;
                if (arrayList.contains(string2)) {
                    return;
                }
                arrayList.add(string2);
                Keva kevaLIZIZ = LIZIZ(i);
                boolean z = bundle.getBoolean("no_dialog", false);
                String string3 = kevaLIZIZ.getString("activity_id", "");
                String string4 = kevaLIZIZ.getString(MiPushMessage.KEY_TOPIC, "");
                String string5 = kevaLIZIZ.getString("task_token", "");
                int i2 = kevaLIZIZ.getInt("activity_video_type", -1);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("PublishTask.finishTask: activityId=");
                sb5.append(string3);
                sb5.append(", topic=");
                sb5.append(string4);
                sb5.append(", taskToken=");
                sb5.append(string5);
                sb5.append(", activityVideoType=");
                sb5.append(i2);
                C1105550ela.LIZ(StringBuilderCache.release(sb5));
                if (string3 != null && !StringsKt__StringsKt.isBlank(string3) && string4 != null && !StringsKt__StringsKt.isBlank(string4) && Intrinsics.areEqual(string4, string) && string5 != null && !StringsKt__StringsKt.isBlank(string5) && i2 != -1 && i2 == i) {
                    C1105660ell c1105660ell = new C1105660ell();
                    c1105660ell.LIZ = string3;
                    c1105660ell.LIZIZ = string4;
                    c1105660ell.LIZJ = string5;
                    c1105660ell.LJFF = string2;
                    c1105660ell.LJIIIZ = z;
                    AbsSocialCampaignTask.Companion.LIZ(c1105660ell.LIZ(), new ALambdaS856S0100000_25(kevaLIZIZ, 289), AFLambdaS438S0000000_25.get$arr$(14), null, true);
                }
            }
        }
    }
}
