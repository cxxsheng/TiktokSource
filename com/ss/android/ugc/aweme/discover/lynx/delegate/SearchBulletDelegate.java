package com.ss.android.ugc.aweme.discover.lynx.delegate;

import X.AbstractC1023460cdB;
import X.AbstractC892220Ysb;
import X.C010W;
import X.C09BC;
import X.C0CZW;
import X.C0Y1F;
import X.C0YD0;
import X.C1168140gOX;
import X.C1184410gom;
import X.C1192580h1x;
import X.C1192970h2a;
import X.C1211300hW9;
import X.C1216460heT;
import X.C14HI;
import X.C1IUN;
import X.C2194581Ao1;
import X.C2380391I0c;
import X.C404380Fmb;
import X.C524680Kb9;
import X.C527020Kev;
import X.C850710XIs;
import X.C860140Xhx;
import X.C861980Xkv;
import X.C861990Xkw;
import X.C863940Xo5;
import X.C875950YHu;
import X.C876030YIc;
import X.C878160YQh;
import X.C883510YeY;
import X.C885630Yhy;
import X.C886510YjO;
import X.C887530Yl2;
import X.C888920YnH;
import X.C890900YqT;
import X.C892170YsW;
import X.C892760YtT;
import X.C892770YtU;
import X.C892800YtX;
import X.C892830Yta;
import X.C892840Ytb;
import X.C893000Ytr;
import X.C893510Yug;
import X.C894730Ywe;
import X.C896300YzB;
import X.C899050Z8q;
import X.InterfaceC373400Edj;
import X.InterfaceC861170Xjc;
import X.InterfaceC871420Y0j;
import X.InterfaceC887440Ykt;
import X.InterfaceC889500YoD;
import X.InterfaceC892700YtN;
import X.InterfaceC892860Ytd;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.bst.api.lynx.LynxInjectData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper;
import com.ss.android.ugc.aweme.discover.lynx.SearchLynxListenerRefHolder;
import com.ss.android.ugc.aweme.discover.lynx.abtest.ChangeThemeSettings;
import com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBulletDelegate;
import com.ss.android.ugc.aweme.discover.lynx.viewholder.SearchMixBulletViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.mob.helpers.AwemeParameterGetter;
import com.ss.android.ugc.aweme.discover.model.SearchObserver;
import com.ss.android.ugc.aweme.discover.model.SearchStateListener;
import com.ss.android.ugc.aweme.discover.model.SearchStateViewModel;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.discover.ui.background.MixSearchChangeColorManager;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.popular.api.PopularRecommendEvent;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges.XGetCardLocationMethod;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.livesearch.ILiveMessageManagerForSearch;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMultiColumnOptV1;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.components.absettings.AwemeJsonMapWriterExperiment;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import com.ss.android.ugc.aweme.search.utils.SearchDensityTool;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated(message = "will be remove, use AnnieX")
/* loaded from: classes15.dex */
public class SearchBulletDelegate extends SearchBaseBulletDelegate implements InterfaceC892860Ytd, Observer<C09BC> {
    public static final /* synthetic */ int V1 = 0;
    public final Lazy C1;
    public String H0;
    public boolean H1;
    public ReadableMap L0;
    public HashMap<String, Object> L1;
    public ReadableMap P0;
    public final Lazy P1;
    public final InterfaceC892700YtN Q;
    public SearchStateViewModel R;
    public final Lazy S;
    public String T;
    public ILynxClientDelegate T1;
    public final C890900YqT U;
    public boolean V;
    public Integer V0;
    public Integer W;

    /* renamed from: X, reason: collision with root package name */
    public int f9409X;

    /* renamed from: Y, reason: collision with root package name */
    public Integer f9410Y;
    public Integer Z;
    public C2380391I0c b1;
    public String g1;
    public final Lazy p1;
    public JSONObject u1;
    public final Lazy v1;
    public final Lazy x1;
    public boolean y1;

    static {
        new C888920YnH();
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final void LJJLIIIJLLLLLLLZ() {
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBaseBulletDelegate, com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBaseBulletDelegate
    public final InterfaceC892700YtN LJLJL() {
        return this.Q;
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final ILynxClientDelegate getLynxClient() {
        return this.T1;
    }

    public final ItemMobParam LJZI() {
        return C1184410gom.LIZ(this.a);
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final void LJJLIL() {
        SearchLynxListenerRefHolder searchLynxListenerRefHolder = SearchLynxListenerRefHolder.LIZ;
        SearchLynxListenerRefHolder.LIZJ(this);
        LL();
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final void LJLJI() {
        if (!this.H1) {
            super.LJLJI();
        } else {
            this.H1 = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBaseBulletDelegate
    public final void LJLJJLL() {
        super.LJLJJLL();
        FragmentActivity fragmentActivity = this.h;
        if (fragmentActivity != null && this.R == null) {
            this.R = SearchStateViewModel.Yk1(fragmentActivity);
        }
    }

    public final View LJZ() {
        View view = this.a;
        while (view != null) {
            if (view.getParent() != null && !(view.getParent() instanceof RecyclerView)) {
                Object parent = view.getParent();
                if (!(parent instanceof View)) {
                    break;
                }
                view = (View) parent;
            } else {
                return view;
            }
        }
        return this.a;
    }

    public final int LJZL() {
        SearchBackgroundConfig searchBgConfig;
        SearchCardUiInfo searchCardUiInfo = this.g;
        InterfaceC892700YtN interfaceC892700YtN = this.Q;
        if (interfaceC892700YtN != null) {
            searchBgConfig = interfaceC892700YtN.getSearchBgConfig();
        } else {
            searchBgConfig = null;
        }
        return C887530Yl2.LIZIZ(searchCardUiInfo, searchBgConfig);
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer, X.InterfaceC1170040gRb
    public final LynxView getLynxView() {
        View viewRealView;
        IKitViewService kitView;
        BulletContainerView bulletContainerView = this.a.getBulletContainerView();
        if (bulletContainerView != null && (kitView = bulletContainerView.getKitView()) != null) {
            viewRealView = kitView.realView();
        } else {
            viewRealView = null;
        }
        if (!(viewRealView instanceof LynxView)) {
            return null;
        }
        return (LynxView) viewRealView;
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBaseBulletDelegate
    public final Map<String, Object> LJLL() {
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
        return super.LJLL();
    }

    public final void LL() {
        if (!this.y1) {
            return;
        }
        ((ILiveMessageManagerForSearch) this.x1.getValue()).stopMessage(false);
        this.y1 = false;
        ILiveMessageManagerForSearch iLiveMessageManagerForSearch = (ILiveMessageManagerForSearch) this.x1.getValue();
        iLiveMessageManagerForSearch.removeMessageListener("WebcastVsProgrammeStateControlMessage", (C892760YtT) this.C1.getValue());
        iLiveMessageManagerForSearch.release();
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer, X.InterfaceC373400Edj
    public final Map<String, Object> OD() {
        SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
        Map<String, Object> mapLJII = SearchDynamicTools.LJII(this.a.getContext(), this.g);
        HashMap<String, Object> map = this.L1;
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                mapLJII.put(entry.getKey(), entry.getValue());
            }
        }
        return mapLJII;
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
            InterfaceC892700YtN interfaceC892700YtN = this.Q;
            AbstractC1023460cdB<?, ?> model = null;
            if (interfaceC892700YtN != null) {
                itemMobParamA = interfaceC892700YtN.a();
            } else {
                itemMobParamA = null;
            }
            c0yd0.LIZLLL = itemMobParamA;
            InterfaceC892700YtN interfaceC892700YtN2 = this.Q;
            if (interfaceC892700YtN2 != null) {
                model = interfaceC892700YtN2.getModel();
            }
            c0yd0.LJIIJ = model;
            c0yd0.LJIIJJI = (C875950YHu) this.p1.getValue();
            Integer num = this.Z;
            if (num != null) {
                iIntValue = num.intValue();
            }
            c0yd0.LJIIL = iIntValue;
            c0yd0.LJIILL = this.f;
            c0yd0.LJIIZILJ = new WeakReference<>(this.a);
            c0yd0.LJIJ = this.V0;
            c0yd0.LJIJI = this.H0;
            c0yd0.LJIJJ = this.b1;
            c890900YqT.LIZIZ = c0yd0;
            this.b = this.U.LIZ();
        }
        LJLJLLL().LIZ = this.b;
        LJLLI().LIZIZ = this.b;
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final void LJJZZIII() throws JSONException {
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
            jSONObject2.put("searchId", LJZI().LJIIL);
            jSONObject2.put("keyword", LJZI().LJFF);
            if (this.u != null) {
                jSONObject2.put("logPb", FastJSONObject.anyToJSONObject(GsonUtil.getGson(), this.u));
            }
            jSONObject.put("logdict", jSONObject2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ly.del.sea102", "senstfe", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LJJZZI("pageScroll", jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public int LJJIJ() {
        int iLJJIJ;
        MultiColumnViewModel multiColumnViewModel;
        NextLiveData<C883510YeY> nextLiveDataFl1;
        C883510YeY value;
        InterfaceC861170Xjc interfaceC861170XjcE0;
        AbstractC892220Ysb abstractC892220YsbLIZ;
        InterfaceC861170Xjc interfaceC861170XjcE02;
        AbstractC892220Ysb abstractC892220YsbLIZ2 = null;
        if (C860140Xhx.LIZ()) {
            InterfaceC892700YtN interfaceC892700YtN = this.Q;
            if (interfaceC892700YtN != null && (interfaceC861170XjcE02 = interfaceC892700YtN.E0()) != null) {
                abstractC892220YsbLIZ2 = interfaceC861170XjcE02.LIZ();
            }
            if (abstractC892220YsbLIZ2 instanceof C892170YsW) {
                Context context = this.a.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                return abstractC892220YsbLIZ2.LIZJ(context);
            }
        }
        int iLJZL = LJZL();
        if (MixMultiColumnExperiment.LIZIZ) {
            if (!SearchMultiColumnOptV1.LIZ() ? !((multiColumnViewModel = (MultiColumnViewModel) this.v1.getValue()) == null || (nextLiveDataFl1 = multiColumnViewModel.fl1()) == null || (value = nextLiveDataFl1.getValue()) == null || value.LIZ != 2) : C0Y1F.LIZIZ(this.g)) {
                if (this.a.getNeedMatchWidth()) {
                    InterfaceC892700YtN interfaceC892700YtN2 = this.Q;
                    if (interfaceC892700YtN2 != null && (interfaceC861170XjcE0 = interfaceC892700YtN2.E0()) != null && (abstractC892220YsbLIZ = interfaceC861170XjcE0.LIZ()) != null) {
                        Context context2 = this.a.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        iLJJIJ = abstractC892220YsbLIZ.LIZJ(context2);
                    } else {
                        iLJJIJ = C14HI.LIZIZ(this.a.getContext(), null, null);
                    }
                } else {
                    iLJJIJ = super.LJJIJ();
                }
            } else {
                iLJJIJ = super.LJJIJ();
            }
        } else {
            iLJJIJ = super.LJJIJ();
        }
        if (this.a.getNeedMatchWidth() && iLJJIJ > 0) {
            return iLJJIJ - (iLJZL * 2);
        }
        return iLJJIJ;
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBaseBulletDelegate, com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public JSONObject LJJI() throws JSONException {
        Integer numValueOf;
        Integer numValueOf2;
        String str;
        Integer numValueOf3;
        SearchDynamicPatch searchDynamicPatch;
        int awemeIndex;
        SearchDynamicPatch searchDynamicPatch2;
        FragmentActivity fragmentActivity;
        boolean zAreEqual;
        DynamicCardData dynamicCardData;
        boolean zAreEqual2;
        String str2;
        String lifeHistoryKey;
        String lifeLogConfig;
        String lifePageConfigKey;
        String searchStyle;
        Boolean defaultLifeTab;
        FragmentActivity fragmentActivity2;
        Object objCreateFailure;
        String id;
        int i;
        String str3;
        int iIntValue;
        Object objFromJson;
        Map<String, Object> map;
        Object objFromJson2;
        Object objFromJson3;
        Object objFromJson4;
        int iIntValue2;
        int iIntValue3;
        LynxInjectData lynxInjectDataCreateLynxInjectRawData;
        ItemMobParam itemMobParamA;
        ItemMobParam itemMobParamA2;
        ItemMobParam itemMobParamA3;
        ItemMobParam itemMobParamA4;
        JSONObject jSONObjectLJJI = super.LJJI();
        jSONObjectLJJI.put("searchId", LJZI().LJIIL);
        jSONObjectLJJI.put("keyword", LJZI().LJFF);
        InterfaceC892700YtN interfaceC892700YtN = this.Q;
        Integer numValueOf4 = null;
        if (interfaceC892700YtN != null && (itemMobParamA4 = interfaceC892700YtN.a()) != null) {
            numValueOf = Integer.valueOf(itemMobParamA4.LJJIJLIJ);
        } else {
            numValueOf = null;
        }
        jSONObjectLJJI.put("search_trace_is_refresh", String.valueOf(numValueOf));
        InterfaceC892700YtN interfaceC892700YtN2 = this.Q;
        if (interfaceC892700YtN2 != null && (itemMobParamA3 = interfaceC892700YtN2.a()) != null) {
            numValueOf2 = Integer.valueOf(itemMobParamA3.LJJIL);
        } else {
            numValueOf2 = null;
        }
        jSONObjectLJJI.put("search_trace_is_chunk", String.valueOf(numValueOf2));
        InterfaceC892700YtN interfaceC892700YtN3 = this.Q;
        if (interfaceC892700YtN3 != null && (itemMobParamA2 = interfaceC892700YtN3.a()) != null) {
            str = itemMobParamA2.LJJJ;
        } else {
            str = null;
        }
        jSONObjectLJJI.put("search_trace_source", str);
        InterfaceC892700YtN interfaceC892700YtN4 = this.Q;
        if (interfaceC892700YtN4 != null && (itemMobParamA = interfaceC892700YtN4.a()) != null) {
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
        if (searchDynamicPatch != null) {
            awemeIndex = searchDynamicPatch.getAwemeIndex();
        } else {
            awemeIndex = -1;
        }
        if (awemeIndex != -1) {
            jSONObjectLJJI.put("aweme_index", awemeIndex);
        }
        String str4 = "";
        if (StringUtilsKt.isNonNullOrEmpty(LJZI().LJJJI)) {
            String str5 = LJZI().LJJJI;
            if (str5 == null) {
                str5 = "";
            }
            jSONObjectLJJI.put("createId", str5);
        }
        if (StringUtilsKt.isNonNullOrEmpty(LJZI().LJJJLL)) {
            String str6 = LJZI().LJJJLL;
            if (str6 == null) {
                str6 = "";
            }
            jSONObjectLJJI.put("columnType", str6);
        }
        jSONObjectLJJI.put("search_session_id", C1IUN.LIZJ.getSearchSessionId());
        DynamicPatch dynamicPatch2 = this.v;
        if (dynamicPatch2 != null && (lynxInjectDataCreateLynxInjectRawData = BstSDK.LIZIZ().createLynxInjectRawData(dynamicPatch2)) != null) {
            jSONObjectLJJI.put(lynxInjectDataCreateLynxInjectRawData.getKey(), lynxInjectDataCreateLynxInjectRawData.getData());
        }
        SearchCardUiInfo searchCardUiInfo = this.g;
        boolean zBooleanValue = false;
        if (searchCardUiInfo != null) {
            if (AwemeJsonMapWriterExperiment.LIZ()) {
                objFromJson4 = C404380Fmb.LIZIZ(searchCardUiInfo);
            } else {
                objFromJson4 = GsonUtil.fromJson(GsonUtil.toJson(searchCardUiInfo), (Class<Object>) Map.class);
            }
            jSONObjectLJJI.put("ui_info", objFromJson4);
            Integer hideTitle = searchCardUiInfo.getHideTitle();
            if (hideTitle != null) {
                iIntValue2 = hideTitle.intValue();
            } else {
                iIntValue2 = 0;
            }
            jSONObjectLJJI.put("hide_title", iIntValue2);
            Integer hideDivider = searchCardUiInfo.getHideDivider();
            if (hideDivider != null) {
                iIntValue3 = hideDivider.intValue();
            } else {
                iIntValue3 = 0;
            }
            jSONObjectLJJI.put("hide_divider", iIntValue3);
        }
        ReadableMap readableMap = this.L0;
        if (readableMap != null) {
            if (AwemeJsonMapWriterExperiment.LIZ()) {
                objFromJson3 = C404380Fmb.LIZIZ(readableMap);
            } else {
                objFromJson3 = GsonUtil.fromJson(GsonUtil.toJson(readableMap), (Class<Object>) Map.class);
            }
            jSONObjectLJJI.put("log_extra", objFromJson3);
        }
        ReadableMap readableMap2 = this.P0;
        if (readableMap2 != null) {
            if (AwemeJsonMapWriterExperiment.LIZ()) {
                objFromJson2 = C404380Fmb.LIZIZ(readableMap2);
            } else {
                objFromJson2 = GsonUtil.fromJson(GsonUtil.toJson(readableMap2), (Class<Object>) Map.class);
            }
            jSONObjectLJJI.put("common_data", objFromJson2);
        }
        DynamicPatch dynamicPatch3 = this.v;
        if (dynamicPatch3 instanceof SearchDynamicPatch) {
            searchDynamicPatch2 = (SearchDynamicPatch) dynamicPatch3;
        } else {
            searchDynamicPatch2 = null;
        }
        if (searchDynamicPatch2 != null && (map = searchDynamicPatch2.subcardCommonData) != null && (!map.isEmpty())) {
            jSONObjectLJJI.put("subcard_common_data", C1192580h1x.LIZIZ.anyToJsonObject(searchDynamicPatch2.subcardCommonData, GsonUtil.getGson()));
        }
        Integer num = this.W;
        if (num != null) {
            jSONObjectLJJI.put("index", num.intValue());
        }
        JSONObject jSONObject = this.u1;
        if (jSONObject != null) {
            if (jSONObjectLJJI.has("storage_data")) {
                Object obj = jSONObjectLJJI.get("storage_data");
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                ExtKt.merge(jSONObject, (JSONObject) obj, true);
            }
            jSONObjectLJJI.put("storage_data", jSONObject);
            jSONObject.toString();
        }
        if (this.V) {
            Integer num2 = this.f9410Y;
            if (num2 != null) {
                jSONObjectLJJI.put("rank", num2.intValue());
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Integer num3 = this.W;
            if (num3 != null) {
                iIntValue = num3.intValue();
            } else {
                iIntValue = -1;
            }
            linkedHashMap.put("index", Integer.valueOf(iIntValue));
            linkedHashMap.put("count", Integer.valueOf(this.f9409X));
            if (AwemeJsonMapWriterExperiment.LIZ()) {
                objFromJson = C404380Fmb.LIZIZ(linkedHashMap);
            } else {
                objFromJson = GsonUtil.fromJson(GsonUtil.toJson(linkedHashMap), (Class<Object>) Map.class);
            }
            jSONObjectLJJI.put("sub_card_info", objFromJson);
        }
        if (Intrinsics.areEqual(this.f, UGCMonitor.TYPE_PHOTO)) {
            jSONObjectLJJI.put("pageTheme", "light");
        }
        if (Intrinsics.areEqual(this.f, "music") && (fragmentActivity2 = this.h) != null) {
            try {
                MusicPlayHelper musicPlayHelper = (MusicPlayHelper) ViewModelProviders.of(fragmentActivity2).get(MusicPlayHelper.class);
                C2194581Ao1 c2194581Ao1Cl1 = musicPlayHelper.cl1();
                if (c2194581Ao1Cl1 != null) {
                    id = c2194581Ao1Cl1.getId();
                } else {
                    id = null;
                }
                jSONObjectLJJI.put("cur_music_id", id);
                PlaybackState playbackStateEl1 = musicPlayHelper.el1();
                if (playbackStateEl1 != null) {
                    i = C1216460heT.LIZ[playbackStateEl1.ordinal()];
                } else {
                    i = -1;
                }
                if (i != 1 && i != 2) {
                    if (i != 3) {
                        if (i != 4 && i == 5) {
                            str3 = "error";
                        } else {
                            str3 = "stopped";
                        }
                    } else {
                        str3 = "paused";
                    }
                } else {
                    str3 = "playing";
                }
                objCreateFailure = jSONObjectLJJI.put("cur_music_status", str3);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ly.del.sea102", "gcompar", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Context context = this.a.getContext();
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        SearchEnterParam searchEnterParamLJIJJLI = C1168140gOX.LJIJJLI(fragmentActivity);
        if (searchEnterParamLJIJJLI != null) {
            zAreEqual = Intrinsics.areEqual(searchEnterParamLJIJJLI.isLifeActivity(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            if (searchEnterParamLJIJJLI != null) {
                zAreEqual2 = Intrinsics.areEqual(searchEnterParamLJIJJLI.isLifeActivity(), Boolean.TRUE);
            } else {
                zAreEqual2 = false;
            }
            if (zAreEqual2) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            linkedHashMap2.put("is_life_activity", str2);
            if (searchEnterParamLJIJJLI == null || (lifeHistoryKey = searchEnterParamLJIJJLI.getLifeHistoryKey()) == null) {
                lifeHistoryKey = "";
            }
            linkedHashMap2.put("history_key", lifeHistoryKey);
            if (searchEnterParamLJIJJLI == null || (lifeLogConfig = searchEnterParamLJIJJLI.getLifeLogConfig()) == null) {
                lifeLogConfig = "";
            }
            linkedHashMap2.put("life_log_config", lifeLogConfig);
            if (searchEnterParamLJIJJLI == null || (lifePageConfigKey = searchEnterParamLJIJJLI.getLifePageConfigKey()) == null) {
                lifePageConfigKey = "";
            }
            linkedHashMap2.put("life_page_config_key", lifePageConfigKey);
            if (searchEnterParamLJIJJLI != null && (defaultLifeTab = searchEnterParamLJIJJLI.getDefaultLifeTab()) != null) {
                zBooleanValue = defaultLifeTab.booleanValue();
            }
            linkedHashMap2.put("default_life_tab", String.valueOf(zBooleanValue));
            if (searchEnterParamLJIJJLI != null && (searchStyle = searchEnterParamLJIJJLI.getSearchStyle()) != null) {
                str4 = searchStyle;
            }
            linkedHashMap2.put("search_style", str4);
        }
        ExtensionsKt.putAll(jSONObjectLJJI, linkedHashMap2);
        Object objOpt = jSONObjectLJJI.opt("log_data");
        if (objOpt != null) {
            try {
                if (objOpt instanceof JSONObject) {
                    if (((JSONObject) objOpt).opt("search_source") == null) {
                        SearchJson searchJson = SearchJson.LIZ;
                        String str7 = LJZI().LJJIJIIJIL;
                        searchJson.getClass();
                        SearchJson.LJFF((JSONObject) objOpt, "search_source", str7);
                    }
                } else if ((objOpt instanceof Map) && ((Map) objOpt).get("search_source") == null) {
                    Map mutableMap = MapsKt__MapsKt.toMutableMap((Map) objOpt);
                    mutableMap.put("search_source", LJZI().LJJIJIIJIL);
                    jSONObjectLJJI.put("log_data", mutableMap);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ly.del.sea102", "gcompar", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        DynamicPatch dynamicPatch4 = this.v;
        if (dynamicPatch4 instanceof DynamicCardData) {
            dynamicCardData = (DynamicCardData) dynamicPatch4;
        } else {
            dynamicCardData = null;
        }
        if (dynamicCardData != null) {
            numValueOf4 = Integer.valueOf(dynamicCardData.getDoubleColumnLayoutType());
        }
        if (numValueOf4 != null && numValueOf4.intValue() != -1) {
            jSONObjectLJJI.put("double_column_layout_type", numValueOf4.intValue());
        }
        return jSONObjectLJJI;
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void setLynxClient(ILynxClientDelegate iLynxClientDelegate) {
        this.T1 = iLynxClientDelegate;
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBaseBulletDelegate
    public final void LJLLJ(JSONObject jSONObject) {
        super.LJLLJ(jSONObject);
        this.L = jSONObject;
    }

    @Subscribe
    public final void onEvent(C892830Yta event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJJZZI("playMusicStart", event.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final ContextProviderFactory LJIJJ(LynxInitDataWrapper templateData) {
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        ContextProviderFactory contextProviderFactoryLJIJJ = super.LJIJJ(templateData);
        if (ChangeThemeSettings.LIZ()) {
            contextProviderFactoryLJIJJ.registerHolder(InterfaceC373400Edj.class, this);
        }
        return contextProviderFactoryLJIJJ;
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
        Runnable runnable = new Runnable() { // from class: X.0YtE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MutableLiveData<Integer> mutableLiveData;
                C876030YIc.LIZ.LIZIZ(this.a.b);
                super/*com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBaseBulletDelegate*/.onViewAttachedToWindow(v);
                MixSearchChangeColorManager mixSearchChangeColorManager = (MixSearchChangeColorManager) this.a.S.getValue();
                if (mixSearchChangeColorManager != null) {
                    mixSearchChangeColorManager.LJIIL = true;
                    mixSearchChangeColorManager.LIZLLL(true);
                }
                final SearchBulletDelegate searchBulletDelegate = this.a;
                FragmentActivity fragmentActivity = searchBulletDelegate.h;
                if (fragmentActivity != null) {
                    C893510Yug c893510Yug = searchBulletDelegate.K;
                    if (c893510Yug != null) {
                        c893510Yug.el1(fragmentActivity, searchBulletDelegate);
                    }
                    SearchStateViewModel searchStateViewModel = searchBulletDelegate.R;
                    if (searchStateViewModel != null && (mutableLiveData = searchStateViewModel.searchState) != null) {
                        LifecycleOwner lifecycleOwnerLIZLLL = C893080Ytz.LIZLLL(searchBulletDelegate.h);
                        SearchObserver searchObserver = new SearchObserver();
                        searchObserver.LIZ(new SearchStateListener() { // from class: X.0YtR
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
                                    searchBulletDelegate.LJLIIIL();
                                } else {
                                    searchBulletDelegate.LJLIIL();
                                }
                            }
                        });
                        mutableLiveData.observe(lifecycleOwnerLIZLLL, searchObserver);
                    }
                }
                C1182980gmT c1182980gmT = C1182980gmT.LIZ;
                C1182980gmT.LJIIIZ(new C1183050gma(this.a.LJZI().LIZJ)).LJJIL();
                SearchBulletDelegate searchBulletDelegate2 = this.a;
                searchBulletDelegate2.getClass();
                Lazy lazy = SearchTool.LIZ;
                FragmentActivity fragmentActivityLJI = SearchTool.LJI(searchBulletDelegate2.a);
                if (fragmentActivityLJI != null) {
                    C885630Yhy.LIZ(fragmentActivityLJI).Yk1(fragmentActivityLJI, (Observer) searchBulletDelegate2.P1.getValue());
                }
            }
        };
        String str = this.g1;
        if (str == null) {
            str = "";
        }
        C1192970h2a.LIZIZ(v, runnable, str, Boolean.TRUE);
        SearchDynamicTools.LJIIL("SearchBulletDelegate.onViewAttachedToWindow");
    }

    @Subscribe
    public void showRecommendWordsCard(C0CZW recommendWordsEvent) {
        Intrinsics.checkNotNullParameter(recommendWordsEvent, "recommendWordsEvent");
        if (recommendWordsEvent.LIZ != null) {
            InterfaceC892700YtN interfaceC892700YtN = this.Q;
            if (interfaceC892700YtN instanceof SearchMixBulletViewHolder) {
                Intrinsics.checkNotNull(interfaceC892700YtN, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.lynx.viewholder.SearchMixBulletViewHolder");
                LJLZ(this, (SearchMixBulletViewHolder) interfaceC892700YtN, null, null, 1, recommendWordsEvent, 6);
            }
        }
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
            if (TextUtils.equals(c893000Ytr.LIZ, LJZI().LJ)) {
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
        InterfaceC892700YtN interfaceC892700YtN = this.Q;
        if (interfaceC892700YtN != null && (interfaceC861170XjcE0 = interfaceC892700YtN.E0()) != null && (abstractC892220YsbLIZ = interfaceC861170XjcE0.LIZ()) != null) {
            Context context = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int iLIZIZ2 = (int) abstractC892220YsbLIZ.LIZIZ(iLIZIZ, context, null);
            if (iLIZIZ2 > 0) {
                return iLIZIZ2;
            }
        }
        return (iLIZIZ - LJZL()) - LJZL();
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final void LJJJJ(C892800YtX event) {
        Intrinsics.checkNotNullParameter(event, "event");
        final JSONObject jSONObject = event.LIZIZ;
        if (jSONObject != null) {
            LJZI().LJIL = new Function1<Aweme, String>() { // from class: com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBulletDelegate$onEnterDetailActivity$1$1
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
            ItemMobParam itemMobParamLJZI = LJZI();
            String strOptString = jSONObject.optString("impr_id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            itemMobParamLJZI.LJIIJ(strOptString);
            ItemMobParam itemMobParamLJZI2 = LJZI();
            String strOptString2 = jSONObject.optString("search_id");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            itemMobParamLJZI2.LJIIZILJ(strOptString2);
            String strOptString3 = jSONObject.optString("log");
            if (!TextUtils.isEmpty(strOptString3)) {
                ItemMobParam itemMobParamLJZI3 = LJZI();
                Intrinsics.checkNotNull(strOptString3);
                Map<String, String> mapLIZIZ = C888920YnH.LIZIZ(strOptString3);
                Intrinsics.checkNotNullParameter(mapLIZIZ, "<set-?>");
                itemMobParamLJZI3.LJJIIJZLJL = mapLIZIZ;
            }
            String strOptString4 = jSONObject.optString("dynamic_params");
            if (!TextUtils.isEmpty(strOptString4)) {
                ItemMobParam itemMobParamLJZI4 = LJZI();
                Intrinsics.checkNotNull(strOptString4);
                Map<String, ? extends Function1<? super Aweme, String>> mapLIZ = AwemeParameterGetter.LIZ(C888920YnH.LIZIZ(strOptString4));
                Intrinsics.checkNotNullParameter(mapLIZ, "<set-?>");
                itemMobParamLJZI4.LJJIIZ = mapLIZ;
            }
        }
        C878160YQh.LIZ.LIZ(LJZI());
    }

    @Subscribe
    public final void onEvent(C524680Kb9 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (TextUtils.equals(event.LIZ, String.valueOf(this.b))) {
            long j = event.LIZIZ;
            LL();
            if (!this.y1) {
                this.y1 = true;
                ILiveMessageManagerForSearch iLiveMessageManagerForSearch = (ILiveMessageManagerForSearch) this.x1.getValue();
                Context context = this.a.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                iLiveMessageManagerForSearch.init(j, context, "WebcastVsProgrammeStateControlMessage");
                iLiveMessageManagerForSearch.addMessageListener("WebcastVsProgrammeStateControlMessage", (C892760YtT) this.C1.getValue());
                if (this.y1) {
                    ((ILiveMessageManagerForSearch) this.x1.getValue()).startMessage();
                }
            }
        }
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
        MixSearchChangeColorManager mixSearchChangeColorManager = (MixSearchChangeColorManager) this.S.getValue();
        if (mixSearchChangeColorManager != null) {
            mixSearchChangeColorManager.LIZJ(!TextUtils.equals(this.T, LJZI().LJFF));
        }
        Lazy lazy = SearchTool.LIZ;
        FragmentActivity fragmentActivityLJI = SearchTool.LJI(this.a);
        if (fragmentActivityLJI != null) {
            C885630Yhy.LIZ(fragmentActivityLJI).Zk1((Observer) this.P1.getValue());
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void openXigua(C863940Xo5 event) {
        List<Aweme> awemeList;
        Aweme aweme;
        RecyclerView.ViewHolder viewHolder;
        Intrinsics.checkNotNullParameter(event, "event");
        DynamicPatch dynamicPatch = this.v;
        if (dynamicPatch != null && (awemeList = dynamicPatch.getAwemeList()) != null && (aweme = awemeList.get(0)) != null && TextUtils.equals(event.LIZ.getAid(), aweme.getAid()) && event.LIZIZ == 2) {
            Context context = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ItemMobParam itemMobParamLJZI = LJZI();
            String str = C1184410gom.LIZ(this.a).LJFF;
            int i = event.LIZJ;
            Object obj = this.Q;
            Integer numValueOf = null;
            if ((obj instanceof SearchMixBulletViewHolder) && (viewHolder = (RecyclerView.ViewHolder) obj) != null) {
                numValueOf = Integer.valueOf(viewHolder.getAdapterPosition());
            }
            C861980Xkv.LIZ(context, aweme, itemMobParamLJZI, new C861990Xkw(str, i, numValueOf));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0172 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x017f  */
    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.Integer, java.lang.Integer> LJJIII(com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch r18) {
        /*
            Method dump skipped, instructions count: 673
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBulletDelegate.LJJIII(com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch):kotlin.Pair");
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer, X.InterfaceC1170040gRb
    public final void sendEvent(String str, Object obj) {
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
        LJJZZI("searchCardStatusChange", (JSONObject) obj);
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
        concurrentHashMap.put(aid, new WeakReference<>(LJZI()));
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer, X.InterfaceC892990Ytq
    public final void LIZIZ(Aweme aweme, String enterFrom) throws JSONException {
        IKitViewService iKitViewService;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        super.LIZIZ(aweme, enterFrom);
        String cityId = aweme.getCityId();
        String tabId = aweme.getTabId();
        String collectionId = aweme.getCollectionId();
        if (cityId != null && tabId != null && collectionId != null && (iKitViewService = this.q) != null) {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("city_id", cityId);
            jSONObject2.put("tab_id", tabId);
            jSONObject2.put("collection_id", collectionId);
            jSONObject.put("city_info", jSONObject2);
            iKitViewService.sendEvent("backFromSearchVideoList", jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer, X.InterfaceC893040Ytv
    public final JSONObject LJJII(Class<?> bridge, JSONObject param) throws JSONException {
        int top;
        int iLIZLLL;
        Pair<Integer, Integer> pairLIZIZ;
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(param, "param");
        if (Intrinsics.areEqual(bridge, XGetCardLocationMethod.class)) {
            View viewLJZ = LJZ();
            int iLIZLLL2 = C850710XIs.LIZLLL(viewLJZ.getTop());
            int iLIZLLL3 = C850710XIs.LIZLLL(viewLJZ.getBottom());
            int bottom = 0;
            if (C010W.LIZ) {
                InterfaceC889500YoD interfaceC889500YoD = this.I;
                if (interfaceC889500YoD != null && (pairLIZIZ = interfaceC889500YoD.LIZIZ()) != null) {
                    bottom = C850710XIs.LIZLLL(pairLIZIZ.getFirst().intValue());
                    iLIZLLL = C850710XIs.LIZLLL(pairLIZIZ.getSecond().intValue());
                } else {
                    iLIZLLL = 0;
                }
            } else {
                RecyclerView recyclerView = this.H;
                if (recyclerView != null) {
                    top = recyclerView.getTop();
                } else {
                    top = 0;
                }
                RecyclerView recyclerView2 = this.H;
                if (recyclerView2 != null) {
                    bottom = recyclerView2.getBottom();
                }
                iLIZLLL = bottom;
                bottom = top;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("card_top_offset", iLIZLLL2 - bottom);
            jSONObject.put("card_bottom_offset", iLIZLLL3 - bottom);
            jSONObject.put("container_height", iLIZLLL - bottom);
            return jSONObject;
        }
        C892770YtU.LIZ(bridge, param);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x012a  */
    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBaseBulletDelegate, X.InterfaceC893040Ytv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIL(java.lang.Class<?> r17, org.json.JSONObject r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 700
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBulletDelegate.LJIL(java.lang.Class, org.json.JSONObject):void");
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

    /* JADX WARN: Removed duplicated region for block: B:42:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJLLLLLL(com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch r9, final java.lang.Integer r10, final int r11) {
        /*
            r8 = this;
            r3 = 0
            if (r9 == 0) goto L93
            java.lang.String r4 = r9.getCardTypeName()
        L7:
            java.lang.String r7 = "video"
            java.lang.String r2 = "live"
            if (r4 == 0) goto L91
            int r1 = r4.hashCode()
            r0 = 204283410(0xc2d1e12, float:1.3336484E-31)
            if (r1 == r0) goto L87
            r0 = 371958500(0x162ba2e4, float:1.3864669E-25)
            if (r1 != r0) goto L91
            java.lang.String r0 = "aweme_mix"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L91
            r6 = r7
        L24:
            r4 = 0
            r5 = 1
            if (r6 != 0) goto L7c
            if (r9 == 0) goto L7a
            java.lang.String r1 = r9.getCardTypeName()
        L2e:
            java.lang.String r0 = "star_user"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L56
            java.lang.String r2 = r9.getSchema()
            if (r2 == 0) goto L53
            java.lang.String r1 = "use_search_horizontal"
            r0 = 2
            boolean r0 = kotlin.text.StringsKt.contains$default(r2, r1, r4, r0, r3)
            if (r0 != r5) goto L53
            java.lang.String r2 = "search-horizontal"
        L47:
            com.ss.android.ugc.aweme.discover.lynx.delegate.BulletWrapperView r1 = r8.a
            X.0YAE r0 = new X.0YAE
            r0.<init>()
            X.C1192970h2a.LIZ(r1, r0)
        L51:
            r4 = 1
        L52:
            return r4
        L53:
            java.lang.String r2 = "horizontal-list"
            goto L47
        L56:
            if (r9 == 0) goto L5c
            java.lang.String r3 = r9.getSubCardName()
        L5c:
            java.lang.String r0 = "horizontal_live"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto L6d
            java.lang.String r0 = "horizontal_video"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L52
            r2 = r7
        L6d:
            com.ss.android.ugc.aweme.discover.lynx.delegate.BulletWrapperView r1 = r8.a
            X.0YHn r0 = new X.0YHn
            com.ss.android.ugc.aweme.search.model.SearchDynamicPatch r9 = (com.ss.android.ugc.aweme.search.model.SearchDynamicPatch) r9
            r0.<init>()
            X.C1192970h2a.LIZ(r1, r0)
            goto L51
        L7a:
            r1 = r3
            goto L2e
        L7c:
            com.ss.android.ugc.aweme.discover.lynx.delegate.BulletWrapperView r1 = r8.a
            X.0YAF r0 = new X.0YAF
            r0.<init>()
            X.C1192970h2a.LIZ(r1, r0)
            goto L51
        L87:
            java.lang.String r0 = "aweme_live_lynx"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L91
            r6 = r2
            goto L24
        L91:
            r6 = r3
            goto L24
        L93:
            r4 = r3
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBulletDelegate.LJLLLLLL(com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch, java.lang.Integer, int):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchBulletDelegate(RecyclerView recyclerView, InterfaceC889500YoD interfaceC889500YoD, BulletWrapperView itemView, InterfaceC892700YtN interfaceC892700YtN) {
        super(recyclerView, interfaceC889500YoD, itemView, interfaceC892700YtN);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.Q = interfaceC892700YtN;
        this.S = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 320));
        this.U = new C890900YqT();
        this.f9409X = -1;
        this.p1 = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(237));
        this.v1 = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 406));
        this.x1 = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(236));
        this.C1 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 322));
        this.P1 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 321));
        this.T1 = new C894730Ywe() { // from class: X.0Yx4
            {
                super(this.b);
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) throws JSONException {
                Object obj;
                Object obj2;
                boolean z;
                long jLongValue;
                long jLongValue2;
                Object next;
                Object next2;
                Long l;
                Long l2;
                super.onTimingUpdate(map, map2, str);
                C2380391I0c c2380391I0c = this.b.b1;
                if (c2380391I0c != null && str != null && str.length() != 0 && map2 != null) {
                    JSONArray jSONArray = new JSONArray();
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"|"}, false, 0, 6, (Object) null);
                    if (listSplit$default.size() == 2) {
                        obj2 = listSplit$default.get(0);
                        obj = listSplit$default.get(1);
                    } else {
                        obj = null;
                        obj2 = null;
                    }
                    SearchBulletDelegate searchBulletDelegate = this.b;
                    if (!searchBulletDelegate.B && !searchBulletDelegate.C) {
                        z = false;
                    } else {
                        z = true;
                    }
                    Long l3 = map2.get("ui_operation_flush_start");
                    if (l3 != null) {
                        jLongValue = l3.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    Long l4 = map2.get("ui_operation_flush_end");
                    if (l4 != null) {
                        jLongValue2 = l4.longValue();
                    } else {
                        jLongValue2 = 0;
                    }
                    long j = jLongValue2 - jLongValue;
                    if (j > 0) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("card", obj2);
                        jSONObject.put("sub_type", obj);
                        jSONObject.put("sub_stage", "flush");
                        jSONObject.put("value", j);
                        jSONArray.put(jSONObject);
                    }
                    if (z) {
                        c2380391I0c.Yk1(new C899350Z9u(new C2380421I0f(j, SystemClock.uptimeMillis() - (System.currentTimeMillis() - jLongValue)), jLongValue, z, jSONArray));
                        return;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, Long> entry : map2.entrySet()) {
                        if (entry.getValue() instanceof Number) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    Iterator it = linkedHashMap.entrySet().iterator();
                    if (!it.hasNext()) {
                        next = null;
                    } else {
                        next = it.next();
                        if (it.hasNext()) {
                            Object value = ((Map.Entry) next).getValue();
                            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue3 = ((Long) value).longValue();
                            do {
                                Object next3 = it.next();
                                Object value2 = ((Map.Entry) next3).getValue();
                                Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.Long");
                                long jLongValue4 = ((Long) value2).longValue();
                                if (jLongValue3 < jLongValue4) {
                                    next = next3;
                                    jLongValue3 = jLongValue4;
                                }
                            } while (it.hasNext());
                        }
                    }
                    Map.Entry entry2 = (Map.Entry) next;
                    if (entry2 == null) {
                        return;
                    }
                    Iterator it2 = linkedHashMap.entrySet().iterator();
                    if (!it2.hasNext()) {
                        next2 = null;
                    } else {
                        next2 = it2.next();
                        if (it2.hasNext()) {
                            Object value3 = ((Map.Entry) next2).getValue();
                            Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue5 = ((Long) value3).longValue();
                            do {
                                Object next4 = it2.next();
                                Object value4 = ((Map.Entry) next4).getValue();
                                Intrinsics.checkNotNull(value4, "null cannot be cast to non-null type kotlin.Long");
                                long jLongValue6 = ((Long) value4).longValue();
                                if (jLongValue5 > jLongValue6) {
                                    next2 = next4;
                                    jLongValue5 = jLongValue6;
                                }
                            } while (it2.hasNext());
                        }
                    }
                    Map.Entry entry3 = (Map.Entry) next2;
                    if (entry3 == null) {
                        return;
                    }
                    Object value5 = entry2.getValue();
                    if (!(value5 instanceof Long) || (l = (Long) value5) == null) {
                        return;
                    }
                    long jLongValue7 = l.longValue();
                    Object value6 = entry3.getValue();
                    if (!(value6 instanceof Long) || (l2 = (Long) value6) == null) {
                        return;
                    }
                    long jLongValue8 = l2.longValue();
                    Long l5 = (Long) linkedHashMap.get("create_vdom_start");
                    if (l5 != null) {
                        long jLongValue9 = l5.longValue();
                        long j2 = jLongValue - jLongValue9;
                        if (jLongValue9 > 0 && j2 > 0) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("card", obj2);
                            jSONObject2.put("sub_type", obj);
                            jSONObject2.put("sub_stage", "updateData");
                            jSONObject2.put("value", j2);
                            jSONArray.put(jSONObject2);
                        }
                    }
                    c2380391I0c.Yk1(new C899350Z9u(new C2380421I0f(jLongValue7 - jLongValue8, SystemClock.uptimeMillis() - (System.currentTimeMillis() - jLongValue8)), jLongValue8, z, jSONArray));
                }
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJLZ(SearchBulletDelegate searchBulletDelegate, SearchMixBulletViewHolder bulletViewHolder, Map map, Map map2, int i, C0CZW c0czw, int i2) {
        JSONObject jSONObject;
        InterfaceC887440Ykt interfaceC887440YktLIZJ;
        InterfaceC871420Y0j interfaceC871420Y0j;
        JSONObject jSONObject2 = null;
        if ((i2 & 2) != 0) {
            map = null;
        }
        if ((i2 & 4) != 0) {
            map2 = null;
        }
        if ((i2 & 8) != 0) {
            i = 2;
        }
        if ((i2 & 16) != 0) {
            c0czw = null;
        }
        searchBulletDelegate.getClass();
        Intrinsics.checkNotNullParameter(bulletViewHolder, "bulletViewHolder");
        Integer num = searchBulletDelegate.V0;
        if (num != null) {
            int iIntValue = num.intValue();
            if (i != 1) {
                if (i == 2) {
                    View itemView = bulletViewHolder.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    bulletViewHolder.V0(itemView, false);
                    bulletViewHolder.Z0(iIntValue, map, map2);
                    return;
                }
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("receive RecommendWordsEvent: ");
            if (c0czw != null) {
                jSONObject = c0czw.LIZ;
            } else {
                jSONObject = null;
            }
            sb.append(jSONObject);
            C886510YjO.LIZIZ(StringBuilderCache.release(sb));
            InterfaceC889500YoD interfaceC889500YoD = searchBulletDelegate.I;
            if (interfaceC889500YoD != null) {
                interfaceC887440YktLIZJ = interfaceC889500YoD.LIZJ(iIntValue);
            } else {
                interfaceC887440YktLIZJ = null;
            }
            if (!(interfaceC887440YktLIZJ instanceof InterfaceC871420Y0j) || (interfaceC871420Y0j = (InterfaceC871420Y0j) interfaceC887440YktLIZJ) == null) {
                return;
            }
            PopularRecommendEvent popularRecommendEvent = PopularRecommendEvent.LYNX_REQUEST;
            if (c0czw != null) {
                jSONObject2 = c0czw.LIZ;
            }
            interfaceC871420Y0j.onEvent(popularRecommendEvent, jSONObject2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLLLL(com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData r11, java.lang.Integer r12, com.ss.android.ugc.aweme.feed.model.LogPbBean r13, int r14, boolean r15, int r16, X.C890080Yp9 r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBulletDelegate.LJLLLL(com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData, java.lang.Integer, com.ss.android.ugc.aweme.feed.model.LogPbBean, int, boolean, int, X.0Yp9):void");
    }
}
