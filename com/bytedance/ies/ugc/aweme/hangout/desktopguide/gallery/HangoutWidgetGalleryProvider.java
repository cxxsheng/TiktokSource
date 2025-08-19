package com.bytedance.ies.ugc.aweme.hangout.desktopguide.gallery;

import X.AbstractC464440I3b;
import com.example.ug.explore.api.widget.template.BaseAppWidgetAction;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class HangoutWidgetGalleryProvider extends AbstractC464440I3b {
    public final BaseAppWidgetAction LIZ;
    public AsyncContext _async_context;

    @Override // X.AbstractC464440I3b
    public final BaseAppWidgetAction LIZIZ() {
        return this.LIZ;
    }

    public HangoutWidgetGalleryProvider() {
        this(HangoutWidget44Action.l);
    }

    public HangoutWidgetGalleryProvider(BaseAppWidgetAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = action;
    }
}
