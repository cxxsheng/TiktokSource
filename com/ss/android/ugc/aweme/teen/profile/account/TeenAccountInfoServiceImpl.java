package com.ss.android.ugc.aweme.teen.profile.account;

import X.C1305620jyH;
import X.C1314160kC3;
import com.ss.android.ugc.aweme.teen.api.account.ITeenAccountInfoService;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;

/* loaded from: classes5.dex */
public final class TeenAccountInfoServiceImpl implements ITeenAccountInfoService {
    public static volatile TeenAccountInfoServiceImpl LIZ;

    public static TeenAccountInfoServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (TeenAccountInfoServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new TeenAccountInfoServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.teen.api.account.ITeenAccountInfoService
    public final Object LIZ() {
        TeenUserSelf curUser = C1305620jyH.LIZIZ.getCurUser();
        if (curUser != null) {
            return C1314160kC3.LIZLLL(curUser);
        }
        return null;
    }
}
