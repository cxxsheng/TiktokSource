package com.ss.android.ugc.aweme.ml.video.channel.widget;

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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class MLVideoWidgetAction extends AbstractC1113390eyE {
    public static final MLVideoWidgetAction g = new MLVideoWidgetAction();
    public static final Function0<String> h = AFLambdaS300S0000000_4.get$arr$(765);

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return AppWidgetKey.ML_VIDEO_WIDGET_11;
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final RemoteViews LJIJJ(Context context, AppWidgetKey key, int i, Bundle bundle) {
        BitmapDrawable bitmapDrawable;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Drawable drawable = ResourcesCompat.getDrawable(context.getResources(), R.drawable.__res_0x7f0800f7, null);
        if ((drawable instanceof BitmapDrawable) && (bitmapDrawable = (BitmapDrawable) drawable) != null && (bitmap = bitmapDrawable.getBitmap()) != null) {
            MLVideoWidgetAction mLVideoWidgetAction = g;
            String string = context.getString(R.string.__res_0x7f11002f);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return AbstractC1113390eyE.LJJIL(mLVideoWidgetAction, context, key, bitmap, string, i, "sslocal://land_tab?tabid=homepage_mediumvideo&enter_method=widget_landing", null, h.invoke(), null, null, 832);
        }
        PendingIntent pendingIntentLJIILLIIL = LJIILLIIL(i, context, AppWidgetKey.ML_VIDEO_WIDGET_11, "sslocal://land_tab?tabid=homepage_mediumvideo&enter_method=widget_landing", "", "widget", h.invoke(), null);
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d0046);
        remoteViews.setOnClickPendingIntent(R.id.root_view, pendingIntentLJIILLIIL);
        return remoteViews;
    }
}
