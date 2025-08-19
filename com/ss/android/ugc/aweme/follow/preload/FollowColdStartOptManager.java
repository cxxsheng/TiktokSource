package com.ss.android.ugc.aweme.follow.preload;

import X.C1021110cZO;
import X.C10W6;
import X.C156300c2;
import X.C20217013wr;
import X.C20217113ws;
import X.C202377140m;
import X.C3109012i;
import X.C556160Lkp;
import Y.AComparatorS78S0000000_25;
import Y.AComparatorS90S0000000_40;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.JsonAggregationOptAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.follow.experiment.data.FollowFeedColdStartOptConfig;
import com.ss.android.ugc.aweme.follow.preload.FollowColdStartOptManager;
import com.ss.android.ugc.aweme.follow.preload.hitrate.FollowFeedColdStartAnalysisReporter;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FollowColdStartOptManager {
    public static final boolean LIZJ;
    public static CacheItem[] LIZLLL;
    public static final FollowColdStartOptManager LIZ = new FollowColdStartOptManager();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(496));
    public static Map<String, Aweme> LJ = new LinkedHashMap();

    /* loaded from: classes21.dex */
    public static final class CacheItem {
        public final String aid;
        public final long createTime;
        public final FollowFeed item;

        public final CacheItem copy(String aid, long j, FollowFeed followFeed) {
            Intrinsics.checkNotNullParameter(aid, "aid");
            return new CacheItem(aid, j, followFeed);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CacheItem)) {
                return false;
            }
            CacheItem cacheItem = (CacheItem) obj;
            return Intrinsics.areEqual(this.aid, cacheItem.aid) && this.createTime == cacheItem.createTime && Intrinsics.areEqual(this.item, cacheItem.item);
        }

        public int hashCode() {
            int iHashCode = this.aid.hashCode() * 31;
            long j = this.createTime;
            int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
            FollowFeed followFeed = this.item;
            return i + (followFeed == null ? 0 : followFeed.hashCode());
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CacheItem(aid=");
            sb.append(this.aid);
            sb.append(", createTime=");
            sb.append(this.createTime);
            sb.append(", item=");
            sb.append(this.item);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getAid() {
            return this.aid;
        }

        public final long getCreateTime() {
            return this.createTime;
        }

        public final FollowFeed getItem() {
            return this.item;
        }

        public CacheItem(String aid, long j, FollowFeed followFeed) {
            Intrinsics.checkNotNullParameter(aid, "aid");
            this.aid = aid;
            this.createTime = j;
            this.item = followFeed;
        }
    }

    public static final class CacheItemV2 {
        public final String aids;
        public final String times;

        private Object[] getObjects() {
            return new Object[]{this.aids, this.times};
        }

        public final CacheItemV2 copy(String aids, String times) {
            Intrinsics.checkNotNullParameter(aids, "aids");
            Intrinsics.checkNotNullParameter(times, "times");
            return new CacheItemV2(aids, times);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof CacheItemV2) {
                return CheckNpe.checkEqual(((CacheItemV2) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("FollowColdStartOptManager$CacheItemV2:%s,%s", getObjects());
        }

        public final String getAids() {
            return this.aids;
        }

        public final String getTimes() {
            return this.times;
        }

        public CacheItemV2() {
            this("", "");
        }

        public CacheItemV2(String aids, String times) {
            Intrinsics.checkNotNullParameter(aids, "aids");
            Intrinsics.checkNotNullParameter(times, "times");
            this.aids = aids;
            this.times = times;
        }
    }

    public static Keva LJI() {
        return (Keva) LIZIZ.getValue();
    }

    public static String LIZJ() {
        String uid;
        StringBuilder sb = StringBuilderCache.get();
        User userLIZJ = C10W6.LIZJ();
        if (userLIZJ == null || (uid = userLIZJ.getUid()) == null) {
            uid = "";
        }
        sb.append(uid);
        sb.append("_cold_start_last_time");
        return StringBuilderCache.release(sb);
    }

    public static String LIZLLL() {
        String uid;
        StringBuilder sb = StringBuilderCache.get();
        User userLIZJ = C10W6.LIZJ();
        if (userLIZJ == null || (uid = userLIZJ.getUid()) == null) {
            uid = "";
        }
        sb.append(uid);
        sb.append("_cold_start_opt_cache_aweme");
        return StringBuilderCache.release(sb);
    }

    public static String LJ() {
        String uid;
        StringBuilder sb = StringBuilderCache.get();
        User userLIZJ = C10W6.LIZJ();
        if (userLIZJ == null || (uid = userLIZJ.getUid()) == null) {
            uid = "";
        }
        sb.append(uid);
        sb.append("_cold_start_opt_cache_v2");
        return StringBuilderCache.release(sb);
    }

    public static String LJFF() {
        String uid;
        StringBuilder sb = StringBuilderCache.get();
        User userLIZJ = C10W6.LIZJ();
        if (userLIZJ == null || (uid = userLIZJ.getUid()) == null) {
            uid = "";
        }
        sb.append(uid);
        sb.append("_cold_start_opt_cache_time");
        return StringBuilderCache.release(sb);
    }

    public static void LIZ() {
        LJIIJ(null, "");
        LJI().storeLong(LJFF(), 0L);
        LJ.clear();
        LJI().storeString(LIZLLL(), "");
    }

    public static boolean LJIIIIZZ() {
        if (System.currentTimeMillis() - LJI().getLong(LJFF(), 0L) < C20217113ws.LIZ.LIZ() * 86400000) {
            return true;
        }
        return false;
    }

    static {
        CacheItem[] cacheItemArr;
        AccountProxyService.userService().addUserChangeListener(new IAccountUserService.IAccountUserChangeListener() { // from class: X.0iIt
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "FollowColdStartOptManager";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                FollowColdStartOptManager.LIZ.getClass();
                FollowColdStartOptManager.LIZ();
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                FollowColdStartOptManager.LIZ.getClass();
                FollowColdStartOptManager.LIZ();
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                FollowColdStartOptManager.LIZ.getClass();
                FollowColdStartOptManager.LIZ();
            }
        });
        if (C202377140m.LJIIL) {
            C556160Lkp.LIZ.LJJIII(new Observer() { // from class: X.0jJF
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    final FollowStatus followStatus = (FollowStatus) obj;
                    if (followStatus.getFollowStatus() == 0) {
                        ALog.d("FollowColdStartOpt", "check unfollow");
                        ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.0jfr
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                String aid;
                                String authorUid;
                                FollowFeed item;
                                Aweme aweme;
                                FollowColdStartOptManager.LIZ.getClass();
                                FollowColdStartOptManager.CacheItem[] cacheItemArrLJIIIZ = FollowColdStartOptManager.LJIIIZ();
                                if (cacheItemArrLJIIIZ != null) {
                                    FollowStatus followStatus2 = followStatus;
                                    ArrayList arrayList = new ArrayList();
                                    for (FollowColdStartOptManager.CacheItem cacheItem : cacheItemArrLJIIIZ) {
                                        if (cacheItem != null && (item = cacheItem.getItem()) != null && (aweme = item.getAweme()) != null) {
                                            authorUid = aweme.getAuthorUid();
                                        } else {
                                            authorUid = null;
                                        }
                                        if (Intrinsics.areEqual(authorUid, followStatus2.getUserId())) {
                                            arrayList.add(cacheItem);
                                        }
                                    }
                                    Iterator it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        FollowColdStartOptManager.CacheItem cacheItem2 = (FollowColdStartOptManager.CacheItem) it.next();
                                        if (cacheItem2 != null && (aid = cacheItem2.getAid()) != null) {
                                            FollowColdStartOptManager.LIZ.getClass();
                                            ThreadPoolHelper.getIOExecutor().submit(new RunnableC1294210jfs(true, aid));
                                        }
                                    }
                                }
                            }
                        });
                    }
                }
            });
        }
        boolean z = false;
        boolean z2 = true;
        if (!JsonAggregationOptAB.LIZ() || (cacheItemArr = LIZLLL) == null || cacheItemArr.length == 0) {
            String string = LJI().getString(LJ(), "");
            if (string != null && string.length() > 0) {
                z = true;
            }
            z2 = z;
        }
        LIZJ = z2;
        if (C3109012i.LIZ) {
            ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.01nD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FollowColdStartOptManager.LIZ.getClass();
                    try {
                        Object objFromJson = GsonProtectorUtils.fromJson(GsonUtil.getGson(), FollowColdStartOptManager.LJI().getString(FollowColdStartOptManager.LIZLLL(), ""), new TypeToken<Map<String, Aweme>>() { // from class: X.01nC
                        }.getType());
                        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                        FollowColdStartOptManager.LJ = (Map) objFromJson;
                    } catch (JsonSyntaxException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fo.pre1.FollowColdStartOptManager$3", "ru", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public static CacheItem[] LJIIIZ() {
        CacheItem[] cacheItemArr;
        if (JsonAggregationOptAB.LIZ() && (cacheItemArr = LIZLLL) != null) {
            return cacheItemArr;
        }
        String string = LJI().getString(LJ(), "");
        if (C156300c2.LIZ) {
            if (string != null && string.length() > 0) {
                LIZLLL = (CacheItem[]) GsonUtil.fromJson(string, CacheItem[].class);
            } else {
                LIZLLL = null;
            }
            return LIZLLL;
        }
        if (string == null || string.length() <= 0) {
            return null;
        }
        return (CacheItem[]) GsonUtil.fromJson(string, CacheItem[].class);
    }

    public static void LIZIZ(String str) {
        CacheItem[] cacheItemArrLJIIIZ = LJIIIZ();
        if (cacheItemArrLJIIIZ != null) {
            List<CacheItem> listFilterNotNull = ArraysKt___ArraysKt.filterNotNull(cacheItemArrLJIIIZ);
            int i = 0;
            if (listFilterNotNull != null && (!listFilterNotNull.isEmpty())) {
                CacheItem[] cacheItemArr = new CacheItem[listFilterNotNull.size() - 1];
                for (CacheItem cacheItem : listFilterNotNull) {
                    if (i == listFilterNotNull.size() - 1 && !Intrinsics.areEqual(((CacheItem) listFilterNotNull.get(i)).getAid(), str)) {
                        CrashlyticsWrapper.log("FollowColdStartOpt", "cant find the cache aid!");
                        return;
                    } else if (!Intrinsics.areEqual(str, cacheItem.getAid())) {
                        cacheItemArr[i] = cacheItem;
                        i++;
                    }
                }
                String json = GsonUtil.toJson(cacheItemArr);
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                LJIIJ(cacheItemArr, json);
            }
        }
    }

    public static List LJII(boolean z) throws Exception {
        int size;
        int maxCacheCount;
        ArrayList arrayList = new ArrayList();
        if (LJIIIIZZ()) {
            try {
                CacheItem[] cacheItemArrLJIIIZ = LJIIIZ();
                if (cacheItemArrLJIIIZ != null) {
                    List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) ArraysKt___ArraysKt.filterNotNull(cacheItemArrLJIIIZ));
                    if (C202377140m.LJFF) {
                        if (mutableList.size() > 1) {
                            CollectionsKt__MutableCollectionsJVMKt.sortWith(mutableList, new AComparatorS90S0000000_40(1));
                        }
                    } else if (mutableList.size() > 1) {
                        CollectionsKt__MutableCollectionsJVMKt.sortWith(mutableList, new AComparatorS78S0000000_25(60));
                    }
                    if (z) {
                        int size2 = mutableList.size();
                        FollowFeedColdStartOptConfig followFeedColdStartOptConfig = C20217013wr.LIZ;
                        if (followFeedColdStartOptConfig != null) {
                            maxCacheCount = followFeedColdStartOptConfig.getMaxCacheCount();
                        } else {
                            maxCacheCount = 6;
                        }
                        size = Math.min(size2, maxCacheCount);
                    } else {
                        size = mutableList.size();
                    }
                    for (int i = 0; i < size; i++) {
                        arrayList.add(mutableList.get(i));
                    }
                } else {
                    throw new Exception("isCacheValid() but loadColdStartOptCache() is null");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fo.pre1.fol17", "gvalca", "java/lang/Exception", ProfileManager.VERSION);
                C1021110cZO.LIZ(0, "get_cache_aid_error", null);
                return arrayList;
            }
        } else {
            FollowFeedColdStartAnalysisReporter.LIZ(2);
        }
        return arrayList;
    }

    public static void LJIIJ(CacheItem[] cacheItemArr, String str) {
        if (JsonAggregationOptAB.LIZ()) {
            LIZLLL = cacheItemArr;
        }
        LJI().storeString(LJ(), str);
    }
}
