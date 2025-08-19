package com.ss.android.ugc.aweme.poi.anchor.framework.impl;

import X.AbstractC21564519Ku;
import X.InterfaceC21564619Kv;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.poi.anchor.v2.goods.GoodsFeedAnchorV2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class GoodsFeedAnchorImpl extends AbstractC21564519Ku {
    public static volatile GoodsFeedAnchorImpl c;

    public static GoodsFeedAnchorImpl LJIIIZ() {
        if (c == null) {
            synchronized (GoodsFeedAnchorImpl.class) {
                if (c == null) {
                    c = new GoodsFeedAnchorImpl();
                }
            }
        }
        return c;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return 13010;
    }

    @Override // X.AbstractC21564519Ku
    public final InterfaceC21564619Kv LJIIIIZZ(View anchorView, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        ViewGroup viewGroup = (ViewGroup) anchorView;
        String eventType = videoItemParams.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        return new GoodsFeedAnchorV2(viewGroup, (Activity) context, eventType);
    }
}
