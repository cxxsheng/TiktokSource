package com.bytedance.android.ug.expore.widget.provider;

import X.AbstractC464440I3b;
import com.bytedance.android.ug.expore.widget.action.FriendFakeIconWidgetAction;
import com.example.ug.explore.api.widget.template.BaseAppWidgetAction;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class FriendFakeIconWidgetProvider extends AbstractC464440I3b {
    public final BaseAppWidgetAction LIZ;
    public AsyncContext _async_context;

    @Override // X.AbstractC464440I3b
    public final BaseAppWidgetAction LIZIZ() {
        return this.LIZ;
    }

    public FriendFakeIconWidgetProvider() {
        this(FriendFakeIconWidgetAction.g);
    }

    public FriendFakeIconWidgetProvider(BaseAppWidgetAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = action;
    }
}
