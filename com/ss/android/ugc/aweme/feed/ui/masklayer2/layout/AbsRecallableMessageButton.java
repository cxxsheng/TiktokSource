package com.ss.android.ugc.aweme.feed.ui.masklayer2.layout;

import X.C0XNL;
import X.C1083310eBi;
import X.InterfaceC1083010eBE;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public abstract class AbsRecallableMessageButton extends FrameLayout {
    public static final /* synthetic */ int k = 0;
    public C1083310eBi a;
    public int b;
    public IMContact c;
    public Disposable d;
    public InterfaceC1083010eBE e;
    public long f;
    public int g;
    public int h;
    public Aweme i;
    public boolean j;

    public abstract int getLayoutId();

    public abstract void setStateDirectly(int i);

    public final Aweme getMAweme() {
        return this.i;
    }

    public final IMContact getMContact() {
        return this.c;
    }

    public final InterfaceC1083010eBE getMContactSelectListener() {
        return this.e;
    }

    public final C1083310eBi getMIMContactItem() {
        return this.a;
    }

    public final long getMIntermediateStateDuration() {
        return this.f;
    }

    public final Disposable getMLimitedTimeStateDisposable() {
        return this.d;
    }

    public final int getMMessageButtonCurrentState() {
        return this.b;
    }

    public final int getMOnPressBackgroundResId() {
        return this.g;
    }

    public final int getMSentDescResId() {
        return this.h;
    }

    public final void LIZIZ() {
        OptionAction optionAction;
        Aweme aweme;
        String str;
        IMContact iMContact;
        OptionAction optionAction2;
        C1083310eBi c1083310eBi = this.a;
        if (c1083310eBi != null && (optionAction = c1083310eBi.b) != null && (aweme = optionAction.b) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            C1083310eBi c1083310eBi2 = this.a;
            if (c1083310eBi2 != null && (optionAction2 = c1083310eBi2.b) != null) {
                str = optionAction2.c;
            } else {
                str = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
            eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
            C1083310eBi c1083310eBi3 = this.a;
            if (c1083310eBi3 != null && (iMContact = c1083310eBi3.a) != null) {
                eventMapBuilderNewBuilder.appendParam("to_user_id", IMProxy.get().getContactService().LJJIJIIJI(iMContact));
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("recall_send_message", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.AbsRecallableMessageButton", "com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.AbsRecallableMessageButton", "logRecall", "()V", "0");
        }
    }

    public final void setAweme(Aweme aweme) {
        this.i = aweme;
    }

    public final void setCellOnPressBackgroundRes(int i) {
        this.g = i;
    }

    public final void setContact(IMContact iMContact) {
        this.c = iMContact;
    }

    public final void setFromNewSharePanel(boolean z) {
        this.j = z;
    }

    public final void setMAweme(Aweme aweme) {
        this.i = aweme;
    }

    public final void setMContact(IMContact iMContact) {
        this.c = iMContact;
    }

    public final void setMContactSelectListener(InterfaceC1083010eBE interfaceC1083010eBE) {
        this.e = interfaceC1083010eBE;
    }

    public final void setMIMContactItem(C1083310eBi c1083310eBi) {
        this.a = c1083310eBi;
    }

    public final void setMIntermediateStateDuration(long j) {
        this.f = j;
    }

    public final void setMLimitedTimeStateDisposable(Disposable disposable) {
        this.d = disposable;
    }

    public final void setMMessageButtonCurrentState(int i) {
        this.b = i;
    }

    public final void setMOnPressBackgroundResId(int i) {
        this.g = i;
    }

    public final void setMSentDescResId(int i) {
        this.h = i;
    }

    public final void setOnSendMessageTargetListener(InterfaceC1083010eBE interfaceC1083010eBE) {
        this.e = interfaceC1083010eBE;
    }

    public final void setSentDescResId(int i) {
        this.h = i;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.mas1.lay.AbsRecallableMessageButton", "com_ss_android_ugc_aweme_feed_ui_masklayer2_layout_AbsRecallableMessageButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbsRecallableMessageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsRecallableMessageButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = 2000L;
    }

    public static void LIZ(float f, View view, final Function0 function0) {
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().alpha(f).setDuration(120L);
            if (function0 != null) {
                duration.setListener(new AnimatorListenerAdapter() { // from class: X.03Zi
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        function0.invoke();
                    }
                });
            }
            duration.start();
        }
    }
}
