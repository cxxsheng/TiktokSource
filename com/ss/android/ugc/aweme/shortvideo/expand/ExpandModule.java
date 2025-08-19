package com.ss.android.ugc.aweme.shortvideo.expand;

import X.AbstractC759460Tjx;
import X.C05U6;
import X.C0SRG;
import X.C0T54;
import X.C0TJP;
import X.C0TKA;
import X.C0TL0;
import X.C0TL2;
import X.C0U2S;
import X.C1044620dBJ;
import X.C1G59;
import X.C423810Gcq;
import X.C427150GiE;
import X.C679090Qdc;
import X.C722060SDx;
import X.C759230Tja;
import X.C759290Tjg;
import X.C759310Tji;
import X.C759320Tjj;
import X.C759350Tjm;
import X.C759380Tjp;
import X.C759390Tjq;
import X.C759560Tk7;
import X.C769960U2d;
import X.InterfaceC759470Tjy;
import Y.AUListenerS203S0100000_18;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Application;
import android.graphics.PointF;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Layout;
import android.text.Spanned;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.property.CreateEnableLimitImagePublishTextCount;
import com.ss.android.ugc.aweme.setting.PublishVideoTitleExperiment;
import com.ss.android.ugc.aweme.shortvideo.TitleModule;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.experiment.ImagesCaptionMaxLength;
import com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishActivity;
import com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.view.HashTagMentionEditText;
import com.ss.android.ugc.aweme.shortvideo.view.TouchWatcherDmtEditText;
import com.ss.android.ugc.aweme.shortvideo.widget.ExpandableLinearLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public final class ExpandModule implements ByteXGenericLifecycleObserver {
    public View A;
    public View B;
    public boolean C;
    public boolean D;
    public boolean E;
    public final boolean F;
    public Integer G;
    public long H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public C759230Tja f12472J;
    public C759290Tjg K;
    public final boolean L;
    public AbstractC759460Tjx M;
    public final Lazy<C0U2S> N;

    /* renamed from: O, reason: collision with root package name */
    public final C759390Tjq f12473O;
    public final C759380Tjp P;
    public final Activity a;
    public final Fragment b;
    public final ViewGroup c;
    public final TitleModule d;
    public final C769960U2d e;
    public final VideoPublishEditModel f;
    public int g;
    public int h;
    public int i;
    public final DmtTextView j;
    public final View k;
    public final DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public final View f12474m;
    public final TextView n;
    public final View o;
    public final ViewGroup p;
    public final ViewGroup q;
    public final ExpandableLinearLayout r;
    public final TouchWatcherDmtEditText s;

    /* renamed from: t, reason: collision with root package name */
    public final HashTagMentionEditText f12475t;
    public final C759350Tjm u;
    public final View v;
    public final InputMethodManager w;
    public final LinearLayout x;
    public final View y;
    public View z;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            release();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        LJIIIIZZ(true);
    }

    public final C0U2S LIZLLL() {
        return this.N.getValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        this.C = false;
        this.i = 0;
        C759350Tjm c759350Tjm = this.u;
        c759350Tjm.LIZLLL = false;
        c759350Tjm.LIZIZ = 0;
    }

    public final void LJFF() {
        InputMethodManager inputMethodManager;
        if (this.u.LIZLLL && (inputMethodManager = this.w) != null) {
            inputMethodManager.hideSoftInputFromWindow(this.f12475t.getWindowToken(), 0);
        }
    }

    public final void LIZIZ() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id._37i_res_0x7f0ac3a4);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        this.z = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id._38q_res_0x7f0ac3d5);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
        this.A = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id._36p_res_0x7f0ac383);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
        this.B = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }

    public final boolean LJII() {
        int height;
        int height2;
        Layout layout;
        HashTagMentionEditText hashTagMentionEditText = this.f12475t;
        if (hashTagMentionEditText != null && (layout = hashTagMentionEditText.getLayout()) != null) {
            height = layout.getHeight();
        } else {
            height = 0;
        }
        Integer num = this.G;
        if (num != null) {
            height2 = num.intValue();
        } else {
            height2 = this.f12475t.getHeight();
        }
        if (height <= height2) {
            return false;
        }
        return true;
    }

    public final void LJIIIZ() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i;
        ViewGroup.LayoutParams layoutParams = this.q.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            i = marginLayoutParams.topMargin;
        } else {
            i = 0;
        }
        int i2 = (this.h - this.i) - i;
        layoutParams.height = i2;
        if (this.A != null && !this.C && !this.r.k) {
            layoutParams.height = i2 - C427150GiE.LIZ(88.0d);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.q, layoutParams);
        this.q.setVisibility(0);
    }

    public final void LIZJ() {
        final ExpandableLinearLayout expandableLinearLayout = this.r;
        if (!expandableLinearLayout.k) {
            int i = this.g;
            int i2 = this.h - this.i;
            ValueAnimator valueAnimator = expandableLinearLayout.g;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                return;
            }
            expandableLinearLayout.e = i;
            expandableLinearLayout.f = i2;
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new TypeEvaluator<PointF>() { // from class: X.0DYl
                public final PointF LIZ = new PointF(0.0f, 0.0f);

                @Override // android.animation.TypeEvaluator
                public final PointF evaluate(float f, PointF pointF, PointF pointF2) {
                    PointF startValue = pointF;
                    PointF endValue = pointF2;
                    Intrinsics.checkNotNullParameter(startValue, "startValue");
                    Intrinsics.checkNotNullParameter(endValue, "endValue");
                    float f2 = startValue.x;
                    float f3 = f2 + ((endValue.x - f2) * f);
                    float f4 = startValue.y;
                    float f5 = f4 + (f * (endValue.y - f4));
                    PointF pointF3 = this.LIZ;
                    pointF3.x = f3;
                    pointF3.y = f5;
                    return pointF3;
                }
            }, new PointF(expandableLinearLayout.a, expandableLinearLayout.b), new PointF(i, i2));
            valueAnimatorOfObject.setDuration(250L);
            valueAnimatorOfObject.removeAllUpdateListeners();
            valueAnimatorOfObject.removeAllListeners();
            valueAnimatorOfObject.addUpdateListener(expandableLinearLayout);
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfObject, new AnimatorListenerAdapter() { // from class: X.0Tju
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ExpandableLinearLayout expandableLinearLayout2 = expandableLinearLayout;
                    expandableLinearLayout2.k = true;
                    InterfaceC759470Tjy expandListener = expandableLinearLayout2.getExpandListener();
                    if (expandListener != null) {
                        expandListener.LIZJ();
                    }
                }
            });
            expandableLinearLayout.g = valueAnimatorOfObject;
            InterfaceC759470Tjy interfaceC759470Tjy = expandableLinearLayout.i;
            if (interfaceC759470Tjy != null) {
                interfaceC759470Tjy.LIZ();
            }
            ValueAnimator valueAnimator2 = expandableLinearLayout.g;
            if (valueAnimator2 == null) {
                return;
            }
            valueAnimator2.start();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void release() {
        C759350Tjm c759350Tjm = this.u;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(c759350Tjm.LIZ.getViewTreeObserver(), c759350Tjm.LJFF);
        c759350Tjm.LJ.clear();
        AbstractC759460Tjx abstractC759460Tjx = this.M;
        if (abstractC759460Tjx != null) {
            C759560Tk7 c759560Tk7 = C759560Tk7.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(abstractC759460Tjx.LIZ());
            sb.append(':');
            sb.append("cancel_all");
            C1G59.LJIILJJIL(c759560Tk7, "RecommendFrameManager", StringBuilderCache.release(sb));
            synchronized (abstractC759460Tjx.LIZIZ) {
                abstractC759460Tjx.LIZ.clear();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJ() {
        /*
            r4 = this;
            android.view.View r0 = r4.y
            if (r0 == 0) goto L13
            int r0 = r0.getMeasuredHeight()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r0 == 0) goto L13
            int r0 = r0.intValue()
            return r0
        L13:
            boolean r0 = com.ss.android.ugc.aweme.settings.PublishSelectedCoverOptExperiment.LIZIZ()
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L68
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r4.f
            com.ss.ugc.aweme.creative.PublishModel r0 = r0.getPublishModel()
            boolean r0 = r0.isCoverImageEdited()
            if (r0 != 0) goto L41
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r4.f
            int r1 = r0.videoWidth()
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r4.f
            int r0 = r0.videoHeight()
            if (r1 <= r0) goto L36
        L35:
            r3 = 1
        L36:
            boolean r0 = com.ss.android.ugc.aweme.settings.PublishSelectedCoverOptExperiment.LIZJ()
            if (r0 == 0) goto La2
            int r0 = X.C0TEI.LIZJ(r3)
            return r0
        L41:
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r4.f
            com.ss.ugc.aweme.creative.NleCoverEditDraftModel r0 = r0.getNleCoverEditDraftModel()
            com.ss.ugc.aweme.creative.CoverClipParams r0 = r0.getCoverClipParams()
            if (r0 == 0) goto L66
            int r1 = r0.getDraftCoverWidth()
        L51:
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r4.f
            com.ss.ugc.aweme.creative.NleCoverEditDraftModel r0 = r0.getNleCoverEditDraftModel()
            com.ss.ugc.aweme.creative.CoverClipParams r0 = r0.getCoverClipParams()
            if (r0 == 0) goto L64
            int r0 = r0.getDraftCoverHeight()
        L61:
            if (r1 <= r0) goto L36
            goto L35
        L64:
            r0 = 0
            goto L61
        L66:
            r1 = 0
            goto L51
        L68:
            int r1 = com.ss.android.ugc.aweme.settings.PublishSelectedCoverOptExperiment.LIZ()
            r0 = 2
            if (r0 != r1) goto L36
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r4.f
            com.ss.ugc.aweme.creative.NleCoverEditDraftModel r0 = r0.getNleCoverEditDraftModel()
            com.ss.ugc.aweme.creative.CoverClipParams r0 = r0.getCoverClipParams()
            if (r0 == 0) goto L36
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r4.f
            com.ss.ugc.aweme.creative.NleCoverEditDraftModel r0 = r0.getNleCoverEditDraftModel()
            com.ss.ugc.aweme.creative.CoverClipParams r0 = r0.getCoverClipParams()
            if (r0 == 0) goto La0
            int r1 = r0.getDraftCoverWidth()
        L8b:
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r4.f
            com.ss.ugc.aweme.creative.NleCoverEditDraftModel r0 = r0.getNleCoverEditDraftModel()
            com.ss.ugc.aweme.creative.CoverClipParams r0 = r0.getCoverClipParams()
            if (r0 == 0) goto L9e
            int r0 = r0.getDraftCoverHeight()
        L9b:
            if (r1 <= r0) goto L36
            goto L35
        L9e:
            r0 = 0
            goto L9b
        La0:
            r1 = 0
            goto L8b
        La2:
            r0 = 144(0x90, float:2.02E-43)
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.expand.ExpandModule.LJ():int");
    }

    public final void LIZ(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Pattern pattern = C0TJP.LIZ;
        if (C0TJP.LIZJ(this.f)) {
            LJI(true);
        } else {
            block.invoke();
        }
    }

    public final void LJIILL(int i) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        this.r.setInitHeight(i);
        C1044620dBJ.LJJJLL(this.r, i);
        ExpandableLinearLayout expandableLinearLayout = this.r;
        expandableLinearLayout.d = i;
        expandableLinearLayout.f = i;
        expandableLinearLayout.requestLayout();
        ViewGroup viewGroup = this.p;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (viewGroup != null) {
            layoutParams = viewGroup.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams3.topMargin = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.p, marginLayoutParams3);
        }
        LinearLayout linearLayout = this.x;
        if (linearLayout != null) {
            layoutParams2 = linearLayout.getLayoutParams();
        }
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            marginLayoutParams2.topMargin = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.x, marginLayoutParams2);
        }
        ViewGroup.LayoutParams layoutParams3 = this.q.getLayoutParams();
        if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
            marginLayoutParams.topMargin = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.q, marginLayoutParams);
        }
    }

    public final void LJI(boolean z) {
        List<EditVideoSegment> videoList;
        if (z) {
            TextView textView = this.n;
            if (textView != null) {
                textView.setVisibility(0);
            }
        } else {
            TextView textView2 = this.n;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        }
        if (!this.f.isImageEditMode()) {
            PublishVideoTitleExperiment publishVideoTitleExperiment = PublishVideoTitleExperiment.INSTANCE;
            if (!publishVideoTitleExperiment.isEnterAlwaysShow()) {
                if (publishVideoTitleExperiment.isEnterShowOnlyDurationMore1Min()) {
                    long j = this.f.editVideoDuration;
                    long duration = 0;
                    if (j <= 0) {
                        if (this.H <= 0) {
                            try {
                                NLEEditor nLEEditorLIZ = C0SRG.LIZ();
                                nLEEditorLIZ.LJIILIIL(this.f.getNLEModelString());
                                this.H = nLEEditorLIZ.LJIIIZ().getDuration() / 1000;
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.exp6.exp32", "gvidu", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                        j = this.H;
                        if (j <= 0) {
                            EditPreviewInfo previewInfo = this.f.getPreviewInfo();
                            if (previewInfo != null && (videoList = previewInfo.getVideoList()) != null) {
                                Iterator<T> it = videoList.iterator();
                                while (it.hasNext()) {
                                    duration += ((EditVideoSegment) it.next()).getVideoFileInfo().getDuration();
                                }
                                j = duration;
                            } else {
                                return;
                            }
                        }
                    }
                    if (j < 60000) {
                        return;
                    }
                } else {
                    return;
                }
            }
            TextView textView3 = this.n;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
        }
    }

    public final void LJIIIIZZ(boolean z) {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        this.i = 0;
        this.D = true;
        this.f12475t.setCursorVisible(false);
        C759230Tja c759230Tja = this.f12472J;
        if (c759230Tja != null) {
            EditText editText = c759230Tja.LIZIZ;
            if (editText != null) {
                editText.setCursorVisible(false);
            }
            EditText editText2 = c759230Tja.LIZIZ;
            if (editText2 != null) {
                editText2.clearFocus();
            }
        }
        C759290Tjg c759290Tjg = this.K;
        if (c759290Tjg != null) {
            TouchWatcherDmtEditText touchWatcherDmtEditText = c759290Tjg.LIZJ;
            if (touchWatcherDmtEditText != null) {
                touchWatcherDmtEditText.setCursorVisible(false);
            }
            TouchWatcherDmtEditText touchWatcherDmtEditText2 = c759290Tjg.LIZJ;
            if (touchWatcherDmtEditText2 != null) {
                touchWatcherDmtEditText2.clearFocus();
            }
        }
        if (this.r.getTranslationY() != 0.0f) {
            this.r.setTranslationY(0.0f);
        }
        LIZLLL().LIZ();
        C769960U2d c769960U2d = this.e;
        if (c769960U2d != null) {
            c769960U2d.LIZIZ();
        }
        LJIIL(false, z);
        this.q.setVisibility(8);
        LIZ(new ALambdaS849S0100000_18(this, 80));
        final ExpandableLinearLayout expandableLinearLayout = this.r;
        if (expandableLinearLayout.k && (((valueAnimator = expandableLinearLayout.g) == null || !valueAnimator.isRunning()) && (valueAnimator2 = expandableLinearLayout.g) != null)) {
            InterfaceC759470Tjy interfaceC759470Tjy = expandableLinearLayout.i;
            if (interfaceC759470Tjy != null) {
                interfaceC759470Tjy.LIZLLL();
            }
            valueAnimator2.setObjectValues(new PointF(expandableLinearLayout.a, expandableLinearLayout.b), new PointF(expandableLinearLayout.e, expandableLinearLayout.f));
            valueAnimator2.removeAllUpdateListeners();
            valueAnimator2.removeAllListeners();
            valueAnimator2.addUpdateListener(expandableLinearLayout);
            TimonTransmit.android_animation_Animator_addListener(valueAnimator2, new AnimatorListenerAdapter() { // from class: X.0Tjv
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ExpandableLinearLayout expandableLinearLayout2 = expandableLinearLayout;
                    expandableLinearLayout2.k = false;
                    InterfaceC759470Tjy expandListener = expandableLinearLayout2.getExpandListener();
                    if (expandListener != null) {
                        expandListener.reverse();
                    }
                }
            });
            valueAnimator2.reverse();
        }
        LIZ(new ALambdaS849S0100000_18(this, 81));
        this.D = false;
    }

    public final void LJIIJ(C759230Tja c759230Tja) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        this.f12472J = c759230Tja;
        if (c759230Tja != null) {
            final int i = this.I;
            final ALambdaS849S0100000_18 aLambdaS849S0100000_18 = new ALambdaS849S0100000_18(this, 76);
            int iLIZ = C423810Gcq.LIZ(176.0d);
            ExpandableLinearLayout expandableLinearLayout = c759230Tja.LJ;
            if (expandableLinearLayout != null && (layoutParams2 = expandableLinearLayout.getLayoutParams()) != null) {
                layoutParams2.height = iLIZ;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c759230Tja.LIZ, R.id.djj);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
                layoutParams.height = iLIZ;
            }
            int iLIZ2 = C423810Gcq.LIZ(32.0d);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c759230Tja.LIZ, R.id.ohd);
            ViewGroup.MarginLayoutParams marginLayoutParams4 = null;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                    marginLayoutParams3.topMargin += iLIZ2;
                } else {
                    marginLayoutParams3 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, marginLayoutParams3);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c759230Tja.LIZ, R.id.kik);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                ViewGroup.LayoutParams layoutParams4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
                if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                    marginLayoutParams2.topMargin += iLIZ2;
                } else {
                    marginLayoutParams2 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, marginLayoutParams2);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c759230Tja.LIZ, R.id.puv);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                ViewGroup.LayoutParams layoutParams5 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams();
                if ((layoutParams5 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams5) != null) {
                    marginLayoutParams.topMargin += iLIZ2;
                    marginLayoutParams4 = marginLayoutParams;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, marginLayoutParams4);
            }
            EditText editText = c759230Tja.LIZIZ;
            if (editText != null) {
                final HashTagMentionEditText hashTagMentionEditText = c759230Tja.LIZJ;
                Intrinsics.checkNotNull(hashTagMentionEditText);
                editText.setFilters(new C0TL0[]{new InputFilter(i, hashTagMentionEditText) { // from class: X.0TL0
                    public final int a;
                    public final EditText b;

                    {
                        Intrinsics.checkNotNullParameter(hashTagMentionEditText, "associatedEditText");
                        this.a = i;
                        this.b = hashTagMentionEditText;
                    }

                    @Override // android.text.InputFilter
                    public final CharSequence filter(CharSequence charSequence, int i2, int i3, Spanned spanned, int i4, int i5) {
                        int length;
                        int iMin = Math.min(this.a - this.b.getText().length(), ImagesCaptionMaxLength.LIZ());
                        if (spanned != null) {
                            length = spanned.length();
                        } else {
                            length = 0;
                        }
                        int i6 = iMin - (length - (i5 - i4));
                        Activity currentActivity = ApplicationHolder.getCurrentActivity();
                        if (currentActivity != null && i6 < i3 - i2) {
                            if (iMin != ImagesCaptionMaxLength.LIZ()) {
                                if (CreateEnableLimitImagePublishTextCount.LIZ()) {
                                    Application applicationLIZIZ = C2268221DjV.LIZIZ();
                                    String string = currentActivity.getString(R.string.__res_0x7f117ac3);
                                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                    String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(this.a)}, 1));
                                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                    CreativeStyleToastFactory.LIZLLL(applicationLIZIZ, str, CreativeStyleToastFactory.ToastScene.PUBLISH);
                                } else {
                                    Application applicationLIZIZ2 = C2268221DjV.LIZIZ();
                                    String string2 = currentActivity.getString(R.string.__res_0x7f117ac2);
                                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                    String str2 = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(this.a)}, 1));
                                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                                    CreativeStyleToastFactory.LIZLLL(applicationLIZIZ2, str2, CreativeStyleToastFactory.ToastScene.PUBLISH);
                                }
                            } else {
                                Application applicationLIZIZ3 = C2268221DjV.LIZIZ();
                                String string3 = currentActivity.getString(R.string.__res_0x7f112c1d);
                                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                String str3 = String.format(string3, Arrays.copyOf(new Object[]{Integer.valueOf(ImagesCaptionMaxLength.LIZ())}, 1));
                                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                                CreativeStyleToastFactory.LIZLLL(applicationLIZIZ3, str3, CreativeStyleToastFactory.ToastScene.PUBLISH);
                            }
                        }
                        if (i6 <= 0) {
                            return "";
                        }
                        if (i6 >= i3 - i2) {
                            return null;
                        }
                        int i7 = i6 + i2;
                        Intrinsics.checkNotNull(charSequence);
                        if (Character.isHighSurrogate(charSequence.charAt(i7 - 1)) && i7 - 1 == i2) {
                            return "";
                        }
                        return charSequence.subSequence(i2, i7);
                    }
                }});
            }
            EditText editText2 = c759230Tja.LIZIZ;
            if (editText2 != null) {
                editText2.setVisibility(0);
            }
            EditText editText3 = c759230Tja.LIZIZ;
            if (editText3 != null) {
                editText3.measure(0, 0);
            }
            EditText editText4 = c759230Tja.LIZIZ;
            if (editText4 != null) {
                editText4.getMeasuredHeight();
            }
            EditText editText5 = c759230Tja.LIZIZ;
            if (editText5 != null) {
                editText5.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0Tk1
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view, boolean z) {
                        if (z) {
                            aLambdaS849S0100000_18.invoke();
                        }
                    }
                });
            }
            TextView textView = c759230Tja.LIZLLL;
            if (textView != null) {
                textView.setVisibility(0);
            }
            C05U6.LIZ(c759230Tja.LIZLLL);
        }
    }

    public final void LJIIJJI(C759290Tjg c759290Tjg) {
        Editable text;
        this.K = c759290Tjg;
        if (c759290Tjg != null) {
            final ALambdaS849S0100000_18 aLambdaS849S0100000_18 = new ALambdaS849S0100000_18(this, 77);
            TouchWatcherDmtEditText touchWatcherDmtEditText = c759290Tjg.LIZJ;
            if (touchWatcherDmtEditText != null) {
                touchWatcherDmtEditText.setFilters(new InputFilter[]{new C0TL2(), new C0TKA()});
            }
            TouchWatcherDmtEditText touchWatcherDmtEditText2 = c759290Tjg.LIZJ;
            if (touchWatcherDmtEditText2 != null) {
                touchWatcherDmtEditText2.setVisibility(0);
            }
            TouchWatcherDmtEditText touchWatcherDmtEditText3 = c759290Tjg.LIZJ;
            if (touchWatcherDmtEditText3 != null) {
                touchWatcherDmtEditText3.setPadding(0, 0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            LinearLayout linearLayout = c759290Tjg.LJII;
            if (linearLayout != null) {
                C679090Qdc.LIZJ(linearLayout, 0, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 0, 0);
            }
            TouchWatcherDmtEditText touchWatcherDmtEditText4 = c759290Tjg.LIZJ;
            if (touchWatcherDmtEditText4 != null) {
                touchWatcherDmtEditText4.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0Tk0
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view, boolean z) {
                        if (z) {
                            aLambdaS849S0100000_18.invoke();
                        }
                    }
                });
            }
            TouchWatcherDmtEditText touchWatcherDmtEditText5 = c759290Tjg.LIZJ;
            if (touchWatcherDmtEditText5 != null) {
                touchWatcherDmtEditText5.addTextChangedListener(c759290Tjg.LJIIL);
            }
            C759310Tji c759310Tji = c759290Tjg.LJIIL;
            Editable text2 = null;
            if (c759310Tji != null) {
                TouchWatcherDmtEditText touchWatcherDmtEditText6 = c759290Tjg.LIZJ;
                if (touchWatcherDmtEditText6 != null) {
                    text = touchWatcherDmtEditText6.getText();
                } else {
                    text = null;
                }
                c759310Tji.onTextChanged(text, 0, 0, 0);
            }
            HashTagMentionEditText hashTagMentionEditText = c759290Tjg.LJFF;
            if (hashTagMentionEditText != null) {
                hashTagMentionEditText.addTextChangedListener(c759290Tjg.LJIILIIL);
            }
            C759320Tjj c759320Tjj = c759290Tjg.LJIILIIL;
            if (c759320Tjj != null) {
                HashTagMentionEditText hashTagMentionEditText2 = c759290Tjg.LJFF;
                if (hashTagMentionEditText2 != null) {
                    text2 = hashTagMentionEditText2.getText();
                }
                c759320Tjj.onTextChanged(text2, 0, 0, 0);
            }
            HashTagMentionEditText hashTagMentionEditText3 = c759290Tjg.LJFF;
            if (hashTagMentionEditText3 != null) {
                hashTagMentionEditText3.LJIIJ(new InputFilter() { // from class: X.0TK9
                    @Override // android.text.InputFilter
                    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                        int length;
                        if (spanned != null) {
                            length = spanned.length();
                        } else {
                            length = 0;
                        }
                        int i5 = 1000 - (length - (i4 - i3));
                        Activity currentActivity = ApplicationHolder.getCurrentActivity();
                        if (currentActivity != null && i5 < i2 - i) {
                            Application applicationLIZIZ = C2268221DjV.LIZIZ();
                            String string = currentActivity.getString(R.string.__res_0x7f117ac2);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            String str = String.format(string, Arrays.copyOf(new Object[]{1000}, 1));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                            CreativeStyleToastFactory.LIZLLL(applicationLIZIZ, str, CreativeStyleToastFactory.ToastScene.PUBLISH);
                        }
                        if (i5 <= 0) {
                            return "";
                        }
                        if (i5 >= i2 - i) {
                            return null;
                        }
                        int i6 = i5 + i;
                        Intrinsics.checkNotNull(charSequence);
                        int i7 = i6 - 1;
                        if (Character.isHighSurrogate(charSequence.charAt(i7))) {
                            if (i7 == i) {
                                return "";
                            }
                            i6 = i7;
                        }
                        return charSequence.subSequence(i, i6);
                    }
                });
            }
            HashTagMentionEditText hashTagMentionEditText4 = c759290Tjg.LJFF;
            if (hashTagMentionEditText4 != null) {
                C679090Qdc.LIZJ(hashTagMentionEditText4, 0, 0, 0, 0);
            }
            TextView textView = c759290Tjg.LJI;
            if (textView != null) {
                textView.setVisibility(0);
            }
            C05U6.LIZ(c759290Tjg.LJI);
            c759290Tjg.LJ(false);
        }
    }

    public final void LJIILJJIL(boolean z) {
        String strLIZIZ;
        boolean z2;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        ViewGroup.MarginLayoutParams marginLayoutParams5;
        ViewGroup.MarginLayoutParams marginLayoutParams6;
        if (PublishVideoTitleExperiment.INSTANCE.isOpen() && C0T54.LJ(C722060SDx.LIZ(this.f))) {
            if (!z) {
                int iLJ = LJ();
                C759290Tjg c759290Tjg = this.K;
                if (c759290Tjg != null) {
                    strLIZIZ = c759290Tjg.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                if (strLIZIZ != null && strLIZIZ.length() != 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    int iRoundToInt = iLJ + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    ExpandableLinearLayout expandableLinearLayout = this.r;
                    expandableLinearLayout.d = iRoundToInt;
                    expandableLinearLayout.f = iRoundToInt;
                    expandableLinearLayout.requestLayout();
                    C1044620dBJ.LJJJLL(this.r, iRoundToInt);
                    ViewGroup viewGroup = this.p;
                    if (viewGroup != null) {
                        layoutParams3 = viewGroup.getLayoutParams();
                    } else {
                        layoutParams3 = null;
                    }
                    if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams6 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                        marginLayoutParams6.topMargin = iRoundToInt;
                    }
                    ViewGroup.LayoutParams layoutParams5 = this.q.getLayoutParams();
                    if ((layoutParams5 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams5) != null) {
                        marginLayoutParams5.topMargin = iRoundToInt;
                    }
                    LinearLayout linearLayout = this.x;
                    if (linearLayout != null) {
                        layoutParams4 = linearLayout.getLayoutParams();
                    } else {
                        layoutParams4 = null;
                    }
                    if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                        marginLayoutParams4.topMargin = iRoundToInt;
                    }
                    LinearLayout linearLayout2 = this.x;
                    if (linearLayout2 != null) {
                        linearLayout2.requestLayout();
                    }
                } else {
                    int iRoundToInt2 = iLJ + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 46, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    ExpandableLinearLayout expandableLinearLayout2 = this.r;
                    expandableLinearLayout2.d = iRoundToInt2;
                    expandableLinearLayout2.f = iRoundToInt2;
                    expandableLinearLayout2.requestLayout();
                    C1044620dBJ.LJJJLL(this.r, iRoundToInt2);
                    ViewGroup viewGroup2 = this.p;
                    if (viewGroup2 != null) {
                        layoutParams = viewGroup2.getLayoutParams();
                    } else {
                        layoutParams = null;
                    }
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams3.topMargin = iRoundToInt2;
                    }
                    ViewGroup.LayoutParams layoutParams6 = this.q.getLayoutParams();
                    if ((layoutParams6 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams6) != null) {
                        marginLayoutParams2.topMargin = iRoundToInt2;
                    }
                    LinearLayout linearLayout3 = this.x;
                    if (linearLayout3 != null) {
                        layoutParams2 = linearLayout3.getLayoutParams();
                    } else {
                        layoutParams2 = null;
                    }
                    if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                        marginLayoutParams.topMargin = iRoundToInt2;
                    }
                    LinearLayout linearLayout4 = this.x;
                    if (linearLayout4 != null) {
                        linearLayout4.requestLayout();
                    }
                }
                ExpandableLinearLayout expandableLinearLayout3 = this.r;
                if (expandableLinearLayout3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(expandableLinearLayout3, null);
                }
                ExpandableLinearLayout expandableLinearLayout4 = this.r;
                if (expandableLinearLayout4 != null) {
                    expandableLinearLayout4.setClickable(false);
                    return;
                }
                return;
            }
            ExpandableLinearLayout expandableLinearLayout5 = this.r;
            if (expandableLinearLayout5 == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(expandableLinearLayout5, new View.OnClickListener() { // from class: X.04jx
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1224604jx.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1224604jx viewOnClickListenerC1224604jx, View view) {
                    String simpleName;
                    viewOnClickListenerC1224604jx.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1224604jx.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.exp6.ExpandModule$tryRefreshForVideoTitleExp$1", "com_ss_android_ugc_aweme_shortvideo_expand_ExpandModule$tryRefreshForVideoTitleExp$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public final void LJIILIIL(ExpandableLinearLayout expandableLinearLayout, boolean z) {
        if (z) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(expandableLinearLayout.getInitHeight(), this.h - this.i);
            valueAnimatorOfInt.setDuration(250L);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS203S0100000_18(expandableLinearLayout, 1));
            valueAnimatorOfInt.start();
            return;
        }
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(this.h - this.i, expandableLinearLayout.getInitHeight());
        valueAnimatorOfInt2.setDuration(250L);
        valueAnimatorOfInt2.addUpdateListener(new AUListenerS203S0100000_18(expandableLinearLayout, 2));
        valueAnimatorOfInt2.start();
    }

    public final void LJIIL(boolean z, boolean z2) {
        DmtTextView dmtTextView;
        View view;
        View view2;
        boolean z3;
        int iIntValue;
        View view3;
        if (z) {
            DmtTextView dmtTextView2 = this.j;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(0);
            }
            if (this.f.fromDraft() && (view3 = this.f12474m) != null) {
                view3.setVisibility(8);
            }
            if (this.L) {
                DmtTextView dmtTextView3 = this.j;
                if (dmtTextView3 != null && !z2 && ((this.a instanceof ImagesPublishActivity) || (this.b instanceof ImagesPublishFragment))) {
                    boolean z4 = true;
                    if (this.f.getImageAlbumData() != null && (!this.f.getImageAlbumData().getImageAlbumItems().isEmpty())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((this.a.getResources().getConfiguration().uiMode & 48) != 16) {
                        z4 = false;
                    }
                    if (z3) {
                        dmtTextView3.setAlpha(1.0f);
                        Integer numValueOf = Integer.valueOf(R.drawable.__res_0x7f080cbe);
                        if (numValueOf != null) {
                            iIntValue = numValueOf.intValue();
                        } else {
                            iIntValue = R.drawable.__res_0x7f080cbd;
                        }
                        dmtTextView3.setBackgroundResource(iIntValue);
                    } else {
                        if (!z4) {
                            dmtTextView3.setBackgroundResource(R.drawable.__res_0x7f080cbc);
                        }
                        dmtTextView3.setAlpha(0.34f);
                    }
                }
                DmtTextView dmtTextView4 = this.l;
                if (dmtTextView4 != null) {
                    dmtTextView4.setVisibility(0);
                }
                View view4 = this.k;
                if (view4 != null) {
                    view4.setVisibility(8);
                    return;
                }
                return;
            }
            return;
        }
        DmtTextView dmtTextView5 = this.j;
        if (dmtTextView5 != null) {
            dmtTextView5.setVisibility(8);
        }
        if (!this.f.isFromShareLink && (view2 = this.k) != null) {
            view2.setVisibility(0);
        }
        if (this.f.fromDraft() && (view = this.f12474m) != null) {
            view.setVisibility(0);
        }
        if (!this.L || (dmtTextView = this.l) == null) {
            return;
        }
        dmtTextView.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0144  */
    /* JADX WARN: Type inference failed for: r0v34, types: [X.0Tjq] */
    /* JADX WARN: Type inference failed for: r0v35, types: [X.0Tjp] */
    /* JADX WARN: Type inference failed for: r8v1, types: [T, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ExpandModule(androidx.fragment.app.FragmentActivity r27, androidx.fragment.app.Fragment r28, android.view.ViewGroup r29, com.ss.android.ugc.aweme.shortvideo.TitleModule r30, X.C769960U2d r31, final com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r32) {
        /*
            Method dump skipped, instructions count: 894
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.expand.ExpandModule.<init>(androidx.fragment.app.FragmentActivity, androidx.fragment.app.Fragment, android.view.ViewGroup, com.ss.android.ugc.aweme.shortvideo.TitleModule, X.0U2d, com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel):void");
    }
}
