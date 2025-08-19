package com.ss.android.ugc.aweme.feed.preload.refactor;

import X.C013C;
import X.C1023550cdK;
import X.InterfaceC1024300ceX;
import bolts.Task;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.exp.FamiliarCacheInitOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.preload.exp.FamiliarUnreadRecommendSettings;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedUnreadRecommendManager;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;

/* loaded from: classes17.dex */
public final class FamiliarFeedUnreadRecommendManager extends FamiliarFeedStashBaseManager {
    public static final FamiliarFeedUnreadRecommendManager f = new FamiliarFeedUnreadRecommendManager();

    @Override // X.InterfaceC1024260ceT
    public final String LIZJ() {
        return "familiar_preload_video_cache_unread";
    }

    @Override // X.InterfaceC1024260ceT
    public final String LIZLLL() {
        return "familiar_last_cached_unread_time_millis";
    }

    @Override // com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashBaseManager
    public final boolean LJJIIJ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashBaseManager
    public final boolean LJJIIJZLJL() {
        return true;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final String getName() {
        return "FamiliarFeedCacheUnreadManager";
    }

    @Override // X.InterfaceC1024260ceT
    public final FamiliarFeedStashType LJIIIZ() {
        return FamiliarFeedStashType.CACHE_UNREAD;
    }

    @Override // com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashBaseManager
    public final int LJIJ() {
        return FamiliarUnreadRecommendSettings.LIZ.getCacheUnreadCount();
    }

    @Override // X.InterfaceC1024260ceT
    public final void LIZ() {
        this.a = null;
        this.b = null;
        LJJIIZ("clear memory data");
    }

    @Override // X.InterfaceC1024260ceT
    public final long LJFF() {
        return TimeUnit.MINUTES.toMillis(FamiliarUnreadRecommendSettings.LIZ.getCacheAliveTime());
    }

    @Override // X.InterfaceC1024260ceT
    public final InterfaceC1024300ceX LJII() {
        Lazy<FamiliarDownloaderUnreadRecommend> lazy = FamiliarDownloaderUnreadRecommend.LIZLLL;
        return FamiliarDownloaderUnreadRecommend.LIZLLL.getValue();
    }

    @Override // X.InterfaceC1024260ceT
    public final FamiliarFeedSerializer LJIIIIZZ() {
        return FamiliarFeedSerializer.LJII.getValue();
    }

    @Override // X.InterfaceC1024260ceT
    public final boolean LJI() {
        if (!ComplianceServiceProvider.teenModeService().isTeenModeON() && ComplianceServiceProvider.businessService().isPersonalRecommendOn() && !FamiliarFeedStashBaseManager.LJIL()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashBaseManager
    public final int LJIJI() {
        int iIntValue;
        Integer size;
        FamiliarFeedList familiarFeedList = this.a;
        if (familiarFeedList != null && (size = familiarFeedList.size()) != null) {
            iIntValue = size.intValue();
        } else {
            iIntValue = 0;
        }
        return Math.min(iIntValue, 1);
    }

    @Override // com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashBaseManager
    public final void LJIJJ() {
        super.LJIJJ();
        Lazy lazy = FamiliarCacheInitOpt.LIZ;
        if (((Boolean) FamiliarCacheInitOpt.LIZ.getValue()).booleanValue()) {
            Task.call(new Callable() { // from class: X.0ceB
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    FamiliarFeedUnreadRecommendManager familiarFeedUnreadRecommendManager = FamiliarFeedUnreadRecommendManager.f;
                    if (familiarFeedUnreadRecommendManager.LJJ()) {
                        familiarFeedUnreadRecommendManager.LJJIJIL("init task");
                    }
                    return Unit.INSTANCE;
                }
            }, ThreadPoolHelper.getIOExecutor());
        } else {
            if (!LJJ()) {
                return;
            }
            LJJIJIL("init task");
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashBaseManager
    public final void LJIILLIIL(FamiliarFeedList familiarFeedList) {
        super.LJIILLIIL(familiarFeedList);
        familiarFeedList.LJLIIL(AFLambdaS353S0000000_1.get$arr$(271));
    }

    @Override // com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashBaseManager
    public final void LJIIJ(FamiliarFeedList familiarFeedList) {
        super.LJIIJ(familiarFeedList);
        if (ABManager.getInstance().getBooleanValue(true, "more_familiar_preload_init_update_invalid_time_opt", 31744, false)) {
            this.c.LIZIZ(this, FamiliarFeedStashBaseManager.e[0], 0L);
        }
        LJIIIIZZ().LL(AccountProxyService.userService().getCurUserId());
    }

    @Override // com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashBaseManager, X.InterfaceC1024260ceT
    public final FamiliarFeedList LJ(boolean z) {
        if (!LJI()) {
            if (z) {
                LJJII(2);
            }
            return null;
        }
        if (LJIJJLI()) {
            LJJIIZ("familiar unread recommend data expired");
            LJJIIZ("clear All data");
            LJIIL();
            if (z) {
                LJJII(1);
            }
            return null;
        }
        FamiliarFeedList familiarFeedListLJ = super.LJ(z);
        LJJIIZ("clear feed list file");
        LJIIIIZZ().LL(AccountProxyService.userService().getCurUserId());
        return familiarFeedListLJ;
    }

    public final void LJJIJL(FamiliarFeedList familiarFeedList) {
        List<? extends FamiliarFeed> mutableList;
        ArrayList arrayList;
        String aid;
        String aid2;
        if (!LJI()) {
            return;
        }
        LJJIIZ("set data");
        if (familiarFeedList != null) {
            FamiliarFeedList familiarFeedList2 = new FamiliarFeedList();
            List<FamiliarFeed> items = familiarFeedList.getItems();
            ArrayList arrayList2 = null;
            if (items != null) {
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) items);
            } else {
                mutableList = null;
            }
            familiarFeedList2.setItems(mutableList);
            FamiliarFeedUnreadRecommendManager familiarFeedUnreadRecommendManager = f;
            StringBuilder sb = new StringBuilder("before filter ids = ");
            List<FamiliarFeed> items2 = familiarFeedList2.getItems();
            if (items2 != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items2, 10));
                Iterator<T> it = items2.iterator();
                while (it.hasNext()) {
                    Aweme aweme = ((BaseFlowFeed) it.next()).getAweme();
                    if (aweme != null) {
                        aid2 = aweme.getAid();
                    } else {
                        aid2 = null;
                    }
                    arrayList.add(aid2);
                }
            } else {
                arrayList = null;
            }
            sb.append(arrayList);
            familiarFeedUnreadRecommendManager.LJJIIZ(sb.toString());
            C1023550cdK.LIZIZ(familiarFeedList2);
            List<FamiliarFeed> items3 = familiarFeedList2.getItems();
            if (items3 != null) {
                CollectionsKt__MutableCollectionsKt.removeAll((List) items3, (Function1) AFLambdaS381S0000000_23.get$arr$(210));
            }
            List<FamiliarFeed> items4 = familiarFeedList2.getItems();
            if (items4 != null) {
                CollectionsKt__MutableCollectionsKt.removeAll((List) items4, (Function1) AFLambdaS381S0000000_23.get$arr$(211));
            }
            FamiliarFeedUnreadRecommendManager familiarFeedUnreadRecommendManager2 = f;
            StringBuilder sb2 = new StringBuilder("after filter ids = ");
            List<FamiliarFeed> items5 = familiarFeedList2.getItems();
            if (items5 != null) {
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items5, 10));
                Iterator<T> it2 = items5.iterator();
                while (it2.hasNext()) {
                    Aweme aweme2 = ((BaseFlowFeed) it2.next()).getAweme();
                    if (aweme2 != null) {
                        aid = aweme2.getAid();
                    } else {
                        aid = null;
                    }
                    arrayList3.add(aid);
                }
                arrayList2 = arrayList3;
            }
            sb2.append(arrayList2);
            familiarFeedUnreadRecommendManager2.LJJIIZ(sb2.toString());
            if (C013C.LIZ) {
                f.LJJIJIIJIL(familiarFeedList2, 7777, -1);
            } else {
                f.LJJIJIIJIL(familiarFeedList2, 1, -1);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJIJLIJ(java.lang.String r6, boolean r7) {
        /*
            r5 = this;
            r4 = 0
            if (r7 == 0) goto L9
            java.lang.String r0 = "not use by navi"
            r5.LJJIIZ(r0)
            return r4
        L9:
            boolean r0 = r5.LJI()
            if (r0 != 0) goto L15
            java.lang.String r0 = "not use unread recommend because valid type"
            r5.LJJIIZ(r0)
            return r4
        L15:
            boolean r0 = r5.LJIJJLI()
            if (r0 == 0) goto L21
            java.lang.String r0 = "not use preload by data expired"
            r5.LJJIIZ(r0)
            return r4
        L21:
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 == 0) goto L9f
            com.ss.android.ugc.aweme.feed.model.FamiliarFeedModelUtils r0 = com.ss.android.ugc.aweme.feed.model.FamiliarFeedModelUtils.INSTANCE
            r0.getClass()
            java.lang.String r0 = com.ss.android.ugc.aweme.feed.model.FamiliarFeedModelUtils.LIZJ(r4)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L9f
            X.1CsQ r0 = X.C1025110cfq.LJFF()
            r1 = 0
            if (r0 == 0) goto L86
            com.ss.android.ugc.aweme.familiar.dot.FTDHelper r0 = (com.ss.android.ugc.aweme.familiar.dot.FTDHelper) r0
            boolean r0 = r0.LJI()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L47:
            boolean r0 = X.C0G0D.LIZLLL(r0)
            r3 = 1
            if (r0 != 0) goto L84
            X.0cfh r0 = r5.LJIIZILJ()
            if (r0 == 0) goto L62
            com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData<X.0cfQ> r0 = r0.f
            if (r0 == 0) goto L62
            java.lang.Object r0 = r0.getValue()
            X.0cfQ r0 = (X.C1024850cfQ) r0
            if (r0 == 0) goto L62
            java.lang.String r1 = r0.LIZIZ
        L62:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r1)
            if (r0 != 0) goto L84
            r2 = 0
        L69:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "has avatar point = "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r5.LJJIIZ(r0)
            if (r2 == 0) goto L88
            java.lang.String r0 = "not use unread recommend because have avatar showing"
            r5.LJJIIZ(r0)
            return r4
        L84:
            r2 = 1
            goto L69
        L86:
            r0 = r1
            goto L47
        L88:
            java.lang.String r0 = "shouldUseCacheUnread"
            r5.LJJIJIL(r0)
            boolean r0 = r5.LJJI(r4)
            if (r0 != 0) goto L99
            java.lang.String r0 = "not use unread recommend because empty stash list"
            r5.LJJIIZ(r0)
            return r4
        L99:
            java.lang.String r0 = "result = true"
            r5.LJJIIZ(r0)
            return r3
        L9f:
            java.lang.String r0 = "not use unread recommend because force insert"
            r5.LJJIIZ(r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedUnreadRecommendManager.LJJIJLIJ(java.lang.String, boolean):boolean");
    }
}
