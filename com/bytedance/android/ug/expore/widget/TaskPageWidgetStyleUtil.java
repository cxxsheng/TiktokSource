package com.bytedance.android.ug.expore.widget;

import X.C1117470f4o;
import X.C1117480f4p;
import X.C1117500f4r;
import X.C1117590f50;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import android.widget.RemoteViews;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.widget.experiment.TaskPageWidgetUIOptExp;
import com.bytedance.android.ug.expore.widget.incentive.TaskPageAppWidgetHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class TaskPageWidgetStyleUtil {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Integer] */
    public static int LIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = Integer.valueOf(R.drawable.__res_0x7f081870);
        callScope.setHasMatched(true);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Integer.valueOf(R.drawable.__res_0x7f080166);
        }
        return ((Number) callScope.getCallResult().value).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Boolean] */
    public static boolean LJII() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(((Boolean) TaskPageWidgetUIOptExp.LIZ.getValue()).booleanValue());
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    public static boolean LJI(C1117590f50 c1117590f50) {
        List<C1117500f4r> listLJII;
        C1117500f4r c1117500f4r;
        Integer numLJIILLIIL;
        if (!C1117470f4o.LIZIZ(c1117590f50) || (listLJII = c1117590f50.LJII()) == null || (c1117500f4r = (C1117500f4r) CollectionsKt___CollectionsKt.getOrNull(listLJII, 0)) == null || (numLJIILLIIL = c1117500f4r.LJIILLIIL()) == null || numLJIILLIIL.intValue() != 1) {
            return false;
        }
        return true;
    }

    public static RemoteViews LIZIZ(Context context, int i, AppWidgetKey appWidgetKey) {
        RemoteViews remoteViews;
        if (LJII()) {
            remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d00a0);
        } else if (DeviceUtils.isVivo()) {
            remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d0c45);
        } else {
            remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d0098);
        }
        TaskPageAppWidgetActionNew taskPageAppWidgetActionNew = TaskPageAppWidgetActionNew.f;
        taskPageAppWidgetActionNew.LJJIJL();
        remoteViews.setOnClickPendingIntent(R.id.be, taskPageAppWidgetActionNew.LJIILLIIL(i, context, appWidgetKey, "snssdk1128://feed?from_widget=task_page_widget", "feed_default", "widget", "click_schema_lhft_50576730a", null));
        return remoteViews;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, android.widget.RemoteViews] */
    /* JADX WARN: Type inference failed for: r4v2, types: [T, android.widget.RemoteViews] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    public static RemoteViews LIZLLL(Context context, int i, AppWidgetKey widgetKey) {
        ?? remoteViews;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widgetKey, "widgetKey");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = LIZIZ(context, i, widgetKey);
        callScope.setHasMatched(true);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (LJII()) {
                remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d35e4);
            } else if (DeviceUtils.isVivo()) {
                remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d35e5);
            } else {
                remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d0077);
            }
            TaskPageAppWidgetActionNew taskPageAppWidgetActionNew = TaskPageAppWidgetActionNew.f;
            taskPageAppWidgetActionNew.LJJIJL();
            PendingIntent pendingIntentLJIILLIIL = taskPageAppWidgetActionNew.LJIILLIIL(i, context, widgetKey, "snssdk2329://router/proxy?_proxy_id_=luckycat_task_page&enter_from=task_page_widget&bdx_launch_mode=remove_same_page", "task_default", "widget", "click_schema_lhft_50576730a", null);
            remoteViews.setViewVisibility(R.id.bc, 0);
            remoteViews.setViewVisibility(R.id.bd, 8);
            remoteViews.setViewVisibility(R.id.be, 8);
            remoteViews.setOnClickPendingIntent(R.id.bc, pendingIntentLJIILLIIL);
            callResult.value = remoteViews;
        }
        return (RemoteViews) callScope.getCallResult().value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, android.widget.RemoteViews] */
    /* JADX WARN: Type inference failed for: r4v2, types: [T, android.widget.RemoteViews] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    public static RemoteViews LJ(Context context, int i, AppWidgetKey widgetKey) {
        ?? remoteViews;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widgetKey, "widgetKey");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = LIZIZ(context, i, widgetKey);
        callScope.setHasMatched(true);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (LJII()) {
                remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d35e4);
            } else if (DeviceUtils.isVivo()) {
                remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d35e5);
            } else {
                remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d0077);
            }
            TaskPageAppWidgetActionNew taskPageAppWidgetActionNew = TaskPageAppWidgetActionNew.f;
            taskPageAppWidgetActionNew.LJJIJL();
            PendingIntent pendingIntentLJIILLIIL = taskPageAppWidgetActionNew.LJIILLIIL(i, context, widgetKey, "snssdk2329://feed?from_widget=task_page_widget", "feed_default", "widget", "click_schema_lhft_50576730a", null);
            remoteViews.setViewVisibility(R.id.bc, 8);
            remoteViews.setViewVisibility(R.id.bd, 8);
            remoteViews.setViewVisibility(R.id.be, 0);
            remoteViews.setOnClickPendingIntent(R.id.be, pendingIntentLJIILLIIL);
            callResult.value = remoteViews;
        }
        return (RemoteViews) callScope.getCallResult().value;
    }

    public static Bitmap LJIIIIZZ(AppWidgetKey appWidgetKey, Context context, RemoteViews remoteViews, C1117480f4p c1117480f4p) {
        try {
            View viewApply = remoteViews.apply(context, null);
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            viewApply.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            viewApply.layout(0, 0, viewApply.getMeasuredWidth(), viewApply.getMeasuredHeight());
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(viewApply.getMeasuredWidth(), viewApply.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            viewApply.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.tas22", "rem1vietbit", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            Keva keva = TaskPageAppWidgetHelper.LIZ;
            TaskPageAppWidgetHelper.LJIIZILJ(appWidgetKey.getValue(), "red_packet_ui_opt", c1117480f4p, "", message);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("remoteViewsToBitmap, err msg = ");
            sb.append(message);
            ALog.e("TaskPageWidgetStyleUtil", StringBuilderCache.release(sb));
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(android.content.Context r15, X.C1117590f50 r16, int r17, final android.app.PendingIntent r18, final java.lang.String r19, final java.lang.String r20, final kotlin.jvm.functions.Function2 r21) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            java.lang.String r0 = "response"
            r1 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "pendingIntent"
            r12 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "widgetKeyValue"
            r13 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "tag"
            r14 = r20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.String r0 = "callback"
            r6 = r21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.List r2 = r1.LJII()
            r0 = 0
            r1 = 0
            if (r2 == 0) goto Ld1
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r2, r0)
            X.0f4r r0 = (X.C1117500f4r) r0
            if (r0 == 0) goto Ld1
            java.lang.Integer r8 = r0.LJIIIIZZ()
            java.lang.String r2 = r0.LJFF()
            java.util.List r7 = r0.LJIIIZ()
            java.lang.Integer r10 = r0.LJ()
            if (r8 == 0) goto Ld1
            int r0 = r8.intValue()
            if (r0 <= 0) goto Ld1
            if (r10 == 0) goto Ld1
            int r0 = r10.intValue()
            if (r0 <= 0) goto Ld1
            if (r2 == 0) goto Ld1
            int r0 = r2.length()
            if (r0 == 0) goto Ld1
            int r5 = r10.intValue()
            int r3 = r8.intValue()
            r4 = 50
            if (r5 != r4) goto L9f
            r0 = 60
            if (r3 != r0) goto Lcb
            r0 = 2131575779(0x7f0d43e3, float:1.8777364E38)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
        L77:
            if (r3 == 0) goto Lcb
            android.widget.RemoteViews r11 = new android.widget.RemoteViews
            java.lang.String r0 = r15.getPackageName()
            r1 = r17
            r11.<init>(r0, r1)
            android.widget.RemoteViews r9 = new android.widget.RemoteViews
            java.lang.String r1 = r15.getPackageName()
            int r0 = r3.intValue()
            r9.<init>(r1, r0)
            com.example.ug.explore.api.widget.utils.gifview.WidgetUiUtils r0 = com.example.ug.explore.api.widget.utils.gifview.WidgetUiUtils.LIZ
            com.bytedance.android.ug.expore.widget.TaskPageWidgetStyleUtil$getGifStyle$1 r5 = new com.bytedance.android.ug.expore.widget.TaskPageWidgetStyleUtil$getGifStyle$1
            r5.<init>()
            r0.getClass()
            com.example.ug.explore.api.widget.utils.gifview.WidgetUiUtils.LIZ(r2, r5)
            return
        L9f:
            r0 = 40
            if (r5 != r0) goto Lad
            if (r3 != r4) goto Lbf
            r0 = 2131575778(0x7f0d43e2, float:1.8777362E38)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            goto L77
        Lad:
            if (r5 == r0) goto Lbf
            r0 = 20
            if (r5 != r0) goto Lcb
            r0 = 100
            if (r3 != r0) goto Lcb
            r0 = 2131575777(0x7f0d43e1, float:1.877736E38)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            goto L77
        Lbf:
            r0 = 75
            if (r3 != r0) goto Lcb
            r0 = 2131575780(0x7f0d43e4, float:1.8777366E38)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            goto L77
        Lcb:
            java.lang.String r0 = "layoutId is null"
            r6.invoke(r1, r0)
            return
        Ld1:
            java.lang.String r0 = "params error"
            r6.invoke(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.expore.widget.TaskPageWidgetStyleUtil.LIZJ(android.content.Context, X.0f50, int, android.app.PendingIntent, java.lang.String, java.lang.String, kotlin.jvm.functions.Function2):void");
    }

    public static boolean LJFF(Context context, RemoteViews remoteViews, C1117500f4r c1117500f4r, int i, AppWidgetKey appWidgetKey, int i2, Bitmap bitmap) {
        RemoteViews remoteViews2;
        int iIntValue;
        String strLJIIJJI = c1117500f4r.LJIIJJI();
        if (strLJIIJJI == null || strLJIIJJI.length() == 0) {
            return false;
        }
        String strLIZIZ = c1117500f4r.LIZIZ();
        String str = "";
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        TaskPageAppWidgetActionNew taskPageAppWidgetActionNew = TaskPageAppWidgetActionNew.f;
        taskPageAppWidgetActionNew.LJJIJL();
        PendingIntent pendingIntentLJIILLIIL = taskPageAppWidgetActionNew.LJIILLIIL(i2, context, appWidgetKey, strLJIIJJI, strLIZIZ, "widget", "click_schema_lhft_50576730a", null);
        if (DeviceUtils.isVivo()) {
            remoteViews2 = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d35e2);
        } else {
            remoteViews2 = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d0075);
        }
        Integer numLIZLLL = c1117500f4r.LIZLLL();
        if (numLIZLLL != null) {
            iIntValue = numLIZLLL.intValue();
        } else {
            iIntValue = -1;
        }
        remoteViews2.setOnClickPendingIntent(R.id.fi, pendingIntentLJIILLIIL);
        remoteViews.removeAllViews(i);
        remoteViews.addView(i, remoteViews2);
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    return false;
                }
                remoteViews2.setViewVisibility(R.id.kn, 8);
                remoteViews2.setViewVisibility(R.id.km, 8);
                remoteViews2.setViewVisibility(R.id.kl, 0);
                String strLIZJ = c1117500f4r.LIZJ();
                if (strLIZJ == null) {
                    strLIZJ = "";
                }
                remoteViews2.setTextViewText(R.id.tv_desc, strLIZJ);
                String strLJIIZILJ = c1117500f4r.LJIIZILJ();
                if (strLJIIZILJ != null) {
                    str = strLJIIZILJ;
                }
                remoteViews2.setTextViewText(R.id.kx, str);
                return true;
            }
            remoteViews2.setViewVisibility(R.id.kl, 8);
            remoteViews2.setViewVisibility(R.id.km, 8);
            remoteViews2.setViewVisibility(R.id.kn, 0);
            Integer numLJIILIIL = c1117500f4r.LJIILIIL();
            Integer numLJIILJJIL = c1117500f4r.LJIILJJIL();
            if (numLJIILIIL == null || numLJIILIIL.intValue() <= 0 || numLJIILJJIL == null || (numLJIILJJIL.intValue() != 0 && numLJIILJJIL.intValue() != 1)) {
                return false;
            }
            Pair pairLIZ = C1117470f4o.LIZ(numLJIILIIL.intValue(), numLJIILJJIL.intValue());
            if (Intrinsics.areEqual(pairLIZ.getSecond(), "元")) {
                remoteViews2.setImageViewResource(R.id.koi, R.drawable.__res_0x7f085d1b);
                remoteViews2.setViewVisibility(R.id.kv, 0);
                remoteViews2.setTextViewText(R.id.kv, (CharSequence) pairLIZ.getSecond());
            } else {
                remoteViews2.setImageViewResource(R.id.koi, R.drawable.__res_0x7f08015b);
                remoteViews2.setViewVisibility(R.id.kv, 8);
            }
            remoteViews2.setTextViewText(R.id.x6z, (CharSequence) pairLIZ.getFirst());
            String strLIZJ2 = c1117500f4r.LIZJ();
            if (strLIZJ2 != null) {
                str = strLIZJ2;
            }
            remoteViews2.setTextViewText(R.id.ku, str);
            return true;
        }
        remoteViews2.setViewVisibility(R.id.kn, 8);
        remoteViews2.setViewVisibility(R.id.kl, 8);
        remoteViews2.setViewVisibility(R.id.km, 0);
        if (bitmap != null && !bitmap.isRecycled()) {
            try {
                remoteViews2.setImageViewBitmap(R.id.cc, bitmap);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.tas22", "isrefbubviesuc", "java/lang/Exception", ProfileManager.VERSION);
                remoteViews2.setImageViewResource(R.id.cc, R.drawable.__res_0x7f080167);
            }
        } else {
            remoteViews2.setImageViewResource(R.id.cc, R.drawable.__res_0x7f080167);
        }
        String strLIZJ3 = c1117500f4r.LIZJ();
        if (strLIZJ3 != null) {
            str = strLIZJ3;
        }
        remoteViews2.setTextViewText(R.id.i9, str);
        return true;
    }
}
