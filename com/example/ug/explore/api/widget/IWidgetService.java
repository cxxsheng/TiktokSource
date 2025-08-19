package com.example.ug.explore.api.widget;

import X.C1110470etW;
import X.C1112760exD;
import X.C463000Hyx;
import X.C464470I3e;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.bytedance.android.ug.expore.widget.tool.InitWidgetBasicTask;
import com.bytedance.android.ug.expore.widget.tool.InitWidgetTask;
import java.util.Map;

/* loaded from: classes19.dex */
public interface IWidgetService {
    void LIZ(String str, String str2, String str3, String str4, String str5, String str6);

    void LIZIZ(String str, String str2);

    void LIZJ(Context context);

    void LIZLLL(AppWidgetKey appWidgetKey, String str, Bundle bundle);

    RemoteViews LJ(Context context, Bitmap bitmap, String str, PendingIntent pendingIntent, String str2, C463000Hyx c463000Hyx);

    void LJFF(Context context);

    void LJI(Context context, C1112760exD c1112760exD);

    void LJII(Context context, C1112760exD c1112760exD);

    InitWidgetBasicTask LJIIIIZZ();

    void LJIIIZ(AppWidgetKey appWidgetKey, String str, String str2, String str3, String str4, String str5, String str6);

    C464470I3e LJIIJ(AwemeAppWidgetProvider awemeAppWidgetProvider);

    InitWidgetTask LJIIJJI();

    void LJIIL(Context context, AppWidgetKey appWidgetKey, C1110470etW c1110470etW, Bundle bundle);

    void LJIILIIL(Intent intent, Map map);
}
