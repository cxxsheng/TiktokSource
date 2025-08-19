package com.bytedance.im.core.internal.db.splitdb;

import X.InterfaceC20415714no;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.internal.db.splitdb.migrate.SplitDBMigrateManager;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMDBManager extends MultiInstanceBaseObject implements InterfaceC20415714no {
    public volatile boolean a;
    public volatile long b;
    public final IMConvDBHelper c;
    public final IMInfoDBHelper d;
    public final Lazy e;

    public final List<IMMessageDBHelper> k3() {
        return (List) this.e.getValue();
    }

    public final List<Integer> n3() {
        ArrayList arrayList = new ArrayList();
        int size = k3().size();
        for (int i = 0; i < size; i++) {
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList;
    }

    public final long j3() {
        File databasePath;
        try {
            Context context = getIMClient().getContext();
            if (context != null && (databasePath = context.getDatabasePath(this.c.E3())) != null) {
                return getCommonUtil().convertToKB(databasePath.getFreeSpace());
            }
            return 0L;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.sp.imd8", "gfre3spa2", "java/lang/Exception", ProfileManager.VERSION);
            loge("getFreeSpace", e);
            IMMonitor.LIZLLL(this.imSdkContext, e);
            return 0L;
        }
    }

    public final Pair<Long, Long> g3() {
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(this.c, this.d);
        listMutableListOf.addAll(k3());
        Iterator it = listMutableListOf.iterator();
        long jLongValue = 0;
        long jLongValue2 = 0;
        while (it.hasNext()) {
            Pair<Long, Long> pairF3 = ((BaseIMDBHelper) it.next()).F3();
            jLongValue += pairF3.getFirst().longValue();
            jLongValue2 += pairF3.getSecond().longValue();
        }
        return new Pair<>(Long.valueOf(jLongValue), Long.valueOf(jLongValue2));
    }

    public final boolean o3() {
        SplitDBMigrateManager.UseSplitDb useSplitDbN3;
        long uid = getUid();
        if (this.b != uid) {
            synchronized (this) {
                if (this.b != uid) {
                    try {
                        useSplitDbN3 = getSplitDBMigrateManager().N3();
                        this.a = useSplitDbN3.LIZ;
                        getSPUtils().V4(this.a);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.sp.imd8", "neeusespldb", "java/lang/Exception", ProfileManager.VERSION);
                        loge("SplitDBMigrate needUseSplitDb err", e);
                        IMMonitor.LIZLLL(this.imSdkContext, e);
                    }
                    if (useSplitDbN3.LIZIZ) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("SplitDBMigrate post migrate task ");
                        sb.append(this.b);
                        logi(StringBuilderCache.release(sb));
                        getIMClient().getBridge().getHostUtils().postTaskAfterBootFinish("IMDBManager_needUseSplitDb", new ALambdaS872S0100000_41(this, 64));
                        this.b = uid;
                    } else {
                        this.b = uid;
                    }
                }
            }
        }
        return this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.Integer, java.lang.Long> i3() {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.splitdb.IMDBManager.i3():kotlin.Pair");
    }

    public final IMMessageDBHelper l3(int i) {
        if (i >= 0 && i < k3().size()) {
            return k3().get(i);
        }
        return null;
    }

    public final int m3(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return Math.abs(conversationId.hashCode()) % k3().size();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMDBManager(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.b = -1L;
        this.c = new IMConvDBHelper(imSdkContext);
        this.d = new IMInfoDBHelper(imSdkContext);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(imSdkContext, 439));
    }

    public final void deleteDatabase(String from) {
        boolean zDeleteDatabase;
        Intrinsics.checkNotNullParameter(from, "from");
        List<BaseIMDBHelper> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(this.c, this.d);
        listMutableListOf.addAll(k3());
        for (BaseIMDBHelper baseIMDBHelper : listMutableListOf) {
            baseIMDBHelper.getClass();
            String strE3 = baseIMDBHelper.E3();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start delete ");
            sb.append(strE3);
            baseIMDBHelper.logi(StringBuilderCache.release(sb));
            baseIMDBHelper.close();
            Context context = baseIMDBHelper.getIMClient().getContext();
            if (context != null) {
                zDeleteDatabase = context.deleteDatabase(baseIMDBHelper.E3());
            } else {
                zDeleteDatabase = false;
            }
            baseIMDBHelper.getIMPerfMonitor().y3(strE3, from);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("end success: ");
            sb2.append(zDeleteDatabase);
            baseIMDBHelper.logi(StringBuilderCache.release(sb2));
        }
    }

    public final long h3(List<String> suffixList) {
        long jConvertToKB;
        File databasePath;
        Intrinsics.checkNotNullParameter(suffixList, "suffixList");
        List<BaseIMDBHelper> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(this.c, this.d);
        listMutableListOf.addAll(k3());
        long j = 0;
        for (BaseIMDBHelper baseIMDBHelper : listMutableListOf) {
            baseIMDBHelper.getClass();
            try {
                Context context = baseIMDBHelper.getIMClient().getContext();
                if (context != null && (databasePath = context.getDatabasePath(baseIMDBHelper.E3())) != null && databasePath.exists() && databasePath.isFile()) {
                    jConvertToKB = baseIMDBHelper.getCommonUtil().convertToKB(databasePath.length()) + 0;
                    try {
                        Iterator<T> it = suffixList.iterator();
                        while (it.hasNext()) {
                            File file = new File(databasePath.getParent(), (String) it.next());
                            if (file.exists() && file.isFile()) {
                                jConvertToKB += baseIMDBHelper.getCommonUtil().convertToKB(file.length());
                            }
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.sp.bas6", "gdbfitotsi", "java/lang/Exception", ProfileManager.VERSION);
                        baseIMDBHelper.loge("getDbFileTotalSize", e);
                        IMMonitor.LIZLLL(baseIMDBHelper.imSdkContext, e);
                        j += jConvertToKB;
                    }
                } else {
                    jConvertToKB = 0;
                }
            } catch (Exception e2) {
                e = e2;
                jConvertToKB = 0;
            }
            j += jConvertToKB;
        }
        return j;
    }
}
