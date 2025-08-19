package com.bytedance.locallife.aweme.groupon.guesslike.view.base;

import X.C0XNL;
import X.InterfaceC997560bxP;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeCoverTag;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeTagItem;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.VideoViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class GuessLikedCoverBottomTagView extends LinearLayout implements InterfaceC997560bxP {
    public List<GuessLikeTagItem> a;
    public GuessLikeCoverTag b;
    public TagsContainer c;
    public TextView d;
    public ArrayList<SmartImageView> e;
    public VideoViewModel f;
    public Function1<? super Context, ? extends DuxTextView> g;

    @Override // X.InterfaceC997560bxP
    public View getView() {
        return this;
    }

    public final TextView getAdTagView() {
        return this.d;
    }

    public final ArrayList<SmartImageView> getAnimationView() {
        return this.e;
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
        return this.f;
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

    public final void setAdTagView(TextView textView) {
        this.d = textView;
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
        this.f = videoViewModel;
    }

    public final void setAnimationView(ArrayList<SmartImageView> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.e = arrayList;
    }

    @Override // X.InterfaceC997560bxP
    public void setVideoViewModel(VideoViewModel videoViewModel) {
        Intrinsics.checkNotNullParameter(videoViewModel, "videoViewModel");
        this.f = videoViewModel;
    }

    @Override // X.InterfaceC997560bxP
    public void setPreloadTextViewProvider(Function1<? super Context, ? extends DuxTextView> provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.g = provider;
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
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.v.ba.GuessLikedCoverBottomTagView", "com_bytedance_locallife_aweme_groupon_guesslike_view_base_GuessLikedCoverBottomTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuessLikedCoverBottomTagView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = new ArrayList<>();
        float f = 8;
        setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        setGravity(80);
        setOrientation(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    @Override // X.InterfaceC997560bxP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeCoverTag r12, boolean r13, boolean r14, boolean r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.guesslike.view.base.GuessLikedCoverBottomTagView.LIZ(com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeCoverTag, boolean, boolean, boolean, boolean):void");
    }
}
