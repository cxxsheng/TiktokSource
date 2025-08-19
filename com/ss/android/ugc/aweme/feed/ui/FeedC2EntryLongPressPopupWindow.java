package com.ss.android.ugc.aweme.feed.ui;

import X.C1261570ipE;
import X.C1621630sBy;
import X.C1785010wRU;
import X.C1BM6;
import X.C851540XLx;
import X.InterpolatorC1218690hi4;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS18S0200000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendFeedNewEntryExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendNewEntryLongPressDragExp;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class FeedC2EntryLongPressPopupWindow extends PopupWindow {
    public final FragmentActivity LIZ;
    public FrameLayout LIZIZ;
    public View LIZJ;
    public C2PopupWindowDragFrameLayout LIZLLL;
    public LinearLayout LJ;
    public SmartImageView LJFF;
    public DuxTextView LJI;
    public SmartImageView LJII;
    public DuxImageView LJIIIIZZ;
    public FrameLayout LJIIIZ;
    public DuxTextView LJIIJ;
    public final Lazy LJIIJJI;
    public View LJIIL;
    public View LJIILIIL;
    public Function1<? super Float, Unit> LJIILJJIL;
    public Function0<Unit> LJIILL;
    public Function0<Unit> LJIILLIIL;
    public Function0<Unit> LJIIZILJ;
    public AnimatorSet LJIJ;
    public AnimatorSet LJIJI;
    public boolean LJIJJ;
    public DragEndStatus LJIJJLI;

    public static String LJ() {
        if (!C2RecommendNewEntryLongPressDragExp.LIZIZ() && !C2RecommendNewEntryLongPressDragExp.LIZ()) {
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1119e4);
            Intrinsics.checkNotNull(strLJJIII);
            return strLJJIII;
        }
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f1119e0);
        Intrinsics.checkNotNull(strLJJIII2);
        return strLJJIII2;
    }

    public final Animator LIZLLL() {
        InterpolatorC1218690hi4 interpolatorC1218690hi4 = new InterpolatorC1218690hi4(0.33f, 1.0f, 0.68f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LIZIZ, (Property<FrameLayout, Float>) View.ALPHA, 0.0f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.setInterpolator(interpolatorC1218690hi4);
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        return objectAnimatorOfFloat;
    }

    @Override // android.widget.PopupWindow
    @Deprecated(message = "该方法已废弃，请使用dismiss(isNeedEntryShow: Boolean, isForceDismiss: Boolean = false)")
    public final void dismiss() {
        float translationY;
        if (this.LJIJJ) {
            this.LJIJJ = false;
            Function1<? super Float, Unit> function1 = this.LJIILJJIL;
            if (function1 != null) {
                C2PopupWindowDragFrameLayout c2PopupWindowDragFrameLayout = this.LIZLLL;
                if (c2PopupWindowDragFrameLayout != null) {
                    translationY = c2PopupWindowDragFrameLayout.getTranslationY();
                } else {
                    View view = this.LJIIL;
                    if (view != null) {
                        translationY = view.getTranslationY();
                    } else {
                        translationY = 0.0f;
                    }
                }
                function1.invoke(Float.valueOf(translationY));
            }
            LIZJ(new ALambdaS877S0100000_46(this, 466), true);
        }
    }

    public static void LIZ(PopupWindow popupWindow) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.dismiss();
            return;
        }
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZ(popupWindow);
        }
        super.dismiss();
    }

    public final void LJFF(DragEndStatus dragEndStatus) {
        if (this.LJIJJLI != dragEndStatus) {
            this.LJIJJLI = dragEndStatus;
            int i = C1785010wRU.LIZ[dragEndStatus.ordinal()];
            if (i != 1 && i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1119e3);
                        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                        DuxTextView duxTextView = this.LJIIJ;
                        if (duxTextView != null) {
                            duxTextView.setText(strLJJIII);
                        }
                        FrameLayout frameLayout = this.LIZIZ;
                        if (frameLayout != null) {
                            frameLayout.performHapticFeedback(0, 1);
                            return;
                        }
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f1119e2);
                Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                DuxTextView duxTextView2 = this.LJIIJ;
                if (duxTextView2 == null) {
                    return;
                }
                duxTextView2.setText(strLJJIII2);
                return;
            }
            String strLJ = LJ();
            DuxTextView duxTextView3 = this.LJIIJ;
            if (duxTextView3 == null) {
                return;
            }
            duxTextView3.setText(strLJ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedC2EntryLongPressPopupWindow(FragmentActivity activity) {
        String string;
        Object obj;
        String string2;
        String string3;
        super(LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d07fa, (ViewGroup) null), -1, -1);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(305));
        this.LJIIJJI = lazy;
        this.LJIJJ = true;
        this.LJIJJLI = DragEndStatus.DEFAULT;
        setOutsideTouchable(true);
        setFocusable(true);
        this.LIZIZ = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.eld);
        this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.p5w);
        this.LIZLLL = (C2PopupWindowDragFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.container);
        this.LJ = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.xe8);
        this.LJFF = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id._0b6_res_0x7f0aabb8);
        this.LJI = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id._0eo_res_0x7f0aac20);
        this.LJII = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.kbc);
        this.LJIIIIZZ = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.ilh);
        this.LJIIIZ = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.sdi);
        this.LJIIJ = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.sdh);
        String str = "";
        if (C2RecommendFeedNewEntryExp.LJIIIZ()) {
            SmartImageView smartImageView = this.LJII;
            if (smartImageView != null) {
                Object obj2 = ((Map) lazy.getValue()).get("icon");
                if (obj2 != null && (string3 = obj2.toString()) != null) {
                    str = string3;
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
                lightenImageRequestBuilderLoad.LJIJI = R.drawable.__res_0x7f081360;
                lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f081360);
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display();
                ViewExtensionsKt.LJIIIIZZ(smartImageView);
            }
        } else {
            DuxTextView duxTextView = this.LJI;
            if (duxTextView != null && (obj = ((Map) lazy.getValue()).get("text")) != null && (string2 = obj.toString()) != null) {
                duxTextView.setText(string2);
            }
            SmartImageView smartImageView2 = this.LJFF;
            if (smartImageView2 != null) {
                Object obj3 = ((Map) lazy.getValue()).get("icon");
                if (obj3 != null && (string = obj3.toString()) != null) {
                    str = string;
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(str);
                lightenImageRequestBuilderLoad2.LJIJI = R.drawable.__res_0x7f08135c;
                lightenImageRequestBuilderLoad2.placeholder(R.drawable.__res_0x7f08135c);
                lightenImageRequestBuilderLoad2.into(smartImageView2);
                lightenImageRequestBuilderLoad2.display();
            }
            LinearLayout linearLayout = this.LJ;
            if (linearLayout != null) {
                ViewExtensionsKt.LJIIIIZZ(linearLayout);
            }
        }
        View view = this.LIZJ;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, this, 551));
        }
        DuxImageView duxImageView = this.LJIIIIZZ;
        if (duxImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS18S0200000_4(duxImageView, this, 166));
        }
        final C2PopupWindowDragFrameLayout c2PopupWindowDragFrameLayout = this.LIZLLL;
        if (c2PopupWindowDragFrameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2PopupWindowDragFrameLayout, new ACListenerS16S0200000_2(c2PopupWindowDragFrameLayout, this, 552));
            if (C2RecommendNewEntryLongPressDragExp.LIZJ()) {
                c2PopupWindowDragFrameLayout.setDragListener(new Function4<Float, Float, Float, Float, Unit>() { // from class: com.ss.android.ugc.aweme.feed.ui.FeedC2EntryLongPressPopupWindow$setViewStatus$7$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(4);
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2, Float f3, Float f4) {
                        f.floatValue();
                        float fFloatValue = f2.floatValue();
                        float fFloatValue2 = f3.floatValue();
                        f4.floatValue();
                        View view2 = this.this$0.LJIIL;
                        if (view2 != null) {
                            C2PopupWindowDragFrameLayout c2PopupWindowDragFrameLayout2 = c2PopupWindowDragFrameLayout;
                            c2PopupWindowDragFrameLayout2.setTranslationY(C1BM6.LIZIZ(view2, c2PopupWindowDragFrameLayout2.getTranslationY() + fFloatValue, null));
                        }
                        if (C2RecommendNewEntryLongPressDragExp.LIZ() && fFloatValue2 < 0.0f) {
                            FeedC2EntryLongPressPopupWindow feedC2EntryLongPressPopupWindow = this.this$0;
                            feedC2EntryLongPressPopupWindow.getClass();
                            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C2RecommendNewEntryLongPressDragExp.LIZLLL().LIZLLL(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C2RecommendNewEntryLongPressDragExp.LIZLLL().LIZJ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            float f5 = -iRoundToInt;
                            if (f5 <= fFloatValue2) {
                                feedC2EntryLongPressPopupWindow.LJFF(DragEndStatus.DEFAULT);
                            } else {
                                float f6 = -iRoundToInt2;
                                if (f6 < fFloatValue2 && fFloatValue2 < f5) {
                                    feedC2EntryLongPressPopupWindow.LJFF(DragEndStatus.START_LEFT_SLIDE);
                                } else if (fFloatValue2 <= f6) {
                                    feedC2EntryLongPressPopupWindow.LJFF(DragEndStatus.REAL_LEFT_SLIDE);
                                }
                            }
                        }
                        if (C2RecommendNewEntryLongPressDragExp.LIZIZ() && fFloatValue2 >= 0.0f) {
                            FeedC2EntryLongPressPopupWindow feedC2EntryLongPressPopupWindow2 = this.this$0;
                            feedC2EntryLongPressPopupWindow2.getClass();
                            float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C2RecommendNewEntryLongPressDragExp.LIZLLL().LJII(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            if (fFloatValue2 < fRoundToInt) {
                                feedC2EntryLongPressPopupWindow2.LJFF(DragEndStatus.DEFAULT);
                            } else if (fRoundToInt <= fFloatValue2) {
                                feedC2EntryLongPressPopupWindow2.LJFF(DragEndStatus.REAL_RIGHT_SLIDE);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                });
                c2PopupWindowDragFrameLayout.setDragReleaseListener(new ALambdaS877S0100000_46(this, 468));
            }
        }
    }

    public final void LIZJ(final Function0 function0, boolean z) {
        AnimatorSet animatorSet = this.LJIJ;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.LJIJI;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        AnimatorSet animatorSet3 = new AnimatorSet();
        if (z) {
            InterpolatorC1218690hi4 interpolatorC1218690hi4 = new InterpolatorC1218690hi4(0.33f, 1.0f, 0.68f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LJIIL, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(200L);
            objectAnimatorOfFloat.setInterpolator(interpolatorC1218690hi4);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0wUh
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view = this.a.LJIIL;
                    if (view != null) {
                        ViewExtensionsKt.LJIIIIZZ(view);
                    }
                }
            });
            Intrinsics.checkNotNull(objectAnimatorOfFloat);
            animatorSet3.playTogether(LIZLLL(), objectAnimatorOfFloat);
        } else {
            animatorSet3.playTogether(LIZLLL());
        }
        TimonTransmit.android_animation_Animator_addListener(animatorSet3, new AnimatorListenerAdapter() { // from class: X.03Zu
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                function0.invoke();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                function0.invoke();
            }
        });
        this.LJIJI = animatorSet3;
        animatorSet3.start();
    }

    public static void LIZIZ(FeedC2EntryLongPressPopupWindow feedC2EntryLongPressPopupWindow, boolean z, boolean z2, Function0 function0, int i) {
        View view;
        float translationY;
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            function0 = null;
        }
        if (feedC2EntryLongPressPopupWindow.LJIJJ) {
            feedC2EntryLongPressPopupWindow.LJIJJ = false;
            Function1<? super Float, Unit> function1 = feedC2EntryLongPressPopupWindow.LJIILJJIL;
            if (function1 != null) {
                C2PopupWindowDragFrameLayout c2PopupWindowDragFrameLayout = feedC2EntryLongPressPopupWindow.LIZLLL;
                if (c2PopupWindowDragFrameLayout != null) {
                    translationY = c2PopupWindowDragFrameLayout.getTranslationY();
                } else {
                    View view2 = feedC2EntryLongPressPopupWindow.LJIIL;
                    if (view2 != null) {
                        translationY = view2.getTranslationY();
                    } else {
                        translationY = 0.0f;
                    }
                }
                function1.invoke(Float.valueOf(translationY));
            }
            if (z2) {
                if (z && (view = feedC2EntryLongPressPopupWindow.LJIIL) != null) {
                    ViewExtensionsKt.LJIIIIZZ(view);
                }
                if (function0 != null) {
                    function0.invoke();
                }
                EventBusWrapper.unregister(feedC2EntryLongPressPopupWindow);
                LIZ(feedC2EntryLongPressPopupWindow);
                return;
            }
            feedC2EntryLongPressPopupWindow.LIZJ(new ALambdaS571S0200000_46(function0, (Function0<Unit>) feedC2EntryLongPressPopupWindow, (FeedC2EntryLongPressPopupWindow) 54), z);
        }
    }
}
