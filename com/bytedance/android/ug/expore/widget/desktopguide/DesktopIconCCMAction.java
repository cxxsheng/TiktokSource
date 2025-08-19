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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class DesktopIconCCMAction extends AbstractC1113390eyE {
    public static final DesktopIconCCMAction g = new DesktopIconCCMAction();
    public static final Function0<String> h = AFLambdaS300S0000000_4.get$arr$(92);

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return AppWidgetKey.DESKTOP_ICON_CCM;
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final RemoteViews LJIJJ(Context context, AppWidgetKey key, int i, Bundle bundle) {
        BitmapDrawable bitmapDrawable;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        AppWidgetKey appWidgetKey = AppWidgetKey.DESKTOP_ICON_CCM;
        Function0<String> function0 = h;
        PendingIntent pendingIntentLJIILLIIL = LJIILLIIL(i, context, appWidgetKey, "sslocal://codepay/ccm/home?source=SYSTOOL", "", "widget", function0.invoke(), null);
        Drawable drawable = ResourcesCompat.getDrawable(context.getResources(), R.drawable.__res_0x7f0801de, null);
        if ((drawable instanceof BitmapDrawable) && (bitmapDrawable = (BitmapDrawable) drawable) != null && (bitmap = bitmapDrawable.getBitmap()) != null) {
            DesktopIconCCMAction desktopIconCCMAction = g;
            String string = context.getString(R.string.__res_0x7f110080);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return AbstractC1113390eyE.LJJIL(desktopIconCCMAction, context, key, bitmap, string, i, "sslocal://codepay/ccm/home?source=SYSTOOL", null, function0.invoke(), null, null, 832);
        }
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d009c);
        remoteViews.setOnClickPendingIntent(R.id.root_view, pendingIntentLJIILLIIL);
        return remoteViews;
    }
}
