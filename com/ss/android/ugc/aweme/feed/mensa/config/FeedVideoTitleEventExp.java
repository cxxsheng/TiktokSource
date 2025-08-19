package com.ss.android.ugc.aweme.feed.mensa.config;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@ABKey("feed_video_title_event_page")
/* loaded from: classes45.dex */
public final class FeedVideoTitleEventExp {

    @Group(isDefault = true, value = "默认 homepage_hot")
    public static final String[] LIZ = {"homepage_hot"};

    @Group("测试，所有页面")
    public static final String[] LIZIZ = {"_"};
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(390));

    public static boolean LIZ(String str) {
        Lazy lazy = LIZJ;
        if (((String[]) lazy.getValue()).length == 0) {
            return false;
        }
        if (Arrays.equals((Object[]) lazy.getValue(), LIZIZ)) {
            return true;
        }
        return ArraysKt___ArraysKt.contains((String[]) lazy.getValue(), str);
    }
}
