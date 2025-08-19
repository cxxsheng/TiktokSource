package com.ss.android.ugc.aweme.sticker.interact.animator.mention;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class AtFriendLogPbManager {
    public static final Lazy<AtFriendLogPbManager> LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS327S0000000_29.get$arr$(551));
    public final ConcurrentHashMap<String, Map<String, String>> LIZ = new ConcurrentHashMap<>();

    public final void LIZ() {
        ConcurrentHashMap<String, Map<String, String>> concurrentHashMap = this.LIZ;
        if (concurrentHashMap != null) {
            Iterator<Map.Entry<String, Map<String, String>>> it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().clear();
            }
        }
        this.LIZ.clear();
    }

    public final String LIZIZ(String uid, String searchKey) {
        Map<String, String> map;
        String str;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(searchKey, "searchKey");
        if (TextUtils.isEmpty(uid) || (map = this.LIZ.get(searchKey)) == null || (str = map.get(uid)) == null) {
            return "";
        }
        return str;
    }

    public final void LIZJ(String uid, String searchKey, String imprId) {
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
