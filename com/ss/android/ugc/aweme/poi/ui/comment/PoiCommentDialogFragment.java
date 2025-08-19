package com.ss.android.ugc.aweme.poi.ui.comment;

import X.C13428057f;
import X.C1376405Kd;
import X.C1492305m2;
import X.C1492905m8;
import X.C1493205mB;
import X.C1493305mC;
import X.C1493805mH;
import X.C1494105mK;
import X.C1690690tzM;
import X.InterfaceC1376605Kf;
import X.InterfaceC1493605mF;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS142S0100000_2;
import Y.AObjectS64S0200000_2;
import Y.ATListenerS613S0100000_2;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.CheckedTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.commerce.base.util.KeyboardUtil;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.newfollow.ui.AutoWarpView;
import com.ss.android.ugc.aweme.poi.bean.CouponDesc;
import com.ss.android.ugc.aweme.poi.bean.ExpGroupPair;
import com.ss.android.ugc.aweme.poi.bean.PoiCommentData;
import com.ss.android.ugc.aweme.poi.bean.PoiCommentGetResponse;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.PoiTagRateGradeStruct;
import com.ss.android.ugc.aweme.poi.ui.comment.PoiCommentDialogFragment;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS527S0200000_2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public final class PoiCommentDialogFragment extends BottomSheetDialogFragment implements SceneInterface {
    public FrameLayout bottomSheet;
    public CommentGradeAutoWarpAdapter commentGradeAutoWarpAdapter;
    public C1493805mH keyboardMonitor;
    public boolean mIsHitExp;
    public boolean mIsKeyboardShow;
    public boolean mIsShowToastTextInputNum;
    public boolean mNeedResumeVideo;
    public ObjectAnimator mNoticeSelectGradeAnimator;
    public IPlayerManager mPlayerManager;
    public PoiCommentData mPoiCommentData;
    public boolean mStyleMode;
    public boolean mSubtitleMode;
    public ArrayList<String> mSubtitles;
    public int mTextInputSize;
    public View root;
    public C1494105mK viewModel;
    public static final C1493305mC Companion = new Object() { // from class: X.05mC
    };
    public static final int SUBTITLE_ITEM_GAP = UnitUtils.dp2px(8.0d);
    public static final int PADDING_TOP_EXP_2 = UnitUtils.dp2px(30.0d);
    public static final int SPACE_PLACE_HOLDER = UnitUtils.dp2px(12.0d);
    public static final int EDIT_TEXT_HEIGHT_EXP_1 = UnitUtils.dp2px(128.0d);
    public static final int EDIT_TEXT_HEIGHT_EXP_2 = UnitUtils.dp2px(150.0d);
    public static final int AUTO_WRAP_SPACE_HORI_MIN = UnitUtils.dp2px(8.0d);
    public static final int DIALOG_REMAIN_SPACE_HEIGHT_MIN = UnitUtils.dp2px(80.0d);
    public static final float GRADE_NOTICE_ANIMATION_DISTANCE = UnitUtils.dp2px(10.0d) * 1.0f;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public boolean mMotivationIsNormal = true;
    public boolean mDefaultLandingPraise = true;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/poi/ui/comment/PoiCommentDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PoiCommentDialogFragment";
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        tryPauseVideo();
    }

    public final View getRoot() {
        View view = this.root;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("root");
        return null;
    }

    public final int getSpaceBottomAdditionHeight() {
        if (!isSubtitleCanShow()) {
            return SPACE_PLACE_HOLDER;
        }
        return 0;
    }

    private final int getSubmitContainerHeight() {
        if (_$_findCachedViewById(R.id.zea).getVisibility() == 0) {
            return _$_findCachedViewById(R.id.zea).getHeight();
        }
        return 0;
    }

    private final void initBgExp2Top() {
        _$_findCachedViewById(R.id.bxn).setVisibility(0);
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.05mQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C534830KrW.LIZ(this.a.getContext(), C537080Kv9.LIZ("poi_ucg_rate_top_background@3x.png"), this.a._$_findCachedViewById(R.id.bxn));
            }
        });
    }

    private final void initBgExp2TopMask() {
        _$_findCachedViewById(R.id.bxo).setVisibility(0);
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.05mR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C534830KrW.LIZ(this.a.getContext(), C537080Kv9.LIZ("bg_rate_card_top_mask.png"), this.a._$_findCachedViewById(R.id.bxo));
            }
        });
    }

    private final boolean isSubtitleCanShow() {
        ArrayList<String> arrayList;
        if (!this.mSubtitleMode || (arrayList = this.mSubtitles) == null || arrayList.isEmpty()) {
            return false;
        }
        return true;
    }

    private final void recoverVideoPlayStatus() {
        IPlayerManager iPlayerManager;
        IPlayerManager iPlayerManager2;
        if (this.mNeedResumeVideo && (iPlayerManager = this.mPlayerManager) != null && !iPlayerManager.isPlaying() && !AppMonitor.INSTANCE.isAppBackground() && (iPlayerManager2 = this.mPlayerManager) != null) {
            iPlayerManager2.resumePlay();
        }
    }

    private final void tryPauseVideo() {
        IPlayerManager iPlayerManager = this.mPlayerManager;
        if ((iPlayerManager != null && iPlayerManager.isPlaying()) || this.mNeedResumeVideo) {
            IPlayerManager iPlayerManager2 = this.mPlayerManager;
            if (iPlayerManager2 != null) {
                iPlayerManager2.LJIIIZ();
            }
            this.mNeedResumeVideo = true;
        }
    }

    public final int calculateFixedSpace() {
        return _$_findCachedViewById(R.id.t63).getHeight() + getSubmitContainerHeight() + getSubtitleHeight() + getSpaceBottomAdditionHeight();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        Window window;
        KeyboardUtil keyboardUtil = KeyboardUtil.INSTANCE;
        Dialog dialog = getDialog();
        if (dialog != null) {
            window = dialog.getWindow();
        } else {
            window = null;
        }
        keyboardUtil.LIZIZ(window);
        super.dismiss();
    }

    public final int getPredictCommentHeight() {
        int subtitleHeight;
        int height = _$_findCachedViewById(R.id.ece).getHeight();
        if (isSubtitleCanShow()) {
            subtitleHeight = getSubtitleHeight() - SPACE_PLACE_HOLDER;
        } else {
            subtitleHeight = 0;
        }
        return height + subtitleHeight;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        C1493805mH c1493805mH = this.keyboardMonitor;
        if (c1493805mH != null) {
            c1493805mH.onDestroy();
        }
        recoverVideoPlayStatus();
        _$_clearFindViewByIdCache();
    }

    private final int getSubtitleHeight() {
        if (isSubtitleCanShow()) {
            return ((int) getResources().getDimension(R.dimen.__res_0x7f07093c)) + ((int) getResources().getDimension(R.dimen.__res_0x7f07093d));
        }
        return 0;
    }

    private final void initFlag() {
        Window window;
        Window window2;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Dialog dialog = getDialog();
        if (dialog != null && (window2 = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 8192);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setStatusBarColor(0);
        }
    }

    public final void noticeSelectGrade() {
        ObjectAnimator objectAnimator = this.mNoticeSelectGradeAnimator;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            return;
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.j71);
        float f = GRADE_NOTICE_ANIMATION_DISTANCE;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view_$_findCachedViewById, "translationX", 0.0f, (-1) * f, 0.0f, f, 0.0f);
        objectAnimatorOfFloat.setRepeatCount(1);
        objectAnimatorOfFloat.setDuration(150L);
        objectAnimatorOfFloat.start();
        this.mNoticeSelectGradeAnimator = objectAnimatorOfFloat;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        FrameLayout frameLayout;
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu);
        } else {
            frameLayout = null;
        }
        this.bottomSheet = frameLayout;
        if (frameLayout != null) {
            frameLayout.setBackground(ResUtilKt.getDrawable(R.color.transparent));
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(this.bottomSheet);
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.04tb
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View p0, float f) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View p0, int i) {
                    Window window2;
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    if (i == 2) {
                        KeyboardUtil keyboardUtil = KeyboardUtil.INSTANCE;
                        Dialog dialog2 = this.LIZ.getDialog();
                        if (dialog2 != null) {
                            window2 = dialog2.getWindow();
                        } else {
                            window2 = null;
                        }
                        keyboardUtil.LIZIZ(window2);
                        this.LIZ.dismiss();
                    }
                }
            });
        }
    }

    public final void updateSubmitBtnCheckStatus() {
        CommentGradeAutoWarpAdapter commentGradeAutoWarpAdapter;
        boolean z = false;
        if (this.mTextInputSize <= 500 && (commentGradeAutoWarpAdapter = this.commentGradeAutoWarpAdapter) != null && commentGradeAutoWarpAdapter.LJIIJJI != -1) {
            z = true;
        }
        ((CheckedTextView) _$_findCachedViewById(R.id._0e6_res_0x7f0aac32)).setChecked(z);
        ((CheckedTextView) _$_findCachedViewById(R.id.zd__res_0x7f0aa5c5)).setChecked(z);
    }

    private final void initMyKeyboard() throws Resources.NotFoundException {
        Window window;
        final int navigationBarHeight = ScreenUtil.INSTANCE.getNavigationBarHeight();
        Dialog dialog = getDialog();
        if (dialog != null) {
            window = dialog.getWindow();
        } else {
            window = null;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (window == null) {
            return;
        }
        window.setSoftInputMode(50);
        InterfaceC1493605mF interfaceC1493605mF = new InterfaceC1493605mF() { // from class: com.ss.android.ugc.aweme.poi.ui.comment.PoiCommentDialogFragment.initMyKeyboard.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1493605mF
            public final void LIZ(C1492905m8 keyboardData) {
                Intrinsics.checkNotNullParameter(keyboardData, "keyboardData");
                objectRef.element = keyboardData;
                View view = this._$_findCachedViewById(R.id.space);
                Intrinsics.checkNotNullParameter(view, "view");
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                boolean z = true;
                int height = iArr[1] + this._$_findCachedViewById(R.id.space).getHeight();
                if (keyboardData.LIZ <= navigationBarHeight) {
                    z = false;
                }
                PoiCommentDialogFragment poiCommentDialogFragment = this;
                poiCommentDialogFragment.mIsKeyboardShow = z;
                poiCommentDialogFragment.updateSubtitleView(z);
                if (!z) {
                    AFLambdaS354S0000000_2 aFLambdaS354S0000000_2 = AFLambdaS354S0000000_2.get$arr$(163);
                    aFLambdaS354S0000000_2.invoke(this._$_findCachedViewById(R.id.ece));
                    aFLambdaS354S0000000_2.invoke(this._$_findCachedViewById(R.id.fn));
                    View view_$_findCachedViewById = this._$_findCachedViewById(R.id.space);
                    view_$_findCachedViewById.getLayoutParams().height = PoiCommentDialogFragment.SPACE_PLACE_HOLDER;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById, view_$_findCachedViewById.getLayoutParams());
                    return;
                }
                int spaceBottomAdditionHeight = (height - keyboardData.LIZIZ) + this.getSpaceBottomAdditionHeight();
                int i = PoiCommentDialogFragment.SPACE_PLACE_HOLDER;
                if (spaceBottomAdditionHeight < i) {
                    spaceBottomAdditionHeight = i;
                }
                View view_$_findCachedViewById2 = this._$_findCachedViewById(R.id.space);
                view_$_findCachedViewById2.getLayoutParams().height = spaceBottomAdditionHeight;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById2, view_$_findCachedViewById2.getLayoutParams());
                int remainSpaceHeight = this.getRemainSpaceHeight(keyboardData.LIZIZ);
                if (this.getPredictCommentHeight() > remainSpaceHeight) {
                    int iCalculateFixedSpace = remainSpaceHeight - this.calculateFixedSpace();
                    if (iCalculateFixedSpace > this._$_findCachedViewById(R.id.wy1).getHeight()) {
                        iCalculateFixedSpace = this._$_findCachedViewById(R.id.wy1).getHeight();
                    }
                    View view_$_findCachedViewById3 = this._$_findCachedViewById(R.id.fn);
                    view_$_findCachedViewById3.getLayoutParams().height = iCalculateFixedSpace;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById3, view_$_findCachedViewById3.getLayoutParams());
                } else {
                    AFLambdaS354S0000000_2 aFLambdaS354S0000000_22 = AFLambdaS354S0000000_2.get$arr$(164);
                    aFLambdaS354S0000000_22.invoke(this._$_findCachedViewById(R.id.ece));
                    aFLambdaS354S0000000_22.invoke(this._$_findCachedViewById(R.id.fn));
                }
                View view_$_findCachedViewById4 = this._$_findCachedViewById(R.id.fn);
                final PoiCommentDialogFragment poiCommentDialogFragment2 = this;
                TimonTransmit.android_view_View_postDelayed(view_$_findCachedViewById4, new Runnable() { // from class: X.05m9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ScrollView scrollView = (ScrollView) poiCommentDialogFragment2._$_findCachedViewById(R.id.fn);
                        if (scrollView != null) {
                            scrollView.fullScroll(130);
                        }
                        View view_$_findCachedViewById5 = poiCommentDialogFragment2._$_findCachedViewById(R.id.hx2);
                        if (view_$_findCachedViewById5 != null) {
                            view_$_findCachedViewById5.requestFocus();
                        }
                    }
                }, 100L);
            }
        };
        C1493805mH c1493805mH = new C1493805mH(window);
        c1493805mH.b = interfaceC1493605mF;
        getLifecycle().addObserver(c1493805mH);
        this.keyboardMonitor = c1493805mH;
        c1493805mH.onCreate();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        _$_findCachedViewById(R.id.hx2).addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.ss.android.ugc.aweme.poi.ui.comment.PoiCommentDialogFragment.initMyKeyboard.2
            /* JADX WARN: Removed duplicated region for block: B:18:0x0070  */
            @Override // android.view.View.OnLayoutChangeListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onLayoutChange(android.view.View r9, int r10, int r11, int r12, int r13, int r14, int r15, int r16, int r17) {
                /*
                    r8 = this;
                    kotlin.jvm.internal.Ref$ObjectRef<X.05m8> r0 = r1
                    T r0 = r0.element
                    X.05m8 r0 = (X.C1492905m8) r0
                    if (r0 != 0) goto L9
                    return
                L9:
                    com.ss.android.ugc.aweme.poi.ui.comment.PoiCommentDialogFragment r1 = r2
                    int r0 = r0.LIZIZ
                    int r1 = r1.getRemainSpaceHeight(r0)
                    com.ss.android.ugc.aweme.poi.ui.comment.PoiCommentDialogFragment r0 = r2
                    int r0 = r0.calculateFixedSpace()
                    int r2 = r1 - r0
                    com.ss.android.ugc.aweme.poi.ui.comment.PoiCommentDialogFragment r0 = r2
                    int r0 = r0.getPredictCommentHeight()
                    r7 = 1
                    r6 = 0
                    if (r0 <= r1) goto La6
                    r5 = 1
                L24:
                    r3 = 2131362052(0x7f0a0104, float:1.8343874E38)
                    r4 = 2131400203(0x7f0a960b, float:1.8421253E38)
                    if (r5 == 0) goto L70
                    kotlin.jvm.internal.Ref$BooleanRef r1 = r3
                    boolean r0 = r1.element
                    if (r0 != 0) goto L70
                    r1.element = r7
                    com.ss.android.ugc.aweme.poi.ui.comment.PoiCommentDialogFragment r0 = r2
                    android.view.View r0 = r0._$_findCachedViewById(r4)
                    int r0 = r0.getHeight()
                    if (r2 <= r0) goto L4a
                    com.ss.android.ugc.aweme.poi.ui.comment.PoiCommentDialogFragment r0 = r2
                    android.view.View r0 = r0._$_findCachedViewById(r4)
                    int r2 = r0.getHeight()
                L4a:
                    com.ss.android.ugc.aweme.poi.ui.comment.PoiCommentDialogFragment r0 = r2
                    android.view.View r1 = r0._$_findCachedViewById(r3)
                    android.view.ViewGroup$LayoutParams r0 = r1.getLayoutParams()
                    r0.height = r2
                    android.view.ViewGroup$LayoutParams r0 = r1.getLayoutParams()
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r1, r0)
                L5d:
                    com.ss.android.ugc.aweme.poi.ui.comment.PoiCommentDialogFragment r0 = r2
                    android.view.View r3 = r0._$_findCachedViewById(r3)
                    X.05mA r2 = new X.05mA
                    com.ss.android.ugc.aweme.poi.ui.comment.PoiCommentDialogFragment r0 = r2
                    r2.<init>()
                    r0 = 100
                    t.TimonTransmit.android_view_View_postDelayed(r3, r2, r0)
                L6f:
                    return
                L70:
                    kotlin.jvm.internal.Ref$BooleanRef r0 = r3
                    boolean r0 = r0.element
                    if (r0 == 0) goto L78
                    if (r5 == 0) goto L84
                L78:
                    com.ss.android.ugc.aweme.poi.ui.comment.PoiCommentDialogFragment r0 = r2
                    android.view.View r0 = r0._$_findCachedViewById(r4)
                    int r0 = r0.getHeight()
                    if (r2 <= r0) goto L6f
                L84:
                    kotlin.jvm.internal.Ref$BooleanRef r0 = r3
                    r0.element = r6
                    r0 = 165(0xa5, float:2.31E-43)
                    kotlin.jvm.internal.AFLambdaS354S0000000_2 r2 = kotlin.jvm.internal.AFLambdaS354S0000000_2.get$arr$(r0)
                    kotlin.jvm.internal.AFLambdaS354S0000000_2 r2 = (kotlin.jvm.internal.AFLambdaS354S0000000_2) r2
                    com.ss.android.ugc.aweme.poi.ui.comment.PoiCommentDialogFragment r1 = r2
                    r0 = 2131370185(0x7f0a20c9, float:1.836037E38)
                    android.view.View r0 = r1._$_findCachedViewById(r0)
                    r2.invoke(r0)
                    com.ss.android.ugc.aweme.poi.ui.comment.PoiCommentDialogFragment r0 = r2
                    android.view.View r0 = r0._$_findCachedViewById(r3)
                    r2.invoke(r0)
                    goto L5d
                La6:
                    r5 = 0
                    goto L24
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.ui.comment.PoiCommentDialogFragment.AnonymousClass2.onLayoutChange(android.view.View, int, int, int, int, int, int, int, int):void");
            }
        });
    }

    private final void initViewExp2V4() {
        ((CheckedTextView) _$_findCachedViewById(R.id.zd__res_0x7f0aa5c5)).setVisibility(0);
        initBgExp2TopMask();
        _$_findCachedViewById(R.id.zea).setVisibility(8);
        _$_findCachedViewById(R.id.ezx).setPadding(_$_findCachedViewById(R.id.ezx).getPaddingLeft(), PADDING_TOP_EXP_2, _$_findCachedViewById(R.id.ezx).getPaddingRight(), _$_findCachedViewById(R.id.ezx).getPaddingBottom());
    }

    public final void setRoot(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.root = view;
    }

    private final void jumpToActivityIntroduction(String str) {
        SmartRouter.buildRoute(getContext(), str).open();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setWindowAnimations(R.style.__res_0x7f1201e7);
        }
        dialogOnCreateDialog.setCancelable(true);
        return dialogOnCreateDialog;
    }

    private final void initObserver(PoiCommentData poiCommentData) {
        C1494105mK c1494105mK = this.viewModel;
        C1494105mK c1494105mK2 = null;
        if (c1494105mK == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1494105mK = null;
        }
        c1494105mK.b.observe(this, new AObjectS64S0200000_2(poiCommentData, this, 4));
        C1494105mK c1494105mK3 = this.viewModel;
        if (c1494105mK3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            c1494105mK2 = c1494105mK3;
        }
        c1494105mK2.c.observe(this, new AObjectS142S0100000_2(this, 92));
    }

    private final void showMotivateTextIfNeed(CouponDesc couponDesc) {
        _$_findCachedViewById(R.id._0cd_res_0x7f0aabc4).setVisibility(0);
        _$_findCachedViewById(R.id.m_c).setVisibility(8);
        TextView textView = (TextView) _$_findCachedViewById(R.id._0cd_res_0x7f0aabc4);
        C1494105mK c1494105mK = this.viewModel;
        if (c1494105mK == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1494105mK = null;
        }
        textView.setText(c1494105mK.cl1(0));
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final int getRemainSpaceHeight(int i) {
        Object parent;
        FrameLayout frameLayout = this.bottomSheet;
        if (frameLayout != null) {
            parent = frameLayout.getParent();
        } else {
            parent = null;
        }
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        View view = (View) parent;
        Intrinsics.checkNotNullParameter(view, "view");
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        return (i - iArr[1]) - DIALOG_REMAIN_SPACE_HEIGHT_MIN;
    }

    public final void notifyTextInputSizeChange(int i) {
        TextView textView = (TextView) _$_findCachedViewById(R.id._0cd_res_0x7f0aabc4);
        C1494105mK c1494105mK = this.viewModel;
        if (c1494105mK == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1494105mK = null;
        }
        textView.setText(c1494105mK.cl1(i));
        this.mTextInputSize = i;
        if (i > 500 && !this.mIsShowToastTextInputNum) {
            this.mIsShowToastTextInputNum = true;
            DmtToast.makeNeutralToast(requireContext().getApplicationContext(), R.string.__res_0x7f1168ec, 0).show();
        }
        updateSubmitBtnCheckStatus();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.05lx] */
    private final void initSubtitle(PoiCommentGetResponse poiCommentGetResponse) {
        updateSubtitleView(false);
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_subtitle);
        String subTitleLabel = poiCommentGetResponse.getSubTitleLabel();
        if (subTitleLabel == null) {
            subTitleLabel = "小标题";
        }
        textView.setText(subTitleLabel);
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.wpi);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        }
        List<String> subTitles = poiCommentGetResponse.getSubTitles();
        if (subTitles != null) {
            this.mSubtitles = (ArrayList) subTitles;
            RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R.id.wpi);
            if (recyclerView2 != null) {
                recyclerView2.setAdapter(new C1376405Kd((String[]) subTitles.toArray(new String[0]), new InterfaceC1376605Kf() { // from class: X.05lx
                    @Override // X.InterfaceC1376605Kf
                    public final void LIZ(String str) {
                        CharSequence charSequenceSubSequence;
                        CharSequence charSequenceSubSequence2;
                        boolean z;
                        int length;
                        Intrinsics.checkNotNullParameter(str, "str");
                        Editable text = ((AppCompatEditText) this.LIZ._$_findCachedViewById(R.id.hx2)).getText();
                        int length2 = 0;
                        if (text != null && text.length() >= 500) {
                            return;
                        }
                        C1494105mK c1494105mK = this.LIZ.viewModel;
                        C1494105mK c1494105mK2 = null;
                        if (c1494105mK == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            c1494105mK = null;
                        }
                        EditText et = (EditText) this.LIZ._$_findCachedViewById(R.id.hx2);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append((char) 65306);
                        String str2 = StringBuilderCache.release(sb);
                        c1494105mK.getClass();
                        Intrinsics.checkNotNullParameter(et, "et");
                        Intrinsics.checkNotNullParameter(str2, "str");
                        Editable text2 = et.getText();
                        if (TextUtils.isEmpty(text2)) {
                            et.setText(str2);
                            Editable text3 = et.getText();
                            if (text3 != null) {
                                length2 = text3.length();
                            }
                            et.setSelection(length2);
                        } else {
                            int selectionEnd = et.getSelectionEnd();
                            if (text2 != null) {
                                charSequenceSubSequence = text2.subSequence(0, selectionEnd);
                                charSequenceSubSequence2 = text2.subSequence(selectionEnd, text2.length());
                            } else {
                                charSequenceSubSequence = null;
                                charSequenceSubSequence2 = null;
                            }
                            if (charSequenceSubSequence != null && charSequenceSubSequence.length() != 0) {
                                z = false;
                            } else {
                                z = true;
                            }
                            if (!z && !Intrinsics.areEqual("\n", String.valueOf(charSequenceSubSequence.charAt(charSequenceSubSequence.length() - 1)))) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append((Object) charSequenceSubSequence);
                                sb2.append('\n');
                                sb2.append(str2);
                                et.setText(StringBuilderCache.release(sb2));
                            } else {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append((Object) charSequenceSubSequence);
                                sb3.append(str2);
                                et.setText(StringBuilderCache.release(sb3));
                            }
                            Editable text4 = et.getText();
                            if (text4 != null) {
                                length = text4.length();
                            } else {
                                length = 0;
                            }
                            if (charSequenceSubSequence2 != null && charSequenceSubSequence2.length() != 0 && !Intrinsics.areEqual("\n", String.valueOf(charSequenceSubSequence2.charAt(0)))) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append((Object) et.getText());
                                sb4.append('\n');
                                sb4.append((Object) charSequenceSubSequence2);
                                et.setText(StringBuilderCache.release(sb4));
                            } else {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append((Object) et.getText());
                                sb5.append((Object) charSequenceSubSequence2);
                                et.setText(StringBuilderCache.release(sb5));
                            }
                            et.setSelection(length);
                        }
                        et.requestFocus();
                        C1494105mK c1494105mK3 = this.LIZ.viewModel;
                        if (c1494105mK3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        } else {
                            c1494105mK2 = c1494105mK3;
                        }
                        c1494105mK2.getClass();
                        c1494105mK2.Zk1("click_comment_subtitle", str);
                    }
                }));
            }
        }
        RecyclerView recyclerView3 = (RecyclerView) _$_findCachedViewById(R.id.wpi);
        if (recyclerView3 != null) {
            recyclerView3.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05m1
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view, parent, state);
                    outRect.set(0, 0, PoiCommentDialogFragment.SUBTITLE_ITEM_GAP, 0);
                }
            });
        }
    }

    private final void initViewExp2Common(PoiCommentGetResponse poiCommentGetResponse) {
        String str;
        ((ImageView) _$_findCachedViewById(R.id.iv_close)).setVisibility(8);
        _$_findCachedViewById(R.id.ezx).setVisibility(0);
        initBgExp2Top();
        _$_findCachedViewById(R.id.f___res_0x7f0a2cbc).setVisibility(0);
        if (TextUtils.isEmpty(poiCommentGetResponse.getTopPrompt())) {
            _$_findCachedViewById(R.id.ey__res_0x7f0a245e).setVisibility(8);
        } else {
            _$_findCachedViewById(R.id.ey__res_0x7f0a245e).setVisibility(0);
            ((TextView) _$_findCachedViewById(R.id._1ut_res_0x7f0ab508)).setText(poiCommentGetResponse.getTopPrompt());
        }
        Object[] objArr = new Object[1];
        PoiStruct poiInfo = poiCommentGetResponse.getPoiInfo();
        if (poiInfo == null || (str = poiInfo.poiName) == null) {
            str = "当前";
        }
        objArr[0] = str;
        final String string = getString(R.string.__res_0x7f1168d3, objArr);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        TimonTransmit.android_view_View_post(_$_findCachedViewById(R.id._1uv_res_0x7f0ab50a), new Runnable() { // from class: X.05ly
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a._$_findCachedViewById(R.id._1uu_res_0x7f0ab509) != null && this.a._$_findCachedViewById(R.id.e2n) != null && this.a._$_findCachedViewById(R.id._1uv_res_0x7f0ab50a) != null) {
                    String str2 = string;
                    TextPaint paint = ((TextView) this.a._$_findCachedViewById(R.id._1uu_res_0x7f0ab509)).getPaint();
                    if (paint == null) {
                        paint = new TextPaint();
                        paint.setTextSize(((TextView) this.a._$_findCachedViewById(R.id._1uu_res_0x7f0ab509)).getTextSize());
                    }
                    CharSequence charSequenceEllipsize = TextUtils.ellipsize(str2, paint, this.a._$_findCachedViewById(R.id.e2n).getWidth() - this.a._$_findCachedViewById(R.id._1uv_res_0x7f0ab50a).getWidth(), TextUtils.TruncateAt.END);
                    if (!Intrinsics.areEqual(charSequenceEllipsize, string)) {
                        Intrinsics.checkNotNull(charSequenceEllipsize);
                        if (charSequenceEllipsize.length() > 0) {
                            ((TextView) this.a._$_findCachedViewById(R.id._1uu_res_0x7f0ab509)).setText(charSequenceEllipsize);
                            return;
                        }
                    }
                    ((TextView) this.a._$_findCachedViewById(R.id._1uu_res_0x7f0ab509)).setText(string);
                }
            }
        });
    }

    public final void updateSubtitleView(boolean z) {
        if (isSubtitleCanShow() && z) {
            _$_findCachedViewById(R.id.ezw).setVisibility(0);
            C1494105mK c1494105mK = this.viewModel;
            if (c1494105mK == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c1494105mK = null;
            }
            c1494105mK.Zk1("show_comment_subtitle_bar", null);
            ArrayList<String> arrayList = this.mSubtitles;
            if (arrayList != null) {
                Iterator<String> it = arrayList.iterator();
                while (it.hasNext()) {
                    String subtitleInfo = it.next();
                    C1494105mK c1494105mK2 = this.viewModel;
                    if (c1494105mK2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        c1494105mK2 = null;
                    }
                    c1494105mK2.getClass();
                    Intrinsics.checkNotNullParameter(subtitleInfo, "subtitleInfo");
                    c1494105mK2.Zk1("show_comment_subtitle", subtitleInfo);
                }
                return;
            }
            return;
        }
        _$_findCachedViewById(R.id.ezw).setVisibility(8);
    }

    public final void adjustViewByExperiment(PoiCommentGetResponse poiCommentGetResponse) {
        Integer expGroup;
        boolean z;
        if (poiCommentGetResponse.getPoiRateCardExpGroups() == null) {
            return;
        }
        for (ExpGroupPair expGroupPair : poiCommentGetResponse.getPoiRateCardExpGroups()) {
            if (expGroupPair.getExpGroup() != null && ((expGroup = expGroupPair.getExpGroup()) == null || expGroup.intValue() != 0)) {
                String expName = expGroupPair.getExpName();
                if (expName != null) {
                    int iHashCode = expName.hashCode();
                    if (iHashCode != -2142472476) {
                        if (iHashCode != -31996054) {
                            if (iHashCode == 524950463 && expName.equals("exp_poi_rate_card_subtitle")) {
                                configExpSubtitleView(expGroupPair.getExpGroup().intValue(), poiCommentGetResponse);
                            }
                        } else if (expName.equals("exp_poi_rate_card_style")) {
                            configExpStyleView(expGroupPair.getExpGroup().intValue(), poiCommentGetResponse);
                        }
                    } else if (expName.equals("life_rate_landing_haoping")) {
                        Integer expGroup2 = expGroupPair.getExpGroup();
                        if (expGroup2 != null && expGroup2.intValue() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        this.mDefaultLandingPraise = z;
                    }
                }
            }
        }
    }

    private final void initView(PoiCommentData poiCommentData) {
        ((TextView) _$_findCachedViewById(R.id.hx2)).addTextChangedListener(new C1493205mB() { // from class: X.05lz
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                if (editable == null) {
                    return;
                }
                this.a.notifyTextInputSizeChange(editable.length());
                View view_$_findCachedViewById = this.a._$_findCachedViewById(R.id.fn);
                final PoiCommentDialogFragment poiCommentDialogFragment = this.a;
                TimonTransmit.android_view_View_post(view_$_findCachedViewById, new Runnable() { // from class: X.05m3
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ScrollView scrollView = (ScrollView) poiCommentDialogFragment._$_findCachedViewById(R.id.fn);
                        if (scrollView != null) {
                            scrollView.fullScroll(130);
                        }
                    }
                });
                if (editable.length() > 0) {
                    C1494105mK c1494105mK = this.a.viewModel;
                    if (c1494105mK == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        c1494105mK = null;
                    }
                    if (!c1494105mK.g) {
                        c1494105mK.g = true;
                        c1494105mK.Yk1("click_comment_bar_text", null);
                    }
                }
            }
        });
        ((TextView) _$_findCachedViewById(R.id.hx2)).setFilters(new C1492305m2[]{new InputFilter() { // from class: X.05m2
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                boolean z;
                if (charSequence != null && charSequence.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    return "";
                }
                if (spanned != null && spanned.length() >= 500 && (spanned.length() - (i4 - i3)) + charSequence.length() > 500) {
                    if (i3 == i4) {
                        return "";
                    }
                    return spanned.subSequence(i3, i4);
                }
                return charSequence;
            }
        }});
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(_$_findCachedViewById(R.id.hx2), new ATListenerS613S0100000_2(this, 6));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.iv_close), new ACListenerS40S0100000_2(this, 3420));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.vz3), new ACListenerS40S0100000_2(this, 3421));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._0e6_res_0x7f0aac32), new ACListenerS16S0200000_2(this, poiCommentData, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.zd__res_0x7f0aa5c5), new ACListenerS16S0200000_2(this, poiCommentData, 883));
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.ec4);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(requireContext());
        builderCreateDefaultBuilder.useDefaultLoadingView();
        builderCreateDefaultBuilder.setColorMode(0);
        builderCreateDefaultBuilder.LIZLLL(R.string.__res_0x7f11b495, new ACListenerS16S0200000_2(this, poiCommentData, 884));
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(this, 321);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.ece), new ACListenerS40S0100000_2(aLambdaS886S0100000_2, (Function1<? super View, Unit>) 3422));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.zxg), new ACListenerS40S0100000_2(aLambdaS886S0100000_2, (Function1<? super View, Unit>) 3422));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.j71), new ACListenerS40S0100000_2(aLambdaS886S0100000_2, (Function1<? super View, Unit>) 3422));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.wy1), new ACListenerS40S0100000_2(aLambdaS886S0100000_2, (Function1<? super View, Unit>) 3422));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.ezx), new ACListenerS40S0100000_2(aLambdaS886S0100000_2, (Function1<? super View, Unit>) 3422));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(_$_findCachedViewById(R.id.ezw), new View.OnTouchListener() { // from class: X.05mD
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getRoot(), new ACListenerS40S0100000_2(this, 3419));
        ((DmtStatusView) _$_findCachedViewById(R.id.ec4)).showLoading();
    }

    private final void configExpSubtitleView(int i, PoiCommentGetResponse poiCommentGetResponse) {
        this.mIsHitExp = true;
        if (i == 2) {
            this.mSubtitleMode = true;
            initSubtitle(poiCommentGetResponse);
        }
    }

    private final void configExpStyleView(int i, PoiCommentGetResponse poiCommentGetResponse) {
        this.mIsHitExp = true;
        if (i != 2 && i != 3) {
            if (i == 4) {
                this.mStyleMode = true;
                initViewExp2Common(poiCommentGetResponse);
                initViewExp2V4();
                return;
            }
            return;
        }
        this.mStyleMode = true;
        initViewExp2Common(poiCommentGetResponse);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            super.show(manager, str);
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.com4.poi172", "s", "java/lang/IllegalStateException", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        setRoot(view);
        _$_findCachedViewById(R.id.container).setVisibility(4);
        _$_findCachedViewById(R.id.rhb).setVisibility(8);
        C1494105mK c1494105mK = (C1494105mK) ViewModelProviders.of(this).get(C1494105mK.class);
        this.viewModel = c1494105mK;
        C1494105mK c1494105mK2 = null;
        if (c1494105mK == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1494105mK = null;
        }
        PoiCommentData poiCommentData = this.mPoiCommentData;
        c1494105mK.h = poiCommentData;
        if (poiCommentData != null) {
            initView(poiCommentData);
            initObserver(poiCommentData);
            initMyKeyboard();
            initFlag();
            C1494105mK c1494105mK3 = this.viewModel;
            if (c1494105mK3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                c1494105mK2 = c1494105mK3;
            }
            c1494105mK2.al1(poiCommentData.getSourceType(), poiCommentData.getPoiId(), poiCommentData.getSourceId());
        }
    }

    public final void configCommonView(PoiCommentData poiCommentData, PoiCommentGetResponse poiCommentGetResponse) {
        int i;
        String str;
        showMotivateTextIfNeed(poiCommentGetResponse.getCoupon_desc());
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.t63);
        if (this.mStyleMode) {
            i = 8;
        } else {
            i = 0;
        }
        view_$_findCachedViewById.setVisibility(i);
        TextView textView = (TextView) _$_findCachedViewById(R.id.t63);
        PoiStruct poiInfo = poiCommentGetResponse.getPoiInfo();
        String str2 = "";
        if (poiInfo == null || (str = poiInfo.poiName) == null) {
            str = "";
        }
        textView.setText(str);
        boolean z = this.mStyleMode;
        List<PoiTagRateGradeStruct> rateGrade = poiCommentGetResponse.getRateGrade();
        if (rateGrade != null) {
            CommentGradeAutoWarpAdapter commentGradeAutoWarpAdapter = new CommentGradeAutoWarpAdapter(z ? 1 : 0, rateGrade, (AutoWarpView) _$_findCachedViewById(R.id.zxg), poiCommentData.getSelectType(), (FrameLayout) _$_findCachedViewById(R.id.zxh), _$_findCachedViewById(R.id.hx2), !this.mIsHitExp, this.mDefaultLandingPraise);
            this.commentGradeAutoWarpAdapter = commentGradeAutoWarpAdapter;
            commentGradeAutoWarpAdapter.LJIIIIZZ = new ALambdaS886S0100000_2(this, 320);
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            CommentGradeAutoWarpAdapter commentGradeAutoWarpAdapter2 = this.commentGradeAutoWarpAdapter;
            if (commentGradeAutoWarpAdapter2 != null) {
                commentGradeAutoWarpAdapter2.LJIIIZ = new ALambdaS527S0200000_2(booleanRef, this, 48);
            }
            ((AutoWarpView) _$_findCachedViewById(R.id.j71)).setAdapter(this.commentGradeAutoWarpAdapter);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(_$_findCachedViewById(R.id.j71).getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.05LF
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    int childCount = ((ViewGroup) this.a._$_findCachedViewById(R.id.j71)).getChildCount();
                    if (childCount <= 1) {
                        return;
                    }
                    int i2 = 0;
                    int i3 = 0;
                    int width = 0;
                    do {
                        width += GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) this.a._$_findCachedViewById(R.id.j71), i3).getWidth();
                        i3++;
                    } while (i3 < childCount);
                    int i4 = childCount - 1;
                    int width2 = this.a._$_findCachedViewById(R.id.j71).getWidth() - ((this.a._$_findCachedViewById(R.id.j71).getPaddingLeft() + this.a._$_findCachedViewById(R.id.j71).getPaddingRight()) + (width + (((AutoWarpView) this.a._$_findCachedViewById(R.id.j71)).getSpacingHorizontal() * i4)));
                    if (width2 >= 0) {
                        return;
                    }
                    int spacingHorizontal = ((AutoWarpView) this.a._$_findCachedViewById(R.id.j71)).getSpacingHorizontal();
                    int i5 = PoiCommentDialogFragment.AUTO_WRAP_SPACE_HORI_MIN;
                    int i6 = width2 + ((spacingHorizontal - i5) * i4);
                    if (i6 > 0) {
                        ((AutoWarpView) this.a._$_findCachedViewById(R.id.j71)).setSpacingHorizontal(i5);
                        this.a._$_findCachedViewById(R.id.j71).requestLayout();
                        return;
                    }
                    int i7 = -childCount;
                    if (i6 > i7) {
                        i6 = i7;
                    }
                    int paddingLeft = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) this.a._$_findCachedViewById(R.id.j71), 0).getPaddingLeft() + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) this.a._$_findCachedViewById(R.id.j71), 0).getPaddingRight();
                    if ((paddingLeft * childCount) + i6 < 0) {
                        return;
                    }
                    ((AutoWarpView) this.a._$_findCachedViewById(R.id.j71)).setSpacingHorizontal(i5);
                    int i8 = paddingLeft - ((-i6) / childCount);
                    do {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) this.a._$_findCachedViewById(R.id.j71), i2);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                            int i9 = i8 / 2;
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setPadding(i9, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getPaddingTop(), i9, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getPaddingBottom());
                        }
                        i2++;
                    } while (i2 < childCount);
                    this.a._$_findCachedViewById(R.id.j71).requestLayout();
                }
            });
        }
        final DmtEditText dmtEditText = (DmtEditText) _$_findCachedViewById(R.id.hx2);
        if (this.mStyleMode) {
            dmtEditText.setPadding(0, 0, 0, 0);
            dmtEditText.setBackground(ResUtilKt.getDrawable(R.color.transparent));
            dmtEditText.setMaxHeight(-1);
            dmtEditText.setHeight(EDIT_TEXT_HEIGHT_EXP_2);
        } else if (this.mIsHitExp) {
            dmtEditText.setMaxHeight(-1);
            dmtEditText.setHeight(EDIT_TEXT_HEIGHT_EXP_1);
        }
        if (this.mIsHitExp) {
            TimonTransmit.android_view_View_postDelayed(dmtEditText, new Runnable() { // from class: X.05mP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    dmtEditText.setCursorVisible(true);
                    dmtEditText.requestFocus();
                    View view_$_findCachedViewById2 = this._$_findCachedViewById(R.id.hx2);
                    if (view_$_findCachedViewById2 != null) {
                        Object systemService = ApplicationUtil.INSTANCE.getApplication().getSystemService("input_method");
                        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                        ((InputMethodManager) systemService).showSoftInput(view_$_findCachedViewById2, 1);
                    }
                }
            }, 200L);
        }
        String contentPrompt = poiCommentGetResponse.getContentPrompt();
        if (contentPrompt != null) {
            str2 = contentPrompt;
        }
        dmtEditText.setHint(str2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtEditText, new View.OnClickListener() { // from class: X.04kP
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1227404kP.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1227404kP viewOnClickListenerC1227404kP, View view) {
                String simpleName;
                viewOnClickListenerC1227404kP.getClass();
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtEditText");
                ((TextView) view).setCursorVisible(true);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1227404kP.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.com4.PoiCommentDialogFragment$configCommonView$2$2", "com_ss_android_ugc_aweme_poi_ui_comment_PoiCommentDialogFragment$configCommonView$2$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        C1494105mK c1494105mK = this.viewModel;
        if (c1494105mK == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1494105mK = null;
        }
        ForegroundColorSpan foregroundColorSpan = C1494105mK.i;
        c1494105mK.Yk1("show_comment_bar_detail", null);
        updateSubmitBtnCheckStatus();
    }

    public final void submitCommend(PoiCommentData poiCommentData, boolean z) {
        boolean z2;
        List<Long> listLIZJ;
        Integer numValueOf;
        String value;
        List listSplit$default;
        Object obj;
        C13428057f c13428057f;
        CommentGradeAutoWarpAdapter commentGradeAutoWarpAdapter = this.commentGradeAutoWarpAdapter;
        if (commentGradeAutoWarpAdapter != null && commentGradeAutoWarpAdapter.LJIIJJI != -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        Window window = null;
        if (!z2) {
            DmtToast.makeNeutralToast(requireContext(), R.string.__res_0x7f1168dd, 0).show();
            C1494105mK c1494105mK = this.viewModel;
            if (c1494105mK == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c1494105mK = null;
            }
            c1494105mK.Yk1("show_attitude_choose_toast", null);
            if (this.mIsKeyboardShow) {
                KeyboardUtil keyboardUtil = KeyboardUtil.INSTANCE;
                Dialog dialog = getDialog();
                if (dialog != null) {
                    window = dialog.getWindow();
                }
                keyboardUtil.LIZIZ(window);
                ThreadUtils.LIZJ(500L, new Runnable() { // from class: X.05m5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.noticeSelectGrade();
                    }
                });
                return;
            }
            noticeSelectGrade();
            return;
        }
        if (!z) {
            return;
        }
        C1494105mK c1494105mK2 = this.viewModel;
        if (c1494105mK2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1494105mK2 = null;
        }
        boolean z3 = this.mSubtitleMode;
        ArrayList<String> filterList = this.mSubtitles;
        String inputText = String.valueOf(((AppCompatEditText) _$_findCachedViewById(R.id.hx2)).getText());
        CommentGradeAutoWarpAdapter commentGradeAutoWarpAdapter2 = this.commentGradeAutoWarpAdapter;
        if (commentGradeAutoWarpAdapter2 != null && (c13428057f = commentGradeAutoWarpAdapter2.LJIIL) != null) {
            listLIZJ = c13428057f.LIZJ();
        } else {
            listLIZJ = null;
        }
        CommentGradeAutoWarpAdapter commentGradeAutoWarpAdapter3 = this.commentGradeAutoWarpAdapter;
        if (commentGradeAutoWarpAdapter3 != null) {
            numValueOf = Integer.valueOf(commentGradeAutoWarpAdapter3.LJIIJJI);
        } else {
            numValueOf = null;
        }
        c1494105mK2.getClass();
        Intrinsics.checkNotNullParameter(poiCommentData, "poiCommentData");
        if (!z3) {
            c1494105mK2.bl1(inputText, listLIZJ, poiCommentData, numValueOf, null);
            return;
        }
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = hashSet;
        if (filterList != null) {
            hashSet2 = hashSet;
            if (!filterList.isEmpty()) {
                Intrinsics.checkNotNullParameter(inputText, "inputText");
                Intrinsics.checkNotNullParameter(filterList, "filterList");
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) StringsKt__StringsKt.split$default((CharSequence) inputText, new String[]{"\n"}, false, 0, 6, (Object) null));
                Intrinsics.checkNotNull(mutableList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>");
                ArrayList arrayList = (ArrayList) mutableList;
                StringBuilder sb = new StringBuilder();
                int size = filterList.size();
                for (int i = 0; i < size; i++) {
                    if (i == 0) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(filterList.get(i));
                        sb2.append((char) 65306);
                        sb.append(StringBuilderCache.release(sb2));
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append('|');
                        sb3.append(filterList.get(i));
                        sb3.append((char) 65306);
                        sb.append(StringBuilderCache.release(sb3));
                    }
                }
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                Regex regex = new Regex(string);
                Iterator it = arrayList.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    Object next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    if (regex.matches((String) next)) {
                        it.remove();
                    }
                }
                HashSet hashSet3 = new HashSet();
                StringBuilder sb4 = new StringBuilder();
                int size2 = filterList.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    if (i2 == 0) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(filterList.get(i2));
                        sb5.append("：.*");
                        sb4.append(StringBuilderCache.release(sb5));
                    } else {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append('|');
                        sb6.append(filterList.get(i2));
                        sb6.append("：.*");
                        sb4.append(StringBuilderCache.release(sb6));
                    }
                }
                String string2 = sb4.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                Regex regex2 = new Regex(string2);
                Iterator it2 = arrayList.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                    MatchResult matchResultMatchEntire = regex2.matchEntire((String) next2);
                    if (matchResultMatchEntire != null) {
                        value = matchResultMatchEntire.getValue();
                    } else {
                        value = null;
                    }
                    if (!TextUtils.isEmpty(value) && value != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) value, new String[]{"："}, false, 0, 6, (Object) null)) != null && (obj = listSplit$default.get(0)) != null) {
                        hashSet3.add(obj);
                    }
                }
                StringBuilder sb7 = new StringBuilder();
                int size3 = arrayList.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    if (i3 == 0) {
                        sb7.append((String) arrayList.get(i3));
                    } else {
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append('\n');
                        sb8.append((String) arrayList.get(i3));
                        sb7.append(StringBuilderCache.release(sb8));
                    }
                }
                inputText = sb7.toString();
                Intrinsics.checkNotNullExpressionValue(inputText, "toString(...)");
                hashSet2 = hashSet3;
            }
        }
        c1494105mK2.bl1(inputText, listLIZJ, poiCommentData, numValueOf, hashSet2);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Serializable serializable;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Bundle arguments = getArguments();
        PoiCommentData poiCommentData = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("poi_comment_data");
        } else {
            serializable = null;
        }
        if (serializable instanceof PoiCommentData) {
            poiCommentData = (PoiCommentData) serializable;
        }
        this.mPoiCommentData = poiCommentData;
        this.mPlayerManager = C1690690tzM.LIZJ();
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d295e, viewGroup, false);
    }
}
