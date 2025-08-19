package com.ss.android.ugc.aweme.closefriends.relation.uc;

import com.ss.android.ugc.aweme.usercenter.model.ApiTable;
import com.ss.android.ugc.aweme.usercenter.model.RequestType;
import com.ss.android.ugc.aweme.usercenter.service.IUCBusinessService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CloseFriendsUCService implements IUCBusinessService {
    public static volatile CloseFriendsUCService LIZ;

    public static CloseFriendsUCService LIZJ() {
        if (LIZ == null) {
            synchronized (CloseFriendsUCService.class) {
                if (LIZ == null) {
                    LIZ = new CloseFriendsUCService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUCBusinessService
    public final void LIZ(RequestType type, Map<String, Object> params) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUCBusinessService
    public final ApiTable LIZIZ() {
        return ApiTable.CloseFriend;
    }
}
