package com.ss.android.ugc.aweme.teen.albumfeed.ui.viewholder;

import android.view.MotionEvent;
import android.view.View;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes22.dex */
public /* synthetic */ class TeenAlbumFeedViewHolder$playControlLandscapeWidget$1 extends FunctionReferenceImpl implements Function2<View, MotionEvent, Unit> {
    public TeenAlbumFeedViewHolder$playControlLandscapeWidget$1(Object obj) {
        super(2, obj, TeenAlbumFeedViewHolder.class, "handleVideoViewDoubleClick", "handleVideoViewDoubleClick(Landroid/view/View;Landroid/view/MotionEvent;)V", 0);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(View view, MotionEvent motionEvent) {
        ((TeenBaseFeedViewHolder) this.receiver).LJIJ(motionEvent);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(View view, MotionEvent motionEvent) {
        invoke2(view, motionEvent);
        return Unit.INSTANCE;
    }
}
