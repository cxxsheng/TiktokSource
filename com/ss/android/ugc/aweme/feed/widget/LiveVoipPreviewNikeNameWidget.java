package com.ss.android.ugc.aweme.feed.widget;

import X.C916630Zqs;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.livesdk.preview.base.VHWidget;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveVoipPreviewNikeNameWidget extends LivePreviewNickNameWidget {
    public final Function1<? super String, Unit> y = new ALambdaS922S0100000_38(this, 349);

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePreviewNickNameWidget, X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePreviewNickNameWidget
    public final Function1<String, Unit> wi() {
        return this.y;
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePreviewNickNameWidget, com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        super.gi();
        Di();
    }

    public final void Di() {
        Context context = this.context;
        if (context instanceof Activity) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            int rotation = ((Activity) context).getWindowManager().getDefaultDisplay().getRotation();
            if (rotation != 1 && rotation != 3) {
                VHWidget.si(this, C916630Zqs.class, null, 6);
            } else {
                VHWidget.Mh(this, C916630Zqs.class, null, 6);
            }
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        Di();
    }
}
