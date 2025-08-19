package com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl;

import X.C09HB;
import X.C0M4N;
import X.C1B9D;
import X.C2204461B9l;
import X.C829960WaN;
import android.util.Range;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2ClickListener;
import com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2CoverInfoListener;
import com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener;
import com.ss.android.ugc.aweme.o.c2feed.core.diff.C2FeedPayloads;
import com.ss.android.ugc.aweme.o.c2feed.core.mob.C2FeedCardMonitor;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public abstract class AbsCard implements IC2Card, IC2ClickListener, IC2DisplayListener, IC2CoverInfoListener {
    public C2Feed a;
    public C0M4N b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 596));

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public float displayOffsetPercentB() {
        return 1.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public float displayOffsetPercentL() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public float displayOffsetPercentR() {
        return 1.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public float displayOffsetPercentT() {
        return 0.0f;
    }

    public C2204461B9l getCoverCutInfo(Aweme aweme) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final String getDisplayItemKey() {
        return "";
    }

    public String getEventName() {
        return null;
    }

    public float getInvisiblePercentThrottle() {
        return 0.0f;
    }

    public int getMaxRecycledViews() {
        return 2;
    }

    public String getMobCardName() {
        return null;
    }

    public boolean getNeedShowQuestionnaire() {
        return false;
    }

    public float getVisiblePercentThrottle() {
        return 1.0f;
    }

    public void onCardAdded() {
    }

    public void onCardDisplay(CardContextState contextState, C09HB cardCallback) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(cardCallback, "cardCallback");
    }

    public void onCardDisplay(CardContextState contextState, C2ItemViewHolder c2ItemViewHolder) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    public void onCardGone(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    public void onCardGone(CardContextState contextState, C2ItemViewHolder c2ItemViewHolder) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public Map<String, String> onCardPerfMobExtraProvide(C2Model c2Model) {
        return null;
    }

    public void onClick(C2Model c2Model, C2ItemViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    public void onCreateCard(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    public void onHolderCreated(View itemView, C2ItemViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    public boolean onLongClick(C2Model c2Model, C2ItemViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        return false;
    }

    public void onViewAttachedToWindow(C2Model c2Model, C2ItemViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    public void onViewDetachedFromWindow(C2Model c2Model, C2ItemViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    public final C2Feed getC2Feed() {
        return this.a;
    }

    public final C0M4N getDispatcher() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public View getDisplaySensitiveView() {
        return C829960WaN.LIZ(this);
    }

    public final C2FeedCardMonitor getC2FeedCardMonitor() {
        return (C2FeedCardMonitor) this.c.getValue();
    }

    public final void setC2Feed(C2Feed c2Feed) {
        this.a = c2Feed;
    }

    public final void setDispatcher(C0M4N c0m4n) {
        this.b = c0m4n;
    }

    public String getDisplayItemKey(C2Model c2Model) {
        String string;
        C1B9D c1b9d;
        Aweme aweme;
        String aid;
        if ((c2Model instanceof C1B9D) && (c1b9d = (C1B9D) c2Model) != null && (aweme = c1b9d.b) != null && (aid = aweme.getAid()) != null) {
            return aid;
        }
        if (c2Model == null || (string = Integer.valueOf(c2Model.hashCode()).toString()) == null) {
            return "";
        }
        return string;
    }

    public void onCardInvisiblePercent(float f, C2ItemViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    public void onCardVisiblePercent(float f, C2ItemViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    public void onCardDisplayRange(Range<Float> range, C2ItemViewHolder holder) {
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public void onCardInvisiblePercent(CardContextState contextState, float f) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public void onCardVisiblePercent(CardContextState contextState, float f) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public void onCardDisplayRange(CardContextState contextState, Range<Float> range) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(range, "range");
        C829960WaN.LIZJ(contextState, range);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder, C2FeedPayloads payloads) {
        Intrinsics.checkNotNullParameter(payloads, "payloads");
    }
}
