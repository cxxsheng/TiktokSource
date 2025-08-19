package com.ss.android.ugc.aweme.sticker.slideslip.refactor;

import X.C05U6;
import X.C0RVP;
import X.C0UAZ;
import X.C2248641Ct1;
import X.C2301151EvW;
import X.C2301161EvX;
import X.C2301171EvY;
import X.C2301191Eva;
import X.C2301291Evk;
import X.C2306291F9c;
import X.C706770RhA;
import X.C772600UCh;
import X.InterpolatorC699070RNm;
import Y.ACListenerS41S0100000_3;
import Y.ASListenerS36S0100000_50;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SnapHelper;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.FlingRecyclerView;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipBottomStatus;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.template.Status;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.smartscan.stickerdock.CircleProcessView;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public class EditSlideScene extends BaseSlideScene {
    public ObjectAnimator C1;
    public ImageView H0;
    public View L0;
    public ImageView P0;
    public final IActionConfig S;
    public final C2301191Eva T;
    public final C0RVP U;
    public String V;
    public TextView V0;
    public View W;

    /* renamed from: X, reason: collision with root package name */
    public View f12822X;

    /* renamed from: Y, reason: collision with root package name */
    public View f12823Y;
    public FrameLayout Z;
    public ImageView b1;
    public View g1;
    public View p1;
    public View u1;
    public TextView v1;
    public final Lazy x1;
    public final Lazy y1;

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene
    public final LinearLayoutManager LLJLIL() {
        return (LinearLayoutManager) this.y1.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene
    public final SnapHelper LLLIIIIL() {
        return (SnapHelper) this.x1.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene, X.C0GLR
    public final int getCurrentChooseIndex() {
        SlipEffect slipEffect = this.p;
        if (slipEffect == null) {
            return -1;
        }
        return LLLII().LLLLL(slipEffect, false);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene
    public final int LLJLLIL() {
        Function0<Integer> function0;
        int iIntValue;
        int width;
        C2301161EvX c2301161EvX = this.T.LIZLLL;
        if (c2301161EvX == null || (function0 = c2301161EvX.LJIIJ) == null || ((iIntValue = function0.invoke().intValue()) != 2 && iIntValue != 3)) {
            return C706770RhA.LJIIIZ(LLL().getContext());
        }
        int iLJIIIZ = C706770RhA.LJIIIZ(LLL().getContext());
        View view = this.p1;
        if (view != null) {
            width = view.getWidth();
        } else {
            width = 0;
        }
        return iLJIIIZ - width;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene
    public int LLJLLL() {
        Function0<Integer> function0;
        Function0<Integer> function02;
        C2301161EvX c2301161EvX = this.T.LIZLLL;
        if (c2301161EvX != null && (function02 = c2301161EvX.LJIIJ) != null && function02.invoke().intValue() == 2) {
            return R.layout.__res_0x7f0d028f;
        }
        C2301161EvX c2301161EvX2 = this.T.LIZLLL;
        if (c2301161EvX2 != null && (function0 = c2301161EvX2.LJIIJ) != null && function0.invoke().intValue() == 3) {
            return R.layout.__res_0x7f0d028f;
        }
        return R.layout.__res_0x7f0d028e;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene
    public final void initListener() {
        Function0<Integer> function0;
        if (!ensureViewInitialized()) {
            return;
        }
        View view = this.p1;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS41S0100000_3(this, 421));
        }
        C2301161EvX c2301161EvX = this.T.LIZLLL;
        if (c2301161EvX != null && (function0 = c2301161EvX.LJIIJ) != null && function0.invoke().intValue() == 3) {
            LLLFF().addOnScrollListener(new ASListenerS36S0100000_50(this, 2));
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene
    public void LLLIILIL() {
        boolean z;
        boolean z2;
        Drawable drawable;
        Function0<Integer> function0;
        Function0<Integer> function02;
        C2301171EvY c2301171EvY;
        Function0<Boolean> function03;
        Function0<Boolean> function04;
        if (!ensureViewInitialized()) {
            return;
        }
        super.LLLIILIL();
        C2301161EvX c2301161EvX = this.T.LIZLLL;
        if (c2301161EvX != null && (function04 = c2301161EvX.LIZJ) != null && function04.invoke().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        ImageView imageView = null;
        if (!z) {
            View view = this.g1;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerCenterCancelRoot");
                view = null;
            }
            view.setVisibility(8);
        } else {
            C2248641Ct1.LIZ(AFLambdaS348S0000000_50.get$arr$(533), new ALambdaS881S0100000_50(this, 297));
            ImageView imageView2 = this.b1;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerCenterCancelIcon");
                imageView2 = null;
            }
            C05U6.LIZ(imageView2);
            ImageView imageView3 = this.b1;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerCenterCancelIcon");
                imageView3 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS41S0100000_3(this, 422));
            TextView textView = this.V0;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerCenterCancelText");
                textView = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(textView, new View.OnLongClickListener() { // from class: X.06R6
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view2);
                    }
                    OperateMonitor.onLongClick(view2, C06R6.class.getName());
                    return LIZ(this, view2);
                }

                public static boolean LIZ(C06R6 c06r6, View view2) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(c06r6.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.sli3.re.EditSlideScene$initUI$4", "com_ss_android_ugc_aweme_sticker_slideslip_refactor_EditSlideScene$initUI$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    c06r6.a.S.LLJJIII();
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
        C2301161EvX c2301161EvX2 = this.T.LIZLLL;
        if (c2301161EvX2 != null && (function03 = c2301161EvX2.LIZ) != null && function03.invoke().booleanValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            LLJZIJLIL().setBackgroundResource(android.R.color.transparent);
            View view2 = this.h;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootSlideSlipContainerBg");
                view2 = null;
            }
            view2.setBackgroundResource(android.R.color.transparent);
        } else {
            View view3 = this.h;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootSlideSlipContainerBg");
                view3 = null;
            }
            Activity activity = getActivity();
            if (activity != null) {
                drawable = activity.getDrawable(R.drawable.__res_0x7f080d9c);
            } else {
                drawable = null;
            }
            view3.setBackgroundDrawable(drawable);
        }
        C2301161EvX c2301161EvX3 = this.T.LIZLLL;
        if (c2301161EvX3 != null && (c2301171EvY = c2301161EvX3.LJIIIZ) != null) {
            Drawable drawableInvoke = c2301171EvY.LIZIZ.invoke();
            if (drawableInvoke != null) {
                ImageView imageView4 = this.P0;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickerCenterCancelLeftIcon");
                    imageView4 = null;
                }
                imageView4.setVisibility(0);
                ImageView imageView5 = this.P0;
                if (imageView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickerCenterCancelLeftIcon");
                    imageView5 = null;
                }
                imageView5.setImageDrawable(drawableInvoke);
                View view4 = this.g1;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickerCenterCancelRoot");
                    view4 = null;
                }
                int paddingLeft = view4.getPaddingLeft();
                int paddingTop = view4.getPaddingTop();
                Context context = view4.getRootView().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                view4.setPadding(paddingLeft, paddingTop, (int) UIUtils.dip2Px(context, 10.0f), view4.getPaddingBottom());
            }
            if (!c2301171EvY.LIZ.invoke().booleanValue()) {
                ImageView imageView6 = this.b1;
                if (imageView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickerCenterCancelIcon");
                    imageView6 = null;
                }
                imageView6.setVisibility(8);
            }
            Drawable drawableInvoke2 = c2301171EvY.LIZLLL.invoke();
            if (drawableInvoke2 != null) {
                ImageView imageView7 = this.H0;
                if (imageView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("maskIconImageView");
                } else {
                    imageView = imageView7;
                }
                imageView.setImageDrawable(drawableInvoke2);
            }
        }
        C2301161EvX c2301161EvX4 = this.T.LIZLLL;
        if (c2301161EvX4 != null && (function02 = c2301161EvX4.LJIIJ) != null && function02.invoke().intValue() == 2) {
            ViewGroup.LayoutParams layoutParams = LLLFF().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            LLLLLLZ((ViewGroup.MarginLayoutParams) layoutParams, 52.0f);
            View view5 = this.p1;
            if (view5 != null) {
                view5.setVisibility(0);
            }
            TextView textView2 = this.v1;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            View view6 = this.u1;
            if (view6 != null) {
                view6.setVisibility(0);
            }
        }
        C2301161EvX c2301161EvX5 = this.T.LIZLLL;
        if (c2301161EvX5 != null && (function0 = c2301161EvX5.LJIIJ) != null && function0.invoke().intValue() == 3) {
            View view7 = this.p1;
            if (view7 != null) {
                view7.setVisibility(8);
            }
            LLLFF().setFadingEdgeLength(0);
            View view8 = this.u1;
            if (view8 != null) {
                view8.setVisibility(0);
            }
            final View view9 = this.p1;
            if (view9 != null) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view9, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat.setDuration(50L);
                objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03b3
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationStart(animation);
                        view9.setVisibility(0);
                    }
                });
                this.C1 = objectAnimatorOfFloat;
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view9, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat2.setDuration(50L);
                objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.03b4
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation);
                        view9.setVisibility(8);
                    }
                });
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene, X.C0GLR
    public final void removeDownloadTaskStateCache(String effectId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        getDownloadTaskStateCache().remove(effectId);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene
    public final void LLLL(boolean z) {
        int i;
        View view = this.L0;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectBorderView");
            view = null;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene
    public final void LLLILZLLLI(int i) {
        boolean zBooleanValue;
        C2301171EvY c2301171EvY;
        Function2<Integer, SlipEffect, Boolean> function2;
        SlipEffect slipEffectLLLLJI = LLLII().LLLLJI(i);
        if (slipEffectLLLLJI != null) {
            C2301161EvX c2301161EvX = this.T.LIZLLL;
            if (c2301161EvX != null && (c2301171EvY = c2301161EvX.LJIIIZ) != null && (function2 = c2301171EvY.LIZJ) != null) {
                zBooleanValue = function2.invoke(Integer.valueOf(i), slipEffectLLLLJI).booleanValue();
            } else {
                zBooleanValue = false;
            }
            showOrHideMaskView(zBooleanValue);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene
    public final boolean LLLLLILLIL(SlipEffect data) {
        C2301161EvX c2301161EvX;
        C2301151EvW c2301151EvW;
        Function0<Boolean> function0;
        Intrinsics.checkNotNullParameter(data, "data");
        C2301191Eva c2301191Eva = this.T;
        if ((c2301191Eva != null && (c2301161EvX = c2301191Eva.LIZLLL) != null && (c2301151EvW = c2301161EvX.LJIIIIZZ) != null && (function0 = c2301151EvW.LIZLLL) != null && function0.invoke().booleanValue()) || !GenericTemplateExtKt.isTemplateTypeOfGeneric(C2306291F9c.LIZ(data))) {
            return true;
        }
        return false;
    }

    public final void LLLLLLLLLL(boolean z) {
        String template_id;
        View view;
        Effect effectLIZ;
        GenericTemplate genericTemplate;
        CKGenericTemplateModel genericTemplateModel;
        if (z) {
            String str = this.V;
            SlipEffect slipEffect = this.p;
            if (slipEffect != null && (effectLIZ = C2306291F9c.LIZ(slipEffect)) != null && (genericTemplate = GenericTemplateExtKt.toGenericTemplate(effectLIZ)) != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null) {
                template_id = genericTemplateModel.getTemplate_id();
            } else {
                template_id = null;
            }
            if (Intrinsics.areEqual(str, template_id) && (view = this.W) != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        View view2 = this.W;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }

    public final void showOrHideMaskView(boolean z) {
        FrameLayout frameLayout = null;
        if (z) {
            FrameLayout frameLayout2 = this.Z;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("maskIconContainer");
            } else {
                frameLayout = frameLayout2;
            }
            frameLayout.setVisibility(0);
            return;
        }
        FrameLayout frameLayout3 = this.Z;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("maskIconContainer");
        } else {
            frameLayout = frameLayout3;
        }
        frameLayout.setVisibility(8);
    }

    public void showOrHidePreprocessFailedView(boolean z) {
        if (z) {
            View view = this.W;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.f12822X;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            View view3 = this.f12823Y;
            if (view3 != null) {
                view3.setVisibility(0);
                return;
            }
            return;
        }
        View view4 = this.W;
        if (view4 != null) {
            view4.setVisibility(8);
        }
        View view5 = this.f12822X;
        if (view5 != null) {
            view5.setVisibility(8);
        }
        View view6 = this.f12823Y;
        if (view6 == null) {
            return;
        }
        view6.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene
    public final void changeCencterTextView(String str) {
        boolean z;
        Function0<Boolean> function0;
        C2301161EvX c2301161EvX = this.T.LIZLLL;
        if (c2301161EvX != null && (function0 = c2301161EvX.LIZJ) != null && function0.invoke().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        TextView textView = null;
        if (z && str != null && str.length() != 0 && !this.M.get()) {
            if (!this.B) {
                View view = this.g1;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickerCenterCancelRoot");
                    view = null;
                }
                view.setVisibility(0);
            }
            TextView textView2 = this.V0;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerCenterCancelText");
            } else {
                textView = textView2;
            }
            textView.setText(str);
            return;
        }
        View view2 = this.g1;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerCenterCancelRoot");
            view2 = null;
        }
        view2.setVisibility(8);
        TextView textView3 = this.V0;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerCenterCancelText");
        } else {
            textView = textView3;
        }
        textView.setText("");
    }

    public final void showOrHideCenterTextView(boolean z) {
        boolean z2;
        Function0<Boolean> function0;
        C2301161EvX c2301161EvX = this.T.LIZLLL;
        if (c2301161EvX != null && (function0 = c2301161EvX.LIZJ) != null && function0.invoke().booleanValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        View view = null;
        if (z2) {
            TextView textView = this.V0;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerCenterCancelText");
                textView = null;
            }
            CharSequence text = textView.getText();
            if (text != null && text.length() != 0 && !this.M.get() && z) {
                View view2 = this.g1;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickerCenterCancelRoot");
                } else {
                    view = view2;
                }
                view.setVisibility(0);
                return;
            }
        }
        View view3 = this.g1;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerCenterCancelRoot");
        } else {
            view = view3;
        }
        view.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene
    public void LLLILZ(View view) {
        C2301161EvX c2301161EvX;
        Function0<Integer> function0;
        Function0<Integer> function02;
        Intrinsics.checkNotNullParameter(view, "view");
        super.LLLILZ(view);
        this.W = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jj__res_0x7f0a416a);
        this.f12822X = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.geq);
        this.f12823Y = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fdz);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yjy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.Z = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yjz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.H0 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y5i);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.L0 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xn7), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ljw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.P0 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1u__res_0x7f0ab51a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.V0 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ljv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.b1 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.whe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.g1 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        C2301161EvX c2301161EvX2 = this.T.LIZLLL;
        if ((c2301161EvX2 != null && (function02 = c2301161EvX2.LJIIJ) != null && function02.invoke().intValue() == 2) || ((c2301161EvX = this.T.LIZLLL) != null && (function0 = c2301161EvX.LJIIJ) != null && function0.invoke().intValue() == 3)) {
            this.p1 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wib);
            this.u1 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mf9);
            this.v1 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xrv);
        }
    }

    public final void LLLLLLLLL(int i) {
        Integer numInvoke;
        Function0<Integer> function0;
        C2301161EvX c2301161EvX = this.T.LIZLLL;
        if (c2301161EvX != null && (function0 = c2301161EvX.LJIIJJI) != null) {
            numInvoke = function0.invoke();
        } else {
            numInvoke = null;
        }
        Intrinsics.checkNotNull(numInvoke);
        if (i >= numInvoke.intValue()) {
            ViewGroup.LayoutParams layoutParams = LLLFF().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams.getMarginEnd() == 0) {
                ObjectAnimator objectAnimator = this.C1;
                if (objectAnimator != null) {
                    objectAnimator.start();
                }
                FlingRecyclerView flingRecyclerViewLLLFF = LLLFF();
                UIUtils uIUtils = UIUtils.INSTANCE;
                Context context = LLL().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                flingRecyclerViewLLLFF.setFadingEdgeLength(uIUtils.dp2px(context, 16.0d));
                LLLLLLZ(marginLayoutParams, 52.0f);
                this.S.LLLZ();
                return;
            }
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = LLLFF().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        if (marginLayoutParams2.getMarginEnd() <= 0) {
            return;
        }
        View view = this.p1;
        if (view != null) {
            view.setVisibility(8);
        }
        LLLFF().setFadingEdgeLength(0);
        LLLLLLZ(marginLayoutParams2, 0.0f);
    }

    public final void updatePreprocessDataWithVideoTemplate(TaskStatus taskStatus) {
        String templateId;
        Status status;
        String templateId2;
        Object next;
        GenericTemplate genericTemplate;
        String template_id;
        String templateId3;
        CKGenericTemplateModel genericTemplateModel;
        Effect effectLIZ = null;
        if (taskStatus != null) {
            templateId = taskStatus.getTemplateId();
        } else {
            templateId = null;
        }
        this.V = templateId;
        NewSlideSlipAdapter newSlideSlipAdapterLLLII = LLLII();
        if (!((ArrayList) newSlideSlipAdapterLLLII.d).isEmpty() && taskStatus != null && (templateId2 = taskStatus.getTemplateId()) != null && templateId2.length() != 0) {
            Iterator it = ((ArrayList) newSlideSlipAdapterLLLII.d).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    GenericTemplate genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(C2306291F9c.LIZ((SlipEffect) next));
                    if (genericTemplate2 != null && (genericTemplateModel = genericTemplate2.getGenericTemplateModel()) != null) {
                        template_id = genericTemplateModel.getTemplate_id();
                    } else {
                        template_id = null;
                    }
                    if (taskStatus != null) {
                        templateId3 = taskStatus.getTemplateId();
                    } else {
                        templateId3 = null;
                    }
                    if (Intrinsics.areEqual(template_id, templateId3)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            SlipEffect slipEffect = (SlipEffect) next;
            if (slipEffect != null && (genericTemplate = GenericTemplateExtKt.toGenericTemplate(C2306291F9c.LIZ(slipEffect))) != null) {
                genericTemplate.setTask(taskStatus);
            }
        }
        SlipEffect slipEffect2 = this.p;
        if (slipEffect2 != null && taskStatus != null && (C2306291F9c.LIZ(slipEffect2) instanceof GenericTemplate)) {
            if (taskStatus.isRefreshState()) {
                showOrHidePreprocessFailedView(true);
            }
            if (taskStatus.getStatus().compareTo(Status.PREPROCESS_START) <= 0) {
                showOrHidePreprocessFailedView(false);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePreprocessStatus: task=");
        if (taskStatus != null) {
            status = taskStatus.getStatus();
        } else {
            status = null;
        }
        sb.append(status);
        sb.append(" getCurrentChooseEffect()=");
        SlipEffect slipEffect3 = this.p;
        if (slipEffect3 != null) {
            effectLIZ = C2306291F9c.LIZ(slipEffect3);
        }
        sb.append(effectLIZ);
        StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene
    public void LLLILZJ(int i, SlipEffect data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.p != null) {
            NewSlideSlipAdapter newSlideSlipAdapterLLLII = LLLII();
            SlipEffect slipEffect = this.p;
            Intrinsics.checkNotNull(slipEffect);
            if (newSlideSlipAdapterLLLII.LLLLL(slipEffect, false) != i) {
                showOrHideMaskView(false);
            }
        }
    }

    public final void LLLLLLZ(ViewGroup.MarginLayoutParams marginLayoutParams, float f) {
        Context context = LLL().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        marginLayoutParams.setMarginEnd((int) UIUtils.dip2Px(context, f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LLLFF(), marginLayoutParams);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene, X.C0RVP
    public void onSuccess(Effect effect, Bundle bundle) {
        CKGenericTemplateModel genericTemplateModel;
        String template_id;
        if (effect != null) {
            if (GenericTemplateExtKt.isGenericTemplate(effect)) {
                GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect);
                if (genericTemplate != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null && (template_id = genericTemplateModel.getTemplate_id()) != null) {
                    getDownloadTaskStateCache().remove(template_id);
                }
            } else {
                getDownloadTaskStateCache().remove(effect.getEffectId());
            }
        }
        LLLLLL(100, effect);
        this.U.onSuccess(effect, null);
        this.v.remove(effect);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene
    public void showOrHideProgressView(boolean z, boolean z2) {
        CircleProcessView circleProcessView;
        if (z) {
            showOrHidePreprocessFailedView(false);
            CircleProcessView circleProcessView2 = this.f12820m;
            if (circleProcessView2 != null) {
                circleProcessView2.setVisibility(0);
            }
            View view = this.n;
            if (view != null) {
                view.setVisibility(0);
            }
        } else {
            CircleProcessView circleProcessView3 = this.f12820m;
            if (circleProcessView3 != null) {
                circleProcessView3.setVisibility(8);
            }
            View view2 = this.n;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
        if (z2 && (circleProcessView = this.f12820m) != null) {
            circleProcessView.setProcessValue(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene, X.C0GLR
    public final void updateIndexedData(SlipEffect item, int i) {
        Intrinsics.checkNotNullParameter(item, "item");
        NewSlideSlipAdapter newSlideSlipAdapterLLLII = LLLII();
        newSlideSlipAdapterLLLII.getClass();
        if (i >= 0 && i < ((ArrayList) newSlideSlipAdapterLLLII.d).size()) {
            ((ArrayList) newSlideSlipAdapterLLLII.d).set(i, item);
            newSlideSlipAdapterLLLII.notifyItemChanged(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene
    public final void LLJJIJIL(int i, SlipEffect data) {
        Intrinsics.checkNotNullParameter(data, "data");
        FrameLayout frameLayout = this.Z;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("maskIconContainer");
            frameLayout = null;
        }
        if (frameLayout.getVisibility() == 0 && this.p != null) {
            NewSlideSlipAdapter newSlideSlipAdapterLLLII = LLLII();
            SlipEffect slipEffect = this.p;
            Intrinsics.checkNotNull(slipEffect);
            if (newSlideSlipAdapterLLLII.LLLLL(slipEffect, false) == i) {
                this.S.LJJJJJ(i + 1, data);
                return;
            }
        }
        View view = this.f12822X;
        if (view == null || view.getVisibility() != 0) {
            return;
        }
        dealChooseEffect(data, null, "click", null, false);
    }

    @Override // X.C0GLR
    public final void updateSlideToolView(Effect effect, boolean z) {
        Function1<Effect, String> function1;
        String strInvoke;
        GenericTemplate genericTemplate;
        GenericTemplate genericTemplate2;
        CKGenericTemplateModel genericTemplateModel;
        CKGenericTemplateModel genericTemplateModel2;
        Effect first;
        if (z && effect != null) {
            Pair<Effect, String> pairAssembleCurrentEffectData = assembleCurrentEffectData();
            if (pairAssembleCurrentEffectData != null) {
                first = pairAssembleCurrentEffectData.getFirst();
            } else {
                first = null;
            }
            if (!Intrinsics.areEqual(first, effect)) {
                return;
            }
        }
        if (effect != null) {
            String name = effect.getName();
            if (GenericTemplateExtKt.isGenericTemplate(effect) && (((genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect)) == null || (genericTemplateModel2 = genericTemplate.getGenericTemplateModel()) == null || (name = genericTemplateModel2.getTitle()) == null) && ((genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(effect)) == null || (genericTemplateModel = genericTemplate2.getGenericTemplateModel()) == null || (name = genericTemplateModel.getDesc()) == null))) {
                name = "";
            }
            C2301161EvX c2301161EvX = this.T.LIZLLL;
            if (c2301161EvX != null && (function1 = c2301161EvX.LJII) != null && (strInvoke = function1.invoke(effect)) != null && strInvoke.length() > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strInvoke);
                sb.append(name);
                name = StringBuilderCache.release(sb);
            }
            changeCencterTextView(name);
            return;
        }
        changeCencterTextView(null);
        showOrHideProgressView(false, false);
        showOrHidePreprocessFailedView(false);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene
    public final int LLJJJIL(List<? extends SlipEffect> list, SlipEffect slipEffect) {
        boolean z;
        Effect effectLIZ;
        String template_id;
        Effect effectLIZ2;
        GenericTemplate genericTemplate;
        CKGenericTemplateModel genericTemplateModel;
        CKGenericTemplateModel genericTemplateModel2;
        String effectId;
        Effect effectLIZ3;
        Intrinsics.checkNotNullParameter(list, "list");
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            SlipEffect slipEffect2 = (SlipEffect) obj;
            if (((slipEffect2 instanceof C0UAZ) && (slipEffect instanceof C0UAZ)) || (((slipEffect2 instanceof C2301291Evk) && (slipEffect instanceof C2301291Evk)) || ((slipEffect2 instanceof C772600UCh) && (slipEffect instanceof C772600UCh)))) {
                return i;
            }
            if (C2306291F9c.LIZ(slipEffect2).getEffectId().length() > 0) {
                z = true;
            } else {
                z = false;
            }
            String template_id2 = null;
            if (z) {
                String effectId2 = C2306291F9c.LIZ(slipEffect2).getEffectId();
                if (slipEffect != null && (effectLIZ3 = C2306291F9c.LIZ(slipEffect)) != null) {
                    effectId = effectLIZ3.getEffectId();
                } else {
                    effectId = null;
                }
                if (Intrinsics.areEqual(effectId2, effectId) && !(slipEffect2 instanceof SlipEffect.SlipAIResult)) {
                    return i;
                }
            }
            if (GenericTemplateExtKt.isGenericTemplate(C2306291F9c.LIZ(slipEffect2))) {
                if (slipEffect != null) {
                    effectLIZ = C2306291F9c.LIZ(slipEffect);
                } else {
                    effectLIZ = null;
                }
                if (GenericTemplateExtKt.isGenericTemplate(effectLIZ)) {
                    GenericTemplate genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(C2306291F9c.LIZ(slipEffect2));
                    if (genericTemplate2 != null && (genericTemplateModel2 = genericTemplate2.getGenericTemplateModel()) != null) {
                        template_id = genericTemplateModel2.getTemplate_id();
                    } else {
                        template_id = null;
                    }
                    if (slipEffect != null && (effectLIZ2 = C2306291F9c.LIZ(slipEffect)) != null && (genericTemplate = GenericTemplateExtKt.toGenericTemplate(effectLIZ2)) != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null) {
                        template_id2 = genericTemplateModel.getTemplate_id();
                    }
                    if (Intrinsics.areEqual(template_id, template_id2)) {
                        return i;
                    }
                }
            }
            if ((slipEffect2 instanceof SlipEffect.SlipAIResult) && Intrinsics.areEqual(slipEffect2, slipEffect)) {
                return i;
            }
            i = i2;
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene
    public final void LLLIZZ(RecyclerView recyclerView, int i) {
        C2301171EvY c2301171EvY;
        C2301171EvY c2301171EvY2;
        SlipEffect slipEffect;
        C2301171EvY c2301171EvY3;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.N = -1L;
        if (i == 0) {
            if (this.q) {
                Boolean boolInvoke = null;
                LLJJL(recyclerView, null, false);
                doTrace();
                this.q = false;
                C2301161EvX c2301161EvX = this.T.LIZLLL;
                if (c2301161EvX != null && (c2301171EvY2 = c2301161EvX.LJIIIZ) != null && c2301171EvY2.LJI && (slipEffect = this.p) != null) {
                    if (c2301161EvX != null && (c2301171EvY3 = c2301161EvX.LJIIIZ) != null) {
                        boolInvoke = c2301171EvY3.LIZJ.invoke(Integer.valueOf(LLLII().LLLLL(slipEffect, true)), slipEffect);
                    }
                    if (Intrinsics.areEqual(boolInvoke, Boolean.TRUE)) {
                        showOrHideMaskView(true);
                    }
                }
                hotLoadNextPage();
            }
        } else if (2 == i) {
            this.q = true;
            this.S.LJJLI();
        } else if (i == 1) {
            this.r = System.currentTimeMillis();
            this.s = 0;
            this.q = true;
            C2301161EvX c2301161EvX2 = this.T.LIZLLL;
            if (c2301161EvX2 != null && (c2301171EvY = c2301161EvX2.LJIIIZ) != null && c2301171EvY.LJI) {
                showOrHideMaskView(false);
                showOrHidePreprocessFailedView(false);
            }
        }
        if (this.q) {
            showOrHideProgressView(false, false);
            showOrHidePreprocessFailedView(false);
        } else {
            this.r = -1L;
            this.s = 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00c9  */
    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLLL(int r7, com.ss.android.ugc.effectmanager.effect.model.Effect r8) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.slideslip.refactor.EditSlideScene.LLLLLL(int, com.ss.android.ugc.effectmanager.effect.model.Effect):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d4  */
    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene, X.C0GLR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void hideCenterEffectTitle(int r14, final boolean r15) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.slideslip.refactor.EditSlideScene.hideCenterEffectTitle(int, boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditSlideScene(IActionConfig actionConfig, C2301191Eva slideConfig, C0RVP stickerDownloadDelegate) {
        super(actionConfig, slideConfig, stickerDownloadDelegate);
        Intrinsics.checkNotNullParameter(actionConfig, "actionConfig");
        Intrinsics.checkNotNullParameter(slideConfig, "slideConfig");
        Intrinsics.checkNotNullParameter(stickerDownloadDelegate, "stickerDownloadDelegate");
        this.S = actionConfig;
        this.T = slideConfig;
        this.U = stickerDownloadDelegate;
        this.x1 = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 223));
        this.y1 = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 222));
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene, X.C0RVP
    public final void onFailed(Effect effect, ExceptionResult exceptionResult, Bundle bundle) {
        CKGenericTemplateModel genericTemplateModel;
        String template_id;
        if (effect != null) {
            if (GenericTemplateExtKt.isGenericTemplate(effect)) {
                GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect);
                if (genericTemplate != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null && (template_id = genericTemplateModel.getTemplate_id()) != null) {
                    getDownloadTaskStateCache().remove(template_id);
                }
            } else {
                getDownloadTaskStateCache().remove(effect.getEffectId());
            }
        }
        LLLLLL(0, effect);
        this.U.onFailed(effect, exceptionResult, null);
        this.v.remove(effect);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene
    public final void showStickerTool(boolean z, boolean z2, SlipBottomStatus status) {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        Intrinsics.checkNotNullParameter(status, "status");
        if (z2) {
            if (z) {
                ValueAnimator valueAnimator3 = this.o;
                if (valueAnimator3 != null && valueAnimator3.isRunning() && (valueAnimator2 = this.o) != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.o = valueAnimatorOfFloat;
                valueAnimatorOfFloat.setInterpolator(new InterpolatorC699070RNm(0.25d, 0.1d, 0.25d));
                valueAnimatorOfFloat.setDuration(200L);
                valueAnimatorOfFloat.start();
                return;
            }
            ValueAnimator valueAnimator4 = this.o;
            if (valueAnimator4 != null && valueAnimator4.isRunning() && (valueAnimator = this.o) != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.o = valueAnimatorOfFloat2;
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.1F9t
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.showOrHideProgressView(false, false);
                    this.a.showOrHideMaskView(false);
                    this.a.showOrHidePreprocessFailedView(false);
                }
            });
            valueAnimatorOfFloat2.setInterpolator(new InterpolatorC699070RNm(0.25d, 0.1d, 0.25d));
            valueAnimatorOfFloat2.setDuration(200L);
            valueAnimatorOfFloat2.start();
            return;
        }
        if (z) {
            LLLLLLLLLL(true);
        } else {
            LLLLLLLLLL(false);
            showOrHideProgressView(false, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02c6  */
    @Override // X.C0GLR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void dealChooseEffect(com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect r27, com.ss.android.ugc.effectmanager.effect.model.Effect r28, java.lang.String r29, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r30, boolean r31) {
        /*
            Method dump skipped, instructions count: 875
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.slideslip.refactor.EditSlideScene.dealChooseEffect(com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect, com.ss.android.ugc.effectmanager.effect.model.Effect, java.lang.String, kotlin.jvm.functions.Function1, boolean):void");
    }
}
