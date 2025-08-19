package com.ss.android.ugc.aweme.im.incentive;

import X.C1025120cfr;
import X.C1328480kZ9;
import X.C1348700l5l;
import X.C1350640l8t;
import X.C1655810t56;
import X.C1749990vX0;
import X.C1855800yHf;
import X.C1855950yHu;
import X.C1866710yZG;
import X.C19ZV;
import X.C20612815eV;
import X.C21629519e6;
import X.C792950Uws;
import X.InterfaceC1669210tQi;
import X.InterpolatorC300840Bjz;
import Y.AObserverS249S0100000_19;
import Y.AObserverS263S0100000_33;
import Y.AObserverS272S0100000_44;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.im.incentive_chat.api.p026private.settings.IMShareIncentiveTaskSettings;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS216S1100000_40;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class IMIncentiveShareIconPresenter extends C1348700l5l {
    public boolean u;
    public C20612815eV v;
    public String w;

    public final void LJJJJL() {
        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: com.ss.android.ugc.aweme.im.incentive.IMIncentiveShareIconPresenter$tryShow$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String aid;
                String eventType;
                CharSequence text;
                Aweme aweme;
                RemoteImageView remoteImageViewLJJJIL;
                IMIncentiveShareIconPresenter iMIncentiveShareIconPresenter = this.a;
                String str = iMIncentiveShareIconPresenter.w;
                Aweme aweme2 = iMIncentiveShareIconPresenter.g.getAweme();
                String string = null;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                if (!Intrinsics.areEqual(str, aid)) {
                    return;
                }
                RemoteImageView remoteImageViewLJJJIL2 = this.a.LJJJIL();
                if (remoteImageViewLJJJIL2 != null && remoteImageViewLJJJIL2.getWidth() == 0 && (remoteImageViewLJJJIL = this.a.LJJJIL()) != null) {
                    final IMIncentiveShareIconPresenter iMIncentiveShareIconPresenter2 = this.a;
                    remoteImageViewLJJJIL.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0Vuy
                        @Override // android.view.View.OnLayoutChangeListener
                        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                            view.removeOnLayoutChangeListener(this);
                            iMIncentiveShareIconPresenter2.LJJJJL();
                        }
                    });
                }
                IMIncentiveShareIconPresenter iMIncentiveShareIconPresenter3 = this.a;
                iMIncentiveShareIconPresenter3.u = true;
                iMIncentiveShareIconPresenter3.w = null;
                Pair[] pairArr = new Pair[2];
                VideoItemParams videoItemParams = iMIncentiveShareIconPresenter3.g;
                if (videoItemParams != null) {
                    eventType = videoItemParams.getEventType();
                } else {
                    eventType = null;
                }
                pairArr[0] = TuplesKt.to("enter_from", eventType);
                pairArr[1] = TuplesKt.to("alienation_status", ProfileManager.VERSION);
                C1866710yZG.LJFF("show_incentive_share_button", MapsKt__MapsKt.mapOf(pairArr));
                VideoItemParams videoItemParams2 = this.a.g;
                if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null) {
                    aweme.appendMobParam("alienation_status", ProfileManager.VERSION);
                }
                DuxTextView duxTextViewLJJJJIZL = this.a.LJJJJIZL();
                if (duxTextViewLJJJJIZL != null && (text = duxTextViewLJJJJIZL.getText()) != null) {
                    string = text.toString();
                }
                IMIncentiveShareIconPresenter iMIncentiveShareIconPresenter4 = this.a;
                iMIncentiveShareIconPresenter4.v = new C20612815eV(iMIncentiveShareIconPresenter4.LJJJIL(), this.a.LJJJJI(), this.a.LJJJJIZL());
                IMIncentiveShareIconPresenter iMIncentiveShareIconPresenter5 = this.a;
                final C20612815eV c20612815eV = iMIncentiveShareIconPresenter5.v;
                if (c20612815eV != null) {
                    ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(iMIncentiveShareIconPresenter5, 386);
                    ALambdaS216S1100000_40 aLambdaS216S1100000_40 = new ALambdaS216S1100000_40(this.a, string, 4);
                    if (c20612815eV.LIZ != null && c20612815eV.LIZIZ != null && c20612815eV.LIZJ != null) {
                        c20612815eV.LIZ();
                        c20612815eV.LIZLLL = aLambdaS867S0100000_36;
                        c20612815eV.LJ = aLambdaS216S1100000_40;
                        AnimatorSet animatorSet = new AnimatorSet();
                        ArrayList arrayList = new ArrayList();
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(c20612815eV.LIZ, PropertyValuesHolder.ofKeyframe(View.SCALE_X, Keyframe.ofFloat(0.0f, 1.0f), Keyframe.ofFloat(0.32f, 1.05f), Keyframe.ofFloat(1.0f, 0.0f)), PropertyValuesHolder.ofKeyframe(View.SCALE_Y, Keyframe.ofFloat(0.0f, 1.0f), Keyframe.ofFloat(0.32f, 1.05f), Keyframe.ofFloat(1.0f, 0.0f)));
                        objectAnimatorOfPropertyValuesHolder.setDuration(250L);
                        objectAnimatorOfPropertyValuesHolder.setInterpolator((InterpolatorC300840Bjz) c20612815eV.LJFF.getValue());
                        animatorSet2.play(objectAnimatorOfPropertyValuesHolder);
                        arrayList.add(animatorSet2);
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat.setDuration(3250L);
                        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.15eW
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                            }
                        });
                        Intrinsics.checkNotNull(valueAnimatorOfFloat);
                        arrayList.add(valueAnimatorOfFloat);
                        AnimatorSet animatorSet3 = new AnimatorSet();
                        ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(c20612815eV.LIZ, PropertyValuesHolder.ofKeyframe(View.SCALE_X, Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(0.5995204f, 1.03f), Keyframe.ofFloat(1.0f, 1.0f)), PropertyValuesHolder.ofKeyframe(View.SCALE_Y, Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(0.5995204f, 1.03f), Keyframe.ofFloat(1.0f, 1.0f)));
                        objectAnimatorOfPropertyValuesHolder2.setDuration(417L);
                        objectAnimatorOfPropertyValuesHolder2.setInterpolator((InterpolatorC300840Bjz) c20612815eV.LJFF.getValue());
                        animatorSet3.play(objectAnimatorOfPropertyValuesHolder2);
                        arrayList.add(animatorSet3);
                        animatorSet.playSequentially(arrayList);
                        c20612815eV.LJIIJ = animatorSet;
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        ArrayList arrayList2 = new ArrayList();
                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat2.setDuration(250L);
                        Intrinsics.checkNotNull(valueAnimatorOfFloat2);
                        arrayList2.add(valueAnimatorOfFloat2);
                        AnimatorSet animatorSet5 = new AnimatorSet();
                        ObjectAnimator objectAnimatorOfPropertyValuesHolder3 = ObjectAnimator.ofPropertyValuesHolder(c20612815eV.LIZIZ, PropertyValuesHolder.ofKeyframe(View.SCALE_X, Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(0.47318614f, 1.05f), Keyframe.ofFloat(1.0f, 1.0f)), PropertyValuesHolder.ofKeyframe(View.SCALE_Y, Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(0.47318614f, 1.05f), Keyframe.ofFloat(1.0f, 1.0f)));
                        objectAnimatorOfPropertyValuesHolder3.setDuration(317L);
                        objectAnimatorOfPropertyValuesHolder3.setInterpolator((InterpolatorC300840Bjz) c20612815eV.LJI.getValue());
                        animatorSet5.play(objectAnimatorOfPropertyValuesHolder3);
                        TimonTransmit.android_animation_Animator_addListener(animatorSet5, new Animator.AnimatorListener() { // from class: X.0lIr
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                                View view = c20612815eV.LIZIZ;
                                if (view != null) {
                                    view.setVisibility(0);
                                }
                            }
                        });
                        arrayList2.add(animatorSet5);
                        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat3.setDuration(100L);
                        Intrinsics.checkNotNull(valueAnimatorOfFloat3);
                        arrayList2.add(valueAnimatorOfFloat3);
                        AnimatorSet animatorSet6 = new AnimatorSet();
                        Property property = View.SCALE_X;
                        Float fValueOf = Float.valueOf(0.0f);
                        ObjectAnimator objectAnimatorOfPropertyValuesHolder4 = ObjectAnimator.ofPropertyValuesHolder(c20612815eV.LIZIZ, PropertyValuesHolder.ofKeyframe(property, Keyframe.ofFloat(0.0f, 1.0f), Keyframe.ofFloat(0.18708083f, 1.07f), Keyframe.ofFloat(0.37416166f, 1.0f), Keyframe.ofFloat(0.550653f, 1.0f), Keyframe.ofFloat(0.73773384f, 1.07f), Keyframe.ofFloat(0.92481464f, 1.0f), Keyframe.ofFloat(1.0f, 1.0f)), PropertyValuesHolder.ofKeyframe(View.SCALE_Y, Keyframe.ofFloat(0.0f, 1.0f), Keyframe.ofFloat(0.18708083f, 1.07f), Keyframe.ofFloat(0.37416166f, 1.0f), Keyframe.ofFloat(0.550653f, 1.0f), Keyframe.ofFloat(0.73773384f, 1.07f), Keyframe.ofFloat(0.92481464f, 1.0f), Keyframe.ofFloat(1.0f, 1.0f)));
                        objectAnimatorOfPropertyValuesHolder4.setDuration(2833L);
                        objectAnimatorOfPropertyValuesHolder4.setInterpolator((InterpolatorC300840Bjz) c20612815eV.LJII.getValue());
                        ArrayList arrayList3 = new ArrayList();
                        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{fValueOf, Float.valueOf(0.13f), Float.valueOf(0.26f), Float.valueOf(0.39f), Float.valueOf(0.52f), Float.valueOf(0.65f), Float.valueOf(0.78f), Float.valueOf(0.91f), Float.valueOf(1.41f), Float.valueOf(1.54f), Float.valueOf(1.67f), Float.valueOf(1.8f), Float.valueOf(1.93f), Float.valueOf(2.06f), Float.valueOf(2.19f), Float.valueOf(2.32f), Float.valueOf(2.45f), Float.valueOf(2.58f), Float.valueOf(2.833f)});
                        List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{fValueOf, Float.valueOf(5.0f), Float.valueOf(-10.0f), Float.valueOf(10.0f), Float.valueOf(-10.0f), Float.valueOf(10.0f), Float.valueOf(-10.0f), Float.valueOf(5.0f), fValueOf, fValueOf, Float.valueOf(5.0f), Float.valueOf(-10.0f), Float.valueOf(10.0f), Float.valueOf(-10.0f), Float.valueOf(10.0f), Float.valueOf(-10.0f), Float.valueOf(5.0f), fValueOf, fValueOf});
                        int i = 0;
                        for (Object obj : listListOf) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            Keyframe keyframeOfFloat = Keyframe.ofFloat(((Number) obj).floatValue() / 2.833f, ((Number) listListOf2.get(i)).floatValue());
                            Intrinsics.checkNotNullExpressionValue(keyframeOfFloat, "ofFloat(...)");
                            arrayList3.add(keyframeOfFloat);
                            i = i2;
                        }
                        Property property2 = View.ROTATION;
                        Keyframe[] keyframeArr = (Keyframe[]) arrayList3.toArray(new Keyframe[0]);
                        ObjectAnimator objectAnimatorOfPropertyValuesHolder5 = ObjectAnimator.ofPropertyValuesHolder(c20612815eV.LIZIZ, PropertyValuesHolder.ofKeyframe(property2, (Keyframe[]) Arrays.copyOf(keyframeArr, keyframeArr.length)));
                        objectAnimatorOfPropertyValuesHolder5.setDuration(2833L);
                        objectAnimatorOfPropertyValuesHolder5.setInterpolator((InterpolatorC300840Bjz) c20612815eV.LJIIIIZZ.getValue());
                        animatorSet6.playTogether(objectAnimatorOfPropertyValuesHolder4, objectAnimatorOfPropertyValuesHolder5);
                        arrayList2.add(animatorSet6);
                        AnimatorSet animatorSet7 = new AnimatorSet();
                        ObjectAnimator objectAnimatorOfPropertyValuesHolder6 = ObjectAnimator.ofPropertyValuesHolder(c20612815eV.LIZIZ, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, 0.0f, 24.25f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, 0.0f, -24.5f));
                        objectAnimatorOfPropertyValuesHolder6.setDuration(250L);
                        objectAnimatorOfPropertyValuesHolder6.setInterpolator((InterpolatorC300840Bjz) c20612815eV.LJFF.getValue());
                        ObjectAnimator objectAnimatorOfPropertyValuesHolder7 = ObjectAnimator.ofPropertyValuesHolder(c20612815eV.LIZIZ, PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, 1.0f, 0.5f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, 1.0f, 0.5f));
                        objectAnimatorOfPropertyValuesHolder7.setDuration(250L);
                        objectAnimatorOfPropertyValuesHolder7.setInterpolator((InterpolatorC300840Bjz) c20612815eV.LJFF.getValue());
                        animatorSet7.playTogether(objectAnimatorOfPropertyValuesHolder6, objectAnimatorOfPropertyValuesHolder7);
                        arrayList2.add(animatorSet7);
                        animatorSet4.playSequentially(arrayList2);
                        c20612815eV.LJIIJJI = animatorSet4;
                        AnimatorSet animatorSet8 = new AnimatorSet();
                        ArrayList arrayList4 = new ArrayList();
                        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat4.setDuration(100L);
                        Intrinsics.checkNotNull(valueAnimatorOfFloat4);
                        arrayList4.add(valueAnimatorOfFloat4);
                        ValueAnimator valueAnimatorLIZJ = c20612815eV.LIZJ();
                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorLIZJ, new Animator.AnimatorListener() { // from class: X.0lIs
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                                c20612815eV.LIZLLL.invoke();
                            }
                        });
                        arrayList4.add(valueAnimatorLIZJ);
                        arrayList4.add(c20612815eV.LIZIZ());
                        ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat5.setDuration(3100L);
                        Intrinsics.checkNotNull(valueAnimatorOfFloat5);
                        arrayList4.add(valueAnimatorOfFloat5);
                        ValueAnimator valueAnimatorLIZJ2 = c20612815eV.LIZJ();
                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorLIZJ2, new Animator.AnimatorListener() { // from class: X.0lIt
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                                c20612815eV.LJ.invoke();
                            }
                        });
                        arrayList4.add(valueAnimatorLIZJ2);
                        arrayList4.add(c20612815eV.LIZIZ());
                        animatorSet8.playSequentially(arrayList4);
                        c20612815eV.LJIIL = animatorSet8;
                        AnimatorSet animatorSet9 = new AnimatorSet();
                        animatorSet9.playTogether(c20612815eV.LJIIJ, c20612815eV.LJIIJJI, c20612815eV.LJIIL);
                        animatorSet9.start();
                        c20612815eV.LJIIIZ = animatorSet9;
                    }
                }
            }
        });
    }

    public final RemoteImageView LJJJIL() {
        C1350640l8t c1350640l8tLLJI;
        C19ZV c19zvLJJJJ = LJJJJ(this.g);
        if (c19zvLJJJJ != null && (c1350640l8tLLJI = c19zvLJJJJ.LLJI()) != null) {
            return c1350640l8tLLJI.image();
        }
        return null;
    }

    public final DuxTextView LJJJJIZL() {
        C1350640l8t c1350640l8tLLJI;
        C19ZV c19zvLJJJJ = LJJJJ(this.g);
        if (c19zvLJJJJ != null && (c1350640l8tLLJI = c19zvLJJJJ.LLJI()) != null) {
            return c1350640l8tLLJI.countText();
        }
        return null;
    }

    public final RemoteImageView LJJJJI() {
        View viewShareIncentiveView;
        C1350640l8t c1350640l8tLLJI;
        C19ZV c19zvLJJJJ = LJJJJ(this.g);
        if (c19zvLJJJJ != null && (c1350640l8tLLJI = c19zvLJJJJ.LLJI()) != null) {
            viewShareIncentiveView = c1350640l8tLLJI.shareIncentiveView();
        } else {
            viewShareIncentiveView = null;
        }
        if (viewShareIncentiveView instanceof ViewStub) {
            View viewInflate = ((ViewStub) viewShareIncentiveView).inflate();
            if (!(viewInflate instanceof RemoteImageView)) {
                return null;
            }
            return (RemoteImageView) viewInflate;
        }
        if (!(viewShareIncentiveView instanceof RemoteImageView)) {
            return null;
        }
        return (RemoteImageView) viewShareIncentiveView;
    }

    public final C19ZV LJJJJ(VideoItemParams videoItemParams) {
        C1025120cfr c1025120cfr;
        InterfaceC1669210tQi interfaceC1669210tQiLIZ;
        if (videoItemParams == null || (c1025120cfr = videoItemParams.feedItemFragment) == null || (interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(c1025120cfr)) == null) {
            return null;
        }
        return (C19ZV) interfaceC1669210tQiLIZ.getAbility(C19ZV.class);
    }

    @Override // X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        if (fragment == null) {
            return;
        }
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        C792950Uws.LIZIZ(feedItemFragmentVM.b, fragment, this.f, new AObserverS272S0100000_44(this, 29));
        feedItemFragmentVM.A4.observe(fragment, new AObserverS249S0100000_19(this, 27));
        feedItemFragmentVM.O4.observe(fragment, new AObserverS249S0100000_19(this, 28));
        feedItemFragmentVM.P3.observe(fragment, new AObserverS249S0100000_19(this, 29));
        feedItemFragmentVM.v2.observe(fragment, new AObserverS249S0100000_19(this, 30));
        ((C1655810t56) getQContext().vmOfFragment(C1655810t56.class, fragment)).b.observe(fragment, new AObserverS263S0100000_33(this, 128));
    }

    /* loaded from: classes13.dex */
    public static final class PitayaCallback implements PTYTaskResultCallback {
        public final Aweme aweme;
        public final WeakReference<IMIncentiveShareIconPresenter> presenterWeakRef;

        public PitayaCallback(Aweme aweme, IMIncentiveShareIconPresenter presenter) {
            Intrinsics.checkNotNullParameter(presenter, "presenter");
            this.aweme = aweme;
            this.presenterWeakRef = new WeakReference<>(presenter);
        }

        @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
        public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
            String aid;
            String eventType;
            String string;
            String aid2;
            JSONObject params;
            JSONObject params2;
            IMIncentiveShareIconPresenter iMIncentiveShareIconPresenter = this.presenterWeakRef.get();
            if (iMIncentiveShareIconPresenter != null) {
                Aweme aweme = this.aweme;
                String aid3 = null;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                VideoItemParams videoItemParams = iMIncentiveShareIconPresenter.g;
                if (videoItemParams != null) {
                    eventType = videoItemParams.getEventType();
                } else {
                    eventType = null;
                }
                if (iMIncentiveShareIconPresenter.LJIL(aid, eventType)) {
                    if (pTYTaskData == null || (params2 = pTYTaskData.getParams()) == null || (string = JSONObjectProtectorUtils.getString(params2, "is_show")) == null) {
                        string = "";
                    }
                    IMModuleTag iMModuleTag = IMModuleTag.INCENTIVE_SHARE_TASK;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onPitayaResult: ");
                    if (aweme != null) {
                        aid2 = aweme.getAid();
                    } else {
                        aid2 = null;
                    }
                    sb.append(aid2);
                    sb.append(',');
                    sb.append(z);
                    sb.append(" => ");
                    if (pTYTaskData != null) {
                        params = pTYTaskData.getParams();
                    } else {
                        params = null;
                    }
                    sb.append(params);
                    C1749990vX0.LIZ(iMModuleTag, StringBuilderCache.release(sb), null, null, 12);
                    if (z && Intrinsics.areEqual(string, ProfileManager.VERSION)) {
                        if (aweme != null) {
                            aid3 = aweme.getAid();
                        }
                        iMIncentiveShareIconPresenter.w = aid3;
                    }
                }
            }
        }
    }

    public final boolean LJIL(String str, String str2) {
        String aid;
        Aweme aweme;
        String aid2;
        Aweme aweme2;
        Aweme aweme3;
        VideoItemParams videoItemParams = this.g;
        if (videoItemParams != null && (aweme3 = videoItemParams.getAweme()) != null) {
            aid = aweme3.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(str, aid)) {
            IMModuleTag iMModuleTag = IMModuleTag.INCENTIVE_SHARE_TASK;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aid: ");
            sb.append(str);
            sb.append(", cur: ");
            VideoItemParams videoItemParams2 = this.g;
            if (videoItemParams2 != null && (aweme2 = videoItemParams2.getAweme()) != null) {
                aid2 = aweme2.getAid();
            } else {
                aid2 = null;
            }
            sb.append(aid2);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return false;
        }
        if (this.u) {
            IMLog2.LJIIJ(IMModuleTag.INCENTIVE_SHARE_TASK, "showed", null);
            return false;
        }
        C1855800yHf c1855800yHf = C1855800yHf.LIZIZ;
        VideoItemParams videoItemParams3 = this.g;
        if (videoItemParams3 != null) {
            aweme = videoItemParams3.getAweme();
        } else {
            aweme = null;
        }
        if (c1855800yHf.LIZIZ(aweme, str2) == null) {
            IMLog2.LJIIJ(IMModuleTag.INCENTIVE_SHARE_TASK, "not allowed task", null);
            return false;
        }
        return true;
    }

    public final void LJJJJJL(Aweme aweme, float f) {
        Video video;
        Music music;
        int duration = 0;
        if (C21629519e6.LJJJJI(aweme)) {
            if (aweme != null && (music = aweme.getMusic()) != null) {
                duration = music.getDuration();
            }
            duration *= 1000;
        } else if (aweme != null && (video = aweme.getVideo()) != null) {
            duration = video.getDuration();
        }
        if (TimeUnit.MILLISECONDS.toSeconds((long) ((duration * f) / 100.0f)) >= ((C1855950yHu) IMShareIncentiveTaskSettings.LIZIZ.getValue()).LIZLLL()) {
            LJJJJL();
        }
    }
}
