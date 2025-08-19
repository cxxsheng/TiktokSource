package com.ss.android.ugc.aweme.ml.video.channel.card.playable.control;

import android.view.View;
import android.view.ViewParent;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelBaseQPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.customview.InterceptMotionEventConstraintLayout;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;

/* loaded from: classes28.dex */
public final class ControlAreaMotionEventPresenter extends MLVideoChannelBaseQPresenter {
    public float h;
    public float i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11332m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
    }

    public ControlAreaMotionEventPresenter() {
        super(null);
        this.f11332m = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 615));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 784));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 785));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 614));
    }

    public final void Y(boolean z) {
        ViewParent parent;
        View viewViewNullable = getQuery().viewNullable();
        if (viewViewNullable != null && (parent = viewViewNullable.getParent()) != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelBaseQPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        super.onBind(qModel);
        InterceptMotionEventConstraintLayout interceptMotionEventConstraintLayout = (InterceptMotionEventConstraintLayout) getQuery().viewNullable();
        if (interceptMotionEventConstraintLayout != null) {
            interceptMotionEventConstraintLayout.setMotionEventAwareListener(new ALambdaS917S0100000_33(this, 427));
        }
        InterceptMotionEventConstraintLayout interceptMotionEventConstraintLayout2 = (InterceptMotionEventConstraintLayout) getQuery().viewNullable();
        if (interceptMotionEventConstraintLayout2 != null) {
            interceptMotionEventConstraintLayout2.setContainerClickListener(new ALambdaS864S0100000_33(this, 616));
        }
    }
}
