package com.ss.android.ugc.aweme.im.sdk.iescore.api;

import X.C1745310vPS;
import X.C1750380vXd;
import X.C1754050vdY;
import X.InterfaceC1735820vA9;
import Y.AConsumerS128S0100000_41;
import Y.AFunctionS239S0000000_41;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.ies.im.core.api.model.RebootMiscModel;
import com.bytedance.ies.im.core.core.TokenManager$doFetchTask$3;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.proto.Request;
import com.bytedance.im.core.proto.Response;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.http.ExtraInfo;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.im.sdk.hello.ImSceneSayHelloHelper;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.sdk.utils.ImApi;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.HeaderMap;
import retrofit2.http.POST;
import retrofit2.http.QueryMap;
import retrofit2.http.Url;

/* loaded from: classes37.dex */
public interface PlatformApi {
    public static final Companion LIZ = Companion.LIZ;

    @GET
    Observable<String> get(@Url String str, @HeaderMap Map<String, String> map, @QueryMap Map<String, String> map2, @Header("x-tt-request-tag") String str2);

    @POST
    Observable<String> post(@Url String str, @HeaderMap Map<String, String> map, @QueryMap Map<String, String> map2, @Body Object obj, @Header("x-tt-request-tag") String str2);

    @POST
    Observable<Response> postSDK(@Url String str, @Header("Content-Type") String str2, @Body Request request, @ExtraInfo Object obj, @Header("x-tt-request-tag") String str3, @Header("is-retry") String str4, @Header("flow-tag") String str5);

    public static final class Companion implements InterfaceC1735820vA9 {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Set<String> LIZIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"v1/message/send", "v2/conversation/create", "v1/message/get_by_user", "v1/stranger/get_messages"});
        public static final Lazy<String> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(547));
        public static final Lazy<PlatformApi> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(405));

        public static IMError LIZIZ(Throwable th) {
            IMError.Builder builderLIZIZ = IMError.LIZIZ();
            builderLIZIZ.LIZ.LJIIIIZZ = th;
            if (th instanceof ApiServerException) {
                ApiServerException apiServerException = (ApiServerException) th;
                builderLIZIZ.LIZ.LIZIZ = apiServerException.getErrorCode();
                builderLIZIZ.LIZ.LIZJ = apiServerException.getErrorMsg();
                builderLIZIZ.LIZ.LJI = apiServerException.getResponse();
            }
            if (th instanceof CronetIOException) {
                builderLIZIZ.LIZ.LJIIIZ = ((CronetIOException) th).getCronetInternalErrorCode();
            }
            IMError iMError = builderLIZIZ.LIZ;
            Intrinsics.checkNotNullExpressionValue(iMError, "build(...)");
            return iMError;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0089  */
        /* JADX WARN: Type inference failed for: r6v3, types: [X.0jgJ] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZLLL(X.C20438514rU r17, X.C1745310vPS r18) {
            /*
                Method dump skipped, instructions count: 457
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.iescore.api.PlatformApi.Companion.LIZLLL(X.14rU, X.0vPS):void");
        }

        public static String LIZ(String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            boolean z = false;
            if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
                if (StringsKt___StringsKt.last(str) == '/') {
                    str = str.substring(0, str.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
                }
                int length = str.length();
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    if (str.charAt(i) == '?') {
                        if (i > 0) {
                            z = true;
                        }
                    } else {
                        i++;
                    }
                }
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append('&');
                    sb.append(str2);
                    sb.append('=');
                    sb.append(str3);
                    return StringBuilderCache.release(sb);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append('?');
                sb2.append(str2);
                sb2.append('=');
                sb2.append(str3);
                return StringBuilderCache.release(sb2);
            }
            return str;
        }

        public final void LIZJ(boolean z, C1745310vPS callback, TokenManager$doFetchTask$3 provider) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            Intrinsics.checkNotNullParameter(provider, "provider");
            ImApi imApi = C1750380vXd.LIZ;
            int i = 0;
            boolean zLIZIZ = IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getXPlanService().LIZIZ();
            if (z && zLIZIZ && !C1754050vdY.LJ().LIZ.getBoolean("user_x_active", false)) {
                i = 1;
            }
            String str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(provider).second;
            ImApi imApi2 = C1750380vXd.LIZ;
            Map<String, Boolean> map = ImSceneSayHelloHelper.LIZ;
            imApi2.fetchMixInit(str, 0, i, 0L, 1).map(new AFunctionS239S0000000_41(0)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS925S0100000_41(callback, (IRequestListener<RebootMiscModel>) 43), 28), new AConsumerS128S0100000_41((Function1) new ALambdaS925S0100000_41(callback, (IRequestListener<RebootMiscModel>) 44), 28));
        }
    }
}
