package com.ss.android.ugc.aweme.privacy.model;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes11.dex */
public final class PrivacyConstants {
    public static final PrivacyConstants INSTANCE = new PrivacyConstants();
    public static final Map<Integer, Integer> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(102, 1), TuplesKt.to(140, 2), TuplesKt.to(145, 3));
    public static final Map<Integer, String> LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(102, "public"), TuplesKt.to(140, "private"), TuplesKt.to(145, "fans"));

    public final Map<Integer, String> getSXgPermissionMobReflectMap() {
        return LIZIZ;
    }

    public final Map<Integer, Integer> getSXgPermissionRequestReflectMap() {
        return LIZ;
    }
}
