package com.ss.android.ugc.aweme.tools.draft.security.database;

import X.AbstractC2383301IBh;
import X.C1FRJ;
import X.C1FRK;
import X.C2383281IBf;
import X.C751240TSd;
import android.database.Cursor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.draft.database.tables.base.BaseTableEntity;
import com.ss.android.ugc.aweme.tools.draft.security.database.entity.CreationXBizEntity;
import com.ss.android.ugc.aweme.tools.draft.security.util.XBizMobKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS343S0000000_45;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class XBizDBService extends C1FRK<CreationXBizEntity> {
    public static final XBizDBService LIZIZ = new XBizDBService();
    public static volatile long LIZJ = -1;

    public XBizDBService() {
        super(CreationXBizEntity.class);
    }

    public final List<AbstractC2383301IBh> LJ(final int i) {
        List<AbstractC2383301IBh> list;
        XBizMobKt.LIZ("query_by_size");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        List list2 = (List) LIZ(new Function1<C1FRJ, List<AbstractC2383301IBh>>() { // from class: com.ss.android.ugc.aweme.tools.draft.security.database.XBizDBService$query$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ List<AbstractC2383301IBh> invoke(C1FRJ c1frj) {
                Object objCreateFailure;
                C1FRJ readDB = c1frj;
                Intrinsics.checkNotNullParameter(readDB, "$this$readDB");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select *from events where is_consumed = '0' ORDER by event_time ASC LIMIT ");
                sb.append(i);
                Cursor cursorLIZ = readDB.LIZ(StringBuilderCache.release(sb));
                ArrayList arrayList = new ArrayList();
                if (cursorLIZ != null) {
                    try {
                        try {
                            if (C751240TSd.LIZIZ(cursorLIZ) > 0 && C751240TSd.LIZJ(cursorLIZ)) {
                                do {
                                    XBizDBService xBizDBService = XBizDBService.LIZIZ;
                                    xBizDBService.getClass();
                                    Object objNewInstance = xBizDBService.LIZ.newInstance();
                                    Intrinsics.checkNotNullExpressionValue(objNewInstance, "newInstance(...)");
                                    BaseTableEntity baseTableEntity = (BaseTableEntity) objNewInstance;
                                    baseTableEntity.resetByCursor(cursorLIZ);
                                    AbstractC2383301IBh abstractC2383301IBhLIZ = C2383281IBf.LIZ((CreationXBizEntity) baseTableEntity);
                                    if (abstractC2383301IBhLIZ != null) {
                                        arrayList.add(abstractC2383301IBhLIZ);
                                    }
                                } while (C751240TSd.LIZLLL(cursorLIZ));
                            }
                            CloseableKt.closeFinally(cursorLIZ, null);
                            objCreateFailure = Unit.INSTANCE;
                        } catch (Throwable th) {
                            th = th;
                            try {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.sec.dat1.XBizDBService$query$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    th = th2;
                                    CloseableKt.closeFinally(cursorLIZ, th);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                th = null;
                            }
                        }
                    } catch (Throwable th4) {
                        CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.t.dr.sec.dat1.XBizDBService$query$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th4);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
                long j = jCurrentTimeMillis;
                if (Result.m1873isSuccessimpl(objCreateFailure)) {
                    XBizMobKt.LIZIZ(System.currentTimeMillis() - j, "query_by_size", null, true);
                }
                long j2 = jCurrentTimeMillis;
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    XBizDBService xBizDBService2 = XBizDBService.LIZIZ;
                    new ALambdaS881S0100000_50(thM1869exceptionOrNullimpl, 331);
                    xBizDBService2.getClass();
                    XBizMobKt.LIZIZ(System.currentTimeMillis() - j2, "query_by_size", thM1869exceptionOrNullimpl.getMessage(), false);
                }
                return arrayList;
            }
        });
        if (list2 != null && (list = CollectionsKt___CollectionsKt.toList(list2)) != null) {
            return list;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final List<AbstractC2383301IBh> LJFF(final String creationId) {
        List<AbstractC2383301IBh> list;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        XBizMobKt.LIZ("query_by_creation_id");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        List list2 = (List) LIZ(new Function1<C1FRJ, List<AbstractC2383301IBh>>() { // from class: com.ss.android.ugc.aweme.tools.draft.security.database.XBizDBService$query$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ List<AbstractC2383301IBh> invoke(C1FRJ c1frj) {
                Object objCreateFailure;
                C1FRJ readDB = c1frj;
                Intrinsics.checkNotNullParameter(readDB, "$this$readDB");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select * from events where creation_id = '");
                sb.append(creationId);
                sb.append("' ORDER by event_time ASC");
                Cursor cursorLIZ = readDB.LIZ(StringBuilderCache.release(sb));
                ArrayList arrayList = new ArrayList();
                if (cursorLIZ != null) {
                    try {
                        try {
                            if (C751240TSd.LIZIZ(cursorLIZ) > 0 && C751240TSd.LIZJ(cursorLIZ)) {
                                do {
                                    XBizDBService xBizDBService = XBizDBService.LIZIZ;
                                    xBizDBService.getClass();
                                    Object objNewInstance = xBizDBService.LIZ.newInstance();
                                    Intrinsics.checkNotNullExpressionValue(objNewInstance, "newInstance(...)");
                                    BaseTableEntity baseTableEntity = (BaseTableEntity) objNewInstance;
                                    baseTableEntity.resetByCursor(cursorLIZ);
                                    AbstractC2383301IBh abstractC2383301IBhLIZ = C2383281IBf.LIZ((CreationXBizEntity) baseTableEntity);
                                    if (abstractC2383301IBhLIZ != null) {
                                        arrayList.add(abstractC2383301IBhLIZ);
                                    }
                                } while (C751240TSd.LIZLLL(cursorLIZ));
                            }
                            CloseableKt.closeFinally(cursorLIZ, null);
                            objCreateFailure = Unit.INSTANCE;
                        } catch (Throwable th) {
                            th = th;
                            try {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.sec.dat1.XBizDBService$query$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    th = th2;
                                    CloseableKt.closeFinally(cursorLIZ, th);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                th = null;
                            }
                        }
                    } catch (Throwable th4) {
                        CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.t.dr.sec.dat1.XBizDBService$query$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th4);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
                long j = jCurrentTimeMillis;
                if (Result.m1873isSuccessimpl(objCreateFailure)) {
                    XBizMobKt.LIZIZ(System.currentTimeMillis() - j, "query_by_creation_id", null, true);
                }
                long j2 = jCurrentTimeMillis;
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    XBizDBService xBizDBService2 = XBizDBService.LIZIZ;
                    new ALambdaS881S0100000_50(thM1869exceptionOrNullimpl, 332);
                    xBizDBService2.getClass();
                    XBizMobKt.LIZIZ(System.currentTimeMillis() - j2, "query_by_creation_id", thM1869exceptionOrNullimpl.getMessage(), false);
                }
                return arrayList;
            }
        });
        if (list2 != null && (list = CollectionsKt___CollectionsKt.toList(list2)) != null) {
            return list;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static void LIZJ(AbstractC2383301IBh data) {
        Object objCreateFailure;
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        XBizMobKt.LIZJ(data, "consume");
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Object objLIZIZ = LIZIZ.LIZIZ(new ALambdaS934S0100000_50(data, 246));
            boolean zBooleanValue = ((Boolean) objLIZIZ).booleanValue();
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (zBooleanValue) {
                str = null;
            } else {
                str = "delete failed";
            }
            XBizMobKt.LIZLLL(data, "consume", jCurrentTimeMillis2, zBooleanValue, str);
            objCreateFailure = Boolean.valueOf(((Boolean) objLIZIZ).booleanValue());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.sec.dat1.XBizDBService", "con15", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            XBizMobKt.LIZLLL(data, "consume", System.currentTimeMillis() - jCurrentTimeMillis, false, thM1869exceptionOrNullimpl.getMessage());
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        ((Boolean) objCreateFailure).booleanValue();
    }

    public static boolean LIZLLL(AbstractC2383301IBh data) {
        Object objCreateFailure;
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        XBizMobKt.LIZJ(data, "insert");
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Object objLIZIZ = LIZIZ.LIZIZ(new ALambdaS936S0100000_52(data, 152));
            boolean zBooleanValue = ((Boolean) objLIZIZ).booleanValue();
            if (!zBooleanValue) {
                AFLambdaS343S0000000_45.get$arr$(23);
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (zBooleanValue) {
                str = null;
            } else {
                str = "insert failed";
            }
            XBizMobKt.LIZLLL(data, "insert", jCurrentTimeMillis2, zBooleanValue, str);
            objCreateFailure = Boolean.valueOf(((Boolean) objLIZIZ).booleanValue());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.sec.dat1.XBizDBService", "ins", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            XBizDBService xBizDBService = LIZIZ;
            new ALambdaS881S0100000_50(thM1869exceptionOrNullimpl, 330);
            xBizDBService.getClass();
            XBizMobKt.LIZLLL(data, "insert", System.currentTimeMillis() - jCurrentTimeMillis, false, thM1869exceptionOrNullimpl.getMessage());
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }
}
