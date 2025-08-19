package com.ss.android.ugc.push.permission_dialog.pushnotification;

import X.C01GU;
import X.C1105530elY;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushConfig;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS44S2000000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes19.dex */
public class CommonPushNotification extends BasePushNotification<C01GU> implements IInnerPushHandler {
    @Override // com.ss.android.ugc.push.permission_dialog.pushnotification.BasePushNotification
    public void preShowNotification(C01GU c01gu, String taskName) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonPushNotification(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.push.permission_dialog.pushnotification.BasePushNotification
    public void showNotification(C01GU c01gu, BitmapDrawable bitmapDrawable, final String taskName) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        final String str = "";
        if (!isFirstShow().getAndSet(false)) {
            return;
        }
        final String str2 = "";
        InnerPushService.createIInnerPushServicebyMonsterPlugin(false).showLocalInnerPush(new InnerPushConfig(new CommonPushContent(new ALambdaS44S2000000_25(taskName, "", 2), new Function0<Unit>() { // from class: com.ss.android.ugc.push.permission_dialog.pushnotification.CommonPushNotification.showNotification.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("click, schema = ");
                sb.append(str);
                ALog.i("CommonPushNotification", StringBuilderCache.release(sb));
                SmartRouter.buildRoute(this.getContext(), str).open();
                C1105530elY.LIZ(0, 0, "main_btn", taskName, str2);
                return Unit.INSTANCE;
            }
        }, null, buildDuxPush("", "", "", "", bitmapDrawable)), new CommonPushWidget(getContext()), "ug_common_push", InnerPushPriority.Priority60, 5000, true, KickInnerPushPolicy.None, false, true, false, 180000, 30, 0, AFLambdaS346S0000000_48.get$arr$(359)), this);
    }
}
