package com.ss.android.ugc.aweme.live.cache;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LiveCachePoolHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(906));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(907));

    public static void LIZ(long j, List roomIds) {
        Intrinsics.checkNotNullParameter(roomIds, "roomIds");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("channel_id", 0);
        jSONObject.put("req_from", "aweme_video_feed");
        jSONObject.put("gen_time", j);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        LiveOuterService.LLLLLLIL().LLILZIL().LJLZ(CollectionsKt___CollectionsKt.joinToString$default(roomIds, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }
}
