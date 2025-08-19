package com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet;

import X.C09BC;
import X.C0YD0;
import X.C1192580h1x;
import X.C1192970h2a;
import X.C527020Kev;
import X.C875950YHu;
import X.C876030YIc;
import X.C878160YQh;
import X.C890900YqT;
import X.C891280Yr5;
import X.C892800YtX;
import X.C892830Yta;
import X.C892840Ytb;
import X.C893000Ytr;
import X.C893510Yug;
import X.C896300YzB;
import X.C899050Z8q;
import X.InterfaceC373400Edj;
import X.InterfaceC892860Ytd;
import X.InterfaceC892910Yti;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiBulletDelegate;
import com.ss.android.ugc.aweme.discover.lynx.SearchLynxListenerRefHolder;
import com.ss.android.ugc.aweme.discover.lynx.abtest.ChangeThemeSettings;
import com.ss.android.ugc.aweme.discover.lynx.delegate.BulletWrapperView;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.mob.helpers.AwemeParameterGetter;
import com.ss.android.ugc.aweme.discover.model.SearchObserver;
import com.ss.android.ugc.aweme.discover.model.SearchStateListener;
import com.ss.android.ugc.aweme.discover.model.SearchStateViewModel;
import com.ss.android.ugc.aweme.discover.ui.background.MixSearchChangeColorManager;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.UpdateGeneralSearchBackgroundMethod;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class KiwiBulletDelegate extends KiwiBaseBulletDelegate implements InterfaceC892860Ytd, Observer<C09BC> {
    public Map<String, ? extends Object> I;

    /* renamed from: J, reason: collision with root package name */
    public ItemMobParam f9393J;
    public SearchStateViewModel K;
    public final Lazy L;
    public String M;
    public final C890900YqT N;

    /* renamed from: O, reason: collision with root package name */
    public Integer f9394O;
    public final Lazy P;
    public final Lazy Q;

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiBaseBulletDelegate, com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer
    public final void LJJIJIIJIL() {
        SearchLynxListenerRefHolder searchLynxListenerRefHolder = SearchLynxListenerRefHolder.LIZ;
        SearchLynxListenerRefHolder.LIZJ(this);
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer, X.InterfaceC373400Edj
    public final Map<String, Object> OD() {
        SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
        return SearchDynamicTools.LJII(null, null);
    }

    public final ItemMobParam LJJJJJL() {
        ItemMobParam itemMobParam = this.f9393J;
        if (itemMobParam != null) {
            return itemMobParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("itemMobParam");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiBaseBulletDelegate
    public final void LJJJIL() {
        super.LJJJIL();
        FragmentActivity fragmentActivity = this.g;
        if (fragmentActivity != null && this.K == null) {
            this.K = SearchStateViewModel.Yk1(fragmentActivity);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiBaseBulletDelegate
    public final Map<String, Object> LJJJJI() {
        if (C899050Z8q.LIZ) {
            Map<String, Object> mutableMap = MapsKt__MapsKt.toMutableMap(super.LJJJJI());
            int i = C896300YzB.LIZ;
            mutableMap.put("containerWidth", Integer.valueOf(UnitUtils.px2dp(C896300YzB.LIZ)));
            return mutableMap;
        }
        return super.LJJJJI();
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer
    public final void LJFF() {
        this.b = -1;
        this.N.LIZIZ();
        DynamicPatch dynamicPatch = this.q;
        if (dynamicPatch != null) {
            C890900YqT c890900YqT = this.N;
            C0YD0 c0yd0 = new C0YD0(dynamicPatch);
            c0yd0.LIZLLL = LJJJJJL();
            c0yd0.LJIIJJI = (C875950YHu) this.P.getValue();
            c0yd0.LJIIL = -1;
            c0yd0.LJIILL = this.f;
            c0yd0.LJIIZILJ = new WeakReference<>(this.a);
            c0yd0.LJIJ = this.f9394O;
            c890900YqT.LIZIZ = c0yd0;
            this.b = this.N.LIZ();
        }
        LJJJJ().LIZ = this.b;
        LJJJJIZL().LIZIZ = this.b;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer
    public final void LJJIJLIJ() throws JSONException {
        Object objFromJson;
        System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "show");
        try {
            JSONObject jSONObject2 = new JSONObject();
            Object obj = this.E;
            if (obj != null) {
                if (!(obj instanceof JSONObject) || (objFromJson = (JSONObject) obj) == null) {
                    objFromJson = GsonUtil.fromJson(GsonUtil.toJson(obj), (Class<Object>) Map.class);
                }
                jSONObject2.put("log_data", objFromJson);
            }
            jSONObject2.put("searchId", LJJJJJL().LJIIL);
            jSONObject2.put("keyword", LJJJJJL().LJFF);
            if (this.p != null) {
                jSONObject2.put("logPb", FastJSONObject.anyToJSONObject(GsonUtil.getGson(), this.p));
            }
            jSONObject.put("logdict", jSONObject2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.kiw1.bul.KiwiBulletDelegate", "senstfe", "java/lang/Exception", ProfileManager.VERSION);
        }
        LJJIJL("pageScroll", jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiBaseBulletDelegate, com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer
    public final JSONObject LJIIJJI() throws JSONException {
        SearchDynamicPatch searchDynamicPatch;
        Map<String, Object> map;
        FragmentActivity fragmentActivity;
        SearchDynamicPatch searchDynamicPatch2;
        int awemeIndex;
        JSONObject jSONObjectLJIIJJI = super.LJIIJJI();
        jSONObjectLJIIJJI.put("searchId", LJJJJJL().LJIIL);
        jSONObjectLJIIJJI.put("keyword", LJJJJJL().LJFF);
        DynamicPatch dynamicPatch = this.q;
        Map<String, ? extends Object> map2 = null;
        if ((dynamicPatch instanceof SearchDynamicPatch) && (searchDynamicPatch2 = (SearchDynamicPatch) dynamicPatch) != null && (awemeIndex = searchDynamicPatch2.getAwemeIndex()) != -1) {
            jSONObjectLJIIJJI.put("aweme_index", awemeIndex);
        }
        if (StringUtilsKt.isNonNullOrEmpty(LJJJJJL().LJJJI)) {
            String str = LJJJJJL().LJJJI;
            if (str == null) {
                str = "";
            }
            jSONObjectLJIIJJI.put("createId", str);
        }
        Context context = this.a.getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            jSONObjectLJIIJJI.put("pageTheme", C891280Yr5.LIZIZ(fragmentActivity));
        }
        DynamicPatch dynamicPatch2 = this.q;
        if ((dynamicPatch2 instanceof SearchDynamicPatch) && (searchDynamicPatch = (SearchDynamicPatch) dynamicPatch2) != null && (map = searchDynamicPatch.subcardCommonData) != null && (!map.isEmpty())) {
            jSONObjectLJIIJJI.put("subcard_common_data", C1192580h1x.LIZIZ.anyToJsonObject(searchDynamicPatch.subcardCommonData, GsonUtil.getGson()));
        }
        Map<String, ? extends Object> map3 = this.I;
        if (map3 != null) {
            map2 = map3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("commonExtraParam");
        }
        for (Map.Entry<String, ? extends Object> entry : map2.entrySet()) {
            jSONObjectLJIIJJI.putOpt(entry.getKey(), entry.getValue());
        }
        return jSONObjectLJIIJJI;
    }

    @Subscribe
    public final void onEvent(C892830Yta event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJJIJL("playMusicStart", event.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer
    public final ContextProviderFactory LJII(LynxInitDataWrapper templateData) {
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        ContextProviderFactory contextProviderFactoryLJII = super.LJII(templateData);
        if (ChangeThemeSettings.LIZ()) {
            contextProviderFactoryLJII.registerHolder(InterfaceC373400Edj.class, this);
        }
        return contextProviderFactoryLJII;
    }

    @Subscribe
    public final void onEvent(C527020Kev event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJJIJL("onSearchWebviewClose", event.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiBaseBulletDelegate, com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(final View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
        SearchDynamicTools.LJIIJJI("SearchBulletDelegate.onViewAttachedToWindow");
        C1192970h2a.LIZ(v, new Runnable() { // from class: X.0YtF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MutableLiveData<Integer> mutableLiveData;
                C876030YIc.LIZ.LIZIZ(this.a.b);
                super/*com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiBaseBulletDelegate*/.onViewAttachedToWindow(v);
                MixSearchChangeColorManager mixSearchChangeColorManager = (MixSearchChangeColorManager) this.a.L.getValue();
                if (mixSearchChangeColorManager != null) {
                    mixSearchChangeColorManager.LJIIL = true;
                    mixSearchChangeColorManager.LIZLLL(true);
                }
                final KiwiBulletDelegate kiwiBulletDelegate = this.a;
                FragmentActivity fragmentActivity = kiwiBulletDelegate.g;
                if (fragmentActivity != null) {
                    C893510Yug c893510Yug = kiwiBulletDelegate.C;
                    if (c893510Yug != null) {
                        c893510Yug.el1(fragmentActivity, kiwiBulletDelegate);
                    }
                    SearchStateViewModel searchStateViewModel = kiwiBulletDelegate.K;
                    if (searchStateViewModel != null && (mutableLiveData = searchStateViewModel.searchState) != null) {
                        FragmentActivity fragmentActivity2 = kiwiBulletDelegate.g;
                        SearchObserver searchObserver = new SearchObserver();
                        searchObserver.LIZ(new SearchStateListener() { // from class: X.0YtQ
                            @Override // com.ss.android.ugc.aweme.discover.model.SearchStateListener
                            public final /* synthetic */ void LIZIZ() {
                                SearchStateListener.CC.$default$onPageHidden(this);
                            }

                            @Override // com.ss.android.ugc.aweme.discover.model.SearchStateListener
                            public final /* synthetic */ void onPageResume() {
                                SearchStateListener.CC.$default$onPageResume(this);
                            }

                            @Override // com.ss.android.ugc.aweme.discover.model.SearchStateListener
                            public final void LIZ(boolean z) {
                                if (z) {
                                    kiwiBulletDelegate.LJJIZ();
                                } else {
                                    kiwiBulletDelegate.LJJJ();
                                }
                            }
                        });
                        mutableLiveData.observe(fragmentActivity2, searchObserver);
                    }
                }
                C1182980gmT c1182980gmT = C1182980gmT.LIZ;
                C1182980gmT.LJIIIZ(new C1183050gma(this.a.LJJJJJL().LIZJ)).LJJIL();
            }
        });
        SearchDynamicTools.LJIIL("SearchBulletDelegate.onViewAttachedToWindow");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KiwiBulletDelegate(BulletWrapperView itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.L = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 290));
        this.N = new C890900YqT();
        this.P = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(202));
        this.Q = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 405));
    }

    public final Map<String, String> LJJJJL(String logExtra) {
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject = new JSONObject(logExtra);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.kiw1.bul.KiwiBulletDelegate", "jstrtstrma", "java/lang/Exception", ProfileManager.VERSION);
        }
        Iterator<String> itKeys = jSONObject.keys();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = jSONObject.optString(next);
            itKeys.remove();
            linkedHashMap.put(next, strOptString);
        }
        return linkedHashMap;
    }

    @Subscribe
    public final void onEvent(C892840Ytb event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (TextUtils.equals(event.LIZ, this.c)) {
            SearchLynxListenerRefHolder searchLynxListenerRefHolder = SearchLynxListenerRefHolder.LIZ;
            SearchLynxListenerRefHolder.LIZIZ(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiBaseBulletDelegate, com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        String str;
        Intrinsics.checkNotNullParameter(v, "v");
        C876030YIc.LIZ.LIZIZ(this.b);
        super.onViewDetachedFromWindow(v);
        C893510Yug c893510Yug = this.C;
        if (c893510Yug != null) {
            c893510Yug.dl1(this);
        }
        MixSearchChangeColorManager mixSearchChangeColorManager = (MixSearchChangeColorManager) this.L.getValue();
        if (mixSearchChangeColorManager != null) {
            String str2 = this.M;
            ItemMobParam itemMobParamLJJJJJL = LJJJJJL();
            if (itemMobParamLJJJJJL != null) {
                str = itemMobParamLJJJJJL.LJFF;
            } else {
                str = null;
            }
            mixSearchChangeColorManager.LIZJ(!TextUtils.equals(str2, str));
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
        String str;
        C09BC c09bc = (C09BC) obj;
        if (c09bc != null && Intrinsics.areEqual(c09bc.LIZ, "search_fragment_status")) {
            Object obj2 = c09bc.LIZIZ;
            if (obj2 == null) {
                obj2 = null;
            }
            C893000Ytr c893000Ytr = (C893000Ytr) obj2;
            if (TextUtils.equals(c893000Ytr.LIZ, LJJJJJL().LJ)) {
                boolean z = c893000Ytr.LIZIZ;
                this.l = z;
                if (z) {
                    LJJIZ();
                } else {
                    LJJJ();
                }
                String tabType = c893000Ytr.LIZ;
                boolean z2 = this.l;
                Intrinsics.checkNotNullParameter(tabType, "tabType");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("tabType", tabType);
                if (z2) {
                    str = "show";
                } else {
                    str = "hide";
                }
                jSONObject.put("type", str);
                LJJIJL("tabChange", jSONObject);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer
    public final void LJIIZILJ(C892800YtX event) {
        Intrinsics.checkNotNullParameter(event, "event");
        final JSONObject jSONObject = event.LIZIZ;
        if (jSONObject != null) {
            ItemMobParam itemMobParamLJJJJJL = LJJJJJL();
            Function1<Aweme, String> function1 = new Function1<Aweme, String>() { // from class: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiBulletDelegate$onEnterDetailActivity$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(Aweme aweme) {
                    String strOptString = jSONObject.optString("search_result_id");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    return strOptString;
                }
            };
            itemMobParamLJJJJJL.getClass();
            itemMobParamLJJJJJL.LJIL = function1;
            ItemMobParam itemMobParamLJJJJJL2 = LJJJJJL();
            String strOptString = jSONObject.optString("impr_id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            itemMobParamLJJJJJL2.LJIIJ(strOptString);
            ItemMobParam itemMobParamLJJJJJL3 = LJJJJJL();
            String strOptString2 = jSONObject.optString("search_id");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            itemMobParamLJJJJJL3.LJIIZILJ(strOptString2);
            String strOptString3 = jSONObject.optString("log");
            if (!TextUtils.isEmpty(strOptString3)) {
                ItemMobParam itemMobParamLJJJJJL4 = LJJJJJL();
                Intrinsics.checkNotNull(strOptString3);
                Map<String, String> mapLJJJJL = LJJJJL(strOptString3);
                itemMobParamLJJJJJL4.getClass();
                Intrinsics.checkNotNullParameter(mapLJJJJL, "<set-?>");
                itemMobParamLJJJJJL4.LJJIIJZLJL = mapLJJJJL;
            }
            String strOptString4 = jSONObject.optString("dynamic_params");
            if (!TextUtils.isEmpty(strOptString4)) {
                ItemMobParam itemMobParamLJJJJJL5 = LJJJJJL();
                Intrinsics.checkNotNull(strOptString4);
                Map<String, ? extends Function1<? super Aweme, String>> mapLIZ = AwemeParameterGetter.LIZ(LJJJJL(strOptString4));
                itemMobParamLJJJJJL5.getClass();
                Intrinsics.checkNotNullParameter(mapLIZ, "<set-?>");
                itemMobParamLJJJJJL5.LJJIIZ = mapLIZ;
            }
        }
        C878160YQh.LIZ.LIZ(LJJJJJL());
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer
    public final void LJIJ(Aweme aweme, String enterFrom) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        super.LJIJ(aweme, enterFrom);
        C878160YQh.LIZ.getClass();
        ConcurrentHashMap<String, WeakReference<ItemMobParam>> concurrentHashMap = C878160YQh.LJJJJ;
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        concurrentHashMap.put(aid, new WeakReference<>(LJJJJJL()));
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiBaseBulletDelegate, X.InterfaceC893040Ytv
    public final void LJIL(Class<?> bridge, JSONObject param) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(param, "param");
        if (Intrinsics.areEqual(bridge, UpdateGeneralSearchBackgroundMethod.class)) {
            Integer num = this.d;
            if (num != null && num.intValue() == 0) {
                param.optString("bgColor");
                param.optString("centerColor");
                this.a.requestLayout();
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(bridge, InterfaceC892910Yti.class)) {
            return;
        }
        C878160YQh.LIZ.LIZ(LJJJJJL());
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer, X.InterfaceC892990Ytq
    public final void LIZIZ(Aweme aweme, String enterFrom) throws JSONException {
        IKitViewService iKitViewService;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        super.LIZIZ(aweme, enterFrom);
        String cityId = aweme.getCityId();
        String tabId = aweme.getTabId();
        String collectionId = aweme.getCollectionId();
        if (cityId != null && tabId != null && collectionId != null && (iKitViewService = this.f9395m) != null) {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("city_id", cityId);
            jSONObject2.put("tab_id", tabId);
            jSONObject2.put("collection_id", collectionId);
            jSONObject.put("city_info", jSONObject2);
            iKitViewService.sendEvent("backFromSearchVideoList", jSONObject);
        }
    }

    @Override // X.InterfaceC892860Ytd
    public final void LJIIL(Aweme aweme, String enterFrom, String reactId) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(reactId, "reactId");
        if (TextUtils.equals(reactId, this.c)) {
            LJJIL(aweme, "hotspot");
            SearchLynxListenerRefHolder searchLynxListenerRefHolder = SearchLynxListenerRefHolder.LIZ;
            SearchLynxListenerRefHolder.LIZJ(this);
        }
    }
}
