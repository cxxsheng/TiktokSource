package com.ss.android.ugc.aweme.globalconfig;

import X.C0T4R;
import X.C2268221DjV;
import X.C746050T8e;
import Y.AConsumerS105S0100000_18;
import Y.AFunctionS451S0100000_18;
import android.text.TextUtils;
import com.bytedance.keva.Keva;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.publish.HealthScoreSwitch;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.AFLambdaS431S0000000_18;
import kotlin.jvm.internal.ALambdaS143S1100000_18;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CreationGlobalConfig {
    public static volatile Pair<String, C0T4R> LIZ;
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static final Keva LIZJ = Keva.getRepo("creation_global_config");
    public static volatile Pair<String, C0T4R> LIZLLL;

    public static final class RequestApi {
        public static final /* synthetic */ int LIZ = 0;

        public interface AlertApi {
            @GET("/aweme/v3/light/account/disposal/status/")
            Single<Response> getConfig(@Query("source") String str);
        }

        public static final class Response extends BaseResponse {

            @SerializedName("is_punished")
            public final Boolean a;

            @SerializedName("punish_msg")
            public final String b;
            public volatile C746050T8e c;

            public final String LJJLIIIJLJLI() {
                return this.b;
            }

            public final Boolean LJJLIIIJLLLLLLLZ() {
                return this.a;
            }

            public Response() {
                this(null, null);
            }

            public Response(Boolean bool, String str) {
                this.a = bool;
                this.b = str;
            }
        }
    }

    public static String LIZIZ() {
        return C2268221DjV.LIZ().getAccountService().getCurUser().getUid();
    }

    public static C0T4R LIZJ() {
        String first;
        Pair<String, C0T4R> pair;
        String strLIZIZ = LIZIZ();
        if (LIZ == null) {
            return null;
        }
        Pair<String, C0T4R> pair2 = LIZ;
        if (pair2 != null) {
            first = pair2.getFirst();
        } else {
            first = null;
        }
        if (!TextUtils.equals(strLIZIZ, first) || (pair = LIZ) == null) {
            return null;
        }
        return pair.getSecond();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x003b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C0T4R LIZ() {
        /*
            X.0T7B r0 = com.ss.android.ugc.aweme.publish.HealthScoreSwitch.LIZ()
            boolean r1 = r0.LIZIZ()
            r0 = 0
            if (r1 != 0) goto Lc
            return r0
        Lc:
            X.0T4R r2 = LIZJ()
            if (r2 != 0) goto Laa
            kotlin.Lazy r1 = com.ss.android.ugc.aweme.publish.HealthGlobalConfigSupportCacheSwitch.LIZ
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto Laa
            java.lang.String r6 = LIZIZ()
            kotlin.Pair<java.lang.String, X.0T4R> r1 = com.ss.android.ugc.aweme.globalconfig.CreationGlobalConfig.LIZLLL
            if (r1 == 0) goto L3b
            kotlin.Pair<java.lang.String, X.0T4R> r1 = com.ss.android.ugc.aweme.globalconfig.CreationGlobalConfig.LIZLLL
            if (r1 == 0) goto L39
            java.lang.Object r1 = r1.getFirst()
            java.lang.String r1 = (java.lang.String) r1
        L32:
            boolean r1 = android.text.TextUtils.equals(r6, r1)
            if (r1 != 0) goto L9d
            goto L3b
        L39:
            r1 = r0
            goto L32
        L3b:
            com.bytedance.keva.Keva r4 = com.ss.android.ugc.aweme.globalconfig.CreationGlobalConfig.LIZJ     // Catch: java.lang.Throwable -> L72
            java.lang.String r3 = LIZIZ()     // Catch: java.lang.Throwable -> L72
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L72
            java.lang.String r1 = "config_"
            r2.append(r1)     // Catch: java.lang.Throwable -> L72
            if (r3 != 0) goto L4e
            java.lang.String r3 = "unknown"
        L4e:
            r2.append(r3)     // Catch: java.lang.Throwable -> L72
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r2)     // Catch: java.lang.Throwable -> L72
            java.lang.String r1 = ""
            java.lang.String r2 = r4.getString(r2, r1)     // Catch: java.lang.Throwable -> L72
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)     // Catch: java.lang.Throwable -> L72
            int r1 = r2.length()     // Catch: java.lang.Throwable -> L72
            if (r1 <= 0) goto L70
            java.lang.Class<X.0T4R> r1 = X.C0T4R.class
            java.lang.Object r2 = X.C2325508x8.LIZ(r2, r1)     // Catch: java.lang.Throwable -> L72
            X.0T4R r2 = (X.C0T4R) r2     // Catch: java.lang.Throwable -> L72
        L6c:
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L72
            goto L85
        L70:
            r2 = r0
            goto L6c
        L72:
            r5 = move-exception
            java.lang.String r4 = "java/lang/Throwable"
            java.lang.String r3 = "1"
            java.lang.String r2 = "c.s.a.u.aw.globalconfig.CreationGlobalConfig"
            java.lang.String r1 = "getCachedConfig"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r2, r1, r4, r3)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r5)
            kotlin.Result.m1866constructorimpl(r2)
        L85:
            boolean r1 = kotlin.Result.m1872isFailureimpl(r2)
            if (r1 == 0) goto L8c
            r2 = r0
        L8c:
            if (r6 == 0) goto La8
            int r1 = r6.length()
            if (r1 <= 0) goto La8
            if (r2 == 0) goto La8
            kotlin.Pair r1 = new kotlin.Pair
            r1.<init>(r6, r2)
        L9b:
            com.ss.android.ugc.aweme.globalconfig.CreationGlobalConfig.LIZLLL = r1
        L9d:
            kotlin.Pair<java.lang.String, X.0T4R> r1 = com.ss.android.ugc.aweme.globalconfig.CreationGlobalConfig.LIZLLL
            if (r1 == 0) goto La7
            java.lang.Object r0 = r1.getSecond()
            X.0T4R r0 = (X.C0T4R) r0
        La7:
            return r0
        La8:
            r1 = r0
            goto L9b
        Laa:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.globalconfig.CreationGlobalConfig.LIZ():X.0T4R");
    }

    public static void LIZLLL() {
        if (HealthScoreSwitch.LIZ().LIZIZ() && LIZJ() == null && LIZIZ.compareAndSet(false, true)) {
            AFLambdaS431S0000000_18 aFLambdaS431S0000000_18 = AFLambdaS431S0000000_18.get$arr$(0);
            String strLIZIZ = LIZIZ();
            Single<RequestApi.Response> singleDoOnSuccess = ((RequestApi.AlertApi) CreativeNetworkFactory.LIZ(CreativeNetworkFactory.LIZJ(), RequestApi.AlertApi.class, 2002, null)).getConfig("post_text_limit").doOnSuccess(new AConsumerS105S0100000_18((Function1) AFLambdaS375S0000000_18.get$arr$(20), 6));
            Intrinsics.checkNotNullExpressionValue(singleDoOnSuccess, "doOnSuccess(...)");
            singleDoOnSuccess.map(new AFunctionS451S0100000_18(AFLambdaS375S0000000_18.get$arr$(21), 3)).subscribeOn(Schedulers.io()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS143S1100000_18((Function2) aFLambdaS431S0000000_18, (Function2<? super String, ? super C0T4R, Unit>) strLIZIZ, (String) 5), 6), new AConsumerS105S0100000_18((Function1) new ALambdaS893S0100000_9(aFLambdaS431S0000000_18, (Function2<? super Aweme, ? super String, Unit>) CameraPositionSearchWaitTime.DEFAULT), 6));
        }
    }
}
