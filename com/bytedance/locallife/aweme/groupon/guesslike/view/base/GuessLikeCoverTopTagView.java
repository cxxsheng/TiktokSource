package com.bytedance.locallife.aweme.groupon.guesslike.view.base;

import X.C0XNL;
import X.InterfaceC997560bxP;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeCoverTag;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeTagItem;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.VideoViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class GuessLikeCoverTopTagView extends LinearLayout implements InterfaceC997560bxP {
    public List<GuessLikeTagItem> a;
    public GuessLikeCoverTag b;
    public TagsContainer c;
    public VideoViewModel d;
    public Function1<? super Context, ? extends DuxTextView> e;

    @Override // X.InterfaceC997560bxP
    public View getView() {
        return this;
    }

    public final GuessLikeCoverTag getTagData() {
        return this.b;
    }

    public final List<GuessLikeTagItem> getTags() {
        return this.a;
    }

    public final TagsContainer getTagsView() {
        return this.c;
    }

    public final VideoViewModel getViewModel() {
        return this.d;
    }

    @Override // X.InterfaceC997560bxP
    public final void startAnimation() {
        TagsContainer tagsContainer = this.c;
        if (tagsContainer != null) {
            tagsContainer.LIZ();
        }
    }

    @Override // X.InterfaceC997560bxP
    public final void stopAnimation() {
        TagsContainer tagsContainer = this.c;
        if (tagsContainer != null) {
            tagsContainer.LIZIZ();
        }
    }

    public final void setTagData(GuessLikeCoverTag guessLikeCoverTag) {
        this.b = guessLikeCoverTag;
    }

    public final void setTags(List<GuessLikeTagItem> list) {
        this.a = list;
    }

    public final void setTagsView(TagsContainer tagsContainer) {
        this.c = tagsContainer;
    }

    public final void setViewModel(VideoViewModel videoViewModel) {
        this.d = videoViewModel;
    }

    @Override // X.InterfaceC997560bxP
    public void setVideoViewModel(VideoViewModel videoViewModel) {
        Intrinsics.checkNotNullParameter(videoViewModel, "videoViewModel");
        this.d = videoViewModel;
    }

    @Override // X.InterfaceC997560bxP
    public void setPreloadTextViewProvider(Function1<? super Context, ? extends DuxTextView> provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.e = provider;
        TagsContainer tagsContainer = this.c;
        if (tagsContainer != null) {
            tagsContainer.setTextViewProvider(provider);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.v.ba.GuessLikeCoverTopTagView", "com_bytedance_locallife_aweme_groupon_guesslike_view_base_GuessLikeCoverTopTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuessLikeCoverTopTagView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        float f = 8;
        setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
        setGravity(48);
        setOrientation(0);
    }

    @Override // X.InterfaceC997560bxP
    public final void LIZ(GuessLikeCoverTag guessLikeCoverTag, boolean z, boolean z2, boolean z3, boolean z4) {
        List<GuessLikeTagItem> items;
        this.b = guessLikeCoverTag;
        if (guessLikeCoverTag != null) {
            items = guessLikeCoverTag.getItems();
        } else {
            items = null;
        }
        this.a = items;
        if (this.c == null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            TagsContainer tagsContainer = new TagsContainer(context, z3, z4);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
            layoutParams.weight = 1.0f;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(tagsContainer, layoutParams);
            tagsContainer.setTextViewProvider(this.e);
            this.c = tagsContainer;
            addView(tagsContainer);
        }
        TagsContainer tagsContainer2 = this.c;
        if (tagsContainer2 != null) {
            tagsContainer2.LIZJ(this.a);
        }
    }
}
