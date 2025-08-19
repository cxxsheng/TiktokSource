package com.ss.android.ugc.aweme.bigcard.mate.provider;

import X.AnonymousClass1164;
import X.C1748690vUu;
import X.C192244102t;
import X.C19311410a5;
import X.C19357610hX;
import X.C19362310iI;
import X.C19377810kn;
import X.C19453810x3;
import X.C20224513y4;
import X.C556160Lkp;
import X.InterfaceC1019820cXJ;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateCardProvider;
import com.ss.android.ugc.aweme.common.follow.AddButtonType;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.core.model.RecUserRepository;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.ApplyMateEvent;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes33.dex */
public final class FamiliarFeedMateCardProvider implements InterfaceC1019820cXJ {
    public static final FamiliarFeedMateCardProvider LIZ;
    public static final Set<String> LIZIZ;
    public static final List<User> LIZJ;
    public static int LIZLLL;
    public static int LJ;
    public static int LJFF;
    public static boolean LJI;
    public static final Lazy LJII;
    public static final Lazy LJIIIIZZ;
    public static final Lazy LJIIIZ;

    @Override // X.InterfaceC1019820cXJ
    public final void LIZLLL() {
        LIZLLL++;
    }

    static {
        FamiliarFeedMateCardProvider familiarFeedMateCardProvider = new FamiliarFeedMateCardProvider();
        LIZ = familiarFeedMateCardProvider;
        LIZIZ = new LinkedHashSet();
        LIZJ = new ArrayList();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        LJII = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS336S0000000_38.get$arr$(59));
        LJIIIIZZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS336S0000000_38.get$arr$(60));
        LJIIIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS336S0000000_38.get$arr$(61));
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.10eC
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "FamiliarFeedMateCardProvider";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (i != 3 && i != 5) {
                    return;
                }
                RelationLog.i("FamiliarFeedMateCardProvider", "检测到切换账号或登出，清理数据");
                FamiliarFeedMateCardProvider.LIZIZ.clear();
                ((ArrayList) FamiliarFeedMateCardProvider.LIZJ).clear();
                FamiliarFeedMateCardProvider.LIZLLL = 0;
                FamiliarFeedMateCardProvider.LJ = 0;
                FamiliarFeedMateCardProvider.LJFF = 0;
                FamiliarFeedMateCardProvider.LJI = false;
            }
        });
        EventBusWrapper.register(familiarFeedMateCardProvider);
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJJIII(new Observer() { // from class: X.085N
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FollowStatus followStatus = (FollowStatus) obj;
                if (followStatus != null && followStatus.isFollowSuccess()) {
                    if (followStatus.getFollowStatus() == 0) {
                        Set<String> set = FamiliarFeedMateCardProvider.LIZIZ;
                        String userId = followStatus.getUserId();
                        Intrinsics.checkNotNullExpressionValue(userId, "getUserId(...)");
                        set.add(userId);
                        return;
                    }
                    FamiliarFeedMateCardProvider.LIZIZ.remove(followStatus.getUserId());
                }
            }
        });
        iUserService.LJJJJZI(new Observer() { // from class: X.10eG
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C19312810aJ c19312810aJ = (C19312810aJ) obj;
                if (c19312810aJ != null) {
                    FamiliarFeedMateCardProvider.LIZ.LJII(CollectionsKt__CollectionsJVMKt.listOf(c19312810aJ.LIZ));
                }
            }
        });
        iUserService.LJJJIL(new Observer() { // from class: X.0ewU
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                User user = (User) obj;
                if (user != null) {
                    FamiliarFeedMateCardProvider.LIZ.LJII(CollectionsKt__CollectionsJVMKt.listOf(user.getUid()));
                }
            }
        });
        iUserService.LIZJ(new Observer() { // from class: X.10eD
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C1050920dLT c1050920dLT = (C1050920dLT) obj;
                if (c1050920dLT != null && c1050920dLT.LIZJ == 1) {
                    FamiliarFeedMateCardProvider.LIZ.LJII(CollectionsKt__CollectionsJVMKt.listOf(c1050920dLT.LIZ));
                }
            }
        });
        iUserService.LJIIIZ(new Observer() { // from class: X.0lzV
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                Object next;
                C10W7 c10w7 = (C10W7) obj;
                if (c10w7 != null) {
                    Iterator it = ((ArrayList) FamiliarFeedMateCardProvider.LIZJ).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((User) next).getUid(), c10w7.LIZ)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    User user = (User) next;
                    if (user != null) {
                        user.setRemarkName(c10w7.LIZJ);
                    }
                }
            }
        });
    }

    @Override // X.InterfaceC1019820cXJ
    public final void LIZIZ() {
        if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            RelationLog.i("FamiliarFeedMateCardProvider", "isMatchInsertBaseCondition: 个性化推荐开关关闭，return");
        } else if (AnonymousClass1164.LIZIZ.LJIIIIZZ().getEnable()) {
            RelationLog.i("FamiliarFeedMateCardProvider", "isMatchInsertBaseCondition: 命中减少推人过滤，return");
        } else if (!FamiliarFeedMateInsertFrequency.LIZ.LIZ()) {
            RelationLog.i("FamiliarFeedMateCardProvider", "不满足频控");
            return;
        } else {
            if (C19362310iI.LIZIZ.LIZIZ() && !LJI) {
                RelationLog.i("FamiliarFeedMateCardProvider", "notifyFamiliarApiCall card");
                ((RecUserRepository) LJIIIZ.getValue()).LJFF();
                LJI = true;
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("未命中基础条件，force = ");
        sb.append(false);
        RelationLog.i("FamiliarFeedMateCardProvider", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1019820cXJ
    public final Object LIZJ(Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDislikeFollowUnMateEvent(C19357610hX event) {
        String uid;
        Intrinsics.checkNotNullParameter(event, "event");
        User user = event.LIZ;
        if (user != null && (uid = user.getUid()) != null) {
            LIZ.LJII(CollectionsKt__CollectionsJVMKt.listOf(uid));
        }
    }

    public static void LJI(int i) {
        List list = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.filterNotNull(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(C20224513y4.LIZLLL(LJFF, i, LIZJ)), AFLambdaS357S0000000_5.get$arr$(126))));
        C19453810x3.LIZIZ(list);
        LJFF += list.size();
    }

    public final void LJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        aweme.appendMobParam("rec_user_large_card_unique_key", string);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appendAwemeUniqueKey: uid=");
        sb.append(string);
        RelationLog.i("FamiliarFeedMateCardProvider", StringBuilderCache.release(sb));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onApplyMateEvent(ApplyMateEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        List<C19311410a5> listLIZ = event.LIZ();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
        Iterator<T> it = listLIZ.iterator();
        while (it.hasNext()) {
            arrayList.add(((C19311410a5) it.next()).LIZLLL());
        }
        LJII(arrayList);
    }

    @Override // X.InterfaceC1019820cXJ
    public final Aweme LIZ(boolean z) {
        AddButtonType addButtonType;
        if (!LJFF(true)) {
            return null;
        }
        int i = LJ + LIZLLL;
        List<User> list = LIZJ;
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.size() < i) {
            addButtonType = AddButtonType.ADD_BUTTON_UNKNOWN;
        } else {
            List listTakeLast = CollectionsKt___CollectionsKt.takeLast(list, arrayList.size() - i);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listTakeLast) {
                if (!CollectionsKt___CollectionsKt.contains(LIZIZ, ((User) obj).getUid())) {
                    arrayList2.add(obj);
                }
            }
            if (C1748690vUu.LIZIZ(arrayList2)) {
                int buttonType = ((User) arrayList2.get(0)).getButtonType();
                addButtonType = AddButtonType.ADD_FOLLOW;
                if (buttonType != addButtonType.getType()) {
                    addButtonType = AddButtonType.ADD_FRIEND;
                    if (buttonType != addButtonType.getType()) {
                        addButtonType = AddButtonType.ADD_BUTTON_UNKNOWN;
                    }
                }
            } else {
                addButtonType = AddButtonType.ADD_BUTTON_UNKNOWN;
            }
        }
        int i2 = C192244102t.LIZ[addButtonType.ordinal()];
        FamiliarFeedMateCardProvider familiarFeedMateCardProvider = LIZ;
        if (i2 != 1) {
            if (i2 != 2) {
                return null;
            }
            Aweme aweme = new Aweme();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("feedRecommendCard_");
            sb.append(UUID.randomUUID());
            aweme.setAid(StringBuilderCache.release(sb));
            aweme.setAwemeType(4020);
            familiarFeedMateCardProvider.LJ(aweme);
            aweme.appendMobParam("mate_need_guide", String.valueOf(z));
            return aweme;
        }
        Aweme aweme2 = new Aweme();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("feedRecommendCard_");
        sb2.append(UUID.randomUUID());
        aweme2.setAid(StringBuilderCache.release(sb2));
        aweme2.setAwemeType(ReportExperiment.REPORT_RANDOM_MAX);
        familiarFeedMateCardProvider.LJ(aweme2);
        aweme2.appendMobParam("mate_need_guide", String.valueOf(z));
        return aweme2;
    }

    public final boolean LJFF(boolean z) {
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hasEnoughData userList.size = ");
        List<User> list = LIZJ;
        sb.append(((ArrayList) list).size());
        sb.append(", index = ");
        sb.append(LJ);
        sb.append(", includeHoldCount = ");
        sb.append(z);
        sb.append(", holderCount = ");
        sb.append(LIZLLL);
        RelationLog.i("FamiliarFeedMateCardProvider", StringBuilderCache.release(sb));
        int i2 = LJ;
        if (z) {
            i = LIZLLL;
        } else {
            i = 0;
        }
        int i3 = i2 + i;
        if (((ArrayList) list).size() < i3) {
            return false;
        }
        List listTakeLast = CollectionsKt___CollectionsKt.takeLast(list, ((ArrayList) list).size() - i3);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("hasEnoughData remainList = ");
        sb2.append(CollectionsKt___CollectionsKt.joinToString$default(listTakeLast, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(186), 30, null));
        RelationLog.i("FamiliarFeedMateCardProvider", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("hasEnoughData softDeleteUsers = ");
        sb3.append(CollectionsKt___CollectionsKt.joinToString$default(LIZIZ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS381S0000000_23.get$arr$(118), 30, null));
        RelationLog.i("FamiliarFeedMateCardProvider", StringBuilderCache.release(sb3));
        if (!(listTakeLast instanceof Collection) || !listTakeLast.isEmpty()) {
            Iterator it = listTakeLast.iterator();
            while (it.hasNext()) {
                if (!CollectionsKt___CollectionsKt.contains(LIZIZ, ((User) it.next()).getUid())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void LJII(List<String> list) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryRemoveUser: 删除前 size=");
        sb.append(((ArrayList) LIZJ).size());
        sb.append(", delete uids=");
        sb.append(list);
        RelationLog.i("FamiliarFeedMateCardProvider", StringBuilderCache.release(sb));
        boolean z = false;
        for (Object obj : CollectionsKt___CollectionsKt.filterNotNull(list)) {
            int size = ((ArrayList) LIZJ).size() - 1;
            int i = LJ;
            if (i <= size) {
                while (true) {
                    if (size >= 0) {
                        ArrayList arrayList = (ArrayList) LIZJ;
                        if (size < arrayList.size() && Intrinsics.areEqual(((User) arrayList.get(size)).getUid(), obj)) {
                            arrayList.remove(size);
                            z = true;
                        }
                    }
                    if (size != i) {
                        size--;
                    }
                }
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("tryRemoveUser: 删除后 size=");
        sb2.append(((ArrayList) LIZJ).size());
        RelationLog.i("FamiliarFeedMateCardProvider", StringBuilderCache.release(sb2));
        if (z && !LJFF(false)) {
            EventBusWrapper.post(new C19377810kn(2, "", "", "homepage_familiar", ""));
        }
    }
}
