package com.ss.android.ugc.aweme.im.sdk.relations.core.fetch;

import X.C0FF8;
import X.C0FQE;
import X.C0FS6;
import X.C1297560jlH;
import X.C1740710vI2;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1842020xvR;
import X.C1849480y7T;
import X.C1849640y7j;
import X.C1849660y7l;
import X.C194974119t;
import X.C20446214sj;
import X.C568800MCl;
import X.InterfaceC2247141Cqb;
import Y.ACallableS129S0200000_36;
import Y.AContinuationS316S0200000_36;
import android.text.TextUtils;
import android.text.format.DateUtils;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.utils.ListUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.def.RelationFetchScene;
import com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.model.RelationFetchResponse;
import com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.model.RelationFetchResult;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS161S1100000_36;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes31.dex */
public final class RelationFetchManager implements InterfaceC2247141Cqb {
    public static final RelationFetchManager a;
    public static final Lazy b;
    public static volatile boolean c;
    public static volatile boolean d;
    public static final Lazy e;
    public static final Lazy f;
    public static C1849480y7T g;
    public static int h;

    @Override // X.InterfaceC2247141Cqb
    public final void onAppEnterBackGround() {
    }

    @Override // X.InterfaceC2247141Cqb
    public final void onMainActivityResumed() {
    }

    public static List LJIIIIZZ() {
        return (List) f.getValue();
    }

    public static long LJI() {
        Long lLIZ;
        C1849480y7T c1849480y7TLJII = LJII();
        if (c1849480y7TLJII != null && (lLIZ = c1849480y7TLJII.LIZ()) != null) {
            return lLIZ.longValue();
        }
        return 0L;
    }

    public static void LIZIZ() {
        C194974119t.LJIILLIIL().getClass();
        IMLog.i("IMUserDao", "clear");
        C20446214sj.LIZLLL().LIZ("SIMPLE_USER", null, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("老链路 clearIMUserDao, uid=");
        sb.append(PlatformAbility.LIZIZ.getAccount().getCurUserId());
        C0FS6.LJFF(StringBuilderCache.release(sb));
    }

    public final void LJIILIIL() {
        if (C1754050vdY.LJ().LIZ.getInt("current_share_sort_fetch_count", -1) != -1 && !DateUtils.isToday(C1754050vdY.LJ().LIZ.getLong("last_share_sort_fetch_time", Long.MAX_VALUE))) {
            LJIIJJI("currentShareSortFetchCount refresh");
            C1754050vdY.LJ().LIZ.storeInt("current_share_sort_fetch_count", -1);
        }
    }

    static {
        RelationFetchManager relationFetchManager = new RelationFetchManager();
        a = relationFetchManager;
        b = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(657));
        e = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(656));
        f = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(658));
        EventBusWrapper.register(relationFetchManager);
        IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
        if (proxy != null) {
            proxy.registerAppStateCallback(relationFetchManager);
        }
    }

    public static C1849480y7T LJII() {
        String strLIZIZ;
        C1849480y7T c1849480y7T;
        String strLIZIZ2;
        List<C1842020xvR> listLIZJ;
        C1849480y7T c1849480y7T2 = g;
        if (c1849480y7T2 == null || !Intrinsics.areEqual(c1849480y7T2.LIZIZ(), C568800MCl.LIZJ())) {
            g = C1754050vdY.LJ().LJJJJI();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getShareRelationList:");
            C1849480y7T c1849480y7T3 = g;
            Integer numValueOf = null;
            if (c1849480y7T3 != null) {
                strLIZIZ = c1849480y7T3.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            sb.append(strLIZIZ);
            sb.append(", ");
            sb.append(C568800MCl.LIZJ());
            sb.append(", size=");
            C1849480y7T c1849480y7T4 = g;
            if (c1849480y7T4 != null && (listLIZJ = c1849480y7T4.LIZJ()) != null) {
                numValueOf = Integer.valueOf(listLIZJ.size());
            }
            sb.append(numValueOf);
            IMLog.i("RelationFetchManager", StringBuilderCache.release(sb));
            C1849480y7T c1849480y7T5 = g;
            if ((c1849480y7T5 == null || (strLIZIZ2 = c1849480y7T5.LIZIZ()) == null || strLIZIZ2.length() == 0) && (c1849480y7T = g) != null) {
                c1849480y7T.LJ(C568800MCl.LIZJ());
            }
        }
        return g;
    }

    public final boolean LJIIJ() {
        boolean z;
        if (System.currentTimeMillis() - C1754050vdY.LJ().LIZ.getLong("last_share_sort_fetch_time", Long.MAX_VALUE) >= 3600000) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("====> interval time is ok ： ");
        sb.append(z);
        sb.append(",count = ");
        sb.append(C1754050vdY.LJ().LIZ.getInt("current_share_sort_fetch_count", -1));
        LJIIJJI(StringBuilderCache.release(sb));
        if (z && C1754050vdY.LJ().LIZ.getInt("current_share_sort_fetch_count", -1) < 2) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2247141Cqb
    public final void onAppEnterForeground() {
        LJIIJJI("====> onAppEnterForeground");
        RelationFetchManager relationFetchManager = a;
        RelationFetchScene relationFetchScene = RelationFetchScene.SHARETAB_INFO;
        BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.RelationFetchManager$signalFromForeground$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        };
        relationFetchManager.getClass();
        if (!PlatformAbility.LIZIZ.getTeen().isChildrenMode()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetchShareSortAsync [");
            sb.append(relationFetchScene);
            sb.append("] start:");
            relationFetchManager.LJIIJJI(StringBuilderCache.release(sb));
            ImTask.callInBackground("RelationFetchManager_fetchShareSortAsync", new ACallableS129S0200000_36(relationFetchScene, bDNetworkTagContextProviderAdapter, 8));
        }
    }

    public final void LJIIJJI(String str) {
        IMLog.i("RelationFetchManager", str);
    }

    public final void LJIIL(RelationFetchResult relationFetchResult) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("error", 4);
        linkedHashMap.put("error_stack", relationFetchResult.toString());
        C568800MCl.LJIIJ("spotlight_relation_load_error_new", linkedHashMap);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("monitorDBEmptyError: errorStack=");
        sb.append(relationFetchResult);
        LJIIJJI(StringBuilderCache.release(sb));
    }

    public final void LJ(RelationFetchScene relationFetchScene) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enqueueFetchTaskByNetwork: ");
        sb.append(relationFetchScene);
        LJIIJJI(StringBuilderCache.release(sb));
        synchronized (LJIIIIZZ()) {
            a.getClass();
            if (!LJIIIIZZ().contains(relationFetchScene)) {
                List listLJIIIIZZ = LJIIIIZZ();
                RelationFetchScene relationFetchScene2 = RelationFetchScene.COLDUP_FULL;
                if (!listLJIIIIZZ.contains(relationFetchScene2)) {
                    if (relationFetchScene == relationFetchScene2) {
                        LJIIIIZZ().clear();
                        LJIIIIZZ().add(relationFetchScene);
                    } else {
                        LJIIIIZZ().add(relationFetchScene);
                    }
                }
            }
        }
    }

    public final boolean LIZ(RelationFetchScene relationFetchScene) {
        long j;
        int i = C1849640y7j.LIZ[relationFetchScene.ordinal()];
        boolean z = true;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            j = Long.MAX_VALUE;
                        } else {
                            j = C1754050vdY.LJ().LIZ.getLong("last_relation_loader_diff_fetch_time", 0L);
                        }
                    } else {
                        j = C1754050vdY.LJ().LIZ.getLong("last_relation_font_diff_fetch_time", 0L);
                    }
                } else {
                    j = C1754050vdY.LJ().LIZ.getLong("last_relation_ws_diff_fetch_time", 0L);
                }
            } else {
                j = C1754050vdY.LJ().LIZ.getLong("last_relation_cold_up_diff_fetch_time", 0L);
            }
        } else {
            j = C1754050vdY.LJ().LIZ.getLong("last_relation_full_fetch_time", 0L);
        }
        long jLIZ = ((C1849660y7l) b.getValue()).LIZ(relationFetchScene);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - j < 1000 * jLIZ) {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkFrequencyByFetchScene [");
        sb.append(relationFetchScene);
        sb.append("] ");
        sb.append(z);
        sb.append(": [");
        sb.append(jCurrentTimeMillis);
        sb.append(", ");
        sb.append(j);
        sb.append(", ");
        sb.append(jLIZ);
        sb.append("] ");
        LJIIJJI(StringBuilderCache.release(sb));
        return z;
    }

    @Subscribe
    public final void onEvent(C1297560jlH c1297560jlH) {
        if (C568800MCl.LJ()) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (!platformAbility.getTeen().isChildrenMode()) {
                RelationFetchManager relationFetchManager = a;
                relationFetchManager.getClass();
                RelationFetchScene relationFetchScene = null;
                if (platformAbility.getNetwork().LJIIJJI(C1740710vI2.LIZJ()) && this != null) {
                    synchronized (LJIIIIZZ()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("bookNextFetchTask task=");
                        sb.append(LJIIIIZZ());
                        relationFetchManager.LJIIJJI(StringBuilderCache.release(sb));
                        if (!LJIIIIZZ().isEmpty()) {
                            List listLJIIIIZZ = LJIIIIZZ();
                            relationFetchScene = RelationFetchScene.COLDUP_FULL;
                            if (!listLJIIIIZZ.contains(relationFetchScene)) {
                                List listLJIIIIZZ2 = LJIIIIZZ();
                                relationFetchScene = RelationFetchScene.COLDUP_DIFF;
                                if (!listLJIIIIZZ2.contains(relationFetchScene)) {
                                    relationFetchScene = (RelationFetchScene) LJIIIIZZ().get(0);
                                }
                            }
                        }
                        LJIIIIZZ().clear();
                    }
                    if (relationFetchScene != null) {
                        LJFF(relationFetchManager, relationFetchScene, false, new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.RelationFetchManager$bookNextFetchTaskByNetwork$2$1
                            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                            public final int triggerType() {
                                return 0;
                            }
                        }, 6);
                    }
                }
            }
        }
    }

    public static void LJIILL(RelationFetchScene relationFetchScene, long j) {
        int i = C1849640y7j.LIZ[relationFetchScene.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            C1754050vdY.LJ().LIZ.storeLong("last_relation_loader_diff_fetch_time", j);
                            return;
                        }
                        return;
                    }
                    C1754050vdY.LJ().LIZ.storeLong("last_relation_font_diff_fetch_time", j);
                    return;
                }
                C1754050vdY.LJ().LIZ.storeLong("last_relation_ws_diff_fetch_time", j);
                return;
            }
            C1754050vdY.LJ().LIZ.storeLong("last_relation_cold_up_diff_fetch_time", j);
            return;
        }
        C1754050vdY.LJ().LIZ.storeLong("last_relation_full_fetch_time", j);
    }

    public final void LJIILJJIL(long j, RelationFetchResponse relationFetchResponse) {
        List<C1842020xvR> sortedInfo;
        String str;
        BaseResponse.ServerTimeExtra serverTimeExtra;
        List<C1842020xvR> sortedInfo2;
        String strLJIIJJI;
        String str2;
        Long lLIZ;
        BaseResponse.ServerTimeExtra serverTimeExtra2;
        Integer numValueOf = null;
        if (j != C568800MCl.LIZLLL()) {
            IMModuleTag iMModuleTag = IMModuleTag.ERROR;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request spotlight/relation: saveShareRelationList uid not match requestUid=");
            sb.append(j);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return;
        }
        if (relationFetchResponse != null) {
            sortedInfo = relationFetchResponse.getSortedInfo();
        } else {
            sortedInfo = null;
        }
        if (!ListUtils.isEmpty(sortedInfo)) {
            int abnormalSorted = -1;
            if ((C1754050vdY.LJ().LIZ.getInt("last_share_sort_result_correct", -1) == 0 || C1754050vdY.LJ().LIZ.getInt("last_share_sort_result_correct", -1) == -1) && relationFetchResponse != null && relationFetchResponse.getAbnormalSorted() == 1) {
                g = null;
                C1754050vdY.LJ().LIZ.storeInt("last_share_sort_result_correct", relationFetchResponse.getAbnormalSorted());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("request spotlight/relation: This result is incorrect, use the last result ===> ");
                sb2.append(relationFetchResponse.getAbnormalSorted());
                LJIIJJI(StringBuilderCache.release(sb2));
                return;
            }
            C1849480y7T c1849480y7T = new C1849480y7T();
            g = c1849480y7T;
            if (relationFetchResponse != null) {
                sortedInfo2 = relationFetchResponse.getSortedInfo();
            } else {
                sortedInfo2 = null;
            }
            c1849480y7T.LJFF(sortedInfo2);
            C1849480y7T c1849480y7T2 = g;
            if (c1849480y7T2 != null) {
                c1849480y7T2.LIZLLL(Long.valueOf(System.currentTimeMillis()));
            }
            C1849480y7T c1849480y7T3 = g;
            if (c1849480y7T3 != null) {
                c1849480y7T3.LJ(C568800MCl.LIZJ());
            }
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            C1849480y7T c1849480y7T4 = g;
            c1754050vdYLJ.getClass();
            try {
                strLJIIJJI = GsonUtil.LJIIJJI(c1849480y7T4);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.ut.ims", "sashrel1li", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.e("setShareRelationList", e2.getMessage());
                strLJIIJJI = null;
            }
            if (!TextUtils.isEmpty(strLJIIJJI)) {
                c1754050vdYLJ.LIZ.storeString("share_relation_list", strLJIIJJI);
            }
            C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
            if (relationFetchResponse != null) {
                abnormalSorted = relationFetchResponse.getAbnormalSorted();
            }
            c1754050vdYLJ2.LIZ.storeInt("last_share_sort_result_correct", abnormalSorted);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("request spotlight/relation: logId = ");
            if (relationFetchResponse != null && (serverTimeExtra2 = relationFetchResponse.extra) != null) {
                str2 = serverTimeExtra2.logid;
            } else {
                str2 = null;
            }
            sb3.append(str2);
            sb3.append(", localtime = ");
            C1849480y7T c1849480y7T5 = g;
            if (c1849480y7T5 != null) {
                lLIZ = c1849480y7T5.LIZ();
            } else {
                lLIZ = null;
            }
            sb3.append(lLIZ);
            sb3.append(", secUid=");
            sb3.append(C568800MCl.LIZJ());
            sb3.append(", abnormalSorted=");
            if (relationFetchResponse != null) {
                numValueOf = Integer.valueOf(relationFetchResponse.getAbnormalSorted());
            }
            sb3.append(numValueOf);
            IMLog.i("RelationFetchManager", StringBuilderCache.release(sb3));
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("request spotlight/relation: logId = ");
        if (relationFetchResponse != null && (serverTimeExtra = relationFetchResponse.extra) != null) {
            str = serverTimeExtra.logid;
        } else {
            str = null;
        }
        sb4.append(str);
        sb4.append(", secUid=");
        sb4.append(C568800MCl.LIZJ());
        IMLog.i("RelationFetchManager", StringBuilderCache.release(sb4));
        g = null;
    }

    public static void LJIIIZ(String str, List list, boolean z) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            IMUser iMUser = (IMUser) it.next();
            if (iMUser.getFollowStatus() != 0) {
                a.getClass();
                if (str == null || (!str.equals(RelationFetchScene.COLDUP_FULL))) {
                }
            }
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LJ = "RelationFetchManager-handleUserBlock";
            c0ff8.LIZ.LIZ = iMUser.getUid();
            c0ff8.LIZ.LIZIZ = iMUser.getSecUid();
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJFF = z;
            IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS161S1100000_36(iMUser, str, 17));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x026f A[EDGE_INSN: B:90:0x026f->B:80:0x026f BREAK  A[LOOP:0: B:25:0x00ca->B:91:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[LOOP:0: B:25:0x00ca->B:91:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Triple<com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.model.RelationFetchResponse, java.lang.Throwable, java.lang.Integer> LIZLLL(com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.def.RelationFetchScene r43, long r44, long r46, com.ss.android.ugc.quota.IBDNetworkTagContextProvider r48) {
        /*
            Method dump skipped, instructions count: 634
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.RelationFetchManager.LIZLLL(com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.def.RelationFetchScene, long, long, com.ss.android.ugc.quota.IBDNetworkTagContextProvider):kotlin.Triple");
    }

    public static void LJFF(RelationFetchManager relationFetchManager, final RelationFetchScene relationFetchScene, final boolean z, final BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        relationFetchManager.getClass();
        if (!PlatformAbility.LIZIZ.getTeen().isChildrenMode()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetchRelationAsync [");
            sb.append(relationFetchScene);
            sb.append("] start: forceClear=");
            sb.append(z);
            sb.append(' ');
            relationFetchManager.LJIIJJI(StringBuilderCache.release(sb));
            final String strLIZ = C0FQE.LIZ();
            strLIZ.toString();
            ImTask.callInBackground("RelationFetchManager_fetchRelationAsync", new Callable() { // from class: X.0y7f
                /* JADX WARN: Removed duplicated region for block: B:37:0x0142  */
                /* JADX WARN: Removed duplicated region for block: B:39:0x0155  */
                /* JADX WARN: Removed duplicated region for block: B:41:0x015a  */
                /* JADX WARN: Removed duplicated region for block: B:43:0x015d  */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0030  */
                @Override // java.util.concurrent.Callable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object call() throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 923
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.CallableC1849600y7f.call():java.lang.Object");
                }
            }).continueWith(new AContinuationS316S0200000_36(relationFetchScene, null, 4), Task.UI_THREAD_EXECUTOR);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:254:0x070b, code lost:
    
        r12 = r4;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x051d  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0534  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x070d  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0255 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0372 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.model.RelationFetchResult LIZJ(com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.def.RelationFetchScene r40, long r41, long r43, com.ss.android.ugc.quota.IBDNetworkTagContextProvider r45, java.lang.String r46) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1890
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.RelationFetchManager.LIZJ(com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.def.RelationFetchScene, long, long, com.ss.android.ugc.quota.IBDNetworkTagContextProvider, java.lang.String):com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.model.RelationFetchResult");
    }
}
