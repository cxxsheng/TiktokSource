package com.bytedance.android.ug.expore.widget.desktopguide;

import X.AbstractC1113390eyE;
import X.C1113460eyL;
import X.C1117860f5R;
import X.C235400on;
import X.InterfaceC1863300yTl;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.content.res.ResourcesCompat;
import bolts.Task;
import com.bytedance.android.ug.expore.widget.desktopguide.DesktopIconMessageAction;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.notice.NoticeCountServiceImpl;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class DesktopIconMessageAction extends AbstractC1113390eyE {
    public static final DesktopIconMessageAction g = new DesktopIconMessageAction();
    public static final Function0<String> h = AFLambdaS300S0000000_4.get$arr$(96);

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return AppWidgetKey.DESKTOP_ICON_MESSAGE;
    }

    @Override // X.AbstractC1113390eyE, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final void LJJI(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.LJJI(context, uri);
        if (IMProxy.get().getExperimentService().LJLL()) {
            InterfaceC1863300yTl mobService = IMProxy.get().getMobService();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("desktop_");
            sb.append(AppWidgetKey.DESKTOP_ICON_MESSAGE.getValue());
            sb.append('_');
            sb.append(h.invoke());
            String strRelease = StringBuilderCache.release(sb);
            mobService.getClass();
            if (C235400on.LIZ()) {
                C1113460eyL.LIZ = strRelease;
                C1113460eyL.LIZIZ = "small";
            }
            Task.callInBackground(new Callable() { // from class: X.0ewA
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    StringBuilder sb2 = new StringBuilder("desktop_");
                    DesktopIconMessageAction.g.getClass();
                    sb2.append(AppWidgetKey.DESKTOP_ICON_MESSAGE.getValue());
                    sb2.append('_');
                    sb2.append(DesktopIconMessageAction.h.invoke());
                    eventMapBuilderNewBuilder.appendParam("gd_label", sb2.toString());
                    eventMapBuilderNewBuilder.appendParam("size", "small");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("im_widget_click", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.expore.widget.desktopguide.DesktopIconMessageAction", "com.bytedance.android.ug.expore.widget.desktopguide.DesktopIconMessageAction$mobClick$1", "call", "()V", "0");
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final RemoteViews LJIJJ(Context context, AppWidgetKey key, int i, Bundle bundle) {
        int i2;
        BitmapDrawable bitmapDrawable;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        AppWidgetKey appWidgetKeyLIZIZ = C1117860f5R.LIZIZ(TaskServiceImpl.LJJII().LJIJ());
        if (appWidgetKeyLIZIZ != null && Intrinsics.areEqual(appWidgetKeyLIZIZ.getValue(), AppWidgetKey.DESKTOP_ICON_MESSAGE.getValue())) {
            i2 = R.drawable.__res_0x7f081711;
        } else {
            i2 = R.drawable.__res_0x7f080076;
        }
        int noticeUnReadCount = NoticeCountServiceImpl.LIZIZ().getNoticeUnReadCount("DesktopIconMessageProvider#getNewRefreshView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the red badge count of message widget is ");
        sb.append(noticeUnReadCount);
        CrashlyticsWrapper.log(4, "DesktopWidgetAction", StringBuilderCache.release(sb));
        Drawable drawable = ResourcesCompat.getDrawable(context.getResources(), i2, null);
        if ((drawable instanceof BitmapDrawable) && (bitmapDrawable = (BitmapDrawable) drawable) != null && (bitmap = bitmapDrawable.getBitmap()) != null) {
            DesktopIconMessageAction desktopIconMessageAction = g;
            String string = context.getString(R.string.__res_0x7f110017);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return AbstractC1113390eyE.LJJIL(desktopIconMessageAction, context, key, bitmap, string, i, "sslocal://land_tab?tabid=homepage_notification", String.valueOf(noticeUnReadCount), h.invoke(), null, IMProxy.get().getExperimentService().LJJJJLL(), 256);
        }
        PendingIntent pendingIntentLJIILLIIL = LJIILLIIL(i, context, AppWidgetKey.DESKTOP_ICON_MESSAGE, "sslocal://land_tab?tabid=homepage_notification", "", "widget", h.invoke(), IMProxy.get().getExperimentService().LJJJJLL());
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d0013);
        remoteViews.setOnClickPendingIntent(R.id.root_view, pendingIntentLJIILLIIL);
        return remoteViews;
    }
}
