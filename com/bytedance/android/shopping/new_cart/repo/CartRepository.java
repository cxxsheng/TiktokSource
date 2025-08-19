package com.bytedance.android.shopping.new_cart.repo;

import X.C356140Dqz;
import X.C359780Dwr;
import X.C359960Dx9;
import X.C360400Dxr;
import X.C360930Dyi;
import X.C363210E5s;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.android.shopping.new_cart.params.CartParams;
import com.bytedance.android.shopping.new_cart.repo.CartRepository;
import com.bytedance.android.shopping.new_cart.router.NewCartStarter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class CartRepository {
    public static final CartRepository INSTANCE = new CartRepository();
    public static final Keva cartKeva = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ecom_cart_storage", 1);

    public final String getCacheSourceType() {
        String string = cartKeva.getString("cart_cache_source", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final Observable<SsResponse<String>> firstQuery(C356140Dqz req) {
        Intrinsics.checkNotNullParameter(req, "req");
        CartApi.LIZ.getClass();
        return ((CartApi) ECNetworkService.INSTANCE.create("https://ec.ecombdapi.com/", CartApi.class)).getQuery(10485760, req);
    }

    public final Observable<C359960Dx9> queryForCoupon(Object req) {
        Intrinsics.checkNotNullParameter(req, "req");
        CartApi.LIZ.getClass();
        return ((CartApi) ECNetworkService.INSTANCE.create("https://ec.ecombdapi.com/", CartApi.class)).getCouponSchema(req);
    }

    @DebugMetadata(c = "com.bytedance.android.shopping.new_cart.repo.CartRepository$setResponse$1", f = "CartRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.shopping.new_cart.repo.CartRepository$setResponse$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2428121 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $responseBody;
        public final /* synthetic */ String $source;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2428121(String str, String str2, Continuation<? super C2428121> continuation) {
            super(2, continuation);
            this.$responseBody = str;
            this.$source = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2428121(this.$responseBody, this.$source, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                C360400Dxr c360400Dxr = C360400Dxr.LIZ;
                final String str = this.$responseBody;
                final String str2 = this.$source;
                c360400Dxr.LIZLLL(new Runnable() { // from class: X.0Dx4
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String message;
                        JSONObject jSONObjectOptJSONObject;
                        JSONObject jSONObjectOptJSONObject2;
                        JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(str);
                        if (jSONObjectOrNull != null && (jSONObjectOptJSONObject = jSONObjectOrNull.optJSONObject("yata_data")) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("global")) != null) {
                            KtSafeMethodExtensionKt.safePut(jSONObjectOptJSONObject2, "load_from_cache", ProfileManager.VERSION);
                        }
                        Keva keva = CartRepository.cartKeva;
                        keva.storeStringJustDisk("cart_query_response", String.valueOf(jSONObjectOrNull));
                        keva.storeLong("cart_query_response_timestamp", System.currentTimeMillis());
                        keva.storeString("cart_uid", ECUserService.INSTANCE.getCurrentUserId());
                        String str3 = str2;
                        if (str3 != null) {
                            keva.storeString("cart_cache_source", str3);
                        }
                        C360400Dxr c360400Dxr2 = C360400Dxr.LIZ;
                        String str4 = str2;
                        if (str4 == null) {
                            str4 = "";
                        }
                        C360400Dxr.LIZIZ("success", str4);
                        try {
                            NewCartStarter.LJIJI = (DownLinkDataResponse) GsonUtil.LIZ().fromJson(String.valueOf(jSONObjectOrNull), DownLinkDataResponse.class);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.sh.new7.rep3.CartRepository$setResponse$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            C360400Dxr c360400Dxr3 = C360400Dxr.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(e.getMessage());
                            sb.append('-');
                            Throwable cause = e.getCause();
                            if (cause != null) {
                                message = cause.getMessage();
                            } else {
                                message = null;
                            }
                            sb.append(message);
                            C360400Dxr.LJIIIIZZ("cacheResponse transformToDTO", StringBuilderCache.release(sb), null, MapsKt__MapsKt.emptyMap());
                            ECExceptionMonitor.ensureNotReachHere(e);
                        }
                    }
                }, "storage cache response");
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final boolean isResponseValid(String str) {
        boolean z;
        String str2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Keva keva = cartKeva;
        long j = jCurrentTimeMillis - keva.getLong("cart_query_response_timestamp", 0L);
        int iLIZJ = ECSettingKeys.getEC_CART_CONFIG().LIZJ() * 1000;
        if (1 <= j && j <= iLIZJ) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            str2 = "cache_duration_invalid";
        } else if (!keva.contains("cart_query_response")) {
            str2 = "cache_response_empty";
        } else if (Intrinsics.areEqual(keva.getString("cart_uid", ""), ECUserService.INSTANCE.getCurrentUserId())) {
            str2 = "";
        } else {
            str2 = "cache_not_current_user";
        }
        if (str2.length() == 0) {
            return true;
        }
        keva.clear();
        C360400Dxr c360400Dxr = C360400Dxr.LIZ;
        if (str == null) {
            str = "";
        }
        String string = keva.getString("cart_cache_source", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        C360400Dxr.LIZ(str2, str, string);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0053  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse parseResponse(java.lang.String r11) throws java.lang.Throwable {
        /*
            java.lang.String r3 = "parse response to DownLinkDataResponse error"
            java.lang.String r2 = "getString(...)"
            java.lang.String r5 = "cart_cache_source"
            com.bytedance.android.shopping.new_cart.repo.CartRepository r0 = com.bytedance.android.shopping.new_cart.repo.CartRepository.INSTANCE
            boolean r0 = r0.isResponseValid(r11)
            r7 = 0
            if (r0 == 0) goto Ld1
            com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse r0 = com.bytedance.android.shopping.new_cart.router.NewCartStarter.LJIJI
            if (r0 != 0) goto Ld1
            kotlin.Lazy r0 = com.bytedance.android.shopping.new_cart.utils.CartCommonLog.LIZ
            java.lang.String r1 = "NewCartStarter"
            com.bytedance.android.shopping.new_cart.repo.CartRepository$parseResponse$1 r0 = new com.bytedance.android.shopping.new_cart.repo.CartRepository$parseResponse$1
            r0.<init>()
            com.bytedance.android.shopping.new_cart.repo.CartRepository$parseResponse$1 r0 = (com.bytedance.android.shopping.new_cart.repo.CartRepository.AnonymousClass1) r0
            com.bytedance.android.shopping.new_cart.utils.CartCommonLog.LIZ(r1, r0)
            com.bytedance.keva.Keva r8 = com.bytedance.android.shopping.new_cart.repo.CartRepository.cartKeva
            java.lang.String r0 = "cart_query_response"
            java.lang.String r4 = ""
            java.lang.String r6 = r8.getStringJustDisk(r0, r4)
            r10 = 0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)     // Catch: com.google.gson.JsonParseException -> L6c java.lang.Throwable -> Lbc
            int r0 = r6.length()     // Catch: com.google.gson.JsonParseException -> L6c java.lang.Throwable -> Lbc
            if (r0 != 0) goto L37
            r10 = 1
            goto L38
        L37:
            r10 = 0
        L38:
            com.google.gson.Gson r1 = com.bytedance.android.ec.core.utils.GsonUtil.LIZ()     // Catch: java.lang.Throwable -> L68 com.google.gson.JsonParseException -> L6a
            java.lang.Class<com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse> r0 = com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse.class
            java.lang.Object r1 = r1.fromJson(r6, r0)     // Catch: java.lang.Throwable -> L68 com.google.gson.JsonParseException -> L6a
            com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse r1 = (com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse) r1     // Catch: java.lang.Throwable -> L68 com.google.gson.JsonParseException -> L6a
            if (r1 == 0) goto L53
            java.lang.Integer r0 = r1.getStatusCode()     // Catch: java.lang.Throwable -> L68 com.google.gson.JsonParseException -> L6a
            if (r0 == 0) goto L53
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L68 com.google.gson.JsonParseException -> L6a
            if (r0 != 0) goto L53
            goto L54
        L53:
            r10 = 1
        L54:
            com.bytedance.android.shopping.new_cart.router.NewCartStarter.LJIJI = r1     // Catch: com.google.gson.JsonParseException -> L6c java.lang.Throwable -> Lbc
            if (r10 == 0) goto L67
            X.0Dxr r0 = X.C360400Dxr.LIZ
            if (r11 != 0) goto L5d
            r11 = r4
        L5d:
            java.lang.String r0 = r8.getString(r5, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            X.C360400Dxr.LIZ(r3, r11, r0)
        L67:
            return r1
        L68:
            r1 = move-exception
            goto Lbd
        L6a:
            r9 = move-exception
            goto L6d
        L6c:
            r9 = move-exception
        L6d:
            java.lang.String r8 = "c.b.a.sh.new7.rep3.car10"
            java.lang.String r6 = "pares1"
            java.lang.String r1 = "com/google/gson/JsonParseException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r9, r8, r6, r1, r0)     // Catch: java.lang.Throwable -> Lbc
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r9)     // Catch: java.lang.Throwable -> Lbc
            X.0Dxr r0 = X.C360400Dxr.LIZ     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r6 = "transformToDTO"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r0 = r9.getMessage()     // Catch: java.lang.Throwable -> Lbc
            r1.append(r0)     // Catch: java.lang.Throwable -> Lbc
            r0 = 45
            r1.append(r0)     // Catch: java.lang.Throwable -> Lbc
            java.lang.Throwable r0 = r9.getCause()     // Catch: java.lang.Throwable -> Lbc
            if (r0 == 0) goto La8
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> Lbc
        L99:
            r1.append(r0)     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lbc
            java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()     // Catch: java.lang.Throwable -> Lbc
            X.C360400Dxr.LJIIIIZZ(r6, r1, r7, r0)     // Catch: java.lang.Throwable -> Lbc
            goto Laa
        La8:
            r0 = r7
            goto L99
        Laa:
            if (r10 == 0) goto Lbb
            if (r11 != 0) goto Laf
            r11 = r4
        Laf:
            com.bytedance.keva.Keva r0 = com.bytedance.android.shopping.new_cart.repo.CartRepository.cartKeva
            java.lang.String r0 = r0.getString(r5, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            X.C360400Dxr.LIZ(r3, r11, r0)
        Lbb:
            return r7
        Lbc:
            r1 = move-exception
        Lbd:
            if (r10 == 0) goto Ld0
            X.0Dxr r0 = X.C360400Dxr.LIZ
            if (r11 != 0) goto Lc4
            r11 = r4
        Lc4:
            com.bytedance.keva.Keva r0 = com.bytedance.android.shopping.new_cart.repo.CartRepository.cartKeva
            java.lang.String r0 = r0.getString(r5, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            X.C360400Dxr.LIZ(r3, r11, r0)
        Ld0:
            throw r1
        Ld1:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.new_cart.repo.CartRepository.parseResponse(java.lang.String):com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0049 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse transformToDTO(com.bytedance.retrofit2.SsResponse<java.lang.String> r10) {
        /*
            r9 = this;
            java.lang.String r4 = "biz_status_code"
            java.lang.String r0 = "response"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r3 = 0
            boolean r0 = r10.isSuccessful()     // Catch: java.lang.Throwable -> L5c
            if (r0 == 0) goto L21
            java.lang.Object r1 = r10.body()     // Catch: java.lang.Throwable -> L5c
            java.lang.String r0 = "body(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L5c
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1     // Catch: java.lang.Throwable -> L5c
            int r0 = r1.length()     // Catch: java.lang.Throwable -> L5c
            if (r0 == 0) goto L21
            r8 = 0
            goto L22
        L21:
            r8 = 1
        L22:
            com.google.gson.Gson r2 = com.bytedance.android.ec.core.utils.GsonUtil.LIZ()     // Catch: java.lang.Throwable -> L59
            java.lang.Object r1 = r10.body()     // Catch: java.lang.Throwable -> L59
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L59
            java.lang.Class<com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse> r0 = com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse.class
            java.lang.Object r5 = r2.fromJson(r1, r0)     // Catch: java.lang.Throwable -> L59
            com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse r5 = (com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse) r5     // Catch: java.lang.Throwable -> L59
            if (r5 == 0) goto L4d
            java.lang.Integer r0 = r5.getStatusCode()     // Catch: java.lang.Throwable -> L43
            if (r0 == 0) goto L49
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L43
            if (r0 != 0) goto L49
            goto L45
        L43:
            r7 = move-exception
            goto L5f
        L45:
            if (r8 == 0) goto L58
            if (r5 == 0) goto L4d
        L49:
            java.lang.Integer r3 = r5.getStatusCode()
        L4d:
            kotlin.Pair r0 = kotlin.TuplesKt.to(r4, r3)
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r0)
            r9.reportForNetworkErr(r10, r0)
        L58:
            return r5
        L59:
            r7 = move-exception
            r5 = r3
            goto L5f
        L5c:
            r7 = move-exception
            r5 = r3
            r8 = 0
        L5f:
            java.lang.String r6 = "c.b.a.sh.new7.rep3.car10"
            java.lang.String r2 = "tra2tdto"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r6, r2, r1, r0)     // Catch: java.lang.Throwable -> Laf
            X.0Dxr r0 = X.C360400Dxr.LIZ     // Catch: java.lang.Throwable -> Laf
            java.lang.String r2 = "transformToDTO"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Laf
            java.lang.String r0 = r7.getMessage()     // Catch: java.lang.Throwable -> Laf
            r1.append(r0)     // Catch: java.lang.Throwable -> Laf
            r0 = 45
            r1.append(r0)     // Catch: java.lang.Throwable -> Laf
            java.lang.Throwable r0 = r7.getCause()     // Catch: java.lang.Throwable -> Laf
            if (r0 == 0) goto L97
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> Laf
        L88:
            r1.append(r0)     // Catch: java.lang.Throwable -> Laf
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Laf
            java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()     // Catch: java.lang.Throwable -> Laf
            X.C360400Dxr.LJIIIIZZ(r2, r1, r3, r0)     // Catch: java.lang.Throwable -> Laf
            goto L99
        L97:
            r0 = r3
            goto L88
        L99:
            if (r8 == 0) goto Lac
            if (r5 == 0) goto Lad
            java.lang.Integer r0 = r5.getStatusCode()
        La1:
            kotlin.Pair r0 = kotlin.TuplesKt.to(r4, r0)
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r0)
            r9.reportForNetworkErr(r10, r0)
        Lac:
            return r3
        Lad:
            r0 = r3
            goto La1
        Laf:
            r1 = move-exception
            if (r8 == 0) goto Lc3
            if (r5 == 0) goto Lb8
            java.lang.Integer r3 = r5.getStatusCode()
        Lb8:
            kotlin.Pair r0 = kotlin.TuplesKt.to(r4, r3)
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r0)
            r9.reportForNetworkErr(r10, r0)
        Lc3:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.new_cart.repo.CartRepository.transformToDTO(com.bytedance.retrofit2.SsResponse):com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse");
    }

    private final void reportForNetworkErr(final SsResponse<String> ssResponse, final Map<String, ? extends Object> map) {
        C360400Dxr.LIZ.LIZLLL(new Runnable() { // from class: X.0Dxs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object next;
                List<Header> listHeaders = ssResponse.headers();
                Intrinsics.checkNotNullExpressionValue(listHeaders, "headers(...)");
                Iterator<T> it = listHeaders.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((Header) next).getName(), "x-tt-logid")) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Header header = (Header) next;
                if (header != null) {
                    Map<String, Object> map2 = map;
                    SsResponse<String> ssResponse2 = ssResponse;
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("x_tt_logid", header.getValue()));
                    mapMutableMapOf.putAll(map2);
                    mapMutableMapOf.put("error_body", ssResponse2.errorBody().toString());
                    mapMutableMapOf.put("net_status", Integer.valueOf(ssResponse2.code()));
                    mapMutableMapOf.put("content_length", Integer.valueOf(ssResponse2.body().length()));
                    C360400Dxr c360400Dxr = C360400Dxr.LIZ;
                    C360400Dxr.LIZIZ.LIZ("cart_net_error_logid", null, null, mapMutableMapOf);
                }
            }
        }, "reportForNetworkErr");
    }

    public final void setResponse(String responseBody, String str) {
        Intrinsics.checkNotNullParameter(responseBody, "responseBody");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new C2428121(responseBody, str, null), 3, null);
    }

    public final Observable<SsResponse<String>> query(C360930Dyi objectContainer, String queryScene, long j) {
        String anchorCartId;
        String transparentParams;
        Map<String, String> schemaParamsOrCreate;
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        Intrinsics.checkNotNullParameter(queryScene, "queryScene");
        CartApi.LIZ.getClass();
        CartApi cartApi = (CartApi) ECNetworkService.INSTANCE.create("https://ec.ecombdapi.com/", CartApi.class);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        CartParams cartParams = objectContainer.LIZIZ.LJIIL;
        if (cartParams != null && (schemaParamsOrCreate = cartParams.getSchemaParamsOrCreate()) != null) {
            linkedHashMap.putAll(schemaParamsOrCreate);
        }
        Pair[] pairArr = new Pair[11];
        C359780Dwr c359780Dwr = objectContainer.LIZIZ;
        Intrinsics.checkNotNullParameter(c359780Dwr, "<this>");
        pairArr[0] = TuplesKt.to("selected_cart_ids", CollectionsKt___CollectionsKt.joinToString$default(c359780Dwr.LIZJ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        C359780Dwr c359780Dwr2 = objectContainer.LIZIZ;
        Intrinsics.checkNotNullParameter(c359780Dwr2, "<this>");
        pairArr[1] = TuplesKt.to("selected_shop_ids", CollectionsKt___CollectionsKt.joinToString$default(c359780Dwr2.LIZLLL, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        pairArr[2] = TuplesKt.to("source_type", "104");
        pairArr[3] = TuplesKt.to("page_name", "product_cart_page");
        pairArr[4] = TuplesKt.to("page_type", "YATA_Android");
        pairArr[5] = TuplesKt.to("query_scene", queryScene);
        CartParams cartParams2 = objectContainer.LIZIZ.LJIIL;
        String str = "";
        if (cartParams2 == null || (anchorCartId = cartParams2.getAnchorCartId()) == null) {
            anchorCartId = "";
        }
        pairArr[6] = TuplesKt.to("anchor_cart_id", anchorCartId);
        pairArr[7] = TuplesKt.to("uplink_version", Long.valueOf(j));
        CartParams cartParams3 = objectContainer.LIZIZ.LJIIL;
        if (cartParams3 != null) {
            transparentParams = cartParams3.getTransparentParams();
        } else {
            transparentParams = null;
        }
        pairArr[8] = TuplesKt.to("transparent_params", transparentParams);
        pairArr[9] = TuplesKt.to("session_id", objectContainer.LIZIZ.LJII);
        pairArr[10] = TuplesKt.to("current_cart_height_percent", String.valueOf(objectContainer.LIZIZ.LJIIJJI));
        linkedHashMap.putAll(MapsKt__MapsKt.mapOf(pairArr));
        Map map = MapsKt__MapsKt.toMap(linkedHashMap);
        String strLJIILL = objectContainer.LIZIZ.LIZ.invoke().LJIILL();
        if (strLJIILL == null) {
            strLJIILL = "";
        }
        YaTaInstance yaTaInstanceInvoke = objectContainer.LIZIZ.LIZ.invoke();
        yaTaInstanceInvoke.getClass();
        String strLIZ = C363210E5s.LIZ(C363210E5s.LIZIZ(yaTaInstanceInvoke, null), yaTaInstanceInvoke, null, null);
        if (strLIZ != null) {
            str = strLIZ;
        }
        return cartApi.getQuery(10485760, new C356140Dqz(map, strLJIILL, str, "1.21.0"));
    }
}
