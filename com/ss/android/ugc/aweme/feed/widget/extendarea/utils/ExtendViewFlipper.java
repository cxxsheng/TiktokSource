package com.ss.android.ugc.aweme.feed.widget.extendarea.utils;

import X.AbstractC923030a1C;
import X.AbstractC924020a2n;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ViewAnimator;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lancet.RemoveViewLancet;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ExtendViewFlipper extends ViewAnimator {
    public final ArrayList<AbstractC923030a1C> a;
    public ExtendAreaConfig b;
    public VHPreviewContext c;

    public final PreviewExtendArea getCurExtendData() {
        AbstractC923030a1C curExtendView = getCurExtendView();
        if (curExtendView != null) {
            return curExtendView.getData();
        }
        return null;
    }

    public final void LIZJ() {
        RemoveViewLancet.addHookInfoIfEnabled(this);
        removeAllViews();
        this.a.clear();
        setOutAnimation(null);
        setInAnimation(null);
    }

    public final AbstractC923030a1C getHideExtendView() {
        if (this.a.size() < 2) {
            return null;
        }
        return this.a.get(getDisplayedChild() ^ 1);
    }

    public final AbstractC923030a1C getCurExtendView() {
        if (getChildCount() <= this.a.size() && getDisplayedChild() < this.a.size()) {
            return this.a.get(getDisplayedChild());
        }
        return null;
    }

    public final void LIZ(AbstractC923030a1C child) {
        Intrinsics.checkNotNullParameter(child, "child");
        if (this.a.size() >= 2) {
            return;
        }
        addView(child, this.a.size(), new FrameLayout.LayoutParams(-1, -2));
        this.a.add(child);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.ext8.ut.ExtendViewFlipper", "com_ss_android_ugc_aweme_feed_widget_extendarea_utils_ExtendViewFlipper_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtendViewFlipper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList<>();
    }

    public final void LIZLLL(PreviewExtendArea previewExtendArea, Aweme aweme) {
        boolean z;
        AbstractC924020a2n abstractC924020a2n;
        ExtendAreaConfig extendAreaConfig;
        Animation animation;
        ExtendAreaConfig extendAreaConfig2;
        Animation animation2;
        Intrinsics.checkNotNullParameter(previewExtendArea, "previewExtendArea");
        if (getInAnimation() == null && (extendAreaConfig2 = this.b) != null && (animation2 = extendAreaConfig2.LIZLLL) != null) {
            setInAnimation(animation2);
        }
        if (getOutAnimation() == null && (extendAreaConfig = this.b) != null && (animation = extendAreaConfig.LJ) != null) {
            setOutAnimation(animation);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showNextExtendView  ");
        if (getHideExtendView() == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        String str = null;
        if (getHideExtendView() == null) {
            ExtendAreaConfig extendAreaConfig3 = this.b;
            if (extendAreaConfig3 != null && (abstractC924020a2n = extendAreaConfig3.LIZIZ) != null) {
                AbstractC923030a1C abstractC923030a1CLIZ = abstractC924020a2n.LIZ();
                VHPreviewContext vHPreviewContext = this.c;
                if (vHPreviewContext != null) {
                    str = vHPreviewContext.j;
                }
                abstractC923030a1CLIZ.LIZ(previewExtendArea, aweme, str);
                LIZ(abstractC923030a1CLIZ);
            }
        } else {
            AbstractC923030a1C hideExtendView = getHideExtendView();
            if (hideExtendView != null) {
                VHPreviewContext vHPreviewContext2 = this.c;
                if (vHPreviewContext2 != null) {
                    str = vHPreviewContext2.j;
                }
                hideExtendView.LIZ(previewExtendArea, aweme, str);
            }
        }
        showNext();
    }

    public final void LIZIZ(AbstractC923030a1C extendAreaView, ExtendAreaConfig extendAreaConfig, VHPreviewContext vHPreviewContext) {
        Intrinsics.checkNotNullParameter(extendAreaView, "extendAreaView");
        Intrinsics.checkNotNullParameter(extendAreaConfig, "extendAreaConfig");
        this.b = extendAreaConfig;
        this.c = vHPreviewContext;
        LIZJ();
        LIZ(extendAreaView);
    }
}
