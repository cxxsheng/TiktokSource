package com.ss.android.ugc.aweme.im.business.chat.platform;

import X.C1723750uqg;
import X.C1726380uuv;
import Y.ACallableS127S0200000_34;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPlatformConfSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.pluspanel.ConfType;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.pluspanel.ImPlatformConf;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ServiceComponentConf;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ServiceComponentSingleConf;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class PlatformConfManager {
    public static final ConcurrentHashMap<String, ImPlatformConf> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Boolean> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, ServiceComponentConf> LIZJ = new ConcurrentHashMap<>();

    public static void LIZ(SessionInfo sessionInfo, Function1 callback) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ImTask.callInBackground("getMenuConfigData", new ACallableS127S0200000_34(new C1723750uqg(sessionInfo), new ALambdaS507S0200000_34(sessionInfo, (SessionInfo) callback, (Function1<? super ServiceComponentConf, Unit>) 83), 21));
    }

    public static boolean LIZIZ(int i, String conversationId) {
        List<C1726380uuv> menuItemList;
        long menuConfInterval;
        List<ServiceComponentSingleConf> listLIZLLL;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(conversationId);
        sb.append('_');
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        ImPlatformConf imPlatformConf = LIZ.get(strRelease);
        Boolean bool = LIZIZ.get(strRelease);
        long jLongValue = 0;
        if (i == ConfType.MENU_NEW.getType()) {
            ServiceComponentConf serviceComponentConf = LIZJ.get(strRelease);
            if (serviceComponentConf == null || (listLIZLLL = serviceComponentConf.LIZLLL()) == null || listLIZLLL.isEmpty() || bool == null || !bool.booleanValue()) {
                return false;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long lLJ = serviceComponentConf.LJ();
            if (lLJ != null) {
                jLongValue = lLJ.longValue();
            }
            if (jCurrentTimeMillis - jLongValue < ImPlatformConfSettings.LIZ().getMenuConfInterval()) {
                return true;
            }
            return false;
        }
        if (imPlatformConf == null || (menuItemList = imPlatformConf.getMenuItemList()) == null || menuItemList.isEmpty() || bool == null || !bool.booleanValue()) {
            return false;
        }
        if (i == ConfType.PANEL.getType()) {
            menuConfInterval = ImPlatformConfSettings.LIZ().getConvConfInterval();
        } else if (i == ConfType.MENU.getType()) {
            menuConfInterval = ImPlatformConfSettings.LIZ().getMenuConfInterval();
        } else {
            menuConfInterval = 21600000;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        Long lastUpdateTime = imPlatformConf.getLastUpdateTime();
        if (lastUpdateTime != null) {
            jLongValue = lastUpdateTime.longValue();
        }
        if (jCurrentTimeMillis2 - jLongValue < menuConfInterval) {
            return true;
        }
        return false;
    }
}
