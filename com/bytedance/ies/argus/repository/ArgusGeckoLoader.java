package com.bytedance.ies.argus.repository;

import X.C1523800peB;
import X.C1524950pg2;
import X.C967470bAs;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.argus.base.ArgusEnv;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Url;
import com.ss.ttm.player.MediaPlayer;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ArgusGeckoLoader {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));

    public interface INetworkApi {
        @GET
        Call<String> get(@Url String str);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.retrofit2.Retrofit LIZ() {
        /*
            com.bytedance.retrofit2.Retrofit$Builder r6 = new com.bytedance.retrofit2.Retrofit$Builder
            r6.<init>()
            java.lang.String r0 = "https://placeholder.com/"
            r6.setEndpoint(r0)
            com.bytedance.frameworks.baselib.network.http.retrofit.converter.gson.GsonConverterFactory r0 = com.bytedance.frameworks.baselib.network.http.retrofit.converter.gson.GsonConverterFactory.create()
            r6.addConverterFactory(r0)
            com.bytedance.frameworks.baselib.network.http.retrofit.SsHttpExecutor r0 = new com.bytedance.frameworks.baselib.network.http.retrofit.SsHttpExecutor
            r0.<init>()
            r6.httpExecutor(r0)
            com.bytedance.ttnet.retrofit.SsInterceptor r0 = new com.bytedance.ttnet.retrofit.SsInterceptor
            r0.<init>()
            r6.addInterceptor(r0)
            X.0pgD r0 = new X.0pgD
            r0.<init>()
            r6.client(r0)
            r2 = 8400100(0x802ce4, float:1.1771047E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L6e
            r1 = 0
            java.lang.Object[] r7 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L6e
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()Lcom/bytedance/retrofit2/Retrofit;"
            r9.<init>(r1, r0)
            r0 = -1485952846(0xffffffffa76e28b2, float:-3.3051196E-15)
            r9.setHashTokenValue(r0)
            r9.psm = r1
            r3 = 8400100(0x802ce4, float:1.1771047E-38)
            java.lang.String r4 = "com/bytedance/retrofit2/Retrofit$Builder"
            java.lang.String r5 = "build"
            java.lang.String r8 = "com.bytedance.retrofit2.Retrofit"
            com.bytedance.helios.statichook.api.Result r1 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L6e
            java.lang.Object r0 = r1.getReturnValue()
            com.bytedance.retrofit2.Retrofit r0 = (com.bytedance.retrofit2.Retrofit) r0
        L68:
            java.lang.String r1 = "Builder()\n            .s…t())\n            .build()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            return r0
        L6e:
            com.bytedance.retrofit2.Retrofit r0 = r6.build()
            goto L68
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.argus.repository.ArgusGeckoLoader.LIZ():com.bytedance.retrofit2.Retrofit");
    }

    public static String LIZIZ(String str) {
        String str2;
        boolean z;
        String str3;
        try {
            Pair[] pairArr = new Pair[2];
            Lazy<ArgusEnv> lazy = ArgusEnv.LIZLLL;
            C967470bAs c967470bAsLIZ = C1523800peB.LIZ().LIZ();
            String str4 = "";
            if (c967470bAsLIZ == null || (str2 = c967470bAsLIZ.LIZIZ) == null) {
                str2 = "";
            }
            pairArr[0] = TuplesKt.to("version_name", str2);
            C967470bAs c967470bAsLIZ2 = C1523800peB.LIZ().LIZ();
            if (c967470bAsLIZ2 != null && (str3 = c967470bAsLIZ2.LIZ) != null) {
                str4 = str3;
            }
            pairArr[1] = TuplesKt.to("aid", str4);
            Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            for (Map.Entry entry : mapMapOf.entrySet()) {
                String str5 = (String) entry.getKey();
                String str6 = (String) entry.getValue();
                if (str6.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    builderBuildUpon.appendQueryParameter(str5, str6);
                }
            }
            String string = builderBuildUpon.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "builder.build().toString()");
            str = string;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.ar.rep.ArgusGeckoLoader", "tryRetryAddEnvParamsForCDNMultiVersion", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getGeckoMultiplyCDNURL url=");
            sb.append(str);
            sb.append(" got error: ");
            sb.append(e);
            C1524950pg2.LIZIZ("ArgusGeckoLoader", StringBuilderCache.release(sb), null, 12);
        }
        return GeckoXAdapter.Companion.addCommonParamsForCDNMultiVersionURL(str);
    }
}
