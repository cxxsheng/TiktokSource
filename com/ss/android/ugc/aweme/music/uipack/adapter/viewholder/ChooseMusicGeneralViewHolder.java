package com.ss.android.ugc.aweme.music.uipack.adapter.viewholder;

import X.AbstractC1344790kzS;
import X.C05U6;
import X.C0XNL;
import X.C1344580kz7;
import X.C1DOB;
import X.C2259101DNp;
import X.InterfaceC1344760kzP;
import X.InterfaceC538980KyD;
import X.InterfaceC834340WhR;
import Y.ACListenerS65S0100000_28;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicTag;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.uipack.adapter.viewholder.ChooseMusicGeneralViewHolder;
import com.ss.android.ugc.aweme.music.uipack.view.CheckableImageView;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import defpackage.v2;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class ChooseMusicGeneralViewHolder extends RecyclerView.ViewHolder implements C1DOB {
    public static final /* synthetic */ int Q = 0;
    public Integer A;
    public ValueAnimator B;
    public ValueAnimator C;
    public boolean D;
    public MusicBuzModel E;
    public boolean F;
    public int G;
    public int H;
    public float I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f11382J;
    public final Lazy K;
    public final Lazy L;
    public final Lazy M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f11383O;
    public final Lazy P;
    public final StyleConfig a;
    public final InterfaceC1344760kzP b;
    public final AbstractC1344790kzS c;
    public final SmartImageView d;
    public final SmartImageView e;
    public final TextView f;
    public final ImageView g;
    public final TextView h;
    public final TextView i;
    public final TextView j;
    public final ImageView k;
    public final ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f11384m;
    public final DmtTextView n;
    public final DmtTextView o;
    public final ImageView p;
    public final View q;
    public final DmtTextView r;
    public final ViewGroup s;

    /* renamed from: t, reason: collision with root package name */
    public final ViewGroup f11385t;
    public final CheckableImageView u;
    public final RecyclerView v;
    public final SmartImageView w;
    public final ViewGroup x;
    public final DmtTextView y;
    public final DmtTextView z;

    /* loaded from: classes44.dex */
    public static final class StyleConfig implements Serializable {
        public boolean disableNoLyric;
        public boolean hasCut;
        public boolean hasLyric;
        public boolean hasTag;
        public boolean hasUseNumber;
        public boolean isDarkModel;
        public boolean isHot;

        public final boolean getDisableNoLyric() {
            return this.disableNoLyric;
        }

        public final boolean getHasCut() {
            return this.hasCut;
        }

        public final boolean getHasLyric() {
            return this.hasLyric;
        }

        public final boolean getHasTag() {
            return this.hasTag;
        }

        public final boolean getHasUseNumber() {
            return this.hasUseNumber;
        }

        public final boolean isDarkModel() {
            return this.isDarkModel;
        }

        public final boolean isHot() {
            return this.isHot;
        }

        public final void setDarkModel(boolean z) {
            this.isDarkModel = z;
        }

        public final void setDisableNoLyric(boolean z) {
            this.disableNoLyric = z;
        }

        public final void setHasCut(boolean z) {
            this.hasCut = z;
        }

        public final void setHasLyric(boolean z) {
            this.hasLyric = z;
        }

        public final void setHasTag(boolean z) {
            this.hasTag = z;
        }

        public final void setHasUseNumber(boolean z) {
            this.hasUseNumber = z;
        }

        public final void setHot(boolean z) {
            this.isHot = z;
        }

        public final StyleConfig or(StyleConfig b) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            Intrinsics.checkNotNullParameter(b, "b");
            boolean z7 = false;
            if (!this.isHot && !b.isHot) {
                z = false;
            } else {
                z = true;
            }
            this.isHot = z;
            if (!this.hasTag && !b.hasTag) {
                z2 = false;
            } else {
                z2 = true;
            }
            this.hasTag = z2;
            if (!this.hasUseNumber && !b.hasUseNumber) {
                z3 = false;
            } else {
                z3 = true;
            }
            this.hasUseNumber = z3;
            if (!this.hasLyric && !b.hasLyric) {
                z4 = false;
            } else {
                z4 = true;
            }
            this.hasLyric = z4;
            if (!this.disableNoLyric && !b.disableNoLyric) {
                z5 = false;
            } else {
                z5 = true;
            }
            this.disableNoLyric = z5;
            if (!this.hasCut && !b.hasCut) {
                z6 = false;
            } else {
                z6 = true;
            }
            this.hasCut = z6;
            if (this.isDarkModel || b.isDarkModel) {
                z7 = true;
            }
            this.isDarkModel = z7;
            return this;
        }
    }

    public final void t2() {
        int iIntValue;
        Integer numLJ;
        CheckableImageView checkableImageView = this.u;
        if (this.F) {
            AbstractC1344790kzS abstractC1344790kzS = this.c;
            if (abstractC1344790kzS != null && (numLJ = abstractC1344790kzS.LJ()) != null) {
                iIntValue = numLJ.intValue();
            } else {
                iIntValue = R.drawable.__res_0x7f080fb4;
            }
        } else if (this.a.isDarkModel()) {
            iIntValue = R.drawable.__res_0x7f083336;
        } else {
            iIntValue = R.drawable.__res_0x7f080fb6;
        }
        checkableImageView.setImageResource(iIntValue);
    }

    public final void j2() {
        MusicBuzModel musicBuzModel = this.E;
        if (musicBuzModel == null) {
            return;
        }
        if (musicBuzModel.getCollectionType() == MusicBuzModel.CollectionType.COLLECTED) {
            p2("search_result_click", "click_cancel_favourite");
            AbstractC1344790kzS abstractC1344790kzS = this.c;
            if (abstractC1344790kzS != null) {
                abstractC1344790kzS.LJIJJ(this.G, musicBuzModel);
            }
            CheckableImageView checkableImageView = this.u;
            checkableImageView.setContentDescription(checkableImageView.getContext().getString(R.string.__res_0x7f11235e));
        } else {
            p2("search_result_click", "click_favourite_music");
            AbstractC1344790kzS abstractC1344790kzS2 = this.c;
            if (abstractC1344790kzS2 != null) {
                abstractC1344790kzS2.LJJ(this.G, musicBuzModel);
            }
            CheckableImageView checkableImageView2 = this.u;
            checkableImageView2.setContentDescription(checkableImageView2.getContext().getString(R.string.__res_0x7f112358));
        }
        this.b.LJ(musicBuzModel, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o2() {
        /*
            r13 = this;
            java.lang.String r7 = X.C1344770kzQ.LIZ
            r5 = 0
            r4 = 0
            r3 = 0
            if (r7 == 0) goto L40
            long r1 = X.C1344770kzQ.LIZ(r7)
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 <= 0) goto L40
            java.lang.String r0 = X.C1344770kzQ.LIZ
            boolean r0 = r7.equals(r0)
            r1 = 1
            if (r0 != r1) goto L4c
            boolean r12 = X.C1344770kzQ.LIZLLL
        L1b:
            long r10 = X.C1344770kzQ.LIZ(r7)
            java.lang.String r0 = X.C1344770kzQ.LIZ
            boolean r0 = r7.equals(r0)
            if (r0 != r1) goto L49
            com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r8 = X.C1344770kzQ.LIZJ
            if (r8 == 0) goto L4a
            int r0 = r8.getPresenterDuration()
        L2f:
            long r1 = (long) r0
            int r0 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r0 >= 0) goto L37
            if (r12 != 0) goto L37
            r10 = r1
        L37:
            X.0kzS r7 = r13.c
            if (r7 == 0) goto L40
            int r9 = r13.G
            r7.LJJI(r8, r9, r10, r12)
        L40:
            X.C1344770kzQ.LIZJ = r4
            X.C1344770kzQ.LIZIZ = r5
            X.C1344770kzQ.LIZ = r4
            X.C1344770kzQ.LIZLLL = r3
            return
        L49:
            r8 = r4
        L4a:
            r0 = 0
            goto L2f
        L4c:
            r12 = 0
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.uipack.adapter.viewholder.ChooseMusicGeneralViewHolder.o2():void");
    }

    public final void i2(boolean z) {
        this.k.clearAnimation();
        if (z) {
            MusicBuzModel musicBuzModel = this.E;
            if (musicBuzModel != null && musicBuzModel.isOnlineMusic()) {
                this.k.setVisibility(0);
                this.k.setImageResource(R.drawable.__res_0x7f080fbb);
                return;
            }
            return;
        }
        this.k.setVisibility(0);
        this.k.setImageResource(R.drawable.__res_0x7f080fbc);
    }

    public static void m2(View view) {
        float fontScale;
        boolean z;
        FontMode fontMode;
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ != null && (fontMode = iLargeFontModeServiceLIZ.getFontMode()) != null) {
            fontScale = fontMode.getFontScale();
        } else {
            fontScale = 1.0f;
        }
        if (Integer.valueOf(view.getLayoutParams().width).intValue() >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            view.getLayoutParams().width = (int) (r1.intValue() * fontScale);
        }
        if (Integer.valueOf(view.getLayoutParams().height).intValue() >= 0) {
            view.getLayoutParams().height = (int) (r1.intValue() * fontScale);
        }
    }

    public final void l2(boolean z) {
        if (z) {
            this.f11385t.setClickable(false);
            ViewGroup.LayoutParams layoutParams = this.q.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            this.H = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            this.I = this.r.getAlpha();
            Object value = this.M.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((ValueAnimator) value).cancel();
            Object value2 = this.N.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ((ValueAnimator) value2).cancel();
            if (this.a.getHasCut()) {
                this.l.setVisibility(8);
            }
            Object value3 = this.N.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            ((ValueAnimator) value3).start();
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = this.q.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        if (((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin != ((Number) this.K.getValue()).intValue()) {
            ViewGroup.LayoutParams layoutParams3 = this.q.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin = ((Number) this.K.getValue()).intValue();
            this.q.requestLayout();
        }
        if (this.a.getHasCut()) {
            this.l.setVisibility(8);
        }
        this.r.setAlpha(0.0f);
    }

    public final void r2(boolean z) {
        if (z) {
            this.f11385t.setClickable(false);
            ViewGroup.LayoutParams layoutParams = this.q.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            this.H = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            this.I = this.r.getAlpha();
            Object value = this.M.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((ValueAnimator) value).cancel();
            Object value2 = this.N.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ((ValueAnimator) value2).cancel();
            if (this.a.getHasCut()) {
                this.l.setVisibility(0);
            }
            Object value3 = this.M.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            ((ValueAnimator) value3).start();
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = this.q.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        if (((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin != ((Number) this.f11382J.getValue()).intValue()) {
            ViewGroup.LayoutParams layoutParams3 = this.q.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin = ((Number) this.f11382J.getValue()).intValue();
            this.q.requestLayout();
        }
        if (this.a.getHasCut()) {
            this.l.setVisibility(0);
        }
        this.r.setAlpha(1.0f);
    }

    @Override // X.C1DOB
    public final void O(boolean z, boolean z2) throws Resources.NotFoundException {
        Music music;
        if (z) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.itemView.getContext(), R.anim.rotate_anim);
            animationLoadAnimation.setInterpolator(new LinearInterpolator());
            this.k.setImageResource(R.drawable.__res_0x7f080fba);
            this.k.startAnimation(animationLoadAnimation);
            return;
        }
        this.k.clearAnimation();
        i2(z2);
        boolean z3 = !z2;
        if (z3) {
            l2(true);
        } else {
            r2(true);
        }
        MusicBuzModel musicBuzModel = this.E;
        if (musicBuzModel == null || (music = musicBuzModel.getMusic()) == null || !C2259101DNp.LIZJ(music)) {
            return;
        }
        s2(true, z3);
    }

    public final void p2(String str, String str2) {
        String mid;
        String logPbStr;
        Music music;
        Music music2;
        AbstractC1344790kzS abstractC1344790kzS = this.c;
        if (abstractC1344790kzS != null) {
            C1344580kz7 c1344580kz7 = new C1344580kz7(str);
            MusicBuzModel musicBuzModel = this.E;
            List<MusicTag> musicTags = null;
            if (musicBuzModel != null && (music2 = musicBuzModel.getMusic()) != null) {
                mid = music2.getMid();
            } else {
                mid = null;
            }
            c1344580kz7.LIZIZ = mid;
            c1344580kz7.LIZJ = this.G;
            MusicBuzModel musicBuzModel2 = this.E;
            if (musicBuzModel2 == null || (logPbStr = musicBuzModel2.getLogPbStr()) == null) {
                logPbStr = "";
            }
            c1344580kz7.LIZLLL = logPbStr;
            MusicBuzModel musicBuzModel3 = this.E;
            if (musicBuzModel3 != null && (music = musicBuzModel3.getMusic()) != null) {
                musicTags = music.getMusicTags();
            }
            c1344580kz7.LJ = musicTags;
            c1344580kz7.LJFF = str2;
            abstractC1344790kzS.LJIL(c1344580kz7);
        }
    }

    public final void s2(boolean z, boolean z2) {
        int iIntValue;
        ViewGroup.LayoutParams layoutParams;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        SmartImageView smartImageView = this.w;
        if (smartImageView != null && (viewPropertyAnimatorAnimate = smartImageView.animate()) != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
        ValueAnimator valueAnimator = this.B;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.C;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        Integer num = this.A;
        int i = 0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        float f = 1.0f;
        if (z) {
            SmartImageView smartImageView2 = this.w;
            if (smartImageView2 == null) {
                return;
            }
            if (!z2) {
                f = 0.0f;
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = smartImageView2.animate();
            if (viewPropertyAnimatorAnimate2 != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate2.alpha(f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(200L)) != null) {
                duration.start();
            }
            if (z2) {
                ValueAnimator valueAnimatorK2 = this.B;
                if (valueAnimatorK2 == null) {
                    valueAnimatorK2 = k2(iIntValue, smartImageView2, true);
                }
                this.B = valueAnimatorK2;
                valueAnimatorK2.start();
                return;
            }
            ValueAnimator valueAnimatorK22 = this.C;
            if (valueAnimatorK22 == null) {
                valueAnimatorK22 = k2(iIntValue, smartImageView2, false);
            }
            this.C = valueAnimatorK22;
            valueAnimatorK22.start();
            return;
        }
        SmartImageView smartImageView3 = this.w;
        if (smartImageView3 != null) {
            if (!z2) {
                f = 0.0f;
            }
            smartImageView3.setAlpha(f);
        }
        SmartImageView smartImageView4 = this.w;
        if (smartImageView4 != null && (layoutParams = smartImageView4.getLayoutParams()) != null) {
            if (!z2) {
                iIntValue = 0;
            }
            layoutParams.width = iIntValue;
        }
        SmartImageView smartImageView5 = this.w;
        if (smartImageView5 != null) {
            if (!z2) {
                i = 8;
            }
            smartImageView5.setVisibility(i);
        }
    }

    public final void q2(boolean z, boolean z2) {
        if (this.F != z) {
            this.F = z;
            if (z2) {
                final CheckableImageView checkableImageView = this.u;
                checkableImageView.clearAnimation();
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(checkableImageView, "scaleX", 1.0f, 1.08f);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(checkableImageView, "scaleY", 1.0f, 1.08f);
                objectAnimatorOfFloat.setDuration(100L);
                objectAnimatorOfFloat2.setDuration(100L);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(checkableImageView, "scaleX", 1.08f, 0.0f);
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(checkableImageView, "scaleY", 1.08f, 0.0f);
                objectAnimatorOfFloat3.setDuration(100L);
                objectAnimatorOfFloat4.setDuration(100L);
                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(checkableImageView, "alpha", 0.0f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(checkableImageView, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat6.setDuration(100L);
                objectAnimatorOfFloat5.setDuration(100L);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
                animatorSet.play(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4).with(objectAnimatorOfFloat6).after(objectAnimatorOfFloat);
                ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(checkableImageView, "scaleX", 0.0f, 1.08f);
                ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(checkableImageView, "scaleY", 0.0f, 1.08f);
                objectAnimatorOfFloat7.setDuration(100L);
                objectAnimatorOfFloat8.setDuration(100L);
                ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(checkableImageView, "scaleX", 1.08f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(checkableImageView, "scaleY", 1.08f, 1.0f);
                objectAnimatorOfFloat9.setDuration(100L);
                objectAnimatorOfFloat9.setDuration(100L);
                final AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.play(objectAnimatorOfFloat7).with(objectAnimatorOfFloat8).with(objectAnimatorOfFloat5);
                animatorSet2.play(objectAnimatorOfFloat9).with(objectAnimatorOfFloat10).after(objectAnimatorOfFloat7);
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0WhQ
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        animatorSet2.start();
                        InterfaceC834340WhR interfaceC834340WhR = checkableImageView.a;
                        if (interfaceC834340WhR != null) {
                            interfaceC834340WhR.onStateChange(1);
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        InterfaceC834340WhR interfaceC834340WhR = checkableImageView.a;
                        if (interfaceC834340WhR != null) {
                            interfaceC834340WhR.onStateChange(0);
                        }
                    }
                });
                TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.0WhS
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        InterfaceC834340WhR interfaceC834340WhR = checkableImageView.a;
                        if (interfaceC834340WhR != null) {
                            interfaceC834340WhR.onAnimationEnd();
                        }
                    }
                });
                animatorSet.start();
                return;
            }
            t2();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x05d1  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x05f3  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x065c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x06ae  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x072c  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x076b  */
    /* JADX WARN: Type inference failed for: r0v213, types: [T, com.bytedance.lighten.core.LightenImageRequestBuilder] */
    /* JADX WARN: Type inference failed for: r0v245, types: [T, com.bytedance.lighten.core.LightenImageRequestBuilder] */
    /* JADX WARN: Type inference failed for: r0v262, types: [T, com.bytedance.lighten.core.LightenImageRequestBuilder] */
    /* JADX WARN: Type inference failed for: r0v279, types: [T, com.bytedance.lighten.core.LightenImageRequestBuilder] */
    /* JADX WARN: Type inference failed for: r0v288, types: [T, com.bytedance.lighten.core.LightenImageRequestBuilder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(int r14, com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r15) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2008
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.uipack.adapter.viewholder.ChooseMusicGeneralViewHolder.h2(int, com.ss.android.ugc.aweme.music.new_model.MusicBuzModel):void");
    }

    public static ValueAnimator k2(int i, final SmartImageView smartImageView, final boolean z) {
        ValueAnimator valueAnimatorOfInt;
        if (z) {
            valueAnimatorOfInt = ValueAnimator.ofInt(0, i);
        } else {
            valueAnimatorOfInt = ValueAnimator.ofInt(i, 0);
        }
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1((Object) smartImageView, 207));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.03fL
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                smartImageView.setVisibility(0);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                if (z) {
                    smartImageView.setVisibility(0);
                } else {
                    smartImageView.setVisibility(8);
                }
            }
        });
        return valueAnimatorOfInt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChooseMusicGeneralViewHolder(View itemView, StyleConfig style, InterfaceC1344760kzP listener, AbstractC1344790kzS abstractC1344790kzS) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = style;
        this.b = listener;
        this.c = abstractC1344790kzS;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.b3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.d = smartImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mqu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_name);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.f = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m_5_res_0x7f0a597e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.g = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2___res_0x7f0abe15);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.h = textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2v8_res_0x7f0abb89);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.i = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2p__res_0x7f0aba9d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        TextView textView3 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.j = textView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nlg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        this.k = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3im_res_0x7f0abfb3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        this.r = dmtTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._47s_res_0x7f0ac9ff);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pmi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.f11385t = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dtb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.s = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m_m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        CheckableImageView checkableImageView = (CheckableImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        this.u = checkableImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rut);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        this.v = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2ng_res_0x7f0aba2b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
        this.n = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m_x);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "findViewById(...)");
        this.f11384m = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m_q);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17;
        this.l = imageView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2s0_res_0x7f0abb08);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18, "findViewById(...)");
        this.o = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m_y);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19, "findViewById(...)");
        this.p = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rt__res_0x7f0a75ca);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20, "findViewById(...)");
        SeekBar seekBar = (SeekBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rt__res_0x7f0a75c9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21, "findViewById(...)");
        this.x = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2qd_res_0x7f0abaa1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22, "findViewById(...)");
        this.y = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3g5_res_0x7f0abf75);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23, "findViewById(...)");
        this.z = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23;
        SmartImageView smartImageView2 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m6v);
        this.w = smartImageView2;
        if (abstractC1344790kzS != null) {
            abstractC1344790kzS.LJIJ(imageView2, checkableImageView);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wbf);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24 != null) {
            m2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24);
        }
        m2(smartImageView);
        m2(imageView);
        if (smartImageView2 != null) {
            m2(smartImageView2);
        }
        checkableImageView.setOnStateChangeListener(new InterfaceC834340WhR() { // from class: X.0kzX
            @Override // X.InterfaceC834340WhR
            public final void onAnimationEnd() {
            }

            @Override // X.InterfaceC834340WhR
            public final void onStateChange(int i) {
                if (i == 1) {
                    this.LIZ.t2();
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS65S0100000_28(this, 59));
        C05U6.LIZ(checkableImageView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(checkableImageView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.music.uipack.adapter.viewholder.ChooseMusicGeneralViewHolder.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass3.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass3 anonymousClass3, View view) {
                String simpleName;
                anonymousClass3.getClass();
                if (IMusicExternalServiceKt.LIZ().LJI().isLogin()) {
                    ChooseMusicGeneralViewHolder.this.j2();
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putString("enter_from", "");
                    bundle.putString("enter_method", "");
                    InterfaceC538980KyD interfaceC538980KyDLJI = IMusicExternalServiceKt.LIZ().LJI();
                    Context context = ChooseMusicGeneralViewHolder.this.u.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    interfaceC538980KyDLJI.LIZIZ(context, bundle, new ALambdaS896S0100000_12(ChooseMusicGeneralViewHolder.this, 595));
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass3.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uip.ada.vie.ChooseMusicGeneralViewHolder$3", "com_ss_android_ugc_aweme_music_uipack_adapter_viewholder_ChooseMusicGeneralViewHolder$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS65S0100000_28(this, 60));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS65S0100000_28(this, 61));
        if (style.isDarkModel()) {
            imageView2.setImageResource(R.drawable.__res_0x7f0833cd);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#e6ffffff"));
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80ffffff"));
            textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80ffffff"));
        }
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.0kzR
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar2) {
                this.a.D = true;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar2) {
                ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder = this.a;
                int progress = 0;
                chooseMusicGeneralViewHolder.D = false;
                MusicBuzModel musicBuzModel = chooseMusicGeneralViewHolder.E;
                if (musicBuzModel != null) {
                    String mid = musicBuzModel.getMusic().getMid();
                    if (mid != null && mid.equals(C1344770kzQ.LIZ)) {
                        C1344770kzQ.LIZLLL = true;
                    }
                    if (seekBar2 != null) {
                        progress = seekBar2.getProgress();
                    }
                    int presenterDuration = (int) (((musicBuzModel.getPresenterDuration() * 1.0f) / 10000) * progress);
                    AbstractC1344790kzS abstractC1344790kzS2 = chooseMusicGeneralViewHolder.c;
                    if (abstractC1344790kzS2 != null) {
                        abstractC1344790kzS2.LJJII(musicBuzModel, Integer.valueOf(chooseMusicGeneralViewHolder.G));
                    }
                    chooseMusicGeneralViewHolder.b.LJIIIIZZ(musicBuzModel, chooseMusicGeneralViewHolder, presenterDuration, musicBuzModel.getPresenterDuration());
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar2, int i, boolean z) {
                ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder = this.a;
                MusicBuzModel musicBuzModel = chooseMusicGeneralViewHolder.E;
                if (musicBuzModel != null && chooseMusicGeneralViewHolder.D) {
                    int presenterDuration = (int) (((musicBuzModel.getPresenterDuration() * 1.0f) / 10000) * i);
                    String strLIZ = C534840KrX.LIZ(presenterDuration);
                    musicBuzModel.setCurPlayTime(Integer.valueOf(presenterDuration));
                    chooseMusicGeneralViewHolder.y.setText(strLIZ);
                }
            }
        });
        this.f11382J = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(itemView, 359));
        this.K = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(itemView, 358));
        this.L = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(itemView, 357));
        this.M = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 444));
        this.N = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 443));
        this.f11383O = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 442));
        this.P = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 441));
    }
}
