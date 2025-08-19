package com.bytedance.minigame.merge.appbase.service.protocol.feedwidget;

import android.app.Activity;
import android.graphics.Bitmap;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class AwemeFeedWidgetService extends ContextService<BdpAppContext> {
    public abstract void exitGame(Activity activity, Bitmap bitmap);

    public abstract void firstPaintShow();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeFeedWidgetService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
