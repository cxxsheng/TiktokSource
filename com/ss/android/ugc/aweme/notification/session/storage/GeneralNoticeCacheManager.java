package com.ss.android.ugc.aweme.notification.session.storage;

import X.AnonymousClass1561;
import X.C20460014ux;
import X.C20460314v0;
import X.C20460414v1;
import X.C20461214v9;
import X.C20461914vG;
import Y.AConsumerS128S0100000_41;
import android.database.Cursor;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.notification.session.storage.GeneralNoticeDiskCache;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.ALambdaS129S0201000_41;
import kotlin.jvm.internal.ALambdaS12S0000100_4;
import kotlin.jvm.internal.ALambdaS134S1000000_41;
import kotlin.jvm.internal.ALambdaS514S0200000_41;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS97S0210000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class GeneralNoticeCacheManager {
    public final Lazy LIZ;
    public final Lazy LIZIZ;

    public final GeneralNoticeDiskCache LIZIZ() {
        return (GeneralNoticeDiskCache) this.LIZ.getValue();
    }

    public final C20460414v1 LIZJ() {
        return (C20460414v1) this.LIZIZ.getValue();
    }

    public final void LJI(List<C20461914vG> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        LJFF(new ALambdaS566S0200000_41(this, (GeneralNoticeCacheManager) list, (List<C20461914vG>) 80));
    }

    public GeneralNoticeCacheManager(String curUserId) {
        Intrinsics.checkNotNullParameter(curUserId, "curUserId");
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS134S1000000_41(curUserId, 2));
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(533));
    }

    public static void LJFF(Function0 function0) {
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            Observable.just("").subscribeOn(Schedulers.io()).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS896S0100000_12(function0, (Function0<Unit>) 602), 49));
        } else {
            function0.invoke();
        }
    }

    public final C20460314v0 LIZLLL(int i) {
        C20460314v0 c20460314v0LIZIZ;
        Cursor cursorRawQuery;
        int iLIZLLL;
        int iLIZLLL2;
        int iLIZLLL3;
        int iLIZLLL4;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getValue for :");
        sb.append(i);
        IMLog.i("NoticeCache", StringBuilderCache.release(sb));
        C20460314v0 c20460314v0 = LIZJ().LIZ.get(Integer.valueOf(i));
        if (c20460314v0 != null) {
            return c20460314v0;
        }
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            return null;
        }
        C20460014ux c20460014ux = LIZIZ().LIZ;
        c20460014ux.getClass();
        try {
            c20460014ux.LIZ.getClass();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("select * from GENERAL_NOTICE where ");
            GeneralNoticeColumn generalNoticeColumn = GeneralNoticeColumn.COLUMN_GROUP_ID;
            sb2.append(generalNoticeColumn.getKey());
            sb2.append(" == ");
            sb2.append(i);
            cursorRawQuery = c20460014ux.getWritableDatabase().rawQuery(StringBuilderCache.release(sb2), null);
            int iLIZLLL5 = C20460014ux.LIZLLL(cursorRawQuery, generalNoticeColumn.getKey());
            int iLIZLLL6 = C20460014ux.LIZLLL(cursorRawQuery, GeneralNoticeColumn.COLUMN_NID.getKey());
            int iLIZLLL7 = C20460014ux.LIZLLL(cursorRawQuery, GeneralNoticeColumn.COLUMN_C_TIME.getKey());
            int iLIZLLL8 = C20460014ux.LIZLLL(cursorRawQuery, GeneralNoticeColumn.COLUMN_SHOW_CONTENT.getKey());
            iLIZLLL = C20460014ux.LIZLLL(cursorRawQuery, GeneralNoticeColumn.COLUMN_NAME.getKey());
            iLIZLLL2 = C20460014ux.LIZLLL(cursorRawQuery, GeneralNoticeColumn.COLUMN_ICON.getKey());
            iLIZLLL3 = C20460014ux.LIZLLL(cursorRawQuery, GeneralNoticeColumn.COLUMN_HIGHLIGHT.getKey());
            iLIZLLL4 = C20460014ux.LIZLLL(cursorRawQuery, GeneralNoticeColumn.COLUMN_SCHEMA.getKey());
            C20460314v0 c20460314v02 = C20460314v0.LJIIIIZZ;
            c20460314v0LIZIZ = C20461214v9.LIZIZ(cursorRawQuery.getString(iLIZLLL5), cursorRawQuery.getString(iLIZLLL6), cursorRawQuery.getString(iLIZLLL7), cursorRawQuery.getString(iLIZLLL8));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.ses.sto1.wcdb2.GeneralNoticeWcdb2OpenHelper", "gmodbgrid", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
        if (c20460314v0LIZIZ != null) {
            c20460314v0LIZIZ.LJ = cursorRawQuery.getString(iLIZLLL);
            c20460314v0LIZIZ.LJFF = cursorRawQuery.getString(iLIZLLL2);
            c20460314v0LIZIZ.LJI = cursorRawQuery.getString(iLIZLLL3);
            c20460314v0LIZIZ.LJII = cursorRawQuery.getString(iLIZLLL4);
        } else {
            c20460314v0LIZIZ = C20460314v0.LJIIIIZZ;
        }
        if (Intrinsics.areEqual(c20460314v0LIZIZ, C20460314v0.LJIIIIZZ)) {
            return null;
        }
        LIZJ().LIZ(i, c20460314v0LIZIZ);
        return c20460314v0LIZIZ;
    }

    public final void LIZ(List<AnonymousClass1561> list, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        LJFF(new ALambdaS97S0210000_41(this, (GeneralNoticeCacheManager) list, (List<AnonymousClass1561>) z, true));
    }

    public final void LJII(int i, C20460314v0 value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(value, C20460314v0.LJIIIIZZ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("saveValue invaild value:");
            sb.append(i);
            IMLog.e("NoticeCache", StringBuilderCache.release(sb));
            return;
        }
        LJFF(new ALambdaS129S0201000_41(i, this, value, 9));
    }

    public final void LJ(long j, List dataList) {
        GeneralNoticeDiskCache generalNoticeDiskCacheLIZIZ = LIZIZ();
        generalNoticeDiskCacheLIZIZ.getClass();
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        C20460014ux c20460014ux = generalNoticeDiskCacheLIZIZ.LIZ;
        Set<Integer> set = GeneralNoticeDiskCache.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(c20460014ux.LJI(GeneralNoticeDiskCache.Companion.LIZ(dataList)).doOnSuccess(new AConsumerS128S0100000_41((Function1) new ALambdaS12S0000100_4(j, 4), 49)).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS514S0200000_41(this, (GeneralNoticeCacheManager) dataList, (List<C20460314v0>) 9), 49), new AConsumerS128S0100000_41(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.notification.session.storage.GeneralNoticeCacheManager$realSaveListValue$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                CrashlyticsWrapper.catchException(new RuntimeException(th));
                return Unit.INSTANCE;
            }
        }, 49)), "subscribe(...)");
    }
}
