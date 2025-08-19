package com.ss.android.ugc.aweme.emoji.utils;

import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.emoji.store.EmojiShopApi;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

/* loaded from: classes29.dex */
public final class EmojiApiUtil {
    public static final EmojiApi LIZ;
    public static final EmojiShopApi LIZIZ;
    public static final Lazy LIZJ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        sb.append(platformAbility.getApplication().LJIIIZ());
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append("/aweme/v1/");
        String strRelease2 = StringBuilderCache.release(sb2);
        LIZ = (EmojiApi) platformAbility.getNetwork().LJFF(EmojiApi.class, strRelease2);
        LIZIZ = (EmojiShopApi) platformAbility.getNetwork().LJFF(EmojiShopApi.class, strRelease2);
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(83));
    }
}
