package com.bytedance.android.ug.expore.widget;

import X.C1117470f4o;
import X.C1117500f4r;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import com.bytedance.android.ug.expore.widget.incentive.TaskPageAppWidgetHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessUtil;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class TaskPageMiuiWidgetStyleUtil {
    public static final AppWidgetKey LIZ = AppWidgetKey.TASK_PAGE_MIUI_WIDGET;

    public static void LIZ(List urlList, final Function1 callback) {
        Intrinsics.checkNotNullParameter(urlList, "urlList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        WidgetProcessUtil widgetProcessUtil = WidgetProcessUtil.INSTANCE;
        if (widgetProcessUtil.isWidgetProcess()) {
            widgetProcessUtil.LIZ(urlList, callback);
        } else {
            Keva keva = TaskPageAppWidgetHelper.LIZ;
            TaskPageAppWidgetHelper.LJIIL(urlList, new Function1<Map<String, ? extends Bitmap>, Unit>() { // from class: com.bytedance.android.ug.expore.widget.TaskPageMiuiWidgetStyleUtil$asyncDownloadBitmap$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Map<String, ? extends Bitmap> map) {
                    Map<String, ? extends Bitmap> result = map;
                    Intrinsics.checkNotNullParameter(result, "result");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, ? extends Bitmap> entry : result.entrySet()) {
                        String key = entry.getKey();
                        Bitmap value = entry.getValue();
                        if (value != null) {
                            linkedHashMap.put(key, value);
                        }
                    }
                    callback.invoke(linkedHashMap);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static RemoteViews LIZIZ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d35e3);
        PendingIntent pendingIntentLJIILLIIL = TaskPageMiuiWidgetAction.f.LJIILLIIL(i, context, LIZ, "snssdk2329://router/proxy?_proxy_id_=luckycat_task_page&enter_from=task_page_widget&bdx_launch_mode=remove_same_page", "task_default", "widget", "click_schema_lhft_47628551a", null);
        remoteViews.setViewVisibility(R.id.bc, 0);
        remoteViews.setViewVisibility(R.id.bd, 8);
        remoteViews.setViewVisibility(R.id.be, 8);
        remoteViews.setOnClickPendingIntent(R.id.bc, pendingIntentLJIILLIIL);
        return remoteViews;
    }

    public static RemoteViews LIZJ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d35e3);
        PendingIntent pendingIntentLJIILLIIL = TaskPageMiuiWidgetAction.f.LJIILLIIL(i, context, LIZ, "snssdk2329://feed?from_widget=task_page_widget", "feed_default", "widget", "click_schema_lhft_47628551a", null);
        remoteViews.setViewVisibility(R.id.bc, 8);
        remoteViews.setViewVisibility(R.id.bd, 8);
        remoteViews.setViewVisibility(R.id.be, 0);
        remoteViews.setOnClickPendingIntent(R.id.be, pendingIntentLJIILLIIL);
        return remoteViews;
    }

    public static boolean LIZLLL(Context context, RemoteViews remoteViews, C1117500f4r c1117500f4r, int i, int i2, Bitmap bitmap) {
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
        PendingIntent pendingIntentLJIILLIIL = TaskPageMiuiWidgetAction.f.LJIILLIIL(i2, context, LIZ, strLJIIJJI, strLIZIZ, "widget", "click_schema_lhft_47628551a", null);
        RemoteViews remoteViews2 = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d35e2);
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
                CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.tas8", "isrefbubviesuc", "java/lang/Exception", ProfileManager.VERSION);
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
