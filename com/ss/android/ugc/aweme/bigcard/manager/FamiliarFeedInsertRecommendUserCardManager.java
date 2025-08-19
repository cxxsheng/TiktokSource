package com.ss.android.ugc.aweme.bigcard.manager;

import X.AnonymousClass0183;
import X.C012J;
import X.C192315105m;
import X.C19336810eB;
import X.C19337810eL;
import X.C19337910eM;
import X.C19362310iI;
import X.C556160Lkp;
import X.InterfaceC1682460tm5;
import X.InterfaceC19351910gc;
import Y.AObjectS175S0100000_38;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.recuser.core.model.RecUserRepository;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

/* loaded from: classes33.dex */
public final class FamiliarFeedInsertRecommendUserCardManager extends AbsFeedInsertRecUserCardManager implements InterfaceC1682460tm5 {
    public static final FamiliarFeedInsertRecommendUserCardManager LJFF;
    public static final String LJI;
    public static final String LJII;
    public static final Lazy LJIIIIZZ;
    public static final Lazy LJIIIZ;
    public static final Lazy LJIIJ;

    @Override // com.ss.android.ugc.aweme.bigcard.manager.AbsFeedInsertRecUserCardManager
    public final String LJIIIIZZ() {
        return LJII;
    }

    @Override // X.InterfaceC1682460tm5
    public final boolean LJII() {
        int i = C19337810eL.LIZ;
        return C19337810eL.LIZIZ();
    }

    @Override // X.InterfaceC1682460tm5
    public final void LIZ() {
        if (this.LIZLLL || !LJIIIZ()) {
            return;
        }
        C192315105m.LIZLLL("FamiliarFeedInsertRecommendUserCardManager.fetchRecommendUserListIfNeed: 发起推人首刷请求");
        ((RecUserRepository) LJIIJ.getValue()).LJFF();
        this.LIZLLL = true;
    }

    static {
        FamiliarFeedInsertRecommendUserCardManager familiarFeedInsertRecommendUserCardManager = new FamiliarFeedInsertRecommendUserCardManager();
        LJFF = familiarFeedInsertRecommendUserCardManager;
        LJI = RelationService.INSTANCE.getRelationListPerformanceMonitor().getUniqueKey();
        new LinkedHashMap();
        LJII = "homepage_familiar";
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        LJIIIIZZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS336S0000000_38.get$arr$(52));
        LJIIIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS336S0000000_38.get$arr$(51));
        LJIIJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS336S0000000_38.get$arr$(53));
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJJIII(new AObjectS175S0100000_38(familiarFeedInsertRecommendUserCardManager, 7));
        iUserService.LJJJIL(new AObjectS175S0100000_38(familiarFeedInsertRecommendUserCardManager, 8));
        iUserService.LIZJ(new AObjectS175S0100000_38(familiarFeedInsertRecommendUserCardManager, 9));
    }

    @Override // com.ss.android.ugc.aweme.bigcard.manager.AbsFeedInsertRecUserCardManager
    public final boolean LJIIIZ() {
        C19337910eM c19337910eM = C19337910eM.LIZ;
        if (C19337910eM.LIZJ().getBoolean("can_clear_all_insert_logic_status", true)) {
            C19337910eM.LJI();
            C19337910eM.LIZJ().storeBoolean("can_clear_all_insert_logic_status", false);
        }
        if (C012J.LIZ) {
            return true;
        }
        if (C19362310iI.LIZIZ.LJIIIIZZ()) {
            return false;
        }
        if (!super.LJIIIZ()) {
            IMLog.e("FamiliarFeedCreateGroupCard", "【推人】不满足isMatchInsertBaseCondition方法");
            return false;
        }
        if (AnonymousClass0183.LIZ != 0) {
            int i = C19337810eL.LIZ;
            if (C19337810eL.LIZIZ()) {
                return true;
            }
            IMLog.e("FamiliarFeedCreateGroupCard", "【推人】不满足频控");
            return false;
        }
        C192315105m.LIZLLL("FamiliarFeedInsertRecommendUserCardManager.isMatchInsertBaseCondition: 未命中实验，return");
        IMLog.e("FamiliarFeedCreateGroupCard", "【推人】不满足实验判断：是否可以在朋友feed插入推人卡片");
        return false;
    }

    @Override // X.InterfaceC1682460tm5
    public final boolean LIZJ() {
        int iLIZIZ;
        int iLJIILIIL;
        int iLIZ;
        int i = C19337810eL.LIZ;
        C19337810eL.LIZLLL();
        int i2 = C19337810eL.LIZ().getInt("show_counts_one_day", C19337810eL.LIZ);
        RelationService relationService = RelationService.INSTANCE;
        int iLIZ2 = relationService.getFeedRecUserCardCommonKeva().LIZ();
        if (IMProxy.get().getExperimentService().LJ()) {
            iLIZIZ = IMProxy.get().getMiscService().LIZIZ();
        } else {
            iLIZIZ = 0;
        }
        int i3 = i2 + iLIZIZ;
        if (IMProxy.get().getExperimentService().LJ()) {
            iLJIILIIL = IMProxy.get().getMiscService().LJIILIIL();
        } else {
            iLJIILIIL = 0;
        }
        int i4 = iLIZ2 + iLJIILIIL;
        FamiliarTabService familiarTabService = FamiliarTabService.INSTANCE;
        int iLIZ3 = familiarTabService.getFamiliarFeedNonVideoContentControlManager().LIZ(relationService.getRecUserBigCardTypeKey("homepage_familiar"));
        if (IMProxy.get().getExperimentService().LJ()) {
            iLIZ = familiarTabService.getFamiliarFeedNonVideoContentControlManager().LIZ(IMProxy.get().getMiscService().LJIIIZ("homepage_familiar"));
        } else {
            iLIZ = 0;
        }
        Set<String> set = C19337810eL.LIZIZ;
        int size = (iLIZ3 + iLIZ) - set.size();
        if (i3 - size <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMGreetCard 朋友页频控：isItTimeToInsert：朋友页今日还剩展示次数=");
            sb.append(i3);
            sb.append(",推人卡片已插入个数=");
            sb.append(iLIZ3);
            sb.append(", 打招呼卡片插入个数=");
            sb.append(iLIZ);
            sb.append(", 已展示个数=");
            sb.append(set.size());
            C192315105m.LIZLLL(StringBuilderCache.release(sb));
            return false;
        }
        if (i4 - size <= 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("IMGreetCard 朋友页频控：isItTimeToInsert：朋友页&tuijian页共用今日还剩展示次数=");
            sb2.append(i4);
            sb2.append(",,推人卡片已插入个数=");
            sb2.append(iLIZ3);
            sb2.append(",  打招呼卡片插入个数=");
            sb2.append(iLIZ);
            sb2.append(",已展示个数=");
            sb2.append(set.size());
            C192315105m.LIZLLL(StringBuilderCache.release(sb2));
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1682460tm5
    public final boolean LIZLLL() {
        int iLIZIZ;
        int iLIZ;
        int i = C19337810eL.LIZ;
        C19337810eL.LIZLLL();
        int i2 = C19337810eL.LIZ().getInt("show_counts_one_day", C19337810eL.LIZ);
        if (IMProxy.get().getExperimentService().LJ()) {
            iLIZIZ = IMProxy.get().getMiscService().LIZIZ();
        } else {
            iLIZIZ = 0;
        }
        int i3 = i2 + iLIZIZ;
        FamiliarTabService familiarTabService = FamiliarTabService.INSTANCE;
        int iLIZ2 = familiarTabService.getFamiliarFeedNonVideoContentControlManager().LIZ(RelationService.INSTANCE.getRecUserBigCardTypeKey("homepage_familiar"));
        if (IMProxy.get().getExperimentService().LJ()) {
            InterfaceC19351910gc familiarFeedNonVideoContentControlManager = familiarTabService.getFamiliarFeedNonVideoContentControlManager();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("145_");
            sb.append(BusinessIdModel.IM_GREET_MIX_CARD.getBusinessId());
            iLIZ = familiarFeedNonVideoContentControlManager.LIZ(StringBuilderCache.release(sb));
        } else {
            iLIZ = 0;
        }
        Set<String> set = C19337810eL.LIZIZ;
        if (i3 - ((iLIZ2 + iLIZ) - set.size()) <= 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("IMGreetCard 朋友页频控：isItTimeToInsert：朋友页今日还剩展示次数=");
            sb2.append(i3);
            sb2.append(",推人卡片已插入个数=");
            sb2.append(iLIZ2);
            sb2.append(", 打招呼卡片插入个数=");
            sb2.append(iLIZ);
            sb2.append(", 已展示个数=");
            sb2.append(set.size());
            C192315105m.LIZLLL(StringBuilderCache.release(sb2));
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1682460tm5
    public final Aweme LIZIZ(int i) {
        int i2;
        if (!((ArrayList) this.LIZ).isEmpty() && (i2 = this.LIZJ) >= 0 && i2 < ((ArrayList) this.LIZ).size() && i < ((ArrayList) this.LIZ).size() - this.LIZJ) {
            if (!LJIIIZ()) {
                IMLog.e("FamiliarFeedCreateGroupCard", "【推人】不满足 isMatchInsertBaseCondition");
                return null;
            }
            Aweme aweme = new Aweme();
            aweme.setAid("feedRecommendCard_");
            aweme.setAwemeType(ReportExperiment.REPORT_RANDOM_MAX);
            C19336810eB.LIZ(aweme);
            return aweme;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMGreetCard FamiliarFeedInsertRecommendUserCardManager.tryCreateRecommendUserCardFakeAweme: insertedCount=");
        sb.append(i);
        sb.append(", userList.size=");
        sb.append(((ArrayList) this.LIZ).size());
        sb.append(", mIndex=");
        sb.append(this.LIZJ);
        sb.append(", return");
        C192315105m.LIZLLL(StringBuilderCache.release(sb));
        IMLog.e("FamiliarFeedCreateGroupCard", "【推人】不满足 tryCreateRecommendUserCardFakeAweme");
        return null;
    }
}
