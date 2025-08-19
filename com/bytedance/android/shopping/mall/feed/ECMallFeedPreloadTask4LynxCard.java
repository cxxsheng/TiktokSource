package com.bytedance.android.shopping.mall.feed;

import X.C0NBR;
import X.C371201Pn;
import X.C583750MoE;
import X.C588900MwX;
import X.C589120Mwt;
import X.C589700Mxp;
import android.content.Context;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.card.api.ECKitViewCacheParams;
import com.bytedance.android.ec.hybrid.card.cache.view.CreateKitViewCacheParams;
import com.bytedance.android.ec.hybrid.card.cache.view.IKitViewCreator;
import com.bytedance.android.ec.hybrid.card.service.KitViewCacheService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListItemDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListSectionDTO;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.monitor.ECHybridMonitorUtil;
import com.bytedance.android.shopping.api.mall.model.HomePageBffDTO;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.android.shopping.mall.homepage.tools.MallBehaviorUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class ECMallFeedPreloadTask4LynxCard implements Runnable {
    public static final Lazy<HashMap<String, String>> e = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(238));
    public CallbackRunnable _d_p;
    public final Context a;
    public final String b;
    public final Lazy c;
    public final Lazy d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v53, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.util.Iterator] */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        String str;
        C589120Mwt c589120Mwt;
        Integer numLIZ;
        int iIntValue;
        int iIntValue2;
        IHybridHostABService hostAB;
        ?? value;
        String str2 = e.getValue().get(this.b);
        String str3 = str2;
        int i = 0;
        if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
            z = false;
        } else {
            z = true;
        }
        String str4 = null;
        if (!(!z)) {
            str2 = null;
        }
        String str5 = str2;
        if (str5 == null) {
            return;
        }
        C371201Pn c371201Pn = new C371201Pn(null, null);
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue(str5, c371201Pn)) != 0) {
            c371201Pn = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append(str5);
        sb.append(", Value: ");
        sb.append(c371201Pn);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        C371201Pn c371201Pn2 = c371201Pn;
        List<C589120Mwt> listLIZ = c371201Pn2.LIZ();
        if (listLIZ != null && !listLIZ.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String str6 = "gca";
            ?? it = "c.b.a.sh.ma.f.ecm9";
            if (Intrinsics.areEqual(this.b, "xtab_homepage")) {
                str = null;
            } else {
                str = this.b;
            }
            String strLIZ = C583750MoE.LIZ(this.a, str);
            try {
                if (strLIZ.length() > 0) {
                    try {
                        HomePageDTO homePageDTO = (HomePageDTO) new Gson().fromJson(strLIZ, HomePageDTO.class);
                        it = it;
                        str6 = str6;
                        if (homePageDTO != null) {
                            HomePageBffDTO bff = homePageDTO.getBff();
                            it = it;
                            str6 = str6;
                            if (bff != null) {
                                ECHybridListDTO feed = bff.getFeed();
                                it = it;
                                str6 = str6;
                                if (feed != null) {
                                    List<ECHybridListSectionDTO> sections = feed.getSections();
                                    it = it;
                                    str6 = str6;
                                    if (sections != null) {
                                        ?? it2 = sections.iterator();
                                        while (true) {
                                            boolean zHasNext = it2.hasNext();
                                            it = it;
                                            str6 = it2;
                                            if (zHasNext) {
                                                ArrayList<ECHybridListItemDTO> items = ((ECHybridListSectionDTO) it2.next()).getItems();
                                                if (items != null) {
                                                    it = items.iterator();
                                                    while (it.hasNext()) {
                                                        ECHybridListItemDTO eCHybridListItemDTO = (ECHybridListItemDTO) it.next();
                                                        Integer itemType = eCHybridListItemDTO.getItemType();
                                                        String itemData = eCHybridListItemDTO.getItemData();
                                                        if (itemType != null && itemData != null) {
                                                            C589700Mxp.LIZ(linkedHashMap, Integer.valueOf(itemType.intValue()), itemData);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.sh.ma.f.ecm9", "gca", "org/json/JSONException", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e2);
                        it = it;
                        str6 = str6;
                    }
                    break;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, it, str6, "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            List<C589120Mwt> listLIZ2 = c371201Pn2.LIZ();
            if (listLIZ2 != null) {
                Iterator it3 = listLIZ2.iterator();
                while (it3.hasNext() && (numLIZ = (c589120Mwt = (C589120Mwt) it3.next()).LIZ()) != null) {
                    int iIntValue3 = numLIZ.intValue();
                    String strLIZJ = c589120Mwt.LIZJ();
                    if (strLIZJ != null) {
                        Integer numLIZIZ = c589120Mwt.LIZIZ();
                        if (numLIZIZ != null) {
                            iIntValue = numLIZIZ.intValue();
                        } else {
                            iIntValue = 1;
                        }
                        int i2 = 0;
                        while (i2 < iIntValue) {
                            Integer numLIZ2 = c589120Mwt.LIZ();
                            if (numLIZ2 != null) {
                                iIntValue2 = numLIZ2.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            List list = (List) linkedHashMap.get(Integer.valueOf(iIntValue3));
                            String str7 = str4;
                            if (list != null) {
                                String strRemove = str4;
                                if (!list.isEmpty()) {
                                    strRemove = list.remove(i);
                                }
                                str7 = strRemove;
                            }
                            IKitViewCreator iKitViewCreator = (IKitViewCreator) this.c.getValue();
                            Context context = this.a;
                            Lazy lazy2 = MallBehaviorUtil.LIZ;
                            String str8 = strLIZJ;
                            ECKitViewCacheParams eCKitViewCacheParamsCreateView = iKitViewCreator.createView(new CreateKitViewCacheParams(context, str8, str7, MallBehaviorUtil.LIZ(new C588900MwX(this.b, strLIZJ)), false, null, iIntValue2, false, this.b, null, 688, null));
                            if (eCKitViewCacheParamsCreateView != null) {
                                ((KitViewCacheService) this.d.getValue()).saveKitView(this.a, this.b, eCKitViewCacheParamsCreateView.getLoadSchema(), eCKitViewCacheParamsCreateView);
                            }
                            i2++;
                            strLIZJ = str8;
                            i = 0;
                            str4 = null;
                        }
                    } else {
                        return;
                    }
                }
                return;
            }
            return;
        }
        ECHybridMonitorUtil eCHybridMonitorUtil = ECHybridMonitorUtil.INSTANCE;
        String str9 = this.b;
        eCHybridMonitorUtil.getClass();
        ECHybridMonitorUtil.LIZIZ(0, 1, "create", "", str9);
    }

    public ECMallFeedPreloadTask4LynxCard(Context context, String pageName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.a = context;
        this.b = pageName;
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(ReportExperiment.MASK_REPORT));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(239));
    }
}
