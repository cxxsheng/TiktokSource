package com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.ug;

import X.InterfaceC525700Kcn;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.storage.utils.INativeStorage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class UgActJoinParam {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(218));

    public static String LIZ(String str) {
        String curSecUserId = AccountProxyService.userService().getCurSecUserId();
        if (curSecUserId == null) {
            curSecUserId = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("feed_card_");
        sb.append(curSecUserId);
        sb.append('_');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static boolean LIZIZ(String str, String str2) {
        boolean z;
        Object storageItem;
        INativeStorage iNativeStorage = (INativeStorage) LIZ.getValue();
        Intrinsics.checkNotNullParameter(iNativeStorage, "<this>");
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && (iNativeStorage instanceof InterfaceC525700Kcn)) {
            storageItem = ((InterfaceC525700Kcn) iNativeStorage).LIZ(str2, str, "", "");
        } else {
            storageItem = iNativeStorage.getStorageItem(str, "", "");
        }
        return Intrinsics.areEqual(storageItem, ProfileManager.VERSION);
    }
}
