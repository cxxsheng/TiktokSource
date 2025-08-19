package com.ss.android.ugc.aweme.ecommerce.im.record.ui.recordprogress;

import X.AbstractViewOnClickListenerC693200R0x;
import X.C04AB;
import X.C0R00;
import X.C0R1I;
import X.C0R5P;
import X.C689040Qtf;
import X.C692300Qyv;
import Y.AObjectS286S0100000_16;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ecommerce.im.record.ui.recordprogress.ECommerceIMRecordControlScene;
import com.ss.android.ugc.aweme.property.RecordCameraFlowRefactor;
import com.ss.android.ugc.aweme.shortvideo.RecordLayoutPresenter;
import com.ss.android.ugc.aweme.shortvideo.RecordListenerImpl;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoSegments;
import com.ss.android.ugc.aweme.shortvideo.widget.ProgressSegmentView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ECommerceIMRecordControlScene extends StoryBaseRecordControlProgressScene {
    public StyleTextView Q;
    public StyleTextView R;
    public ImageView S;
    public View T;
    public ViewGroup U;
    public ViewGroup V;
    public View W;

    /* renamed from: X, reason: collision with root package name */
    public ObjectAnimator f9660X;

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene
    public final int LLJJL() {
        return R.id.e7m;
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene
    public final int LLJLIL() {
        return R.id.e7n;
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene
    public final int LLLII() {
        return R.id.dma;
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene
    public final int LLLIILIL() {
        return R.id.y4o;
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene
    public final int LLLIIL() {
        if (RecordCameraFlowRefactor.LIZIZ()) {
            return R.id.ajv;
        }
        return R.id.r8w;
    }

    public final void LLLJL() {
        StyleTextView styleTextView = this.R;
        if (styleTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvProgress");
            styleTextView = null;
        }
        styleTextView.setVisibility(8);
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene, com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        if (getShortVideoContext().LJJIJIIJIL()) {
            LLLJL();
        }
    }

    public final int LLLJIL() {
        int i;
        Pair<Boolean, Boolean> value;
        Pair<Boolean, Boolean> value2;
        int i2 = this.w;
        C689040Qtf<Pair<Boolean, Boolean>> c689040Qtf = this.j;
        if (c689040Qtf != null && (value2 = c689040Qtf.getValue()) != null && value2.getFirst().booleanValue()) {
            i = this.v;
        } else {
            C689040Qtf<Pair<Boolean, Boolean>> c689040Qtf2 = this.j;
            if (c689040Qtf2 != null && (value = c689040Qtf2.getValue()) != null && value.getSecond().booleanValue()) {
                i = this.x;
            } else {
                i = 0;
            }
        }
        return i2 + i;
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene
    public final void i3() {
        super.i3();
        if (!Ie().LJII()) {
            return;
        }
        LLLIIIIL().uO(true, false);
        LLLIIIIL().f91(new C0R5P("quick_shoot_take_photo"));
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene
    public final void LLLILZJ() {
        super.LLLILZJ();
        LLLIIIIL().XG().observe(this, new AObjectS286S0100000_16(this, 38));
        LLLIIIIL().m31().observe(this, new AObjectS286S0100000_16(this, 39));
        LLLIIIIL().yj1().observe(this, new AObjectS286S0100000_16(this, 40));
        C689040Qtf<Pair<Boolean, Boolean>> c689040Qtf = this.j;
        if (c689040Qtf != null) {
            c689040Qtf.observe(this, new AObjectS286S0100000_16(this, 41));
        }
    }

    public final void LLLIZZ() {
        FrameLayout.LayoutParams layoutParams;
        ProgressSegmentView progressSegmentViewLLLFF = LLLFF();
        ViewGroup.LayoutParams layoutParams2 = null;
        if (progressSegmentViewLLLFF != null) {
            layoutParams2 = progressSegmentViewLLLFF.getLayoutParams();
        }
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            int iLLLJIL = LLLJIL();
            int iLIZ = (int) C04AB.LIZ(getApplicationContext(), 100.0f);
            if (iLLLJIL != layoutParams.bottomMargin || layoutParams.leftMargin != 0 || layoutParams.width != iLIZ || layoutParams.height != iLIZ) {
                layoutParams.bottomMargin = iLLLJIL;
                layoutParams.leftMargin = 0;
                layoutParams.width = iLIZ;
                layoutParams.height = iLIZ;
                ProgressSegmentView progressSegmentViewLLLFF2 = LLLFF();
                if (progressSegmentViewLLLFF2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(progressSegmentViewLLLFF2, layoutParams);
                }
            }
        }
    }

    public final void LLLL() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        StyleTextView styleTextView = this.R;
        if (styleTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvProgress");
            styleTextView = null;
        }
        styleTextView.setVisibility(0);
        StyleTextView styleTextView2 = this.R;
        if (styleTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvProgress");
            styleTextView2 = null;
        }
        ViewGroup.LayoutParams layoutParams = styleTextView2.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.bottomMargin = LLJJIJIL(null) + ((int) C04AB.LIZ(getActivity(), 100.0f)) + ((int) C04AB.LIZ(getActivity(), 16.0f));
        }
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene
    public final void Bh(boolean z) {
        ImageView imageViewLLL = LLL();
        if (imageViewLLL != null) {
            imageViewLLL.setSelected(z);
        }
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene
    public final void LLLILZLLLI(int i) {
        View viewLLJLLIL = LLJLLIL();
        if (viewLLJLLIL != null) {
            viewLLJLLIL.setVisibility(i);
        }
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene
    public final void j6(int i) {
        ImageView imageViewLLL = LLL();
        if (imageViewLLL != null) {
            imageViewLLL.setVisibility(i);
        }
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        ShortVideoSegments shortVideoSegmentsLJI;
        super.onActivityCreated(bundle);
        View viewRequireViewById = requireViewById(R.id.yul);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewRequireViewById;
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.U = viewGroup;
        View viewRequireViewById2 = requireViewById(R.id.yt5);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        ViewGroup viewGroup2 = (ViewGroup) viewRequireViewById2;
        Intrinsics.checkNotNullParameter(viewGroup2, "<set-?>");
        this.V = viewGroup2;
        View viewRequireViewById3 = requireViewById(R.id.ytx);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        ImageView imageView = (ImageView) viewRequireViewById3;
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.S = imageView;
        View viewRequireViewById4 = requireViewById(R.id.yuk);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        this.T = viewRequireViewById4;
        View viewRequireViewById5 = requireViewById(R.id.ytv);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById5, "requireViewById(...)");
        this.W = viewRequireViewById5;
        View viewRequireViewById6 = requireViewById(R.id._22v_res_0x7f0abc97);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById6, "requireViewById(...)");
        this.Q = (StyleTextView) viewRequireViewById6;
        View viewRequireViewById7 = requireViewById(R.id.xwy);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById7, "requireViewById(...)");
        this.R = (StyleTextView) viewRequireViewById7;
        Intrinsics.checkNotNullExpressionValue(requireViewById(R.id._21c_res_0x7f0abc5c), "requireViewById(...)");
        View[] viewArr = new View[3];
        viewArr[0] = LLJLLIL();
        View view = this.u;
        ImageView imageView2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flowDeleteLast");
            view = null;
        }
        viewArr[1] = view;
        View view2 = this.W;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("splitDeleteLast");
            view2 = null;
        }
        viewArr[2] = view2;
        AbstractViewOnClickListenerC693200R0x abstractViewOnClickListenerC693200R0x = new AbstractViewOnClickListenerC693200R0x() { // from class: X.0R05
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.d.LLJJIJIIJIL(v);
            }
        };
        int i = 0;
        do {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewArr[i], abstractViewOnClickListenerC693200R0x);
            i++;
        } while (i < 3);
        View[] viewArr2 = new View[4];
        viewArr2[0] = LLL();
        viewArr2[1] = LLJLLL();
        ImageView imageView3 = this.S;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("splitGoNextButton");
            imageView3 = null;
        }
        viewArr2[2] = imageView3;
        View view3 = this.T;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("splitGoNextText");
            view3 = null;
        }
        viewArr2[3] = view3;
        AbstractViewOnClickListenerC693200R0x abstractViewOnClickListenerC693200R0x2 = new AbstractViewOnClickListenerC693200R0x() { // from class: X.0R06
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.d.LLLILZ();
            }
        };
        int i2 = 0;
        do {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewArr2[i2], abstractViewOnClickListenerC693200R0x2);
            i2++;
        } while (i2 < 4);
        ViewGroup viewGroupLLJZIJLIL = LLJZIJLIL();
        if (viewGroupLLJZIJLIL != null) {
            viewGroupLLJZIJLIL.setVisibility(8);
        }
        ViewGroup viewGroup3 = this.U;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("splitViewContainer");
            viewGroup3 = null;
        }
        viewGroup3.setVisibility(8);
        if (getShortVideoContext().x2 != 15 && (((shortVideoSegmentsLJI = getShortVideoContext().LJI()) != null && !shortVideoSegmentsLJI.isEmpty()) || getShortVideoContext().LJII() != 0 || getShortVideoContext().b.k)) {
            LLLL();
            LLLFF().setVisibility(0);
            Ie().LJ();
        }
        C0R00 c0r00Ie = Ie();
        c0r00Ie.setOnRecordingListener(new ALambdaS847S0100000_16(this, 269));
        c0r00Ie.setOnRadiusChangeListener(new ALambdaS489S0200000_16(this, c0r00Ie, 59));
        c0r00Ie.setOnStartIdleListener(new ALambdaS847S0100000_16(this, 270));
        c0r00Ie.setOnIdleListener(new ALambdaS847S0100000_16(this, 271));
        LLLIIIIL().DS0().observe(this, new AObjectS286S0100000_16(this, 42));
        RecordLayoutPresenter recordLayoutPresenter = this.o;
        if (recordLayoutPresenter != null) {
            ALambdaS847S0100000_16 aLambdaS847S0100000_16 = new ALambdaS847S0100000_16(this, 272);
            RecordListenerImpl recordListenerImpl = recordLayoutPresenter.LJIIJ;
            if (recordListenerImpl != null) {
                recordListenerImpl.j = aLambdaS847S0100000_16;
            }
        }
        LLLIIIIL().Wv().observe(this, new AObjectS286S0100000_16(this, 43));
        LLLIIIIL().oj0().observe(this, new AObjectS286S0100000_16(this, 44));
        this.f.observe(this, new AObjectS286S0100000_16(this, 45));
        AObjectS286S0100000_16 aObjectS286S0100000_16 = new AObjectS286S0100000_16(this, 46);
        this.c.observe(this, aObjectS286S0100000_16);
        this.g.observe(this, aObjectS286S0100000_16);
        ImageView imageView4 = this.S;
        if (imageView4 != null) {
            imageView2 = imageView4;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("splitGoNextButton");
        }
        imageView2.setBackgroundResource(R.drawable.__res_0x7f084aaa);
        LLJLLL().setBackgroundResource(R.drawable.__res_0x7f084aaa);
        Ie().setIsEcommerceIMRecord(true);
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene
    public final void R7(int i, boolean z) {
        super.R7(i, z);
        Ie().setColorSchemeIcon(LLJJJ());
        StyleTextView styleTextView = null;
        if (Ie().LJII()) {
            if (Ie().LJII()) {
                ObjectAnimator objectAnimator = this.f9660X;
                if (objectAnimator != null) {
                    objectAnimator.cancel();
                    objectAnimator.removeAllListeners();
                    objectAnimator.removeAllUpdateListeners();
                }
                if (!getShortVideoContext().K6.booleanValue()) {
                    StyleTextView styleTextView2 = this.Q;
                    if (styleTextView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvQuickShootHint");
                        styleTextView2 = null;
                    }
                    styleTextView2.setVisibility(0);
                    StyleTextView styleTextView3 = this.Q;
                    if (styleTextView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvQuickShootHint");
                    } else {
                        styleTextView = styleTextView3;
                    }
                    C0R1I.LIZ(styleTextView, true, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000"), 0L, new AnimatorListenerAdapter() { // from class: X.0R02
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationEnd(animation);
                            StyleTextView styleTextView4 = this.a.Q;
                            StyleTextView styleTextView5 = null;
                            if (styleTextView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tvQuickShootHint");
                                styleTextView4 = null;
                            }
                            if (styleTextView4.getVisibility() == 0) {
                                ECommerceIMRecordControlScene eCommerceIMRecordControlScene = this.a;
                                StyleTextView styleTextView6 = eCommerceIMRecordControlScene.Q;
                                if (styleTextView6 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tvQuickShootHint");
                                } else {
                                    styleTextView5 = styleTextView6;
                                }
                                eCommerceIMRecordControlScene.f9660X = C0R1I.LIZ(styleTextView5, false, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000"), 5000L, null);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        ObjectAnimator objectAnimator2 = this.f9660X;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
            objectAnimator2.removeAllListeners();
            objectAnimator2.removeAllUpdateListeners();
        }
        StyleTextView styleTextView4 = this.Q;
        if (styleTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvQuickShootHint");
        } else {
            styleTextView = styleTextView4;
        }
        styleTextView.setVisibility(8);
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene, com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0f36, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECommerceIMRecordControlScene(ObjectContainer diContainer, C692300Qyv progressMaxDuration, C692300Qyv progressClipAnchors, C692300Qyv progressClipWithStitch, C692300Qyv retakeState, C692300Qyv retakeVideoContext, C692300Qyv retakeProgressClipAnchors, C692300Qyv retakeProgressClipWithStitch, C692300Qyv progressSegmentVisible, C689040Qtf c689040Qtf) {
        super(diContainer, progressMaxDuration, progressClipAnchors, progressClipWithStitch, retakeState, retakeVideoContext, retakeProgressClipAnchors, retakeProgressClipWithStitch, progressSegmentVisible, c689040Qtf, null, MessageConstant.CommandId.COMMAND_BASE);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(progressMaxDuration, "progressMaxDuration");
        Intrinsics.checkNotNullParameter(progressClipAnchors, "progressClipAnchors");
        Intrinsics.checkNotNullParameter(progressClipWithStitch, "progressClipWithStitch");
        Intrinsics.checkNotNullParameter(retakeState, "retakeState");
        Intrinsics.checkNotNullParameter(retakeVideoContext, "retakeVideoContext");
        Intrinsics.checkNotNullParameter(retakeProgressClipAnchors, "retakeProgressClipAnchors");
        Intrinsics.checkNotNullParameter(retakeProgressClipWithStitch, "retakeProgressClipWithStitch");
        Intrinsics.checkNotNullParameter(progressSegmentVisible, "progressSegmentVisible");
    }
}
