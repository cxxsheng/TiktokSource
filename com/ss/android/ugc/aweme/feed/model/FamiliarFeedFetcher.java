package com.ss.android.ugc.aweme.feed.model;

import X.C1023860cdp;
import X.C1024130ceG;
import X.C1024430cek;
import X.C118W;
import X.C2247371Cqy;
import X.C3207016c;
import X.C986103ma;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.downgradeimpl.GoldInteractionDowngradeImpl;
import com.ss.android.ugc.aweme.familiar.performance.gson.FamiliarFeedCollectionTypeAdapterFactory;
import com.ss.android.ugc.aweme.feed.api.FamiliarFeedApi;
import com.ss.android.ugc.aweme.feed.api.IFamiliarFeedApi;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.exp.FTFeedOptExp;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FamiliarFeedFetcher {
    public static final Companion Companion = new Companion();
    public int lastPullType = -1;

    public static final class Companion {
    }

    public final FamiliarFeedList LIZ(FamiliarFeedModel model, C1023860cdp param, int i) {
        int i2;
        FamiliarFeedList familiarFeedListLIZLLL;
        List<FamiliarFeed> items;
        FamiliarFeedList familiarFeedList;
        List<FamiliarFeed> items2;
        List<FamiliarFeed> items3;
        List<FamiliarFeed> items4;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(param, "param");
        if (i == 1) {
            FamiliarFeedCollectionTypeAdapterFactory.a = true;
            if (!FTFeedOptExp.LIZ() && C3207016c.LIZ) {
                CrashlyticsWrapper.log("FamiliarFeedModel", "non video card fetch other api when refresh");
                RelationService relationService = RelationService.INSTANCE;
                relationService.familiarFeedInsertRecommendUserCardManager().LIZ();
                relationService.familiarFeedMateCardProvider().LIZIZ();
                relationService.familiarFeedMateListProvider().LIZIZ();
                relationService.recUserService().LIZJ();
                C118W.LIZIZ.LIZIZ();
                IMProxy.get().getFeedService().LJIIJ();
                C2247371Cqy.LIZ.LJIJJLI();
            }
        } else {
            FamiliarFeedCollectionTypeAdapterFactory.a = false;
        }
        if (i != 1) {
            C1024130ceG c1024130ceG = C1024130ceG.h;
            String str = c1024130ceG.g;
            c1024130ceG.g = null;
            if (!TextUtils.isEmpty(str) && str != null && (familiarFeedList = (FamiliarFeedList) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), str, FamiliarFeedList.class)) != null && (items2 = familiarFeedList.getItems()) != null) {
                int size = items2.size();
                int i3 = FamiliarFeedCollectionTypeAdapterFactory.c;
                if (size >= i3) {
                    familiarFeedList.setItems(items2.subList(i3, items2.size()));
                    model.getData();
                    C1024430cek lastViewData = familiarFeedList.getLastViewData();
                    if (lastViewData != null) {
                        if (lastViewData.LIZ() >= FamiliarFeedCollectionTypeAdapterFactory.c) {
                            lastViewData.LJII(lastViewData.LIZ() - FamiliarFeedCollectionTypeAdapterFactory.c);
                        } else {
                            familiarFeedList.setLastViewData(null);
                        }
                    }
                    IGoldInteraction iGoldInteractionLIZ = GoldInteractionDowngradeImpl.LIZ();
                    if (iGoldInteractionLIZ != null && iGoldInteractionLIZ.openSendGoldOptimize() && (items3 = familiarFeedList.getItems()) != null && (items4 = familiarFeedList.getItems()) != null && !items4.isEmpty()) {
                        ArrayList arrayList = new ArrayList();
                        int size2 = items3.size();
                        for (int i4 = 0; i4 < size2; i4++) {
                            arrayList.add(items3.get(i4).getAweme());
                        }
                        GoldInteractionDowngradeImpl.LIZ().updateCanGoldInteraction(arrayList);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getFamiliarFeedListByCache: ");
                    sb.append(familiarFeedList.size());
                    C986103ma.LIZ("FamiliarFeedFetcher", StringBuilderCache.release(sb));
                    return familiarFeedList;
                }
            }
        }
        if (FTFeedOptExp.LIZ()) {
            IFamiliarFeedApi iFamiliarFeedApi = FamiliarFeedApi.LIZ;
            int i5 = param.LIZ;
            if (this.lastPullType == 100 && i5 == 2) {
                i5 = 0;
            }
            this.lastPullType = i5;
            i2 = 0;
            familiarFeedListLIZLLL = FamiliarFeedApi.LJ(C1023860cdp.LIZ(param, i5, 0L, 0, null, 0, 0, null, 0, null, null, null, null, 1048574));
        } else {
            IFamiliarFeedApi iFamiliarFeedApi2 = FamiliarFeedApi.LIZ;
            int i6 = param.LIZ;
            if (this.lastPullType == 100 && i6 == 2) {
                i6 = 0;
            }
            this.lastPullType = i6;
            i2 = 0;
            familiarFeedListLIZLLL = FamiliarFeedApi.LIZLLL(C1023860cdp.LIZ(param, i6, 0L, 0, null, 0, 0, null, 0, null, null, null, null, 1048574));
        }
        if (i == 1 && FamiliarFeedCollectionTypeAdapterFactory.b) {
            familiarFeedListLIZLLL.getClass();
            familiarFeedListLIZLLL.setHasMore(1);
            C1024130ceG.h.g = familiarFeedListLIZLLL.f9800m;
            FamiliarFeedCollectionTypeAdapterFactory.b = false;
        }
        familiarFeedListLIZLLL.f9800m = null;
        FamiliarFeedCollectionTypeAdapterFactory.a = false;
        List<FamiliarFeed> items5 = familiarFeedListLIZLLL.getItems();
        if (items5 != null && (items = familiarFeedListLIZLLL.getItems()) != null && !items.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            int size3 = items5.size();
            while (i2 < size3) {
                arrayList2.add(items5.get(i2).getAweme());
                i2++;
            }
            GoldInteractionDowngradeImpl.LIZ().updateCanGoldInteraction(arrayList2);
        }
        return familiarFeedListLIZLLL;
    }
}
