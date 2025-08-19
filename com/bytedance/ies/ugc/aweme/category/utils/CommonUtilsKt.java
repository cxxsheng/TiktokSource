package com.bytedance.ies.ugc.aweme.category.utils;

import O.O;
import X.AbstractC20793016Ib;
import X.C02JN;
import X.C03B7;
import X.C03BC;
import X.C1067440dm7;
import X.C1HGI;
import X.InterfaceC1067450dm8;
import Y.AConsumerS106S0100000_19;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class CommonUtilsKt {
    public static final /* synthetic */ int LIZ = 0;

    public static final boolean LJIILL(Boolean bool) {
        return Intrinsics.areEqual(bool, Boolean.TRUE);
    }

    public static final boolean LJIIL(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (jSONObject.length() == 0) {
            return true;
        }
        return false;
    }

    public static final boolean LJIILJJIL(Boolean bool) {
        return !Intrinsics.areEqual(bool, Boolean.TRUE);
    }

    public static final JSONObject LJIIZILJ(Pair<String, ? extends Object>... pairs) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        return LJJII(ArraysKt___ArraysKt.asIterable(pairs));
    }

    public static final <T> Lazy<T> LJJIIZ(Function0<? extends T> initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        return LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) initializer);
    }

    public static final boolean LJIILIIL(String str) {
        if (str != null && !StringsKt__StringsKt.isBlank(str) && !Intrinsics.areEqual(str, "{}")) {
            return false;
        }
        return true;
    }

    public static final <T> Observable<T> LJIJ(Observable<T> observable) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Observable<T> observableObserveOn = observable.observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    public static final <T> Observable<T> LJJIFFI(Observable<T> observable) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Observable<T> observableSubscribeOn = observable.subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    public static final Iterable<Pair<String, Object>> LJII(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        C02JN c02jn = new C02JN(jSONObject);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(c02jn, 10));
        Iterator<String> it = c02jn.iterator();
        while (it.hasNext()) {
            String next = it.next();
            arrayList.add(TuplesKt.to(next, jSONObject.opt(next)));
        }
        return arrayList;
    }

    public static final <K, V> Map<K, V> LJIIIZ(Map<K, ? extends V> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<K, ? extends V> entry : map.entrySet()) {
            if (entry.getValue() != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    public static final FragmentActivity LJIIJ(Context context) {
        while (context != null) {
            if (context instanceof FragmentActivity) {
                return (FragmentActivity) context;
            }
            if (context instanceof ContextWrapper) {
                context = ((ContextWrapper) context).getBaseContext();
            } else {
                throw new IllegalStateException("The Context is not an FragmentActivity");
            }
        }
        throw new IllegalStateException("The Context is not an FragmentActivity");
    }

    public static final Map<String, String> LJIIJJI(Uri uri) {
        Pair pair;
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        List<String> listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(queryParameterNames);
        ArrayList arrayList = new ArrayList();
        for (String str : listFilterNotNull) {
            String queryParameter = uri.getQueryParameter(str);
            if (queryParameter != null && (pair = TuplesKt.to(str, queryParameter)) != null) {
                arrayList.add(pair);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        MapsKt.toMap(arrayList, linkedHashMap);
        return linkedHashMap;
    }

    public static final JSONArray LJIILLIIL(Object... items) {
        Intrinsics.checkNotNullParameter(items, "items");
        Iterable iterableAsIterable = ArraysKt___ArraysKt.asIterable(items);
        Intrinsics.checkNotNullParameter(iterableAsIterable, "<this>");
        JSONArray jSONArray = new JSONArray();
        Iterator it = iterableAsIterable.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        return jSONArray;
    }

    public static final JSONObject LJJIII(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Set<Map.Entry<String, ? extends Object>> setEntrySet = map.entrySet();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setEntrySet, 10));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            arrayList.add(TuplesKt.to(entry.getKey(), entry.getValue()));
        }
        return LJJII(arrayList);
    }

    public static final JSONObject LJJIIJZLJL(String str) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            objCreateFailure = new JSONObject(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cat.ut.CommonUtilsKt", "toSafeJSON", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            LogLevel logLevel = LogLevel.VERBOSE;
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (JSONObject) objCreateFailure;
    }

    public static final JSONObject LJJII(Iterable<? extends Pair<String, ? extends Object>> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        JSONObject jSONObject = new JSONObject();
        for (Pair<String, ? extends Object> pair : iterable) {
            try {
                Result.m1866constructorimpl(jSONObject.put(pair.getFirst(), pair.getSecond()));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cat.ut.CommonUtilsKt", "tj", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return jSONObject;
    }

    public static final JSONObject LJJIIJ(Object obj) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(obj, "<this>");
        try {
            objCreateFailure = FastJSONObject.anyToJSONObject(GsonUtil.getGson(), obj);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cat.ut.CommonUtilsKt", "tjobj", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            String strConcat = "toJsonObj ".concat(obj.getClass().getName());
            LogLevel logLevel = LogLevel.VERBOSE;
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl, O.C("CategoryCommon: ", strConcat));
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (JSONObject) objCreateFailure;
    }

    public static final void LJI(String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        EventCenter.enqueueEvent(new Event(str, System.currentTimeMillis(), new DefaultXReadableMapImpl(jSONObject)));
    }

    public static final <T> void LJJI(MutableLiveData<T> mutableLiveData, T t2) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
        if (!Intrinsics.areEqual(t2, mutableLiveData.getValue())) {
            mutableLiveData.setValue(t2);
        }
    }

    public static final void LJJIIZI(long j, Aweme aweme) {
        if (aweme == null) {
            return;
        }
        AwemeStatistics statistics = aweme.getStatistics();
        if (statistics == null) {
            statistics = new AwemeStatistics();
        }
        statistics.setCommentCount(j);
        aweme.setStatistics(statistics);
    }

    public static final <T extends ViewModel> T LJJIJ(Context context, Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) ViewModelProviders.of(LJIIJ(context)).get(clazz);
    }

    public static final ViewModel LJJIJIIJI(Class clazz, Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return ViewModelProviders.of(fragment).get(clazz);
    }

    public static final void LIZ(Object obj, String str) {
        Object objCreateFailure;
        if (LJIILIIL(str)) {
            return;
        }
        try {
            objCreateFailure = Uri.decode(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cat.ut.CommonUtilsKt", "appendParamFromJson", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str2 = (String) objCreateFailure;
        if (str2 == null) {
            if (str == null) {
                return;
            }
        } else {
            str = str2;
        }
        LIZIZ(obj, LJJIIJZLJL(str));
    }

    public static final void LIZLLL(Uri.Builder builder, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(map, "map");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            builder.appendQueryParameter(entry.getKey(), entry.getValue());
        }
    }

    public static final String LJFF(Long l, Function0<String> function0) {
        Intrinsics.checkNotNullParameter(function0, "default");
        if (l != null) {
            l.longValue();
            if (l.longValue() > 0) {
                String strLIZIZ = C1HGI.LIZIZ(l.longValue());
                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getDisplayCount2(...)");
                return strLIZIZ;
            }
            return function0.invoke();
        }
        return function0.invoke();
    }

    public static final <T> Disposable LJIIIIZZ(Observable<T> observable, Function1<? super T, Unit> block) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        Disposable disposableSubscribe = observable.subscribe(new AConsumerS106S0100000_19((Function1) block, 27), new AConsumerS106S0100000_19((Function1) AFLambdaS356S0000000_4.get$arr$(141), 27));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    public static boolean LJIJI(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = bundle.get(key);
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof String) {
            return TextUtils.equals("true", (CharSequence) obj);
        }
        return false;
    }

    public static final void LJIJJ(JSONObject jSONObject, Pair<String, ? extends Object> pair) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(pair, "pair");
        try {
            objCreateFailure = jSONObject.putOpt(pair.getFirst(), pair.getSecond());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cat.ut.CommonUtilsKt", "plusAssign", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            LogLevel logLevel = LogLevel.VERBOSE;
        }
    }

    public static final ViewModel LJJIJIIJIL(Class clazz, Fragment fragment) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        try {
            objCreateFailure = ViewModelProviders.of(fragment).get((Class<Object>) clazz);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cat.ut.CommonUtilsKt", "vmOfFragmentOrNull", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (ViewModel) objCreateFailure;
    }

    public static final void LIZIZ(Object obj, JSONObject jSONObject) {
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = jSONObject.opt(next);
                if (objOpt != null) {
                    if (TypeIntrinsics.isMutableMap(obj)) {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.String>");
                        TypeIntrinsics.asMutableMap(obj).put(next, String.valueOf(objOpt));
                    } else if (obj instanceof EventMapBuilder) {
                        ((EventMapBuilder) obj).appendParam(next, objOpt);
                    } else if (obj instanceof C03B7) {
                        Intrinsics.checkNotNull(next);
                        ((C03B7) obj).LIZJ(objOpt, next, true, "default");
                    }
                }
            }
        }
    }

    public static final void LJIL(Object obj, String k, String str) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(k, "k");
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            LJJ(obj, str, k);
        }
    }

    public static void LIZJ(Object obj, String eventName, InterfaceC1067450dm8 interfaceC1067450dm8) {
        C03B7 c03b7LIZ;
        List trackContexts = CollectionsKt__CollectionsKt.emptyList();
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(trackContexts, "trackContexts");
        if ((interfaceC1067450dm8 == null && trackContexts.isEmpty()) || (c03b7LIZ = C03BC.LIZ(eventName, interfaceC1067450dm8, trackContexts)) == null) {
            return;
        }
        for (Map.Entry entry : ((LinkedHashMap) C1067440dm7.LIZJ(c03b7LIZ, CollectionsKt__CollectionsKt.emptyList())).entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                if (TypeIntrinsics.isMutableMap(obj)) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.String>");
                    TypeIntrinsics.asMutableMap(obj).put(str, String.valueOf(value));
                } else if (obj instanceof EventMapBuilder) {
                    ((EventMapBuilder) obj).appendParam(str, value);
                }
            }
        }
    }

    public static final void LJJ(Object obj, Object obj2, String str) {
        String string;
        try {
            if (TypeIntrinsics.isMutableMap(obj)) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, T of com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt.putParam>");
                TypeIntrinsics.asMutableMap(obj).put(str, obj2);
                return;
            }
            if (obj instanceof Bundle) {
                FragmentBundleDataDelegateKt.put((Bundle) obj, str, obj2);
                return;
            }
            if (obj instanceof JSONObject) {
                ((JSONObject) obj).put(str, obj2);
                return;
            }
            if (obj instanceof Uri.Builder) {
                ((Uri.Builder) obj).appendQueryParameter(str, String.valueOf(obj2));
                return;
            }
            if (obj instanceof EventMapBuilder) {
                ((EventMapBuilder) obj).appendParam(str, obj2);
                return;
            }
            if (obj instanceof AbstractC20793016Ib) {
                AbstractC20793016Ib abstractC20793016Ib = (AbstractC20793016Ib) obj;
                if (obj2 != null) {
                    string = obj2.toString();
                } else {
                    string = null;
                }
                abstractC20793016Ib.LIZLLL(str, string);
                return;
            }
            if (obj instanceof C03B7) {
                ((C03B7) obj).LIZJ(obj2, str, true, "default");
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cat.ut.CommonUtilsKt", "pupar", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                LogLevel logLevel = LogLevel.VERBOSE;
            }
            Result.m1872isFailureimpl(objCreateFailure);
        }
    }

    public static final <K, V> void LJIJJLI(HashMap<K, V> map, K key, V v, boolean z) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (z && v != null) {
            map.put(key, v);
        }
    }

    public static final void LJ(Iterable<String> iterable, Object obj, Object obj2, Function1<? super String, String> function1) {
        String string;
        Pair pair;
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        if (obj == null || obj2 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : iterable) {
            if (TypeIntrinsics.isMutableMap(obj)) {
                Object obj3 = ((Map) obj).get(str);
                if (obj3 instanceof String) {
                    string = (String) obj3;
                    if (string == null && string.length() != 0) {
                        if (function1 == null) {
                            pair = TuplesKt.to(str, string);
                        } else {
                            pair = TuplesKt.to(function1.invoke(str), string);
                        }
                        if (pair != null) {
                            arrayList.add(pair);
                        }
                    }
                }
            } else {
                if (obj instanceof Bundle) {
                    string = ((BaseBundle) obj).getString(str);
                } else if (obj instanceof JSONObject) {
                    string = ((JSONObject) obj).optString(str);
                } else if (obj instanceof Uri) {
                    string = ((Uri) obj).getQueryParameter(str);
                } else if (obj instanceof EventMapBuilder) {
                    string = ((EventMapBuilder) obj).getValue(str);
                }
                if (string == null) {
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair2 = (Pair) it.next();
            LJJ(obj2, pair2.getSecond(), (String) pair2.getFirst());
        }
    }
}
