package com.bytedance.android.ug.expore.widget;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.ug.expore.widget.guide.CameraAppWidgetFacade;
import com.bytedance.android.ug.expore.widget.tool.CameraAppWidgetKeva;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.ICameraWidgetService;
import com.ss.android.ugc.MonsterSingleTon;
import java.util.Calendar;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class CameraWidgetServiceImpl implements ICameraWidgetService {
    public static volatile CameraWidgetServiceImpl LIZ;

    public static CameraWidgetServiceImpl LJ() {
        if (LIZ == null) {
            synchronized (CameraWidgetServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new CameraWidgetServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.example.ug.explore.api.widget.ICameraWidgetService
    public final void LIZ() {
    }

    public static ICameraWidgetService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICameraWidgetService.class, false);
        if (serviceFromMap != null) {
            return (ICameraWidgetService) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.example.ug.explore.api.widget.ICameraWidgetService
    public final void LIZJ() {
        CameraAppWidgetKeva.LIZJ().storeInt("camera_widget_effect_path_exit_camera_count", CameraAppWidgetKeva.LIZJ().getInt("camera_widget_effect_path_exit_camera_count", 0) + 1);
    }

    @Override // com.example.ug.explore.api.widget.ICameraWidgetService
    public final boolean isCameraWidgetPopInToday() {
        Lazy lazy = CameraAppWidgetFacade.LIZ;
        long j = CameraAppWidgetKeva.LIZJ().getLong("camera_widget_show_last_time", 0L);
        long j2 = CameraAppWidgetKeva.LIZJ().getLong("camera_widget_effect_path_show_last_time", 0L);
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.add(5, 1);
        calendar2.set(11, 0);
        calendar2.set(12, 0);
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        long timeInMillis2 = calendar2.getTimeInMillis();
        if ((j < timeInMillis || j >= timeInMillis2) && (j2 < timeInMillis || j2 >= timeInMillis2)) {
            return false;
        }
        return true;
    }

    @Override // com.example.ug.explore.api.widget.ICameraWidgetService
    public final boolean LIZIZ(Context context, Bundle extra) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Lazy lazy = CameraAppWidgetFacade.LIZ;
        return CameraAppWidgetFacade.LIZ(AppWidgetKey.CAMERA_APP_WIDGET, context, extra);
    }
}
