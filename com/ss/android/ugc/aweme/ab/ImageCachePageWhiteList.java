package com.ss.android.ugc.aweme.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@ABKey("image_cache_white_list")
/* loaded from: classes40.dex */
public final class ImageCachePageWhiteList {

    @Group(isDefault = true, value = "默认白名单列表")
    public static final String[] LIZ = {"NOTIFICATION", "USER", "FAMILIAR", "FRIENDS"};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(125));
}
