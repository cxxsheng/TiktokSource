package com.bytedance.ies.ugc.aweme.hangout.desktopguide;

import X.AbstractC1113390eyE;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.content.res.ResourcesCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.category.utils.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.ugc.aweme.R;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class HangoutWidgetGuideAction extends AbstractC1113390eyE {
    public static final HangoutWidgetGuideAction g = new HangoutWidgetGuideAction();
    public static final String h = AppWidgetKey.DESKTOP_ICON_HANGOUT.getValue();
    public static final Function0<String> i = AFLambdaS300S0000000_4.get$arr$(115);

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return AppWidgetKey.DESKTOP_ICON_HANGOUT;
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final RemoteViews LJIJJ(Context context, AppWidgetKey key, int i2, Bundle bundle) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Bitmap bitmap = null;
        try {
            Drawable drawable = ResourcesCompat.getDrawable(context.getResources(), R.drawable.__res_0x7f080090, null);
            if (drawable instanceof BitmapDrawable) {
                objCreateFailure = (BitmapDrawable) drawable;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.han.des.han18", "obtic", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            String str = h;
            LogLevel logLevel = LogLevel.VERBOSE;
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl, str + ": obtainIcon bad icon res");
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        BitmapDrawable bitmapDrawable = (BitmapDrawable) objCreateFailure;
        if (bitmapDrawable != null) {
            bitmap = bitmapDrawable.getBitmap();
        }
        if (bitmap != null) {
            HangoutWidgetGuideAction hangoutWidgetGuideAction = g;
            hangoutWidgetGuideAction.getClass();
            String string = context.getString(R.string.__res_0x7f110026);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sslocal://land_tab?tabid=homepage_hangout&enter_method=");
            sb.append(AppWidgetKey.DESKTOP_ICON_HANGOUT.getValue());
            return AbstractC1113390eyE.LJJIL(hangoutWidgetGuideAction, context, key, bitmap, string, i2, StringBuilderCache.release(sb), null, i.invoke(), null, null, 832);
        }
        AppWidgetKey appWidgetKey = AppWidgetKey.DESKTOP_ICON_HANGOUT;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("sslocal://land_tab?tabid=homepage_hangout&enter_method=");
        sb2.append(appWidgetKey.getValue());
        PendingIntent pendingIntentLJIILLIIL = LJIILLIIL(i2, context, appWidgetKey, StringBuilderCache.release(sb2), "", "widget", i.invoke(), null);
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d0027);
        remoteViews.setOnClickPendingIntent(R.id.root_view, pendingIntentLJIILLIIL);
        return remoteViews;
    }
}
