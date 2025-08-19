package com.ss.android.ugc.aweme.useritem;

import X.C373670EeA;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.useritem.api.UserPostApi;
import com.ss.android.ugc.aweme.useritem.bean.UserItemResponse;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class UserItemServiceImpl implements IUserItemService {
    public static volatile UserItemServiceImpl LIZ;

    public static UserItemServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (UserItemServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new UserItemServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.useritem.IUserItemService
    public final Object LIZ(C373670EeA c373670EeA, Continuation<? super UserItemResponse> continuation) {
        UserPostApi.LIZ.getClass();
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(UserPostApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return ((UserPostApi) objCreate).getAwemeList(CollectionsKt___CollectionsKt.joinToString$default(c373670EeA.LIZ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null), c373670EeA.LIZIZ, c373670EeA.LIZJ ? 1 : 0, continuation);
    }
}
