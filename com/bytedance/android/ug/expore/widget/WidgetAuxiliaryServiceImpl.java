package com.bytedance.android.ug.expore.widget;

import X.C0I43;
import X.C1113030exe;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.IWidgetAuxiliaryService;
import com.example.ug.explore.api.widget.template.BaseAppWidgetAction;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class WidgetAuxiliaryServiceImpl implements IWidgetAuxiliaryService {
    public static volatile WidgetAuxiliaryServiceImpl LIZ;

    public static WidgetAuxiliaryServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (WidgetAuxiliaryServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new WidgetAuxiliaryServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.example.ug.explore.api.widget.IWidgetAuxiliaryService
    public final BaseAppWidgetAction LIZ(AppWidgetKey appWidgetKey) {
        Intrinsics.checkNotNullParameter(appWidgetKey, "appWidgetKey");
        Map<AppWidgetKey, TaskPageAppWidgetAction> map = C0I43.LIZ;
        Map<AppWidgetKey, BaseAppWidgetAction> map2 = C0I43.LIZIZ;
        map2.put(AppWidgetKey.SHOPPING_APP_WIDGET, C1113030exe.LIZ());
        return map2.get(appWidgetKey);
    }
}
