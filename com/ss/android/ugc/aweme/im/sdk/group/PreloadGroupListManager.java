package com.ss.android.ugc.aweme.im.sdk.group;

import X.C1835430xko;
import X.C1838770xqC;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class PreloadGroupListManager {
    public static volatile boolean LIZ;
    public static volatile FetchGroupListResult LIZIZ;

    public static void LIZ(String from, boolean z) {
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEnablePreload, from: ");
        sb.append(from);
        sb.append(", enable: ");
        sb.append(z);
        IMLog.i(StringBuilderCache.release(sb));
        LIZ = z;
        if (!LIZ) {
            LIZIZ = null;
        } else {
            if (LIZIZ != null) {
                return;
            }
            C1835430xko c1835430xko = C1838770xqC.LIZ;
            C1838770xqC.LJFF(0L, 20L, (PreloadGroupListManager$setEnablePreload$1) new Function4<List<Conversation>, Long, Boolean, IMError, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.group.PreloadGroupListManager$setEnablePreload$1
                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(List<Conversation> list, Long l, Boolean bool, IMError iMError) {
                    int i;
                    List<Conversation> list2 = list;
                    long jLongValue = l.longValue();
                    boolean zBooleanValue = bool.booleanValue();
                    IMError iMError2 = iMError;
                    if (PreloadGroupListManager.LIZ) {
                        PreloadGroupListManager.LIZIZ = new FetchGroupListResult();
                        FetchGroupListResult fetchGroupListResult = PreloadGroupListManager.LIZIZ;
                        if (fetchGroupListResult != null) {
                            fetchGroupListResult.setResult(list2);
                            fetchGroupListResult.setNextCursor(jLongValue);
                            fetchGroupListResult.setHasMore(zBooleanValue);
                            fetchGroupListResult.setError(iMError2);
                            if (fetchGroupListResult.getResult() != null && fetchGroupListResult.getError() == null) {
                                i = 1;
                            } else {
                                i = 2;
                            }
                            fetchGroupListResult.setStatus(i);
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
