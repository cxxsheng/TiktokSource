package com.ss.android.ugc.aweme.im.sdk.chat.rips.root;

import X.C1718940uiv;
import X.InterfaceC1728110uxi;
import android.content.Context;
import com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment;
import com.ss.android.ugc.aweme.im.external.IRoomBinderService;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ThreadRoomBinderService implements IRoomBinderService {
    public static volatile ThreadRoomBinderService LIZ;

    public static ThreadRoomBinderService LIZJ() {
        if (LIZ == null) {
            synchronized (ThreadRoomBinderService.class) {
                if (LIZ == null) {
                    LIZ = new ThreadRoomBinderService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.external.IRoomBinderService
    public final boolean LIZIZ(SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (sessionInfo.getChatType() == 10) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.external.IRoomBinderService
    public final void LIZ(Context context, SessionInfo sessionInfo, RipsChatRoomFragment ripsJoin, InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(ripsJoin, "ripsJoin");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        new C1718940uiv().LIZ(context, ripsJoin, ripsContext);
    }
}
