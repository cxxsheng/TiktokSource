package com.ss.android.ugc.aweme.poi.anchor.framework.impl;

import X.AbstractC21564519Ku;
import X.C169A;
import X.InterfaceC21564619Kv;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiFeedAnchorImpl extends AbstractC21564519Ku {
    public static volatile PoiFeedAnchorImpl c;

    public static PoiFeedAnchorImpl LJIIIZ() {
        if (c == null) {
            synchronized (PoiFeedAnchorImpl.class) {
                if (c == null) {
                    c = new PoiFeedAnchorImpl();
                }
            }
        }
        return c;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return 2;
    }

    @Override // X.AbstractC21564519Ku
    public final InterfaceC21564619Kv LJIIIIZZ(View anchorView, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        ViewGroup viewGroup = (ViewGroup) anchorView;
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        String eventType = videoItemParams.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        return new C169A(viewGroup, (Activity) context, eventType);
    }
}
