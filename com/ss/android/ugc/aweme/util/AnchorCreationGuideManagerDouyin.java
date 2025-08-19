package com.ss.android.ugc.aweme.util;

import X.C778100UXl;
import X.C818000VwB;
import X.C818010VwC;
import X.C818020VwD;
import X.InterfaceC818030VwE;
import Y.AUListenerS208S0200000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class AnchorCreationGuideManagerDouyin implements IAnchorCreationGuideManagerService {
    public static volatile AnchorCreationGuideManagerDouyin LJIIIZ;
    public String LIZ;
    public WeakReference<InterfaceC818030VwE> LIZIZ;
    public AnimatorSet LIZJ;
    public final int LIZLLL = 3600000;
    public final C818000VwB LJ;
    public final boolean LJFF;
    public final int LJI;
    public final long LJII;
    public final long LJIIIIZZ;

    public static AnchorCreationGuideManagerDouyin LJIILL() {
        if (LJIIIZ == null) {
            synchronized (AnchorCreationGuideManagerDouyin.class) {
                if (LJIIIZ == null) {
                    LJIIIZ = new AnchorCreationGuideManagerDouyin();
                }
            }
        }
        return LJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.util.IAnchorCreationGuideManagerService
    public final void LJII(String str) {
    }

    @Override // com.ss.android.ugc.aweme.util.IAnchorCreationGuideManagerService
    public final void LJIIIIZZ(String str) {
    }

    @Override // com.ss.android.ugc.aweme.util.IAnchorCreationGuideManagerService
    public final boolean LJIIIZ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.util.IAnchorCreationGuideManagerService
    public final boolean LJIIJJI() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.util.IAnchorCreationGuideManagerService
    public final boolean LJIIL(String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.util.IAnchorCreationGuideManagerService
    public final void LJIILIIL(InterfaceC818030VwE anchor) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
    }

    @Override // com.ss.android.ugc.aweme.util.IAnchorCreationGuideManagerService
    public final void LJIILJJIL(InterfaceC818030VwE anchor) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
    }

    @Override // com.ss.android.ugc.aweme.util.IAnchorCreationGuideManagerService
    public final boolean LJFF() {
        return this.LJ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.util.IAnchorCreationGuideManagerService
    public final boolean LIZIZ() {
        if (this.LJ.LIZ() && this.LJFF) {
            return true;
        }
        return false;
    }

    public AnchorCreationGuideManagerDouyin() {
        C818000VwB c818000VwB;
        C778100UXl.LIZ.getClass();
        try {
            c818000VwB = (C818000VwB) ABManager.getInstance().getValue(true, "feed_anchor_boost_recording_config", 31744, C818000VwB.class);
            if (c818000VwB == null) {
                c818000VwB = C778100UXl.LIZIZ;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ex.anc78", "g", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            c818000VwB = C778100UXl.LIZIZ;
        }
        this.LJ = c818000VwB;
        C818020VwD.LIZ.getClass();
        this.LJFF = SettingsManager.getInstance().getBooleanValue("is_low_publish_activeness", false);
        this.LJI = 12;
        this.LJII = 200L;
        this.LJIIIIZZ = 100L;
    }

    @Override // com.ss.android.ugc.aweme.util.IAnchorCreationGuideManagerService
    public final void LIZJ(Aweme aweme, String str) {
        String aid;
        InterfaceC818030VwE interfaceC818030VwE;
        if (Intrinsics.areEqual("homepage_hot", str)) {
            String str2 = this.LIZ;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(str2, aid)) {
                this.LIZ = null;
                this.LIZIZ = null;
                AnimatorSet animatorSet = this.LIZJ;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                this.LIZJ = null;
                WeakReference<InterfaceC818030VwE> weakReference = this.LIZIZ;
                if (weakReference != null && (interfaceC818030VwE = weakReference.get()) != null) {
                    interfaceC818030VwE.LJI();
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.util.IAnchorCreationGuideManagerService
    public final String LJ(long j, Context context) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        if (j > 0 && Intrinsics.areEqual(this.LJ.LJFF(), "user_count")) {
            if (j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                String string = context.getResources().getString(R.string.__res_0x7f1121d3, Long.valueOf(j));
                Intrinsics.checkNotNull(string);
                return string;
            }
            String string2 = context.getResources().getString(R.string.__res_0x7f1121d4, Float.valueOf(j / 10000));
            Intrinsics.checkNotNull(string2);
            return string2;
        }
        String string3 = context.getResources().getString(R.string.__res_0x7f1121d5);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return string3;
    }

    @Override // com.ss.android.ugc.aweme.util.IAnchorCreationGuideManagerService
    public final String LIZLLL(long j, Context context) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        if (j > 0) {
            if (Intrinsics.areEqual(this.LJ.LIZJ(), "user_count")) {
                if (j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                    String string = context.getResources().getString(R.string.__res_0x7f11219a, Long.valueOf(j));
                    Intrinsics.checkNotNull(string);
                    return string;
                }
                String string2 = context.getResources().getString(R.string.__res_0x7f11219b, Float.valueOf(j / 10000));
                Intrinsics.checkNotNull(string2);
                return string2;
            }
            if (Intrinsics.areEqual(this.LJ.LIZJ(), "user_count_mv_new_type")) {
                if (j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                    String string3 = context.getResources().getString(R.string.__res_0x7f1121d7, Long.valueOf(j));
                    Intrinsics.checkNotNull(string3);
                    return string3;
                }
                String string4 = context.getResources().getString(R.string.__res_0x7f1121d8, Float.valueOf(j / 10000));
                Intrinsics.checkNotNull(string4);
                return string4;
            }
        }
        String string5 = context.getResources().getString(R.string.__res_0x7f11219c);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        return string5;
    }

    @Override // com.ss.android.ugc.aweme.util.IAnchorCreationGuideManagerService
    public final void LIZ(String str, Aweme aweme, int i) {
        String aid;
        InterfaceC818030VwE interfaceC818030VwE;
        if (Intrinsics.areEqual("homepage_hot", str)) {
            String str2 = this.LIZ;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(str2, aid) && i == this.LJ.LJ()) {
                if (this.LJ.LIZIZ() <= 0 || System.currentTimeMillis() - C818010VwC.LIZ.getLong("last_time_anchor_shown", 0L) > this.LJ.LIZIZ() * this.LIZLLL) {
                    WeakReference<InterfaceC818030VwE> weakReference = this.LIZIZ;
                    if (weakReference != null && (interfaceC818030VwE = weakReference.get()) != null) {
                        interfaceC818030VwE.LIZIZ();
                    }
                    C818010VwC.LIZ.storeLong("last_time_anchor_shown", System.currentTimeMillis());
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.util.IAnchorCreationGuideManagerService
    public final void LJI(Aweme aweme, String str, InterfaceC818030VwE anchor) {
        InterfaceC818030VwE interfaceC818030VwE;
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        if (aweme != null && LIZIZ() && Intrinsics.areEqual("homepage_hot", str) && !Intrinsics.areEqual(this.LIZ, aweme.getAid())) {
            this.LIZ = aweme.getAid();
            this.LIZIZ = new WeakReference<>(anchor);
            AnimatorSet animatorSet = this.LIZJ;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            this.LIZJ = null;
            WeakReference<InterfaceC818030VwE> weakReference = this.LIZIZ;
            if (weakReference != null && (interfaceC818030VwE = weakReference.get()) != null) {
                interfaceC818030VwE.LJI();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.util.IAnchorCreationGuideManagerService
    public final void LJIIJ(final DmtTextView mTitleText, final ImageView mDivider, final DmtTextView mTagText, final RemoteImageView mIconImage, final String newText, final UrlModel urlModel) {
        int width;
        int width2;
        char c;
        Intrinsics.checkNotNullParameter(mTitleText, "mTitleText");
        Intrinsics.checkNotNullParameter(mDivider, "mDivider");
        Intrinsics.checkNotNullParameter(mTagText, "mTagText");
        Intrinsics.checkNotNullParameter(mIconImage, "mIconImage");
        Intrinsics.checkNotNullParameter(newText, "newText");
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        TextPaint paint = mTitleText.getPaint();
        paint.getTextBounds(mTitleText.getText().toString(), 0, mTitleText.getText().length(), rect);
        paint.getTextBounds(newText, 0, newText.length(), rect2);
        int iWidth = rect2.width() - rect.width();
        if (!TextUtils.isEmpty(mTagText.getText())) {
            width = 0;
        } else {
            width = mTagText.getWidth();
        }
        if (mDivider.getVisibility() == 8) {
            width2 = 0;
        } else {
            width2 = mDivider.getWidth() + this.LJI;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(mTitleText.getWidth() + width + width2, iWidth + mTitleText.getWidth());
        valueAnimatorOfInt.setDuration(500L);
        final ViewGroup.LayoutParams layoutParams = mTitleText.getLayoutParams();
        valueAnimatorOfInt.addUpdateListener(new AUListenerS208S0200000_1(layoutParams, mTitleText, 46));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.03kb
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationCancel(animation);
                ViewGroup.LayoutParams layoutParams2 = layoutParams;
                layoutParams2.width = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(mTitleText, layoutParams2);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                ViewGroup.LayoutParams layoutParams2 = layoutParams;
                layoutParams2.width = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(mTitleText, layoutParams2);
            }
        });
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(mTitleText, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(this.LJII);
        objectAnimatorOfFloat.setStartDelay(this.LJIIIIZZ);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(mTagText, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat2.setDuration(this.LJII);
        objectAnimatorOfFloat2.setStartDelay(this.LJIIIIZZ);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(mDivider, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat3.setDuration(this.LJII);
        objectAnimatorOfFloat3.setStartDelay(this.LJIIIIZZ);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(mTitleText, "alpha", 0.0f, 1.0f);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat4, new AnimatorListenerAdapter() { // from class: X.0VwF
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                DmtTextView dmtTextView = mTitleText;
                String str = newText;
                dmtTextView.setEllipsize(null);
                dmtTextView.setGravity(8388627);
                dmtTextView.setInputType(dmtTextView.getInputType() & (-131073));
                dmtTextView.setText(str);
                mDivider.setVisibility(8);
                mTagText.setVisibility(8);
            }
        });
        objectAnimatorOfFloat4.setDuration(this.LJII);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(mIconImage, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat5.setDuration(this.LJIIIIZZ);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat5, new AnimatorListenerAdapter() { // from class: X.08OW
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                FrescoHelper.LJIIJJI(urlModel, mIconImage);
            }
        });
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(mIconImage, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat6.setDuration(this.LJIIIIZZ);
        AnimatorSet animatorSet = new AnimatorSet();
        if (TextUtils.isEmpty(mTagText.getText())) {
            c = 0;
            animatorSet.playTogether(valueAnimatorOfInt, objectAnimatorOfFloat, objectAnimatorOfFloat5);
        } else {
            c = 0;
            animatorSet.playTogether(valueAnimatorOfInt, objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat5);
        }
        Animator[] animatorArr = new Animator[2];
        animatorArr[c] = objectAnimatorOfFloat;
        animatorArr[1] = objectAnimatorOfFloat4;
        animatorSet.playSequentially(animatorArr);
        Animator[] animatorArr2 = new Animator[2];
        animatorArr2[c] = objectAnimatorOfFloat5;
        animatorArr2[1] = objectAnimatorOfFloat6;
        animatorSet.playSequentially(animatorArr2);
        animatorSet.start();
        this.LIZJ = animatorSet;
    }
}
