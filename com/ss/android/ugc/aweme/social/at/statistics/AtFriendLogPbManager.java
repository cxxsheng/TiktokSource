package com.ss.android.ugc.aweme.social.at.statistics;

import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class AtFriendLogPbManager {
    public static final Lazy<AtFriendLogPbManager> LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS322S0000000_24.get$arr$(620));
    public final ConcurrentHashMap<String, Map<String, String>> LIZ = new ConcurrentHashMap<>();

    public final String LIZ(String uid, String searchKey) {
        Map<String, String> map;
        String str;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(searchKey, "searchKey");
        if (TextUtils.isEmpty(uid) || (map = this.LIZ.get(searchKey)) == null || (str = map.get(uid)) == null) {
            return "";
        }
        return str;
    }
}
