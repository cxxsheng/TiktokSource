package com.bytedance.android.ug.expore.widget.desktopguide;

import X.AbstractC1113390eyE;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.content.res.ResourcesCompat;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class DesktopIconLifeGrouponAction extends AbstractC1113390eyE {
    public static final DesktopIconLifeGrouponAction g = new DesktopIconLifeGrouponAction();
    public static final Function0<String> h = AFLambdaS300S0000000_4.get$arr$(94);

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return AppWidgetKey.DESKTOP_ICON_LIFE_GROUPON;
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final RemoteViews LJIJJ(Context context, AppWidgetKey key, int i, Bundle bundle) {
        BitmapDrawable bitmapDrawable;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Drawable drawable = ResourcesCompat.getDrawable(context.getResources(), R.drawable.__res_0x7f0800f8, null);
        if ((drawable instanceof BitmapDrawable) && (bitmapDrawable = (BitmapDrawable) drawable) != null && (bitmap = bitmapDrawable.getBitmap()) != null) {
            DesktopIconLifeGrouponAction desktopIconLifeGrouponAction = g;
            String string = context.getString(R.string.__res_0x7f110015);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return AbstractC1113390eyE.LJJIL(desktopIconLifeGrouponAction, context, key, bitmap, string, i, "sslocal://nearby/enter_nearby_with_undertake?page_type=1", "", h.invoke(), null, null, CameraPositionConfigMaxFrameSize.DEFAULT);
        }
        PendingIntent pendingIntentLJIILLIIL = LJIILLIIL(i, context, AppWidgetKey.DESKTOP_ICON_LIFE_GROUPON, "sslocal://nearby/enter_nearby_with_undertake?page_type=1", "", "widget", h.invoke(), null);
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d0011);
        remoteViews.setOnClickPendingIntent(R.id.root_view, pendingIntentLJIILLIIL);
        return remoteViews;
    }
}
