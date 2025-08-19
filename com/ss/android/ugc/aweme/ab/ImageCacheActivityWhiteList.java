package com.ss.android.ugc.aweme.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

@ABKey("image_cache_activity_white_list")
/* loaded from: classes32.dex */
public final class ImageCacheActivityWhiteList {

    @Group(isDefault = true, value = "默认白名单列表")
    public static final String[] LIZ = {""};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(390));

    public static boolean LIZ(String str) {
        return ArraysKt___ArraysKt.contains((String[]) LIZIZ.getValue(), str);
    }
}
