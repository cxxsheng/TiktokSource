package com.ss.android.ugc.aweme.pad_impl.channel.game.skylight.controller;

import X.C0IIG;
import android.content.Context;
import android.net.Uri;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PadGameSkyLightController {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS318S0000000_20.get$arr$(505));

    public static Keva LIZLLL() {
        return (Keva) LIZ.getValue();
    }

    public static String LIZIZ() {
        String str = new SimpleDateFormat("yyyy年MM月dd日").format(new Date(SpecActUtilImpl.LIZIZ().getServerTime() * 1000));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static String LIZJ(long j) {
        String strValueOf;
        if (j > 100000000) {
            StringBuilder sb = StringBuilderCache.get();
            String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(j / 1.0E8f)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            sb.append(str);
            sb.append((char) 20159);
            strValueOf = StringBuilderCache.release(sb);
        } else if (j > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            StringBuilder sb2 = StringBuilderCache.get();
            String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(j / 10000.0f)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            sb2.append(str2);
            sb2.append('w');
            strValueOf = StringBuilderCache.release(sb2);
        } else if (j > 1000) {
            StringBuilder sb3 = StringBuilderCache.get();
            String str3 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(j / 1000.0f)}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            sb3.append(str3);
            sb3.append('k');
            strValueOf = StringBuilderCache.release(sb3);
        } else {
            strValueOf = String.valueOf(j);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strValueOf);
        sb4.append("在玩");
        return StringBuilderCache.release(sb4);
    }

    public static Uri LIZ(Uri uri, ArrayList arrayList) {
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Uri.Builder builderBuildUpon = uri.buildUpon();
        Iterator it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Pair pair = (Pair) next;
            if (!queryParameterNames.contains(pair.getFirst())) {
                builderBuildUpon.appendQueryParameter((String) pair.getFirst(), (String) pair.getSecond());
            }
        }
        Uri uriBuild = builderBuildUpon.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    public static void LJ(Context context, String moduleName, String str) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        if (str == null || context == null) {
            return;
        }
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        String string = LIZ(uri, CollectionsKt__CollectionsKt.arrayListOf(new Pair("bdp_log", "{\"launch_from\":\"homepage_pad_game\",\"location\":\"game_area\"}"), new Pair(Scene.SCENE_SERVICE, "21047"))).buildUpon().build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, string);
        Intrinsics.checkNotNullExpressionValue(smartRouteBuildRoute, "buildRoute(...)");
        C0IIG.LIZIZ("homepage_pad_game", moduleName, string, smartRouteBuildRoute, null);
    }
}
