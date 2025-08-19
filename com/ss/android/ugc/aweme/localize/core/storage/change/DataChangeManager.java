package com.ss.android.ugc.aweme.localize.core.storage.change;

import X.C377170Ejo;
import X.C377930El2;
import X.C378450Els;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeCoroutineTools;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes54.dex */
public final class DataChangeManager {
    public static final MutableSharedFlow<C377170Ejo> LIZ = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
    public static final MutableSharedFlow<C377930El2> LIZIZ = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
    public static final Map<String, MutableSharedFlow<C378450Els<?>>> LIZJ = new ConcurrentHashMap();

    public static void LIZ(C377170Ejo event) {
        Intrinsics.checkNotNullParameter(event, "event");
        BuildersKt__Builders_commonKt.launch$default(LocalizeCoroutineTools.LIZ(), null, null, new DataChangeManager$notifyBatchSync$1(event, null), 3, null);
    }

    public static void LIZIZ(C377930El2 info) {
        Intrinsics.checkNotNullParameter(info, "info");
        BuildersKt__Builders_commonKt.launch$default(LocalizeCoroutineTools.LIZ(), null, null, new DataChangeManager$notifyChange$1(info, null), 3, null);
    }

    public static void LIZJ(String table, Function0 block) {
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(block, "block");
        MutableSharedFlow mutableSharedFlow = (MutableSharedFlow) ((ConcurrentHashMap) LIZJ).get(table);
        if (mutableSharedFlow == null || mutableSharedFlow.getSubscriptionCount().getValue().intValue() <= 0) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LocalizeCoroutineTools.LIZ(), null, null, new DataChangeManager$notifyDetailChangeIfNeed$1(mutableSharedFlow, block, null), 3, null);
    }
}
