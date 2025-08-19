package com.bytedance.android.ug.expore.widget.aweme;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.RemoteViews;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes19.dex */
public final class UgAwemeFeedAction$getStaticImageRemoteView$1 extends Lambda implements Function2<Bitmap, Drawable, Unit> {
    public final /* synthetic */ Function2<RemoteViews, RemoteViews, Unit> $action;
    public final /* synthetic */ AwemeWidgetContent $awemeWidgetContent;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ int $widgetId;
    public final /* synthetic */ UgAwemeFeedAction this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UgAwemeFeedAction$getStaticImageRemoteView$1(UgAwemeFeedAction ugAwemeFeedAction, Function2<? super RemoteViews, ? super RemoteViews, Unit> function2, Context context, AwemeWidgetContent awemeWidgetContent, int i) {
        super(2);
        this.this$0 = ugAwemeFeedAction;
        this.$action = function2;
        this.$context = context;
        this.$awemeWidgetContent = awemeWidgetContent;
        this.$widgetId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, Drawable drawable) {
        boolean z;
        Bitmap bitmap2 = bitmap;
        String str = this.this$0.f;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getStaticImageRemoteView, bitmap is ");
        if (bitmap2 == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ALog.i(str, StringBuilderCache.release(sb));
        if (bitmap2 == null) {
            this.$action.invoke(null, null);
        } else {
            Bitmap bitmapLJJIJIL = BaseDesktopWidgetAction.LJJIJIL(this.this$0.LJJJJLL(), this.this$0.LJJJJL(), this.this$0.LJJJJIZL(), this.$context, bitmap2);
            RemoteViews remoteViews = new RemoteViews(this.$context.getPackageName(), this.this$0.LJJJI());
            String schema = this.$awemeWidgetContent.getSchema();
            if (schema != null) {
                remoteViews.setOnClickPendingIntent(R.id.bhv, this.this$0.LJJIL(this.$widgetId, this.$context, schema));
            }
            Bitmap bitmapLJJJJJ = this.this$0.LJJJJJ(this.$context, this.$awemeWidgetContent);
            if (bitmapLJJJJJ != null) {
                remoteViews.setImageViewBitmap(R.id._0a__res_0x7f0aab97, bitmapLJJJJJ);
            }
            remoteViews.setImageViewBitmap(R.id.i_z, bitmapLJJIJIL);
            this.$action.invoke(null, remoteViews);
        }
        return Unit.INSTANCE;
    }
}
