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
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class SearchAiDesktopIconAction extends AbstractC1113390eyE {
    public static final SearchAiDesktopIconAction g = new SearchAiDesktopIconAction();
    public static final Function0<String> h = AFLambdaS304S0000000_8.get$arr$(86);

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return AppWidgetKey.SEARCH_AI_WIDGET_11;
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final RemoteViews LJIJJ(Context context, AppWidgetKey key, int i, Bundle bundle) {
        BitmapDrawable bitmapDrawable;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        PendingIntent pendingIntentLJIILLIIL = LJIILLIIL(i, context, AppWidgetKey.SEARCH_AI_WIDGET_11, "sslocal://search/aigc?enter_from=search_ai_widget", "", "widget", "click_schema_lhft_50011579a", null);
        Drawable drawable = ResourcesCompat.getDrawable(context.getResources(), R.drawable.__res_0x7f0801c7, null);
        if ((drawable instanceof BitmapDrawable) && (bitmapDrawable = (BitmapDrawable) drawable) != null && (bitmap = bitmapDrawable.getBitmap()) != null) {
            SearchAiDesktopIconAction searchAiDesktopIconAction = g;
            String string = context.getString(R.string.__res_0x7f110079);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return AbstractC1113390eyE.LJJIL(searchAiDesktopIconAction, context, key, bitmap, string, i, "sslocal://search/aigc?enter_from=search_ai_widget", null, h.invoke(), null, null, 832);
        }
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d009a);
        remoteViews.setOnClickPendingIntent(R.id.root_view, pendingIntentLJIILLIIL);
        return remoteViews;
    }
}
