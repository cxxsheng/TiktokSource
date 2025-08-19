package com.tt.miniapp.trust;

import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.tt.miniapp.event.Event;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS0S3111000_11;
import kotlin.jvm.internal.ALambdaS140S1200000_11;
import kotlin.jvm.internal.ALambdaS33S1101000_11;
import kotlin.jvm.internal.ALambdaS81S1300000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class TrustEventHelper {
    public static final TrustEventHelper INSTANCE = new TrustEventHelper();

    public final void mpLifeCustomerServiceBtnClickSuccess(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        BdpPool.execute(BdpTask.TaskType.CPU, new ALambdaS842S0100000_11(appContext, 668));
    }

    public final void mpLifeCustomerServiceBtnShow(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        BdpPool.execute(BdpTask.TaskType.CPU, new ALambdaS842S0100000_11(appContext, 669));
    }

    public final void mpDisclaimerCloseClick(BdpAppContext bdpAppContext, String str, Boolean bool) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        BdpPool.execute(BdpTask.TaskType.CPU, new ALambdaS140S1200000_11(bdpAppContext, str, bool, 27));
    }

    public final void mpDisclaimerToastShow(BdpAppContext bdpAppContext, String str, Boolean bool) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        BdpPool.execute(BdpTask.TaskType.CPU, new ALambdaS140S1200000_11(bdpAppContext, str, bool, 28));
    }

    public final void mpLifeCustomerServiceBtnClickFail(BdpAppContext appContext, int i, String str) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        BdpPool.execute(BdpTask.TaskType.CPU, new ALambdaS33S1101000_11(appContext, i, str, 4));
    }

    public final void mpOrderReminderCloseClick(BdpAppContext bdpAppContext, DistrustUIType distrustUIType, String str, Boolean bool) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        Intrinsics.checkNotNullParameter(distrustUIType, "distrustUIType");
        BdpPool.execute(BdpTask.TaskType.CPU, new ALambdaS81S1300000_11(bdpAppContext, distrustUIType, str, bool, 13));
    }

    public final void mpOrderReminderShow(BdpAppContext bdpAppContext, DistrustUIType distrustUIType, String str, Boolean bool) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        Intrinsics.checkNotNullParameter(distrustUIType, "distrustUIType");
        BdpPool.execute(BdpTask.TaskType.CPU, new ALambdaS81S1300000_11(bdpAppContext, distrustUIType, str, bool, 14));
    }

    public final void mpH5ReminderCloseClick(SchemaInfo schemaInfo, int i, String str, String str2, String str3, boolean z) {
        BdpPool.execute(BdpTask.TaskType.CPU, new ALambdaS0S3111000_11(schemaInfo, str, i, str2, str3, z, 0));
    }

    public final void mpH5ReminderContinueClick(SchemaInfo schemaInfo, int i, String str, String str2, String str3, boolean z) {
        BdpPool.execute(BdpTask.TaskType.CPU, new ALambdaS0S3111000_11(schemaInfo, str, i, str2, str3, z, 1));
    }

    public final void mpH5ReminderShow(SchemaInfo schemaInfo, int i, String str, String str2, String str3, boolean z) {
        BdpPool.execute(BdpTask.TaskType.CPU, new ALambdaS0S3111000_11(schemaInfo, str, i, str2, str3, z, 2));
    }

    public final void mpQueryStyleDetail(final BdpAppContext bdpAppContext, final String type, final String str, final boolean z, final String str2, final long j, final String str3) {
        Intrinsics.checkNotNullParameter(type, "type");
        BdpPool.execute(BdpTask.TaskType.CPU, new Function0<Unit>() { // from class: com.tt.miniapp.trust.TrustEventHelper.mpQueryStyleDetail.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                Boolean boolValueOf;
                long totalDuration;
                String str4;
                int i;
                LoadStateManager loadStateManager;
                LaunchScheduler launchScheduler;
                BdpAppContext bdpAppContext2 = bdpAppContext;
                if (bdpAppContext2 != null && (launchScheduler = (LaunchScheduler) bdpAppContext2.getService(LaunchScheduler.class)) != null) {
                    boolValueOf = Boolean.valueOf(launchScheduler.isHotLaunch());
                } else {
                    boolValueOf = null;
                }
                BdpAppContext bdpAppContext3 = bdpAppContext;
                if (bdpAppContext3 != null && (loadStateManager = (LoadStateManager) bdpAppContext3.getService(LoadStateManager.class)) != null) {
                    totalDuration = loadStateManager.getTotalDuration();
                } else {
                    totalDuration = -1;
                }
                Event.Builder builder = Event.builder("mp_query_style_detail", bdpAppContext, null, null);
                builder.kv("version", str);
                builder.kv("type", type);
                if (z) {
                    str4 = "success";
                } else {
                    str4 = "fail";
                }
                builder.kv("result_type", str4);
                builder.kv("from", str2);
                builder.kv("duration", Long.valueOf(j));
                builder.kv("totalDuration", Long.valueOf(totalDuration));
                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    i = 0;
                } else if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                    i = 1;
                } else {
                    i = -1;
                }
                builder.kv("cold_launch", Integer.valueOf(i));
                builder.kv("message", str3);
                builder.flush();
                return Unit.INSTANCE;
            }
        });
    }

    public final void mpTrustIsolateDetail(final BdpAppContext bdpAppContext, final SchemaInfo schemaInfo, final String str, final String str2, final String str3, final String str4, final String str5, final int i, final String str6, final String str7, final Boolean bool) {
        BdpPool.execute(BdpTask.TaskType.CPU, new Function0<Unit>() { // from class: com.tt.miniapp.trust.TrustEventHelper.mpTrustIsolateDetail.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                int i2;
                Event.Builder builder = Event.builder("mp_trust_isolate_detail", bdpAppContext, schemaInfo, null);
                builder.kv("mp_name", str);
                builder.kv("level", str2);
                builder.kv("industry", str3);
                builder.kv("quotas", str4);
                builder.kv("quotas_meet", str5);
                builder.kv("is_valid", Integer.valueOf(i));
                builder.kv("intercept_task_id", str6);
                builder.kv("version", str7);
                if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    i2 = 1;
                } else if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
                    i2 = 0;
                } else {
                    i2 = -1;
                }
                builder.kv("is_v3", Integer.valueOf(i2));
                builder.flush();
                return Unit.INSTANCE;
            }
        });
    }
}
