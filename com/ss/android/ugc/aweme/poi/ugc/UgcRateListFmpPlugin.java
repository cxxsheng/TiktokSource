package com.ss.android.ugc.aweme.poi.ugc;

import X.C1909560zgN;
import X.C510890Ju0;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.ies.ugc.aweme.dito.view.DitoDefaultLoadMore;
import com.bytedance.ies.ugc.aweme.dito.view.DitoDefaultStatusView;
import com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback;
import com.bytedance.ies.ugc.aweme.fmp.core.diff.DiffResult;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.dito.plugin.AbsDitoFmpPlugin;
import com.ss.android.ugc.aweme.mob.PoiChainDurationMonitor;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.ugc.UgcRateListFmpPlugin;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class UgcRateListFmpPlugin extends AbsDitoFmpPlugin {
    public boolean o;
    public boolean p;

    @Override // com.ss.android.ugc.aweme.dito.plugin.AbsDitoFmpPlugin
    public final FmpCallback LJIIZILJ() {
        return new FmpCallback() { // from class: X.0zbk
            @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
            public final boolean canStartCalculate() {
                return FmpCallback.DefaultImpls.canStartCalculate(this);
            }

            @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
            public final String getViewGroupName(View view) {
                return FmpCallback.DefaultImpls.getViewGroupName(this, view);
            }

            @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
            public final boolean needCalculateCardFmp(View view) {
                return FmpCallback.DefaultImpls.needCalculateCardFmp(this, view);
            }

            @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
            public final boolean isViewValid(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                if (!(view instanceof DitoDefaultLoadMore) && !(view instanceof DitoDefaultStatusView)) {
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
            public final void onFmpResult(FmpCallback.Type type, long j, long j2, FmpCallback.Metrics metrics) {
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(metrics, "metrics");
                FmpCallback.DefaultImpls.onFmpResult(this, type, j, j2, metrics);
                C1916800zs3.LIZIZ();
            }

            @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
            public final void onCardStateChange(View view, boolean z, boolean z2, long j, long j2) {
                FmpCallback.DefaultImpls.onCardStateChange(this, view, z, z2, j, j2);
            }

            @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
            public final void onCalculateLayoutChange(long j, long j2, int i, int i2, int i3, int i4, float f, float f2, boolean z) {
                PoiBundle poiBundle;
                String str;
                PoiBundle poiBundle2;
                String str2;
                FmpCallback.DefaultImpls.onCalculateLayoutChange(this, j, j2, i, i2, i3, i4, f, f2, z);
                this.LIZ.LIZ().LJJJJZ(1, "onCalculateLayoutChange").setValue(new JSONObject().put("heightLength", i2));
                UgcRateListFmpPlugin ugcRateListFmpPlugin = this.LIZ;
                PoiChainDurationMonitor poiChainDurationMonitor = ugcRateListFmpPlugin.d;
                if (poiChainDurationMonitor != null && !ugcRateListFmpPlugin.o && ugcRateListFmpPlugin.p && !z) {
                    C1906320zb9.LJIILIIL(poiChainDurationMonitor, "interface_update", ProfileManager.VERSION);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    Object obj = this.LIZ.LJ().z.get("poi_bundle");
                    if (obj instanceof PoiBundle) {
                        poiBundle = (PoiBundle) obj;
                    } else {
                        poiBundle = null;
                    }
                    String str3 = "";
                    if (poiBundle == null || (str = poiBundle.poiId) == null) {
                        str = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("poi_id", str);
                    Object obj2 = this.LIZ.LJ().z.get("poi_bundle");
                    if ((obj2 instanceof PoiBundle) && (poiBundle2 = (PoiBundle) obj2) != null && (str2 = poiBundle2.from) != null) {
                        str3 = str2;
                    }
                    eventMapBuilderNewBuilder.appendParam("poi_enter_page", str3);
                    eventMapBuilderNewBuilder.appendParam("update_status", ProfileManager.VERSION);
                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                    Intrinsics.checkNotNull(mapBuilder);
                    C1002310c54.LIZJ("poi_detail_ng_new_fmp_complete", mapBuilder);
                    this.LIZ.o = true;
                }
            }

            @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
            public final void onCalculateLayoutChange(long j, long j2, byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4, float f, float f2, boolean z, DiffResult diffResult) {
                FmpCallback.DefaultImpls.onCalculateLayoutChange(this, j, j2, bArr, bArr2, i, i2, i3, i4, f, f2, z, diffResult);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.dito.plugin.AbsDitoFmpPlugin, com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin
    public final void LJFF() {
        super.LJFF();
        LIZ().LJJJJZ(1, "lynx_fmp_live_data").observeForever(new C510890Ju0(new ALambdaS921S0100000_37(this, 430)));
        LIZ().LJJJJZ(1, "initialRequest").observeForever(new C510890Ju0(new ALambdaS921S0100000_37(this, 431)));
        LIZ().LJJI().observeForever(new C510890Ju0(new ALambdaS921S0100000_37(this, 432)));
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
}
