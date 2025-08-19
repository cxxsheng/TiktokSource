package com.bytedance.ies.ugc.aweme.novelapi.appwidget;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class a implements IAppWidgetFacade {
    public static final a LIZ = new a();

    /* renamed from: com.bytedance.ies.ugc.aweme.novelapi.appwidget.a$a, reason: collision with other inner class name */
    public static final class C0089a {
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.appwidget.IAppWidgetFacade
    public final void onDisabled(Context context, AwpScene awpScene) {
        Intrinsics.checkNotNullParameter(awpScene, "awpScene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDisabled ");
        sb.append(awpScene.name());
        sb.append(' ');
        sb.append(MiscKt.objStr(context));
        ALog.d("AppWidgetFacadeDummyImpl", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.appwidget.IAppWidgetFacade
    public final void onEnabled(Context context, AwpScene awpScene) {
        Intrinsics.checkNotNullParameter(awpScene, "awpScene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEnabled ");
        sb.append(awpScene.name());
        sb.append(' ');
        sb.append(MiscKt.objStr(context));
        ALog.d("AppWidgetFacadeDummyImpl", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.appwidget.IAppWidgetFacade
    public final void onDeleted(Context context, int[] iArr, AwpScene awpScene) {
        Intrinsics.checkNotNullParameter(awpScene, "awpScene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDeleted ");
        sb.append(awpScene.name());
        sb.append(' ');
        sb.append(MiscKt.objStr(context));
        sb.append(" appWidgetIds=");
        sb.append(iArr);
        ALog.d("AppWidgetFacadeDummyImpl", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.appwidget.IAppWidgetFacade
    public final void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr, AwpScene awpScene) {
        Intrinsics.checkNotNullParameter(awpScene, "awpScene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUpdate ");
        sb.append(awpScene.name());
        sb.append(' ');
        sb.append(MiscKt.objStr(context));
        sb.append(' ');
        sb.append(MiscKt.objStr(appWidgetManager));
        sb.append(" appWidgetIds=");
        sb.append(iArr);
        ALog.d("AppWidgetFacadeDummyImpl", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.appwidget.IAppWidgetFacade
    public final void onAppWidgetOptionsChanged(Context context, AppWidgetManager appWidgetManager, int i, Bundle bundle, AwpScene awpScene) {
        Intrinsics.checkNotNullParameter(awpScene, "awpScene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAppWidgetOptionsChanged ");
        sb.append(awpScene.name());
        sb.append(' ');
        sb.append(MiscKt.objStr(context));
        sb.append(' ');
        sb.append(MiscKt.objStr(appWidgetManager));
        sb.append(" appWidgetId=");
        sb.append(i);
        sb.append(" newOptions=");
        sb.append(bundle);
        ALog.d("AppWidgetFacadeDummyImpl", StringBuilderCache.release(sb));
    }
}
