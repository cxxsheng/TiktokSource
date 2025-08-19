package com.bytedance.locallife.poi.poidetail.container.plugin.perf;

import X.C02A8;
import X.C1094820eUH;
import X.C1906330zbA;
import X.C1906380zbF;
import X.C1906540zbV;
import X.C1906550zbW;
import X.C1906560zbX;
import X.C1906600zbb;
import X.C1906610zbc;
import X.C1909570zgO;
import X.C1912220zkf;
import X.InterfaceC207658167p;
import Y.AObserverS253S0100000_23;
import Y.AObserverS267S0100000_37;
import android.os.SystemClock;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback;
import com.bytedance.ies.ugc.aweme.fmp.core.diff.DiffCalMode;
import com.bytedance.ies.ugc.aweme.fmp.core.diff.DiffResult;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.biz.fmp.PoiChainDurationMonitor;
import com.bytedance.locallife.biz.plugin.AbsDitoFmpPlugin;
import com.bytedance.locallife.cube.Cube;
import com.bytedance.locallife.cube.api.i.ICubeGlobalListener;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.common.settings.DitoCommonSettings;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.locallife.poi.poidetail.container.helper.CardPerfReportDetailHelper;
import com.bytedance.locallife.poi.poidetail.container.plugin.perf.PoiPerfFmpPlugin;
import com.bytedance.locallife.poi.settings.IPoiSetting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.PerformerBox;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class PoiPerfFmpPlugin extends AbsDitoFmpPlugin {
    public static boolean x = true;
    public static final C1094820eUH y = new C1094820eUH();
    public boolean o;

    /* renamed from: t, reason: collision with root package name */
    public Boolean f8061t;
    public List<String> u;
    public Long w;
    public final Lazy p = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(203));
    public final ConcurrentHashMap<String, PoiCardFmpInfo> q = new ConcurrentHashMap<>();
    public final List<C1906600zbb> r = new ArrayList();
    public final C1906560zbX s = new C1906560zbX(new LinkedHashMap(), null, null);
    public final List<String> v = new ArrayList();

    @Override // com.bytedance.locallife.biz.plugin.AbsDitoFmpPlugin
    public final FmpCallback LJJ() {
        return new FmpCallback() { // from class: X.0zbi
            @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
            public final boolean canStartCalculate() {
                return this.LIZ.o;
            }

            @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
            public final String getViewGroupName(View view) {
                return FmpCallback.DefaultImpls.getViewGroupName(this, view);
            }

            @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
            public final boolean isViewValid(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                if (!(view instanceof C1917490ztA) && !(view instanceof C1917480zt9)) {
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
            public final boolean needCalculateCardFmp(View targetCard) {
                Intrinsics.checkNotNullParameter(targetCard, "targetCard");
                PoiPerfFmpPlugin poiPerfFmpPlugin = this.LIZ;
                if (poiPerfFmpPlugin.f8061t == null) {
                    float fLJIJJLI = IPoiSetting.LIZ().LJIJJLI();
                    boolean z = true;
                    if (fLJIJJLI <= 0.0f || new SecureRandom().nextFloat() > fLJIJJLI) {
                        Dito dito = Dito.LIZ;
                        InterfaceC1906730zbo interfaceC1906730zboLJFF = C1912680zlP.LJFF();
                        if (interfaceC1906730zboLJFF != null) {
                            ((C1913300zmP) interfaceC1906730zboLJFF).LIZLLL();
                        }
                        z = false;
                    }
                    poiPerfFmpPlugin.f8061t = Boolean.valueOf(z);
                }
                if (!Intrinsics.areEqual(this.LIZ.f8061t, Boolean.TRUE)) {
                    return false;
                }
                return targetCard instanceof BaseDitoView;
            }

            @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
            public final void onFmpResult(FmpCallback.Type type, long j, long j2, FmpCallback.Metrics metrics) throws JSONException {
                String str;
                HashMap<String, String> map;
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(metrics, "metrics");
                FmpCallback.DefaultImpls.onFmpResult(this, type, j, j2, metrics);
                PoiBundle poiBundleLJJIIZ = this.LIZ.LJJIIZ();
                if (poiBundleLJJIIZ != null && (map = poiBundleLJJIIZ.adParams) != null) {
                    str = map.get("creative_id");
                } else {
                    str = null;
                }
                if (str != null && str.length() != 0) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("custom_page_open_duration", Long.valueOf(j));
                    C160N c160nLIZ = HostServiceUtilsKt.LJII().LIZ();
                    if (c160nLIZ != null) {
                        c160nLIZ.LJ(str, linkedHashMap);
                    }
                }
                HostServiceUtilsKt.LJIIZILJ().LIZJ();
                MutableLiveData mutableLiveDataLJJJJZI = this.LIZ.LJ().LJJJJZI(1, "poi_detail_fmp_complete");
                JSONObject jSONObject = new JSONObject();
                PoiPerfFmpPlugin poiPerfFmpPlugin = this.LIZ;
                jSONObject.put("type", type.ordinal());
                jSONObject.put("fmpEndTS", System.currentTimeMillis() - (SystemClock.elapsedRealtime() - j2));
                jSONObject.put("duration", j);
                jSONObject.put("card_time_detail", C02A8.LIZJ(poiPerfFmpPlugin.q));
                mutableLiveDataLJJJJZI.setValue(jSONObject);
                this.LIZ.getClass();
                long jLJJIIJZLJL = PoiPerfFmpPlugin.LJJIIJZLJL(j2);
                C1916390zrO.LIZ.d("PoiPerfFmpPlugin", "onFmp");
                this.LIZ.s.LJFF(Long.valueOf(jLJJIIJZLJL));
                this.LIZ.s.LJ(Long.valueOf(jLJJIIJZLJL - j));
                this.LIZ.q.clear();
                ((ArrayList) this.LIZ.r).clear();
            }

            @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
            public final void onCardStateChange(View view, boolean z, boolean z2, long j, long j2) {
                FmpCallback.DefaultImpls.onCardStateChange(this, view, z, z2, j, j2);
            }

            @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
            public final void onCalculateLayoutChange(long j, long j2, int i, int i2, int i3, int i4, float f, float f2, boolean z) {
                FmpCallback.DefaultImpls.onCalculateLayoutChange(this, j, j2, i, i2, i3, i4, f, f2, z);
            }

            @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
            public final void onCalculateLayoutChange(long j, long j2, byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4, float f, float f2, boolean z, DiffResult diffResult) {
                FmpCallback.DefaultImpls.onCalculateLayoutChange(this, j, j2, bArr, bArr2, i, i2, i3, i4, f, f2, z, diffResult);
            }
        };
    }

    @Override // com.bytedance.locallife.biz.plugin.AbsDitoFmpPlugin
    public final DiffCalMode LJIJJLI() {
        if (DitoCommonSettings.LIZ().getDisableFmpViewDiff()) {
            return DiffCalMode.CLOSE;
        }
        return DiffCalMode.CAL_FMP_HAPPEN;
    }

    public final PoiBundle LJJIIZ() {
        Object obj = LJI().A.get("poi_bundle");
        if (obj instanceof PoiBundle) {
            return (PoiBundle) obj;
        }
        return null;
    }

    @Override // com.bytedance.locallife.biz.plugin.AbsDitoFmpPlugin
    public final void LJJII() {
        LJ().LJJIJIIJI().observeForever(new AObserverS267S0100000_37(this, 159));
        LJ().LJJ().observeForever(new AObserverS267S0100000_37(this, BalanceExecutionNormalLow.ID));
        LJ().LJJI().observeForever(new AObserverS267S0100000_37(this, 161));
    }

    @Override // com.bytedance.locallife.biz.plugin.AbsDitoFmpPlugin
    public final Map<String, String> LJIJJ() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        PoiBundle poiBundleLJJIIZ = LJJIIZ();
        String str7 = null;
        if (poiBundleLJJIIZ != null) {
            str = poiBundleLJJIIZ.enterMethod;
        } else {
            str = null;
        }
        String str8 = "";
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("enter_method", str);
        PoiBundle poiBundleLJJIIZ2 = LJJIIZ();
        if (poiBundleLJJIIZ2 != null) {
            str2 = poiBundleLJJIIZ2.enterId;
        } else {
            str2 = null;
        }
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("poi_enter_id", str2);
        InterfaceC207658167p interfaceC207658167pLJIILL = HostServiceUtilsKt.LJIILL();
        PoiBundle poiBundleLJJIIZ3 = LJJIIZ();
        if (poiBundleLJJIIZ3 != null) {
            str3 = poiBundleLJJIIZ3.cityCode;
        } else {
            str3 = null;
        }
        if (interfaceC207658167pLJIILL.LIZ(str3)) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        linkedHashMap.put("poi_device_samecity", str4);
        PoiBundle poiBundleLJJIIZ4 = LJJIIZ();
        if (poiBundleLJJIIZ4 != null) {
            str5 = poiBundleLJJIIZ4.lifeExtraInfo;
        } else {
            str5 = null;
        }
        if (str5 != null) {
            str8 = str5;
        }
        linkedHashMap.put("life_extra_info", str8);
        try {
            Object obj = LJI().A.get("PoiDetailNewMobExtraParams");
            if (obj instanceof String) {
                str6 = (String) obj;
            } else {
                str6 = null;
            }
            if (str6 != null) {
                JSONObject jSONObject = new JSONObject(str6);
                String strOptString = jSONObject.optString("req_id");
                Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(PoiMobConstants.Key.REQ_ID)");
                linkedHashMap.put("req_id", strOptString);
                String strOptString2 = jSONObject.optString("life_mall_filter_session_id");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "jsonObject.optString(Poi…E_MALL_FILTER_SESSION_ID)");
                str7 = (String) linkedHashMap.put("life_mall_filter_session_id", strOptString2);
            }
            Result.m1866constructorimpl(str7);
            return linkedHashMap;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.p.poi.con.plu.per1.PoiPerfFmpPlugin", "getBounceEventProps", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return linkedHashMap;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.locallife.biz.plugin.AbsDitoFmpPlugin
    public final Map<String, String> LJIL() {
        int i;
        int iAreEqual;
        String str;
        Pair[] pairArr = new Pair[3];
        PoiBundle poiBundleLJJIIZ = LJJIIZ();
        boolean z = true;
        if (poiBundleLJJIIZ != null && poiBundleLJJIIZ.shouldOpenGoodsDetailAuto()) {
            i = 1;
        } else {
            i = 0;
        }
        pairArr[0] = TuplesKt.to("has_modal_view", String.valueOf(i));
        PoiBundle poiBundleLJJIIZ2 = LJJIIZ();
        if (poiBundleLJJIIZ2 != null) {
            iAreEqual = Intrinsics.areEqual(poiBundleLJJIIZ2.isCheckInAnchor, Boolean.TRUE);
        } else {
            iAreEqual = 0;
        }
        pairArr[1] = TuplesKt.to("is_checkin_anchor", String.valueOf(iAreEqual));
        C1094820eUH c1094820eUH = y;
        PoiBundle poiBundleLJJIIZ3 = LJJIIZ();
        if (poiBundleLJJIIZ3 == null || (str = poiBundleLJJIIZ3.poiId) == null) {
            str = "";
        }
        c1094820eUH.getClass();
        if (str.length() != 0) {
            z = false;
        }
        int i2 = -1;
        if (!z) {
            int iIndexOf = ((ArrayList) c1094820eUH.LIZ).indexOf(str);
            if (iIndexOf != -1) {
                ((ArrayList) c1094820eUH.LIZ).remove(iIndexOf);
                ((ArrayList) c1094820eUH.LIZ).add(0, str);
                i2 = iIndexOf;
            } else {
                ((ArrayList) c1094820eUH.LIZ).add(0, str);
                if (((ArrayList) c1094820eUH.LIZ).size() > 5) {
                    ((ArrayList) c1094820eUH.LIZ).remove(5);
                }
            }
        }
        pairArr[2] = TuplesKt.to("poi_cache_hit_record", String.valueOf(i2));
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.locallife.biz.plugin.AbsDitoFmpPlugin, com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.locallife.dito.core.AbsDitoPlugin
    public final void LJII() {
        int i;
        super.LJII();
        PoiChainDurationMonitor poiChainDurationMonitor = this.d;
        int iAreEqual = 0;
        if (poiChainDurationMonitor != null) {
            PoiBundle poiBundleLJJIIZ = LJJIIZ();
            if (poiBundleLJJIIZ != null && poiBundleLJJIIZ.shouldOpenGoodsDetailAuto()) {
                i = 1;
            } else {
                i = 0;
            }
            poiChainDurationMonitor.LJII("has_modal_view", String.valueOf(i));
        }
        PoiChainDurationMonitor poiChainDurationMonitor2 = this.d;
        if (poiChainDurationMonitor2 != null) {
            PoiBundle poiBundleLJJIIZ2 = LJJIIZ();
            if (poiBundleLJJIIZ2 != null) {
                iAreEqual = Intrinsics.areEqual(poiBundleLJJIIZ2.isCheckInAnchor, Boolean.TRUE);
            }
            poiChainDurationMonitor2.LJII("is_checkin_anchor", String.valueOf(iAreEqual));
        }
        LJ().LJJJJZI(1, "lynx_fmp_live_data").observeForever(new AObserverS267S0100000_37(this, 164));
        LJ().LJJJJZI(1, "poi_all_card_perf_info_detail_data").observeForever(new AObserverS267S0100000_37(this, 165));
        LJ().LJJJJZI(1, "poi_all_card_perf_info_exec_lynx_load").observeForever(new AObserverS267S0100000_37(this, 166));
        LJI().g.LJII().observeForever(new AObserverS267S0100000_37(this, 167));
        LJI().g.LJIIIIZZ().observeForever(new AObserverS267S0100000_37(this, 168));
        LJ().LJJJJZI(1, "lynx_timeline_live_data").observeForever(new AObserverS253S0100000_23(this, 4));
        LJ().LJJJJZI(1, "send_request").observeForever(new AObserverS267S0100000_37(this, 169));
        LJ().LJJIJ().observeForever(new AObserverS267S0100000_37(this, 170));
        LJ().LJJ().observeForever(new AObserverS267S0100000_37(this, 171));
        LJ().LJJIII().observeForever(new AObserverS267S0100000_37(this, 162));
        DitoFragment ditoFragmentLJFF = LJFF();
        if (ditoFragmentLJFF != null) {
            ditoFragmentLJFF.PV().LJJLJ(1, "card_fmp_result").observe(ditoFragmentLJFF, new AObserverS267S0100000_37(this, 163));
        }
    }

    public static long LJJIIJZLJL(long j) {
        return System.currentTimeMillis() - (SystemClock.elapsedRealtime() - j);
    }

    @Override // com.bytedance.locallife.biz.plugin.AbsDitoFmpPlugin, com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIIZ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        super.LJIIIZ(lifeData);
        HostServiceUtilsKt.LJIIZILJ().LIZJ();
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIJ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        if (LJFF() != null) {
            HostServiceUtilsKt.LJIIZILJ().LJIIJJI();
        }
    }

    @Override // com.bytedance.locallife.biz.plugin.AbsDitoFmpPlugin
    public final boolean LJJIII(C1909570zgO componentLifeData) {
        String subType;
        DitoNode ditoNode;
        Intrinsics.checkNotNullParameter(componentLifeData, "componentLifeData");
        BaseDitoModel<?> baseDitoModel = componentLifeData.LIZIZ;
        if (baseDitoModel != null && (ditoNode = baseDitoModel.LIZIZ.LIZ) != null) {
            subType = ditoNode.getSubType();
        } else {
            subType = null;
        }
        return Intrinsics.areEqual(subType, "lynx");
    }

    @Override // com.bytedance.locallife.biz.plugin.AbsDitoFmpPlugin, com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        super.LJIIL(lifeData);
        final C1906560zbX c1906560zbX = this.s;
        CollectionsKt__MutableCollectionsKt.removeAll(c1906560zbX.LIZ().entrySet(), AFLambdaS395S0000000_37.get$arr$(42));
        c1906560zbX.LIZLLL();
        ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0zbU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Set<Map.Entry<String, C1906550zbW>> setEntrySet = c1906560zbX.LIZ().entrySet();
                PoiPerfFmpPlugin poiPerfFmpPlugin = this;
                C1906560zbX c1906560zbX2 = c1906560zbX;
                Iterator<T> it = setEntrySet.iterator();
                while (it.hasNext()) {
                    C1906550zbW c1906550zbW = (C1906550zbW) ((Map.Entry) it.next()).getValue();
                    String strLJ = c1906550zbW.LIZJ().LJ();
                    String strLIZLLL = c1906550zbW.LIZLLL();
                    if (strLJ != null) {
                        C1276160jCl<ICubeGlobalListener> c1276160jCl = Cube.LIZ;
                        String strLJFF = Cube.LJFF(strLJ);
                        if (strLJFF != null) {
                            CardPerfReportDetailHelper cardPerfReportDetailHelper = CardPerfReportDetailHelper.LIZ;
                            PoiChainDurationMonitor poiChainDurationMonitor = poiPerfFmpPlugin.d;
                            cardPerfReportDetailHelper.getClass();
                            CardPerfReportDetailHelper.LJ(strLJFF, poiChainDurationMonitor, c1906550zbW, c1906560zbX2);
                        }
                    } else if (strLIZLLL != null) {
                        CardPerfReportDetailHelper cardPerfReportDetailHelper2 = CardPerfReportDetailHelper.LIZ;
                        PoiChainDurationMonitor poiChainDurationMonitor2 = poiPerfFmpPlugin.d;
                        cardPerfReportDetailHelper2.getClass();
                        CardPerfReportDetailHelper.LJ(strLIZLLL, poiChainDurationMonitor2, c1906550zbW, c1906560zbX2);
                    }
                }
            }
        });
        HostServiceUtilsKt.LJIIZILJ().LIZLLL();
    }

    public final void LJJIIZI(DitoPage ditoPage) {
        Map<String, DitoNode> nodes;
        PoiChainDurationMonitor poiChainDurationMonitor;
        if (ditoPage != null && (nodes = ditoPage.getNodes()) != null) {
            Iterator<Map.Entry<String, DitoNode>> it = nodes.entrySet().iterator();
            while (it.hasNext()) {
                Map<String, Object> trackParams = it.next().getValue().getTrackParams();
                if (trackParams != null && trackParams.containsKey("perf_enable")) {
                    Iterator<T> it2 = trackParams.entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry entry = (Map.Entry) it2.next();
                        if (StringsKt__StringsJVMKt.startsWith$default((String) entry.getKey(), PerformerBox.TYPE, false, 2, null) && !Intrinsics.areEqual(entry.getKey(), "perf_enable") && (poiChainDurationMonitor = this.d) != null) {
                            C1906330zbA.LJIIJJI(poiChainDurationMonitor, (String) entry.getKey(), String.valueOf(entry.getValue()));
                        }
                    }
                }
            }
        }
    }

    @Override // com.bytedance.locallife.biz.plugin.AbsDitoFmpPlugin
    public final Map<String, String> LJJI(long j, long j2) {
        Map<String, String> globalTrackParamsStrMap;
        Map mutableMap;
        Map<String, String> globalTrackParamsStrMap2;
        String str;
        Iterator it = ((ArrayList) this.r).iterator();
        while (it.hasNext()) {
            C1906600zbb c1906600zbb = (C1906600zbb) it.next();
            C1906610zbc c1906610zbc = c1906600zbb.LIZIZ;
            if (c1906610zbc.LJ <= j2) {
                if (!this.q.containsKey(c1906600zbb.LIZ)) {
                    PoiCardFmpInfo poiCardFmpInfo = new PoiCardFmpInfo(Long.valueOf(LJJIIJZLJL(c1906610zbc.LJ - c1906610zbc.LIZLLL)));
                    poiCardFmpInfo.setSizeStableTs(Long.valueOf(LJJIIJZLJL(c1906610zbc.LJ)));
                    poiCardFmpInfo.setPositionStableTs(Long.valueOf(LJJIIJZLJL(c1906610zbc.LJ)));
                    poiCardFmpInfo.setPositionStableStatus(Boolean.valueOf(c1906610zbc.LIZJ));
                    poiCardFmpInfo.setSizeStableStatus(Boolean.valueOf(c1906610zbc.LIZIZ));
                    poiCardFmpInfo.setGap(Long.valueOf(j2 - c1906610zbc.LJ));
                    this.q.put(c1906600zbb.LIZ, poiCardFmpInfo);
                } else {
                    PoiCardFmpInfo poiCardFmpInfo2 = this.q.get(c1906600zbb.LIZ);
                    if (poiCardFmpInfo2 != null) {
                        if (!Intrinsics.areEqual(Boolean.valueOf(c1906610zbc.LIZIZ), poiCardFmpInfo2.getSizeStableStatus())) {
                            poiCardFmpInfo2.setSizeStableTs(Long.valueOf(LJJIIJZLJL(c1906610zbc.LJ)));
                            poiCardFmpInfo2.setSizeStableStatus(Boolean.valueOf(c1906610zbc.LIZIZ));
                        }
                        if (!Intrinsics.areEqual(Boolean.valueOf(c1906610zbc.LIZJ), poiCardFmpInfo2.getPositionStableStatus())) {
                            poiCardFmpInfo2.setPositionStableTs(Long.valueOf(LJJIIJZLJL(c1906610zbc.LJ)));
                            poiCardFmpInfo2.setPositionStableStatus(Boolean.valueOf(c1906610zbc.LIZJ));
                        }
                        poiCardFmpInfo2.setGap(Long.valueOf(j2 - c1906610zbc.LJ));
                    }
                }
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (DitoCommonSettings.LIZ().getDisableAppendParamsOfFmp()) {
            DitoPageInfo ditoPageInfoLIZ = C1912220zkf.LIZ(LJI());
            if (ditoPageInfoLIZ != null && (globalTrackParamsStrMap2 = ditoPageInfoLIZ.getGlobalTrackParamsStrMap()) != null && (str = globalTrackParamsStrMap2.get("fmp_ab_info")) != null) {
                mutableMap = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("fmp_ab_info", str));
                if (mutableMap == null) {
                }
            }
            mutableMap = new LinkedHashMap();
        } else {
            DitoPageInfo ditoPageInfoLIZ2 = C1912220zkf.LIZ(LJI());
            if (ditoPageInfoLIZ2 != null && (globalTrackParamsStrMap = ditoPageInfoLIZ2.getGlobalTrackParamsStrMap()) != null) {
                mutableMap = MapsKt__MapsKt.toMutableMap(globalTrackParamsStrMap);
                if (mutableMap == null) {
                }
            }
            mutableMap = new LinkedHashMap();
        }
        linkedHashMap.putAll(mutableMap);
        linkedHashMap.put("fmp_start_ts", String.valueOf(LJJIIJZLJL(j)));
        linkedHashMap.put("fmp_end_ts", String.valueOf(LJJIIJZLJL(j2)));
        String strLIZJ = C02A8.LIZJ(this.q);
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "toJson(cardPerfDetail)");
        linkedHashMap.put("card_time_detail", strLIZJ);
        Long l = this.w;
        if (l != null) {
            Intrinsics.checkNotNull(l);
            linkedHashMap.put("fast_wake_up_time", String.valueOf(l.longValue() - j2));
        } else {
            List<String> list = this.u;
            if (list != null) {
                Iterator it2 = ((ArrayList) list).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next = it2.next();
                    if (!((ArrayList) this.v).contains(next)) {
                        if (next != null) {
                            linkedHashMap.put("fast_wake_up_msg", next);
                            return linkedHashMap;
                        }
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public final void LJJIIJ(String nodeTag, String str, String str2) {
        C1906540zbV c1906540zbVLIZJ;
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        C1906550zbW c1906550zbW = this.s.LIZ().get(nodeTag);
        if (c1906550zbW == null) {
            c1906550zbW = new C1906550zbW(nodeTag, str2, new C1906540zbV(null, null, null, new ArrayList(), null, System.currentTimeMillis(), null, null, null, null, null, null, null), false, null);
            this.s.LIZ().put(nodeTag, c1906550zbW);
        }
        C1906540zbV c1906540zbVLIZJ2 = c1906550zbW.LIZJ();
        if ((c1906540zbVLIZJ2 == null || c1906540zbVLIZJ2.LIZ() == null) && (c1906540zbVLIZJ = c1906550zbW.LIZJ()) != null) {
            c1906540zbVLIZJ.LJFF(str);
        }
    }
}
