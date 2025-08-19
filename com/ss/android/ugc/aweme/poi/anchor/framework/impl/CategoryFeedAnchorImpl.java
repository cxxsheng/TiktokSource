package com.ss.android.ugc.aweme.poi.anchor.framework.impl;

import X.AbstractC21564519Ku;
import X.C169B;
import X.InterfaceC21564619Kv;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CategoryFeedAnchorImpl extends AbstractC21564519Ku {
    public static volatile CategoryFeedAnchorImpl c;

    public static CategoryFeedAnchorImpl LJIIIZ() {
        if (c == null) {
            synchronized (CategoryFeedAnchorImpl.class) {
                if (c == null) {
                    c = new CategoryFeedAnchorImpl();
                }
            }
        }
        return c;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return 13012;
    }

    @Override // X.AbstractC21564519Ku
    public final InterfaceC21564619Kv LJIIIIZZ(View anchorView, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        ViewGroup viewGroup = (ViewGroup) anchorView;
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        return new C169B(viewGroup, (Activity) context, videoItemParams.getEventType());
    }
}
