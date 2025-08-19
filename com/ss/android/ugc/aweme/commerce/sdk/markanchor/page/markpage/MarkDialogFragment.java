package com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.markpage;

import X.C047S;
import X.C1030170co0;
import X.C619670OCc;
import X.InterfaceC1030240co7;
import X.InterfaceC619680OCd;
import Y.AUListenerS209S0100000_24;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatDialog;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.host.api.hybrid.IECAnnieXComponent;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.btm.BtmPointConst;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.markpage.MarkDialogFragment;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.markpage.enums.MarkDialogStatusEnum;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.markpage.view.MarkDialogFragmentLynxView;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.view.StatusView;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class MarkDialogFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C1030170co0 Companion = new Object() { // from class: X.0co0
    };
    public InterfaceC1030240co7 abilityCallback;
    public FrameLayout bottomSheet;
    public BottomSheetBehavior<FrameLayout> bottomSheetBehavior;
    public float curOffsetFactor;
    public ValueAnimator enterAnimator;
    public boolean hasShowEnterAnimation;
    public MarkDialogFragmentLynxView markDialogFragmentLynxView;
    public C619670OCc markDialogFragmentVO;
    public ValueAnimator outAnimator;
    public StatusView statusView;
    public View touchOutside;
    public final Lazy realPeekHeight$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 435));
    public final Lazy bottomAreaView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 434));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commerce/sdk/markanchor/page/markpage/MarkDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "MarkDialogFragment";
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        gc();
        super.dismiss();
    }

    private final View getBottomAreaView() {
        return (View) this.bottomAreaView$delegate.getValue();
    }

    private final int getPeekHeight() {
        return getRealPeekHeight() + getTopSearchHeight();
    }

    private final int getRealPeekHeight() {
        return ((Number) this.realPeekHeight$delegate.getValue()).intValue();
    }

    private final int getTopSearchHeight() {
        return ScreenUtils.getStatusBarHeight() + C047S.LIZ(20);
    }

    public final int getScreenHeight() {
        return ScreenUtils.getScreenHeight(getContext());
    }

    private final void gc() {
        ECLogService.INSTANCE.tag("MarkDialogFragment").d("gc gc gc");
        this.abilityCallback = null;
    }

    private final int getTouchOutSideHeight() {
        return (getScreenHeight() - getRealPeekHeight()) + C047S.LIZ(18);
    }

    public final void safeDismiss() {
        try {
            dismissAllowingStateLoss();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.markanchor.pag.markpage.MarkDialogFragment", "safdis", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final void initTouchOutside() {
        AppCompatDialog appCompatDialog;
        View viewFindViewById;
        Dialog dialog = getDialog();
        if (!(dialog instanceof BottomSheetDialog) || (appCompatDialog = (AppCompatDialog) dialog) == null || (viewFindViewById = appCompatDialog.findViewById(R.id.v9__res_0x7f0a9185)) == null) {
            return;
        }
        this.touchOutside = viewFindViewById;
        if (getContext() != null) {
            viewFindViewById.setBackgroundResource(R.drawable.__res_0x7f081134);
        }
        viewFindViewById.setAlpha(0.0f);
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = getTouchOutSideHeight();
        }
    }

    private final void startEnterAnimation() {
        ValueAnimator valueAnimator = this.enterAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(-1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(150L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS209S0100000_24(this, 21));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0dkJ
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) throws JSONException {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.sendJSEvent("popupStatusChange", MarkDialogStatusEnum.ENTER_HALF_SCREEN.getStatus());
            }
        });
        this.enterAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
    }

    private final void startOutAnimation() {
        ValueAnimator valueAnimator = this.outAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.curOffsetFactor, -1.0f);
        valueAnimatorOfFloat.setDuration(150L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS209S0100000_24(this, 22));
        this.outAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() throws JSONException {
        Context context = getContext();
        if (context != null) {
            DialogShowingManager.Companion.getInstance(context).setECAnchorPanelShowing(false);
        }
        startOutAnimation();
        sendJSEvent("pageClose", MarkDialogStatusEnum.PAGE_CLOSE.getStatus());
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        View view;
        super.onResume();
        Context context = getContext();
        if (context != null) {
            DialogShowingManager.Companion.getInstance(context).setECAnchorPanelShowing(true);
        }
        if (!this.hasShowEnterAnimation) {
            this.hasShowEnterAnimation = true;
            startEnterAnimation();
        }
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.bottomSheetBehavior;
        if (bottomSheetBehavior != null && bottomSheetBehavior.getState() == 3 && (view = getView()) != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0LOD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
                }
            });
        }
    }

    private final void initBottomSheet() {
        AppCompatDialog appCompatDialog;
        FrameLayout frameLayout;
        Dialog dialog = getDialog();
        if (!(dialog instanceof BottomSheetDialog) || (appCompatDialog = (AppCompatDialog) dialog) == null || (frameLayout = (FrameLayout) appCompatDialog.findViewById(R.id.ehu)) == null) {
            return;
        }
        this.bottomSheet = frameLayout;
        frameLayout.setBackgroundColor(0);
        final BottomSheetBehavior<FrameLayout> bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
        this.bottomSheetBehavior = bottomSheetBehaviorFrom;
        bottomSheetBehaviorFrom.setState(4);
        bottomSheetBehaviorFrom.setPeekHeight(getPeekHeight());
        bottomSheetBehaviorFrom.setSkipCollapsed(false);
        bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0dkH
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onSlide(View bottomSheet, float f) throws JSONException {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (f > 0.0f) {
                    float f2 = this.LIZ.curOffsetFactor;
                    if (f2 > f && f < 0.4f) {
                        if (bottomSheetBehaviorFrom.getState() != 4) {
                            this.LIZ.sendJSEvent("popupStatusChange", MarkDialogStatusEnum.START_FULL_TO_HALF_SCREEN.getStatus());
                            bottomSheetBehaviorFrom.setState(4);
                        }
                    } else if (f2 < f && f >= 0.4f && bottomSheetBehaviorFrom.getState() != 3) {
                        this.LIZ.sendJSEvent("popupStatusChange", MarkDialogStatusEnum.START_HALF_TO_FULL_SCREEN.getStatus());
                        bottomSheetBehaviorFrom.setState(3);
                    }
                }
                MarkDialogFragment markDialogFragment = this.LIZ;
                markDialogFragment.curOffsetFactor = f;
                markDialogFragment.onOffset(f);
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onStateChanged(View bottomSheet, int i) throws JSONException {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("MarkDialogFragment");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("newState = ");
                sb.append(i);
                sb.append(" currentOffset = ");
                sb.append(this.LIZ.curOffsetFactor);
                eCLoggerTag.d(StringBuilderCache.release(sb));
                InterfaceC1030240co7 interfaceC1030240co7 = this.LIZ.abilityCallback;
                if (interfaceC1030240co7 != null) {
                    interfaceC1030240co7.onStateChanged(i);
                }
                if (i == 4) {
                    MarkDialogFragment markDialogFragment = this.LIZ;
                    if (markDialogFragment.curOffsetFactor == 0.0f) {
                        markDialogFragment.sendJSEvent("popupStatusChange", MarkDialogStatusEnum.ENTER_HALF_SCREEN.getStatus());
                        return;
                    }
                    return;
                }
                if (i == 3) {
                    MarkDialogFragment markDialogFragment2 = this.LIZ;
                    if (markDialogFragment2.curOffsetFactor <= 0.7f) {
                        return;
                    }
                    markDialogFragment2.sendJSEvent("popupStatusChange", MarkDialogStatusEnum.ENTER_FULL_SCREEN.getStatus());
                    return;
                }
                if (i == 1) {
                    this.LIZ.sendJSEvent("popupStatusChange", MarkDialogStatusEnum.PAGE_START_DRAGGING.getStatus());
                } else {
                    if (i != 5) {
                        return;
                    }
                    this.LIZ.safeDismiss();
                }
            }
        });
        setBottomMaxHeight(getPeekHeight());
    }

    private final void initView() {
        MarkDialogFragmentLynxView markDialogFragmentLynxView;
        StatusView statusView;
        View view = getView();
        C619670OCc c619670OCc = null;
        if (view != null) {
            markDialogFragmentLynxView = (MarkDialogFragmentLynxView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qba);
        } else {
            markDialogFragmentLynxView = null;
        }
        this.markDialogFragmentLynxView = markDialogFragmentLynxView;
        View view2 = getView();
        if (view2 != null) {
            statusView = (StatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.uje);
        } else {
            statusView = null;
        }
        this.statusView = statusView;
        if (statusView != null) {
            ViewGroup.LayoutParams layoutParams = statusView.getLayoutParams();
            layoutParams.height = getPeekHeight() - getTopSearchHeight();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(statusView, layoutParams);
            ImageView imageView = new ImageView(getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new ViewGroup.LayoutParams(-1, getPeekHeight() - getTopSearchHeight()));
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            imageView.setImageResource(R.drawable.__res_0x7f081133);
            StatusView.LIZ(statusView, imageView, 6);
            statusView.setRetryAction(new ALambdaS549S0200000_24(this, statusView, 52));
        }
        MarkDialogFragmentLynxView markDialogFragmentLynxView2 = this.markDialogFragmentLynxView;
        if (markDialogFragmentLynxView2 != null) {
            C619670OCc c619670OCc2 = this.markDialogFragmentVO;
            if (c619670OCc2 != null) {
                c619670OCc2.LJI = Integer.valueOf(getPeekHeight());
                c619670OCc = c619670OCc2;
            }
            markDialogFragmentLynxView2.LIZ(c619670OCc, new InterfaceC619680OCd() { // from class: X.0dkI
                @Override // X.InterfaceC619680OCd
                public final void onFirstScreen() {
                }

                @Override // X.InterfaceC619680OCd
                public final void onClose() {
                    this.LIZ.safeDismiss();
                }

                @Override // X.InterfaceC619680OCd
                public final void onLoadFail() {
                    MarkDialogFragmentLynxView markDialogFragmentLynxView3 = this.LIZ.markDialogFragmentLynxView;
                    if (markDialogFragmentLynxView3 != null) {
                        markDialogFragmentLynxView3.setVisibility(8);
                    }
                    StatusView statusView2 = this.LIZ.statusView;
                    if (statusView2 != null) {
                        statusView2.setECStatus(2);
                    }
                }

                @Override // X.InterfaceC619680OCd
                public final void onLoadFailed() {
                    MarkDialogFragmentLynxView markDialogFragmentLynxView3 = this.LIZ.markDialogFragmentLynxView;
                    if (markDialogFragmentLynxView3 != null) {
                        markDialogFragmentLynxView3.setVisibility(8);
                    }
                    StatusView statusView2 = this.LIZ.statusView;
                    if (statusView2 != null) {
                        statusView2.setECStatus(2);
                    }
                }

                @Override // X.InterfaceC619680OCd
                public final void onLoadStart() {
                    StatusView statusView2 = this.LIZ.statusView;
                    if (statusView2 != null) {
                        statusView2.setVisibility(0);
                    }
                    StatusView statusView3 = this.LIZ.statusView;
                    if (statusView3 != null) {
                        statusView3.setECStatus(0);
                    }
                }

                @Override // X.InterfaceC619680OCd
                public final void LIZ(boolean z) {
                    StatusView statusView2 = this.LIZ.statusView;
                    if (statusView2 != null) {
                        statusView2.setVisibility(8);
                    }
                    if (z) {
                        this.LIZ.setBottomMaxHeight(-1);
                    }
                }

                @Override // X.InterfaceC619680OCd
                public final void LIZIZ(String color, boolean z) {
                    Intrinsics.checkNotNullParameter(color, "color");
                    this.LIZ.updateBottomView(color, z);
                }
            });
        }
    }

    public void setMarkDialogFragmentVO(C619670OCc c619670OCc) {
        this.markDialogFragmentVO = c619670OCc;
    }

    public void setAbilityCallback(InterfaceC1030240co7 ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.abilityCallback = ability;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.requestWindowFeature(1);
        return dialogOnCreateDialog;
    }

    public final void setBottomMaxHeight(int i) {
        ViewGroup.LayoutParams layoutParams;
        FrameLayout frameLayout = this.bottomSheet;
        if (frameLayout == null || (layoutParams = frameLayout.getLayoutParams()) == null || layoutParams.height == i) {
            return;
        }
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.bottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(4);
        }
        layoutParams.height = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String str;
        Long l;
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f1206d2);
        BtmSDKWrapper btmSDKWrapper = BtmSDKWrapper.INSTANCE;
        String btm = BtmPointConst.MARK_PAGE.getBtm();
        C619670OCc c619670OCc = this.markDialogFragmentVO;
        if (c619670OCc != null) {
            str = c619670OCc.LJ;
        } else {
            str = null;
        }
        btmSDKWrapper.registerBtmPageOnCreate(this, btm, str);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via((Fragment) this);
        BcmParams bcmParams = new BcmParams();
        C619670OCc c619670OCc2 = this.markDialogFragmentVO;
        if (c619670OCc2 != null && (l = c619670OCc2.LIZIZ) != null) {
            bcmParams.put("spu_id", l.longValue());
        }
        btmSDK.setBcmPageParams(pageFinderVia, bcmParams, false);
    }

    public final void onOffset(float f) {
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("MarkDialogFragment");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("offset = ");
        sb.append(f);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        int peekHeight = getPeekHeight() - getTopSearchHeight();
        float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(f, 0.0f);
        View view = this.touchOutside;
        if (view != null) {
            view.setAlpha(RangesKt___RangesKt.coerceAtLeast(f, 0.0f));
        }
        InterfaceC1030240co7 interfaceC1030240co7 = this.abilityCallback;
        if (interfaceC1030240co7 != null) {
            float f2 = peekHeight;
            interfaceC1030240co7.LIZ((1 + fCoerceAtMost) * f2, f2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setDimAmount(0.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 512, 512);
            window.setLayout(-1, -2);
            window.setBackgroundDrawableResource(android.R.color.transparent);
            window.setWindowAnimations(R.style.__res_0x7f1206cd);
        }
        initBottomSheet();
        initTouchOutside();
        initView();
    }

    public final void sendJSEvent(String event, String str) throws JSONException {
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("MarkDialogFragment");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendJSEvent -> status = ");
        sb.append(str);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        MarkDialogFragmentLynxView markDialogFragmentLynxView = this.markDialogFragmentLynxView;
        if (markDialogFragmentLynxView != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", str);
            Intrinsics.checkNotNullParameter(event, "event");
            IECAnnieXComponent iECAnnieXComponent = markDialogFragmentLynxView.a;
            if (iECAnnieXComponent != null) {
                iECAnnieXComponent.sendJsEvent(event, jSONObject);
            }
        }
    }

    public final void updateBottomView(String str, boolean z) {
        FrameLayout frameLayout;
        View bottomAreaView;
        try {
            Dialog dialog = getDialog();
            if (dialog == null || (frameLayout = (FrameLayout) dialog.findViewById(R.id.container)) == null || (bottomAreaView = getBottomAreaView()) == null) {
                return;
            }
            if (z) {
                if (frameLayout.indexOfChild(bottomAreaView) != -1) {
                    return;
                }
                if (str.length() != 0) {
                    bottomAreaView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                }
                frameLayout.addView(bottomAreaView);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, bottomAreaView);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.markanchor.pag.markpage.MarkDialogFragment", "updateBottomView", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0796, viewGroup, false);
    }
}
