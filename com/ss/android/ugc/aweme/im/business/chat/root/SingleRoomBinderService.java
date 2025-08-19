package com.ss.android.ugc.aweme.im.business.chat.root;

import X.C1718910uis;
import X.InterfaceC1728110uxi;
import android.content.Context;
import com.ss.android.ugc.aweme.im.external.IRoomBinderService;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SingleRoomBinderService implements IRoomBinderService {
    public static volatile SingleRoomBinderService LIZ;

    public static SingleRoomBinderService LIZJ() {
        if (LIZ == null) {
            synchronized (SingleRoomBinderService.class) {
                if (LIZ == null) {
                    LIZ = new SingleRoomBinderService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.external.IRoomBinderService
    public final boolean LIZIZ(SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (sessionInfo.getChatType() == 0 || sessionInfo.getChatType() == 1 || sessionInfo.getChatType() == 2 || sessionInfo.getChatType() == 4) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.external.IRoomBinderService
    public final void LIZ(Context context, SessionInfo sessionInfo, RipsChatRoomFragment ripsJoin, InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(ripsJoin, "ripsJoin");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        new C1718910uis().LIZ(context, ripsJoin, ripsContext);
    }
}
