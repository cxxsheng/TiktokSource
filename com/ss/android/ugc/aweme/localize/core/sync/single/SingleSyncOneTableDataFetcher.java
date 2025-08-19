package com.ss.android.ugc.aweme.localize.core.sync.single;

import X.C376740Ej7;
import X.C376750Ej8;
import X.C376880EjL;
import X.C377050Ejc;
import X.InterfaceC377340Ek5;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeLog;
import com.ss.android.ugc.aweme.localize.core.sync.SyncQuantityMode;
import com.ss.android.ugc.aweme.localize.service.tabledefine.SyncMode;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class SingleSyncOneTableDataFetcher {
    public final String LIZ;
    public final C376740Ej7 LIZIZ;
    public final SyncQuantityMode LIZJ;

    public final C377050Ejc LIZ() {
        return new C377050Ejc(false, this.LIZ, new C376750Ej8(this.LIZ, SyncMode.Single, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), null, false));
    }

    public final void LIZLLL(String str) {
        ConcurrentHashMap<String, InterfaceC377340Ek5> concurrentHashMap = LocalizeLog.LIZ;
        InterfaceC377340Ek5 interfaceC377340Ek5LIZLLL = LocalizeLog.LIZLLL(this.LIZ);
        C376880EjL c376880EjL = C376880EjL.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ.LIZJ);
        sb.append(" , ");
        sb.append(str);
        interfaceC377340Ek5LIZLLL.LIZ(c376880EjL, StringBuilderCache.release(sb));
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:28:0x00f0
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:34:0x010c, B:42:0x0122], limit reached: 71 */
    /* JADX WARN: Path cross not found for [B:42:0x0122, B:34:0x010c], limit reached: 71 */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01b2  */
    /* JADX WARN: Type inference failed for: r14v1, types: [X.0Ejq] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00e8 -> B:32:0x0105). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(kotlin.coroutines.Continuation<? super kotlin.Result<? extends java.util.List<com.ss.android.ugc.aweme.localize.data.network.model.LocalizeSingleSyncResponse>>> r21) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.localize.core.sync.single.SingleSyncOneTableDataFetcher.LIZJ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(kotlin.coroutines.Continuation<? super X.C377050Ejc> r17) {
        /*
            Method dump skipped, instructions count: 539
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.localize.core.sync.single.SingleSyncOneTableDataFetcher.LIZIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public SingleSyncOneTableDataFetcher(String tableName, C376740Ej7 syncContext, SyncQuantityMode syncQuantityMode) {
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        Intrinsics.checkNotNullParameter(syncContext, "syncContext");
        Intrinsics.checkNotNullParameter(syncQuantityMode, "syncQuantityMode");
        this.LIZ = tableName;
        this.LIZIZ = syncContext;
        this.LIZJ = syncQuantityMode;
    }
}
