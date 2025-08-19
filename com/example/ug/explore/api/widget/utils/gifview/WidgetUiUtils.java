package com.example.ug.explore.api.widget.utils.gifview;

import Y.ACallableS5S1100000_9;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Streaming;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedInput;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class WidgetUiUtils {
    public static final WidgetUiUtils LIZ = new WidgetUiUtils();
    public static final Map<Integer, Integer> LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(0, Integer.valueOf(R.id.mz9)), TuplesKt.to(1, Integer.valueOf(R.id.mz__res_0x7f0a574f)), TuplesKt.to(2, Integer.valueOf(R.id.m0h)), TuplesKt.to(3, Integer.valueOf(R.id.m0s)), TuplesKt.to(4, Integer.valueOf(R.id.m03)), TuplesKt.to(5, Integer.valueOf(R.id.m1a)), TuplesKt.to(6, Integer.valueOf(R.id.m1l)), TuplesKt.to(7, Integer.valueOf(R.id.m1w)), TuplesKt.to(8, Integer.valueOf(R.id.m19)), TuplesKt.to(9, Integer.valueOf(R.id.m2h)), TuplesKt.to(10, Integer.valueOf(R.id.mz_)), TuplesKt.to(11, Integer.valueOf(R.id.mz__res_0x7f0a5751)), TuplesKt.to(12, Integer.valueOf(R.id.mz__res_0x7f0a5752)), TuplesKt.to(13, Integer.valueOf(R.id.m0a)), TuplesKt.to(14, Integer.valueOf(R.id.m0b)), TuplesKt.to(15, Integer.valueOf(R.id.m0c)), TuplesKt.to(16, Integer.valueOf(R.id.m0d)), TuplesKt.to(17, Integer.valueOf(R.id.m0e)), TuplesKt.to(18, Integer.valueOf(R.id.m0f)), TuplesKt.to(19, Integer.valueOf(R.id.m0g)), TuplesKt.to(20, Integer.valueOf(R.id.m0i)), TuplesKt.to(21, Integer.valueOf(R.id.m0j)), TuplesKt.to(22, Integer.valueOf(R.id.m0k)), TuplesKt.to(23, Integer.valueOf(R.id.m0l)), TuplesKt.to(24, Integer.valueOf(R.id.m0m)), TuplesKt.to(25, Integer.valueOf(R.id.m0n)), TuplesKt.to(26, Integer.valueOf(R.id.m0o)), TuplesKt.to(27, Integer.valueOf(R.id.m0p)), TuplesKt.to(28, Integer.valueOf(R.id.m0q)), TuplesKt.to(29, Integer.valueOf(R.id.m0r)), TuplesKt.to(30, Integer.valueOf(R.id.m0t)), TuplesKt.to(31, Integer.valueOf(R.id.m0u)), TuplesKt.to(32, Integer.valueOf(R.id.m0v)), TuplesKt.to(33, Integer.valueOf(R.id.m0w)), TuplesKt.to(34, Integer.valueOf(R.id.m0x)), TuplesKt.to(35, Integer.valueOf(R.id.m0y)), TuplesKt.to(36, Integer.valueOf(R.id.m0z)), TuplesKt.to(37, Integer.valueOf(R.id.m00)), TuplesKt.to(38, Integer.valueOf(R.id.m01)), TuplesKt.to(39, Integer.valueOf(R.id.m02)), TuplesKt.to(40, Integer.valueOf(R.id.m04)), TuplesKt.to(41, Integer.valueOf(R.id.m05)), TuplesKt.to(42, Integer.valueOf(R.id.m06)), TuplesKt.to(43, Integer.valueOf(R.id.m07)), TuplesKt.to(44, Integer.valueOf(R.id.m08)), TuplesKt.to(45, Integer.valueOf(R.id.m09)), TuplesKt.to(46, Integer.valueOf(R.id.m0__res_0x7f0a5777)), TuplesKt.to(47, Integer.valueOf(R.id.m0_)), TuplesKt.to(48, Integer.valueOf(R.id.m0__res_0x7f0a5779)), TuplesKt.to(49, Integer.valueOf(R.id.m0__res_0x7f0a577a)), TuplesKt.to(50, Integer.valueOf(R.id.m1b)), TuplesKt.to(51, Integer.valueOf(R.id.m1c)), TuplesKt.to(52, Integer.valueOf(R.id.m1d)), TuplesKt.to(53, Integer.valueOf(R.id.m1e)), TuplesKt.to(54, Integer.valueOf(R.id.m1f)), TuplesKt.to(55, Integer.valueOf(R.id.m1g)), TuplesKt.to(56, Integer.valueOf(R.id.m1h)), TuplesKt.to(57, Integer.valueOf(R.id.m1i)), TuplesKt.to(58, Integer.valueOf(R.id.m1j)), TuplesKt.to(59, Integer.valueOf(R.id.m1k)), TuplesKt.to(60, Integer.valueOf(R.id.m1m)), TuplesKt.to(61, Integer.valueOf(R.id.m1n)), TuplesKt.to(62, Integer.valueOf(R.id.m1o)), TuplesKt.to(63, Integer.valueOf(R.id.m1p)), TuplesKt.to(64, Integer.valueOf(R.id.m1q)), TuplesKt.to(65, Integer.valueOf(R.id.m1r)), TuplesKt.to(66, Integer.valueOf(R.id.m1s)), TuplesKt.to(67, Integer.valueOf(R.id.m1t)), TuplesKt.to(68, Integer.valueOf(R.id.m1u)), TuplesKt.to(69, Integer.valueOf(R.id.m1v)), TuplesKt.to(70, Integer.valueOf(R.id.m1x)), TuplesKt.to(71, Integer.valueOf(R.id.m1y)), TuplesKt.to(72, Integer.valueOf(R.id.m1z)), TuplesKt.to(73, Integer.valueOf(R.id.m10)), TuplesKt.to(74, Integer.valueOf(R.id.m13)), TuplesKt.to(75, Integer.valueOf(R.id.m14)), TuplesKt.to(76, Integer.valueOf(R.id.m15)), TuplesKt.to(77, Integer.valueOf(R.id.m16)), TuplesKt.to(78, Integer.valueOf(R.id.m17)), TuplesKt.to(79, Integer.valueOf(R.id.m18)), TuplesKt.to(80, Integer.valueOf(R.id.m1__res_0x7f0a579f)), TuplesKt.to(81, Integer.valueOf(R.id.m1_)), TuplesKt.to(82, Integer.valueOf(R.id.m1__res_0x7f0a57a1)), TuplesKt.to(83, Integer.valueOf(R.id.m1__res_0x7f0a57a2)), TuplesKt.to(84, Integer.valueOf(R.id.m2b)), TuplesKt.to(85, Integer.valueOf(R.id.m2c)), TuplesKt.to(86, Integer.valueOf(R.id.m2d)), TuplesKt.to(87, Integer.valueOf(R.id.m2e)), TuplesKt.to(88, Integer.valueOf(R.id.m2f)), TuplesKt.to(89, Integer.valueOf(R.id.m2g)), TuplesKt.to(90, Integer.valueOf(R.id.m2i)), TuplesKt.to(91, Integer.valueOf(R.id.m2j)), TuplesKt.to(92, Integer.valueOf(R.id.m2k)), TuplesKt.to(93, Integer.valueOf(R.id.m2l)), TuplesKt.to(94, Integer.valueOf(R.id.m2m)), TuplesKt.to(95, Integer.valueOf(R.id.m2n)), TuplesKt.to(96, Integer.valueOf(R.id.m2o)), TuplesKt.to(97, Integer.valueOf(R.id.m2p)), TuplesKt.to(98, Integer.valueOf(R.id.m2q)), TuplesKt.to(99, Integer.valueOf(R.id.m2r)));

    public interface ApiService {
        @GET
        @Streaming
        Call<TypedInput> downloadGif(@Url String str);
    }

    public static void LIZ(String gifUrl, Function1 callback) {
        Intrinsics.checkNotNullParameter(gifUrl, "gifUrl");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Starting to load GIF from ");
        sb.append(gifUrl);
        ALog.i("WidgetUiUtils", StringBuilderCache.release(sb));
        Task.callInBackground(new ACallableS5S1100000_9(new ALambdaS893S0100000_9(callback, 29), gifUrl, 0));
    }
}
