package com.ss.android.ugc.aweme.discover.commodity.holder.lynx;

import X.AbstractC1023460cdB;
import X.AbstractC892220Ysb;
import X.C09BC;
import X.C0YD0;
import X.C1184410gom;
import X.C1192580h1x;
import X.C1192970h2a;
import X.C1211300hW9;
import X.C14HI;
import X.C3156014d;
import X.C404380Fmb;
import X.C527020Kev;
import X.C875950YHu;
import X.C876030YIc;
import X.C878160YQh;
import X.C885570Yhs;
import X.C887530Yl2;
import X.C888910YnG;
import X.C890900YqT;
import X.C891280Yr5;
import X.C892690YtM;
import X.C892800YtX;
import X.C892830Yta;
import X.C892840Ytb;
import X.C893000Ytr;
import X.C893510Yug;
import X.C895310Yxa;
import X.C896300YzB;
import X.C899050Z8q;
import X.InterfaceC373400Edj;
import X.InterfaceC861170Xjc;
import X.InterfaceC892700YtN;
import X.InterfaceC892860Ytd;
import X.InterfaceC892910Yti;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.TemplateBundle;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.commodity.ISearchCommodityAdapter;
import com.ss.android.ugc.aweme.discover.commodity.helper.EcomSearchLynxTemplateDecodeHelper;
import com.ss.android.ugc.aweme.discover.commodity.holder.lynx.SearchCommodityBulletDelegate;
import com.ss.android.ugc.aweme.discover.lynx.SearchLynxListenerRefHolder;
import com.ss.android.ugc.aweme.discover.lynx.abtest.ChangeThemeSettings;
import com.ss.android.ugc.aweme.discover.lynx.delegate.BulletWrapperView;
import com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBaseBulletDelegate;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.mob.helpers.AwemeParameterGetter;
import com.ss.android.ugc.aweme.discover.model.ISearchCommodityLynxParam;
import com.ss.android.ugc.aweme.discover.model.SearchObserver;
import com.ss.android.ugc.aweme.discover.model.SearchStateListener;
import com.ss.android.ugc.aweme.discover.model.SearchStateViewModel;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.UpdateGeneralSearchBackgroundMethod;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.components.absettings.AwemeJsonMapWriterExperiment;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.utils.SearchDensityTool;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated(message = "will be remove, use AnnieX")
/* loaded from: classes15.dex */
public final class SearchCommodityBulletDelegate extends SearchBaseBulletDelegate implements InterfaceC892860Ytd, Observer<C09BC> {
    public static final /* synthetic */ int b1 = 0;
    public Integer H0;
    public final Lazy L0;
    public boolean P0;
    public final ISearchCommodityAdapter Q;
    public final String R;
    public final InterfaceC892700YtN S;
    public SearchStateViewModel T;
    public final C890900YqT U;
    public boolean V;
    public boolean V0;
    public Integer W;

    /* renamed from: X, reason: collision with root package name */
    public int f9368X;

    /* renamed from: Y, reason: collision with root package name */
    public Integer f9369Y;
    public Integer Z;

    static {
        new Object() { // from class: X.0YtZ
        };
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBaseBulletDelegate, com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBaseBulletDelegate
    public final InterfaceC892700YtN LJLJL() {
        return this.S;
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final void LJJLIL() {
        SearchLynxListenerRefHolder searchLynxListenerRefHolder = SearchLynxListenerRefHolder.LIZ;
        SearchLynxListenerRefHolder.LIZJ(this);
    }

    public final ItemMobParam LJLLLLLL() {
        return C1184410gom.LIZ(this.a);
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final boolean LJJIJL() {
        String str = this.R;
        if (str != null && Intrinsics.areEqual(str, "double")) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final void LJLJI() {
        if (!this.P0) {
            super.LJLJI();
        } else {
            this.P0 = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBaseBulletDelegate
    public final void LJLJJLL() {
        super.LJLJJLL();
        FragmentActivity fragmentActivity = this.h;
        if (fragmentActivity != null && this.T == null) {
            this.T = SearchStateViewModel.Yk1(fragmentActivity);
        }
    }

    public final int LJLZ() {
        SearchBackgroundConfig searchBgConfig;
        SearchCardUiInfo searchCardUiInfo = this.g;
        InterfaceC892700YtN interfaceC892700YtN = this.S;
        if (interfaceC892700YtN != null) {
            searchBgConfig = interfaceC892700YtN.getSearchBgConfig();
        } else {
            searchBgConfig = null;
        }
        return C887530Yl2.LIZIZ(searchCardUiInfo, searchBgConfig);
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer, X.InterfaceC373400Edj
    public final Map<String, Object> OD() {
        SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
        Map<String, Object> mapLJII = SearchDynamicTools.LJII(null, this.g);
        mapLJII.put("pageWidth", Integer.valueOf(LJZ()));
        return mapLJII;
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final int LJJIJ() {
        int iLJLZ = LJLZ();
        int iLJJIJ = super.LJJIJ();
        if (Intrinsics.areEqual(this.R, "double")) {
            return -1;
        }
        if (this.a.getNeedMatchWidth() && iLJJIJ > 0) {
            return iLJJIJ - (iLJLZ * 2);
        }
        return iLJJIJ;
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final void LJJZZIII() throws JSONException {
        if (this.V0 && ABManager.getInstance().getIntValue(true, "ecom_search_lynx_card_show_event_lazy", 31744, 0) == 1) {
            SearchTool.LJIILJJIL(new Runnable() { // from class: X.0YtV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    this.a.LJZL();
                }
            });
        } else {
            LJZL();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final void LJIJ() {
        ItemMobParam itemMobParamA;
        int iIntValue = -1;
        this.b = -1;
        this.U.LIZIZ();
        DynamicPatch dynamicPatch = this.v;
        if (dynamicPatch != null) {
            C890900YqT c890900YqT = this.U;
            C0YD0 c0yd0 = new C0YD0(dynamicPatch);
            InterfaceC892700YtN interfaceC892700YtN = this.S;
            AbstractC1023460cdB<?, ?> model = null;
            if (interfaceC892700YtN != null) {
                itemMobParamA = interfaceC892700YtN.a();
            } else {
                itemMobParamA = null;
            }
            c0yd0.LIZLLL = itemMobParamA;
            InterfaceC892700YtN interfaceC892700YtN2 = this.S;
            if (interfaceC892700YtN2 != null) {
                model = interfaceC892700YtN2.getModel();
            }
            c0yd0.LJIIJ = model;
            c0yd0.LJIIJJI = (C875950YHu) this.L0.getValue();
            Integer num = this.Z;
            if (num != null) {
                iIntValue = num.intValue();
            }
            c0yd0.LJIIL = iIntValue;
            c0yd0.LJIILL = this.f;
            c0yd0.LJIIZILJ = new WeakReference<>(this.a);
            c0yd0.LJIJ = this.H0;
            c890900YqT.LIZIZ = c0yd0;
            this.b = this.U.LIZ();
        }
        LJLJLLL().LIZ = this.b;
        LJLLI().LIZIZ = this.b;
    }

    public final int LJZ() {
        ISearchCommodityLynxParam commodityLynxParam;
        InterfaceC861170Xjc interfaceC861170XjcE0;
        AbstractC892220Ysb abstractC892220YsbLIZ;
        InterfaceC892700YtN interfaceC892700YtN = this.S;
        if (interfaceC892700YtN != null && (interfaceC861170XjcE0 = interfaceC892700YtN.E0()) != null && (abstractC892220YsbLIZ = interfaceC861170XjcE0.LIZ()) != null) {
            Context context = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Float fValueOf = Float.valueOf(abstractC892220YsbLIZ.LIZIZ(C14HI.LIZIZ(this.a.getContext(), null, null), context, null));
            if (fValueOf != null) {
                return SearchTools.LJJ(fValueOf.floatValue());
            }
        }
        ISearchCommodityAdapter iSearchCommodityAdapter = this.Q;
        if (iSearchCommodityAdapter != null && (commodityLynxParam = iSearchCommodityAdapter.getCommodityLynxParam()) != null) {
            return commodityLynxParam.getScreenWidthToDp();
        }
        return SearchTools.LJJ(UIUtils.getScreenWidth(this.a.getContext()));
    }

    public final void LJZL() throws JSONException {
        Object objFromJson;
        System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "show");
        this.y.LJFF(jSONObject);
        try {
            JSONObject jSONObject2 = new JSONObject();
            Object obj = this.L;
            if (obj != null) {
                if (!(obj instanceof JSONObject) || (objFromJson = (JSONObject) obj) == null) {
                    objFromJson = GsonUtil.fromJson(GsonUtil.toJson(obj), (Class<Object>) Map.class);
                }
                jSONObject2.put("log_data", objFromJson);
            }
            jSONObject2.put("searchId", LJLLLLLL().LJIIL);
            jSONObject2.put("keyword", LJLLLLLL().LJFF);
            if (this.u != null) {
                jSONObject2.put("logPb", FastJSONObject.anyToJSONObject(GsonUtil.getGson(), this.u));
            }
            jSONObject.put("logdict", jSONObject2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.ly.sea98", "senstfeint1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LJJZZI("pageScroll", jSONObject);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBaseBulletDelegate
    public final Map<String, Object> LJLL() {
        int iLJIILLIIL;
        ISearchCommodityLynxParam commodityLynxParam;
        Context applicationContext;
        if (C899050Z8q.LIZ) {
            BulletWrapperView bulletWrapperView = this.a;
            if (bulletWrapperView == null || (applicationContext = bulletWrapperView.getContext()) == null) {
                applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            }
            if (C1211300hW9.LJ(applicationContext)) {
                Map<String, Object> mutableMap = MapsKt__MapsKt.toMutableMap(super.LJLL());
                mutableMap.put("containerWidth", Integer.valueOf(UnitUtils.px2dp(C896300YzB.LIZ)));
                return mutableMap;
            }
        }
        if (C3156014d.LIZ()) {
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("containerWidth", Integer.valueOf(LJZ()));
            ISearchCommodityAdapter iSearchCommodityAdapter = this.Q;
            if (iSearchCommodityAdapter != null && (commodityLynxParam = iSearchCommodityAdapter.getCommodityLynxParam()) != null) {
                iLJIILLIIL = commodityLynxParam.getIsLandscapeInt();
            } else {
                Lazy lazy = SearchTools.LIZ;
                iLJIILLIIL = SearchTools.LJIILLIIL();
            }
            pairArr[1] = TuplesKt.to("isLandscape", Integer.valueOf(iLJIILLIIL));
            Map<String, Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            Map map = (Map) C888910YnG.LIZ(this.a).c.getValue();
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    mapMutableMapOf.put(entry.getKey(), entry.getValue());
                }
            }
            return mapMutableMapOf;
        }
        return super.LJLL();
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBaseBulletDelegate, com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final JSONObject LJJI() throws JSONException {
        ItemMobParam itemMobParamA;
        Integer numValueOf;
        Integer numValueOf2;
        String str;
        Integer numValueOf3;
        SearchDynamicPatch searchDynamicPatch;
        int awemeIndex;
        FragmentActivity fragmentActivity;
        String strLJJJJZ;
        Object objFromJson;
        Map<String, Object> map;
        Object objFromJson2;
        int iIntValue;
        Map mapLJJJJLI;
        ISearchCommodityLynxParam commodityLynxParam;
        String strLIZIZ;
        ISearchCommodityLynxParam commodityLynxParam2;
        JSONObject jSONObjectLJJI = super.LJJI();
        ItemMobParam itemMobParamLJLLLLLL = LJLLLLLL();
        InterfaceC892700YtN interfaceC892700YtN = this.S;
        SearchDynamicPatch searchDynamicPatch2 = null;
        if (interfaceC892700YtN != null) {
            itemMobParamA = interfaceC892700YtN.a();
        } else {
            itemMobParamA = null;
        }
        jSONObjectLJJI.putOpt("allowReport", Boolean.TRUE);
        jSONObjectLJJI.put("searchId", itemMobParamLJLLLLLL.LJIIL);
        jSONObjectLJJI.put("keyword", itemMobParamLJLLLLLL.LJFF);
        if (itemMobParamA != null) {
            numValueOf = Integer.valueOf(itemMobParamA.LJJIJLIJ);
        } else {
            numValueOf = null;
        }
        jSONObjectLJJI.put("search_trace_is_refresh", String.valueOf(numValueOf));
        if (itemMobParamA != null) {
            numValueOf2 = Integer.valueOf(itemMobParamA.LJJIL);
        } else {
            numValueOf2 = null;
        }
        jSONObjectLJJI.put("search_trace_is_chunk", String.valueOf(numValueOf2));
        if (itemMobParamA != null) {
            str = itemMobParamA.LJJJ;
        } else {
            str = null;
        }
        jSONObjectLJJI.put("search_trace_source", str);
        if (itemMobParamA != null) {
            numValueOf3 = Integer.valueOf(itemMobParamA.LJJIZ);
        } else {
            numValueOf3 = null;
        }
        jSONObjectLJJI.put("search_trace_position", numValueOf3);
        DynamicPatch dynamicPatch = this.v;
        if (dynamicPatch instanceof SearchDynamicPatch) {
            searchDynamicPatch = (SearchDynamicPatch) dynamicPatch;
        } else {
            searchDynamicPatch = null;
        }
        int iIntValue2 = -1;
        if (searchDynamicPatch != null) {
            awemeIndex = searchDynamicPatch.getAwemeIndex();
        } else {
            awemeIndex = -1;
        }
        if (awemeIndex != -1) {
            jSONObjectLJJI.put("aweme_index", awemeIndex);
        }
        if (StringUtilsKt.isNonNullOrEmpty(itemMobParamLJLLLLLL.LJJJI)) {
            String str2 = itemMobParamLJLLLLLL.LJJJI;
            if (str2 == null) {
                str2 = "";
            }
            jSONObjectLJJI.put("createId", str2);
        }
        Context context = this.a.getContext();
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        if (fragmentActivity != null) {
            ISearchCommodityAdapter iSearchCommodityAdapter = this.Q;
            if (iSearchCommodityAdapter == null || (commodityLynxParam2 = iSearchCommodityAdapter.getCommodityLynxParam()) == null || (strLIZIZ = commodityLynxParam2.getCommodityCenterTheme()) == null) {
                strLIZIZ = C891280Yr5.LIZIZ(fragmentActivity);
            }
            jSONObjectLJJI.put("pageTheme", strLIZIZ);
        }
        if (itemMobParamLJLLLLLL.LJI.size() > 0) {
            jSONObjectLJJI.put("keyword_list", new JSONArray((Collection) itemMobParamLJLLLLLL.LJI));
        }
        ISearchCommodityAdapter iSearchCommodityAdapter2 = this.Q;
        if (iSearchCommodityAdapter2 == null || (commodityLynxParam = iSearchCommodityAdapter2.getCommodityLynxParam()) == null || (strLJJJJZ = commodityLynxParam.getSearchEnterFrom()) == null) {
            EcommerceService.LIZ.getClass();
            EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
            if (ecommerceServiceLIZIZ != null) {
                strLJJJJZ = ecommerceServiceLIZIZ.LJJJJZ(this.a.getContext());
            } else {
                strLJJJJZ = null;
            }
        }
        if (strLJJJJZ != null) {
            EcommerceService.LIZ.getClass();
            EcommerceService ecommerceServiceLIZIZ2 = C895310Yxa.LIZIZ();
            if (ecommerceServiceLIZIZ2 != null && (mapLJJJJLI = ecommerceServiceLIZIZ2.LJJJJLI(this.a, strLJJJJZ)) != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry entry : mapLJJJJLI.entrySet()) {
                        jSONObject.put((String) entry.getKey(), entry.getValue());
                    }
                    jSONObjectLJJI.put("search_bcm_data", jSONObject);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.ly.sea98", "gcompar", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        SearchCardUiInfo searchCardUiInfo = this.g;
        if (searchCardUiInfo != null) {
            if (AwemeJsonMapWriterExperiment.LIZ()) {
                objFromJson2 = C404380Fmb.LIZIZ(searchCardUiInfo);
            } else {
                objFromJson2 = GsonUtil.fromJson(GsonUtil.toJson(searchCardUiInfo), (Class<Object>) Map.class);
            }
            jSONObjectLJJI.put("ui_info", objFromJson2);
            Integer hideTitle = searchCardUiInfo.getHideTitle();
            int iIntValue3 = 0;
            if (hideTitle != null) {
                iIntValue = hideTitle.intValue();
            } else {
                iIntValue = 0;
            }
            jSONObjectLJJI.put("hide_title", iIntValue);
            Integer hideDivider = searchCardUiInfo.getHideDivider();
            if (hideDivider != null) {
                iIntValue3 = hideDivider.intValue();
            }
            jSONObjectLJJI.put("hide_divider", iIntValue3);
        }
        DynamicPatch dynamicPatch2 = this.v;
        if (dynamicPatch2 instanceof SearchDynamicPatch) {
            searchDynamicPatch2 = (SearchDynamicPatch) dynamicPatch2;
        }
        if (searchDynamicPatch2 != null && (map = searchDynamicPatch2.subcardCommonData) != null && (!map.isEmpty())) {
            jSONObjectLJJI.put("subcard_common_data", C1192580h1x.LIZIZ.anyToJsonObject(searchDynamicPatch2.subcardCommonData, GsonUtil.getGson()));
        }
        Integer num = this.W;
        if (num != null) {
            jSONObjectLJJI.put("index", num.intValue());
        }
        if (this.V) {
            Integer num2 = this.f9369Y;
            if (num2 != null) {
                jSONObjectLJJI.put("rank", num2.intValue());
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Integer num3 = this.W;
            if (num3 != null) {
                iIntValue2 = num3.intValue();
            }
            linkedHashMap.put("index", Integer.valueOf(iIntValue2));
            linkedHashMap.put("count", Integer.valueOf(this.f9368X));
            if (AwemeJsonMapWriterExperiment.LIZ()) {
                objFromJson = C404380Fmb.LIZIZ(linkedHashMap);
            } else {
                objFromJson = GsonUtil.fromJson(GsonUtil.toJson(linkedHashMap), (Class<Object>) Map.class);
            }
            jSONObjectLJJI.put("sub_card_info", objFromJson);
        }
        return jSONObjectLJJI;
    }

    @Subscribe
    public final void onEvent(C892830Yta event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJJZZI("playMusicStart", event.LIZ);
    }

    @Subscribe
    public final void onEvent(C527020Kev event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJJZZI("onSearchWebviewClose", event.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBaseBulletDelegate, com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(final View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
        SearchDynamicTools.LJIIJJI("SearchBulletDelegate.onViewAttachedToWindow");
        C1192970h2a.LIZ(v, new Runnable() { // from class: X.0YtG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iHashCode;
                MutableLiveData<Integer> mutableLiveData;
                C876030YIc.LIZ.LIZIZ(this.a.b);
                super/*com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBaseBulletDelegate*/.onViewAttachedToWindow(v);
                final SearchCommodityBulletDelegate searchCommodityBulletDelegate = this.a;
                FragmentActivity fragmentActivity = searchCommodityBulletDelegate.h;
                if (fragmentActivity != null) {
                    C893510Yug c893510Yug = searchCommodityBulletDelegate.K;
                    if (c893510Yug != null) {
                        c893510Yug.el1(fragmentActivity, searchCommodityBulletDelegate);
                    }
                    SearchStateViewModel searchStateViewModel = searchCommodityBulletDelegate.T;
                    if (searchStateViewModel != null && (mutableLiveData = searchStateViewModel.searchState) != null) {
                        SearchObserver searchObserver = new SearchObserver();
                        searchObserver.LIZ(new SearchStateListener() { // from class: X.0YtP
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
                                    searchCommodityBulletDelegate.LJLIIIL();
                                } else {
                                    searchCommodityBulletDelegate.LJLIIL();
                                }
                            }
                        });
                        mutableLiveData.observe(fragmentActivity, searchObserver);
                    }
                }
                C1182980gmT c1182980gmT = C1182980gmT.LIZ;
                SearchResultParam searchResultParam = new SearchResultParam();
                SearchCommodityBulletDelegate searchCommodityBulletDelegate2 = this.a;
                searchResultParam.setKeyword(searchCommodityBulletDelegate2.LJLLLLLL().LJFF);
                FragmentActivity fragmentActivity2 = searchCommodityBulletDelegate2.h;
                if (fragmentActivity2 != null) {
                    iHashCode = fragmentActivity2.hashCode();
                } else {
                    iHashCode = 0;
                }
                searchResultParam.activityCode = iHashCode;
                String str = searchCommodityBulletDelegate2.LJLLLLLL().LJ;
                if (str.length() == 0) {
                    str = searchCommodityBulletDelegate2.f;
                }
                searchResultParam.tabName = str;
                C1182980gmT.LJIIIIZZ(searchResultParam).LJJIL();
            }
        });
        SearchDynamicTools.LJIIL("SearchBulletDelegate.onViewAttachedToWindow");
        this.V0 = false;
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBaseBulletDelegate, com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        C876030YIc.LIZ.LIZIZ(this.b);
        super.onViewDetachedFromWindow(v);
        C893510Yug c893510Yug = this.K;
        if (c893510Yug != null) {
            c893510Yug.dl1(this);
        }
    }

    public final Map<String, String> LJZI(String logExtra) {
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject = new JSONObject(logExtra);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.ly.sea98", "jstrtstrma", "java/lang/Exception", ProfileManager.VERSION);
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

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
        C09BC c09bc = (C09BC) obj;
        if (c09bc != null && Intrinsics.areEqual(c09bc.LIZ, "search_fragment_status")) {
            Object obj2 = c09bc.LIZIZ;
            if (obj2 == null) {
                obj2 = null;
            }
            C893000Ytr c893000Ytr = (C893000Ytr) obj2;
            if (TextUtils.equals(c893000Ytr.LIZ, LJLLLLLL().LJ)) {
                boolean z = c893000Ytr.LIZIZ;
                this.p = z;
                if (z) {
                    LJLIIIL();
                } else {
                    LJLIIL();
                }
                LJL(c893000Ytr.LIZ, this.p);
            }
        }
    }

    @Subscribe
    public final void onEvent(C892840Ytb event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (TextUtils.equals(event.LIZ, this.c)) {
            SearchLynxListenerRefHolder searchLynxListenerRefHolder = SearchLynxListenerRefHolder.LIZ;
            SearchLynxListenerRefHolder.LIZIZ(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final int LJJIFFI(int i) {
        InterfaceC861170Xjc interfaceC861170XjcE0;
        AbstractC892220Ysb abstractC892220YsbLIZ;
        int iLIZIZ = C14HI.LIZIZ(this.a.getContext(), Integer.valueOf(SearchDensityTool.LIZ(i)), null);
        InterfaceC892700YtN interfaceC892700YtN = this.S;
        if (interfaceC892700YtN != null && (interfaceC861170XjcE0 = interfaceC892700YtN.E0()) != null && (abstractC892220YsbLIZ = interfaceC861170XjcE0.LIZ()) != null) {
            Context context = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int iLIZIZ2 = (int) abstractC892220YsbLIZ.LIZIZ(iLIZIZ, context, null);
            if (iLIZIZ2 > 0) {
                return iLIZIZ2;
            }
        }
        return (iLIZIZ - LJLZ()) - LJLZ();
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final void LJJJJ(C892800YtX event) {
        Intrinsics.checkNotNullParameter(event, "event");
        final JSONObject jSONObject = event.LIZIZ;
        if (jSONObject != null) {
            LJLLLLLL().LJIL = new Function1<Aweme, String>() { // from class: com.ss.android.ugc.aweme.discover.commodity.holder.lynx.SearchCommodityBulletDelegate$onEnterDetailActivity$1$1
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
            ItemMobParam itemMobParamLJLLLLLL = LJLLLLLL();
            String strOptString = jSONObject.optString("impr_id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            itemMobParamLJLLLLLL.LJIIJ(strOptString);
            ItemMobParam itemMobParamLJLLLLLL2 = LJLLLLLL();
            String strOptString2 = jSONObject.optString("search_id");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            itemMobParamLJLLLLLL2.LJIIZILJ(strOptString2);
            String strOptString3 = jSONObject.optString("log");
            if (!TextUtils.isEmpty(strOptString3)) {
                ItemMobParam itemMobParamLJLLLLLL3 = LJLLLLLL();
                Intrinsics.checkNotNull(strOptString3);
                Map<String, String> mapLJZI = LJZI(strOptString3);
                Intrinsics.checkNotNullParameter(mapLJZI, "<set-?>");
                itemMobParamLJLLLLLL3.LJJIIJZLJL = mapLJZI;
            }
            String strOptString4 = jSONObject.optString("dynamic_params");
            if (!TextUtils.isEmpty(strOptString4)) {
                ItemMobParam itemMobParamLJLLLLLL4 = LJLLLLLL();
                Intrinsics.checkNotNull(strOptString4);
                Map<String, ? extends Function1<? super Aweme, String>> mapLIZ = AwemeParameterGetter.LIZ(LJZI(strOptString4));
                Intrinsics.checkNotNullParameter(mapLIZ, "<set-?>");
                itemMobParamLJLLLLLL4.LJJIIZ = mapLIZ;
            }
        }
        C878160YQh.LIZ.LIZ(LJLLLLLL());
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final ContextProviderFactory LJIJJ(LynxInitDataWrapper templateData) {
        String schema;
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        ContextProviderFactory contextProviderFactoryLJIJJ = super.LJIJJ(templateData);
        if (ChangeThemeSettings.LIZ()) {
            contextProviderFactoryLJIJJ.registerHolder(InterfaceC373400Edj.class, this);
        }
        contextProviderFactoryLJIJJ.registerHolder(ISearchCommodityAdapter.class, this.Q);
        DynamicPatch dynamicPatch = this.v;
        if (dynamicPatch != null && (schema = dynamicPatch.getSchema()) != null) {
            ConcurrentHashMap<Triple<String, String, String>, C892690YtM> concurrentHashMap = EcomSearchLynxTemplateDecodeHelper.LIZ;
            if (((Boolean) EcomSearchLynxTemplateDecodeHelper.LIZJ.getValue()).booleanValue()) {
                if (EcomSearchLynxTemplateDecodeHelper.LIZIZ) {
                    ConcurrentHashMap<Triple<String, String, String>, C892690YtM> concurrentHashMap2 = EcomSearchLynxTemplateDecodeHelper.LIZ;
                    ArrayList arrayList = new ArrayList(concurrentHashMap2.size());
                    for (Map.Entry<Triple<String, String, String>, C892690YtM> entry : concurrentHashMap2.entrySet()) {
                        if (Intrinsics.areEqual(entry.getKey().getFirst(), schema)) {
                            TemplateBundle templateBundle = entry.getValue().LIZ;
                            if (templateBundle != null) {
                                contextProviderFactoryLJIJJ.registerHolder(TemplateBundle.class, templateBundle);
                            }
                        } else {
                            arrayList.add(Unit.INSTANCE);
                        }
                    }
                }
                EcomSearchLynxTemplateDecodeHelper.LIZ();
                return contextProviderFactoryLJIJJ;
            }
        }
        return contextProviderFactoryLJIJJ;
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer, X.InterfaceC892990Ytq
    public final void LIZIZ(Aweme aweme, String enterFrom) throws JSONException {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        super.LIZIZ(aweme, enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final void LJJJJI(Aweme aweme, String enterFrom) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        super.LJJJJI(aweme, enterFrom);
        C878160YQh.LIZ.getClass();
        ConcurrentHashMap<String, WeakReference<ItemMobParam>> concurrentHashMap = C878160YQh.LJJJJ;
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        concurrentHashMap.put(aid, new WeakReference<>(LJLLLLLL()));
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBaseBulletDelegate, X.InterfaceC893040Ytv
    public final void LJIL(Class<?> bridge, JSONObject param) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(param, "param");
        if (Intrinsics.areEqual(bridge, UpdateGeneralSearchBackgroundMethod.class)) {
            Integer num = this.d;
            if (num != null && num.intValue() == 0) {
                param.optString("bgColor");
                param.optString("centerColor");
                this.a.requestLayout();
                RecyclerView recyclerView = this.H;
                if (recyclerView != null) {
                    recyclerView.requestLayout();
                    return;
                }
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(bridge, InterfaceC892910Yti.class)) {
            return;
        }
        C878160YQh.LIZ.LIZ(LJLLLLLL());
    }

    @Override // X.InterfaceC892860Ytd
    public final void LJIIL(Aweme aweme, String enterFrom, String reactId) throws JSONException {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(reactId, "reactId");
        if (TextUtils.equals(reactId, this.c)) {
            LJLI(aweme, "hotspot");
            SearchLynxListenerRefHolder searchLynxListenerRefHolder = SearchLynxListenerRefHolder.LIZ;
            SearchLynxListenerRefHolder.LIZJ(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchCommodityBulletDelegate(RecyclerView recyclerView, C885570Yhs c885570Yhs, BulletWrapperView itemView, ISearchCommodityAdapter iSearchCommodityAdapter, String str, InterfaceC892700YtN interfaceC892700YtN) {
        super(recyclerView, c885570Yhs, itemView, interfaceC892700YtN);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.Q = iSearchCommodityAdapter;
        this.R = str;
        this.S = interfaceC892700YtN;
        this.U = new C890900YqT();
        this.f9368X = -1;
        this.L0 = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(194));
        this.V0 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLLLL(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r23, final java.lang.Integer r24, com.ss.android.ugc.aweme.feed.model.LogPbBean r25, final int r26, boolean r27, int r28) {
        /*
            Method dump skipped, instructions count: 456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.holder.lynx.SearchCommodityBulletDelegate.LJLLLL(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity, java.lang.Integer, com.ss.android.ugc.aweme.feed.model.LogPbBean, int, boolean, int):void");
    }
}
