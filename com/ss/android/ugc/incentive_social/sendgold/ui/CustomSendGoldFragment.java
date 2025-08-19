package com.ss.android.ugc.incentive_social.sendgold.ui;

import X.C1311400k7b;
import X.C2184891AWe;
import X.C2184941AWj;
import X.C2184971AWm;
import X.C788130Up6;
import X.InterfaceC1659480tB1;
import X.InterfaceC2184951AWk;
import X.InterfaceC849260XDd;
import X.ViewTreeObserverOnGlobalLayoutListenerC849250XDc;
import Y.AConsumerS133S0100000_46;
import Y.ARunnableS157S0200000_20;
import Y.ATListenerS650S0100000_46;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.IBinder;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.downgradeimpl.GoldInteractionDowngradeImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.incentive_social.sendgold.ui.CustomSendGoldFragment;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class CustomSendGoldFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C2184891AWe Companion = new C2184891AWe();
    public static final String TAG = "CustomSendGoldFragment";
    public static final int TYPE_BALANCE = 1;
    public static final int TYPE_FREE = 0;
    public RotateAnimation animation;
    public ImageView closeBtn;
    public int curAmount;
    public Disposable disposable;
    public AppCompatEditText editTextView;
    public TextView goldTotalCount;
    public boolean isSuccess;
    public ViewTreeObserverOnGlobalLayoutListenerC849250XDc keyboardHeightProvider;
    public ImageView loadingView;
    public int mAccountBalance;
    public Aweme mAweme;
    public BottomSheetBehavior<View> mBottomSheetBehavior;
    public C2184941AWj mDiyInfo;
    public String mEventType;
    public InterfaceC2184951AWk mGiftPanelCallback;
    public String mIncomeDataDesc;
    public int mLimitScoreAmount;
    public String mReceiveUid;
    public Function0<Unit> mSendGoldCallback;
    public String mSendType;
    public ConstraintLayout rootLayout;
    public ConstraintLayout sendGoldBtn;
    public TextView sendGoldBtnText;
    public TextView sendGoldDesc;
    public int mEffectId = -1;
    public final Lazy mViewModel$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS344S0000000_46.get$arr$(569));

    @JvmStatic
    public static final CustomSendGoldFragment newInstance(Aweme aweme, C2184941AWj c2184941AWj, String str, int i, String str2, String str3, String str4, Function0<Unit> function0, InterfaceC2184951AWk interfaceC2184951AWk) {
        Companion.getClass();
        return C2184891AWe.LIZ(aweme, c2184941AWj, str, i, str2, str3, str4, function0, interfaceC2184951AWk);
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/incentive_social/sendgold/ui/CustomSendGoldFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "CustomSendGoldFragment";
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.__res_0x7f120835;
    }

    private final C1311400k7b getMViewModel() {
        return (C1311400k7b) this.mViewModel$delegate.getValue();
    }

    private final void hideKeyBoard() {
        ConstraintLayout constraintLayout = this.rootLayout;
        if (constraintLayout != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(constraintLayout, new ATListenerS650S0100000_46(this, 13));
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Disposable disposable = this.disposable;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    private final void showSoftInput() {
        try {
            AppCompatEditText appCompatEditText = this.editTextView;
            if (appCompatEditText != null) {
                TimonTransmit.android_view_View_postDelayed(appCompatEditText, new Runnable() { // from class: X.0WsV
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Object systemService;
                        AppCompatEditText appCompatEditText2;
                        AppCompatEditText appCompatEditText3 = this.a.editTextView;
                        if (appCompatEditText3 != null && !appCompatEditText3.hasFocus() && (appCompatEditText2 = this.a.editTextView) != null) {
                            appCompatEditText2.requestFocus();
                        }
                        Context context = this.a.getContext();
                        if (context != null) {
                            systemService = context.getSystemService("input_method");
                        } else {
                            systemService = null;
                        }
                        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                        ((InputMethodManager) systemService).showSoftInput(this.a.editTextView, 0);
                    }
                }, 200L);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.inc1.sen7.ui.cus21", "ssofinp", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        final View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Wii
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Object parent = view.getParent();
                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                    ViewGroup.LayoutParams layoutParams = ((View) parent).getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
                    CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
                    CustomSendGoldFragment customSendGoldFragment = this;
                    Intrinsics.checkNotNull(behavior, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View>");
                    customSendGoldFragment.mBottomSheetBehavior = (BottomSheetBehavior) behavior;
                    Display defaultDisplay = this.requireActivity().getWindowManager().getDefaultDisplay();
                    Intrinsics.checkNotNullExpressionValue(defaultDisplay, "getDefaultDisplay(...)");
                    int height = defaultDisplay.getHeight();
                    BottomSheetBehavior<View> bottomSheetBehavior = this.mBottomSheetBehavior;
                    if (bottomSheetBehavior != null) {
                        bottomSheetBehavior.setPeekHeight(height);
                    }
                }
            });
        }
    }

    public final String getCurrentUserId() {
        IAccountUserService iAccountUserServiceUserService = AccountService.LIZLLL().userService();
        if (iAccountUserServiceUserService.isLogin() && !TextUtils.isEmpty(iAccountUserServiceUserService.getCurUserId())) {
            String curUserId = iAccountUserServiceUserService.getCurUserId();
            Intrinsics.checkNotNull(curUserId);
            return curUserId;
        }
        return "";
    }

    public final boolean isFromTaskPage() {
        boolean z;
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return false;
        }
        C788130Up6.LIZ.getClass();
        InterfaceC1659480tB1 interfaceC1659480tB1 = (InterfaceC1659480tB1) C788130Up6.LJFF(InterfaceC1659480tB1.class, activity);
        if (interfaceC1659480tB1 != null && interfaceC1659480tB1.LLIIL(activity)) {
            z = true;
        } else {
            z = false;
        }
        if (!GoldInteractionDowngradeImpl.LIZ().getFamiliarFromTaskPage() || !z) {
            return false;
        }
        return true;
    }

    public final void showLoadingButton() {
        ConstraintLayout constraintLayout = this.sendGoldBtn;
        if (constraintLayout != null) {
            constraintLayout.setClickable(false);
        }
        TextView textView = this.sendGoldBtnText;
        if (textView != null) {
            textView.setText("赠送中");
        }
        ImageView imageView = this.loadingView;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = this.loadingView;
        if (imageView2 != null) {
            imageView2.startAnimation(this.animation);
        }
    }

    public final void showNormalButton() {
        ConstraintLayout constraintLayout = this.sendGoldBtn;
        if (constraintLayout != null) {
            constraintLayout.setClickable(true);
        }
        TextView textView = this.sendGoldBtnText;
        if (textView != null) {
            textView.setText("立即赠送");
        }
        ImageView imageView = this.loadingView;
        if (imageView != null) {
            imageView.clearAnimation();
        }
        ImageView imageView2 = this.loadingView;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
    }

    public final void hideSoftInput() {
        Object systemService;
        AppCompatEditText appCompatEditText;
        AppCompatEditText appCompatEditText2 = this.editTextView;
        if (appCompatEditText2 != null && appCompatEditText2.hasFocus() && (appCompatEditText = this.editTextView) != null) {
            appCompatEditText.clearFocus();
        }
        try {
            Context context = getContext();
            IBinder windowToken = null;
            if (context != null) {
                systemService = context.getSystemService("input_method");
            } else {
                systemService = null;
            }
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            AppCompatEditText appCompatEditText3 = this.editTextView;
            if (appCompatEditText3 != null) {
                windowToken = appCompatEditText3.getWindowToken();
            }
            inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.inc1.sen7.ui.cus21", "hisofinp", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private final void initView() {
        Observable<Unit> observableThrottleClick;
        Observable<Unit> observableThrottleClick2;
        hideKeyBoard();
        C2184941AWj c2184941AWj = this.mDiyInfo;
        Integer numValueOf = null;
        if (c2184941AWj != null && Integer.valueOf(c2184941AWj.LIZIZ()) != null) {
            TextView textView = this.sendGoldDesc;
            if (textView != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("最高赠送");
                C2184941AWj c2184941AWj2 = this.mDiyInfo;
                if (c2184941AWj2 != null) {
                    numValueOf = Integer.valueOf(c2184941AWj2.LIZIZ());
                }
                sb.append(numValueOf);
                sb.append("金币");
                textView.setText(StringBuilderCache.release(sb));
            }
        } else {
            TextView textView2 = this.sendGoldDesc;
            if (textView2 != null) {
                textView2.setText("最高赠送--金币");
            }
        }
        TextView textView3 = this.goldTotalCount;
        if (textView3 != null) {
            String str = this.mIncomeDataDesc;
            if (str == null) {
                str = "";
            }
            textView3.setText(str);
        }
        ImageView imageView = this.closeBtn;
        if (imageView != null && (observableThrottleClick2 = ViewKt.throttleClick(imageView, 1024L)) != null) {
            observableThrottleClick2.subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 805), 132));
        }
        ConstraintLayout constraintLayout = this.sendGoldBtn;
        if (constraintLayout != null && (observableThrottleClick = ViewKt.throttleClick(constraintLayout, 1024L)) != null) {
            observableThrottleClick.subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 809), 132));
        }
        AppCompatEditText appCompatEditText = this.editTextView;
        if (appCompatEditText != null) {
            appCompatEditText.addTextChangedListener(new TextWatcher() { // from class: X.0WsW
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    try {
                        String string = StringsKt__StringsKt.trim((CharSequence) String.valueOf(editable)).toString();
                        if (string.length() != 0 && !StringsKt__StringsJVMKt.startsWith$default(string, "0", false, 2, null)) {
                            this.a.curAmount = Integer.parseInt(string);
                            this.a.onAmountChange(false);
                            return;
                        }
                        AppCompatEditText appCompatEditText2 = this.a.editTextView;
                        if (appCompatEditText2 != null) {
                            appCompatEditText2.removeTextChangedListener(this);
                        }
                        AppCompatEditText appCompatEditText3 = this.a.editTextView;
                        if (appCompatEditText3 != null) {
                            appCompatEditText3.setText("");
                        }
                        AppCompatEditText appCompatEditText4 = this.a.editTextView;
                        if (appCompatEditText4 != null) {
                            appCompatEditText4.addTextChangedListener(this);
                        }
                        CustomSendGoldFragment customSendGoldFragment = this.a;
                        customSendGoldFragment.curAmount = 0;
                        customSendGoldFragment.onAmountChange(true);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.inc1.sen7.ui.CustomSendGoldFragment$initView$3", "aftecha1", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        AppCompatEditText appCompatEditText2 = this.editTextView;
        if (appCompatEditText2 != null) {
            appCompatEditText2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.1AWd
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    String authorUid;
                    if (z) {
                        CustomSendGoldFragment customSendGoldFragment = this.a;
                        String str2 = customSendGoldFragment.mEventType;
                        Aweme aweme = customSendGoldFragment.mAweme;
                        String aid = null;
                        if (aweme != null) {
                            authorUid = aweme.getAuthorUid();
                        } else {
                            authorUid = null;
                        }
                        Aweme aweme2 = this.a.mAweme;
                        if (aweme2 != null) {
                            aid = aweme2.getAid();
                        }
                        String str3 = this.a.mSendType;
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        if (str2 == null) {
                            str2 = "";
                        }
                        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
                        if (authorUid == null) {
                            authorUid = "";
                        }
                        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
                        if (aid == null) {
                            aid = "";
                        }
                        eventMapBuilderNewBuilder.appendParam("item_id", aid);
                        if (str3 == null) {
                            str3 = "";
                        }
                        eventMapBuilderNewBuilder.appendParam("send_type", str3);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("send_gold_coins_custom_amount_edit", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_social.sendgold.SendGoldEvent", "com.ss.android.ugc.incentive_social.sendgold.SendGoldEvent", "sendGoldCoinsCustomAmountEditEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
                    }
                }
            });
        }
        showSoftInput();
    }

    public final int parseEffectId(String str) {
        if (str == null) {
            return -1;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -1074341483) {
            if (iHashCode != 107348) {
                if (iHashCode != 3202466 || !str.equals("high")) {
                    return -1;
                }
                return 2;
            }
            if (!str.equals("low")) {
                return -1;
            }
            return 0;
        }
        if (!str.equals("middle")) {
            return -1;
        }
        return 1;
    }

    public final void onAmountChange(boolean z) {
        if (z) {
            ConstraintLayout constraintLayout = this.sendGoldBtn;
            if (constraintLayout != null) {
                constraintLayout.setEnabled(false);
            }
            TextView textView = this.sendGoldBtnText;
            if (textView != null) {
                textView.setText("立即赠送");
                return;
            }
            return;
        }
        int i = this.curAmount;
        if (i < 1) {
            ConstraintLayout constraintLayout2 = this.sendGoldBtn;
            if (constraintLayout2 != null) {
                constraintLayout2.setEnabled(false);
            }
            TextView textView2 = this.sendGoldBtnText;
            if (textView2 == null) {
                return;
            }
            textView2.setText("立即赠送");
            return;
        }
        if (i > this.mAccountBalance) {
            ConstraintLayout constraintLayout3 = this.sendGoldBtn;
            if (constraintLayout3 != null) {
                constraintLayout3.setEnabled(false);
            }
            TextView textView3 = this.sendGoldBtnText;
            if (textView3 == null) {
                return;
            }
            textView3.setText("金币余额不足");
            return;
        }
        if (i > this.mLimitScoreAmount) {
            ConstraintLayout constraintLayout4 = this.sendGoldBtn;
            if (constraintLayout4 != null) {
                constraintLayout4.setEnabled(false);
            }
            TextView textView4 = this.sendGoldBtnText;
            if (textView4 == null) {
                return;
            }
            textView4.setText("赠送金额过高");
            return;
        }
        ConstraintLayout constraintLayout5 = this.sendGoldBtn;
        if (constraintLayout5 != null) {
            constraintLayout5.setEnabled(true);
        }
        TextView textView5 = this.sendGoldBtnText;
        if (textView5 == null) {
            return;
        }
        textView5.setText("立即赠送");
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        String aid;
        String authorUid;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        if (this.isSuccess && this.mReceiveUid == null) {
            C1311400k7b mViewModel = getMViewModel();
            if (mViewModel != null) {
                Aweme aweme = this.mAweme;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                boolean z = this.isSuccess;
                int i = this.mEffectId;
                int i2 = this.curAmount;
                Aweme aweme2 = this.mAweme;
                if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
                    authorUid = "";
                }
                mViewModel.a.postValue(new C2184971AWm(aid, i, z, false, authorUid, i2));
            }
            this.isSuccess = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String authorUid;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.rootLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fj2);
        this.editTextView = (AppCompatEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fhy);
        this.goldTotalCount = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fij);
        this.sendGoldDesc = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fj1);
        this.closeBtn = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fj0);
        this.sendGoldBtn = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xsl);
        this.sendGoldBtnText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xsn);
        this.loadingView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xsm);
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        this.animation = rotateAnimation;
        rotateAnimation.setDuration(800L);
        rotateAnimation.setFillAfter(true);
        rotateAnimation.setInterpolator(new LinearInterpolator());
        rotateAnimation.setRepeatMode(1);
        rotateAnimation.setRepeatCount(-1);
        String aid = null;
        onAmountChange(false);
        initView();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ViewTreeObserverOnGlobalLayoutListenerC849250XDc viewTreeObserverOnGlobalLayoutListenerC849250XDc = new ViewTreeObserverOnGlobalLayoutListenerC849250XDc(activity);
            viewTreeObserverOnGlobalLayoutListenerC849250XDc.d = ScreenUtils.getFullScreenHeight(viewTreeObserverOnGlobalLayoutListenerC849250XDc.a);
            viewTreeObserverOnGlobalLayoutListenerC849250XDc.e = Boolean.TRUE;
            if (!viewTreeObserverOnGlobalLayoutListenerC849250XDc.isShowing()) {
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(viewTreeObserverOnGlobalLayoutListenerC849250XDc.a.getWindow());
                TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, new ARunnableS157S0200000_20(viewTreeObserverOnGlobalLayoutListenerC849250XDc, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 7));
            }
            this.keyboardHeightProvider = viewTreeObserverOnGlobalLayoutListenerC849250XDc;
        }
        ViewTreeObserverOnGlobalLayoutListenerC849250XDc viewTreeObserverOnGlobalLayoutListenerC849250XDc2 = this.keyboardHeightProvider;
        if (viewTreeObserverOnGlobalLayoutListenerC849250XDc2 != null) {
            viewTreeObserverOnGlobalLayoutListenerC849250XDc2.c = new InterfaceC849260XDd() { // from class: X.0XDe
                @Override // X.InterfaceC849260XDd
                public final void onSoftInputHeightChanged(int i) {
                    ViewGroup.LayoutParams layoutParams;
                    ConstraintLayout constraintLayout = this.LIZ.rootLayout;
                    if (constraintLayout != null) {
                        layoutParams = constraintLayout.getLayoutParams();
                    } else {
                        layoutParams = null;
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    if (marginLayoutParams != null) {
                        marginLayoutParams.bottomMargin = i;
                    }
                    ConstraintLayout constraintLayout2 = this.LIZ.rootLayout;
                    if (constraintLayout2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout2, marginLayoutParams);
                    }
                }
            };
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
        String str = this.mEventType;
        Aweme aweme = this.mAweme;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        Aweme aweme2 = this.mAweme;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        }
        String str2 = this.mSendType;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (authorUid == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (aid == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("item_id", aid);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("send_type", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("send_gold_coins_custom_amount_board_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_social.sendgold.SendGoldEvent", "com.ss.android.ugc.incentive_social.sendgold.SendGoldEvent", "sendGoldCoinsCustomBoardShowEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d148b, viewGroup, false);
    }
}
