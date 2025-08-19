package com.ss.android.ugc.aweme.compliance.protection.teenmode.utils;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenModeSpHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(225));

    public static Keva LIZ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    public static String LIZJ() {
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId == null) {
            curUserId = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("teen_recommend_dialog_shown_");
        sb.append(curUserId);
        return StringBuilderCache.release(sb);
    }

    public static String LIZLLL() {
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId == null) {
            curUserId = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("teen_recommend_lpp_entrance_shown_");
        sb.append(curUserId);
        return StringBuilderCache.release(sb);
    }

    public static void LIZIZ(int i) {
        LIZ().storeInt("did_update", i);
    }
}
