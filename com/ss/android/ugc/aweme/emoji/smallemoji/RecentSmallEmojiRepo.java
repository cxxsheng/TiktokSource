package com.ss.android.ugc.aweme.emoji.smallemoji;

import X.C1740940vIP;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes54.dex */
public final class RecentSmallEmojiRepo {
    public static volatile Long LIZIZ;
    public static final MutableStateFlow<List<String>> LIZ = StateFlowKt.MutableStateFlow(CollectionsKt__CollectionsKt.emptyList());
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(136));

    public static MutableStateFlow LIZ() {
        long jLIZLLL = C1740940vIP.LIZLLL();
        Long l = LIZIZ;
        if (l != null && l.longValue() == jLIZLLL) {
            return LIZ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dataStateFlow, readData,dataUid=");
        sb.append(LIZIZ);
        sb.append(",curUid=");
        sb.append(jLIZLLL);
        IMLog.LIZIZ("RecentSmallEmojiRepo", StringBuilderCache.release(sb));
        MutableStateFlow<List<String>> mutableStateFlow = LIZ;
        mutableStateFlow.setValue(CollectionsKt__CollectionsKt.emptyList());
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new RecentSmallEmojiRepo$dataStateFlow$1(jLIZLLL, null), 2, null);
        return mutableStateFlow;
    }

    public static void LIZIZ(String emojiText) {
        Intrinsics.checkNotNullParameter(emojiText, "emojiText");
        if (TextUtils.isEmpty(emojiText)) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new RecentSmallEmojiRepo$updateRecentUse$1(emojiText, null), 2, null);
    }
}
