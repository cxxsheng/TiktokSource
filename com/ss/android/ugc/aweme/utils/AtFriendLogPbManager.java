package com.ss.android.ugc.aweme.utils;

import android.text.TextUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class AtFriendLogPbManager {
    public static final Lazy<AtFriendLogPbManager> LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS339S0000000_41.get$arr$(681));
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

    public final void LIZIZ(String uid, String searchKey, String imprId) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(searchKey, "searchKey");
        Intrinsics.checkNotNullParameter(imprId, "imprId");
        if (TextUtils.isEmpty(uid)) {
            return;
        }
        if (!this.LIZ.containsKey(searchKey)) {
            this.LIZ.put(searchKey, new LinkedHashMap());
        }
        Map<String, String> map = this.LIZ.get(searchKey);
        if (map != null) {
            map.put(uid, imprId);
        }
    }
}
