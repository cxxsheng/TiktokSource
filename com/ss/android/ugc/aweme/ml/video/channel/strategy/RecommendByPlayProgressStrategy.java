package com.ss.android.ugc.aweme.ml.video.channel.strategy;

import X.C21331418Td;
import X.C431600GpP;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__ReversedViewsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class RecommendByPlayProgressStrategy {
    public static final CoroutineScope LIZ = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()));
    public static final C431600GpP<String, String> LIZIZ = new C431600GpP<>();
    public static final C431600GpP<String, String> LIZJ = new C431600GpP<>();

    public static void LIZIZ() {
        BuildersKt__Builders_commonKt.launch$default(LIZ, null, null, new RecommendByPlayProgressStrategy$parseLastRecord$1(null), 3, null);
    }

    public static void LJ() {
        BuildersKt__Builders_commonKt.launch$default(LIZ, null, null, new RecommendByPlayProgressStrategy$save$1(null), 3, null);
    }

    public static String LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int i2 = 0;
        for (Object obj : CollectionsKt__ReversedViewsKt.asReversed(MapsKt___MapsKt.toList(LIZIZ.LIZ))) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Pair pair = (Pair) obj;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((String) pair.getFirst());
            sb2.append(':');
            sb2.append((String) pair.getSecond());
            sb.append(StringBuilderCache.release(sb2));
            if (i2 != LIZIZ.LIZIZ - 1) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            i2 = i3;
        }
        jSONObject.put("auto", sb.toString());
        StringBuilder sb3 = new StringBuilder();
        for (Object obj2 : CollectionsKt__ReversedViewsKt.asReversed(MapsKt___MapsKt.toList(LIZJ.LIZ))) {
            int i4 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Pair pair2 = (Pair) obj2;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append((String) pair2.getFirst());
            sb4.append(':');
            sb4.append((String) pair2.getSecond());
            sb3.append(StringBuilderCache.release(sb4));
            if (i != LIZJ.LIZIZ - 1) {
                sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            i = i4;
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject.put("click", sb3.toString()));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public static void LIZJ(float f, String str) throws NumberFormatException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recordPlayInfo  Auto：aid ");
        sb.append(str);
        sb.append(" progress ");
        String str2 = String.format("%.3f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        sb.append(str2);
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        C431600GpP<String, String> c431600GpP = LIZIZ;
        if (c431600GpP.LIZ.containsKey(str)) {
            String str3 = c431600GpP.LIZ.get(str);
            float f2 = 0.0f;
            if (str3 != null) {
                try {
                    f2 = Float.parseFloat(str3);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.str.rec128", "tflsaf1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            if (f2 > f) {
                return;
            }
        }
        if (str == null) {
            str = "";
        }
        String str4 = String.format("%.3f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        c431600GpP.LIZ(str, str4);
    }

    public static void LIZLLL(float f, String str) throws NumberFormatException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recordPlayInfo  Click：aid ");
        sb.append(str);
        sb.append(" progress ");
        String str2 = String.format("%.3f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        sb.append(str2);
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        C431600GpP<String, String> c431600GpP = LIZJ;
        if (c431600GpP.LIZ.containsKey(str)) {
            String str3 = c431600GpP.LIZ.get(str);
            float f2 = 0.0f;
            if (str3 != null) {
                try {
                    f2 = Float.parseFloat(str3);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.str.rec128", "tflsaf1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            if (f2 > f) {
                return;
            }
        }
        if (str == null) {
            str = "";
        }
        String str4 = String.format("%.3f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        c431600GpP.LIZ(str, str4);
    }
}
