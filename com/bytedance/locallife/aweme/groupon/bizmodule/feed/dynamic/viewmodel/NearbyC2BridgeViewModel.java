package com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.viewmodel;

import X.AbstractC1000290c1o;
import X.AbstractC976330bPA;
import X.C0WXG;
import X.C1000350c1u;
import X.C982910bZm;
import X.C995490bu4;
import X.C999560c0d;
import Y.AConsumerS110S0100000_23;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.api.NearbyC2BridgeApi;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes17.dex */
public final class NearbyC2BridgeViewModel extends AbstractC976330bPA {
    public static final /* synthetic */ int p = 0;
    public final NearbyC2BridgeApi a = (NearbyC2BridgeApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(NearbyC2BridgeApi.class);
    public final CompositeDisposable b = new CompositeDisposable();
    public final List<AbstractC1000290c1o> c;
    public final MutableLiveData<C1000350c1u> d;
    public final MutableLiveData<C982910bZm> e;
    public final MutableLiveData<C982910bZm> f;
    public final MutableLiveData<C982910bZm> g;
    public final MutableLiveData<C982910bZm> h;
    public final MutableLiveData<C982910bZm> i;
    public final MutableLiveData<C982910bZm> j;
    public final MutableLiveData<C982910bZm> k;
    public final MutableLiveData<C982910bZm> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<C982910bZm> f7932m;
    public final MutableLiveData<Boolean> n;
    public final MutableLiveData<String> o;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            AbstractC1000290c1o abstractC1000290c1o = (AbstractC1000290c1o) it.next();
            C995490bu4.LJ(abstractC1000290c1o.LIZLLL(), abstractC1000290c1o);
            List targetScene = CollectionsKt__CollectionsJVMKt.listOf("nearby");
            String eventName = abstractC1000290c1o.LIZLLL();
            Intrinsics.checkNotNullParameter(targetScene, "targetScene");
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("注销监听 ");
            sb.append(targetScene);
            sb.append(' ');
            sb.append(eventName);
            StringBuilderCache.release(sb);
            for (Object obj : targetScene) {
                Map<String, Map<String, List<C0WXG>>> map = C999560c0d.LIZJ;
                LinkedHashMap linkedHashMap = (LinkedHashMap) map;
                Map map2 = (Map) linkedHashMap.get(obj);
                if (map2 != null) {
                    map2.remove(eventName);
                }
                Map map3 = (Map) linkedHashMap.get(obj);
                if (map3 == null || map3.isEmpty()) {
                    map.remove(obj);
                }
            }
        }
        this.b.dispose();
    }

    public NearbyC2BridgeViewModel() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new AbstractC1000290c1o(this) { // from class: X.0c1b
            public final String e;

            @Override // X.AbstractC1000290c1o
            public final String LIZLLL() {
                return this.e;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "bridgeViewModel");
                this.e = "onDiggEvent";
            }

            @Override // X.AbstractC1000290c1o
            public final boolean LJ(String eventName, Map<String, String> params) {
                List<String> listEmptyList;
                List listSplit$default;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(params, "params");
                MutableLiveData<C1000350c1u> mutableLiveData = this.d.d;
                C1000350c1u c1000350c1u = new C1000350c1u(params.get("id"), eventName, params);
                try {
                    String str = params.get("update_view_ids");
                    if (str == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) == null || (listEmptyList = CollectionsKt___CollectionsKt.toList(listSplit$default)) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    Intrinsics.checkNotNullParameter(listEmptyList, "<set-?>");
                    c1000350c1u.LIZJ = listEmptyList;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.f.dy.ev.nea119", "he", "java/lang/Exception", ProfileManager.VERSION);
                }
                mutableLiveData.postValue(c1000350c1u);
                return true;
            }
        });
        arrayList.add(new AbstractC1000290c1o(this) { // from class: X.0c1a
            public final String e;

            @Override // X.AbstractC1000290c1o
            public final String LIZLLL() {
                return this.e;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "bridgeViewModel");
                this.e = "onItemDeleted";
            }

            @Override // X.AbstractC1000290c1o
            public final boolean LJ(String eventName, Map<String, String> params) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(params, "params");
                this.d.h.setValue(new C982910bZm(params.get("id"), eventName, params));
                return false;
            }
        });
        arrayList.add(new AbstractC1000290c1o(this) { // from class: X.0c1c
            public final String e;

            @Override // X.AbstractC1000290c1o
            public final String LIZLLL() {
                return this.e;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "bridgeViewModel");
                this.e = "openDetailPage";
            }

            @Override // X.AbstractC1000290c1o
            public final boolean LJ(String eventName, Map<String, String> params) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(params, "params");
                this.d.i.setValue(new C982910bZm(params.get("id"), eventName, params));
                return false;
            }
        });
        arrayList.add(new AbstractC1000290c1o(this) { // from class: X.0c1q
            public final String e;

            @Override // X.AbstractC1000290c1o
            public final String LIZLLL() {
                return this.e;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "bridgeViewModel");
                this.e = "onLynxRenderCompleted";
            }

            @Override // X.AbstractC1000290c1o
            public final boolean LJ(final String eventName, final Map<String, String> params) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(params, "params");
                AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0c1p
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.d.j.setValue(new C982910bZm(params.get("id"), eventName, params));
                    }
                });
                return true;
            }
        });
        arrayList.add(new AbstractC1000290c1o(this) { // from class: X.0c1l
            public final String e;

            @Override // X.AbstractC1000290c1o
            public final String LIZLLL() {
                return this.e;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "bridgeViewModel");
                this.e = "c2CoverShowStart";
            }

            @Override // X.AbstractC1000290c1o
            public final boolean LJ(final String eventName, final Map<String, String> params) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(params, "params");
                AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0c1k
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.d.k.setValue(new C982910bZm(params.get("id"), eventName, params));
                    }
                });
                return true;
            }
        });
        arrayList.add(new AbstractC1000290c1o(this) { // from class: X.0c1n
            @Override // X.AbstractC1000290c1o
            public final String LIZLLL() {
                return "c2DeleteCard";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "bridgeViewModel");
            }

            @Override // X.AbstractC1000290c1o
            public final boolean LJ(final String eventName, final Map<String, String> params) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(params, "params");
                AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0c1m
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.d.f.setValue(new C982910bZm(params.get("id"), eventName, params));
                    }
                });
                return true;
            }
        });
        arrayList.add(new AbstractC1000290c1o(this) { // from class: X.0c1h
            @Override // X.AbstractC1000290c1o
            public final String LIZLLL() {
                return "c2CloseFeedbackLayer";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "bridgeViewModel");
            }

            @Override // X.AbstractC1000290c1o
            public final boolean LJ(final String eventName, final Map<String, String> params) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(params, "params");
                AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0c1g
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.d.g.setValue(new C982910bZm(params.get("id"), eventName, params));
                    }
                });
                return true;
            }
        });
        arrayList.add(new AbstractC1000290c1o(this) { // from class: X.0c1j
            public final String e;

            @Override // X.AbstractC1000290c1o
            public final String LIZLLL() {
                return this.e;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "bridgeViewModel");
                this.e = "c2CoverShowEnd";
            }

            @Override // X.AbstractC1000290c1o
            public final boolean LJ(final String eventName, final Map<String, String> params) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(params, "params");
                AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0c1i
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.d.l.setValue(new C982910bZm(params.get("id"), eventName, params));
                    }
                });
                return true;
            }
        });
        arrayList.add(new AbstractC1000290c1o(this) { // from class: X.0c1d
            public final String e;

            @Override // X.AbstractC1000290c1o
            public final String LIZLLL() {
                return this.e;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "bridgeViewModel");
                this.e = "onRequestEvent";
            }

            @Override // X.AbstractC1000290c1o
            public final boolean LJ(String eventName, Map<String, String> params) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(params, "params");
                params.get("id");
                String str = params.get(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                if (!TextUtils.isEmpty(str)) {
                    this.d.Zk1(str, params);
                    return true;
                }
                return false;
            }
        });
        arrayList.add(new AbstractC1000290c1o(this) { // from class: X.0c1f
            @Override // X.AbstractC1000290c1o
            public final String LIZLLL() {
                return "c2AdCardClick";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "bridgeViewModel");
            }

            @Override // X.AbstractC1000290c1o
            public final boolean LJ(final String eventName, final Map<String, String> params) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(params, "params");
                AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0c1e
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.d.e.setValue(new C982910bZm(params.get("id"), eventName, params));
                    }
                });
                return true;
            }
        });
        arrayList.add(new AbstractC1000290c1o(this) { // from class: X.0c1s
            @Override // X.AbstractC1000290c1o
            public final String LIZLLL() {
                return "scrollToFeedTop";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "bridgeViewModel");
            }

            @Override // X.AbstractC1000290c1o
            public final boolean LJ(final String eventName, final Map<String, String> params) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(params, "params");
                AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0c1r
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.d.f7932m.setValue(new C982910bZm(params.get("id"), eventName, params));
                    }
                });
                return true;
            }
        });
        this.c = arrayList;
        this.d = new MutableLiveData<>();
        this.e = new MutableLiveData<>();
        this.f = new MutableLiveData<>();
        this.g = new MutableLiveData<>();
        this.h = new MutableLiveData<>();
        this.i = new MutableLiveData<>();
        this.j = new MutableLiveData<>();
        this.k = new MutableLiveData<>();
        this.l = new MutableLiveData<>();
        this.f7932m = new MutableLiveData<>();
        this.n = new MutableLiveData<>();
        this.o = new MutableLiveData<>();
    }

    public static Map Yk1(String str) {
        if (str == null) {
            return new HashMap();
        }
        try {
            Object objFromJson = new Gson().fromJson(str, (Type) HashMap.class);
            Intrinsics.checkNotNull(objFromJson);
            return (HashMap) objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.f.dy.vie1.nea87", "con1rep", "java/lang/Exception", ProfileManager.VERSION);
            return new HashMap();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC976330bPA
    public final void initPageType(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        setPageType(pageType);
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            AbstractC1000290c1o abstractC1000290c1o = (AbstractC1000290c1o) it.next();
            NearbyPageType pageType2 = getPageType();
            abstractC1000290c1o.getClass();
            Intrinsics.checkNotNullParameter(pageType2, "pageType");
            C995490bu4.LIZ(abstractC1000290c1o.LIZLLL(), abstractC1000290c1o, pageType2);
            List targetScene = CollectionsKt__CollectionsJVMKt.listOf("nearby");
            String eventName = abstractC1000290c1o.LIZLLL();
            Intrinsics.checkNotNullParameter(targetScene, "targetScene");
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            for (Object obj : targetScene) {
                Map<String, Map<String, List<C0WXG>>> map = C999560c0d.LIZJ;
                Map map2 = (Map) ((LinkedHashMap) map).get(obj);
                if (map2 != null) {
                    if (map2.containsKey(eventName)) {
                        List list = (List) map2.get(eventName);
                        if (list != null) {
                            list.add(abstractC1000290c1o);
                        }
                    } else {
                        map2.put(eventName, CollectionsKt__CollectionsKt.mutableListOf(abstractC1000290c1o));
                    }
                } else {
                    map.put(obj, MapsKt__MapsKt.mutableMapOf(TuplesKt.to(eventName, CollectionsKt__CollectionsKt.mutableListOf(abstractC1000290c1o))));
                }
            }
        }
    }

    public final void Zk1(String str, Map<String, String> params) {
        Observable<BaseResponse> observableSendGetRequest;
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(CommonConstants.LIZIZ);
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        if (Intrinsics.areEqual(params.get("method"), "post")) {
            HashMap map = new HashMap();
            String str2 = params.get("query");
            if (!TextUtils.isEmpty(str2)) {
                map.putAll(Yk1(str2));
            }
            HashMap map2 = new HashMap();
            String str3 = params.get("field");
            if (!TextUtils.isEmpty(str3)) {
                map2.putAll(Yk1(str3));
            }
            observableSendGetRequest = this.a.sendPostRequest(strRelease, map2, map);
        } else {
            HashMap map3 = new HashMap();
            String str4 = params.get("query");
            if (!TextUtils.isEmpty(str4)) {
                map3.putAll(Yk1(str4));
            }
            observableSendGetRequest = this.a.sendGetRequest(strRelease, map3);
        }
        Disposable disposableSubscribe = observableSendGetRequest.subscribeOn(Schedulers.io()).subscribe(new AConsumerS110S0100000_23((Function1) AFLambdaS381S0000000_23.get$arr$(45), 7), new AConsumerS110S0100000_23((Function1) AFLambdaS356S0000000_4.get$arr$(151), 7));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.b.add(disposableSubscribe);
    }
}
