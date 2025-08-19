package com.bytedance.ies.argus.base;

import X.C03BY;
import X.C1523800peB;
import X.C1524950pg2;
import X.C823300WBh;
import X.C967470bAs;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.argus.bean.AspectContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParser;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.AbstractExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class ArgusMonitor {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(49));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(142));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(64));

    public static void LIZJ(JSONObject categoryObj) {
        Intrinsics.checkNotNullParameter(categoryObj, "categoryObj");
        LIZ(new ALambdaS862S0100000_31(categoryObj, 170));
    }

    public static void LIZLLL(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LIZ(new ALambdaS851S0100000_20(data, 67));
    }

    public static void LIZ(final Function0 function0) {
        ((AbstractExecutorService) LIZJ.getValue()).submit(new Runnable() { // from class: X.0JaD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                function0.invoke();
            }
        });
    }

    public static void LIZIZ(AspectContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.LJIIJ.LIZLLL != ArgusReportPlatform.NONE) {
            LIZ(new ALambdaS862S0100000_31(context, (AspectContext<?, ?>) 169));
        }
    }

    public static String LJI(JSONObject jSONObject) {
        try {
            final StringBuilder sb = new StringBuilder();
            C823300WBh.LIZ(jSONObject, new Function2<String, Object, Unit>() { // from class: com.bytedance.ies.argus.base.ArgusMonitor$transformJsonToString$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(String str, Object obj) {
                    String string;
                    String k = str;
                    Intrinsics.checkNotNullParameter(k, "k");
                    if (obj != null && (string = obj.toString()) != null) {
                        StringBuilder sb2 = sb;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(k);
                        sb3.append('=');
                        sb3.append(string);
                        sb3.append(',');
                        sb2.append(StringBuilderCache.release(sb3));
                    }
                    return Unit.INSTANCE;
                }
            });
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return StringsKt___StringsKt.dropLast(string, 1);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.ar.ba.arg1", "transformJsonToString", "java/lang/Exception", ProfileManager.VERSION);
            return "append error: " + e.getMessage();
        }
    }

    public static JSONObject LJII(Map map) {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : MapsKt__MapsKt.toMap(map).entrySet()) {
            String str = (String) entry.getKey();
            long[] jArr = (long[]) entry.getValue();
            if (jArr.length == 2) {
                long j = jArr[1] - jArr[0];
                if (j >= 0) {
                    C03BY.LIZIZ(str, Long.valueOf(j), jSONObject);
                }
            }
        }
        return jSONObject;
    }

    public static String LJ(int i, List list) {
        boolean z;
        List<Pair> list2;
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.size() >= i) {
            z = true;
        } else {
            z = false;
        }
        if (!z || (list2 = CollectionsKt___CollectionsKt.toList(arrayList)) == null) {
            return null;
        }
        String strRelease = "";
        for (Pair pair : list2) {
            String str = (String) pair.getFirst();
            String str2 = (String) pair.getSecond();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append("key=");
            sb.append(str);
            sb.append(',');
            sb.append(str2);
            sb.append('>');
            strRelease = StringBuilderCache.release(sb);
        }
        if (strRelease.length() > 0) {
            return StringsKt___StringsKt.dropLast(strRelease, 1);
        }
        return strRelease;
    }

    public static void LJFF(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        Lazy<ArgusEnv> lazy = ArgusEnv.LIZLLL;
        C967470bAs c967470bAsLIZ = C1523800peB.LIZ().LIZ();
        if (c967470bAsLIZ != null && c967470bAsLIZ.LJFF) {
            try {
                GsonBuilder gsonBuilder = new GsonBuilder();
                gsonBuilder.setPrettyPrinting();
                gsonBuilder.disableHtmlEscaping();
                Gson gsonCreate = gsonBuilder.create();
                String json = gsonCreate.toJson(new JsonParser().parse(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
                String json2 = gsonCreate.toJson(new JsonParser().parse(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("————————————————————————  new event [");
                sb.append(str);
                sb.append("] ——————————————————————\n");
                sb.append(json2);
                sb.append("\n\n");
                sb.append(json);
                sb.append("\n————————————————————————  end event ——————————————————————");
                C1524950pg2.LIZ("Monitor[report]", StringBuilderCache.release(sb));
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.ar.ba.arg1", "pri3del", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}
