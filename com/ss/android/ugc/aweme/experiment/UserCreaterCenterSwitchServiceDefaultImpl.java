package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.api.IUserCreaterCenterSwitchService;

/* loaded from: classes12.dex */
public final class UserCreaterCenterSwitchServiceDefaultImpl implements IUserCreaterCenterSwitchService {
    public static volatile UserCreaterCenterSwitchServiceDefaultImpl LIZ;

    public static UserCreaterCenterSwitchServiceDefaultImpl LIZ() {
        if (LIZ == null) {
            synchronized (UserCreaterCenterSwitchServiceDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new UserCreaterCenterSwitchServiceDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.IUserCreaterCenterSwitchService
    public final boolean isOpen() {
        return ABManager.getInstance().getBooleanValue(false, "creator_center", 31744, true);
    }
}
