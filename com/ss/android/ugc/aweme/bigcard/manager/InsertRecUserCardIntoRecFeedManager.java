package com.ss.android.ugc.aweme.bigcard.manager;

import X.C1212670hYM;
import X.C192185100m;
import X.C192315105m;
import X.C19381510lO;
import X.C2247371Cqy;
import X.C556160Lkp;
import X.InterfaceC1021040cZH;
import X.InterfaceC1854150yF0;
import Y.AObjectS175S0100000_38;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.bigcard.manager.InsertRecUserCardIntoRecFeedManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.recuser.core.item.bean.RecUserUser;
import com.ss.android.ugc.aweme.recuser.core.model.RecUserRepository;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class InsertRecUserCardIntoRecFeedManager extends AbsFeedInsertRecUserCardManager implements InterfaceC1021040cZH {
    public static final InsertRecUserCardIntoRecFeedManager LJFF;
    public static final String LJI;
    public static final String LJII;
    public static int LJIIIIZZ;
    public static int LJIIIZ;
    public static final Lazy LJIIJ;
    public static final Lazy LJIIJJI;
    public static volatile RecUserRepository LJIIL;

    @Override // com.ss.android.ugc.aweme.bigcard.manager.AbsFeedInsertRecUserCardManager
    public final String LJIIIIZZ() {
        return LJII;
    }

    @Override // X.InterfaceC1021040cZH
    public final void onClear() {
        LJIIIIZZ = 0;
        LJIIIZ = 1;
    }

    @Override // X.InterfaceC1021040cZH
    public final void LJ() {
        InterfaceC1854150yF0 feedService;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InsertRecUserCardIntoRecFeedManager.fetchRecommendUser(");
        sb.append(false);
        sb.append(')');
        C192315105m.LIZLLL(StringBuilderCache.release(sb));
        IIMService iIMService = IMProxy.get();
        if (iIMService != null && (feedService = iIMService.getFeedService()) != null) {
            feedService.LJIIJ();
            C2247371Cqy.LIZ.LJIJJLI();
        }
        C192315105m.LIZLLL("InsertRecUserCardIntoRecFeedManager.fetchRecommendUser: 命中迁移实验，不请求推人接口");
    }

    static {
        InsertRecUserCardIntoRecFeedManager insertRecUserCardIntoRecFeedManager = new InsertRecUserCardIntoRecFeedManager();
        LJFF = insertRecUserCardIntoRecFeedManager;
        LJI = RelationService.INSTANCE.getRelationListPerformanceMonitor().getUniqueKey();
        LJII = "homepage_hot";
        LJIIIZ = 1;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        LJIIJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS336S0000000_38.get$arr$(56));
        LJIIJJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS336S0000000_38.get$arr$(55));
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJJIII(new AObjectS175S0100000_38(insertRecUserCardIntoRecFeedManager, 7));
        iUserService.LJJJIL(new AObjectS175S0100000_38(insertRecUserCardIntoRecFeedManager, 8));
        iUserService.LIZJ(new AObjectS175S0100000_38(insertRecUserCardIntoRecFeedManager, 9));
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.10dz
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "InsertRecUserCardIntoRecFeedManager";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (i != 2 && i != 3) {
                    return;
                }
                InsertRecUserCardIntoRecFeedManager insertRecUserCardIntoRecFeedManager2 = InsertRecUserCardIntoRecFeedManager.LJFF;
                ((ArrayList) insertRecUserCardIntoRecFeedManager2.LIZ).clear();
                ((LinkedHashMap) C192185100m.LIZ).clear();
                insertRecUserCardIntoRecFeedManager2.LIZJ = 0;
                if (InsertRecUserCardIntoRecFeedManager.LJIIL != null) {
                    RecUserRepository recUserRepository = new RecUserRepository((C104P) InsertRecUserCardIntoRecFeedManager.LJIIJJI.getValue(), (RelationItemViewMobParams) InsertRecUserCardIntoRecFeedManager.LJIIJ.getValue());
                    recUserRepository.LJIIIIZZ = new C102W() { // from class: X.10e1
                        @Override // X.C102W
                        public final void LIZIZ(Throwable throwable, boolean z2) {
                            Intrinsics.checkNotNullParameter(throwable, "throwable");
                        }

                        @Override // X.C102W
                        public final void LIZ(boolean z2, List list, boolean z3) {
                            Intrinsics.checkNotNullParameter(list, "list");
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : list) {
                                if (obj instanceof RecUserUser) {
                                    arrayList.add(obj);
                                }
                            }
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                Object next = it.next();
                                C19337910eM c19337910eM = C19337910eM.LIZ;
                                if (C19337910eM.LJFF(((User) next).getUid())) {
                                    arrayList2.add(next);
                                }
                            }
                            InsertRecUserCardIntoRecFeedManager insertRecUserCardIntoRecFeedManager3 = InsertRecUserCardIntoRecFeedManager.LJFF;
                            ((ArrayList) insertRecUserCardIntoRecFeedManager3.LIZ).addAll(arrayList2);
                            insertRecUserCardIntoRecFeedManager3.LJIIJJI(!z2);
                        }
                    };
                    InsertRecUserCardIntoRecFeedManager.LJIIL = recUserRepository;
                }
                C19328910cu.LIZ = false;
                InsertRecUserCardIntoRecFeedManager.LJIIIIZZ = 0;
                InsertRecUserCardIntoRecFeedManager.LJIIIZ = 1;
            }
        });
    }

    @Override // X.InterfaceC1021040cZH
    public final void LJI(List<Aweme> list) {
        Aweme aweme = C192185100m.LIZIZ;
        if (aweme == null) {
            C1212670hYM.LIZIZ("consumeCacheAweme: cacheAweme is null");
        }
        C192185100m.LIZIZ = null;
        if (aweme == null) {
            C1212670hYM.LIZIZ("insertGreetCard: aweme is null");
            return;
        }
        if (list.isEmpty()) {
            C1212670hYM.LIZIZ("insertRecUserCard: awemeList is empty!");
            return;
        }
        int iMin = Math.min(C19381510lO.LIZIZ(), list.size());
        if (iMin < 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("insertRecUserCard: insertIndex=");
            sb.append(iMin);
            sb.append(" < 0");
            C1212670hYM.LIZIZ(StringBuilderCache.release(sb));
            return;
        }
        list.add(iMin, aweme);
        C192315105m.LIZLLL("insertRecUserCard: insert success");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x020f  */
    @Override // X.InterfaceC1021040cZH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJFF(int r10, java.util.List r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 1069
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bigcard.manager.InsertRecUserCardIntoRecFeedManager.LJFF(int, java.util.List, boolean):java.lang.String");
    }
}
