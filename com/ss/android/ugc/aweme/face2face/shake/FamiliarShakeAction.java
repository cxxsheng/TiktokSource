package com.ss.android.ugc.aweme.face2face.shake;

import X.C1465205hf;
import X.C2246911CqE;
import X.C2246941CqH;
import X.C2246981CqL;
import X.C3209016e;
import X.C997903oU;
import X.InterfaceC2247021CqP;
import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FamiliarShakeAction extends LocalBaseInnerPushHandler {
    public static long a;

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final String businessType() {
        return "SHAKE_TO_FIND_FRIENDS";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final String imcGroup() {
        return "local_trigger";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final String imcType() {
        return "shake_to_find_friends";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final long templateID() {
        return 19814L;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final String templateTag() {
        return "general";
    }

    public final boolean LJIIIIZZ() {
        Integer numLIZIZ;
        Activity currentActivity;
        List<String> listLIZIZ;
        Object next;
        List<String> listLIZ;
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        if (appMonitor.isAppBackground() || (numLIZIZ = C1465205hf.LIZLLL.LIZIZ(AccountProxyService.userService().getCurUserId())) == null || numLIZIZ.intValue() != 0 || (currentActivity = appMonitor.getCurrentActivity()) == null) {
            return false;
        }
        if (C3209016e.LIZ() != 1 || !FamiliarTabService.INSTANCE.baseService().LLIIL(currentActivity)) {
            if (C3209016e.LIZ() != 2) {
                return false;
            }
            List<InterfaceC2247021CqP> list = C2246941CqH.LIZ;
            Activity currentActivity2 = appMonitor.getCurrentActivity();
            ShakePushBlacklistSettings.LIZ.getClass();
            C2246911CqE c2246911CqE = (C2246911CqE) ShakePushBlacklistSettings.LIZJ.getValue();
            if (c2246911CqE == null || (listLIZIZ = c2246911CqE.LIZIZ()) == null) {
                listLIZIZ = (List) FamiliarShakeBlackListConst.LIZ.getValue();
            }
            Iterator<T> it = C2246941CqH.LIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    InterfaceC2247021CqP interfaceC2247021CqP = (InterfaceC2247021CqP) next;
                    if (listLIZIZ.contains(interfaceC2247021CqP.LIZJ()) && interfaceC2247021CqP.LIZIZ(currentActivity2)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            InterfaceC2247021CqP interfaceC2247021CqP2 = (InterfaceC2247021CqP) next;
            if (interfaceC2247021CqP2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isDisallowShakePush, ");
                sb.append(interfaceC2247021CqP2.LIZJ());
                String msg = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(msg, "msg");
                ALog.i("f2f_logger", msg);
                return false;
            }
            ShakePushBlacklistSettings.LIZ.getClass();
            C2246911CqE c2246911CqE2 = (C2246911CqE) ShakePushBlacklistSettings.LIZJ.getValue();
            if (c2246911CqE2 == null || (listLIZ = c2246911CqE2.LIZ()) == null) {
                listLIZ = (List) FamiliarShakeBlackListConst.LIZIZ.getValue();
            }
            if (currentActivity2 != null && listLIZ.contains(currentActivity2.getClass().getName())) {
                return false;
            }
        }
        return true;
    }

    public final void LJIIIZ(Activity activity) {
        InnerPushPriority innerPushPriority = InnerPushPriority.PriorityMax;
        BannerWindowConfig bannerWindowConfig = new BannerWindowConfig(new FamiliarShakeBanner(this, C997903oU.LIZ(activity)), new BannerInfo(), "SHAKE_TO_FIND_FRIENDS");
        bannerWindowConfig.setShowDuration((int) TimeUnit.SECONDS.toMillis(5L));
        String strAddInnerPushRequest = addInnerPushRequest(new InnerPushRequest("SHAKE_TO_FIND_FRIENDS", innerPushPriority, bannerWindowConfig, KickInnerPushPolicy.KickLowPriorityPush, null, new ALambdaS879S0100000_48(this, 96)));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showInnerPush requestId ");
        sb.append(strAddInnerPushRequest);
        C2246981CqL.LIZ(StringBuilderCache.release(sb));
    }
}
