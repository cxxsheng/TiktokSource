package com.bytedance.android.ug.expore.widget.incentive;

import X.AbstractC1113390eyE;
import X.C1111090euW;
import X.C1117480f4p;
import X.C1117500f4r;
import X.C1117520f4t;
import X.C1117590f50;
import X.C1117620f53;
import X.C1117640f55;
import X.C1117710f5C;
import X.C398180Fcb;
import X.C464620I3t;
import X.InterfaceC464590I3q;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RemoteViews;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.widget.TaskPageWidgetRefreshApi;
import com.bytedance.android.ug.expore.widget.experiment.TaskPageWidgetSettings;
import com.bytedance.android.ug.expore.widget.guide.TaskPageWidgetGuideManage;
import com.bytedance.android.ug.expore.widget.incentive.TaskPageApp11WidgetAction;
import com.bytedance.android.ug.expore.widget.incentive.TaskPageAppWidgetHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.experiment.CoinWidgetRefreshOptExp;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes19.dex */
public final class TaskPageApp11WidgetAction extends AbstractC1113390eyE {
    public static long i;
    public static volatile boolean j;
    public static volatile boolean k;
    public static final TaskPageApp11WidgetAction g = new TaskPageApp11WidgetAction();
    public static final AppWidgetKey h = AppWidgetKey.TASK_PAGE_APP_WIDGET_11;
    public static final C1117520f4t l = new C398180Fcb() { // from class: X.0f4t
        {
            TaskPageApp11WidgetAction taskPageApp11WidgetAction = TaskPageApp11WidgetAction.g;
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LJIIJJI(Context context, Bundle bundle) {
            Intrinsics.checkNotNullParameter(context, "context");
            Keva keva = TaskPageAppWidgetHelper.LIZ;
            AppWidgetKey appWidgetKey = TaskPageApp11WidgetAction.h;
            TaskPageAppWidgetHelper.LIZIZ(context, appWidgetKey);
            String uninstallType = appWidgetKey.getValue();
            Intrinsics.checkNotNullParameter(uninstallType, "uninstallType");
            TaskPageAppWidgetHelper.LIZ.storeString("task_page_app_widget_uninstall_type", uninstallType);
            TaskPageAppWidgetHelper.LIZJ(appWidgetKey);
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LIZJ(Context context, int i2, Bundle bundle) {
            Intrinsics.checkNotNullParameter(context, "context");
            super.LIZJ(context, i2, bundle);
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LIZIZ(Context context, Bundle bundle, int[] widgetIds) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
            C383510Eu2.LIZ(context, widgetIds);
            TaskPageApp11WidgetAction taskPageApp11WidgetAction = TaskPageApp11WidgetAction.g;
            TaskPageApp11WidgetAction.j = true;
            Keva keva = TaskPageAppWidgetHelper.LIZ;
            TaskPageAppWidgetHelper.LJIJI(context, TaskPageApp11WidgetAction.h);
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LJIIIZ(Context context, Bundle bundle, int[] widgetIds) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
            C383510Eu2.LIZJ(context, widgetIds);
            Keva keva = TaskPageAppWidgetHelper.LIZ;
            TaskPageAppWidgetHelper.LJIJI(context, TaskPageApp11WidgetAction.h);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v7, types: [T, android.os.Bundle] */
        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LJIIIIZZ(int i2, Context context, Bundle bundle, String addWidgetType) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(addWidgetType, "addWidgetType");
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                Keva keva = TaskPageAppWidgetHelper.LIZ;
                callResult.value = TaskPageAppWidgetHelper.LJ(TaskPageApp11WidgetAction.h);
            }
            TaskPageApp11WidgetAction.g.LJJIJ((Bundle) callScope.getCallResult().value, "install");
        }
    };

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final InterfaceC464590I3q LJIILL() {
        return l;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return AppWidgetKey.TASK_PAGE_APP_WIDGET_11;
    }

    @Override // X.AbstractC1113390eyE, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final long LJIJJLI() {
        long jLIZIZ = ((C1117620f53) CoinWidgetRefreshOptExp.LIZIZ.getValue()).LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPeriodTime is called, refreshPeriod= ");
        sb.append(jLIZIZ);
        ALog.i("TaskPageApp11WidgetAction", StringBuilderCache.release(sb));
        return jLIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String LJJJ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = "click_schema_lhft_50576730a";
        callScope.setHasMatched(true);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "click_schema_lhft_47628551a";
        }
        return (String) callScope.getCallResult().value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Object, java.lang.String] */
    public static String LJJJI(Context context) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        ?? string = context.getString(R.string.__res_0x7f110084);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        callResult.value = string;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            CallResult callResult2 = callScope.getCallResult();
            ?? string2 = context.getString(R.string.__res_0x7f1125c2);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            callResult2.value = string2;
        }
        return (String) callScope.getCallResult().value;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014 A[PHI: r3
      0x0014: PHI (r3v2 java.lang.String) = (r3v0 java.lang.String), (r3v3 java.lang.String) binds: [B:7:0x0012, B:5:0x000f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.AbstractC464630I3u> LJIL(final com.example.ug.explore.api.widget.AppWidgetKey r6, android.os.Bundle r7) {
        /*
            r5 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r4 = ""
            if (r7 == 0) goto L11
            java.lang.String r0 = "trigger_enter_from"
            java.lang.String r3 = r7.getString(r0)
            if (r3 != 0) goto L14
        L11:
            r3 = r4
            if (r7 == 0) goto L1d
        L14:
            java.lang.String r0 = "event_enter_from"
            java.lang.String r0 = r7.getString(r0)
            if (r0 == 0) goto L1d
            r4 = r0
        L1d:
            X.0f43 r2 = new X.0f43
            X.0exV r1 = new X.0exV
            r1.<init>()
            r1.LIZ(r6)
            X.0f4u r0 = new X.0f4u
            r0.<init>()
            r1.LIZIZ = r0
            X.0eyA r0 = new X.0eyA
            r0.<init>(r1)
            r2.<init>(r0)
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.expore.widget.incentive.TaskPageApp11WidgetAction.LJIL(com.example.ug.explore.api.widget.AppWidgetKey, android.os.Bundle):java.util.List");
    }

    public static Bitmap LJJJJ(Context context, RemoteViews remoteViews) {
        float f = 50;
        try {
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iRoundToInt, iRoundToInt2, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            View viewApply = remoteViews.apply(context, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewApply, new ViewGroup.LayoutParams(-2, -2));
            viewApply.measure(View.MeasureSpec.makeMeasureSpec(iRoundToInt, 1073741824), View.MeasureSpec.makeMeasureSpec(iRoundToInt2, 1073741824));
            viewApply.layout(0, 0, iRoundToInt, iRoundToInt2);
            viewApply.draw(canvas);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.inc4.tas17", "rem1vietbit", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("remoteViewsToBitmap, err msg=");
            sb.append(e.getMessage());
            ALog.e("TaskPageApp11WidgetAction", StringBuilderCache.release(sb));
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [T, kotlin.Unit] */
    public final void LJJJJJL(int i2, Context context) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        TaskPageApp11WidgetAction taskPageApp11WidgetAction = g;
        taskPageApp11WidgetAction.LJJJJIZL(context, "", "snssdk1128://feed?from_widget=task_page_widget", i2, "feed_default");
        ?? r4 = Unit.INSTANCE;
        callResult.value = r4;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            CallResult callResult2 = callScope.getCallResult();
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), R.drawable.__res_0x7f085cfa);
            AppWidgetKey appWidgetKey = h;
            Intrinsics.checkNotNull(bitmapDecodeResource);
            C464620I3t.LJ(i2, AbstractC1113390eyE.LJJIL(taskPageApp11WidgetAction, context, appWidgetKey, bitmapDecodeResource, LJJJI(context), i2, "snssdk2329://feed?from_widget=task_page_widget", null, taskPageApp11WidgetAction.LJJJ(), "feed_default", null, 576), null);
            callResult2.value = r4;
        }
        callScope.getCallResult();
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final Bundle LJIJ(int i2, Bundle bundle, Uri uri) {
        Keva keva = TaskPageAppWidgetHelper.LIZ;
        return TaskPageAppWidgetHelper.LJI(uri, "TaskPageApp11WidgetAction");
    }

    public final void LJJJJJ(final Context context, final int i2, final C1117590f50 c1117590f50, final String str) {
        final C1117500f4r c1117500f4r;
        String strLJIIJ;
        List<C1117500f4r> listLJII = c1117590f50.LJII();
        final String strLJIIJJI = null;
        if (listLJII != null) {
            c1117500f4r = (C1117500f4r) CollectionsKt___CollectionsKt.getOrNull(listLJII, 0);
            if (c1117500f4r != null) {
                strLJIIJ = c1117500f4r.LJIIJ();
                strLJIIJJI = c1117500f4r.LJIIJJI();
            }
            if (strLJIIJ == null && strLJIIJ.length() != 0 && strLJIIJJI != null && strLJIIJJI.length() != 0) {
                C1111090euW.LIZ(strLJIIJ, new Function2<Bitmap, Drawable, Unit>() { // from class: com.bytedance.android.ug.expore.widget.incentive.TaskPageApp11WidgetAction$showPictureStyle$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, Drawable drawable) {
                        Bitmap bitmap2 = bitmap;
                        String str2 = "";
                        if (bitmap2 != null && !bitmap2.isRecycled()) {
                            try {
                                TaskPageApp11WidgetAction taskPageApp11WidgetAction = TaskPageApp11WidgetAction.g;
                                Context context2 = context;
                                AppWidgetKey appWidgetKey = TaskPageApp11WidgetAction.h;
                                taskPageApp11WidgetAction.getClass();
                                String strLJJJI = TaskPageApp11WidgetAction.LJJJI(context2);
                                int i3 = i2;
                                String str3 = strLJIIJJI;
                                String strLJIJI = c1117500f4r.LJIJI();
                                if (strLJIJI == null) {
                                    strLJIJI = "";
                                }
                                String strLJJJ = taskPageApp11WidgetAction.LJJJ();
                                String strLIZIZ = c1117500f4r.LIZIZ();
                                if (strLIZIZ == null) {
                                    strLIZIZ = "";
                                }
                                C464620I3t.LJ(i2, AbstractC1113390eyE.LJJIL(taskPageApp11WidgetAction, context2, appWidgetKey, bitmap2, strLJJJI, i3, str3, strLJIJI, strLJJJ, strLIZIZ, null, 512), null);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.inc4.TaskPageApp11WidgetAction$showPictureStyle$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("showPictureStyle, errMsg=");
                                sb.append(e.getMessage());
                                ALog.e("TaskPageApp11WidgetAction", StringBuilderCache.release(sb));
                                Keva keva = TaskPageAppWidgetHelper.LIZ;
                                String value = TaskPageApp11WidgetAction.h.getValue();
                                C1117480f4p c1117480f4pLJI = c1117590f50.LJI();
                                String str4 = str;
                                String message = e.getMessage();
                                if (message != null) {
                                    str2 = message;
                                }
                                TaskPageAppWidgetHelper.LJIIZILJ(value, "picture", c1117480f4pLJI, str4, str2);
                            }
                        } else {
                            ALog.e("TaskPageApp11WidgetAction", "showPictureStyle, bitmap is null");
                            Keva keva2 = TaskPageAppWidgetHelper.LIZ;
                            TaskPageAppWidgetHelper.LJIIZILJ(TaskPageApp11WidgetAction.h.getValue(), "picture", c1117590f50.LJI(), str, "bitmap is null");
                        }
                        return Unit.INSTANCE;
                    }
                });
                return;
            } else {
                LJJJJI(this, context, i2, null, null, null, true, 28);
                ALog.e("TaskPageApp11WidgetAction", "showPictureStyle, imgUrl or jumpUrl is null");
            }
        }
        c1117500f4r = null;
        strLJIIJ = null;
        if (strLJIIJ == null) {
        }
        LJJJJI(this, context, i2, null, null, null, true, 28);
        ALog.e("TaskPageApp11WidgetAction", "showPictureStyle, imgUrl or jumpUrl is null");
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final RemoteViews LJIJJ(final Context context, final AppWidgetKey key, final int i2, Bundle bundle) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        if (key != AppWidgetKey.TASK_PAGE_APP_WIDGET_11) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key = ");
            sb.append(key);
            sb.append(",is not 11 widget,return");
            ALog.i("TaskPageApp11WidgetAction", StringBuilderCache.release(sb));
            return null;
        }
        AppWidgetUtils.LIZ.getClass();
        AppWidgetUtils.LIZIZ().getClass();
        if (!InstallStatusUtil.LJIIIIZZ(key)) {
            ALog.i("TaskPageApp11WidgetAction", "widget not installed,return");
            return null;
        }
        Keva keva = TaskPageAppWidgetHelper.LIZ;
        String strLJIIJJI = TaskPageAppWidgetHelper.LJIIJJI(key);
        if (bundle == null || (string = bundle.getString("data_from")) == null) {
            string = "onSystem";
        }
        if (TaskPageAppWidgetHelper.LIZ()) {
            LJJJIL(context, i2, true, null, string);
            C1117710f5C.LJFF(string, -104, key.getValue(), null, 0L, 0L, 56);
            ALog.i("TaskPageApp11WidgetAction", "is in basic scene,return");
            return null;
        }
        if (!TaskPageWidgetSettings.LIZ().getEnableUpdateAppWidgetTime()) {
            ALog.i("TaskPageApp11WidgetAction", "checkUpdateDuration is called, enableUpdateAppWidgetTime=false");
        } else {
            List<String> updateAppWidgetTimeScene = TaskPageWidgetSettings.LIZ().getUpdateAppWidgetTimeScene();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkUpdateDuration is called, updateAppWidgetTimeScene = ");
            sb2.append(updateAppWidgetTimeScene);
            sb2.append(", dataFrom = ");
            sb2.append(string);
            ALog.i("TaskPageApp11WidgetAction", StringBuilderCache.release(sb2));
            if (updateAppWidgetTimeScene != null && updateAppWidgetTimeScene.contains(string)) {
                ALog.i("TaskPageApp11WidgetAction", "checkUpdateDuration is called, start check update duration.");
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j2 = jCurrentTimeMillis - i;
                i = jCurrentTimeMillis;
                long updateAppWidgetTime = TaskPageWidgetSettings.LIZ().getUpdateAppWidgetTime();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("checkUpdateDuration is called, duration = ");
                sb3.append(j2);
                sb3.append(", updateAppWidgetTime = ");
                sb3.append(updateAppWidgetTime);
                sb3.append('.');
                ALog.i("TaskPageApp11WidgetAction", StringBuilderCache.release(sb3));
                if (j2 > 0 && j2 < updateAppWidgetTime) {
                    C1117710f5C.LJFF(string, -103, key.getValue(), null, 0L, 0L, 56);
                    ALog.i("TaskPageApp11WidgetAction", "is in interval,return");
                    return null;
                }
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("checkUpdateDuration is called, updateAppWidgetTimeScene is not contains dataFrom = ");
                sb4.append(string);
                ALog.i("TaskPageApp11WidgetAction", StringBuilderCache.release(sb4));
            }
        }
        if (k) {
            C1117710f5C.LJFF(string, -102, key.getValue(), null, 0L, 0L, 56);
            ALog.i("TaskPageApp11WidgetAction", "is refreshing, return");
            return null;
        }
        k = true;
        final long jCurrentTimeMillis2 = System.currentTimeMillis();
        final String str = string;
        ((TaskPageWidgetRefreshApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(TaskPageWidgetRefreshApi.class)).getTaskPageWidgetRefreshResponse(TaskPageAppWidgetHelper.LJII(), TaskPageWidgetGuideManage.LIZ(), "one_multi_one", strLJIIJJI, key.getValue(), j, string, TaskPageAppWidgetHelper.LJIIIIZZ(key), TaskPageAppWidgetHelper.LJIIJ(key), TaskPageAppWidgetHelper.LJIIIZ(key), TaskPageAppWidgetHelper.LJFF(key)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<C1117640f55<C1117590f50>>() { // from class: X.0f4y
            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onComplete() {
                TaskPageApp11WidgetAction taskPageApp11WidgetAction = TaskPageApp11WidgetAction.g;
                TaskPageApp11WidgetAction.j = false;
                TaskPageApp11WidgetAction.k = false;
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                TaskPageApp11WidgetAction taskPageApp11WidgetAction = TaskPageApp11WidgetAction.g;
                TaskPageApp11WidgetAction.j = false;
                TaskPageApp11WidgetAction.k = false;
                String str2 = str;
                String value = key.getValue();
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                C1117710f5C.LJFF(str2, -105, value, message, 0L, 0L, 48);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("request api onError ");
                sb5.append(e.getMessage());
                sb5.append('.');
                ALog.e("TaskPageApp11WidgetAction", StringBuilderCache.release(sb5));
            }

            @Override // io.reactivex.Observer
            public final void onNext(C1117640f55<C1117590f50> c1117640f55) {
                C1117640f55<C1117590f50> response = c1117640f55;
                Intrinsics.checkNotNullParameter(response, "response");
                TaskPageApp11WidgetAction taskPageApp11WidgetAction = TaskPageApp11WidgetAction.g;
                TaskPageApp11WidgetAction.j = false;
                TaskPageApp11WidgetAction.k = false;
                if (response.LIZJ()) {
                    TaskPageApp11WidgetAction.g.LJJJIL(context, i2, false, response.LIZ(), str);
                    C1117710f5C.LJFF(str, 100, key.getValue(), null, 0L, System.currentTimeMillis() - jCurrentTimeMillis2, 24);
                    ALog.i("TaskPageApp11WidgetAction", "request api isApiSuccess.");
                    return;
                }
                TaskPageApp11WidgetAction.g.LJJJIL(context, i2, true, null, str);
                String str2 = str;
                String value = key.getValue();
                String strLIZIZ = response.LIZIZ();
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                C1117710f5C.LJFF(str2, -106, value, strLIZIZ, 0L, 0L, 48);
                ALog.i("TaskPageApp11WidgetAction", "request api isApiFailed.");
            }
        });
        return null;
    }

    public final void LJJJJL(RemoteViews remoteViews, Context context, String str, String str2, int i2) {
        String str3 = str2;
        AppWidgetKey appWidgetKey = h;
        if (str3 == null) {
            str3 = "";
        }
        PendingIntent pendingIntentLJIILLIIL = LJIILLIIL(i2, context, appWidgetKey, str, str3, "widget", LJJJ(), null);
        remoteViews.setViewVisibility(R.id.pu_, 0);
        remoteViews.setTextViewText(R.id._3li_res_0x7f0ac02d, LJJJI(context));
        remoteViews.setOnClickPendingIntent(R.id.mmm, pendingIntentLJIILLIIL);
        C464620I3t.LJ(i2, remoteViews, null);
    }

    public final void LJJJJIZL(Context context, String str, String str2, int i2, String str3) {
        String str4 = str2;
        String str5 = str3;
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), R.drawable.__res_0x7f0801e2);
        if (str5 == null || str5.length() == 0) {
            str5 = "feed_default";
        }
        if (str4 == null || str4.length() == 0) {
            str4 = "snssdk1128://feed?from_widget=task_page_widget";
        }
        AppWidgetKey appWidgetKey = h;
        Intrinsics.checkNotNull(bitmapDecodeResource);
        String string = context.getString(R.string.__res_0x7f110084);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        C464620I3t.LJ(i2, AbstractC1113390eyE.LJJIL(this, context, appWidgetKey, bitmapDecodeResource, string, i2, str4, str, LJJJ(), str5, null, 512), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00db A[PHI: r26
      0x00db: PHI (r26v8 java.lang.String) = (r26v3 java.lang.String), (r26v9 java.lang.String) binds: [B:28:0x00d9, B:26:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e1 A[PHI: r26
      0x00e1: PHI (r26v7 java.lang.String) = (r26v3 java.lang.String), (r26v8 java.lang.String) binds: [B:28:0x00d9, B:30:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e5 A[PHI: r26 r27
      0x00e5: PHI (r26v4 java.lang.String) = (r26v7 java.lang.String), (r26v8 java.lang.String) binds: [B:32:0x00e3, B:30:0x00df] A[DONT_GENERATE, DONT_INLINE]
      0x00e5: PHI (r27v3 java.lang.String) = (r27v6 java.lang.String), (r27v7 java.lang.String) binds: [B:32:0x00e3, B:30:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00eb A[PHI: r26 r27
      0x00eb: PHI (r26v6 java.lang.String) = (r26v4 java.lang.String), (r26v7 java.lang.String) binds: [B:34:0x00e9, B:32:0x00e3] A[DONT_GENERATE, DONT_INLINE]
      0x00eb: PHI (r27v5 java.lang.String) = (r27v3 java.lang.String), (r27v6 java.lang.String) binds: [B:34:0x00e9, B:32:0x00e3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0101 A[PHI: r32
      0x0101: PHI (r32v5 java.lang.String) = (r32v1 java.lang.String), (r32v6 java.lang.String) binds: [B:41:0x00ff, B:39:0x00fb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x011b A[PHI: r32
      0x011b: PHI (r32v2 java.lang.String) = (r32v1 java.lang.String), (r32v5 java.lang.String) binds: [B:41:0x00ff, B:43:0x0105] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0206  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJIL(android.content.Context r45, int r46, boolean r47, X.C1117590f50 r48, java.lang.String r49) {
        /*
            Method dump skipped, instructions count: 1274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.expore.widget.incentive.TaskPageApp11WidgetAction.LJJJIL(android.content.Context, int, boolean, X.0f50, java.lang.String):void");
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [T, kotlin.Unit] */
    public static void LJJJJI(TaskPageApp11WidgetAction taskPageApp11WidgetAction, Context context, int i2, String str, String str2, String str3, boolean z, int i3) {
        String str4 = str3;
        String str5 = str2;
        String str6 = str;
        if ((i3 & 4) != 0) {
            str6 = null;
        }
        if ((i3 & 8) != 0) {
            str5 = null;
        }
        if ((i3 & 16) != 0) {
            str4 = null;
        }
        if ((i3 & 32) != 0) {
            z = false;
        }
        taskPageApp11WidgetAction.getClass();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        if (Intrinsics.areEqual(str5, "unlogin")) {
            g.LJJJJIZL(context, "去登录", "snssdk1128://feed?from_widget=task_page_widget", i2, "unlogin");
        } else if (z) {
            g.LJJJJIZL(context, "", "snssdk1128://feed?from_widget=task_page_widget", i2, "feed_default");
        } else {
            TaskPageApp11WidgetAction taskPageApp11WidgetAction2 = g;
            if (str4 == null || str4.length() == 0) {
                str4 = "去赚钱";
            }
            taskPageApp11WidgetAction2.LJJJJIZL(context, str4, str6, i2, str5);
        }
        ?? r3 = Unit.INSTANCE;
        callResult.value = r3;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            CallResult callResult2 = callScope.getCallResult();
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), R.drawable.__res_0x7f085cf9);
            if (str5 == null || str5.length() == 0) {
                str5 = "task_default";
            }
            if (str6 == null || str6.length() == 0) {
                str6 = "snssdk2329://router/proxy?_proxy_id_=luckycat_task_page&enter_from=task_page_widget&bdx_launch_mode=remove_same_page";
            }
            TaskPageApp11WidgetAction taskPageApp11WidgetAction3 = g;
            AppWidgetKey appWidgetKey = h;
            Intrinsics.checkNotNull(bitmapDecodeResource);
            taskPageApp11WidgetAction3.getClass();
            C464620I3t.LJ(i2, AbstractC1113390eyE.LJJIL(taskPageApp11WidgetAction3, context, appWidgetKey, bitmapDecodeResource, LJJJI(context), i2, str6, null, taskPageApp11WidgetAction3.LJJJ(), str5, null, 576), null);
            callResult2.value = r3;
        }
        callScope.getCallResult();
    }
}
