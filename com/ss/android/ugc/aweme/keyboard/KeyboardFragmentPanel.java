package com.ss.android.ugc.aweme.keyboard;

import X.AbstractC1970207gv;
import X.C0BW0;
import X.C1053000dOp;
import X.C1055080dSB;
import X.ViewTreeObserverOnGlobalLayoutListenerC1059220dYr;
import Y.AUListenerS209S0100000_24;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.util.Property;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.experiment.CommentFixKeyboardLeakMemorySettings;
import com.ss.android.ugc.aweme.experiment.CommentKeyboardFragmentPanelLeakSettings;
import com.ss.android.ugc.aweme.keyboard.KeyboardFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.lang.ref.WeakReference;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public abstract class KeyboardFragmentPanel extends AbstractC1970207gv {
    public FragmentActivity activity;
    public WeakReference<FragmentActivity> activityWef;
    public KeyboardFragment fragment;
    public WeakReference<KeyboardFragment> fragmentWef;
    public boolean isFragmentShowing;
    public final C1055080dSB keyboardConfig;

    public void onActivityResult(int i, int i2, Intent intent) {
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    @Deprecated(message = "废弃，当前框架无需实验/调用")
    public void onAttach(Activity activity, Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    public void onFadeInAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    public void onFragmentHide() {
        this.isFragmentShowing = false;
    }

    public void onFragmentShow() {
        this.isFragmentShowing = true;
    }

    public void onKeyboardState(boolean z, int i, boolean z2) {
    }

    public void updateData() {
    }

    public void updateView() {
    }

    public final WeakReference<FragmentActivity> getActivityWef() {
        return this.activityWef;
    }

    public final WeakReference<KeyboardFragment> getFragmentWef() {
        return this.fragmentWef;
    }

    public final C1055080dSB getKeyboardConfig() {
        return this.keyboardConfig;
    }

    public final boolean isFragmentShowing() {
        return this.isFragmentShowing;
    }

    public final View getView() {
        KeyboardFragment fragment = getFragment();
        if (fragment != null) {
            return fragment.getView();
        }
        return null;
    }

    @Override // X.AbstractC1970207gv
    public final FragmentActivity getActivity() {
        FragmentActivity fragmentActivity = this.activity;
        if (fragmentActivity == null) {
            WeakReference<FragmentActivity> weakReference = this.activityWef;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }
        return fragmentActivity;
    }

    @Override // X.AbstractC1970207gv
    public final KeyboardFragment getFragment() {
        KeyboardFragment keyboardFragment = this.fragment;
        if (keyboardFragment == null) {
            WeakReference<KeyboardFragment> weakReference = this.fragmentWef;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }
        return keyboardFragment;
    }

    public void hideFragment() {
        Animator animator;
        Animator animator2;
        ValueAnimator valueAnimator;
        FragmentManager supportFragmentManager;
        Fragment fragmentFindFragmentByTag;
        DialogFragment dialogFragment;
        FragmentManager supportFragmentManager2;
        Activity activity;
        C1053000dOp.LJI("BaseKeyboardPanel#hideFragment");
        final KeyboardFragment fragment = getFragment();
        if (fragment != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("KeyboardFragment#hide, destroyWhenHide=");
            sb.append(fragment.c.LJII);
            C1053000dOp.LJI(StringBuilderCache.release(sb));
            fragment.k.onFragmentHide();
            ViewTreeObserverOnGlobalLayoutListenerC1059220dYr viewTreeObserverOnGlobalLayoutListenerC1059220dYr = fragment.d;
            Fragment fragmentFindFragmentByTag2 = null;
            if (viewTreeObserverOnGlobalLayoutListenerC1059220dYr != null) {
                C1053000dOp.LJI("KeyboardPopupWindow#release");
                viewTreeObserverOnGlobalLayoutListenerC1059220dYr.f = 0;
                viewTreeObserverOnGlobalLayoutListenerC1059220dYr.e = false;
                QmiHandler.removeCallbacksAndMessages2(viewTreeObserverOnGlobalLayoutListenerC1059220dYr.i, null);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC1059220dYr.getContentView().getViewTreeObserver(), viewTreeObserverOnGlobalLayoutListenerC1059220dYr);
                Context context = viewTreeObserverOnGlobalLayoutListenerC1059220dYr.a;
                if ((context instanceof Activity) && (activity = (Activity) context) != null && !activity.isFinishing()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(viewTreeObserverOnGlobalLayoutListenerC1059220dYr);
                }
                if (CommentFixKeyboardLeakMemorySettings.LIZ()) {
                    TimonTransmit.android_view_View_removeCallbacks(viewTreeObserverOnGlobalLayoutListenerC1059220dYr.b, viewTreeObserverOnGlobalLayoutListenerC1059220dYr.r);
                }
                viewTreeObserverOnGlobalLayoutListenerC1059220dYr.r = null;
            }
            if (fragment.c.LJII) {
                KeyboardTag tag = KeyboardTag.COMMENT;
                FragmentActivity activity2 = fragment.getActivity();
                Intrinsics.checkNotNullParameter(tag, "tag");
                if (activity2 != null && (supportFragmentManager2 = activity2.getSupportFragmentManager()) != null) {
                    fragmentFindFragmentByTag2 = supportFragmentManager2.findFragmentByTag("Comment_Input_Dialog");
                }
                if ((fragmentFindFragmentByTag2 instanceof DialogFragment) && (dialogFragment = (DialogFragment) fragmentFindFragmentByTag2) != null) {
                    dialogFragment.dismissAllowingStateLoss();
                }
                if (activity2 != null && (supportFragmentManager = activity2.getSupportFragmentManager()) != null && (fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(tag.toString())) != null) {
                    FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                    fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                    return;
                }
                return;
            }
            ValueAnimator valueAnimator2 = fragment.e;
            if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = fragment.e) != null) {
                valueAnimator.cancel();
            }
            Animator animator3 = fragment.f;
            if (animator3 != null && animator3.isRunning() && (animator2 = fragment.f) != null) {
                animator2.cancel();
            }
            Animator animator4 = fragment.g;
            if (animator4 != null && animator4.isRunning() && (animator = fragment.g) != null) {
                animator.cancel();
            }
            ObjectAnimator duration = ObjectAnimator.ofFloat(fragment.getView(), (Property<View, Float>) View.TRANSLATION_Y, TypedValue.applyDimension(1, 300, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())).setDuration(150L);
            fragment.g = duration;
            if (duration != null) {
                duration.setInterpolator((Interpolator) fragment.h.getValue());
            }
            Animator animator5 = fragment.g;
            if (animator5 != null) {
                TimonTransmit.android_animation_Animator_addListener(animator5, new Animator.AnimatorListener() { // from class: X.0dXu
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
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        View view = fragment.getView();
                        if (view != null) {
                            view.setVisibility(8);
                        }
                    }
                });
            }
            Animator animator6 = fragment.g;
            if (animator6 == null) {
                return;
            }
            animator6.start();
        }
    }

    public void showFragment() {
        boolean z;
        Animator animator;
        Animator animator2;
        ValueAnimator valueAnimator;
        C1053000dOp.LJI("BaseKeyboardPanel#showFragment");
        final KeyboardFragment fragment = getFragment();
        if (fragment != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("KeyboardFragment#show, viewIsNull=");
            if (fragment.getView() == null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            C1053000dOp.LJI(StringBuilderCache.release(sb));
            if (fragment.getView() != null) {
                fragment.k.updateData();
                fragment.k.updateView();
                ViewTreeObserverOnGlobalLayoutListenerC1059220dYr viewTreeObserverOnGlobalLayoutListenerC1059220dYr = fragment.d;
                if (viewTreeObserverOnGlobalLayoutListenerC1059220dYr != null) {
                    viewTreeObserverOnGlobalLayoutListenerC1059220dYr.LIZ();
                }
                ValueAnimator valueAnimator2 = fragment.e;
                if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = fragment.e) != null) {
                    valueAnimator.cancel();
                }
                Animator animator3 = fragment.f;
                if (animator3 != null && animator3.isRunning() && (animator2 = fragment.f) != null) {
                    animator2.cancel();
                }
                Animator animator4 = fragment.g;
                if (animator4 != null && animator4.isRunning() && (animator = fragment.g) != null) {
                    animator.cancel();
                }
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(fragment.getView(), (Property<View, Float>) View.TRANSLATION_Y, 0.0f);
                fragment.f = objectAnimatorOfFloat;
                if (!fragment.c.LJ) {
                    if (objectAnimatorOfFloat != null) {
                        objectAnimatorOfFloat.setDuration(150L);
                    }
                    Animator animator5 = fragment.f;
                    if (animator5 != null) {
                        animator5.setInterpolator((Interpolator) fragment.h.getValue());
                    }
                } else {
                    View view = fragment.getView();
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 100);
                    fragment.e = valueAnimatorOfInt;
                    if (valueAnimatorOfInt != null) {
                        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
                    }
                    ValueAnimator valueAnimator3 = fragment.e;
                    if (valueAnimator3 != null) {
                        valueAnimator3.addUpdateListener(new AUListenerS209S0100000_24(fragment, 40));
                    }
                    ValueAnimator valueAnimator4 = fragment.e;
                    if (valueAnimator4 != null) {
                        valueAnimator4.setDuration(200L);
                    }
                    ValueAnimator valueAnimator5 = fragment.e;
                    if (valueAnimator5 != null) {
                        valueAnimator5.start();
                    }
                    Animator animator6 = fragment.f;
                    if (animator6 != null) {
                        animator6.setDuration(200L);
                    }
                    Animator animator7 = fragment.f;
                    if (animator7 != null) {
                        animator7.setInterpolator((Interpolator) fragment.j.getValue());
                    }
                }
                Animator animator8 = fragment.f;
                if (animator8 != null) {
                    TimonTransmit.android_animation_Animator_addListener(animator8, new Animator.AnimatorListener() { // from class: X.0dXY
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
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            fragment.k.onFadeInAnimationEnd(animation);
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            View view2;
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            KeyboardFragment keyboardFragment = fragment;
                            if (!keyboardFragment.c.LJ && (view2 = keyboardFragment.getView()) != null) {
                                view2.setVisibility(0);
                            }
                            fragment.k.onFragmentShow();
                        }
                    });
                }
                Animator animator9 = fragment.f;
                if (animator9 != null) {
                    animator9.start();
                }
            }
        }
    }

    public final void setActivity(FragmentActivity fragmentActivity) {
        this.activity = fragmentActivity;
    }

    public final void setActivityWef(WeakReference<FragmentActivity> weakReference) {
        this.activityWef = weakReference;
    }

    public final void setFragment(KeyboardFragment keyboardFragment) {
        this.fragment = keyboardFragment;
    }

    public final void setFragmentShowing(boolean z) {
        this.isFragmentShowing = z;
    }

    public final void setFragmentWef(WeakReference<KeyboardFragment> weakReference) {
        this.fragmentWef = weakReference;
    }

    public final void closeKeyboard(EditText editText) {
        C0BW0.LIZ(getActivity(), editText);
    }

    public final void requestEditFocus(EditText editText) {
        Boolean boolValueOf;
        Integer numValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        if (editText != null) {
            editText.setFocusableInTouchMode(true);
            editText.setFocusable(true);
        }
        Boolean boolValueOf4 = null;
        if (editText != null) {
            boolValueOf = Boolean.valueOf(editText.requestFocus());
        } else {
            boolValueOf = null;
        }
        if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("input request edit focus failed, visible=");
            if (editText != null) {
                numValueOf = Integer.valueOf(editText.getVisibility());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(", enable=");
            if (editText != null) {
                boolValueOf2 = Boolean.valueOf(editText.isEnabled());
            } else {
                boolValueOf2 = null;
            }
            sb.append(boolValueOf2);
            sb.append(", focusable=");
            if (editText != null) {
                boolValueOf3 = Boolean.valueOf(editText.isFocusable());
            } else {
                boolValueOf3 = null;
            }
            sb.append(boolValueOf3);
            sb.append(", focusableInTouch=");
            if (editText != null) {
                boolValueOf4 = Boolean.valueOf(editText.isFocusableInTouchMode());
            }
            sb.append(boolValueOf4);
            Ensure.ensureNotReachHere(new IllegalStateException(StringBuilderCache.release(sb)), "publishExceptionMonitor");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("BaseKeyboardPanel: reqFocusRes=");
        sb2.append(boolValueOf);
        C1053000dOp.LJI(StringBuilderCache.release(sb2));
    }

    public KeyboardFragmentPanel(KeyboardFragment keyboardFragment, FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(keyboardFragment, "keyboardFragment");
        this.keyboardConfig = keyboardFragment.c;
        if (CommentKeyboardFragmentPanelLeakSettings.LIZ()) {
            if (fragmentActivity != null) {
                this.activityWef = new WeakReference<>(fragmentActivity);
            }
            this.fragmentWef = new WeakReference<>(keyboardFragment);
        } else {
            this.activity = fragmentActivity;
            this.fragment = keyboardFragment;
        }
    }

    public final void openKeyboard(final EditText editText, final boolean z, long j, boolean z2) {
        View view;
        if (editText != null || ((view = getView()) != null && (editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, this.keyboardConfig.LIZLLL)) != null)) {
            TimonTransmit.android_view_View_postDelayed(editText, new Runnable() { // from class: X.0dXZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Boolean boolValueOf;
                    int i;
                    Object systemService;
                    boolean zShowSoftInput;
                    int i2;
                    InputMethodManager inputMethodManager;
                    int i3;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("BaseKeyboardPanel: openKeyboard=");
                    sb.append(z);
                    sb.append(", hasFocus=");
                    sb.append(editText.hasFocus());
                    sb.append(", focusable=");
                    EditText editText2 = editText;
                    IBinder windowToken = null;
                    if (editText2 != null) {
                        boolValueOf = Boolean.valueOf(editText2.isFocusable());
                    } else {
                        boolValueOf = null;
                    }
                    sb.append(boolValueOf);
                    C1053000dOp.LJI(StringBuilderCache.release(sb));
                    if (z) {
                        this.requestEditFocus(editText);
                        EditText editText3 = editText;
                        FragmentActivity activity = this.getActivity();
                        Object systemService2 = AppContextManager.INSTANCE.getApplicationContext().getSystemService("input_method");
                        Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                        InputMethodManager inputMethodManager2 = (InputMethodManager) systemService2;
                        boolean z3 = C153000bV.LIZ;
                        boolean z4 = C153300bY.LIZ;
                        int i4 = 2;
                        if (z4 && C153000bV.LIZ) {
                            i = 2;
                        } else {
                            i = 1;
                        }
                        if (!inputMethodManager2.showSoftInput(editText3, i)) {
                            if (activity != null) {
                                systemService = activity.getSystemService("input_method");
                            } else {
                                systemService = null;
                            }
                            if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
                                if (C153500ba.LIZ && C153000bV.LIZ) {
                                    i3 = 2;
                                } else {
                                    i3 = 1;
                                }
                                zShowSoftInput = inputMethodManager.showSoftInput(editText3, i3);
                            } else {
                                zShowSoftInput = false;
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("finalRes=");
                            sb2.append(zShowSoftInput);
                            sb2.append(", showFlag=");
                            if (z4 && C153000bV.LIZ) {
                                i2 = 2;
                            } else {
                                i2 = 1;
                            }
                            sb2.append(i2);
                            sb2.append(", backupFlag=");
                            if (!C153500ba.LIZ || !C153000bV.LIZ) {
                                i4 = 1;
                            }
                            sb2.append(i4);
                            String strRelease = StringBuilderCache.release(sb2);
                            if (C153000bV.LIZ) {
                                Ensure.ensureNotReachHere(new Exception("CommentFixKeyboardNotShowExp"), strRelease);
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("Application BaseKeyboardPanel#hide openKeyboardImplicit retry by fragment context ");
                            sb3.append(strRelease);
                            sb3.append(' ');
                            if (editText3 != null) {
                                windowToken = editText3.getWindowToken();
                            }
                            sb3.append(windowToken);
                            C1053000dOp.LJI(StringBuilderCache.release(sb3));
                            return;
                        }
                        return;
                    }
                    C0BW0.LIZ(this.getActivity(), editText);
                }
            }, j);
        }
    }

    public static /* synthetic */ void onKeyboardState$default(KeyboardFragmentPanel keyboardFragmentPanel, boolean z, int i, boolean z2, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                i = -1;
            }
            if ((i2 & 4) != 0) {
                z2 = false;
            }
            keyboardFragmentPanel.onKeyboardState(z, i, z2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onKeyboardState");
    }
}
