package com.bytedance.android.shopping.mall.homepage.tools;

import X.C2068807wp;
import X.C588060MvB;
import X.C588210MvQ;
import com.bytedance.android.ec.hybrid.data.ECHybridDataEngine;
import com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class DataEngineExtKt {
    public static final void LIZ(final ECHybridDataEngine eCHybridDataEngine, C588060MvB c588060MvB, Map<String, ? extends Object> clientParams, long j, final List<String> apiKeyList, final C2068807wp c2068807wp, final ECHybridNetworkTask.Callback callback) {
        C588210MvQ c588210MvQLIZ;
        Intrinsics.checkNotNullParameter(eCHybridDataEngine, "<this>");
        Intrinsics.checkNotNullParameter(clientParams, "clientParams");
        Intrinsics.checkNotNullParameter(apiKeyList, "apiKeyList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (c588060MvB != null && (c588210MvQLIZ = c588060MvB.LIZ()) != null && !c588210MvQLIZ.LIZIZ.LIZ()) {
            c588210MvQLIZ.LJFF(apiKeyList, clientParams, j, new Function0<Unit>() { // from class: com.bytedance.android.shopping.mall.homepage.tools.DataEngineExtKt$fetchListWithDynamicParams$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    eCHybridDataEngine.LIZIZ(apiKeyList, c2068807wp, callback);
                    return Unit.INSTANCE;
                }
            });
        } else {
            eCHybridDataEngine.fetchList(apiKeyList, callback);
        }
    }
}
