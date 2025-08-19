package com.ss.android.ugc.aweme.live;

import X.C269030AZm;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveUserAdapter implements ILiveUserAdapter {
    public static volatile LiveUserAdapter LIZ;

    public static LiveUserAdapter LIZIZ() {
        if (LIZ == null) {
            synchronized (LiveUserAdapter.class) {
                if (LIZ == null) {
                    LIZ = new LiveUserAdapter();
                }
            }
        }
        return LIZ;
    }

    public static ILiveUserAdapter LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILiveUserAdapter.class, false);
        if (serviceFromMap != null) {
            return (ILiveUserAdapter) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveUserAdapter
    public final User liveUserToDouyinUser(IBaseUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        User userLIZJ = C269030AZm.LIZJ(user);
        Intrinsics.checkNotNullExpressionValue(userLIZJ, "liveUserToDouyinUser(...)");
        return userLIZJ;
    }
}
