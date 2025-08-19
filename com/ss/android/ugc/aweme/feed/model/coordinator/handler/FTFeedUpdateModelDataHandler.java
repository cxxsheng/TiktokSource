package com.ss.android.ugc.aweme.feed.model.coordinator.handler;

import X.C1020750cYo;
import X.C1023340ccz;
import X.C1024040ce7;
import X.C1024120ceF;
import X.C1024130ceG;
import X.C1024440cel;
import X.C1024940cfZ;
import X.C2002107m4;
import X.C2254131D4m;
import X.C226200nJ;
import X.C3257018a;
import X.C786302vS;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import X.InterfaceC1020390cYE;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.downgradeimpl.GoldInteractionDowngradeImpl;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.exp.FamiliarUnreadCacheAutoLoadMoreSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import com.ss.android.ugc.aweme.feed.model.FamiliarFeedFilterMobber;
import com.ss.android.ugc.aweme.feed.model.FamiliarFeedModel;
import com.ss.android.ugc.aweme.feed.model.FamiliarFeedModelUtils;
import com.ss.android.ugc.aweme.feed.preload.refactor.FTTolerateManager;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedPreloadManager;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedUnreadRecommendManager;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes17.dex */
public final class FTFeedUpdateModelDataHandler implements InterfaceC1020310cY6<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> {
    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    private final boolean isDataEmpty(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9) {
        FamiliarFeedList familiarFeedList = interfaceC1020340cY9.request().LIZ;
        if (familiarFeedList == null || !familiarFeedList.isEmpty()) {
            return false;
        }
        return true;
    }

    private final boolean isDataValid(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9) {
        FamiliarFeedList familiarFeedList = interfaceC1020340cY9.request().LIZ;
        boolean z = false;
        if (familiarFeedList != null && familiarFeedList.isEmpty()) {
            z = true;
        }
        return !z;
    }

    private final void handleDataLastViewServer(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9) {
        if (!C786302vS.LIZ()) {
            C1023340ccz.LJ(this, "last view server");
            if (interfaceC1020340cY9.LIZIZ().getListQueryType() == 1) {
                FamiliarFeedModel.Companion.getClass();
                FamiliarFeedModel.RECOMMEND_REASON_MAP.clear();
                FamiliarFeedModel.AWEME_IMPR_ID_MAP.clear();
                interfaceC1020340cY9.LIZIZ().LJLIIL(0);
            }
            C1024440cel.LIZLLL(interfaceC1020340cY9.request().LIZ);
        }
    }

    private final void composeData(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9) {
        if (isDataValid(interfaceC1020340cY9)) {
            if (interfaceC1020340cY9.LIZIZ().LJJJJL() == 2 && composePreload(interfaceC1020340cY9)) {
                C1023340ccz.LJ(this, "composePreload finish");
                return;
            }
            if (interfaceC1020340cY9.LIZIZ().LJJJJL() == 3 && composeUnreadRecommend(interfaceC1020340cY9)) {
                C1023340ccz.LJ(this, "composeUnreadRecommend finish");
                return;
            }
            composeNormal(interfaceC1020340cY9);
            afterCompose(interfaceC1020340cY9);
            C1023340ccz.LJ(this, "composeNormal finish");
        }
    }

    private final void composeNormal(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9) {
        C1023340ccz.LJ(this, "handle normal");
        int listQueryType = interfaceC1020340cY9.LIZIZ().getListQueryType();
        List<FamiliarFeed> items = null;
        if (listQueryType != 1) {
            if (listQueryType == 4) {
                FamiliarFeedList familiarFeedList = interfaceC1020340cY9.request().LIZ;
                FamiliarFeedList familiarFeedList2 = interfaceC1020340cY9.request().LIZ;
                if (familiarFeedList2 != null) {
                    items = familiarFeedList2.getItems();
                }
                C1023340ccz.LIZ(interfaceC1020340cY9, familiarFeedList, items);
                return;
            }
            return;
        }
        if (!FamiliarUnreadCacheAutoLoadMoreSettings.LIZ() && C1023340ccz.LIZLLL(interfaceC1020340cY9)) {
            interfaceC1020340cY9.LIZIZ().LJLIL();
        }
        FamiliarFeedList familiarFeedList3 = interfaceC1020340cY9.request().LIZ;
        FamiliarFeedList familiarFeedList4 = interfaceC1020340cY9.request().LIZ;
        if (familiarFeedList4 != null) {
            items = familiarFeedList4.getItems();
        }
        C1023340ccz.LIZIZ(interfaceC1020340cY9, familiarFeedList3, items);
    }

    private final boolean composePreload(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9) {
        boolean z;
        List<FamiliarFeed> items;
        C1023340ccz.LJ(this, "handle preload");
        if (interfaceC1020340cY9.LIZIZ().LJJLIIIJ() && interfaceC1020340cY9.LIZIZ().LJJJJZI() == 1 && interfaceC1020340cY9.LIZIZ().LJJLIIIJILLIZJL()) {
            z = true;
        } else {
            z = false;
        }
        if (!FamiliarFeedPreloadManager.f.LJJI(true) && !z) {
            interfaceC1020340cY9.LIZIZ().LJJLJ(false);
            return false;
        }
        interfaceC1020340cY9.LIZIZ().LJJLJ(true);
        C1023340ccz.LIZLLL(interfaceC1020340cY9);
        FamiliarFeedList familiarFeedList = interfaceC1020340cY9.request().LIZ;
        FamiliarFeedList familiarFeedList2 = interfaceC1020340cY9.request().LIZ;
        if (familiarFeedList2 != null) {
            items = familiarFeedList2.getItems();
        } else {
            items = null;
        }
        C1023340ccz.LIZJ(interfaceC1020340cY9, familiarFeedList, items);
        return true;
    }

    private final boolean composeUnreadRecommend(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9) {
        boolean z;
        List<FamiliarFeed> items;
        C1023340ccz.LJ(this, "handle preload");
        if (interfaceC1020340cY9.LIZIZ().LJJLIIIJ() && interfaceC1020340cY9.LIZIZ().LJJJJZI() == 1 && interfaceC1020340cY9.LIZIZ().LJJLIIIJILLIZJL()) {
            z = true;
        } else {
            z = false;
        }
        if (!FamiliarFeedUnreadRecommendManager.f.LJJI(true) && !z) {
            interfaceC1020340cY9.LIZIZ().LJJLJ(false);
            return false;
        }
        interfaceC1020340cY9.LIZIZ().LJJLJ(true);
        if (!FamiliarUnreadCacheAutoLoadMoreSettings.LIZ()) {
            C1023340ccz.LIZLLL(interfaceC1020340cY9);
        }
        FamiliarFeedList familiarFeedList = interfaceC1020340cY9.request().LIZ;
        FamiliarFeedList familiarFeedList2 = interfaceC1020340cY9.request().LIZ;
        if (familiarFeedList2 != null) {
            items = familiarFeedList2.getItems();
        } else {
            items = null;
        }
        C1023340ccz.LIZJ(interfaceC1020340cY9, familiarFeedList, items);
        return true;
    }

    private final void dataPrepare(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9) {
        List<FamiliarFeed> items;
        C1023340ccz.LJ(this, "prepare handle data");
        FamiliarFeedList familiarFeedList = interfaceC1020340cY9.request().LIZ;
        if (familiarFeedList != null && (items = familiarFeedList.getItems()) != null) {
            for (FamiliarFeed familiarFeed : items) {
                Aweme aweme = familiarFeed.getAweme();
                if (aweme != null) {
                    aweme.appendMobParam("familiar_source", String.valueOf(familiarFeed.getSource()));
                }
            }
            FamiliarFeedModelUtils familiarFeedModelUtils = FamiliarFeedModelUtils.INSTANCE;
            FamiliarFeedList familiarFeedList2 = interfaceC1020340cY9.request().LIZ;
            familiarFeedModelUtils.getClass();
            FamiliarFeedModelUtils.LJIILLIIL(familiarFeedList2, items);
            FamiliarFeedFilterMobber.INSTANCE.getClass();
            FamiliarFeedFilterMobber.LIZIZ(items);
        }
    }

    private final void afterCompose(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9) {
        String aid;
        String aid2;
        Aweme awemeAl1;
        String aid3;
        String aid4;
        FragmentActivity fragmentActivity;
        List<FamiliarFeed> items;
        BaseFlowFeed baseFlowFeed;
        Aweme aweme;
        List<FamiliarFeed> items2;
        BaseFlowFeed baseFlowFeed2;
        Aweme aweme2;
        C1023340ccz.LJ(this, "after compose");
        List<FamiliarFeed> items3 = interfaceC1020340cY9.LIZIZ().getData().getItems();
        if (items3 != null) {
            int i = 0;
            for (Object obj : items3) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Aweme aweme3 = ((BaseFlowFeed) obj).getAweme();
                if (aweme3 != null) {
                    aweme3.awemePosition = i;
                }
                i = i2;
            }
        }
        FamiliarFeedModelUtils familiarFeedModelUtils = FamiliarFeedModelUtils.INSTANCE;
        FamiliarFeedList data = interfaceC1020340cY9.LIZIZ().getData();
        Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
        familiarFeedModelUtils.getClass();
        FamiliarFeedModelUtils.LJIILJJIL(data);
        if (interfaceC1020340cY9.LIZIZ().getListQueryType() == 1) {
            FamiliarFeedList familiarFeedList = interfaceC1020340cY9.request().LIZ;
            if (familiarFeedList != null && (items2 = familiarFeedList.getItems()) != null && (baseFlowFeed2 = (BaseFlowFeed) CollectionsKt___CollectionsKt.firstOrNull((List) items2)) != null && (aweme2 = baseFlowFeed2.getAweme()) != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            FamiliarFeedList data2 = interfaceC1020340cY9.LIZIZ().getData();
            if (data2 != null && (items = data2.getItems()) != null && (baseFlowFeed = (BaseFlowFeed) CollectionsKt___CollectionsKt.firstOrNull((List) items)) != null && (aweme = baseFlowFeed.getAweme()) != null) {
                aid2 = aweme.getAid();
            } else {
                aid2 = null;
            }
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            if ((validTopActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) validTopActivity) != null) {
                awemeAl1 = C2002107m4.al1(fragmentActivity);
            } else {
                awemeAl1 = null;
            }
            if (IMExtensionsKt.isNonNullOrEmpty(aid2) && Intrinsics.areEqual(aid2, aid)) {
                if (awemeAl1 != null) {
                    aid4 = awemeAl1.getAid();
                } else {
                    aid4 = null;
                }
                if (Intrinsics.areEqual(aid2, aid4)) {
                    C1024940cfZ.LIZJ = aid2;
                    return;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("not save aid: curPlayAid: ");
            if (awemeAl1 != null) {
                aid3 = awemeAl1.getAid();
            } else {
                aid3 = null;
            }
            sb.append(aid3);
            sb.append(", curFirAid: ");
            sb.append(aid2);
            sb.append(", lastFirstAid: ");
            sb.append(aid);
            StringBuilderCache.release(sb);
            C1024940cfZ.LIZJ = null;
        }
    }

    private final void handleEmptyData(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9) {
        FamiliarFeedList data;
        C1023340ccz.LJ(this, "data empty");
        GoldInteractionDowngradeImpl.LIZ().handleFamiliarFeedNoVideo();
        if (interfaceC1020340cY9.LIZIZ().getListQueryType() == 1) {
            if (!FTTolerateManager.LIZJ(interfaceC1020340cY9.request().LIZ)) {
                C1024130ceG c1024130ceG = C1024130ceG.h;
                c1024130ceG.LJIIL();
                c1024130ceG.LJJIJL(AccountProxyService.userService().getCurUserId());
                if (C226200nJ.LIZ) {
                    C1024120ceF c1024120ceF = C1024120ceF.h;
                    c1024120ceF.LJIIL();
                    c1024120ceF.LJJIJL(AccountProxyService.userService().getCurUserId());
                }
            }
            Set<String> set = C1024040ce7.LIZ;
            if (C1024040ce7.LIZ(interfaceC1020340cY9.LIZIZ().getData()) == 2) {
                flushDataConfig(interfaceC1020340cY9.LIZIZ().getData(), interfaceC1020340cY9.request().LIZ);
            } else if (canAutoPull(interfaceC1020340cY9.LIZIZ(), interfaceC1020340cY9.request().LIZ)) {
                interfaceC1020340cY9.LIZIZ().LJJLL(interfaceC1020340cY9.request().LIZ);
            }
        } else if (interfaceC1020340cY9.LIZIZ().getListQueryType() == 4) {
            flushDataConfig(interfaceC1020340cY9.LIZIZ().getData(), interfaceC1020340cY9.request().LIZ);
        }
        if (!canAutoPull(interfaceC1020340cY9.LIZIZ(), interfaceC1020340cY9.request().LIZ) && (data = interfaceC1020340cY9.LIZIZ().getData()) != null) {
            data.setHasMore(0);
        }
        if (interfaceC1020340cY9.LIZIZ().getData() == null) {
            interfaceC1020340cY9.LIZIZ().LJJLL(interfaceC1020340cY9.request().LIZ);
        }
    }

    private final boolean canAutoPull(BaseFamiliarModel<InterfaceC1020390cYE> baseFamiliarModel, FamiliarFeedList familiarFeedList) {
        FamiliarFeedModel familiarFeedModel;
        if ((baseFamiliarModel instanceof FamiliarFeedModel) && (familiarFeedModel = (FamiliarFeedModel) baseFamiliarModel) != null && familiarFeedModel.LJJJJ() < C3257018a.LIZ) {
            FamiliarFeedModelUtils.INSTANCE.getClass();
            if (FamiliarFeedModelUtils.LIZLLL(familiarFeedModel, familiarFeedList)) {
                return true;
            }
            return false;
        }
        return false;
    }

    private final void flushDataConfig(FamiliarFeedList familiarFeedList, FamiliarFeedList familiarFeedList2) {
        if (familiarFeedList != null && familiarFeedList2 != null) {
            familiarFeedList.setCursor(familiarFeedList2.getCursor());
            familiarFeedList.setLevel(familiarFeedList2.getLevel());
            familiarFeedList.LJLJJI(familiarFeedList2.LJJZZIII());
            familiarFeedList.setHasMore(familiarFeedList2.getHasMore());
        }
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        List<FamiliarFeed> items;
        boolean z;
        C1023340ccz.LJFF(this, "handle update model data");
        BaseFamiliarModel<InterfaceC1020390cYE> baseFamiliarModelLIZIZ = interfaceC1020340cY9.LIZIZ();
        FamiliarFeedList familiarFeedList = interfaceC1020340cY9.request().LIZ;
        if (familiarFeedList != null) {
            items = familiarFeedList.getItems();
        } else {
            items = null;
        }
        int i = 0;
        if (items != null && !items.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        baseFamiliarModelLIZIZ.LJJZZIII(z);
        boolean zIsDataEmpty = isDataEmpty(interfaceC1020340cY9);
        C2254131D4m.LIZ.getClass();
        if (zIsDataEmpty) {
            i = 1;
        } else {
            C2254131D4m.LJIIIIZZ = true;
        }
        C2254131D4m.LJIIJ = i;
        if (zIsDataEmpty) {
            handleEmptyData(interfaceC1020340cY9);
        } else {
            dataPrepare(interfaceC1020340cY9);
            handleDataLastViewServer(interfaceC1020340cY9);
            composeData(interfaceC1020340cY9);
        }
        Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }
}
