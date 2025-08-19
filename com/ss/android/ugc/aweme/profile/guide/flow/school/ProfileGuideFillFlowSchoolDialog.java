package com.ss.android.ugc.aweme.profile.guide.flow.school;

import X.C0XH9;
import X.C1008460cEz;
import X.C1098904Bk;
import X.C1220130hkO;
import X.C1323900kRl;
import X.C1327400kXP;
import X.C1327540kXd;
import X.C1327550kXe;
import X.C1327570kXg;
import X.InterfaceC1180430giM;
import X.InterfaceC1512505pI;
import X.ViewOnClickListenerC1211104hm;
import X.ViewTreeObserverOnGlobalLayoutListenerC1186150gra;
import Y.ACallableS415S0100000_28;
import Y.AComparatorS81S0000000_28;
import Y.ASListenerS18S0100000_28;
import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.api.SchoolApiManager;
import com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog;
import com.ss.android.ugc.aweme.profile.guide.flow.FlowDialogNextButton;
import com.ss.android.ugc.aweme.profile.guide.flow.school.ProfileGuideFillFlowSchoolDialog;
import com.ss.android.ugc.aweme.profile.model.SchoolStruct;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS87S0210000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class ProfileGuideFillFlowSchoolDialog extends AbsProfileGuideFillFlowSinglePageDialog implements C0XH9<SchoolStruct.School>, TextWatcher, InterfaceC1512505pI, WeakHandler.IHandler, TextView.OnEditorActionListener {
    public static final C1327400kXP Companion = new C1327400kXP();
    public final String dialogType;
    public final Lazy mAdapter$delegate;
    public Animator mBtnDownAnimatorSet;
    public Animator mBtnUpAnimatorSet;
    public float mBtnYOffset;
    public LinearLayout mButtonContainer;
    public final int mButtonContainerHeight;
    public ImageView mClearView;
    public Animator mDialogExpandAnimSet;
    public int mDialogExpectHeight;
    public boolean mDialogInit;
    public Animator mDialogShrunkenAnimSet;
    public ViewGroup mEditInfoLayout;
    public final int mEditTextHeight;
    public DmtEditText mEditTextView;
    public DmtStatusView mEmptyStatusView;
    public ViewTreeObserverOnGlobalLayoutListenerC1186150gra mFakePopupWindow;
    public boolean mKeyBoardOpened;
    public int mKeyboardHeight;
    public FrameLayout mMaskView;
    public final WeakHandler mNearestSchoolHandler;
    public C1327540kXd mNormalSchoolDataFlag;
    public C1327550kXe mPoiSchoolDataFlag;
    public final Lazy mPresenter$delegate;
    public RecyclerView mRecyclerView;
    public FrameLayout mRecyclerViewContainer;
    public boolean mRefreshAgainFlag;
    public FrameLayout mRootLayout;
    public final int mScrollAreaHeight;
    public String mSelectedSchool;
    public final int mTitleHeight;
    public String mTypeState;

    @JvmStatic
    public static final ProfileGuideFillFlowSchoolDialog show(FragmentManager fragmentManager, Bundle bundle) {
        Companion.getClass();
        return C1327400kXP.LIZ(fragmentManager, bundle);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog, com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog
    public boolean canPass() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog, com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog, X.InterfaceC1327410kXQ
    public String getDialogTag() {
        return "ProfileGuideFillFlowSchoolDialog";
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog
    public int getSoftInputMode() {
        return 48;
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog
    public String getTitleText() {
        return "你毕业的院校是？";
    }

    @Override // X.C0XH9
    public void onLoadLatestResult(List<SchoolStruct.School> list, boolean z) {
    }

    @Override // X.C0XH9
    public void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public void showLoadLatestLoading() {
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog, com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog, X.InterfaceC1327410kXQ
    public String getDialogType() {
        return this.dialogType;
    }

    private final void clearData() {
        this.mTypeState = "default";
    }

    @Override // X.C0XH9
    public void showLoadMoreLoading() {
        getMAdapter().showLoadMoreLoading();
    }

    private final ProfileGuideFillFlowSchoolAdapter getMAdapter() {
        return (ProfileGuideFillFlowSchoolAdapter) this.mAdapter$delegate.getValue();
    }

    private final C1327570kXg getMPresenter() {
        return (C1327570kXg) this.mPresenter$delegate.getValue();
    }

    private final void showIME() {
        DmtEditText dmtEditText = this.mEditTextView;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditTextView");
            dmtEditText = null;
        }
        C1220130hkO.LJ(2, dmtEditText);
    }

    @Override // X.C0XH9
    public void showLoadEmpty() {
        requestAgainIfNeeded(new ALambdaS859S0100000_28(this, 595));
    }

    private final String getMKeyWord() {
        String string;
        DmtEditText dmtEditText = this.mEditTextView;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditTextView");
            dmtEditText = null;
        }
        Editable text = dmtEditText.getText();
        if (text == null || (string = text.toString()) == null) {
            return "";
        }
        return string;
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog
    public void disableContentView() {
        DmtEditText dmtEditText = this.mEditTextView;
        ImageView imageView = null;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditTextView");
            dmtEditText = null;
        }
        dmtEditText.setFocusable(false);
        ImageView imageView2 = this.mClearView;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mClearView");
        } else {
            imageView = imageView2;
        }
        imageView.setEnabled(false);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        ViewTreeObserverOnGlobalLayoutListenerC1186150gra viewTreeObserverOnGlobalLayoutListenerC1186150gra = this.mFakePopupWindow;
        if (viewTreeObserverOnGlobalLayoutListenerC1186150gra == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFakePopupWindow");
            viewTreeObserverOnGlobalLayoutListenerC1186150gra = null;
        }
        viewTreeObserverOnGlobalLayoutListenerC1186150gra.LIZ();
        hideIME();
        super.dismissAllowingStateLoss();
    }

    public final void hideIME() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DmtEditText dmtEditText = this.mEditTextView;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditTextView");
            dmtEditText = null;
        }
        C1220130hkO.LIZJ(activity, dmtEditText);
    }

    @Override // X.InterfaceC1512505pI
    public void loadMore() {
        getMPresenter().sendRequest(4);
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog
    public void onDialogShow() {
        super.onDialogShow();
        DmtEditText dmtEditText = this.mEditTextView;
        DmtEditText dmtEditText2 = null;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditTextView");
            dmtEditText = null;
        }
        dmtEditText.requestFocus();
        DmtEditText dmtEditText3 = this.mEditTextView;
        if (dmtEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditTextView");
        } else {
            dmtEditText2 = dmtEditText3;
        }
        C1220130hkO.LJ(1, dmtEditText2);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        final FragmentActivity activity = getActivity();
        if (activity != null) {
            DmtEditText dmtEditText = this.mEditTextView;
            if (dmtEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditTextView");
                dmtEditText = null;
            }
            TimonTransmit.android_view_View_postDelayed(dmtEditText, new Runnable() { // from class: X.0kXf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!activity.isFinishing()) {
                        this.hideIME();
                    }
                }
            }, 200L);
        }
    }

    @Override // X.C0XH9
    public void showLoading() {
        if (StringsKt__StringsKt.isBlank(getMKeyWord())) {
            DmtStatusView dmtStatusView = this.mEmptyStatusView;
            if (dmtStatusView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEmptyStatusView");
                dmtStatusView = null;
            }
            dmtStatusView.showLoading();
        }
    }

    private final void initFakePopUpWindow() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        FrameLayout frameLayout = this.mRootLayout;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootLayout");
            frameLayout = null;
        }
        ViewTreeObserverOnGlobalLayoutListenerC1186150gra viewTreeObserverOnGlobalLayoutListenerC1186150gra = new ViewTreeObserverOnGlobalLayoutListenerC1186150gra(context, frameLayout);
        viewTreeObserverOnGlobalLayoutListenerC1186150gra.h = new InterfaceC1180430giM() { // from class: X.0kXc
            @Override // X.InterfaceC1180430giM
            public final void onClosed() {
                ProfileGuideFillFlowSchoolDialog profileGuideFillFlowSchoolDialog = this.LIZ;
                profileGuideFillFlowSchoolDialog.mKeyBoardOpened = false;
                profileGuideFillFlowSchoolDialog.playBtnDownAnimSet();
                this.LIZ.changeStatusViewHeight(false);
            }

            @Override // X.InterfaceC1180430giM
            public final void onOpened(int i) {
                ProfileGuideFillFlowSchoolDialog profileGuideFillFlowSchoolDialog = this.LIZ;
                profileGuideFillFlowSchoolDialog.mKeyBoardOpened = true;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initFakePopUpWindow: keyboardHeight=");
                sb.append(i);
                profileGuideFillFlowSchoolDialog.log(StringBuilderCache.release(sb));
                ProfileGuideFillFlowSchoolDialog profileGuideFillFlowSchoolDialog2 = this.LIZ;
                profileGuideFillFlowSchoolDialog2.mKeyboardHeight = i;
                LinearLayout linearLayout = profileGuideFillFlowSchoolDialog2.mButtonContainer;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mButtonContainer");
                    linearLayout = null;
                }
                profileGuideFillFlowSchoolDialog2.mBtnYOffset = -(linearLayout.getMeasuredHeight() + i);
                this.LIZ.playBtnUpAnimSet();
                ProfileGuideFillFlowSchoolDialog profileGuideFillFlowSchoolDialog3 = this.LIZ;
                if (profileGuideFillFlowSchoolDialog3.mDialogExpectHeight == 0) {
                    profileGuideFillFlowSchoolDialog3.mDialogExpectHeight = profileGuideFillFlowSchoolDialog3.mButtonContainerHeight + profileGuideFillFlowSchoolDialog3.mScrollAreaHeight + profileGuideFillFlowSchoolDialog3.mEditTextHeight + profileGuideFillFlowSchoolDialog3.mTitleHeight + i;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("initFakePopUpWindow: mButtonContainerHeight=");
                    sb2.append(this.LIZ.mButtonContainerHeight);
                    sb2.append(", mScrollAreaHeight=");
                    sb2.append(this.LIZ.mScrollAreaHeight);
                    sb2.append(", mEditTextHeight=");
                    sb2.append(this.LIZ.mEditTextHeight);
                    sb2.append(", mTitleHeight=");
                    sb2.append(this.LIZ.mTitleHeight);
                    sb2.append(", keyboardHeight=");
                    sb2.append(i);
                    profileGuideFillFlowSchoolDialog3.log(StringBuilderCache.release(sb2));
                    this.LIZ.expendDialogIfNeeded();
                }
                this.LIZ.changeStatusViewHeight(true);
            }
        };
        this.mFakePopupWindow = viewTreeObserverOnGlobalLayoutListenerC1186150gra;
        viewTreeObserverOnGlobalLayoutListenerC1186150gra.LIZIZ();
    }

    public ProfileGuideFillFlowSchoolDialog() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.mAdapter$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 593));
        this.mPresenter$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 594));
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "ProfileGuideFillFlowSchoolDialog_<init>_mNearestSchoolHandler");
        this.mNearestSchoolHandler = weakHandler;
        this.mTypeState = "default";
        this.mSelectedSchool = "";
        this.mButtonContainerHeight = (int) UIUtils.dip2Px(76.0f);
        this.mScrollAreaHeight = (int) UIUtils.dip2Px(98.0f);
        this.mEditTextHeight = (int) UIUtils.dip2Px(51.0f);
        this.mTitleHeight = (int) UIUtils.dip2Px(52.0f);
        this.dialogType = "school";
    }

    private final void playDialogExpandAnimSet() {
        Animator animator = this.mDialogExpandAnimSet;
        if (animator != null && (animator.isStarted() || animator.isRunning())) {
            return;
        }
        Animator animator2 = this.mDialogShrunkenAnimSet;
        if (animator2 != null && (animator2.isStarted() || animator2.isRunning())) {
            animator2.cancel();
        }
        AnimatorSet animatorSet = new AnimatorSet();
        Animator[] animatorArr = new Animator[4];
        animatorArr[0] = createDialogHeightAnim(false);
        FrameLayout frameLayout = this.mRecyclerViewContainer;
        ViewGroup viewGroup = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerViewContainer");
            frameLayout = null;
        }
        animatorArr[1] = createViewAlphaAnim(frameLayout, false, true);
        FrameLayout frameLayout2 = this.mMaskView;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMaskView");
            frameLayout2 = null;
        }
        animatorArr[2] = createViewAlphaAnim(frameLayout2, false, true);
        ViewGroup viewGroup2 = this.mEditInfoLayout;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditInfoLayout");
        } else {
            viewGroup = viewGroup2;
        }
        animatorArr[3] = createViewAlphaAnim(viewGroup, true, true);
        animatorSet.playTogether(animatorArr);
        animatorSet.setDuration(200L);
        this.mDialogExpandAnimSet = animatorSet;
        animatorSet.start();
    }

    private final void playDialogShrunkenAnimSet() {
        Animator animator = this.mDialogShrunkenAnimSet;
        if (animator != null && (animator.isStarted() || animator.isRunning())) {
            return;
        }
        Animator animator2 = this.mDialogExpandAnimSet;
        if (animator2 != null && (animator2.isStarted() || animator2.isRunning())) {
            animator2.cancel();
        }
        AnimatorSet animatorSet = new AnimatorSet();
        Animator[] animatorArr = new Animator[4];
        animatorArr[0] = createDialogHeightAnim(true);
        FrameLayout frameLayout = this.mRecyclerViewContainer;
        ViewGroup viewGroup = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerViewContainer");
            frameLayout = null;
        }
        animatorArr[1] = createViewAlphaAnim(frameLayout, true, true);
        FrameLayout frameLayout2 = this.mMaskView;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMaskView");
            frameLayout2 = null;
        }
        animatorArr[2] = createViewAlphaAnim(frameLayout2, true, true);
        ViewGroup viewGroup2 = this.mEditInfoLayout;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditInfoLayout");
        } else {
            viewGroup = viewGroup2;
        }
        animatorArr[3] = createViewAlphaAnim(viewGroup, false, true);
        animatorSet.playTogether(animatorArr);
        animatorSet.setDuration(200L);
        this.mDialogShrunkenAnimSet = animatorSet;
        animatorSet.start();
    }

    public final void expendDialogIfNeeded() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("expendDialogIfNeeded: mDialogExpectHeight=");
        sb.append(this.mDialogExpectHeight);
        log(StringBuilderCache.release(sb));
        if (this.mDialogExpectHeight == 0) {
            return;
        }
        FrameLayout frameLayout = this.mRootLayout;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootLayout");
            frameLayout = null;
        }
        int measuredHeight = frameLayout.getMeasuredHeight();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("expendDialogIfNeeded: measureHeight=");
        sb2.append(measuredHeight);
        log(StringBuilderCache.release(sb2));
        int i = this.mDialogExpectHeight;
        if (measuredHeight < i) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(measuredHeight, i);
            valueAnimatorOfInt.setDuration(100L);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(this, 152));
            valueAnimatorOfInt.start();
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog
    public void onNextBtnClick() {
        if (Intrinsics.areEqual(this.mTypeState, "default")) {
            dismiss("click_next");
            return;
        }
        String str = this.mSelectedSchool;
        if (Intrinsics.areEqual(str, getCurrentUser().schoolName)) {
            dismiss("click_next");
        } else {
            onLoading();
            getUserPresenter().updateSchool(str, getCurrentUser().getCollegeName(), getCurrentUser().getEnrollYear(), getCurrentUser().getEducation(), getCurrentUser().getSchoolInfoShowRange());
        }
    }

    private final void refresh() {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refresh(): mPresenter.isLoading()=");
        sb.append(getMPresenter().isLoading());
        sb.append(", mKeyWord=");
        sb.append(getMKeyWord());
        log(StringBuilderCache.release(sb));
        if (getMPresenter().isLoading()) {
            this.mRefreshAgainFlag = true;
            return;
        }
        if (getMKeyWord().length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.mNormalSchoolDataFlag = null;
            SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
            if (companion.isLocationPermissionsGranted()) {
                WeakHandler weakHandler = this.mNearestSchoolHandler;
                Boolean boolValueOf = Boolean.valueOf(companion.isLocationEnabled());
                SchoolApiManager.SchoolApi schoolApi = SchoolApiManager.LIZ;
                C1008460cEz.LIZIZ().LIZ(weakHandler, new ACallableS415S0100000_28(boolValueOf, 21), 1);
            } else {
                this.mPoiSchoolDataFlag = new C1327550kXe();
            }
            getMPresenter().sendRequest(1, getMKeyWord());
            return;
        }
        getMPresenter().sendRequest(1, getMKeyWord());
        this.mNormalSchoolDataFlag = null;
        this.mPoiSchoolDataFlag = new C1327550kXe();
    }

    public final void playBtnDownAnimSet() {
        Animator animator = this.mBtnDownAnimatorSet;
        if (animator != null && (animator.isStarted() || animator.isRunning())) {
            return;
        }
        Animator animator2 = this.mBtnUpAnimatorSet;
        if (animator2 != null && (animator2.isStarted() || animator2.isRunning())) {
            animator2.cancel();
        }
        AnimatorSet animatorSet = new AnimatorSet();
        Animator[] animatorArr = new Animator[2];
        AnimatorSet animatorSet2 = new AnimatorSet();
        Animator[] animatorArr2 = new Animator[3];
        LinearLayout linearLayout = this.mButtonContainer;
        FrameLayout frameLayout = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mButtonContainer");
            linearLayout = null;
        }
        animatorArr2[0] = createTranslateYAnim(linearLayout, false);
        FrameLayout frameLayout2 = this.mMaskView;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMaskView");
            frameLayout2 = null;
        }
        animatorArr2[1] = createTranslateYAnim(frameLayout2, false);
        animatorArr2[2] = getListStatusViewAnim(false);
        animatorSet2.playTogether(animatorArr2);
        animatorSet2.setDuration(200L);
        animatorArr[0] = animatorSet2;
        AnimatorSet animatorSet3 = new AnimatorSet();
        Animator[] animatorArr3 = new Animator[2];
        LinearLayout linearLayout2 = this.mButtonContainer;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mButtonContainer");
            linearLayout2 = null;
        }
        animatorArr3[0] = createViewAlphaAnim(linearLayout2, true, false);
        FrameLayout frameLayout3 = this.mMaskView;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMaskView");
        } else {
            frameLayout = frameLayout3;
        }
        animatorArr3[1] = createViewAlphaAnim(frameLayout, true, false);
        animatorSet3.playTogether(animatorArr3);
        animatorSet3.setDuration(130L);
        animatorArr[1] = animatorSet3;
        animatorSet.playTogether(animatorArr);
        this.mBtnDownAnimatorSet = animatorSet;
        animatorSet.start();
    }

    public final void playBtnUpAnimSet() {
        Animator animator = this.mBtnUpAnimatorSet;
        if (animator != null && (animator.isStarted() || animator.isRunning())) {
            return;
        }
        Animator animator2 = this.mBtnDownAnimatorSet;
        if (animator2 != null && (animator2.isStarted() || animator2.isRunning())) {
            animator2.cancel();
        }
        AnimatorSet animatorSet = new AnimatorSet();
        Animator[] animatorArr = new Animator[2];
        AnimatorSet animatorSet2 = new AnimatorSet();
        Animator[] animatorArr2 = new Animator[3];
        LinearLayout linearLayout = this.mButtonContainer;
        FrameLayout frameLayout = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mButtonContainer");
            linearLayout = null;
        }
        animatorArr2[0] = createTranslateYAnim(linearLayout, true);
        FrameLayout frameLayout2 = this.mMaskView;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMaskView");
            frameLayout2 = null;
        }
        animatorArr2[1] = createTranslateYAnim(frameLayout2, true);
        animatorArr2[2] = getListStatusViewAnim(true);
        animatorSet2.playTogether(animatorArr2);
        animatorSet2.setDuration(200L);
        animatorArr[0] = animatorSet2;
        AnimatorSet animatorSet3 = new AnimatorSet();
        Animator[] animatorArr3 = new Animator[2];
        LinearLayout linearLayout2 = this.mButtonContainer;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mButtonContainer");
            linearLayout2 = null;
        }
        animatorArr3[0] = createViewAlphaAnim(linearLayout2, false, false);
        FrameLayout frameLayout3 = this.mMaskView;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMaskView");
        } else {
            frameLayout = frameLayout3;
        }
        animatorArr3[1] = createViewAlphaAnim(frameLayout, false, false);
        animatorSet3.playTogether(animatorArr3);
        animatorSet3.setDuration(130L);
        animatorArr[1] = animatorSet3;
        animatorSet.playTogether(animatorArr);
        this.mBtnUpAnimatorSet = animatorSet;
        animatorSet.start();
    }

    @Override // X.C0XH9
    public void showLoadMoreError(Exception exc) {
        getMAdapter().LLLLLLZZ();
    }

    @Override // X.C0XH9
    public void showLoadError(Exception exc) {
        requestAgainIfNeeded(new ALambdaS859S0100000_28(this, 596));
    }

    private final void initEditText(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.edit_text);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DmtEditText dmtEditText = (DmtEditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.mEditTextView = dmtEditText;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditTextView");
            dmtEditText = null;
        }
        dmtEditText.addTextChangedListener(this);
        dmtEditText.setOnEditorActionListener(this);
    }

    private final void requestAgainIfNeeded(Function0<Unit> function0) {
        function0.invoke();
        if (this.mRefreshAgainFlag) {
            this.mRefreshAgainFlag = false;
            log("requestAgainIfNeeded: refresh again");
            refresh();
        }
    }

    private final void updateClearViewState(String str) {
        ImageView imageView = this.mClearView;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mClearView");
            imageView = null;
        }
        ViewExtentionKt.LIZIZ(imageView, !StringsKt__StringsKt.isBlank(str));
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog
    public void enableContentView(boolean z) {
        if (!z) {
            DmtEditText dmtEditText = this.mEditTextView;
            ImageView imageView = null;
            if (dmtEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditTextView");
                dmtEditText = null;
            }
            dmtEditText.setFocusableInTouchMode(true);
            ImageView imageView2 = this.mClearView;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mClearView");
            } else {
                imageView = imageView2;
            }
            imageView.setEnabled(true);
        }
    }

    public final void log(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dialogType=");
        sb.append(getDialogType());
        sb.append(", ");
        sb.append(str);
        C1323900kRl.LIZ(StringBuilderCache.release(sb));
    }

    private final Animator createDialogHeightAnim(boolean z) {
        int i;
        int i2 = this.mDialogExpectHeight;
        int iLIZIZ = i2 - C1098904Bk.LIZIZ(67);
        if (z) {
            i = i2;
            i2 = iLIZIZ;
        } else {
            i = iLIZIZ;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(this, 151));
        return valueAnimatorOfInt;
    }

    private final Animator getListStatusViewAnim(boolean z) {
        int i;
        DmtStatusView dmtStatusView = this.mEmptyStatusView;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEmptyStatusView");
            dmtStatusView = null;
        }
        int measuredHeight = dmtStatusView.getMeasuredHeight();
        if (z) {
            i = this.mScrollAreaHeight;
        } else {
            i = (this.mDialogExpectHeight - this.mTitleHeight) - this.mEditTextHeight;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(measuredHeight, i);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(this, 153));
        return valueAnimatorOfInt;
    }

    private final void initClear(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dur);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.mClearView = imageView;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mClearView");
            imageView = null;
        }
        ViewExtensionFunctionsKt.onDebounceClick(500L, imageView, new ALambdaS912S0100000_28(this, 344));
    }

    private final void initRecyclerView(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.recycler_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.mRecyclerView = recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new WrapLinearLayoutManager(recyclerView.getContext()));
        recyclerView.setAdapter(getMAdapter());
        recyclerView.addOnScrollListener(new ASListenerS18S0100000_28(this, 6));
    }

    private final void updateNextBtnState(String str) {
        if (StringsKt__StringsKt.isBlank(str)) {
            FlowDialogNextButton nextBtn = getNextBtn();
            if (nextBtn != null) {
                nextBtn.setEnable(true);
                return;
            }
            return;
        }
        FlowDialogNextButton nextBtn2 = getNextBtn();
        if (nextBtn2 == null) {
            return;
        }
        nextBtn2.setEnable(Intrinsics.areEqual(this.mTypeState, "school_selected"));
    }

    public final void changeStatusViewHeight(boolean z) {
        ViewGroup.LayoutParams layoutParams;
        int i;
        DmtStatusView statusView = getStatusView();
        if (statusView != null) {
            layoutParams = statusView.getLayoutParams();
            if (layoutParams != null) {
                if (z) {
                    i = this.mDialogExpectHeight - this.mKeyboardHeight;
                } else {
                    i = -1;
                }
                layoutParams.height = i;
            }
        } else {
            layoutParams = null;
        }
        DmtStatusView statusView2 = getStatusView();
        if (statusView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(statusView2, layoutParams);
        }
    }

    public final void onClickItem(String str) {
        this.mTypeState = "school_selected";
        this.mSelectedSchool = str;
        DmtEditText dmtEditText = this.mEditTextView;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditTextView");
            dmtEditText = null;
        }
        dmtEditText.setText(str);
        FlowDialogNextButton nextBtn = getNextBtn();
        if (nextBtn != null) {
            nextBtn.setEnable(true);
        }
        playDialogShrunkenAnimSet();
        if (!this.mKeyBoardOpened) {
            showIME();
        }
    }

    private final void initEmptyStatusView(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hoy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DmtStatusView dmtStatusView = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.mEmptyStatusView = dmtStatusView;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEmptyStatusView");
            dmtStatusView = null;
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.useDefaultLoadingView();
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        builder.title(R.string.__res_0x7f11b499);
        builder.desc(R.string.__res_0x7f11b49a);
        builderCreateDefaultBuilder.setEmptyViewStatus(builder.build());
        ViewOnClickListenerC1211104hm viewOnClickListenerC1211104hm = new View.OnClickListener() { // from class: X.04hm
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1211104hm.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1211104hm viewOnClickListenerC1211104hm2, View view2) {
                String simpleName;
                viewOnClickListenerC1211104hm2.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1211104hm2.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.gu.flo.sch.ProfileGuideFillFlowSchoolDialog$initEmptyStatusView$1", "com_ss_android_ugc_aweme_profile_guide_flow_school_ProfileGuideFillFlowSchoolDialog$initEmptyStatusView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        builderCreateDefaultBuilder.getClass();
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(builderCreateDefaultBuilder.LIZ);
        builder2.title(R.string.__res_0x7f116ec9);
        builder2.desc(R.string.__res_0x7f116eca);
        builderCreateDefaultBuilder.setErrorViewStatus(builder2.build());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(builderCreateDefaultBuilder.LIZLLL, viewOnClickListenerC1211104hm);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        String string;
        log("afterTextChanged");
        if (editable == null || (string = editable.toString()) == null) {
            string = "";
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "\n", false, 2, (Object) null)) {
            toast(R.string.__res_0x7f116341);
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) string, "\n", 0, false, 6, (Object) null);
            Intrinsics.checkNotNull(editable);
            editable.replace(iIndexOf$default, iIndexOf$default + 1, "");
        }
        if (Intrinsics.areEqual(this.mTypeState, "school_selected")) {
            if (!Intrinsics.areEqual(string, this.mSelectedSchool)) {
                this.mTypeState = "default";
                refresh();
                playDialogExpandAnimSet();
            } else if (editable != null) {
                Selection.setSelection(editable, editable.length());
            }
        } else {
            refresh();
        }
        updateClearViewState(string);
        updateNextBtnState(string);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        if (message == null || message.what != 1) {
            return;
        }
        Object obj = message.obj;
        C1327550kXe c1327550kXe = new C1327550kXe();
        if (obj instanceof SchoolStruct) {
            c1327550kXe.LIZIZ = true;
            List<SchoolStruct.School> listLJJLIIIJLJLI = ((SchoolStruct) obj).LJJLIIIJLJLI();
            if (listLJJLIIIJLJLI == null) {
                listLJJLIIIJLJLI = CollectionsKt__CollectionsKt.emptyList();
            }
            Iterator<T> it = listLJJLIIIJLJLI.iterator();
            while (it.hasNext()) {
                ((SchoolStruct.School) it.next()).LIZJ();
            }
            ((ArrayList) c1327550kXe.LIZ).addAll(listLJJLIIIJLJLI);
        } else {
            c1327550kXe.LIZIZ = false;
        }
        this.mPoiSchoolDataFlag = c1327550kXe;
        C1327540kXd c1327540kXd = this.mNormalSchoolDataFlag;
        if (c1327540kXd != null) {
            handleRefreshData(c1327550kXe, c1327540kXd);
        }
    }

    @Override // X.C0XH9
    public void onRefreshResult(List<SchoolStruct.School> list, boolean z) {
        requestAgainIfNeeded(new ALambdaS87S0210000_28(this, (ProfileGuideFillFlowSchoolDialog) list, (List<SchoolStruct.School>) z, true));
    }

    private final Animator createTranslateYAnim(View view, boolean z) {
        float f;
        float translationY = view.getTranslationY();
        if (z) {
            f = this.mBtnYOffset;
        } else {
            f = 0.0f;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", translationY, f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
        return objectAnimatorOfFloat;
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog
    public View getContentView(LayoutInflater inflater, ViewGroup container) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2ad7, container, false);
    }

    private final boolean beyondMaxLength(EditText editText, int i) {
        Editable text = editText.getText();
        if (text.length() <= i) {
            return false;
        }
        toast(R.string.__res_0x7f110d33);
        int selectionEnd = Selection.getSelectionEnd(text);
        editText.setText(text.subSequence(0, i));
        Editable text2 = editText.getText();
        if (selectionEnd > text2.length()) {
            selectionEnd = text2.length();
        }
        Selection.setSelection(text2, selectionEnd);
        return true;
    }

    @Override // X.C0XH9
    public void onLoadMoreResult(List<SchoolStruct.School> list, boolean z) {
        List<SchoolStruct.School> listEmptyList;
        C1327540kXd c1327540kXd = new C1327540kXd();
        List<SchoolStruct.School> list2 = c1327540kXd.LIZ;
        if (list != null) {
            listEmptyList = list;
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ((ArrayList) list2).addAll(listEmptyList);
        boolean z2 = false;
        if (z && list != null && !list.isEmpty()) {
            z2 = true;
        }
        c1327540kXd.LIZJ = z2;
        this.mNormalSchoolDataFlag = c1327540kXd;
        C1327550kXe c1327550kXe = this.mPoiSchoolDataFlag;
        if (c1327550kXe != null) {
            handleRefreshData(c1327550kXe, c1327540kXd);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog, com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k46);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.mRootLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bpb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.mButtonContainer = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        initEditText(view);
        initClear(view);
        initRecyclerView(view);
        initEmptyStatusView(view);
        initFakePopUpWindow();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p5w);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.mMaskView = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hf_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.mEditInfoLayout = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vqu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.mRecyclerViewContainer = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        if (!this.mDialogInit) {
            this.mDialogInit = true;
            refresh();
        }
        clearData();
    }

    public final void handleRefreshData(C1327550kXe c1327550kXe, C1327540kXd c1327540kXd) {
        DmtStatusView dmtStatusView = null;
        if (!c1327550kXe.LIZIZ && !c1327540kXd.LIZIZ) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                recyclerView = null;
            }
            recyclerView.setVisibility(8);
            DmtStatusView dmtStatusView2 = this.mEmptyStatusView;
            if (dmtStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEmptyStatusView");
            } else {
                dmtStatusView = dmtStatusView2;
            }
            dmtStatusView.showError();
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(c1327550kXe.LIZ);
        arrayList.addAll(c1327540kXd.LIZ);
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS81S0000000_28(5));
        }
        if (arrayList.isEmpty()) {
            RecyclerView recyclerView2 = this.mRecyclerView;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                recyclerView2 = null;
            }
            recyclerView2.setVisibility(8);
            DmtStatusView dmtStatusView3 = this.mEmptyStatusView;
            if (dmtStatusView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEmptyStatusView");
            } else {
                dmtStatusView = dmtStatusView3;
            }
            dmtStatusView.showEmpty();
            return;
        }
        RecyclerView recyclerView3 = this.mRecyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView3 = null;
        }
        int i = 0;
        recyclerView3.setVisibility(0);
        DmtStatusView dmtStatusView4 = this.mEmptyStatusView;
        if (dmtStatusView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEmptyStatusView");
        } else {
            dmtStatusView = dmtStatusView4;
        }
        dmtStatusView.reset();
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (!((SchoolStruct.School) it.next()).LIZIZ()) {
                if (i > 0) {
                    arrayList.add(i, new SchoolStruct.School() { // from class: X.0kXh
                    });
                }
            } else {
                i++;
            }
        }
        ProfileGuideFillFlowSchoolAdapter mAdapter = getMAdapter();
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (hashSet.add(((SchoolStruct.School) next).LIZ())) {
                arrayList2.add(next);
            }
        }
        mAdapter.setData(arrayList);
        if (c1327540kXd.LIZJ) {
            mAdapter.resetLoadMoreState();
        } else {
            mAdapter.LLLLLLLLLL();
        }
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (3 == i) {
            hideIME();
            refresh();
            return false;
        }
        return false;
    }

    private final Animator createViewAlphaAnim(final View view, final boolean z, final boolean z2) {
        float f;
        float alpha = view.getAlpha();
        if (!z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", alpha, f);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.04XL
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (z2) {
                    if (z) {
                        view.setVisibility(8);
                    } else {
                        view.setVisibility(0);
                    }
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (z2 && !z) {
                    view.setVisibility(0);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "apply(...)");
        return objectAnimatorOfFloat;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        DmtEditText dmtEditText = this.mEditTextView;
        DmtEditText dmtEditText2 = null;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditTextView");
            dmtEditText = null;
        }
        if (!beyondMaxLength(dmtEditText, 20) && i3 == 1 && !TextUtils.isEmpty(charSequence) && '\n' == String.valueOf(charSequence).charAt(i)) {
            toast(R.string.__res_0x7f116341);
            DmtEditText dmtEditText3 = this.mEditTextView;
            if (dmtEditText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditTextView");
            } else {
                dmtEditText2 = dmtEditText3;
            }
            dmtEditText2.getEditableText().delete(i, i + 1);
        }
    }
}
