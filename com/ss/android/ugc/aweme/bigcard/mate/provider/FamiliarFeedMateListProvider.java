package com.ss.android.ugc.aweme.bigcard.mate.provider;

import X.AnonymousClass1164;
import X.C19311410a5;
import X.C19315810an;
import X.C19357610hX;
import X.C19362310iI;
import X.C19377810kn;
import X.C556160Lkp;
import X.InterfaceC1019820cXJ;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateListProvider;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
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
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes33.dex */
public final class FamiliarFeedMateListProvider implements InterfaceC1019820cXJ {
    public static final FamiliarFeedMateListProvider LIZ;
    public static final Set<String> LIZIZ;
    public static final List<User> LIZJ;
    public static int LIZLLL;
    public static int LJ;
    public static boolean LJFF;
    public static CompletableDeferred<Unit> LJI;
    public static final Lazy LJII;
    public static final Lazy LJIIIIZZ;
    public static final Lazy LJIIIZ;

    @Override // X.InterfaceC1019820cXJ
    public final void LIZLLL() {
        LIZLLL += 3;
    }

    static {
        FamiliarFeedMateListProvider familiarFeedMateListProvider = new FamiliarFeedMateListProvider();
        LIZ = familiarFeedMateListProvider;
        LIZIZ = new LinkedHashSet();
        LIZJ = new ArrayList();
        LJI = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        LJII = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS336S0000000_38.get$arr$(63));
        LJIIIIZZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS336S0000000_38.get$arr$(64));
        LJIIIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS336S0000000_38.get$arr$(65));
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.10eA
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "FamilyFeedMateListProvider";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (i != 3 && i != 5) {
                    return;
                }
                RelationLog.i("FamiliarFeedMateListProvider", "检测到切换账号或登出，清理数据");
                FamiliarFeedMateListProvider.LIZIZ.clear();
                ((ArrayList) FamiliarFeedMateListProvider.LIZJ).clear();
                FamiliarFeedMateListProvider.LIZLLL = 0;
                FamiliarFeedMateListProvider.LJ = 0;
                FamiliarFeedMateListProvider.LJFF = false;
                FamiliarFeedMateListProvider.LJI = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
            }
        });
        EventBusWrapper.register(familiarFeedMateListProvider);
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJJIII(new Observer() { // from class: X.085M
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FollowStatus followStatus = (FollowStatus) obj;
                if (followStatus != null && followStatus.isFollowSuccess()) {
                    if (followStatus.getFollowStatus() == 0) {
                        Set<String> set = FamiliarFeedMateListProvider.LIZIZ;
                        String userId = followStatus.getUserId();
                        Intrinsics.checkNotNullExpressionValue(userId, "getUserId(...)");
                        set.add(userId);
                        return;
                    }
                    FamiliarFeedMateListProvider.LIZIZ.remove(followStatus.getUserId());
                }
            }
        });
        iUserService.LJJJJZI(new Observer() { // from class: X.10eH
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C19312810aJ c19312810aJ = (C19312810aJ) obj;
                if (c19312810aJ != null) {
                    FamiliarFeedMateListProvider.LIZ.LJII(CollectionsKt__CollectionsJVMKt.listOf(c19312810aJ.LIZ));
                }
            }
        });
        iUserService.LJJJIL(new Observer() { // from class: X.10eF
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                User user = (User) obj;
                if (user != null) {
                    FamiliarFeedMateListProvider.LIZ.LJII(CollectionsKt__CollectionsJVMKt.listOf(user.getUid()));
                }
            }
        });
        iUserService.LIZJ(new Observer() { // from class: X.10eE
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C1050920dLT c1050920dLT = (C1050920dLT) obj;
                if (c1050920dLT != null && c1050920dLT.LIZJ == 1) {
                    FamiliarFeedMateListProvider.LIZ.LJII(CollectionsKt__CollectionsJVMKt.listOf(c1050920dLT.LIZ));
                }
            }
        });
        iUserService.LJIIIZ(new Observer() { // from class: X.0lzW
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                Object next;
                C10W7 c10w7 = (C10W7) obj;
                if (c10w7 != null) {
                    Iterator it = ((ArrayList) FamiliarFeedMateListProvider.LIZJ).iterator();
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
            RelationLog.i("FamiliarFeedMateListProvider", "isMatchInsertBaseCondition: 个性化推荐开关关闭，return");
        } else if (AnonymousClass1164.LIZIZ.LJIIIIZZ().getEnable()) {
            RelationLog.i("FamiliarFeedMateListProvider", "isMatchInsertBaseCondition: 命中减少推人过滤，return");
        } else {
            if (!FamiliarFeedMateInsertFrequency.LIZ.LIZ()) {
                RelationLog.i("FamiliarFeedMateListProvider", "不满足频控");
                return;
            }
            if (C19362310iI.LIZIZ.LIZ() && !LJFF) {
                RelationLog.i("FamiliarFeedMateListProvider", "notifyFamiliarApiCall list");
                LJI = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                ((RecUserRepository) LJIIIZ.getValue()).LJFF();
                LJFF = true;
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("未命中基础条件，force = ");
        sb.append(false);
        RelationLog.i("FamiliarFeedMateListProvider", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1019820cXJ
    public final Object LIZJ(Continuation<? super Unit> continuation) {
        Object objAwait = LJI.await(continuation);
        if (objAwait == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objAwait;
        }
        return Unit.INSTANCE;
    }

    public static boolean LJI(User user) {
        if (user == null) {
            return true;
        }
        if (!user.isBlock && !user.isBlocked() && C19315810an.LIZJ(user)) {
            return true;
        }
        return false;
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
        if (!LJFF(true)) {
            return null;
        }
        Aweme aweme = new Aweme();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("feedRecommendCard_");
        sb.append(UUID.randomUUID());
        aweme.setAid(StringBuilderCache.release(sb));
        aweme.setAwemeType(4021);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        aweme.appendMobParam("rec_user_large_card_unique_key", string);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("appendAwemeUniqueKey: uid=");
        sb2.append(string);
        RelationLog.i("FamiliarFeedMateListProvider", StringBuilderCache.release(sb2));
        aweme.appendMobParam("mate_need_guide", String.valueOf(z));
        return aweme;
    }

    public final void LJII(List<String> list) {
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
        if (z && !LJFF(false)) {
            EventBusWrapper.post(new C19377810kn(2, "", "", "homepage_familiar", ""));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0030, code lost:
    
        r4.setRecLargeCardUserExtra(new com.ss.android.ugc.aweme.profile.model.RecLargeCardUserExtra(r5, true, "default"));
        r2.add(r4);
        r7 = r7 - 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List LJ(int r7) {
        /*
            r6 = this;
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        L5:
            if (r7 <= 0) goto L41
        L7:
            int r3 = com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateListProvider.LJ
            if (r3 < 0) goto L41
            java.util.List<com.ss.android.ugc.aweme.profile.model.User> r1 = com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateListProvider.LIZJ
            r0 = r1
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            if (r3 >= r0) goto L41
            int r5 = com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateListProvider.LJ
            int r0 = r5 + 1
            com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateListProvider.LJ = r0
            java.lang.Object r4 = kotlin.collections.CollectionsKt.getOrNull(r1, r5)
            com.ss.android.ugc.aweme.profile.model.User r4 = (com.ss.android.ugc.aweme.profile.model.User) r4
            if (r4 == 0) goto L7
            java.util.Set<java.lang.String> r1 = com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateListProvider.LIZIZ
            java.lang.String r0 = r4.getUid()
            boolean r0 = kotlin.collections.CollectionsKt.contains(r1, r0)
            if (r0 != 0) goto L7
            com.ss.android.ugc.aweme.profile.model.RecLargeCardUserExtra r3 = new com.ss.android.ugc.aweme.profile.model.RecLargeCardUserExtra
            r1 = 1
            java.lang.String r0 = "default"
            r3.<init>(r5, r1, r0)
            r4.setRecLargeCardUserExtra(r3)
            r2.add(r4)
            int r7 = r7 + (-1)
            goto L5
        L41:
            java.util.List<com.ss.android.ugc.aweme.profile.model.User> r0 = com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateListProvider.LIZJ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r1 = r0.size()
            int r0 = com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateListProvider.LJ
            int r1 = r1 - r0
            r0 = 5
            if (r1 > r0) goto L66
            kotlin.Lazy r1 = com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateListProvider.LJIIIZ
            java.lang.Object r0 = r1.getValue()
            com.ss.android.ugc.aweme.recuser.core.model.RecUserRepository r0 = (com.ss.android.ugc.aweme.recuser.core.model.RecUserRepository) r0
            boolean r0 = r0.LIZLLL()
            if (r0 == 0) goto L66
            java.lang.Object r0 = r1.getValue()
            com.ss.android.ugc.aweme.recuser.core.model.RecUserRepository r0 = (com.ss.android.ugc.aweme.recuser.core.model.RecUserRepository) r0
            r0.LJ()
        L66:
            java.util.ArrayList r3 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r2, r0)
            r3.<init>(r0)
            java.util.Iterator r1 = r2.iterator()
        L75:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L89
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.profile.model.User r0 = (com.ss.android.ugc.aweme.profile.model.User) r0
            java.lang.String r0 = r0.getNickname()
            r3.add(r0)
            goto L75
        L89:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getListNextUsers: result nicknameList="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = ", mIndex="
            r1.append(r0)
            int r0 = com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateListProvider.LJ
            r1.append(r0)
            java.lang.String r0 = ", mUserList.size="
            r1.append(r0)
            java.util.List<com.ss.android.ugc.aweme.profile.model.User> r0 = com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateListProvider.LIZJ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "FamiliarFeedMateListProvider"
            com.ss.android.ugc.aweme.utils.RelationLog.i(r0, r1)
            r0 = 0
            com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateListProvider.LIZLLL = r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateListProvider.LJ(int):java.util.List");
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
        RelationLog.i("FamiliarFeedMateListProvider", StringBuilderCache.release(sb));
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
        sb2.append(CollectionsKt___CollectionsKt.joinToString$default(listTakeLast, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(187), 30, null));
        RelationLog.i("FamiliarFeedMateListProvider", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("hasEnoughData softDeleteUsers = ");
        sb3.append(CollectionsKt___CollectionsKt.joinToString$default(LIZIZ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS381S0000000_23.get$arr$(119), 30, null));
        RelationLog.i("FamiliarFeedMateListProvider", StringBuilderCache.release(sb3));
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
}
