package com.ss.android.ugc.aweme.xsearch.commoditygrid;

import X.AbstractC2288921Ebn;
import X.C0YAO;
import X.C0YD0;
import X.C1181120gjT;
import X.C2288971Ebs;
import X.C2290351Ee6;
import X.C2290451EeG;
import X.C2290571EeS;
import X.C2290801Eep;
import X.C2291071EfG;
import X.C617840O5b;
import X.C962760b3H;
import X.InterfaceC2290381Ee9;
import X.InterfaceC2290421EeD;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.list.AppearEventCourier;
import com.ss.android.ugc.aweme.settings.SearchCommodityRewriteRecyclerviewConfig;
import com.ss.android.ugc.aweme.xsearch.commoditygrid.ILynxCommodityGrid;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class CommodityGrid extends MUIList implements ILynxCommodityGrid {
    public static final C2290351Ee6 Companion = new Object() { // from class: X.1Ee6
    };
    public CommodityGridManager commodityGridManager;
    public CommodityGridPlayManager commodityGridPlayManager;
    public RecyclerView rv;

    @LynxProp(name = "horizontalstyle")
    public void horizontalStyleFromLynx(ReadableMap readableMap) {
    }

    public final CommodityGridManager getCommodityGridManager() {
        return this.commodityGridManager;
    }

    public final CommodityGridPlayManager getCommodityGridPlayManager() {
        return this.commodityGridPlayManager;
    }

    private final CommodityGridManager createListManager() {
        C1181120gjT.LIZLLL("Xsearch-list-horizontal", "createListManager())");
        CommodityGridManager commodityGridManager = this.commodityGridManager;
        if (commodityGridManager != null) {
            return commodityGridManager;
        }
        return new CommodityGridManager(this);
    }

    @LynxUIMethod
    public void becomeactive() {
        CommodityGridManager commodityGridManager = this.commodityGridManager;
        commodityGridManager.getClass();
        C1181120gjT.LIZLLL("SearchListManager", "becomeactive()");
        commodityGridManager.LIZ().LIZIZ(true);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public JSONObject getPlatformCustomInfo() {
        C1181120gjT.LIZLLL("Xsearch-list-horizontal", "getPlatformCustomInfo()");
        this.commodityGridManager.getClass();
        C1181120gjT.LIZLLL("SearchListManager", "customInfo()");
        return C2291071EfG.LIZIZ("search-list-horizontal", null);
    }

    @LynxUIMethod
    public void resignactive() {
        CommodityGridManager commodityGridManager = this.commodityGridManager;
        commodityGridManager.getClass();
        C1181120gjT.LIZLLL("SearchListManager", "resignactive()");
        commodityGridManager.LIZ().LIZIZ(false);
    }

    @Override // com.lynx.tasm.behavior.ui.list.UIList, com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        C1181120gjT.LIZLLL("Xsearch-list-horizontal", "destroy()");
        super.destroy();
        CommodityGridManager commodityGridManager = this.commodityGridManager;
        commodityGridManager.getClass();
        C1181120gjT.LIZLLL("SearchListManager", "destroy()");
        for (Disposable disposable : commodityGridManager.LIZIZ()) {
            if (!disposable.isDisposed()) {
                disposable.dispose();
            }
        }
        commodityGridManager.LIZIZ().clear();
        commodityGridManager.LIZ().LIZ();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View] */
    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void initialize() {
        super.initialize();
        getView().addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.1Ee3
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.getCommodityGridManager().LIZ().LJ(true);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.getCommodityGridManager().LIZ().LJ(false);
            }
        });
        ILynxCommodityGrid.M1.getClass();
        setEventChangeListener(new C617840O5b(this, ILynxCommodityGrid.Companion.LIZIZ.getValue()));
        CommodityGridManager commodityGridManager = this.commodityGridManager;
        Intrinsics.checkNotNullParameter(commodityGridManager, "commodityGridManager");
        new CommodityGridPlayManager(commodityGridManager.LIZ(), commodityGridManager.a);
        new CommodityGridStyleManager(commodityGridManager.LIZ(), commodityGridManager.a);
        new C2290451EeG(commodityGridManager.LIZ(), commodityGridManager.a);
        new C2290801Eep(commodityGridManager.LIZ(), commodityGridManager.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.View] */
    @Override // com.ss.android.ugc.aweme.xsearch.base.list.SearchBaseList, com.lynx.tasm.behavior.ui.list.UIList, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onPropsUpdated() {
        this.mNeedUpdateLayoutManager = false;
        super.onPropsUpdated();
        CommodityGridData commodityGridDataLIZ = this.commodityGridManager.LIZ();
        JavaOnlyArray fullSpans = getAdapter().getFullSpans();
        commodityGridDataLIZ.LJIJI = fullSpans;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFullSpansChangeListener(");
        sb.append(fullSpans);
        sb.append(')');
        C1181120gjT.LIZ("SearchListData", StringBuilderCache.release(sb));
        InterfaceC2290381Ee9 interfaceC2290381Ee9 = commodityGridDataLIZ.LJIJJ;
        if (interfaceC2290381Ee9 != null) {
            interfaceC2290381Ee9.LIZLLL(fullSpans);
        }
        commodityGridDataLIZ.LJJII = false;
        CommodityGridData commodityGridDataLIZ2 = this.commodityGridManager.LIZ();
        getAdapter().getNewArch();
        commodityGridDataLIZ2.getClass();
        TimonTransmit.android_view_View_post(getView(), new Runnable() { // from class: X.0hhd
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                ((RecyclerView) this.a.getView()).scrollToPosition(0);
            }
        });
        LynxContext lynxContext = getLynxContext();
        Intrinsics.checkNotNullExpressionValue(lynxContext, "getLynxContext(...)");
        if (!C2288971Ebs.LIZ(lynxContext)) {
            SettingsManager settingsManager = SettingsManager.getInstance();
            SearchCommodityRewriteRecyclerviewConfig searchCommodityRewriteRecyclerviewConfig = C962760b3H.LIZ;
            SearchCommodityRewriteRecyclerviewConfig searchCommodityRewriteRecyclerviewConfig2 = (SearchCommodityRewriteRecyclerviewConfig) settingsManager.getValueSafely("search_commodity_card_rewrite_recyclerview_settings", SearchCommodityRewriteRecyclerviewConfig.class, searchCommodityRewriteRecyclerviewConfig);
            if (searchCommodityRewriteRecyclerviewConfig2 != null) {
                searchCommodityRewriteRecyclerviewConfig = searchCommodityRewriteRecyclerviewConfig2;
            }
            if (searchCommodityRewriteRecyclerviewConfig.getEnableAddNotifyProtection() && getPlatformInfo().getBoolean("diffable")) {
                if (getPlatformInfo().getBoolean("diffable")) {
                    RecyclerView recyclerView = this.rv;
                    if (recyclerView != null && recyclerView.isComputingLayout()) {
                        TimonTransmit.android_view_View_post(getView(), new Runnable() { // from class: X.1Ee2
                            public CallbackRunnable _d_p;

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.lang.Runnable
                            public final void run() {
                                RecyclerView.Adapter adapter = ((RecyclerView) this.a.getView()).getAdapter();
                                if ((adapter instanceof C2290571EeS) && adapter != null) {
                                    adapter.notifyDataSetChanged();
                                }
                            }
                        });
                        return;
                    }
                    RecyclerView.Adapter adapter = ((RecyclerView) getView()).getAdapter();
                    if (!(adapter instanceof C2290571EeS) || adapter == null) {
                        return;
                    }
                    adapter.notifyDataSetChanged();
                    return;
                }
                return;
            }
            if (!getPlatformInfo().getBoolean("diffable")) {
                return;
            }
            RecyclerView.Adapter adapter2 = ((RecyclerView) getView()).getAdapter();
            if (!(adapter2 instanceof C2290571EeS) || adapter2 == null) {
                return;
            }
            adapter2.notifyDataSetChanged();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void afterPropsUpdated(StylesDiffMap stylesDiffMap) {
        super.afterPropsUpdated(stylesDiffMap);
    }

    public final void setCommodityGridPlayManager(CommodityGridPlayManager commodityGridPlayManager) {
        this.commodityGridPlayManager = commodityGridPlayManager;
    }

    @Override // X.InterfaceC873960YAd
    public void tryBindSessionIdFromParent(LynxContext lynxContext) {
        C0YAO.LIZ(this, lynxContext);
    }

    @Override // com.lynx.tasm.behavior.ui.list.UIList, com.lynx.tasm.behavior.ui.LynxUI
    public /* bridge */ /* synthetic */ View createView(Context context) {
        return createView(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommodityGrid(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.commodityGridManager = createListManager();
    }

    @LynxProp(name = "anchormargin")
    public void anchorMarginFromLynx(String str) throws NumberFormatException {
        int i;
        CommodityGridManager commodityGridManager = this.commodityGridManager;
        commodityGridManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("anchorMarginFromLynx(");
        sb.append(str);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListManager", StringBuilderCache.release(sb));
        CommodityGridData commodityGridDataLIZ = commodityGridManager.LIZ();
        if (str != null) {
            i = Integer.parseInt(str);
        } else {
            i = 0;
        }
        commodityGridDataLIZ.LIZJ(i);
    }

    @LynxProp(name = "anchortype")
    public void anchorTypeFromLynx(String str) {
        CommodityGridManager commodityGridManager = this.commodityGridManager;
        commodityGridManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("anchorTypeFromLynx(");
        sb.append(str);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListManager", StringBuilderCache.release(sb));
        CommodityGridData commodityGridDataLIZ = commodityGridManager.LIZ();
        if (str == null) {
            str = "left";
        }
        commodityGridDataLIZ.LIZLLL(str);
    }

    @LynxProp(name = "bounce")
    public void bounceFromLynx(boolean z) {
        CommodityGridManager commodityGridManager = this.commodityGridManager;
        commodityGridManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bounceFromLynx(");
        sb.append(z);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListManager", StringBuilderCache.release(sb));
        commodityGridManager.LIZ().LJFF(z);
    }

    @LynxUIMethod
    public void scrolltoindex(ReadableMap readableMap) {
        CommodityGridManager commodityGridManager = this.commodityGridManager;
        commodityGridManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scrolltoindex(");
        sb.append(readableMap);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListManager", StringBuilderCache.release(sb));
        if (readableMap instanceof JavaOnlyMap) {
            commodityGridManager.LIZJ((JavaOnlyMap) readableMap, ILynxCommodityGrid.ScrollAnchorInfo.class, new ALambdaS933S0100000_49(commodityGridManager, 287));
        } else {
            commodityGridManager.LIZ().LJI(null);
        }
    }

    public void setEventChangeListener(C617840O5b c617840O5b) {
        CommodityGridManager commodityGridManager = this.commodityGridManager;
        commodityGridManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEventChangeListener(");
        sb.append(c617840O5b);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListManager", StringBuilderCache.release(sb));
        commodityGridManager.LIZ().LJIILLIIL = c617840O5b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC873960YAd
    @LynxProp(name = "sessionid")
    public void setSessionId(String str) throws NumberFormatException {
        AbstractC2288921Ebn abstractC2288921Ebn;
        C0YD0 c0yd0;
        Map<Integer, Integer> map;
        if (str != null && str.length() != 0) {
            RecyclerView.Adapter adapter = ((RecyclerView) getView()).getAdapter();
            if ((adapter instanceof C2290571EeS) && (abstractC2288921Ebn = (AbstractC2288921Ebn) adapter) != null && (c0yd0 = abstractC2288921Ebn.a.LIZ) != null && (map = c0yd0.LJIIIZ) != null) {
                ((LinkedHashMap) map).clear();
            }
            this.commodityGridManager.setSessionId(str);
        }
    }

    @LynxProp(name = "activearea")
    public void activeAreaFromLynx(ReadableMap readableMap) {
        CommodityGridManager commodityGridManager = this.commodityGridManager;
        commodityGridManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("activeAreaFromLynx(");
        sb.append(readableMap);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListManager", StringBuilderCache.release(sb));
        if (!(readableMap instanceof JavaOnlyMap)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("activeAreaFromLynx Not JavaOnlyMap! \n");
            sb2.append(readableMap);
            C1181120gjT.LIZJ("SearchListManager", StringBuilderCache.release(sb2), null);
            return;
        }
        commodityGridManager.LIZJ((JavaOnlyMap) readableMap, ILynxCommodityGrid.ActiveArea.class, new ALambdaS933S0100000_49(commodityGridManager, 286));
    }

    @LynxProp(name = "playConfig")
    public void commodityAutoPlayConfigFromLynx(ReadableMap readableMap) {
        CommodityGridManager commodityGridManager = this.commodityGridManager;
        commodityGridManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playConfig(");
        sb.append(readableMap);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListManager", StringBuilderCache.release(sb));
        if (!(readableMap instanceof JavaOnlyMap)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("playConfigFromLynx Not JavaOnlyMap! \n");
            sb2.append(readableMap);
            C1181120gjT.LIZJ("SearchListManager", StringBuilderCache.release(sb2), null);
            return;
        }
        CommodityGridData commodityGridDataLIZ = commodityGridManager.LIZ();
        ILynxCommodityGrid.PlayConfig playConfig = (ILynxCommodityGrid.PlayConfig) commodityGridManager.LIZLLL((JavaOnlyMap) readableMap, ILynxCommodityGrid.PlayConfig.class);
        commodityGridDataLIZ.LJI = playConfig;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onActiveAreaChangeListener(");
        sb3.append(playConfig);
        sb3.append(')');
        C1181120gjT.LIZ("SearchListData", StringBuilderCache.release(sb3));
    }

    @LynxProp(name = "commoditycolumns")
    public void commodityColumnsFromLynx(int i) {
        CommodityGridManager commodityGridManager = this.commodityGridManager;
        commodityGridManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("commodityColumnsFromLynx(");
        sb.append(i);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListManager", StringBuilderCache.release(sb));
        CommodityGridData commodityGridDataLIZ = commodityGridManager.LIZ();
        commodityGridDataLIZ.getClass();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onCommodityColumnsListener(");
        sb2.append(i);
        sb2.append(')');
        C1181120gjT.LIZ("SearchListData", StringBuilderCache.release(sb2));
        InterfaceC2290421EeD interfaceC2290421EeD = commodityGridDataLIZ.LJIIIZ;
        if (interfaceC2290421EeD != null) {
            interfaceC2290421EeD.LJ(i);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.list.UIList, com.lynx.tasm.behavior.ui.LynxUI
    public RecyclerView createView(Context context) {
        RecyclerView recyclerViewCreateView = super.createView(context);
        recyclerViewCreateView.clearOnScrollListeners();
        this.commodityGridManager = createListManager();
        AppearEventCourier appearEventCourier = new AppearEventCourier(getLynxContext().getEventEmitter(), recyclerViewCreateView);
        setAppearEventCourier(appearEventCourier);
        C2290571EeS c2290571EeS = new C2290571EeS(this, appearEventCourier, this.commodityGridManager.LIZ());
        setAdapter(c2290571EeS);
        recyclerViewCreateView.setAdapter(c2290571EeS);
        this.rv = recyclerViewCreateView;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createView(");
        sb.append(context);
        sb.append("): ");
        sb.append(recyclerViewCreateView);
        C1181120gjT.LIZLLL("Xsearch-list-horizontal", StringBuilderCache.release(sb));
        Intrinsics.checkNotNull(recyclerViewCreateView);
        return recyclerViewCreateView;
    }
}
