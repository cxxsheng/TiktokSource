package com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet;

import X.C0FF8;
import X.InterfaceC2247431Cr4;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes44.dex */
public abstract class AbsIMGreetFeedDataProvider {
    public InterfaceC2247431Cr4 LIZ;
    public boolean LIZIZ;

    public abstract List<Aweme> LIZJ(User user);

    public Boolean LJ(String str) {
        return null;
    }

    public List<User> LIZ(int i) {
        return new ArrayList();
    }

    public static User LIZLLL(String secUid) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZIZ = secUid;
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "AbsIMGreetFeedDataProvider-getUserBySecUid";
        IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS920S0100000_36(booleanRef, 235));
        if (!booleanRef.element && iMUserLJIILJJIL != null) {
            IMUser.Companion.getClass();
            User userLIZLLL = IMUser.Companion.LIZLLL(iMUserLJIILJJIL);
            userLIZLLL.avatar168x168 = iMUserLJIILJJIL.getAvatarSmall();
            return userLIZLLL;
        }
        return null;
    }

    public List<User> LIZIZ(int i, String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return new ArrayList();
    }
}
