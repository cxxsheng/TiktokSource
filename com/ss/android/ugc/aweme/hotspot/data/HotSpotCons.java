package com.ss.android.ugc.aweme.hotspot.data;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.comment.model.Comment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes5.dex */
public final class HotSpotCons {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(166));

    public static Keva LIZIZ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    public static void LIZ(Comment comment, String hotspotId) {
        Intrinsics.checkNotNullParameter(hotspotId, "hotspotId");
        if (comment == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new HotSpotCons$eraseDeletePublishComment$1(hotspotId, comment, null), 3, null);
    }

    public static void LIZJ(Comment comment, String hotspotId) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(hotspotId, "hotspotId");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new HotSpotCons$storePublishComment$1(hotspotId, comment, null), 3, null);
        if (comment != null && (lValueOf = Long.valueOf(comment.getCreateTime())) != null) {
            lValueOf.longValue();
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new HotSpotCons$checkExpiredComment$1(hotspotId, lValueOf, 86400000L, null), 3, null);
        }
    }
}
