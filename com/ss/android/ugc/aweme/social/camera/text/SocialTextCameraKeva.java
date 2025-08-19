package com.ss.android.ugc.aweme.social.camera.text;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class SocialTextCameraKeva {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(587));

    public static Keva LJ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    public static String LIZIZ() {
        String string = LJ().getString(LIZLLL(), "");
        Intrinsics.checkNotNull(string);
        if (string.length() <= 0) {
            return null;
        }
        return string;
    }

    public static String LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_all_draft-");
        sb.append(AccountProxyService.get().userService().getCurUserId());
        return StringBuilderCache.release(sb);
    }

    public static String LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_latest_draft_primary_key-");
        sb.append(AccountProxyService.get().userService().getCurUserId());
        return StringBuilderCache.release(sb);
    }

    public static String[] LIZ() {
        String[] stringArray = LJ().getStringArray(LIZJ(), new String[0]);
        Intrinsics.checkNotNull(stringArray);
        ArrayList arrayList = new ArrayList(stringArray.length);
        for (String str : stringArray) {
            arrayList.add(str);
        }
        return stringArray;
    }

    public static void LJFF(String str) {
        if (str == null) {
            return;
        }
        String[] strArrLIZ = LIZ();
        if (ArraysKt___ArraysKt.contains(strArrLIZ, str)) {
            List mutableList = ArraysKt___ArraysKt.toMutableList(strArrLIZ);
            mutableList.remove(str);
            LJ().storeStringArray(LIZJ(), (String[]) mutableList.toArray(new String[0]));
        }
        if (Intrinsics.areEqual(LIZIZ(), str)) {
            LJ().storeString(LIZLLL(), "");
        }
    }
}
