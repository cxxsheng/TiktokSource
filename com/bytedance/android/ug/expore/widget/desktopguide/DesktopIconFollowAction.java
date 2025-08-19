package com.bytedance.android.ug.expore.widget.desktopguide;

import X.AbstractC1113390eyE;
import X.C1117860f5R;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.content.res.ResourcesCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.follow.service.FollowFeedServiceImpl;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class DesktopIconFollowAction extends AbstractC1113390eyE {
    public static final DesktopIconFollowAction g = new DesktopIconFollowAction();
    public static final Function0<String> h = AFLambdaS300S0000000_4.get$arr$(93);

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return AppWidgetKey.DESKTOP_ICON_FOLLOW;
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final RemoteViews LJIJJ(Context context, AppWidgetKey key, int i, Bundle bundle) {
        int i2;
        BitmapDrawable bitmapDrawable;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        AppWidgetKey appWidgetKeyLIZIZ = C1117860f5R.LIZIZ(TaskServiceImpl.LJJII().LJIJ());
        if (appWidgetKeyLIZIZ != null && Intrinsics.areEqual(appWidgetKeyLIZIZ.getValue(), AppWidgetKey.DESKTOP_ICON_FOLLOW.getValue())) {
            i2 = R.drawable.__res_0x7f081712;
        } else {
            i2 = R.drawable.__res_0x7f080074;
        }
        int iLJIJI = FollowFeedServiceImpl.LJ().LJJIII().LJIJI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the red badge count of follow widget is ");
        sb.append(iLJIJI);
        CrashlyticsWrapper.log(4, "DesktopWidgetAction", StringBuilderCache.release(sb));
        Drawable drawable = ResourcesCompat.getDrawable(context.getResources(), i2, null);
        if ((drawable instanceof BitmapDrawable) && (bitmapDrawable = (BitmapDrawable) drawable) != null && (bitmap = bitmapDrawable.getBitmap()) != null) {
            DesktopIconFollowAction desktopIconFollowAction = g;
            String string = context.getString(R.string.__res_0x7f110014);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return AbstractC1113390eyE.LJJIL(desktopIconFollowAction, context, key, bitmap, string, i, "sslocal://land_tab?tabid=homepage_follow", String.valueOf(iLJIJI), h.invoke(), null, null, CameraPositionConfigMaxFrameSize.DEFAULT);
        }
        PendingIntent pendingIntentLJIILLIIL = LJIILLIIL(i, context, AppWidgetKey.DESKTOP_ICON_FOLLOW, "sslocal://land_tab?tabid=homepage_follow", "", "widget", h.invoke(), null);
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d0010);
        remoteViews.setOnClickPendingIntent(R.id.root_view, pendingIntentLJIILLIIL);
        return remoteViews;
    }
}
