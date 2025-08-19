package kotlin.jvm.internal;

import X.AbstractC745160T4t;
import X.C03I7;
import X.C0T42;
import X.C0T4Y;
import X.C0T5U;
import X.C1793080weV;
import X.C426380Ggz;
import X.C426560GhH;
import X.C751210TSa;
import X.C753240TZv;
import android.app.Activity;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import bytekn.foundation.concurrent.lock.AtomicBoolean;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.wave.core.WaveException;
import com.bytedance.wave.kit.PerformanceMonitor;
import com.google.common.base.Stopwatch;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.autoretry.CancelPublishDialog;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.publishcheck.publicationexamine.PublicationExamineController;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.tools.draft.database.DraftDatabaseService;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class ALambdaS175S0400000_18 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS175S0400000_18 aLambdaS175S0400000_18, Object obj, Object obj2) {
        C0T5U resolver = (C0T5U) obj;
        C0T4Y fields = (C0T4Y) obj2;
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        Intrinsics.checkNotNullParameter(fields, "fields");
        resolver.LJFF(fields, aLambdaS175S0400000_18.l2, (C0T42) aLambdaS175S0400000_18.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS175S0400000_18 aLambdaS175S0400000_18, Object obj, Object obj2) {
        C0T5U resolver = (C0T5U) obj;
        C0T4Y fields = (C0T4Y) obj2;
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        Intrinsics.checkNotNullParameter(fields, "fields");
        resolver.LIZJ(fields, aLambdaS175S0400000_18.l2, (AbstractC745160T4t) aLambdaS175S0400000_18.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS175S0400000_18 aLambdaS175S0400000_18, Object obj, Object obj2) {
        C0T5U resolver = (C0T5U) obj;
        C0T4Y fields = (C0T4Y) obj2;
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        Intrinsics.checkNotNullParameter(fields, "fields");
        resolver.LJ(fields, aLambdaS175S0400000_18.l2, (WaveException) aLambdaS175S0400000_18.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS175S0400000_18 aLambdaS175S0400000_18, Object obj, Object obj2) {
        final long jElapsed;
        final String creationId;
        String strLIZ;
        PublishModel publishModel = (PublishModel) obj;
        final boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("do cancel success: ");
        sb.append(zBooleanValue);
        C03I7.LIZ(StringBuilderCache.release(sb));
        if (((Stopwatch) aLambdaS175S0400000_18.l2).isRunning()) {
            Stopwatch stopwatch = (Stopwatch) aLambdaS175S0400000_18.l2;
            stopwatch.stop();
            jElapsed = stopwatch.elapsed(TimeUnit.MILLISECONDS);
        } else {
            jElapsed = -1;
        }
        if (zBooleanValue) {
            BaseShortVideoContext baseShortVideoContext = (BaseShortVideoContext) aLambdaS175S0400000_18.l1;
            PublicationExamineController publicationExamineController = PublicationExamineController.LIZ;
            String openPublicationExamineToken = null;
            if (baseShortVideoContext != null) {
                strLIZ = C753240TZv.LIZ(baseShortVideoContext);
                com.ss.ugc.aweme.creative.PublishModel publishModel2 = baseShortVideoContext.getPublishModel();
                if (publishModel2 != null) {
                    openPublicationExamineToken = publishModel2.getOpenPublicationExamineToken();
                }
            } else {
                strLIZ = null;
            }
            publicationExamineController.getClass();
            PublicationExamineController.LIZ(strLIZ, openPublicationExamineToken);
            if (publishModel != null) {
                ((CancelPublishDialog) aLambdaS175S0400000_18.l3).navToEdit((Activity) aLambdaS175S0400000_18.l0, publishModel);
            }
        }
        ((CancelPublishDialog) aLambdaS175S0400000_18.l3).dismissLoading();
        if (publishModel == null || (creationId = publishModel.getCreationId()) == null) {
            creationId = "";
        }
        CreativeMonitorExperiment.LJII("re_edit_status", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.autoretry.AutoRetryMob$mobReeditStatus$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("creation_id", creationId);
                creativeMobEvent.appendParam("status", !zBooleanValue ? 1 : 0);
                creativeMobEvent.appendParam("duration", String.valueOf(jElapsed));
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Finally extract failed */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS175S0400000_18 aLambdaS175S0400000_18, Object obj, Object obj2) {
        int iLJIIJ;
        boolean z;
        SQLiteDatabase db = (SQLiteDatabase) obj;
        C1793080weV c1793080weV = (C1793080weV) obj2;
        Intrinsics.checkNotNullParameter(db, "db");
        Cursor cursor = null;
        Integer numValueOf = null;
        if (!DraftDatabaseService.LIZJ.getValue()) {
            c1793080weV = null;
        }
        Set<String> setLIZ = C426380Ggz.LIZ();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SELECT * FROM local_draft WHERE user_id = '");
            sb.append(C751210TSa.LJIIJJI());
            sb.append("' ORDER BY time DESC");
            Cursor cursorRawQuery = db.rawQuery(StringBuilderCache.release(sb), null);
            if (cursorRawQuery == null) {
                iLJIIJ = -1;
            } else {
                try {
                    iLJIIJ = C751210TSa.LJIIJ(cursorRawQuery);
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorRawQuery;
                    try {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.dat1.DraftDatabaseService$queryVisibleDraft$queryTask$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        C751210TSa.LJIJ(th);
                        ((C426560GhH) aLambdaS175S0400000_18.l1).LIZIZ(th.getMessage());
                        if (cursor != null) {
                            cursor.close();
                        }
                        C426560GhH c426560GhH = (C426560GhH) aLambdaS175S0400000_18.l1;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("DraftDatabaseService [queryVisibleDraft] cost: ");
                        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        c426560GhH.LIZJ(StringBuilderCache.release(sb2));
                        C426560GhH c426560GhH2 = (C426560GhH) aLambdaS175S0400000_18.l1;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("DraftDatabaseService [queryVisibleDraft] draft list size = ");
                        sb3.append(((List) aLambdaS175S0400000_18.l0).size());
                        sb3.append(", takeCount = ");
                        sb3.append((Integer) aLambdaS175S0400000_18.l2);
                        c426560GhH2.LIZ(StringBuilderCache.release(sb3));
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        if (cursor != null) {
                            cursor.close();
                        }
                        C426560GhH c426560GhH3 = (C426560GhH) aLambdaS175S0400000_18.l1;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("DraftDatabaseService [queryVisibleDraft] cost: ");
                        sb4.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        c426560GhH3.LIZJ(StringBuilderCache.release(sb4));
                        C426560GhH c426560GhH4 = (C426560GhH) aLambdaS175S0400000_18.l1;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("DraftDatabaseService [queryVisibleDraft] draft list size = ");
                        sb5.append(((List) aLambdaS175S0400000_18.l0).size());
                        sb5.append(", takeCount = ");
                        sb5.append((Integer) aLambdaS175S0400000_18.l2);
                        c426560GhH4.LIZ(StringBuilderCache.release(sb5));
                        throw th2;
                    }
                }
            }
            C426560GhH c426560GhH5 = (C426560GhH) aLambdaS175S0400000_18.l1;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("DraftDatabaseService [queryVisibleDraft]: cursorCount: ");
            sb6.append(iLJIIJ);
            sb6.append(", counter: ");
            if (c1793080weV != null) {
                numValueOf = Integer.valueOf(c1793080weV.LIZIZ());
            }
            sb6.append(numValueOf);
            c426560GhH5.LIZJ(StringBuilderCache.release(sb6));
            if (iLJIIJ > 0) {
                ((C426560GhH) aLambdaS175S0400000_18.l1).LIZJ("DraftDatabaseService [queryVisibleDraft]: start parsing cursor");
                while (true) {
                    z = false;
                    if (!C751210TSa.LJIJI(cursorRawQuery)) {
                        break;
                    }
                    ((C426560GhH) aLambdaS175S0400000_18.l1).LIZJ("DraftDatabaseService [queryVisibleDraft]: processing");
                    DraftDatabaseService draftDatabaseService = (DraftDatabaseService) aLambdaS175S0400000_18.l3;
                    Intrinsics.checkNotNull(cursorRawQuery);
                    ALambdaS241S0300000_18 aLambdaS241S0300000_18 = new ALambdaS241S0300000_18(c1793080weV, (C426560GhH) aLambdaS175S0400000_18.l1, (DraftDatabaseService) aLambdaS175S0400000_18.l3, 57);
                    draftDatabaseService.getClass();
                    BriefAwemeDraft briefAwemeDraftLIZLLL = DraftDatabaseService.LIZLLL(cursorRawQuery, aLambdaS241S0300000_18);
                    if (briefAwemeDraftLIZLLL != null && !C751210TSa.LJJIJIL(setLIZ, briefAwemeDraftLIZLLL, false)) {
                        ((List) aLambdaS175S0400000_18.l0).add(briefAwemeDraftLIZLLL);
                        if (((Integer) aLambdaS175S0400000_18.l2) != null && ((List) aLambdaS175S0400000_18.l0).size() >= ((Integer) aLambdaS175S0400000_18.l2).intValue()) {
                            break;
                        }
                    }
                }
                if (c1793080weV != null) {
                    AtomicBoolean atomicBoolean = DraftDatabaseService.LIZJ;
                    if (c1793080weV.LIZIZ() != 5) {
                        z = true;
                    }
                    atomicBoolean.setValue(z);
                }
                C426560GhH c426560GhH6 = (C426560GhH) aLambdaS175S0400000_18.l1;
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("DraftDatabaseService [queryVisibleDraft]: update needCheckDataConvert = ");
                sb7.append(DraftDatabaseService.LIZJ.getValue());
                c426560GhH6.LIZJ(StringBuilderCache.release(sb7));
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        } catch (Throwable th3) {
            th = th3;
        }
        C426560GhH c426560GhH7 = (C426560GhH) aLambdaS175S0400000_18.l1;
        StringBuilder sb22 = StringBuilderCache.get();
        sb22.append("DraftDatabaseService [queryVisibleDraft] cost: ");
        sb22.append(System.currentTimeMillis() - jCurrentTimeMillis);
        c426560GhH7.LIZJ(StringBuilderCache.release(sb22));
        C426560GhH c426560GhH22 = (C426560GhH) aLambdaS175S0400000_18.l1;
        StringBuilder sb32 = StringBuilderCache.get();
        sb32.append("DraftDatabaseService [queryVisibleDraft] draft list size = ");
        sb32.append(((List) aLambdaS175S0400000_18.l0).size());
        sb32.append(", takeCount = ");
        sb32.append((Integer) aLambdaS175S0400000_18.l2);
        c426560GhH22.LIZ(StringBuilderCache.release(sb32));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS175S0400000_18(Object obj, Map map, PerformanceMonitor performanceMonitor, AbstractC745160T4t abstractC745160T4t, int i) {
        super(2);
        this.$t = i;
        this.l2 = obj;
        this.l1 = map;
        this.l3 = performanceMonitor;
        this.l0 = abstractC745160T4t;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS175S0400000_18(Stopwatch stopwatch, BaseShortVideoContext baseShortVideoContext, CancelPublishDialog cancelPublishDialog, Activity activity, int i) {
        super(2);
        this.$t = i;
        this.l2 = stopwatch;
        this.l1 = baseShortVideoContext;
        this.l3 = cancelPublishDialog;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS175S0400000_18(C426560GhH c426560GhH, C426560GhH c426560GhH2, DraftDatabaseService draftDatabaseService, List<BriefAwemeDraft> list, Integer num) {
        super(2);
        this.$t = num;
        this.l1 = c426560GhH;
        this.l3 = c426560GhH2;
        this.l0 = draftDatabaseService;
        this.l2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS175S0400000_18(Object obj, Map map, PerformanceMonitor performanceMonitor, WaveException waveException, int i) {
        super(2);
        this.$t = i;
        this.l2 = obj;
        this.l0 = map;
        this.l3 = performanceMonitor;
        this.l1 = waveException;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS175S0400000_18(PerformanceMonitor performanceMonitor, Object obj, Map map, C0T42 c0t42, int i) {
        super(2);
        this.$t = i;
        this.l3 = performanceMonitor;
        this.l2 = obj;
        this.l1 = map;
        this.l0 = c0t42;
    }
}
