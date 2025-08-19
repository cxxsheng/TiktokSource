package com.ss.android.ugc.aweme.tools.infini.voiceclone;

import X.C04G0;
import X.C1740710vI2;
import X.C2237931Cbk;
import X.C2237941Cbl;
import X.C2268221DjV;
import X.C620802Nn;
import X.InterfaceC428000Gjb;
import Y.ACListenerS40S0100000_2;
import Y.ATListenerS652S0100000_48;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Chronometer;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.als.ui.UIScene;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.tools.infini.voiceclone.InfiniVoiceCloneScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes44.dex */
public final class InfiniVoiceCloneScene extends UIScene<C2237941Cbl, C2237931Cbk> {
    public boolean A;
    public ViewGroup B;
    public TextView C;
    public DmtTextView D;
    public long E;
    public boolean F;
    public VoiceCloneRecordBtnView a;
    public ImageView b;
    public FrameLayout c;
    public View d;
    public DmtTextView e;
    public Chronometer f;
    public View g;
    public LottieAnimationView h;
    public ImageView i;
    public ImageView j;
    public View k;
    public DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public DmtTextView f13603m;
    public View n;
    public InterfaceC428000Gjb o;
    public Animation p;
    public Animation q;
    public ValueAnimator r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public View f13604t;
    public DmtTextView u;
    public ImageView v;
    public PreviewAudioWaveView w;
    public ImageView x;
    public View y;
    public View z;

    public final boolean LLJJIJIL() {
        if (UIUtils.px2dip(C1740710vI2.LIZJ(), ScreenUtils.getScreenWidth(requireSceneContext())) - 335 < 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        super.onPause();
        if (getUiStates().getState().LIZ) {
            getUiActions().LJIIJ.invoke(Boolean.TRUE);
        }
    }

    public final void LLJJIJIIJIL() {
        this.F = false;
        getUiActions().LJIILL.invoke(Boolean.valueOf(this.F));
        C620802Nn.LIZ(new ALambdaS879S0100000_48(this, 603));
        View view = this.n;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.d;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.d;
        if (view3 != null) {
            view3.setClickable(false);
        }
    }

    public final void LLJJJ(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof TextView) {
                ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).setTextSize(UIUtils.px2dip(getActivity(), (int) r2.getTextSize()) * 0.6688964f);
            } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewGroup) {
                LLJJJ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            }
        }
    }

    public final void LLJJJIL(boolean z) {
        String str;
        if (LLJJIJIL()) {
            return;
        }
        LottieAnimationView lottieAnimationView = this.h;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
        }
        if (!z) {
            str = "voice_clone_no_voice_wave.json";
        } else {
            str = "voice_clone_with_voice_wave.json";
        }
        LottieAnimationView lottieAnimationView2 = this.h;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setAnimation(str);
        }
        LottieAnimationView lottieAnimationView3 = this.h;
        if (lottieAnimationView3 != null) {
            lottieAnimationView3.setSpeed(3.0f);
        }
        LottieAnimationView lottieAnimationView4 = this.h;
        if (lottieAnimationView4 != null) {
            lottieAnimationView4.loop(false);
        }
        LottieAnimationView lottieAnimationView5 = this.h;
        if (lottieAnimationView5 != null) {
            lottieAnimationView5.playAnimation();
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        boolean z;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0352, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.p = AnimationUtils.loadAnimation(getActivity(), R.anim.__res_0x7f010457);
        this.q = AnimationUtils.loadAnimation(getActivity(), R.anim.__res_0x7f010458);
        this.a = (VoiceCloneRecordBtnView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4zk_res_0x7f0ac8af);
        this.e = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4zn_res_0x7f0ac8b2);
        this.c = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4zl_res_0x7f0ac8b0);
        this.z = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.hzv);
        this.f = (Chronometer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4zf_res_0x7f0ac8aa);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4zg_res_0x7f0ac8ab);
        this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ht8);
        this.j = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.a9j);
        this.f13603m = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.a9k);
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4zi_res_0x7f0ac8ad);
        this.l = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.a9f);
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.a9i);
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4yl_res_0x7f0ac888);
        this.f13604t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.an__res_0x7f0a08d2);
        this.u = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4zp_res_0x7f0ac8b4);
        this.v = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4zo_res_0x7f0ac8b3);
        this.D = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.hzx);
        DmtTextView dmtTextView = this.l;
        if (dmtTextView != null) {
            dmtTextView.setText(getUiActions().LJIIL.invoke());
        }
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.vgj);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4zh_res_0x7f0ac8ac);
        this.w = (PreviewAudioWaveView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4zj_res_0x7f0ac8ae);
        this.x = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.a9g);
        this.y = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.a9h);
        this.h = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4zm_res_0x7f0ac8b1);
        this.B = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4ze_res_0x7f0ac8a9);
        this.C = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ht__res_0x7f0a366e);
        ImageView imageView = this.i;
        if (imageView != null) {
            DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), R.color.__res_0x7f060291));
        }
        ImageView imageView2 = this.j;
        if (imageView2 != null) {
            DrawableCompat.setTint(imageView2.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView2.getContext(), R.color.__res_0x7f060097));
        }
        float fFontScale = C2268221DjV.LIZ().LJJLIIIJLJLI().fontScale();
        if (fFontScale == 1.15f) {
            z = true;
        } else {
            z = false;
        }
        ViewGroup.LayoutParams layoutParams3 = null;
        if (z) {
            VoiceCloneRecordBtnView voiceCloneRecordBtnView = this.a;
            if (voiceCloneRecordBtnView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(voiceCloneRecordBtnView, new LinearLayout.LayoutParams((int) C04G0.LIZ(88.0f), (int) C04G0.LIZ(88.0f)));
            }
            FrameLayout frameLayout = this.c;
            if (frameLayout != null) {
                layoutParams2 = frameLayout.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            ((LinearLayout.LayoutParams) layoutParams2).bottomMargin = (int) C04G0.LIZ(13.0f);
            VoiceCloneRecordBtnView voiceCloneRecordBtnView2 = this.a;
            if (voiceCloneRecordBtnView2 != null) {
                layoutParams3 = voiceCloneRecordBtnView2.getLayoutParams();
            }
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            ((LinearLayout.LayoutParams) layoutParams3).bottomMargin = (int) C04G0.LIZ(8.0f);
            ImageView imageView3 = this.b;
            if (imageView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView3, new LinearLayout.LayoutParams((int) C04G0.LIZ(18.0f), (int) C04G0.LIZ(18.0f)));
            }
            ImageView imageView4 = this.i;
            if (imageView4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView4, new LinearLayout.LayoutParams((int) C04G0.LIZ(16.0f), (int) C04G0.LIZ(16.0f)));
            }
        } else if (fFontScale == 1.3f) {
            if (LLJJIJIL()) {
                LottieAnimationView lottieAnimationView = this.h;
                if (lottieAnimationView != null) {
                    lottieAnimationView.setVisibility(8);
                }
                if (this.C != null) {
                    if (Integer.valueOf(UIUtils.px2dip(getActivity(), (int) r1.getTextSize())) != null) {
                        LLJJJ(viewGroup);
                    }
                }
            }
            VoiceCloneRecordBtnView voiceCloneRecordBtnView3 = this.a;
            if (voiceCloneRecordBtnView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(voiceCloneRecordBtnView3, new LinearLayout.LayoutParams((int) C04G0.LIZ(88.0f), (int) C04G0.LIZ(88.0f)));
            }
            ImageView imageView5 = this.b;
            if (imageView5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView5, new LinearLayout.LayoutParams((int) C04G0.LIZ(20.0f), (int) C04G0.LIZ(20.0f)));
            }
            ImageView imageView6 = this.i;
            if (imageView6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView6, new LinearLayout.LayoutParams((int) C04G0.LIZ(18.0f), (int) C04G0.LIZ(18.0f)));
            }
            FrameLayout frameLayout2 = this.c;
            if (frameLayout2 != null) {
                layoutParams = frameLayout2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            ((LinearLayout.LayoutParams) layoutParams).bottomMargin = (int) C04G0.LIZ(13.0f);
            VoiceCloneRecordBtnView voiceCloneRecordBtnView4 = this.a;
            if (voiceCloneRecordBtnView4 != null) {
                layoutParams3 = voiceCloneRecordBtnView4.getLayoutParams();
            }
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            ((LinearLayout.LayoutParams) layoutParams3).bottomMargin = (int) C04G0.LIZ(8.0f);
        }
        LottieAnimationView lottieAnimationView2 = this.h;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.1Cev
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    List<Float> listInvoke = this.a.getUiActions().LJIILJJIL.invoke();
                    if (listInvoke != null && C1748690vUu.LIZIZ(listInvoke)) {
                        InfiniVoiceCloneScene infiniVoiceCloneScene = this.a;
                        if (CollectionsKt___CollectionsKt.averageOfFloat(listInvoke) > 0.5199999809265137d) {
                            infiniVoiceCloneScene.LLJJJIL(true);
                        } else {
                            infiniVoiceCloneScene.LLJJJIL(false);
                        }
                    }
                }
            });
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.voiceclone.InfiniVoiceCloneScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C2237941Cbl) obj).LIZ);
            }
        }, null, new ALambdaS932S0100000_48(this, 488), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.voiceclone.InfiniVoiceCloneScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C2237941Cbl) obj).LIZIZ);
            }
        }, null, new ALambdaS932S0100000_48(this, 489), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.voiceclone.InfiniVoiceCloneScene$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C2237941Cbl) obj).LIZJ);
            }
        }, null, new ALambdaS932S0100000_48(this, 490), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.voiceclone.InfiniVoiceCloneScene$initObserver$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C2237941Cbl) obj).LJ);
            }
        }, null, new ALambdaS932S0100000_48(this, 491), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.voiceclone.InfiniVoiceCloneScene$initObserver$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Float.valueOf(((C2237941Cbl) obj).LJFF);
            }
        }, null, new ALambdaS932S0100000_48(this, 486), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.voiceclone.InfiniVoiceCloneScene$initObserver$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C2237941Cbl) obj).LIZLLL;
            }
        }, null, new ALambdaS932S0100000_48(this, 487), 2, null);
        View view = this.k;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 4324));
        }
        DmtTextView dmtTextView2 = this.f13603m;
        if (dmtTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, new ACListenerS40S0100000_2(this, 4325));
        }
        View view2 = this.s;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 4326));
        }
        View view3 = this.f13604t;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS40S0100000_2(this, 4327));
        }
        VoiceCloneRecordBtnView voiceCloneRecordBtnView5 = this.a;
        if (voiceCloneRecordBtnView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(voiceCloneRecordBtnView5, new ACListenerS40S0100000_2(this, 4328));
        }
        View view4 = this.y;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS40S0100000_2(this, 4329));
        }
        VoiceCloneRecordBtnView voiceCloneRecordBtnView6 = this.a;
        if (voiceCloneRecordBtnView6 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(voiceCloneRecordBtnView6, new ATListenerS652S0100000_48(this, 10));
        }
        return viewGroup;
    }
}
