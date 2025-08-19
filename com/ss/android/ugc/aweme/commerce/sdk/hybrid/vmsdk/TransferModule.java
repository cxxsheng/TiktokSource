package com.ss.android.ugc.aweme.commerce.sdk.hybrid.vmsdk;

import X.C1292480jd5;
import X.C1517040pTH;
import X.C1517080pTL;
import X.C1517090pTM;
import X.C978530bSi;
import Y.AConsumerS118S0100000_31;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.vmsdk.jsbridge.JSMethod;
import com.bytedance.vmsdk.jsbridge.JSModule;
import com.bytedance.vmsdk.jsbridge.utils.Callback;
import com.bytedance.vmsdk.jsbridge.utils.JavaOnlyMap;
import com.bytedance.vmsdk.jsbridge.utils.ReadableArray;
import com.bytedance.vmsdk.jsbridge.utils.ReadableMap;
import com.bytedance.vmsdk.jsbridge.utils.ReadableMapKeySetIterator;
import com.bytedance.vmsdk.jsbridge.utils.ReadableType;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.vmsdk.TransferApi;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.vmsdk.TransferModule;
import com.ss.android.ugc.aweme.commerce.sdk.intercepter.ECTransferInterceptorEvent;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS126S1000000_31;
import kotlin.jvm.internal.ALambdaS504S0200000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class TransferModule extends JSModule {
    public static final C1517090pTM Companion = new Object() { // from class: X.0pTM
    };
    public final Context context;
    public ECTransferInterceptorEvent event;
    public final Lazy netService$delegate;
    public C1517080pTL params;

    public final Context getContext() {
        return this.context;
    }

    public final ECTransferInterceptorEvent getEvent() {
        return this.event;
    }

    public final C1517080pTL getParams() {
        return this.params;
    }

    private final C1292480jd5 getNetService() {
        return (C1292480jd5) this.netService$delegate.getValue();
    }

    public final void reportInterfaceError() {
        ECTransferInterceptorEvent eCTransferInterceptorEvent = this.event;
        if (eCTransferInterceptorEvent != null) {
            eCTransferInterceptorEvent.LJIIL = System.currentTimeMillis();
        }
        ECTransferInterceptorEvent eCTransferInterceptorEvent2 = this.event;
        if (eCTransferInterceptorEvent2 != null) {
            eCTransferInterceptorEvent2.LIZJ = "接口错误";
        }
        ECTransferInterceptorEvent eCTransferInterceptorEvent3 = this.event;
        if (eCTransferInterceptorEvent3 != null) {
            eCTransferInterceptorEvent3.LIZ();
        }
    }

    public final void setEvent(ECTransferInterceptorEvent eCTransferInterceptorEvent) {
        this.event = eCTransferInterceptorEvent;
    }

    public final void setParams(C1517080pTL c1517080pTL) {
        this.params = c1517080pTL;
    }

    public final void preload(String str) {
        AwemeAdRankUtilsKt.LIZJ(new ALambdaS126S1000000_31(str, 8));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransferModule(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.netService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(272));
    }

    @JSMethod
    public final void openSchema(final String str) {
        ECTransferInterceptorEvent eCTransferInterceptorEvent = this.event;
        if (eCTransferInterceptorEvent != null) {
            eCTransferInterceptorEvent.LJIIL = System.currentTimeMillis();
        }
        C978530bSi.LIZ.getClass();
        C978530bSi.LIZIZ.post(new Runnable() { // from class: X.0pTK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1517080pTL params;
                Function1<String, Unit> function1;
                Function1<String, Unit> function12;
                if (this.a.getParams() != null && ((params = this.a.getParams()) == null || !params.LIZIZ)) {
                    C1517080pTL params2 = this.a.getParams();
                    if (params2 != null) {
                        params2.LIZIZ = true;
                    }
                    String str2 = str;
                    if (str2 != null && str2.length() != 0) {
                        ECTransferInterceptorEvent event = this.a.getEvent();
                        if (event != null) {
                            event.LIZIZ = false;
                        }
                        ECTransferInterceptorEvent event2 = this.a.getEvent();
                        if (event2 != null) {
                            event2.LJIILJJIL = str;
                        }
                        ECTransferInterceptorEvent event3 = this.a.getEvent();
                        if (event3 != null) {
                            event3.LIZ();
                        }
                        C1517080pTL params3 = this.a.getParams();
                        if (params3 != null && (function12 = params3.LIZ) != null) {
                            function12.invoke(str);
                        }
                        this.a.preload(str);
                    } else {
                        ECTransferInterceptorEvent event4 = this.a.getEvent();
                        if (event4 != null) {
                            event4.LIZIZ = true;
                        }
                        ECTransferInterceptorEvent event5 = this.a.getEvent();
                        if (event5 != null) {
                            event5.LIZJ = "JS错误";
                        }
                        ECTransferInterceptorEvent event6 = this.a.getEvent();
                        if (event6 != null) {
                            event6.LIZ();
                        }
                        C1517080pTL params4 = this.a.getParams();
                        if (params4 != null && (function1 = params4.LIZ) != null) {
                            function1.invoke("");
                        }
                    }
                }
                this.a.setParams(null);
                this.a.setEvent(null);
            }
        });
    }

    private final boolean isHttpUrl(String str) {
        if (str == null) {
            return false;
        }
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String lowerCase = str.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (!StringsKt__StringsJVMKt.startsWith$default(lowerCase, "http://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(lowerCase, "https://", false, 2, null)) {
            return false;
        }
        return true;
    }

    public final JSONObject toJSONObjectOrNull(String str) {
        try {
            if (StringUtilKt.isNotNullOrEmpty(str)) {
                return new JSONObject(str);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.hy.vms.tra44", "tjsonobornu", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public final JavaOnlyMap toJavaOnlyMap(JSONObject jSONObject) {
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            javaOnlyMap.put(next, jSONObject.optString(next));
        }
        return javaOnlyMap;
    }

    public final JSONArray toJSONArray$aweme_shopping_release(ReadableArray readableArray) throws JSONException {
        Intrinsics.checkNotNullParameter(readableArray, "<this>");
        JSONArray jSONArray = new JSONArray();
        int size = readableArray.size();
        for (int i = 0; i < size; i++) {
            ReadableType type = readableArray.getType(i);
            if (type != null) {
                switch (C1517040pTH.LIZ[type.ordinal()]) {
                    case 1:
                        jSONArray.put(readableArray.getBoolean(i));
                        break;
                    case 2:
                        jSONArray.put(readableArray.getLong(i));
                        break;
                    case 3:
                        jSONArray.put(readableArray.getDouble(i));
                        break;
                    case 4:
                        jSONArray.put(readableArray.getString(i));
                        break;
                    case 5:
                        ReadableMap map = readableArray.getMap(i);
                        Intrinsics.checkNotNullExpressionValue(map, "getMap(...)");
                        jSONArray.put(toJSONObject$aweme_shopping_release(map));
                        break;
                    case 6:
                        ReadableArray array = readableArray.getArray(i);
                        Intrinsics.checkNotNullExpressionValue(array, "getArray(...)");
                        jSONArray.put(toJSONArray$aweme_shopping_release(array));
                        break;
                    case 7:
                        jSONArray.put(JSONObject.NULL);
                        break;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to convert type in ReadableMap: ");
            sb.append(type);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
        return jSONArray;
    }

    public final JSONObject toJSONObject$aweme_shopping_release(ReadableMap readableMap) throws JSONException {
        Intrinsics.checkNotNullParameter(readableMap, "<this>");
        JSONObject jSONObject = new JSONObject();
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            ReadableType type = readableMap.getType(strNextKey);
            if (type != null) {
                switch (C1517040pTH.LIZ[type.ordinal()]) {
                    case 1:
                        jSONObject.put(strNextKey, readableMap.getBoolean(strNextKey));
                        break;
                    case 2:
                        jSONObject.put(strNextKey, readableMap.getLong(strNextKey));
                        break;
                    case 3:
                        jSONObject.put(strNextKey, readableMap.getDouble(strNextKey));
                        break;
                    case 4:
                        jSONObject.put(strNextKey, readableMap.getString(strNextKey));
                        break;
                    case 5:
                        ReadableMap map = readableMap.getMap(strNextKey);
                        Intrinsics.checkNotNullExpressionValue(map, "getMap(...)");
                        jSONObject.put(strNextKey, toJSONObject$aweme_shopping_release(map));
                        break;
                    case 6:
                        ReadableArray array = readableMap.getArray(strNextKey);
                        Intrinsics.checkNotNullExpressionValue(array, "getArray(...)");
                        jSONObject.put(strNextKey, toJSONArray$aweme_shopping_release(array));
                        break;
                    case 7:
                        jSONObject.put(strNextKey, JSONObject.NULL);
                        break;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to convert type in ReadableMap: ");
            sb.append(type);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
        return jSONObject;
    }

    public final Map<String, String> toStringMap$aweme_shopping_release(ReadableMap readableMap) {
        Intrinsics.checkNotNullParameter(readableMap, "<this>");
        HashMap map = new HashMap();
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            ReadableType type = readableMap.getType(strNextKey);
            if (type != null) {
                switch (C1517040pTH.LIZ[type.ordinal()]) {
                    case 1:
                        map.put(strNextKey, String.valueOf(readableMap.getBoolean(strNextKey)));
                        break;
                    case 2:
                        map.put(strNextKey, String.valueOf(readableMap.getLong(strNextKey)));
                        break;
                    case 3:
                        map.put(strNextKey, String.valueOf(readableMap.getDouble(strNextKey)));
                        break;
                    case 4:
                        String string = readableMap.getString(strNextKey);
                        string.toString();
                        map.put(strNextKey, string);
                        break;
                    case 5:
                        ReadableMap map2 = readableMap.getMap(strNextKey);
                        Intrinsics.checkNotNullExpressionValue(map2, "getMap(...)");
                        map.put(strNextKey, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(toJSONObject$aweme_shopping_release(map2)));
                        break;
                    case 6:
                        ReadableArray array = readableMap.getArray(strNextKey);
                        Intrinsics.checkNotNullExpressionValue(array, "getArray(...)");
                        map.put(strNextKey, toJSONArray$aweme_shopping_release(array).toString());
                        break;
                    case 7:
                        map.put(strNextKey, JSONObject.NULL.toString());
                        break;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to convert type in ReadableMap: ");
            sb.append(type);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
        return map;
    }

    @JSMethod
    public final void sendLogV3(String eventName, ReadableMap readableMap) {
        Map<String, String> stringMap$aweme_shopping_release;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (readableMap != null) {
            stringMap$aweme_shopping_release = toStringMap$aweme_shopping_release(readableMap);
        } else {
            stringMap$aweme_shopping_release = null;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, stringMap$aweme_shopping_release, "com.ss.android.ugc.aweme.commerce.sdk.hybrid.vmsdk.TransferModule", "com.ss.android.ugc.aweme.commerce.sdk.hybrid.vmsdk.TransferModule", "sendLogV3", "(Ljava/lang/String;Lcom/bytedance/vmsdk/jsbridge/utils/ReadableMap;)V", "0");
    }

    @JSMethod
    public final void fetch(final String url, ReadableMap readableMap, final String method, Callback callback, ReadableMap readableMap2, ReadableMap readableMap3) throws JSONException {
        final Map<String, String> stringMap$aweme_shopping_release;
        final Map<String, String> stringMap$aweme_shopping_release2;
        final Map<String, String> stringMap$aweme_shopping_release3;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (readableMap != null) {
            stringMap$aweme_shopping_release = toStringMap$aweme_shopping_release(readableMap);
        } else {
            stringMap$aweme_shopping_release = null;
        }
        if (readableMap2 != null) {
            stringMap$aweme_shopping_release2 = toStringMap$aweme_shopping_release(readableMap2);
        } else {
            stringMap$aweme_shopping_release2 = null;
        }
        if (readableMap3 != null) {
            stringMap$aweme_shopping_release3 = toStringMap$aweme_shopping_release(readableMap3);
        } else {
            stringMap$aweme_shopping_release3 = null;
        }
        if (!isHttpUrl(url)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 0);
            jSONObject.put("msg", "url error, not http url");
            callback.invoke(jSONObject);
            reportInterfaceError();
            return;
        }
        final TransferApi transferApi = (TransferApi) getNetService().create(url, TransferApi.class, null);
        Observable.create(new ObservableOnSubscribe() { // from class: X.0G58
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<JSONObject> emitter) {
                Object objCreateFailure;
                Call<String> callFetchGet;
                SsResponse<String> ssResponseExecute;
                String strBody;
                JSONObject jSONObjectOrNull;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                String str = method;
                TransferApi transferApi2 = transferApi;
                String str2 = url;
                Map<String, String> map = stringMap$aweme_shopping_release3;
                Map<String, String> map2 = stringMap$aweme_shopping_release;
                Map<String, String> map3 = stringMap$aweme_shopping_release2;
                TransferModule transferModule = this;
                try {
                    Locale ROOT = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    String lowerCase = str.toLowerCase(ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (Intrinsics.areEqual("post", lowerCase)) {
                        if (transferApi2 != null) {
                            callFetchGet = transferApi2.fetchPost(str2, map, map2, map3);
                            if (callFetchGet == null && (ssResponseExecute = callFetchGet.execute()) != null && (strBody = ssResponseExecute.body()) != null && (jSONObjectOrNull = transferModule.toJSONObjectOrNull(strBody)) != null) {
                                emitter.onNext(jSONObjectOrNull);
                                objCreateFailure = Unit.INSTANCE;
                            }
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        objCreateFailure = Boolean.valueOf(emitter.tryOnError(new Throwable("empty response error !")));
                        Result.m1866constructorimpl(objCreateFailure);
                    } else {
                        if (transferApi2 != null) {
                            callFetchGet = transferApi2.fetchGet(str2, map, map2);
                            if (callFetchGet == null) {
                            }
                        }
                        objCreateFailure = Boolean.valueOf(emitter.tryOnError(new Throwable("empty response error !")));
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.hy.vms.TransferModule$fetch$2", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    emitter.tryOnError(thM1869exceptionOrNullimpl);
                }
            }
        }).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS118S0100000_31((Function1) new ALambdaS504S0200000_31(this, callback, 62), 18), new AConsumerS118S0100000_31((Function1) new ALambdaS504S0200000_31(this, callback, 63), 18));
    }
}
