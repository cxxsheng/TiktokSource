package com.ss.android.ugc.aweme.innerpush.manager.evade;

import X.C440180H7t;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.innerpush.ab.InnerPushEvadeSetting;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushExemptInfo;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushTemplateInfo;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushLog2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class BannerEvadeChecker {
    public static final BannerEvadeChecker INSTANCE = new BannerEvadeChecker();
    public static final DefaultEvadeSceneMap evadeSceneMap = new DefaultEvadeSceneMap();

    private final CheckResult checkLocalGlobal() {
        if (!C440180H7t.LIZJ()) {
            InnerPushLog2.discard("EvadeChecker intercepted by not in main process", null);
            return new CheckResult(false, "main_process");
        }
        if (TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn()) {
            InnerPushLog2.discard("EvadeChecker intercepted by teen mode", null);
            return new CheckResult(false, "teen_mode");
        }
        return new CheckResult(true, "");
    }

    public final CheckResult shouldShow(InnerPushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        CheckResult checkResultCheckLocalGlobal = checkLocalGlobal();
        CheckResult checkResultCheckIMCOnlyShowPages = checkIMCOnlyShowPages(message);
        return checkResultCheckLocalGlobal.and(checkResultCheckIMCOnlyShowPages).and(checkSettingPolicy(message));
    }

    private final CheckResult checkIMCOnlyShowPages(InnerPushMessage innerPushMessage) {
        InnerPushExemptInfo exemptInfo;
        String[] canShowPages;
        InnerPushTemplateInfo templateInfo = innerPushMessage.getTemplateInfo();
        if (templateInfo != null && (exemptInfo = templateInfo.getExemptInfo()) != null && (canShowPages = exemptInfo.getCanShowPages()) != null) {
            if (canShowPages.length == 0) {
                return new CheckResult(true, "");
            }
            for (String str : canShowPages) {
                if (evadeSceneMap.checkScene(str)) {
                    return new CheckResult(true, "");
                }
            }
            InnerPushLog2.discard("EvadeChecker intercepted by imc only show rule", InnerPushLog2.INSTANCE.getPushSimpleInfo(innerPushMessage, null));
            return new CheckResult(false, "only_scene");
        }
        return new CheckResult(true, "");
    }

    private final CheckResult checkSettingPolicy(InnerPushMessage innerPushMessage) {
        ArrayList<String> evadeList = InnerPushEvadeSetting.INSTANCE.getEvadeList();
        if (evadeList != null) {
            Iterator<String> it = evadeList.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (evadeSceneMap.checkScene(next) && !INSTANCE.shouldExempt(innerPushMessage, next)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("EvadeChecker intercepted by global setting scene: ");
                    sb.append(next);
                    InnerPushLog2.discard(StringBuilderCache.release(sb), InnerPushLog2.INSTANCE.getPushSimpleInfo(innerPushMessage, null));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("imc_scene_");
                    sb2.append(next);
                    return new CheckResult(false, StringBuilderCache.release(sb2));
                }
            }
        }
        return new CheckResult(true, "");
    }

    private final boolean shouldExempt(InnerPushMessage innerPushMessage, String str) {
        InnerPushExemptInfo exemptInfo;
        String[] exemptPages;
        InnerPushTemplateInfo templateInfo = innerPushMessage.getTemplateInfo();
        if (templateInfo == null || (exemptInfo = templateInfo.getExemptInfo()) == null || (exemptPages = exemptInfo.getExemptPages()) == null || exemptPages.length == 0) {
            return false;
        }
        return ArraysKt___ArraysKt.contains(exemptPages, str);
    }
}
