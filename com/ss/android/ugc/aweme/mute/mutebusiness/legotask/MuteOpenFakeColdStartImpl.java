package com.ss.android.ugc.aweme.mute.mutebusiness.legotask;

import X.C0HU0;
import X.C2249931Cv6;
import X.C2249941Cv7;
import X.InterfaceC1659530tB6;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.mute.mutebusiness.ui.muteguide.MuteInnerPushManager;
import com.ss.android.ugc.aweme.mute.mutebusiness.utils.MuteStoreUtils;
import com.ss.android.ugc.aweme.resume.AppFakeColdStartService;
import com.ss.ttvideoengine.TTVideoEngine;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MuteOpenFakeColdStartImpl implements AppFakeColdStartService {
    public static volatile MuteOpenFakeColdStartImpl LIZ;

    public static MuteOpenFakeColdStartImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (MuteOpenFakeColdStartImpl.class) {
                if (LIZ == null) {
                    LIZ = new MuteOpenFakeColdStartImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.resume.AppFakeColdStartService
    public final void LIZ(InterfaceC1659530tB6 feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Context contextP = feedContext.getContextP();
        if (contextP == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("App fake cold start and experiment open status is ");
        sb.append(C0HU0.LIZ);
        ALog.i("mute_open_douyin", StringBuilderCache.release(sb));
        if (C2249931Cv6.LIZ(contextP)) {
            if (MuteStoreUtils.LIZIZ(AccountProxyService.userService().getCurUserId()) == 1) {
                ALog.i("mute_open_douyin", "mute open douyin in fake cold start");
                C2249941Cv7 c2249941Cv7 = C2249941Cv7.a;
                C2249941Cv7.LIZ();
            } else {
                MuteInnerPushManager.INSTANCE.showInnerPush();
                TTVideoEngine.setIntValue(960, 1);
            }
        }
    }
}
