package com.ss.android.ugc.aweme.ml.video.channel.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.text.StringsKt__StringsKt;

@ABKey("ml_channel_card_auto_play_fit_inside")
/* loaded from: classes21.dex */
public final class MLChannelCardAutoPlayRenderType {
    public static final Lazy LIZ;
    public static final List<String> LIZIZ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1303));
        LIZ = lazy;
        LIZIZ = StringsKt__StringsKt.split$default((CharSequence) lazy.getValue(), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
    }
}
