package com.ss.android.ugc.aweme.usercenter.internal.sync;

import X.C376480Eih;
import X.C379260EnB;
import X.C379280EnD;
import X.C379300EnF;
import X.C379350EnK;
import Y.AFunctionS442S0100000_8;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.localize.settings.LocalizeDataRefactorEnable;
import com.ss.android.ugc.aweme.usercenter.experiment.UserCenterConfigDowngradeSettings;
import com.ss.android.ugc.aweme.usercenter.internal.model.SyncRequestType;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.internal.utils.UCCoroutineTools;
import com.ss.android.ugc.aweme.usercenter.internal.utils.UserCenterUtils;
import com.ss.android.ugc.aweme.usercenter.model.RequestSource;
import io.reactivex.Observable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;

/* loaded from: classes54.dex */
public final class UCDataSyncManager {
    public static boolean LIZ;
    public static final PublishSubject<Boolean> LIZIZ;
    public static C379260EnB LIZJ;

    static {
        PublishSubject<Boolean> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        LIZIZ = publishSubjectCreate;
    }

    public static void LIZIZ(C376480Eih syncPlanData) {
        RequestSource requestSource;
        Intrinsics.checkNotNullParameter(syncPlanData, "syncPlanData");
        if (!LocalizeDataRefactorEnable.LIZ()) {
            return;
        }
        int i = syncPlanData.LIZ;
        if (i != 1) {
            if (i != 2) {
                if (i != 5) {
                    if (i != 6) {
                        if (i != 7) {
                            if (i != 100) {
                                requestSource = RequestSource.SOCIAL_PLATFORM;
                            } else {
                                requestSource = RequestSource.SOCIAL_PLATFORM;
                            }
                        } else {
                            requestSource = RequestSource.RETRY;
                        }
                    } else {
                        requestSource = RequestSource.CLOSE_FRIENDS;
                    }
                } else {
                    requestSource = RequestSource.HOT_UP;
                }
            } else {
                requestSource = RequestSource.FRONTIER;
            }
        } else {
            requestSource = RequestSource.COLD_UP;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(requestSource);
        sb.append(" syncAfterPlanGet, from new arch");
        C379350EnK.LJFF(StringBuilderCache.release(sb));
        if (LIZ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(requestSource);
            sb2.append(", skip because isUpdatingAll");
            C379350EnK.LJFF(StringBuilderCache.release(sb2));
        }
        LIZ = true;
        UCDataSyncTask uCDataSyncTask = new UCDataSyncTask(requestSource);
        uCDataSyncTask.LIZIZ = AFLambdaS360S0000000_8.get$arr$(324);
        uCDataSyncTask.LIZJ("prepare sync with plan data, new arch");
        BuildersKt__Builders_commonKt.launch$default(UCCoroutineTools.LIZ(), new CoroutineName("uc_sync"), null, new UCDataSyncTask$sync$2(uCDataSyncTask, syncPlanData, null), 2, null);
    }

    public static void LIZ(RequestSource source, boolean z) {
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(source);
        sb.append(" call, old arch");
        C379350EnK.LJFF(StringBuilderCache.release(sb));
        if (!UserCenterUtils.LIZ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(source);
            sb2.append(" skip, not enable");
            C379350EnK.LJFF(StringBuilderCache.release(sb2));
            return;
        }
        if (!LocalizeDataRefactorEnable.LIZ()) {
            if (LIZ) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(source);
                sb3.append(", skip because isUpdatingAll");
                C379350EnK.LJFF(StringBuilderCache.release(sb3));
                return;
            }
            LIZ = true;
            UCDataSyncTask uCDataSyncTask = new UCDataSyncTask(source);
            uCDataSyncTask.LIZIZ = AFLambdaS360S0000000_8.get$arr$(323);
            uCDataSyncTask.LIZJ("start for plan, old arch");
            BuildersKt__Builders_commonKt.launch$default(UCCoroutineTools.LIZ(), new CoroutineName("uc_sync"), null, new UCDataSyncTask$sync$1(uCDataSyncTask, null), 2, null);
        }
        if (z && Intrinsics.areEqual(UCMultiSyncManager.LIZ.LIZ, AccountProxyService.userService().getCurUserId()) && UCMultiSyncManager.LIZ.LIZJ > 0) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(source);
            sb4.append(" call, skip sync multi because already sync");
            C379350EnK.LJFF(StringBuilderCache.release(sb4));
            return;
        }
        UCMultiSyncManager.LIZ(new C379280EnD(source));
    }

    public static Observable LIZJ(UCTable table, RequestSource source) {
        Observable map;
        long jLongValue;
        Observable<Boolean> observableJust;
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(source, "source");
        if (!table.isSyncEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("syncIfNotLoading ");
            sb.append(table);
            sb.append(", ");
            sb.append(source);
            sb.append(" skip, not enable");
            C379350EnK.LJFF(StringBuilderCache.release(sb));
            Observable observableJust2 = Observable.just(Boolean.FALSE);
            Intrinsics.checkNotNullExpressionValue(observableJust2, "just(...)");
            return observableJust2;
        }
        if (table.getConfig().LIZJ == SyncRequestType.Multiple) {
            C379280EnD c379280EnD = new C379280EnD(source);
            c379280EnD.LIZIZ = true;
            c379280EnD.LIZJ = true;
            C379300EnF c379300EnF = UCMultiSyncManager.LIZ;
            if (UCMultiSyncManager.LIZ(c379280EnD)) {
                observableJust = UCMultiSyncManager.LIZIZ.take(1L);
                Intrinsics.checkNotNullExpressionValue(observableJust, "take(...)");
            } else {
                observableJust = Observable.just(Boolean.FALSE);
                Intrinsics.checkNotNull(observableJust);
            }
            Observable map2 = observableJust.map(new AFunctionS442S0100000_8(new ALambdaS892S0100000_8(table, 402), 16));
            Intrinsics.checkNotNullExpressionValue(map2, "map(...)");
            return map2;
        }
        if (LIZ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("syncIfNotLoading ");
            sb2.append(table);
            sb2.append(", ");
            sb2.append(source);
            sb2.append(", isUpdatingAll wait");
            C379350EnK.LJFF(StringBuilderCache.release(sb2));
            Observable<Boolean> observableTake = LIZIZ.take(1L);
            Intrinsics.checkNotNullExpressionValue(observableTake, "take(...)");
            return observableTake;
        }
        C379260EnB c379260EnB = LIZJ;
        if (c379260EnB == null || !Intrinsics.areEqual(c379260EnB.LIZ, AccountProxyService.userService().getCurUserId())) {
            C379350EnK.LJFF("createUserTableManager");
            String curUserId = AccountProxyService.userService().getCurUserId();
            Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
            LIZJ = new C379260EnB(curUserId);
        }
        C379260EnB c379260EnB2 = LIZJ;
        if (c379260EnB2 != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("syncIfNotLoading ");
            sb3.append(table);
            sb3.append(' ');
            sb3.append(source);
            sb3.append(" call");
            C379350EnK.LJFF(StringBuilderCache.release(sb3));
            if (!table.isTableAndUCEnable()) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(source);
                sb4.append(" skip, not enable");
                C379350EnK.LJFF(StringBuilderCache.release(sb4));
                map = Observable.just(Boolean.FALSE);
                Intrinsics.checkNotNullExpressionValue(map, "just(...)");
            } else if (!c379260EnB2.LIZJ.contains(table)) {
                Long l = (Long) ((LinkedHashMap) c379260EnB2.LIZIZ).get(table);
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (jLongValue > 0 && Math.abs(jElapsedRealtime - jLongValue) < UserCenterConfigDowngradeSettings.LIZ().LJI()) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("out source ");
                    sb5.append(table);
                    sb5.append(" trigger sync too much, skip");
                    C379350EnK.LJFF(StringBuilderCache.release(sb5));
                    map = Observable.just(Boolean.FALSE);
                    Intrinsics.checkNotNullExpressionValue(map, "just(...)");
                } else {
                    List listListOf = CollectionsKt__CollectionsJVMKt.listOf(table.getIdlTableName());
                    c379260EnB2.LIZJ.add(table);
                    c379260EnB2.LIZIZ.put(table, Long.valueOf(SystemClock.elapsedRealtime()));
                    LIZLLL(source, listListOf, new ALambdaS481S0200000_8(table, c379260EnB2, 106));
                    PublishSubject<Pair<UCTable, Boolean>> publishSubject = c379260EnB2.LIZLLL;
                    final ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(table, 401);
                    map = publishSubject.filter(new Predicate(aLambdaS892S0100000_8) { // from class: X.0EnE
                        public final /* synthetic */ Function1 a;

                        {
                            Intrinsics.checkNotNullParameter(aLambdaS892S0100000_8, "function");
                            this.a = aLambdaS892S0100000_8;
                        }

                        @Override // io.reactivex.functions.Predicate
                        public final /* synthetic */ boolean test(Object obj) {
                            return ((Boolean) this.a.invoke(obj)).booleanValue();
                        }
                    }).map(new AFunctionS442S0100000_8((Function1) AFLambdaS360S0000000_8.get$arr$(321), 17));
                    Intrinsics.checkNotNullExpressionValue(map, "map(...)");
                }
            } else {
                PublishSubject<Pair<UCTable, Boolean>> publishSubject2 = c379260EnB2.LIZLLL;
                final Function1 aLambdaS892S0100000_82 = new ALambdaS892S0100000_8(table, 401);
                map = publishSubject2.filter(new Predicate(aLambdaS892S0100000_82) { // from class: X.0EnE
                    public final /* synthetic */ Function1 a;

                    {
                        Intrinsics.checkNotNullParameter(aLambdaS892S0100000_82, "function");
                        this.a = aLambdaS892S0100000_82;
                    }

                    @Override // io.reactivex.functions.Predicate
                    public final /* synthetic */ boolean test(Object obj) {
                        return ((Boolean) this.a.invoke(obj)).booleanValue();
                    }
                }).map(new AFunctionS442S0100000_8((Function1) AFLambdaS360S0000000_8.get$arr$(321), 17));
                Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            }
            Observable observableTake2 = map.take(1L);
            if (observableTake2 != null) {
                return observableTake2;
            }
        }
        Observable observableJust3 = Observable.just(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(observableJust3, "just(...)");
        return observableJust3;
    }

    public static void LIZLLL(RequestSource source, List tables, final Function1 function1) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(tables, "tables");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("syncWithTables ");
        sb.append(source);
        sb.append(" call");
        C379350EnK.LJFF(StringBuilderCache.release(sb));
        if (!UserCenterUtils.LIZ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(source);
            sb2.append(" skip, not enable");
            C379350EnK.LJFF(StringBuilderCache.release(sb2));
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        UCDataSyncTask uCDataSyncTask = new UCDataSyncTask(source);
        uCDataSyncTask.LIZIZ = new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.usercenter.internal.sync.UCDataSyncManager$syncWithTables$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                boolean zBooleanValue = bool.booleanValue();
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Boolean.valueOf(zBooleanValue));
                }
                return Unit.INSTANCE;
            }
        };
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(tables, null, null, null, 0, null, AFLambdaS360S0000000_8.get$arr$(327), 31, null);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("syncWithTables start, ");
        sb3.append(strJoinToString$default);
        uCDataSyncTask.LIZJ(StringBuilderCache.release(sb3));
        BuildersKt__Builders_commonKt.launch$default(UCCoroutineTools.LIZ(), new CoroutineName("uc_sync_tables"), null, new UCDataSyncTask$syncWithTables$1(tables, uCDataSyncTask, null), 2, null);
    }
}
