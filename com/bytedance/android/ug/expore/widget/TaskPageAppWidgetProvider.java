package com.bytedance.android.ug.expore.widget;

import X.AbstractC464510I3i;
import X.AbstractC464540I3l;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.template.BaseAppWidgetAction;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class TaskPageAppWidgetProvider extends AbstractC464510I3i {
    public final AppWidgetKey LIZ;
    public final AbstractC464540I3l LIZIZ;
    public final BaseAppWidgetAction LIZJ;
    public AsyncContext _async_context;

    @Override // X.AbstractC464510I3i
    public final AbstractC464540I3l LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC464510I3i
    public final AppWidgetKey LIZJ() {
        return this.LIZ;
    }

    @Override // X.AbstractC464510I3i
    public final BaseAppWidgetAction LIZLLL() {
        return this.LIZJ;
    }

    public TaskPageAppWidgetProvider() {
        AppWidgetKey key = AppWidgetKey.TASK_PAGE_APP_WIDGET;
        TaskPageAppWidgetAction action = TaskPageAppWidgetAction.LIZIZ;
        TaskPageAppWidgetActionNew taskPageAppWidgetActionNew = TaskPageAppWidgetActionNew.f;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = key;
        this.LIZIZ = action;
        this.LIZJ = taskPageAppWidgetActionNew;
    }
}
