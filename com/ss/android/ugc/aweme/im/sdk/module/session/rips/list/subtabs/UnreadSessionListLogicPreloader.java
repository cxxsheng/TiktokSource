package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.subtabs;

import X.AbstractC1864240yVH;
import X.C1750190vXK;
import X.C1861990yRe;
import X.RunnableC788370UpU;
import android.content.Context;
import com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class UnreadSessionListLogicPreloader extends AbstractC1864240yVH {
    public static final UnreadSessionListLogicPreloader LJ = new UnreadSessionListLogicPreloader();

    public UnreadSessionListLogicPreloader() {
        super("unread_session_list_logic");
    }

    @Override // X.AbstractC1864240yVH
    public final void LIZJ(Context activity, RunnableC788370UpU taskCollector) {
        String str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(taskCollector, "taskCollector");
        if (EnterpriseModeManager.LIZJ() || EnterpriseModeManager.LJFF) {
            C1861990yRe c1861990yReLJFF = C1861990yRe.LJFF();
            IMKevaConfig.Companion.getClass();
            if (C1750190vXK.LIZ().getMsgTabInfoListContainsRubbishTab()) {
                str = "6-无效消息";
            } else {
                str = null;
            }
            if (c1861990yReLJFF.LIZJ(str) > 0) {
                taskCollector.LIZ(AFLambdaS334S0000000_36.get$arr$(589));
            }
        }
    }
}
