package com.ss.android.ugc.aweme.discover.lynx.delegate;

import X.AnonymousClass0107;
import X.C018N;
import X.C018O;
import X.C018P;
import X.C1181120gjT;
import X.C776990UTe;
import X.C777040UTj;
import X.C885570Yhs;
import X.C895310Yxa;
import Y.ACallableS413S0100000_26;
import Y.AObjectS164S0100000_26;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.discover.commodity.middle.ECSearchGuessDataRequestPresenter;
import com.ss.android.ugc.aweme.discover.commodity.middle.ECSearchIntermediateBottomRequestPresenter;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.ecommerce.api.middlepage.EcMiddlePageBffData;
import com.ss.android.ugc.aweme.search.ecommerce.api.middlepage.EcMiddlePageLegacyData;
import com.ss.android.ugc.aweme.search.ecommerce.api.middlepage.IEcMiddlePageBffCenter;
import com.ss.android.ugc.aweme.search.ecommerce.api.middlepage.IEcMiddlePageBffManager;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class CommoditySearchIntermediateBulletDelegate extends SearchIntermediateBulletDelegate {
    public final AObjectS164S0100000_26 C1;
    public final AObjectS164S0100000_26 H1;
    public final AObjectS164S0100000_26 L1;
    public final AObjectS164S0100000_26 P1;
    public final IEcMiddlePageBffManager y1;

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.SearchIntermediateBulletDelegate, com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBaseBulletDelegate, com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.SearchIntermediateBulletDelegate
    public final void LJZI() {
        if (Intrinsics.areEqual(AnonymousClass0107.LIZ, "INTERMEDIATE_PAGE")) {
            Task.callInBackground(new ACallableS413S0100000_26(SearchCommodityAggregateResponse.class, 17));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.SearchIntermediateBulletDelegate, com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final void onDestroy() {
        super.onDestroy();
        ECSearchGuessDataRequestPresenter.LIZ.removeObserver(this.C1);
        ECSearchGuessDataRequestPresenter.LIZJ();
        ECSearchIntermediateBottomRequestPresenter.LIZ.removeObserver(this.H1);
        ECSearchIntermediateBottomRequestPresenter.LIZIZ();
        IEcMiddlePageBffManager iEcMiddlePageBffManager = this.y1;
        if (iEcMiddlePageBffManager != null) {
            iEcMiddlePageBffManager.LIZ(this.L1);
        }
        IEcMiddlePageBffManager iEcMiddlePageBffManager2 = this.y1;
        if (iEcMiddlePageBffManager2 != null) {
            iEcMiddlePageBffManager2.LIZJ(this.P1);
        }
    }

    public final void LLFII(EcMiddlePageBffData ecMiddlePageBffData) {
        if (ecMiddlePageBffData == null) {
            return;
        }
        IKitViewService iKitViewService = this.q;
        if (iKitViewService != null) {
            JsonObject bffPerformance = ecMiddlePageBffData.getBffPerformance();
            if (bffPerformance != null) {
                bffPerformance.addProperty("postDataTime", Long.valueOf(System.currentTimeMillis()));
            }
            iKitViewService.updateData(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("bff_data", FormatExtensionKtKt.toJSONObject(ecMiddlePageBffData))));
        }
        IEcMiddlePageBffManager iEcMiddlePageBffManager = this.y1;
        if (iEcMiddlePageBffManager != null) {
            iEcMiddlePageBffManager.LIZ(this.L1);
        }
    }

    public final void LLIFFJFJJ(EcMiddlePageLegacyData ecMiddlePageLegacyData) {
        if (ecMiddlePageLegacyData == null) {
            return;
        }
        IKitViewService iKitViewService = this.q;
        if (iKitViewService != null) {
            JsonObject newerPerformance = ecMiddlePageLegacyData.getNewerPerformance();
            if (newerPerformance != null) {
                newerPerformance.addProperty("postDataTime", Long.valueOf(System.currentTimeMillis()));
            }
            iKitViewService.updateData(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("bff_legacy_data", FormatExtensionKtKt.toJSONObject(ecMiddlePageLegacyData))));
        }
        IEcMiddlePageBffManager iEcMiddlePageBffManager = this.y1;
        if (iEcMiddlePageBffManager != null) {
            iEcMiddlePageBffManager.LIZJ(this.P1);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.SearchIntermediateBulletDelegate
    public final void LJZ(IKitViewService iKitViewService) {
        IEcMiddlePageBffManager iEcMiddlePageBffManager;
        IEcMiddlePageBffManager iEcMiddlePageBffManager2;
        IEcMiddlePageBffCenter middlePageBffCenter;
        EcMiddlePageLegacyData newerResponseData;
        EcMiddlePageBffData bffResponseData;
        if (C018O.LIZ) {
            NextLiveData<C776990UTe> nextLiveData = ECSearchGuessDataRequestPresenter.LIZ;
            C776990UTe value = nextLiveData.getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update gs data: ");
            sb.append(value);
            sb.append(", hasLaunchRequested: ");
            sb.append(ECSearchGuessDataRequestPresenter.LIZLLL);
            C1181120gjT.LIZLLL("SearchLog", StringBuilderCache.release(sb));
            if (value == null && ECSearchGuessDataRequestPresenter.LIZLLL) {
                FragmentActivity fragmentActivity = this.h;
                if (fragmentActivity != null) {
                    nextLiveData.observe(fragmentActivity, this.C1);
                }
            } else {
                LLI(value);
            }
        }
        if (C018N.LIZ || C018P.LIZ) {
            NextLiveData<C777040UTj> nextLiveData2 = ECSearchIntermediateBottomRequestPresenter.LIZ;
            C777040UTj value2 = nextLiveData2.getValue();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("update data: ");
            sb2.append(value2);
            sb2.append(", hasLaunchCategoryWordsRequested: ");
            sb2.append(ECSearchIntermediateBottomRequestPresenter.LIZLLL);
            sb2.append("hasLaunchHotRankRequested: ");
            sb2.append(ECSearchIntermediateBottomRequestPresenter.LJ);
            C1181120gjT.LIZLLL("SearchLog", StringBuilderCache.release(sb2));
            if (value2 == null && (ECSearchIntermediateBottomRequestPresenter.LIZLLL || ECSearchIntermediateBottomRequestPresenter.LJ)) {
                FragmentActivity fragmentActivity2 = this.h;
                if (fragmentActivity2 != null) {
                    nextLiveData2.observe(fragmentActivity2, this.H1);
                }
            } else {
                LLFZ(value2);
            }
        }
        IEcMiddlePageBffManager iEcMiddlePageBffManager3 = this.y1;
        if (iEcMiddlePageBffManager3 != null && (bffResponseData = iEcMiddlePageBffManager3.getBffResponseData()) != null) {
            LLFII(bffResponseData);
        } else {
            FragmentActivity fragmentActivity3 = this.h;
            if (fragmentActivity3 != null && (iEcMiddlePageBffManager = this.y1) != null) {
                iEcMiddlePageBffManager.LIZIZ(fragmentActivity3, this.L1);
            }
        }
        IEcMiddlePageBffManager iEcMiddlePageBffManager4 = this.y1;
        if (iEcMiddlePageBffManager4 != null && (newerResponseData = iEcMiddlePageBffManager4.getNewerResponseData()) != null) {
            LLIFFJFJJ(newerResponseData);
        } else {
            FragmentActivity fragmentActivity4 = this.h;
            if (fragmentActivity4 != null && (iEcMiddlePageBffManager2 = this.y1) != null) {
                iEcMiddlePageBffManager2.LIZLLL(fragmentActivity4, this.P1);
            }
        }
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ != null && (middlePageBffCenter = ecommerceServiceLIZIZ.getMiddlePageBffCenter()) != null) {
            middlePageBffCenter.release();
        }
    }

    public final void LLFZ(C777040UTj c777040UTj) {
        String str;
        int i;
        String str2;
        IKitViewService iKitViewService = this.q;
        if (iKitViewService != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (c777040UTj == null || (str = c777040UTj.LIZIZ) == null) {
                str = "";
            }
            linkedHashMap.put("response", str);
            if (c777040UTj != null) {
                i = c777040UTj.LIZ;
            } else {
                i = 0;
            }
            linkedHashMap.put("code", Integer.valueOf(i));
            if (c777040UTj != null && c777040UTj.LIZ == 1) {
                str2 = "success";
            } else {
                str2 = "fail";
            }
            linkedHashMap.put("msg", str2);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("requestTime", String.valueOf(ECSearchIntermediateBottomRequestPresenter.LIZIZ));
            linkedHashMap2.put("responseTime", String.valueOf(ECSearchIntermediateBottomRequestPresenter.LIZJ));
            linkedHashMap2.put("postDataTime", String.valueOf(System.currentTimeMillis()));
            linkedHashMap.put("performance", linkedHashMap2);
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put("hasLaunchRequested", Boolean.valueOf(ECSearchGuessDataRequestPresenter.LIZLLL));
            linkedHashMap.put("transfer", linkedHashMap3);
            C1181120gjT.LIZLLL("SearchLog", "sendCommodityCategoryWordsAndHotRankToKit");
            if (c777040UTj == null) {
                if (ECSearchIntermediateBottomRequestPresenter.LIZLLL) {
                    iKitViewService.updateData(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ecCategoryData", linkedHashMap)));
                } else {
                    iKitViewService.updateData(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ecHotlistData", linkedHashMap)));
                }
            } else if (c777040UTj.LIZJ == ECSearchIntermediateBottomRequestPresenter.ResultType.CATEGORY_WORDS) {
                iKitViewService.updateData(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ecCategoryData", linkedHashMap)));
            } else {
                iKitViewService.updateData(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ecHotlistData", linkedHashMap)));
            }
        }
        ECSearchIntermediateBottomRequestPresenter.LIZ.removeObserver(this.H1);
        ECSearchIntermediateBottomRequestPresenter.LIZIZ();
    }

    public final void LLI(C776990UTe c776990UTe) {
        String str;
        int i;
        String str2;
        IKitViewService iKitViewService = this.q;
        if (iKitViewService != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (c776990UTe == null || (str = c776990UTe.LIZIZ) == null) {
                str = "";
            }
            linkedHashMap.put("response", str);
            if (c776990UTe != null) {
                i = c776990UTe.LIZ;
            } else {
                i = 0;
            }
            linkedHashMap.put("code", Integer.valueOf(i));
            if (c776990UTe != null && c776990UTe.LIZ == 1) {
                str2 = "success";
            } else {
                str2 = "fail";
            }
            linkedHashMap.put("msg", str2);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("requestTime", String.valueOf(ECSearchGuessDataRequestPresenter.LIZIZ));
            linkedHashMap2.put("responseTime", String.valueOf(ECSearchGuessDataRequestPresenter.LIZJ));
            linkedHashMap2.put("postDataTime", String.valueOf(System.currentTimeMillis()));
            linkedHashMap2.put("requestLog", AFLambdaS324S0000000_26.get$arr$(183));
            linkedHashMap.put("performance", linkedHashMap2);
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put("hasLaunchRequested", Boolean.valueOf(ECSearchGuessDataRequestPresenter.LIZLLL));
            linkedHashMap.put("transfer", linkedHashMap3);
            C1181120gjT.LIZLLL("SearchLog", "sendGuessDataToLynx");
            iKitViewService.updateData(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ecGuessData", linkedHashMap)));
        }
        ECSearchGuessDataRequestPresenter.LIZ.removeObserver(this.C1);
        ECSearchGuessDataRequestPresenter.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.SearchIntermediateBulletDelegate
    public final void LL(Map<String, String> customRnGlobalProps, Map<String, String> customWebUserAgent) {
        Intrinsics.checkNotNullParameter(customRnGlobalProps, "customRnGlobalProps");
        Intrinsics.checkNotNullParameter(customWebUserAgent, "customWebUserAgent");
        customRnGlobalProps.put("appTheme", "light");
        customWebUserAgent.put(" AppTheme/", "light");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommoditySearchIntermediateBulletDelegate(RecyclerView recyclerView, C885570Yhs c885570Yhs, BulletWrapperView itemView, CachalotContext cachalotContext) {
        IEcMiddlePageBffManager iEcMiddlePageBffManager;
        IEcMiddlePageBffCenter middlePageBffCenter;
        super(recyclerView, c885570Yhs, itemView, cachalotContext);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ != null && (middlePageBffCenter = ecommerceServiceLIZIZ.getMiddlePageBffCenter()) != null) {
            iEcMiddlePageBffManager = middlePageBffCenter.get();
        } else {
            iEcMiddlePageBffManager = null;
        }
        this.y1 = iEcMiddlePageBffManager;
        this.C1 = new AObjectS164S0100000_26(this, 23);
        this.H1 = new AObjectS164S0100000_26(this, 22);
        this.L1 = new AObjectS164S0100000_26(this, 21);
        this.P1 = new AObjectS164S0100000_26(this, 24);
    }
}
