package com.bytedance.bdp.appbase.settings;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.core.IAppInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS9S3000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BdpSettingsEventHelper {
    public static final BdpSettingsEventHelper INSTANCE = new BdpSettingsEventHelper();

    public static void LIZ(String bdpAppId, String from, String reason) {
        Intrinsics.checkNotNullParameter(bdpAppId, "bdpAppId");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(reason, "reason");
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS9S3000000_11(bdpAppId, from, reason, 0));
    }

    public final void mpSettingsOptResult(final String bdpAppId, final int i, final long j, final String key, final String result, final long j2, final long j3) {
        Intrinsics.checkNotNullParameter(bdpAppId, "bdpAppId");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(result, "result");
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_settings_get_result", (IAppInfo) null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: X.0Iam
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public final void lazyParams() {
                kv("bdp_id", bdpAppId);
                kv("index", Integer.valueOf(i));
                kv("duration", Long.valueOf(j));
                kv("key", key);
                kv("settings_time", Long.valueOf(j2));
                kv("settings_interval_time", Long.valueOf(j3));
                kv("result", result);
            }
        });
        builder.build().flush();
    }

    public static void LIZIZ(final long j, final long j2, final int i, final String bdpAppId, final String result, final String errorMsg, final String from, final int i2) {
        Intrinsics.checkNotNullParameter(bdpAppId, "bdpAppId");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(from, "from");
        BdpPool.executeQuickly(new Function0<Unit>() { // from class: com.bytedance.bdp.appbase.settings.BdpSettingsEventHelper$mpSettingsRequestResult$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_settings_request_result", (IAppInfo) null);
                builder.kv("bdp_id", bdpAppId);
                builder.kv("duration", Long.valueOf(j));
                builder.kv("result_type", result);
                builder.kv("settings_time", Long.valueOf(j2));
                builder.kv("error_code", Integer.valueOf(i));
                builder.kv("error_msg", errorMsg);
                builder.kv("from", from);
                builder.kv("index", Integer.valueOf(i2));
                builder.build().flush();
                return Unit.INSTANCE;
            }
        });
    }
}
