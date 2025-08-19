package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.gesture;

import X.AbstractC2204171B8i;
import X.C0ME3;
import X.C1686610tsm;
import X.C2200991AyM;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class GesturePresenter extends AbstractC2204171B8i {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS331S0000000_33.get$arr$(534));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 654));

    @Override // X.AbstractC2204171B8i
    public final void onCardClick() {
        getCardContext().M70(new C1686610tsm(), IDispatcher.EventType.NONE);
    }

    @Override // X.AbstractC2204171B8i
    public final boolean onCardLongClick() {
        Aweme aweme;
        if (getRootView() == null || (aweme = getAweme()) == null) {
            return false;
        }
        Rect rect = new Rect();
        View view = getPageContext().getFragment().getView();
        if (view != null) {
            view.getGlobalVisibleRect(rect);
        }
        C0ME3 pageContext = getPageContext();
        View rootView = getRootView();
        Intrinsics.checkNotNull(rootView);
        pageContext.M70(new C2200991AyM(aweme, rootView, getCardContext().LJFF(), (Point) this.a.getValue(), rect, getPageContext().getFragment(), 1), IDispatcher.EventType.NONE);
        return true;
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, (View.OnTouchListener) this.b.getValue());
    }
}
