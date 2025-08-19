package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common;

import X.AbstractC2204171B8i;
import X.C1230120i0V;
import X.C15O1;
import X.C1687820tuj;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.card.guide.CardClickGuideTask;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes28.dex */
public final class ClickGuidePresenter extends AbstractC2204171B8i implements LifecycleOwner, C15O1 {
    @Override // X.C15O1
    public final Aweme LJJLIIIJJI() {
        return getAweme();
    }

    @Override // X.C15O1
    public final View getItemView() {
        return getRootView();
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        lifecycleRegistry.setCurrentState(Lifecycle.State.RESUMED);
        return lifecycleRegistry;
    }

    @Override // X.C15O1
    public final boolean isResumed() {
        return getPageContext().getFragment().isResumed();
    }

    @Override // X.AbstractC2204171B8i
    public final void onViewRecycled() {
        LIZ();
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardClick() {
        CardClickGuideTask.b.getClass();
        CardClickGuideTask.LJFF().storeBoolean("ml_channel_card_click_guide_already_click", true);
        LIZ();
    }

    public final void LIZ() {
        Boolean bool;
        ViewGroup viewGroup;
        Aweme aweme = getAweme();
        if (aweme != null && (bool = (Boolean) aweme.getOtherParam("ML_VIDEO_CLICK_GUIDE")) != null && bool.booleanValue()) {
            CardClickGuideTask cardClickGuideTask = CardClickGuideTask.b;
            View rootView = getRootView();
            if (rootView instanceof ViewGroup) {
                viewGroup = (ViewGroup) rootView;
            } else {
                viewGroup = null;
            }
            Aweme aweme2 = getAweme();
            cardClickGuideTask.getClass();
            CardClickGuideTask.LJI(viewGroup, aweme2);
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
    }

    @Subscribe
    public final void onDismissClickGuide(C1687820tuj event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZ();
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardGone(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        CardContextState.TriggerReason triggerReason = contextState.LIZIZ;
        if (triggerReason == CardContextState.TriggerReason.SCROLL || triggerReason == CardContextState.TriggerReason.DETACH) {
            LIZ();
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCardViewCreated(itemView);
        getCardContext().LJIIIZ(Reflection.getOrCreateKotlinClass(C1230120i0V.class), new ALambdaS917S0100000_33(this, 431));
    }
}
