package com.ss.android.ugc.aweme.bizmodule.common.moving.reminder;

import X.C0WDZ;
import X.C0WX0;
import X.C547560LSt;
import X.C828940WWz;
import X.C980850bWS;
import X.C999000bzj;
import X.C999260c09;
import X.C999310c0E;
import X.InterfaceC823860WDl;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS57S0100000_20;
import Y.ADListenerS708S0100000_20;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.PathInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.bizmodule.common.moving.reminder.MaskedFullscreenDialogFragment;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.container.full.NearbyFullScreenFragmentPanel;
import com.ss.android.ugc.aweme.fence.GuideTypeModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class MaskedFullscreenDialogFragment extends DialogFragment implements C0WDZ, C0WX0, SceneInterface {
    public static final C828940WWz Companion = new C828940WWz();
    public View actionButton;
    public View anchorView;
    public DuxImageView arrowView;
    public InterfaceC823860WDl callBack;
    public View closeBtn;
    public View container;
    public View contentContainer;
    public View diamondBg;
    public View diamondView;
    public View groupOnBtn;
    public GuideTypeModel guideModel;
    public boolean highlightContentUseScreenshot;
    public boolean isHiding;
    public boolean isShow;
    public DuxImageView lineArrowView;
    public C999310c0E mNearbySkylightViewModel;
    public View maskView;
    public C999000bzj mobData;
    public boolean showSingleCloseButton;
    public DuxTextView textView;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/bizmodule/common/moving/reminder/MaskedFullscreenDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "MaskedFullscreenDialogFragment";
    }

    /* renamed from: com.ss.android.ugc.aweme.bizmodule.common.moving.reminder.MaskedFullscreenDialogFragment$startDismissAnimation$1, reason: invalid class name */
    /* loaded from: classes50.dex */
    public static final class AnonymousClass1 extends Lambda implements Function0<Unit> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            return Unit.INSTANCE;
        }
    }

    public final boolean getHighlightContentUseScreenshot() {
        return this.highlightContentUseScreenshot;
    }

    public final C999310c0E getMNearbySkylightViewModel() {
        return this.mNearbySkylightViewModel;
    }

    public final boolean getShowSingleCloseButton() {
        return this.showSingleCloseButton;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        InterfaceC823860WDl interfaceC823860WDl = this.callBack;
        if (interfaceC823860WDl != null) {
            GuideTypeModel guideTypeModel = this.guideModel;
            if (guideTypeModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("guideModel");
                guideTypeModel = null;
            }
            interfaceC823860WDl.LIZ(guideTypeModel, 7);
        }
    }

    private final void adjustArrow() {
        if (useLineArrow()) {
            DuxImageView duxImageView = this.arrowView;
            if (duxImageView != null) {
                duxImageView.setVisibility(8);
            }
            DuxImageView duxImageView2 = this.lineArrowView;
            if (duxImageView2 != null) {
                duxImageView2.setVisibility(0);
                return;
            }
            return;
        }
        DuxImageView duxImageView3 = this.arrowView;
        if (duxImageView3 != null) {
            duxImageView3.setVisibility(0);
        }
        DuxImageView duxImageView4 = this.lineArrowView;
        if (duxImageView4 == null) {
            return;
        }
        duxImageView4.setVisibility(8);
    }

    private final void updateDiamondView() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams;
        View view = this.diamondView;
        if (view != null) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
            float f = iArr[1];
            int screenWidth = UIUtils.getScreenWidth(requireContext());
            int screenHeight = UIUtils.getScreenHeight(requireContext());
            if (screenHeight > 0 && screenWidth > 0) {
                if (this.highlightContentUseScreenshot) {
                    screenshotHighlightArea(view, iArr, screenWidth, screenHeight);
                } else {
                    cutoutHighlightArea(view, iArr, screenWidth, screenHeight);
                }
            }
            View view2 = this.diamondBg;
            if (view2 != null && (layoutParams = view2.getLayoutParams()) != null) {
                layoutParams.height = view.getHeight();
                View view3 = this.diamondBg;
                if (view3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams);
                }
            }
            View view4 = this.contentContainer;
            ViewGroup.LayoutParams layoutParams2 = null;
            if (view4 != null) {
                layoutParams2 = view4.getLayoutParams();
            }
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams.topMargin = (int) f;
                View view5 = this.contentContainer;
                if (view5 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view5, marginLayoutParams);
                }
            }
        }
    }

    private final boolean useLineArrow() {
        Integer numValueOf;
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        View view = this.diamondView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        }
        View view2 = this.anchorView;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, iArr2);
        }
        int i = iArr[1];
        int i2 = iArr2[1];
        View view3 = this.anchorView;
        if (view3 != null) {
            numValueOf = Integer.valueOf(view3.getHeight());
        } else {
            numValueOf = null;
        }
        int iLIZIZ = i2 + C547560LSt.LIZIZ(0, numValueOf);
        int i3 = i - iLIZIZ;
        if (i > 0 && iLIZIZ > 0 && i3 > DimensUtilKt.LIZIZ(26)) {
            return true;
        }
        return false;
    }

    public final void setHighlightContentUseScreenshot(boolean z) {
        this.highlightContentUseScreenshot = z;
    }

    public final void setMNearbySkylightViewModel(C999310c0E c999310c0E) {
        this.mNearbySkylightViewModel = c999310c0E;
    }

    public final void setShowSingleCloseButton(boolean z) {
        this.showSingleCloseButton = z;
    }

    public final void dismissCurrentFragment(final Function0<Unit> function0) {
        dismissAllowingStateLoss();
        ThreadUtils.LIZJ(200L, new Runnable() { // from class: X.0Jan
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
    }

    @Override // X.C0WDZ
    public boolean isGuideModelSame(GuideTypeModel guideModel) {
        Intrinsics.checkNotNullParameter(guideModel, "guideModel");
        GuideTypeModel guideTypeModel = this.guideModel;
        if (guideTypeModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guideModel");
            guideTypeModel = null;
        }
        return Intrinsics.areEqual(guideTypeModel, guideModel);
    }

    @Override // X.C0WDZ
    public void showGuide(FragmentManager fragmentM) {
        Intrinsics.checkNotNullParameter(fragmentM, "fragmentM");
        if (this.isShow) {
            return;
        }
        this.isShow = true;
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentM.beginTransaction();
        fragmentTransactionBeginTransaction.add(this, "MaskedFullscreenDialogFragment");
        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
    }

    @Override // X.C0WX0
    public void viewCreated(ViewGroup viewGroup) {
        this.container = viewGroup;
        if ((viewGroup instanceof ViewGroup) && viewGroup != null) {
            initView(viewGroup);
            updateDiamondView();
            updateGroupOnBtnParam(this.anchorView);
            adjustArrow();
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        GrouponMovingDialog grouponMovingDialog = new GrouponMovingDialog(contextRequireContext, R.style.__res_0x7f1209a0);
        grouponMovingDialog.setViewCallBack(this);
        grouponMovingDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0WDm
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                MaskedFullscreenDialogFragment maskedFullscreenDialogFragment = this.a;
                InterfaceC823860WDl interfaceC823860WDl = maskedFullscreenDialogFragment.callBack;
                if (interfaceC823860WDl != null) {
                    GuideTypeModel guideTypeModel = maskedFullscreenDialogFragment.guideModel;
                    if (guideTypeModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("guideModel");
                        guideTypeModel = null;
                    }
                    interfaceC823860WDl.LIZIZ(guideTypeModel, this.a.mobData);
                }
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(grouponMovingDialog, new ADListenerS708S0100000_20(this, 3));
        grouponMovingDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0WDa
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (i == 4) {
                    MaskedFullscreenDialogFragment maskedFullscreenDialogFragment = this.a;
                    InterfaceC823860WDl interfaceC823860WDl = maskedFullscreenDialogFragment.callBack;
                    if (interfaceC823860WDl != null) {
                        GuideTypeModel guideTypeModel = maskedFullscreenDialogFragment.guideModel;
                        if (guideTypeModel == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("guideModel");
                            guideTypeModel = null;
                        }
                        interfaceC823860WDl.LIZ(guideTypeModel, 6);
                        return true;
                    }
                    return true;
                }
                return false;
            }
        });
        return grouponMovingDialog;
    }

    private final void updateGroupOnBtnParam(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (view == null) {
            return;
        }
        int[] iArr = new int[2];
        View view2 = this.anchorView;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, iArr);
        }
        int width = iArr[0] + (view.getWidth() / 2);
        int height = iArr[1] + (view.getHeight() / 2);
        int iLIZIZ = width - (DimensUtilKt.LIZIZ(58) / 2);
        int iLIZIZ2 = height - (DimensUtilKt.LIZIZ(32) / 2);
        View view3 = this.groupOnBtn;
        ViewGroup.LayoutParams layoutParams = null;
        if (view3 != null) {
            layoutParams = view3.getLayoutParams();
        }
        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.setMarginStart(iLIZIZ);
            marginLayoutParams.topMargin = iLIZIZ2;
            View view4 = this.groupOnBtn;
            if (view4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, marginLayoutParams);
            }
        }
    }

    private final void initView(ViewGroup viewGroup) {
        boolean z;
        String tittle;
        DuxTextView duxTextView;
        MutableLiveData<NearbySettingResponse> mutableLiveData;
        NearbySettingResponse value;
        C980850bWS c980850bWS;
        Integer numLIZIZ;
        int i;
        this.groupOnBtn = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ci5);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.s8);
        this.actionButton = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            if (this.showSingleCloseButton) {
                i = 8;
            } else {
                i = 0;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        }
        this.closeBtn = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.bex);
        this.maskView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.p5w);
        this.textView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2po_res_0x7f0aba84);
        this.diamondBg = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.mvj);
        this.contentContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.pf0);
        this.arrowView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.jb1);
        this.lineArrowView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.m8l);
        View view = this.groupOnBtn;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS57S0100000_20(this, 62));
        }
        View view2 = this.contentContainer;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS57S0100000_20(this, 63));
        }
        View view3 = this.closeBtn;
        if (view3 != null) {
            buttonScale(view3, new ACListenerS57S0100000_20(this, 64));
        }
        View view4 = this.actionButton;
        if (view4 != null) {
            buttonScale(view4, new ACListenerS57S0100000_20(this, 65));
        }
        View view5 = this.maskView;
        if (view5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, new ACListenerS57S0100000_20(this, 66));
        }
        C999310c0E c999310c0E = this.mNearbySkylightViewModel;
        if (c999310c0E != null && (mutableLiveData = c999310c0E.f) != null && (value = mutableLiveData.getValue()) != null && (c980850bWS = value.diamondControlInfo) != null && (numLIZIZ = c980850bWS.LIZIZ()) != null && numLIZIZ.intValue() == 4) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            GuideTypeModel guideTypeModel = this.guideModel;
            if (guideTypeModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("guideModel");
                guideTypeModel = null;
            }
            tittle = guideTypeModel.getBannerTitle();
        } else {
            GuideTypeModel guideTypeModel2 = this.guideModel;
            if (guideTypeModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("guideModel");
                guideTypeModel2 = null;
            }
            tittle = guideTypeModel2.getTittle();
        }
        if (tittle != null && tittle.length() != 0 && tittle != null && (duxTextView = this.textView) != null) {
            duxTextView.setText(tittle);
        }
    }

    public final void buttonScale(View view, View.OnClickListener click) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(click, "click");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, click, 332));
    }

    @Override // X.C0WDZ
    public void hideGuide(Function0<Unit> function0, Integer num) {
        if (this.isHiding) {
            return;
        }
        this.isHiding = true;
        GuideTypeModel guideTypeModel = this.guideModel;
        if (guideTypeModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guideModel");
            guideTypeModel = null;
        }
        if (guideTypeModel.getGuideType() == 5) {
            dismissCurrentFragment(function0);
        } else {
            startDismissAnimation(num, new ALambdaS545S0200000_20(this, (MaskedFullscreenDialogFragment) function0, (Function0<Unit>) 34));
        }
    }

    public final void startDismissAnimation(Integer num, final Function0<Unit> onAnimationEndAction) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorAlpha2;
        MutableLiveData<C999260c09> mutableLiveData;
        NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel;
        Intrinsics.checkNotNullParameter(onAnimationEndAction, "onAnimationEndAction");
        if (num != null && num.intValue() == 1) {
            C999310c0E c999310c0E = this.mNearbySkylightViewModel;
            if (c999310c0E != null && (nearbyFullScreenFragmentPanel = c999310c0E.L0) != null) {
                nearbyFullScreenFragmentPanel.LJLLL(false);
            }
            onAnimationEndAction.invoke();
            return;
        }
        GrouponTabMovingReminder.LJIIJ = false;
        C999310c0E c999310c0E2 = this.mNearbySkylightViewModel;
        if (c999310c0E2 != null && (mutableLiveData = c999310c0E2.P0) != null) {
            mutableLiveData.setValue(new C999260c09(4, -1));
        }
        C999310c0E c999310c0E3 = this.mNearbySkylightViewModel;
        if (c999310c0E3 != null) {
            NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel2 = c999310c0E3.L0;
            if (nearbyFullScreenFragmentPanel2 != null) {
                nearbyFullScreenFragmentPanel2.Y4 = true;
            }
            NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel3 = c999310c0E3.L0;
            if (nearbyFullScreenFragmentPanel3 != null) {
                nearbyFullScreenFragmentPanel3.LJLLL(false);
            }
        }
        View view = this.closeBtn;
        if (view != null && (viewPropertyAnimatorAnimate2 = view.animate()) != null && (viewPropertyAnimatorAlpha2 = viewPropertyAnimatorAnimate2.alpha(0.0f)) != null) {
            viewPropertyAnimatorAlpha2.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f));
        }
        View view2 = this.groupOnBtn;
        if (view2 != null && (viewPropertyAnimatorAnimate = view2.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) != null) {
            viewPropertyAnimatorAlpha.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f));
        }
        View view3 = this.contentContainer;
        DuxImageView duxImageView = this.arrowView;
        View view4 = this.maskView;
        if (view3 != null && duxImageView != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view3, "scaleX", 1.0f, 0.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view3, "scaleY", 1.0f, 0.0f);
            view3.setPivotX((duxImageView.getLeft() - view3.getLeft()) + (duxImageView.getWidth() / 2.0f));
            view3.setPivotY(0.0f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(duxImageView, "scaleX", 1.0f, 0.0f);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(duxImageView, "scaleY", 1.0f, 0.0f);
            duxImageView.setPivotX(duxImageView.getWidth() / 2.0f);
            duxImageView.setPivotY(duxImageView.getHeight());
            PathInterpolator pathInterpolator = new PathInterpolator(0.8f, 0.0f, 0.2f, 1.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(480L);
            animatorSet.setInterpolator(pathInterpolator);
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view3, "alpha", 1.0f, 0.0f);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(duxImageView, "alpha", 1.0f, 0.0f);
            ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(view4, "alpha", 1.0f, 0.0f);
            PathInterpolator pathInterpolator2 = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.setDuration(240L);
            animatorSet2.setInterpolator(pathInterpolator2);
            animatorSet2.playTogether(objectAnimatorOfFloat5, objectAnimatorOfFloat6, objectAnimatorOfFloat7);
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.play(animatorSet);
            animatorSet3.play(animatorSet2).after(240L);
            animatorSet3.start();
            TimonTransmit.android_animation_Animator_addListener(animatorSet3, new AnimatorListenerAdapter() { // from class: X.03Ze
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    onAnimationEndAction.invoke();
                }
            });
        }
    }

    private final void screenshotHighlightArea(final View view, final int[] iArr, final int i, final int i2) {
        TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0LrS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Resources resources;
                if (view.getWidth() > DimensUtilKt.LIZIZ(8) * 2 && view.getHeight() > 0) {
                    if (!this.isAdded()) {
                        return;
                    }
                    Context context = this.getContext();
                    if (context != null) {
                        resources = context.getResources();
                    } else {
                        resources = null;
                    }
                    Paint paint = new Paint();
                    int[] iArr2 = iArr;
                    int i3 = iArr2[0];
                    int i4 = iArr2[1];
                    paint.setXfermode(null);
                    paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#B2000000"));
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap).drawRect(new RectF(0.0f, 0.0f, i, i2), paint);
                    View view2 = this.maskView;
                    if (view2 != null) {
                        view2.setBackground(new BitmapDrawable(resources, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
                    }
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.RGB_565);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
                    Canvas canvas = new Canvas();
                    canvas.setBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
                    view.getRootView().draw(canvas);
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(view.getWidth() - (DimensUtilKt.LIZIZ(8) * 2), view.getHeight(), Bitmap.Config.RGB_565);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3, "createBitmap(...)");
                    canvas.setBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3);
                    paint.setColor(-1);
                    RectF rectF = new RectF(0.0f, 0.0f, view.getWidth() - (DimensUtilKt.LIZIZ(8) * 2.0f), view.getHeight());
                    canvas.drawRoundRect(rectF, DimensUtilKt.LIZIZ(16), DimensUtilKt.LIZIZ(16), paint);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                    canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, new Rect(DimensUtilKt.LIZIZ(8) + i3, i4, (i3 + view.getWidth()) - DimensUtilKt.LIZIZ(8), view.getHeight() + i4), rectF, paint);
                    View view3 = this.diamondBg;
                    if (view3 != null) {
                        view3.setBackground(new BitmapDrawable(resources, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3));
                    }
                    paint.setXfermode(null);
                    return;
                }
                CrashlyticsWrapper.log("screenshot: target view is invisible");
            }
        }, 250L);
    }

    private final void cutoutHighlightArea(View view, int[] iArr, int i, int i2) {
        int i3;
        Paint paint = new Paint();
        float f = iArr[1];
        paint.setXfermode(null);
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#B2000000"));
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        RectF rectF = new RectF(0.0f, 0.0f, UIUtils.getScreenWidth(requireContext()), UIUtils.getScreenHeight(requireContext()));
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        canvas.drawRect(rectF, paint);
        float height = iArr[1] + view.getHeight();
        if (useLineArrow()) {
            i3 = 7;
        } else {
            i3 = 5;
        }
        RectF rectF2 = new RectF(iArr[0] + DimensUtilKt.LIZIZ(8), f - DimensUtilKt.LIZIZ(Integer.valueOf(i3)), (iArr[0] + view.getWidth()) - DimensUtilKt.LIZIZ(8), height);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        canvas.drawRoundRect(rectF2, DimensUtilKt.LIZIZ(16), DimensUtilKt.LIZIZ(16), paint);
        paint.setXfermode(null);
        View view2 = this.maskView;
        if (view2 != null) {
            view2.setBackground(new BitmapDrawable(requireContext().getResources(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
        }
    }
}
