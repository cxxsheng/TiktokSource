package com.ss.android.ugc.aweme.im.sdk.topk;

import O.O;
import X.C556801zX;
import X.C559630LqQ;
import X.C568800MCl;
import Y.AConsumerS123S0100000_36;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.im.infra.utils.IMExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImTopKFriendConfigSettings;
import com.ss.android.ugc.aweme.im.sdk.topk.TopKFriendsManager;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class TopKFriendsManager {
    public static final Lazy LIZ = IMExtKt.LJIIIZ(AFLambdaS334S0000000_36.get$arr$(728));
    public static final Lazy LIZIZ = IMExtKt.LJIIIZ(AFLambdaS334S0000000_36.get$arr$(727));
    public static TopKFriendListData LIZJ;
    public static Disposable LIZLLL;
    public static boolean LJ;
    public static final BehaviorSubject<Object> LJFF;
    public static final C556801zX LJI;

    public static final class TopKFriendListData {
        public static final Lazy<Long> LJIIIIZZ = IMExtKt.LJIIIZ(AFLambdaS334S0000000_36.get$arr$(726));

        @SerializedName("query_topk")
        public Integer LIZ;

        @SerializedName("topk_friend_sec_list")
        public CopyOnWriteArraySet<String> LIZIZ;

        @SerializedName("query_topPeoplek")
        public Integer LIZJ;

        @SerializedName("topk_people_sec_list")
        public CopyOnWriteArraySet<String> LIZLLL;

        @SerializedName("query_time")
        public Long LJ;

        @SerializedName("error_count")
        public int LJFF;

        @SerializedName("max_error_count")
        public int LJI = 4;

        @SerializedName("interval_time_when_error")
        public long LJII = 10800000;

        public final int LIZ() {
            return this.LJFF;
        }

        public final int LIZIZ() {
            return this.LJI;
        }

        public final Long LIZJ() {
            return this.LJ;
        }

        public final Integer LIZLLL() {
            return this.LIZ;
        }

        public final CopyOnWriteArraySet<String> LJ() {
            return this.LIZIZ;
        }

        public final CopyOnWriteArraySet<String> LJFF() {
            return this.LIZLLL;
        }

        public final Integer LJI() {
            return this.LIZJ;
        }

        public final boolean LJII() {
            long jLongValue;
            if (this.LJFF > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Long l = this.LJ;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                if (jCurrentTimeMillis - jLongValue < this.LJII) {
                    return true;
                }
                return false;
            }
            return false;
        }

        public final boolean LJIIIIZZ() {
            long jLongValue;
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l = this.LJ;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            if (jCurrentTimeMillis - jLongValue < LJIIIIZZ.getValue().longValue() && this.LJFF <= 0) {
                return true;
            }
            return false;
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TopKFriendListData(topK=");
            sb.append(this.LIZ);
            sb.append(", topKFriendSecList=");
            sb.append(this.LIZIZ);
            sb.append(", topPeopleK=");
            sb.append(this.LIZJ);
            sb.append(", topKPeopleSecList=");
            sb.append(this.LIZLLL);
            sb.append(", queryTime=");
            sb.append(this.LJ);
            sb.append(", errorCount=");
            sb.append(this.LJFF);
            sb.append(", maxErrorCount=");
            sb.append(this.LJI);
            sb.append(", intervalTimeWhenError=");
            sb.append(this.LJII);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final void LJIIIZ(int i) {
            this.LJFF = i;
        }

        public final void LJIIJ(Long l) {
            this.LJ = l;
        }

        public final void LJIIJJI(Integer num) {
            this.LIZ = num;
        }

        public final void LJIIL(CopyOnWriteArraySet<String> copyOnWriteArraySet) {
            this.LIZIZ = copyOnWriteArraySet;
        }

        public final void LJIILIIL(CopyOnWriteArraySet<String> copyOnWriteArraySet) {
            this.LIZLLL = copyOnWriteArraySet;
        }

        public final void LJIILJJIL(Integer num) {
            this.LIZJ = num;
        }
    }

    public static int LIZLLL() {
        return ((Number) LIZIZ.getValue()).intValue();
    }

    public static int LJ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    public static Keva LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("im_topk_friend_frequency_control_name");
        sb.append(PlatformAbility.LIZIZ.getAccount().getCurUserId());
        return Keva.getRepo(StringBuilderCache.release(sb));
    }

    public static Set LIZIZ() {
        LJI.LIZ("getTopFriendList", false);
        TopKFriendListData topKFriendListData = LIZJ;
        if (topKFriendListData != null) {
            return topKFriendListData.LJ();
        }
        return null;
    }

    public static void LJFF() {
        ImTopKFriendConfigSettings.LIZ.getClass();
        if (!ImTopKFriendConfigSettings.LIZ()) {
            return;
        }
        LIZJ = null;
        Task.call(new Callable() { // from class: X.0Lkt
            @Override // java.util.concurrent.Callable
            public final Object call() {
                TopKFriendsManager.LJI.LIZ("initData", true);
                return Unit.INSTANCE;
            }
        }, ImThreadManager.LJFF());
    }

    static {
        BehaviorSubject<Object> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        LJFF = behaviorSubjectCreate;
        LJI = new C556801zX("TopKFriendsManager", AFLambdaS310S0000000_13.get$arr$(337));
    }

    public static void LJIIIIZZ() {
        Integer numLIZLLL;
        Integer numLJI;
        long jLongValue;
        Long lLIZJ;
        if (C568800MCl.LJ() && PlatformAbility.LIZIZ.getAccount().hasInitialized()) {
            ImTopKFriendConfigSettings.LIZ.getClass();
            if (!ImTopKFriendConfigSettings.LIZ()) {
                return;
            }
            if (LJ) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                TopKFriendListData topKFriendListData = LIZJ;
                if (topKFriendListData != null && (lLIZJ = topKFriendListData.LIZJ()) != null) {
                    jLongValue = lLIZJ.longValue();
                } else {
                    jLongValue = 0;
                }
                if (jCurrentTimeMillis - jLongValue < 7000) {
                    return;
                }
            }
            TopKFriendListData topKFriendListData2 = LIZJ;
            Boolean boolValueOf = null;
            if (topKFriendListData2 != null) {
                numLIZLLL = topKFriendListData2.LIZLLL();
            } else {
                numLIZLLL = null;
            }
            TopKFriendListData topKFriendListData3 = LIZJ;
            if (topKFriendListData3 != null) {
                numLJI = topKFriendListData3.LJI();
            } else {
                numLJI = null;
            }
            TopKFriendListData topKFriendListData4 = LIZJ;
            if (topKFriendListData4 != null && topKFriendListData4.LJII()) {
                return;
            }
            TopKFriendListData topKFriendListData5 = LIZJ;
            if (topKFriendListData5 != null) {
                boolValueOf = Boolean.valueOf(topKFriendListData5.LJIIIIZZ());
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FriendsTopKManager");
            sb.append(" topk ");
            sb.append(LJ());
            sb.append(" topPeoplek ");
            sb.append(LIZLLL());
            IMLog.i(StringBuilderCache.release(sb));
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                int iLJ = LJ();
                if (numLIZLLL != null && numLIZLLL.intValue() == iLJ) {
                    int iLIZLLL = LIZLLL();
                    if ((numLJI == null || numLJI.intValue() != iLIZLLL) && LIZLLL() != 0) {
                        if (numLJI != null && numLJI.intValue() > 0) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
            }
            LJ = true;
            Disposable disposable = LIZLLL;
            if (disposable != null) {
                disposable.dispose();
            }
            LIZLLL = CommonNetApiUtil.LIZ.getTopKFriendList(LJ(), LIZLLL()).subscribeOn(ImThreadManager.LIZLLL()).observeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS123S0100000_36((Function1) AFLambdaS394S0000000_36.get$arr$(140), 75), new AConsumerS123S0100000_36((Function1) AFLambdaS394S0000000_36.get$arr$(141), 75));
        }
    }

    public static int LIZJ(String str) {
        CopyOnWriteArraySet<String> copyOnWriteArraySetLJ;
        ImTopKFriendConfigSettings.LIZ.getClass();
        if (!ImTopKFriendConfigSettings.LIZ() || str == null || str.length() == 0) {
            return -1;
        }
        LJI.LIZ("initData", false);
        TopKFriendListData topKFriendListData = LIZJ;
        if (topKFriendListData == null || (copyOnWriteArraySetLJ = topKFriendListData.LJ()) == null) {
            return -1;
        }
        return CollectionsKt___CollectionsKt.indexOf(copyOnWriteArraySetLJ, str);
    }

    public static boolean LJI(int i, String str) {
        CopyOnWriteArraySet<String> copyOnWriteArraySetLJ;
        int iIndexOf;
        ImTopKFriendConfigSettings.LIZ.getClass();
        if (!ImTopKFriendConfigSettings.LIZ()) {
            return false;
        }
        LJI.LIZ("initData", false);
        TopKFriendListData topKFriendListData = LIZJ;
        if (topKFriendListData == null || (copyOnWriteArraySetLJ = topKFriendListData.LJ()) == null || (iIndexOf = CollectionsKt___CollectionsKt.indexOf(copyOnWriteArraySetLJ, str)) < 0 || iIndexOf > i - 1) {
            return false;
        }
        return true;
    }

    public static void LJII(int i, Set set, Set set2) {
        String strLJIIJJI;
        if (LIZJ == null) {
            LIZJ = new TopKFriendListData();
        }
        TopKFriendListData topKFriendListData = LIZJ;
        if (topKFriendListData != null) {
            topKFriendListData.LJIILJJIL(Integer.valueOf(LIZLLL()));
            topKFriendListData.LJIIJJI(Integer.valueOf(LJ()));
            topKFriendListData.LJIIJ(Long.valueOf(System.currentTimeMillis()));
            if (i == -1) {
                if (topKFriendListData.LIZ() >= topKFriendListData.LIZIZ()) {
                    topKFriendListData.LJIIIZ(0);
                } else {
                    topKFriendListData.LJIIIZ(topKFriendListData.LIZ() + 1);
                }
            } else {
                topKFriendListData.LJIIIZ(0);
                if (topKFriendListData.LJ() == null) {
                    topKFriendListData.LJIIL(new CopyOnWriteArraySet<>());
                }
                if (topKFriendListData.LJFF() == null) {
                    topKFriendListData.LJIILIIL(new CopyOnWriteArraySet<>());
                }
                if (set != null && (!set.isEmpty())) {
                    CopyOnWriteArraySet<String> copyOnWriteArraySetLJ = topKFriendListData.LJ();
                    if (copyOnWriteArraySetLJ != null) {
                        copyOnWriteArraySetLJ.clear();
                    }
                    CopyOnWriteArraySet<String> copyOnWriteArraySetLJ2 = topKFriendListData.LJ();
                    if (copyOnWriteArraySetLJ2 != null) {
                        copyOnWriteArraySetLJ2.addAll(set);
                    }
                }
                if (set2 != null && (!set2.isEmpty())) {
                    CopyOnWriteArraySet<String> copyOnWriteArraySetLJFF = topKFriendListData.LJFF();
                    if (copyOnWriteArraySetLJFF != null) {
                        copyOnWriteArraySetLJFF.clear();
                    }
                    CopyOnWriteArraySet<String> copyOnWriteArraySetLJFF2 = topKFriendListData.LJFF();
                    if (copyOnWriteArraySetLJFF2 != null) {
                        copyOnWriteArraySetLJFF2.addAll(set2);
                    }
                }
            }
        }
        try {
            strLJIIJJI = GsonUtil.LJIIJJI(LIZJ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.top39.top40", "sav6d", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJI(th, false, false, 14);
            strLJIIJJI = "";
        }
        IMLog.i(O.C("save string ", strLJIIJJI));
        Keva kevaLIZ = LIZ();
        if (kevaLIZ != null) {
            kevaLIZ.storeString("im_topk_friend_data_key", strLJIIJJI);
        }
    }
}
