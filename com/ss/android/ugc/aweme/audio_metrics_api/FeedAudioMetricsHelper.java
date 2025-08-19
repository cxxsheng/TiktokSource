package com.ss.android.ugc.aweme.audio_metrics_api;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.nio.ByteBuffer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public interface FeedAudioMetricsHelper {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<FeedAudioMetricsHelper> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(144));
    }

    void checkAudioClose();

    void checkAudioCloseAndReport(String str);

    void checkAudioOpen(int i, int i2, int i3, int i4, Aweme aweme, String str);

    void checkAudioProcess(String str, ByteBuffer[] byteBufferArr, int i, long j);

    boolean checkSwitchOpenOnce(Aweme aweme);

    /* renamed from: com.ss.android.ugc.aweme.audio_metrics_api.FeedAudioMetricsHelper$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        static {
            Companion companion = FeedAudioMetricsHelper.LIZ;
        }

        public static FeedAudioMetricsHelper getFeedAudioMetricsHelper() {
            FeedAudioMetricsHelper.LIZ.getClass();
            FeedAudioMetricsHelper value = Companion.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return value;
        }
    }
}
