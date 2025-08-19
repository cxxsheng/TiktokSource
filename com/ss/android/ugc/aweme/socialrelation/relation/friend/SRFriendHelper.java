package com.ss.android.ugc.aweme.socialrelation.relation.friend;

import X.C377370Ek8;
import X.C377860Ekv;
import X.C378090ElI;
import X.C378170ElQ;
import X.C378730EmK;
import X.C381700Er7;
import X.C382740Esn;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.localize.biz.friend.LocalizeFriendEntity;
import com.ss.android.ugc.aweme.localize.storage.model.LocalizeException;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.usercenter.model.ApiTable;
import com.ss.android.ugc.aweme.usercenter.model.UserCenterResponse;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes54.dex */
public final class SRFriendHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(343));

    public static int LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LIZIZ(key, ApiTable.Mate, AFLambdaS360S0000000_8.get$arr$(306));
    }

    public static int LIZIZ(String str, ApiTable apiTable, Function1 function1) {
        UserCenterResponse<Integer> userCenterResponseLJIJJLI;
        String message;
        C378090ElI<Integer> c378090ElILIZ;
        int iMax;
        User curUser = AccountProxyService.userService().getCurUser();
        Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
        int iIntValue = ((Number) function1.invoke(curUser)).intValue();
        if (!RelationService.INSTANCE.abService().LJJII()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get ");
            sb.append(apiTable);
            sb.append(" count -> from user value: ");
            sb.append(iIntValue);
            C382740Esn.LIZIZ("friend_count", StringBuilderCache.release(sb));
            return Math.max(iIntValue, 0);
        }
        if (C378730EmK.LIZIZ() && apiTable == ApiTable.Friend) {
            c378090ElILIZ = C378170ElQ.LIZ(Reflection.getOrCreateKotlinClass(LocalizeFriendEntity.class)).LJII((C377860Ekv) LIZ.getValue());
        } else {
            if (apiTable == ApiTable.Mate) {
                userCenterResponseLJIJJLI = C381700Er7.LIZIZ.LJIILIIL();
            } else {
                userCenterResponseLJIJJLI = C381700Er7.LIZIZ.LJIJJLI(apiTable);
            }
            Integer result = userCenterResponseLJIJJLI.getResult();
            if (userCenterResponseLJIJJLI.isSuccess() && result != null) {
                c378090ElILIZ = C377370Ek8.LIZIZ(result);
            } else {
                Throwable throwable = userCenterResponseLJIJJLI.getThrowable();
                if (throwable == null || (message = throwable.getMessage()) == null) {
                    message = "";
                }
                c378090ElILIZ = C377370Ek8.LIZ(new LocalizeException(message, -1));
            }
        }
        Integer num = c378090ElILIZ.LIZ;
        if (c378090ElILIZ.LIZIZ() && num != null) {
            iMax = num.intValue();
        } else {
            iMax = Math.max(iIntValue, 0);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(", get ");
        sb2.append(apiTable);
        sb2.append(" count -> ");
        sb2.append(iMax);
        sb2.append(", success:");
        sb2.append(c378090ElILIZ.LIZIZ());
        StringBuilder sb3 = new StringBuilder(StringBuilderCache.release(sb2));
        if (c378090ElILIZ.LIZIZ()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(", local:");
            sb4.append(num);
            sb3.append(StringBuilderCache.release(sb4));
        } else {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(", remote:");
            sb5.append(iIntValue);
            sb3.append(StringBuilderCache.release(sb5));
        }
        String string = sb3.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C382740Esn.LIZIZ("friend_count", string);
        return iMax;
    }
}
