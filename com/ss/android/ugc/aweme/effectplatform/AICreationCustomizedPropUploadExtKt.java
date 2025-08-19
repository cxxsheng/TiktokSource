package com.ss.android.ugc.aweme.effectplatform;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AICreationCustomizedPropUploadExtKt {
    public static final void LIZ(final int i, final int i2, final long j, final String str, final Integer num, final String str2, final String[] strArr, final boolean z) {
        CreativeMonitorExperiment.LJII("ai_creation_customized_add", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.effectplatform.AICreationCustomizedPropUploadExtKt$mobAICreationCustomizedAdd$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) throws IOException {
                String strJoinToString$default;
                String str3;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("stage", i);
                creativeMobEvent.appendParam("status", i2);
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("effect_id", str);
                creativeMobEvent.appendParam("error_code", num);
                creativeMobEvent.appendParam("customized_id", str2);
                String[] strArr2 = strArr;
                if (strArr2 != null) {
                    strJoinToString$default = ArraysKt___ArraysKt.joinToString$default(strArr2, Constants.ACCEPT_TIME_SEPARATOR_SP, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                } else {
                    strJoinToString$default = null;
                }
                creativeMobEvent.appendParam("keywords", strJoinToString$default);
                if (z) {
                    str3 = ProfileManager.VERSION;
                } else {
                    str3 = "0";
                }
                creativeMobEvent.appendParam("is_multi_style", str3);
                return Unit.INSTANCE;
            }
        });
    }
}
