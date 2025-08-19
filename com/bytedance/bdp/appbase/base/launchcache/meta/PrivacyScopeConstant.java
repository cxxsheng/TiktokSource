package com.bytedance.bdp.appbase.base.launchcache.meta;

import java.util.Set;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;

/* loaded from: classes30.dex */
public final class PrivacyScopeConstant {
    public static final PrivacyScopeConstant INSTANCE = new PrivacyScopeConstant();
    public static final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"ma.user.data", "ma.item.data", "ma.item.comment", "ma.video.bind"});
    public static final Set<String> LIZIZ = SetsKt__SetsJVMKt.setOf("user.certification.account");

    public final Set<String> getACCOUNT_SCOPES() {
        return LIZ;
    }

    public final Set<String> getWALLET_SCOPES() {
        return LIZIZ;
    }
}
