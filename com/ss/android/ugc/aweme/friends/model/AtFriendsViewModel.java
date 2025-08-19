package com.ss.android.ugc.aweme.friends.model;

import X.C112O;
import X.C114F;
import X.C14SW;
import X.C1758310vkQ;
import X.C19453610x1;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.friends.api.SummonFriendApi;
import com.ss.android.ugc.aweme.friends.model.AtFriendsViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.AtFriendLogPbManager;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes44.dex */
public final class AtFriendsViewModel {
    public static final Companion Companion = new Companion();
    public final Lazy allFollowingFriends$delegate;
    public final Lazy allFollowingFriendsSet$delegate;
    public Companion.AllFriends allFriends;
    public long cursor;
    public boolean fiteSameUid;
    public boolean hasRequestInteractiveUser;
    public int initDefaultFriendsCount;
    public List<IMUser> latestSearchUsers = new ArrayList();
    public String latestSearchKey = "";
    public boolean defaultFriendsHasMore = true;
    public List<IMUser> interactiveUserList = new ArrayList();
    public List<SummonFriendItem> defaultFriendsList = new ArrayList();
    public Set<String> defaultFriendsSet = new LinkedHashSet();

    /* loaded from: classes45.dex */
    public static final class Companion {

        public static final class SearchResult {
            public final List<IMUser> allFriends;
            public final List<IMUser> followingFriends;

            public final Object[] LIZ() {
                return new Object[]{this.followingFriends, this.allFriends};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof SearchResult) {
                    return CheckNpe.checkEqual(((SearchResult) obj).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("AtFriendsViewModel$Companion$SearchResult:%s,%s", LIZ());
            }
        }

        public static final class AllFriends {
            public final List<IMUser> allFollowingFriends;
            public final List<IMUser> filterFriends;
            public final List<SummonFriendItem> filterSummonFriends;
            public final List<Integer> indexLabelCount;
            public final List<String> indexLabels;
            public final List<IMUser> mutualFriends;
            public final List<IMUser> recentFriends;

            public final Object[] LIZIZ() {
                return new Object[]{this.recentFriends, this.mutualFriends, this.allFollowingFriends, this.indexLabels, this.indexLabelCount, this.filterFriends, this.filterSummonFriends};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof AllFriends) {
                    return CheckNpe.checkEqual(((AllFriends) obj).LIZIZ(), LIZIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("AtFriendsViewModel$Companion$AllFriends:%s,%s,%s,%s,%s,%s,%s", LIZIZ());
            }

            public final List<SummonFriendItem> LIZ() {
                return this.filterSummonFriends;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public AllFriends(List<? extends IMUser> recentFriends, List<? extends IMUser> mutualFriends, List<? extends IMUser> allFollowingFriends, List<String> indexLabels, List<Integer> indexLabelCount, List<? extends IMUser> filterFriends, List<? extends SummonFriendItem> filterSummonFriends) {
                Intrinsics.checkNotNullParameter(recentFriends, "recentFriends");
                Intrinsics.checkNotNullParameter(mutualFriends, "mutualFriends");
                Intrinsics.checkNotNullParameter(allFollowingFriends, "allFollowingFriends");
                Intrinsics.checkNotNullParameter(indexLabels, "indexLabels");
                Intrinsics.checkNotNullParameter(indexLabelCount, "indexLabelCount");
                Intrinsics.checkNotNullParameter(filterFriends, "filterFriends");
                Intrinsics.checkNotNullParameter(filterSummonFriends, "filterSummonFriends");
                this.recentFriends = recentFriends;
                this.mutualFriends = mutualFriends;
                this.allFollowingFriends = allFollowingFriends;
                this.indexLabels = indexLabels;
                this.indexLabelCount = indexLabelCount;
                this.filterFriends = filterFriends;
                this.filterSummonFriends = filterSummonFriends;
            }
        }

        public static final class DefaultFriends {
            public final List<SummonFriendItem> defaultFriends;
            public final boolean isHasMore;

            public final Object[] LIZIZ() {
                return new Object[]{this.defaultFriends, Boolean.valueOf(this.isHasMore)};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof DefaultFriends) {
                    return CheckNpe.checkEqual(((DefaultFriends) obj).LIZIZ(), LIZIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("AtFriendsViewModel$Companion$DefaultFriends:%s,%s", LIZIZ());
            }

            public final List<SummonFriendItem> LIZ() {
                return this.defaultFriends;
            }

            public final boolean LIZJ() {
                return this.isHasMore;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public DefaultFriends(List<? extends SummonFriendItem> defaultFriends, boolean z) {
                Intrinsics.checkNotNullParameter(defaultFriends, "defaultFriends");
                this.defaultFriends = defaultFriends;
                this.isHasMore = z;
            }
        }
    }

    public final void LJIL() {
        this.fiteSameUid = true;
    }

    public final void LJJ() {
        this.hasRequestInteractiveUser = true;
    }

    public final Companion.AllFriends LIZLLL() {
        return this.allFriends;
    }

    public final long LJ() {
        return this.cursor;
    }

    public final boolean LJFF() {
        return this.defaultFriendsHasMore;
    }

    public final List<SummonFriendItem> LJI() {
        return this.defaultFriendsList;
    }

    public final Set<String> LJII() {
        return this.defaultFriendsSet;
    }

    public final boolean LJIIIIZZ() {
        return this.fiteSameUid;
    }

    public final int LJIIIZ() {
        return this.initDefaultFriendsCount;
    }

    public final List<IMUser> LJIIJ() {
        return this.interactiveUserList;
    }

    public final String LJIIJJI() {
        return this.latestSearchKey;
    }

    public final List<IMUser> LJIIL() {
        return this.latestSearchUsers;
    }

    public final List<IMUser> LIZIZ() {
        return (List) this.allFollowingFriends$delegate.getValue();
    }

    public final Set<String> LIZJ() {
        return (Set) this.allFollowingFriendsSet$delegate.getValue();
    }

    public final Task<Companion.AllFriends> LJIILIIL() {
        Task<Companion.AllFriends> taskCallInBackground = Task.callInBackground(new Callable() { // from class: com.ss.android.ugc.aweme.friends.model.AtFriendsViewModel$loadAllFriends$1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v3, types: [java.util.List] */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                List<IMUser> recentIMUsers;
                Object next;
                String imprId;
                ArrayList arrayList = new ArrayList();
                try {
                    RecentFriendModel recentFriendModelLIZ = SummonFriendApi.LIZ();
                    List<User> users = recentFriendModelLIZ.getUsers();
                    if (users != null && (!users.isEmpty())) {
                        AtFriendsViewModel atFriendsViewModel = this.this$0;
                        for (User user : users) {
                            String uid = user.getUid();
                            if (uid != null) {
                                Lazy<AtFriendLogPbManager> lazy = AtFriendLogPbManager.LIZIZ;
                                AtFriendLogPbManager atFriendLogPbManagerLIZ = C14SW.LIZ();
                                LogPbBean logPbBean = recentFriendModelLIZ.logPb;
                                if (logPbBean == null || (imprId = logPbBean.getImprId()) == null) {
                                    imprId = "";
                                }
                                atFriendLogPbManagerLIZ.LIZIZ(uid, "", imprId);
                            }
                            if (arrayList.size() < 10) {
                                Iterator it = atFriendsViewModel.LIZIZ().iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        if (Intrinsics.areEqual(((IMUser) next).getUid(), user.getUid())) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                IMUser iMUserConvert = (IMUser) next;
                                if (iMUserConvert != null || (iMUserConvert = C19453610x1.LIZIZ.convert(user)) != null) {
                                    arrayList.add(iMUserConvert);
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.mo.AtFriendsViewModel$loadAllFriends$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                if (arrayList.size() < 10 && (recentIMUsers = C19453610x1.LIZIZ.getRecentIMUsers()) != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : recentIMUsers) {
                        IMUser iMUser = (IMUser) obj;
                        if (iMUser.getFollowStatus() == 2 || iMUser.getFollowStatus() == 1) {
                            arrayList2.add(obj);
                        }
                    }
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        IMUser iMUser2 = (IMUser) it2.next();
                        if (arrayList.size() < 10 && !arrayList.contains(iMUser2) && !Intrinsics.areEqual(iMUser2.getUid(), AccountProxyService.userService().getCurUserId())) {
                            arrayList.add(iMUser2);
                        }
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                List<IMUser> listLIZIZ = this.this$0.LIZIZ();
                AtFriendsViewModel atFriendsViewModel2 = this.this$0;
                for (IMUser iMUser3 : listLIZIZ) {
                    if (iMUser3.getFollowStatus() == 2 && atFriendsViewModel2.LIZIZ().size() >= 10) {
                        arrayList3.add(iMUser3);
                    }
                    if (!arrayList4.isEmpty() && TextUtils.equals((CharSequence) arrayList4.get(arrayList4.size() - 1), iMUser3.getInitialLetter())) {
                        int size = arrayList5.size() - 1;
                        arrayList5.set(size, Integer.valueOf(((Number) arrayList5.get(size)).intValue() + 1));
                    } else {
                        String initialLetter = iMUser3.getInitialLetter();
                        Intrinsics.checkNotNull(initialLetter);
                        arrayList4.add(initialLetter);
                        arrayList5.add(1);
                    }
                }
                if (!arrayList3.isEmpty()) {
                    arrayList4.add(0, "Friend");
                    arrayList5.add(0, Integer.valueOf(arrayList3.size()));
                }
                if (!arrayList.isEmpty()) {
                    arrayList4.add(0, "Recent");
                    arrayList5.add(0, Integer.valueOf(arrayList.size()));
                }
                String strLJJJ = C19453610x1.LIZIZ.getRelationService().LJJJ();
                if (strLJJJ != null && strLJJJ.length() > 0) {
                    this.this$0.LIZIZ().add(new HotSoonRelationNotice(strLJJJ));
                }
                ArrayList arrayList6 = new ArrayList();
                arrayList6.addAll(arrayList);
                arrayList6.addAll(arrayList3);
                arrayList6.addAll(this.this$0.LIZIZ());
                ArrayList<IMUser> arrayListLIZ = arrayList6;
                if (this.this$0.LJIIIIZZ()) {
                    this.this$0.getClass();
                    arrayListLIZ = AtFriendsViewModel.LIZ(arrayList6);
                }
                ArrayList arrayList7 = new ArrayList();
                for (IMUser iMUser4 : arrayListLIZ) {
                    SummonFriendItem summonFriendItem = new SummonFriendItem();
                    IMUser.Companion.getClass();
                    summonFriendItem.setUser(IMUser.Companion.LIZLLL(iMUser4));
                    arrayList7.add(summonFriendItem);
                }
                AtFriendsViewModel atFriendsViewModel3 = this.this$0;
                atFriendsViewModel3.LJIJI(new AtFriendsViewModel.Companion.AllFriends(arrayList, arrayList3, atFriendsViewModel3.LIZIZ(), arrayList4, arrayList5, arrayListLIZ, arrayList7));
                return this.this$0.LIZLLL();
            }
        });
        Intrinsics.checkNotNullExpressionValue(taskCallInBackground, "callInBackground(...)");
        return taskCallInBackground;
    }

    public AtFriendsViewModel() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.allFollowingFriends$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS321S0000000_23.get$arr$(567));
        this.allFollowingFriendsSet$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<Set<String>>() { // from class: com.ss.android.ugc.aweme.friends.model.AtFriendsViewModel$allFollowingFriendsSet$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Set<String> invoke() {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator<T> it = this.this$0.LIZIZ().iterator();
                while (it.hasNext()) {
                    String uid = ((IMUser) it.next()).getUid();
                    if (uid != null && !TextUtils.isEmpty(uid)) {
                        linkedHashSet.add(uid);
                    }
                }
                return linkedHashSet;
            }
        });
    }

    public final void LJIJI(Companion.AllFriends allFriends) {
        this.allFriends = allFriends;
    }

    public final void LJIJJ(long j) {
        this.cursor = j;
    }

    public final void LJIJJLI(boolean z) {
        this.defaultFriendsHasMore = z;
    }

    public final void LJJI(int i) {
        this.initDefaultFriendsCount = i;
    }

    public final void LJJIFFI(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.latestSearchKey = str;
    }

    public final Task<Companion.DefaultFriends> LJIILJJIL(final boolean z) {
        Task<Companion.DefaultFriends> taskCallInBackground = Task.callInBackground(new Callable() { // from class: com.ss.android.ugc.aweme.friends.model.AtFriendsViewModel$queryDefaultFriends$1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                long jLJ;
                boolean zLJFF;
                List<User> list;
                IMUser iMUserConvert;
                String uid;
                String uid2;
                Object next;
                String imprId;
                String str;
                ArrayList arrayList = new ArrayList();
                try {
                    if (z) {
                        this.LJIJJ(0L);
                        this.LJI().clear();
                        this.LJII().clear();
                        this.LJIJJLI(true);
                    }
                    RecentFriendModel recentFriendModelLIZIZ = SummonFriendApi.LIZIZ(1, this.LJ(), 20L, true);
                    if (!C112O.LIZJ.getDisableUserListCheck()) {
                        C114F c114f = C114F.LIZIZ;
                        List<User> list2 = recentFriendModelLIZIZ.users;
                        BaseResponse.ServerTimeExtra serverTimeExtra = recentFriendModelLIZIZ.extra;
                        if (serverTimeExtra != null) {
                            str = serverTimeExtra.logid;
                        } else {
                            str = null;
                        }
                        c114f.LIZ(list2, new C1758310vkQ(3, str));
                    }
                    AtFriendsViewModel atFriendsViewModel = this;
                    if (recentFriendModelLIZIZ != null) {
                        jLJ = recentFriendModelLIZIZ.cursor;
                    } else {
                        jLJ = atFriendsViewModel.LJ();
                    }
                    atFriendsViewModel.LJIJJ(jLJ);
                    if (recentFriendModelLIZIZ != null && (list = recentFriendModelLIZIZ.users) != null) {
                        AtFriendsViewModel atFriendsViewModel2 = this;
                        for (User user : list) {
                            String uid3 = user.getUid();
                            String str2 = "";
                            if (uid3 != null) {
                                Lazy<AtFriendLogPbManager> lazy = AtFriendLogPbManager.LIZIZ;
                                AtFriendLogPbManager atFriendLogPbManagerLIZ = C14SW.LIZ();
                                LogPbBean logPbBean = recentFriendModelLIZIZ.logPb;
                                if (logPbBean == null || (imprId = logPbBean.getImprId()) == null) {
                                    imprId = "";
                                }
                                atFriendLogPbManagerLIZ.LIZIZ(uid3, "", imprId);
                            }
                            if (CollectionsKt___CollectionsKt.contains(atFriendsViewModel2.LIZJ(), user.getUid())) {
                                Iterator<T> it = atFriendsViewModel2.LIZIZ().iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        if (Intrinsics.areEqual(((IMUser) next).getUid(), user.getUid())) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                iMUserConvert = (IMUser) next;
                            } else {
                                iMUserConvert = C19453610x1.LIZIZ.convert(user);
                            }
                            if (iMUserConvert != null) {
                                SummonFriendItem summonFriendItem = new SummonFriendItem();
                                summonFriendItem.setUser(user);
                                arrayList.add(summonFriendItem);
                                Set<String> setLJII = atFriendsViewModel2.LJII();
                                User user2 = summonFriendItem.getUser();
                                if (user2 != null) {
                                    uid = user2.getUid();
                                } else {
                                    uid = null;
                                }
                                if (!CollectionsKt___CollectionsKt.contains(setLJII, uid)) {
                                    atFriendsViewModel2.LJI().add(summonFriendItem);
                                    Set<String> setLJII2 = atFriendsViewModel2.LJII();
                                    User user3 = summonFriendItem.getUser();
                                    if (user3 != null && (uid2 = user3.getUid()) != null) {
                                        str2 = uid2;
                                    }
                                    setLJII2.add(str2);
                                }
                            }
                        }
                    }
                    AtFriendsViewModel atFriendsViewModel3 = this;
                    if (recentFriendModelLIZIZ != null) {
                        zLJFF = recentFriendModelLIZIZ.hasMore;
                    } else {
                        zLJFF = atFriendsViewModel3.LJFF();
                    }
                    atFriendsViewModel3.LJIJJLI(zLJFF);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.mo.AtFriendsViewModel$queryDefaultFriends$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    CrashlyticsWrapper.log(e.getMessage());
                }
                return new AtFriendsViewModel.Companion.DefaultFriends(arrayList, this.LJFF());
            }
        });
        Intrinsics.checkNotNullExpressionValue(taskCallInBackground, "callInBackground(...)");
        return taskCallInBackground;
    }

    public static List LIZ(List list) {
        if (CollectionUtils.isEmpty(list)) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            IMUser iMUser = (IMUser) it.next();
            if (!arrayList.contains(iMUser) && !Intrinsics.areEqual(iMUser.getUid(), AccountProxyService.userService().getCurUserId())) {
                arrayList.add(iMUser);
            }
        }
        return arrayList;
    }

    public static final void LJIJ(AtFriendsViewModel atFriendsViewModel) {
        Object next;
        ArrayList arrayList = new ArrayList();
        try {
            List<User> users = SummonFriendApi.LIZ().getUsers();
            if (users != null && (!users.isEmpty())) {
                for (User user : users) {
                    if (arrayList.size() < 10) {
                        Iterator<T> it = atFriendsViewModel.LIZIZ().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (Intrinsics.areEqual(((IMUser) next).getUid(), user.getUid())) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        IMUser iMUserConvert = (IMUser) next;
                        if (iMUserConvert != null || (iMUserConvert = C19453610x1.LIZIZ.convert(user)) != null) {
                            arrayList.add(iMUserConvert);
                        }
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.mo.atf1", "seakwor4rec5fri", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        atFriendsViewModel.interactiveUserList.addAll(arrayList);
    }

    public final Task<List<IMUser>> LJIILL(final String keyWord, final List<? extends IMUser> data) {
        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
        Intrinsics.checkNotNullParameter(data, "data");
        Task<List<IMUser>> taskContinueWithTask = Task.callInBackground(new Callable() { // from class: com.ss.android.ugc.aweme.friends.model.AtFriendsViewModel$searchFollow$1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                AtFriendsViewModel atFriendsViewModel = this.this$0;
                List listPlus = CollectionsKt___CollectionsKt.plus((Collection) atFriendsViewModel.LJIILLIIL(atFriendsViewModel.LJIIJ(), keyWord, false), (Iterable) this.this$0.LJIILLIIL(data, keyWord, true));
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listPlus) {
                    if (hashSet.add(((IMUser) obj).getUid())) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }
        }).continueWithTask(new Continuation() { // from class: com.ss.android.ugc.aweme.friends.model.AtFriendsViewModel$searchFollow$2
            @Override // bolts.Continuation
            public final Object then(Task task) {
                List list;
                if (!task.isFaulted() && !task.isCancelled() && (list = (List) task.getResult()) != null) {
                    AtFriendsViewModel atFriendsViewModel = this.this$0;
                    atFriendsViewModel.LJIIL().clear();
                    atFriendsViewModel.LJIIL().addAll(list);
                }
                return task;
            }
        }, Task.UI_THREAD_EXECUTOR);
        Intrinsics.checkNotNullExpressionValue(taskContinueWithTask, "continueWithTask(...)");
        return taskContinueWithTask;
    }

    public final Task<List<IMUser>> LJIIZILJ(final String keyWord, final List<? extends IMUser> data) {
        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
        Intrinsics.checkNotNullParameter(data, "data");
        this.latestSearchKey = keyWord;
        if (!this.hasRequestInteractiveUser) {
            Task taskCallInBackground = Task.callInBackground(new Callable() { // from class: com.ss.android.ugc.aweme.friends.model.AtFriendsViewModel$queryInteractiveFriends$1
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    List<User> list;
                    IMUser iMUserConvert;
                    Object next;
                    String imprId;
                    ArrayList arrayList = new ArrayList();
                    try {
                        RecentFriendModel recentFriendModelLIZIZ = SummonFriendApi.LIZIZ(1, 0L, 20L, false);
                        this.this$0.LJJ();
                        if (recentFriendModelLIZIZ != null && (list = recentFriendModelLIZIZ.users) != null) {
                            AtFriendsViewModel atFriendsViewModel = this.this$0;
                            for (User user : list) {
                                String uid = user.getUid();
                                if (uid != null) {
                                    Lazy<AtFriendLogPbManager> lazy = AtFriendLogPbManager.LIZIZ;
                                    AtFriendLogPbManager atFriendLogPbManagerLIZ = C14SW.LIZ();
                                    LogPbBean logPbBean = recentFriendModelLIZIZ.logPb;
                                    if (logPbBean == null || (imprId = logPbBean.getImprId()) == null) {
                                        imprId = "";
                                    }
                                    atFriendLogPbManagerLIZ.LIZIZ(uid, atFriendsViewModel.LJIIJJI(), imprId);
                                }
                                if (CollectionsKt___CollectionsKt.contains(atFriendsViewModel.LIZJ(), user.getUid())) {
                                    Iterator<T> it = atFriendsViewModel.LIZIZ().iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            next = it.next();
                                            if (Intrinsics.areEqual(((IMUser) next).getUid(), user.getUid())) {
                                                break;
                                            }
                                        } else {
                                            next = null;
                                            break;
                                        }
                                    }
                                    iMUserConvert = (IMUser) next;
                                } else {
                                    iMUserConvert = C19453610x1.LIZIZ.convert(user);
                                }
                                if (iMUserConvert != null) {
                                    arrayList.add(iMUserConvert);
                                }
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.mo.AtFriendsViewModel$queryInteractiveFriends$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        CrashlyticsWrapper.log(e.getMessage());
                    }
                    return arrayList;
                }
            });
            Intrinsics.checkNotNullExpressionValue(taskCallInBackground, "callInBackground(...)");
            Task<List<IMUser>> taskContinueWithTask = taskCallInBackground.continueWithTask(new Continuation() { // from class: com.ss.android.ugc.aweme.friends.model.AtFriendsViewModel$searchKeyWord$1
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    this.this$0.LJJ();
                    if (!task.isCancelled() && !task.isFaulted()) {
                        List list = (List) task.getResult();
                        if (list != null) {
                            this.this$0.LJIIJ().addAll(list);
                        }
                        if (this.this$0.LJIIJ().isEmpty()) {
                            AtFriendsViewModel.LJIJ(this.this$0);
                        }
                    } else {
                        AtFriendsViewModel.LJIJ(this.this$0);
                    }
                    return this.this$0.LJIILL(keyWord, data);
                }
            });
            Intrinsics.checkNotNull(taskContinueWithTask);
            return taskContinueWithTask;
        }
        return LJIILL(keyWord, data);
    }

    public final List<IMUser> LJIILLIIL(List<? extends IMUser> list, String str, boolean z) {
        boolean z2;
        List<IMUser> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) C19453610x1.LIZIZ.searchFollowIMUser(list, str, z));
        String lowerCase = str.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        for (IMUser iMUser : list) {
            String uniqueId = iMUser.getUniqueId();
            if (uniqueId != null && uniqueId.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            String str2 = "";
            if (!z2) {
                String uniqueId2 = iMUser.getUniqueId();
                if (uniqueId2 != null) {
                    str2 = uniqueId2;
                }
                if (!TextUtils.isEmpty(str2)) {
                    String lowerCase2 = str2.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) lowerCase, false, 2, (Object) null)) {
                        iMUser.setSearchType(1);
                        mutableList.add(iMUser);
                    }
                }
            } else {
                String shortId = iMUser.getShortId();
                if (shortId != null) {
                    str2 = shortId;
                }
                if (!TextUtils.isEmpty(str2)) {
                    String lowerCase3 = str2.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                    if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) lowerCase, false, 2, (Object) null)) {
                        iMUser.setSearchType(1);
                        mutableList.add(iMUser);
                    }
                }
            }
        }
        if (this.fiteSameUid) {
            List listLIZ = LIZ(mutableList);
            mutableList.clear();
            mutableList.addAll(listLIZ);
        }
        return mutableList;
    }
}
