package com.ss.android.ugc.aweme.ml.video.channel.card.playable.desc;

import X.InterfaceC1687220ttl;
import android.view.View;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.customview.InterceptMotionEventConstraintLayout;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PlayableCardDescLongClickPresenter implements InterfaceC1687220ttl {
    public final View a;
    public final QUIManager b;
    public final Lazy c;
    public final Lazy d;

    @Override // X.InterfaceC1687220ttl
    public final void unBind() {
    }

    @Override // X.InterfaceC1687220ttl
    public final void LIZ(C2Model c2Model) {
        InterceptMotionEventConstraintLayout interceptMotionEventConstraintLayout;
        View view = this.a;
        if ((view instanceof InterceptMotionEventConstraintLayout) && (interceptMotionEventConstraintLayout = (InterceptMotionEventConstraintLayout) view) != null) {
            interceptMotionEventConstraintLayout.setMotionEventAwareListener(new ALambdaS917S0100000_33(this, 428));
            interceptMotionEventConstraintLayout.setContainerClickListener(new ALambdaS864S0100000_33(this, 622));
        }
    }

    public PlayableCardDescLongClickPresenter(View view, QUIManager uiManager) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        this.a = view;
        this.b = uiManager;
        this.c = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 624));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 623));
    }
}
