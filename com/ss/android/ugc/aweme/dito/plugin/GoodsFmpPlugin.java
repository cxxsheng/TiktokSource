package com.ss.android.ugc.aweme.dito.plugin;

import X.C1906320zb9;
import X.C1906430zbK;
import X.C1909560zgN;
import X.C508920Jqp;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ugc.aweme.dito.config.AwemeDitoSettings;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback;
import com.bytedance.ies.ugc.aweme.fmp.core.diff.DiffCalMode;
import com.bytedance.ies.ugc.aweme.fmp.core.diff.DiffResult;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.mob.PoiChainDurationMonitor;
import com.ss.android.ugc.aweme.trade.goods.FmpProgressTimingCollector;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class GoodsFmpPlugin extends AbsDitoFmpPlugin {
    public final Function0<HashMap<String, String>> o;
    public final Function0<Unit> p;
    public boolean q;
    public final FmpProgressTimingCollector r;

    @Override // com.ss.android.ugc.aweme.dito.plugin.AbsDitoFmpPlugin
    public final FmpCallback LJIIZILJ() {
        return new FmpCallback() { // from class: X.0cWY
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
                TraceEvent.endSection("GD-FMP");
                C1916850zs8.LIZIZ("GCBLOCK_GOODSDETAIL_TAG");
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

    @Override // com.ss.android.ugc.aweme.dito.plugin.AbsDitoFmpPlugin
    public final DiffCalMode LJIILLIIL() {
        if (AwemeDitoSettings.LIZ().getDisableFmpViewDiff()) {
            return DiffCalMode.CLOSE;
        }
        return DiffCalMode.CAL_FMP_HAPPEN;
    }

    public final void LJIJJLI() {
        HashMap<String, String> mapInvoke;
        PoiChainDurationMonitor poiChainDurationMonitor = this.d;
        if (poiChainDurationMonitor != null && (mapInvoke = this.o.invoke()) != null) {
            for (Map.Entry<String, String> entry : mapInvoke.entrySet()) {
                C1906320zb9.LJIILIIL(poiChainDurationMonitor, entry.getKey(), entry.getValue());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.dito.plugin.AbsDitoFmpPlugin, com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin
    public final void LJFF() {
        LIZ().LJJ().observeForever(new C508920Jqp(new ALambdaS921S0100000_37(this, 353)));
        super.LJFF();
        LIZ().LJJJJZ(1, "lynx_fmp_live_data").observeForever(new C508920Jqp(new ALambdaS921S0100000_37(this, 354)));
        LIZ().LJJIJIIJI().observeForever(new C508920Jqp(new ALambdaS921S0100000_37(this, 355)));
        LIZ().LJII().observeForever(new C508920Jqp(new ALambdaS921S0100000_37(this, 356)));
        LIZ().LJLJL().observeForever(new C508920Jqp(new ALambdaS921S0100000_37(this, 357)));
        LIZ().LJJJJZ(2, "dito_got_dito_rsp").observeForever(new C508920Jqp(new ALambdaS921S0100000_37(this, 358)));
        LIZ().LJLJLLL().observeForever(new C508920Jqp(new ALambdaS921S0100000_37(this, 359)));
        LIZ().LJJJJZ(1, "refreshGoodsDetail").observeForever(new C508920Jqp(new ALambdaS907S0100000_23(this, 361)));
        LIZ().LJJJJZ(1, "gd_got_default_dito_page_info").observeForever(new C508920Jqp(new ALambdaS921S0100000_37(this, 360)));
    }

    @Override // com.ss.android.ugc.aweme.dito.plugin.AbsDitoFmpPlugin, com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJI(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        super.LJI(lifeData);
        TraceEvent.beginSection("GD-FMP");
    }

    @Override // com.ss.android.ugc.aweme.dito.plugin.AbsDitoFmpPlugin
    public final boolean LJIILL(FmpCallback fmpCallback) {
        if (!this.q && !super.LJIILL(fmpCallback)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.dito.plugin.AbsDitoFmpPlugin
    public final boolean LJIJJ(C1909560zgN componentLifeData) {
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

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILIIL(C1906430zbK lifeData) throws JSONException {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        HashMap<String, String> mapInvoke = this.o.invoke();
        if (mapInvoke == null) {
            return;
        }
        LJIJJLI();
        MutableLiveData mutableLiveDataLJJJJZ = LIZ().LJJJJZ(1, "dito_fmp_update_public_prop");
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
        mutableLiveDataLJJJJZ.setValue(jSONObjectPut4.put("detail_page_scene", str2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GoodsFmpPlugin(Function0<? extends HashMap<String, String>> getMobData, Function0<Unit> onFmpComplete) {
        Intrinsics.checkNotNullParameter(getMobData, "getMobData");
        Intrinsics.checkNotNullParameter(onFmpComplete, "onFmpComplete");
        this.o = getMobData;
        this.p = onFmpComplete;
        this.r = new FmpProgressTimingCollector();
    }

    @Override // com.ss.android.ugc.aweme.dito.plugin.AbsDitoFmpPlugin
    public final Map<String, String> LJIJ(long j, long j2) {
        Map<String, String> globalTrackParamsStrMap;
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        DitoPageInfo ditoPageInfoLIZIZ = DitoExtUtilsKt.LIZIZ(LJ());
        if (ditoPageInfoLIZIZ != null && (globalTrackParamsStrMap = ditoPageInfoLIZIZ.getGlobalTrackParamsStrMap()) != null && (str = globalTrackParamsStrMap.get("fmp_ab_info")) != null) {
            linkedHashMap.put("fmp_ab_info", str);
        }
        Map<String, String> mapLIZ = this.r.LIZ(j, j2);
        if (mapLIZ != null) {
            linkedHashMap.putAll(mapLIZ);
        }
        return linkedHashMap;
    }
}
