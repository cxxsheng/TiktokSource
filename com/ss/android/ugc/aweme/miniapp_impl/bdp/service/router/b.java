package com.ss.android.ugc.aweme.miniapp_impl.bdp.service.router;

import android.view.View;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class b implements View.OnAttachStateChangeListener {
    public final /* synthetic */ OpenSchemaMiddleActivity a;

    public b(OpenSchemaMiddleActivity openSchemaMiddleActivity) {
        this.a = openSchemaMiddleActivity;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        OpenSchemaMiddleActivity openSchemaMiddleActivity = this.a;
        if (!openSchemaMiddleActivity.c) {
            BdpPool.cancelRunnable(openSchemaMiddleActivity.f);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        OpenSchemaMiddleActivity openSchemaMiddleActivity = this.a;
        if (!openSchemaMiddleActivity.c) {
            BdpPool.postMain(500L, openSchemaMiddleActivity.f);
        }
    }
}
