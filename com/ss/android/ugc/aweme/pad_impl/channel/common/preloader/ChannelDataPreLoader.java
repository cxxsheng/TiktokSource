package com.ss.android.ugc.aweme.pad_impl.channel.common.preloader;

import X.C10BJ;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.pad_impl.channel.common.data.api.PadCardChannelApi;
import com.ss.android.ugc.aweme.pad_impl.channel.common.data.bean.card.DataTypeMapToCardData;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes6.dex */
public final class ChannelDataPreLoader {
    public static final PadCardChannelApi LIZ;
    public static final HashMap<String, C10BJ> LIZIZ;

    static {
        Lazy lazy = DataTypeMapToCardData.LIZ;
        LIZ = (PadCardChannelApi) DataTypeMapToCardData.LIZ(PadCardChannelApi.class);
        LIZIZ = new HashMap<>();
    }

    public static void LIZ(String pageKey) {
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new ChannelDataPreLoader$loadChannelData$1(pageKey, null), 2, null);
    }
}
