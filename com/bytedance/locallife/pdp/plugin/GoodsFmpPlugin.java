package com.bytedance.locallife.pdp.plugin;

import X.C1906330zbA;
import X.C1906380zbF;
import X.C1906490zbQ;
import X.C1909570zgO;
import X.C1912220zkf;
import Y.AObserverS253S0100000_23;
import Y.AObserverS267S0100000_37;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback;
import com.bytedance.ies.ugc.aweme.fmp.core.diff.DiffCalMode;
import com.bytedance.ies.ugc.aweme.fmp.core.diff.DiffResult;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.biz.fmp.PoiChainDurationMonitor;
import com.bytedance.locallife.biz.plugin.AbsDitoFmpPlugin;
import com.bytedance.locallife.dito.common.settings.DitoCommonSettings;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS12S0100200_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class GoodsFmpPlugin extends AbsDitoFmpPlugin {
    public final Function0<HashMap<String, String>> o;
    public final Function0<Unit> p;
    public boolean q;
    public final C1906490zbQ r;

    @Override // com.bytedance.locallife.biz.plugin.AbsDitoFmpPlugin
    public final FmpCallback LJJ() {
        return new FmpCallback() { // from class: X.0zbm
            @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
            public final boolean canStartCalculate() {
                return FmpCallback.DefaultImpls.canStartCalculate(this);
            }

            @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
            public final String getViewGroupName(View view) {
                return FmpCallback.DefaultImpls.getViewGroupName(this, view);
            }

            @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
            @Deprecated(level = DeprecationLevel.WARNING, message = "not recommend", replaceWith = @ReplaceWith(expression = "View#setTag(R.id.poi_dynamic_fmp_invalid_view_mark,true)", imports = {}))
            public final boolean isViewValid(View view) {
                return FmpCallback.DefaultImpls.isViewValid(this, view);
            }

            @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
            public final boolean needCalculateCardFmp(View view) {
                return FmpCallback.DefaultImpls.needCalculateCardFmp(this, view);
            }

            @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
            public final void onFmpResult(FmpCallback.Type type, long j, long j2, FmpCallback.Metrics metrics) {
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(metrics, "metrics");
                HostServiceUtilsKt.LJIIZILJ().LIZJ();
                HostServiceUtilsKt.LJJIII().LIZLLL("GCBLOCK_GOODSDETAIL_TAG");
                this.LIZ.LJI().g.LJJJJZI(1, "goods_detail_fmp_complete").setValue(new JSONObject());
                this.LIZ.p.invoke();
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

    public final void LJJIIJ() {
        HashMap<String, String> mapInvoke;
        PoiChainDurationMonitor poiChainDurationMonitor = this.d;
        if (poiChainDurationMonitor != null && (mapInvoke = this.o.invoke()) != null) {
            for (Map.Entry<String, String> entry : mapInvoke.entrySet()) {
                C1906330zbA.LJIIJJI(poiChainDurationMonitor, entry.getKey(), entry.getValue());
            }
        }
    }

    @Override // com.bytedance.locallife.biz.plugin.AbsDitoFmpPlugin, com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.locallife.dito.core.AbsDitoPlugin
    public final void LJII() {
        LJ().LJJ().observeForever(new AObserverS267S0100000_37(this, 109));
        super.LJII();
        LJ().LJJJJZI(1, "lynx_fmp_live_data").observeForever(new AObserverS267S0100000_37(this, 110));
        LJ().LJJIJIIJI().observeForever(new AObserverS267S0100000_37(this, 111));
        LJ().LJII().observeForever(new AObserverS267S0100000_37(this, 112));
        LJ().LJLJLJ().observeForever(new AObserverS267S0100000_37(this, 113));
        LJ().LJJJJZI(2, "dito_got_dito_rsp").observeForever(new AObserverS267S0100000_37(this, 114));
        LJ().LJLL().observeForever(new AObserverS267S0100000_37(this, 115));
        LJ().LJJJJZI(1, "refreshGoodsDetail").observeForever(new AObserverS253S0100000_23(this, 3));
        LJ().LJJJJZI(1, "gd_got_default_dito_page_info").observeForever(new AObserverS267S0100000_37(this, 116));
    }

    @Override // com.bytedance.locallife.biz.plugin.AbsDitoFmpPlugin, com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIIZ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        super.LJIIIZ(lifeData);
        HostServiceUtilsKt.LJIIZILJ().LIZJ();
    }

    @Override // com.bytedance.locallife.biz.plugin.AbsDitoFmpPlugin
    public final boolean LJIJI(FmpCallback fmpCallback) {
        if (!this.q && !super.LJIJI(fmpCallback)) {
            return false;
        }
        return true;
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

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIJ(C1906380zbF lifeData) throws JSONException {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        HashMap<String, String> mapInvoke = this.o.invoke();
        if (mapInvoke == null) {
            return;
        }
        LJJIIJ();
        MutableLiveData mutableLiveDataLJJJJZI = LJ().LJJJJZI(1, "dito_fmp_update_public_prop");
        JSONObject jSONObject = new JSONObject();
        String str = mapInvoke.get("poi_id");
        String str2 = "";
        if (str == null) {
            str = "";
        }
        JSONObject jSONObjectPut = jSONObject.put("poi_id", str);
        String str3 = mapInvoke.get("product_id");
        if (str3 == null) {
            str3 = "";
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("product_id", str3);
        String str4 = mapInvoke.get("enter_from");
        if (str4 == null) {
            str4 = "";
        }
        JSONObject jSONObjectPut3 = jSONObjectPut2.put("enter_from", str4);
        String str5 = mapInvoke.get("detail_enter_page");
        if (str5 == null) {
            str5 = "";
        }
        JSONObject jSONObjectPut4 = jSONObjectPut3.put("detail_enter_page", str5);
        String str6 = mapInvoke.get("detail_page_scene");
        if (str6 != null) {
            str2 = str6;
        }
        mutableLiveDataLJJJJZI.setValue(jSONObjectPut4.put("detail_page_scene", str2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GoodsFmpPlugin(Function0<? extends HashMap<String, String>> getMobData, Function0<Unit> onFmpComplete) {
        Intrinsics.checkNotNullParameter(getMobData, "getMobData");
        Intrinsics.checkNotNullParameter(onFmpComplete, "onFmpComplete");
        this.o = getMobData;
        this.p = onFmpComplete;
        this.r = new C1906490zbQ();
    }

    @Override // com.bytedance.locallife.biz.plugin.AbsDitoFmpPlugin
    public final Map<String, String> LJJI(long j, long j2) {
        Map<String, String> globalTrackParamsStrMap;
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        DitoPageInfo ditoPageInfoLIZ = C1912220zkf.LIZ(LJI());
        if (ditoPageInfoLIZ != null && (globalTrackParamsStrMap = ditoPageInfoLIZ.getGlobalTrackParamsStrMap()) != null && (str = globalTrackParamsStrMap.get("fmp_ab_info")) != null) {
            linkedHashMap.put("fmp_ab_info", str);
        }
        C1906490zbQ c1906490zbQ = this.r;
        c1906490zbQ.LIZIZ = true;
        if (!((ConcurrentHashMap) c1906490zbQ.LIZ).isEmpty()) {
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("waitDitoRspDuration", String.valueOf(RangesKt___RangesKt.coerceAtLeast(c1906490zbQ.LIZ("gotDitoResp") - j, 0L))), TuplesKt.to("clientRenderDuration", String.valueOf(RangesKt___RangesKt.coerceAtLeast(j2 - c1906490zbQ.LIZ("gotDitoResp"), 0L))), TuplesKt.to("updateBodyPostDuration", String.valueOf(RangesKt___RangesKt.coerceAtLeast(c1906490zbQ.LIZ("updateBodyData") - c1906490zbQ.LIZ("updateBodyContainer"), 0L))), TuplesKt.to("footerRenderWaitDuration", String.valueOf(RangesKt___RangesKt.coerceAtLeast(c1906490zbQ.LIZ("startLoadFooter") - c1906490zbQ.LIZ("gotDitoResp"), 0L))), TuplesKt.to("floatRenderWaitDuration", String.valueOf(RangesKt___RangesKt.coerceAtLeast(c1906490zbQ.LIZ("startLoadFloat") - c1906490zbQ.LIZ("gotDitoResp"), 0L))), TuplesKt.to("headerRenderWaitDuration", String.valueOf(RangesKt___RangesKt.coerceAtLeast(c1906490zbQ.LIZ("startLoadHeader") - c1906490zbQ.LIZ("gotDitoResp"), 0L))), TuplesKt.to("bodyRenderWaitDuration", String.valueOf(RangesKt___RangesKt.coerceAtLeast(c1906490zbQ.LIZ("startLoadBody") - c1906490zbQ.LIZ("gotDitoResp"), 0L))));
            ((ConcurrentHashMap) c1906490zbQ.LIZ).clear();
            new ALambdaS12S0100200_9(j2, j, mapMutableMapOf, 0);
            HostServiceUtilsKt.LJIIZILJ().LIZJ();
            if (mapMutableMapOf != null) {
                linkedHashMap.putAll(mapMutableMapOf);
            }
        }
        return linkedHashMap;
    }
}
