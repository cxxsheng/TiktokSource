package com.lynx.tasm.behavior.herotransition;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.lynx.tasm.animation.AnimationInfo;
import com.lynx.tasm.animation.keyframe.LynxKeyframeAnimator;
import com.lynx.tasm.behavior.herotransition.HeroTransitionManager;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.UIBody;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;

/* loaded from: classes46.dex */
public class HeroAnimOwner {
    public HashMap<String, LynxKeyframeAnimator.LynxAnimationListener> animListeners = new HashMap<>();
    public AnimationInfo mEnterAnimName;
    public volatile boolean mEnterAnimating;
    public AnimationInfo mExitAnimName;
    public volatile boolean mExitAnimating;
    public final LynxUI mLynxUI;
    public int mOriginIndex;
    public ViewGroup mOriginParent;
    public UIGroup mOriginParentUI;
    public AnimationInfo mPauseAnimName;
    public AnimationInfo mResumeAnimName;
    public String mSharedElementName;

    private boolean isAnimating() {
        if (!this.mEnterAnimating && !this.mExitAnimating) {
            return false;
        }
        return true;
    }

    public void executePauseAnim() {
        AnimationInfo animationInfo;
        if (HeroTransitionManager.inst().isSharedTransitionEnable() && !isAnimating() && (animationInfo = this.mPauseAnimName) != null) {
            this.mLynxUI.setAnimation(animationInfo);
            if (this.mLynxUI.getKeyframeManager() != null) {
                this.mLynxUI.getKeyframeManager().notifyAnimationUpdated();
            }
        }
    }

    public void executeResumeAnim() {
        AnimationInfo animationInfo;
        if (HeroTransitionManager.inst().isSharedTransitionEnable() && !isAnimating() && (animationInfo = this.mResumeAnimName) != null) {
            this.mLynxUI.setAnimation(animationInfo);
            if (this.mLynxUI.getKeyframeManager() != null) {
                this.mLynxUI.getKeyframeManager().notifyAnimationUpdated();
            }
        }
    }

    private void applyFakeSharedElementExit() {
        ViewGroup viewGroup = (ViewGroup) this.mLynxUI.getLynxContext().getUIBody().getBodyView().getRootView();
        View view = this.mLynxUI.getView();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, new int[2]);
        ViewParent parent = view.getParent();
        if (parent != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
        }
        viewGroup.addView(view);
        this.mLynxUI.setAnimation(this.mExitAnimName);
        if (this.mLynxUI.getKeyframeManager() != null) {
            this.mLynxUI.getKeyframeManager().notifyAnimationUpdated();
        }
    }

    public void resetToLynxView() {
        View view;
        if (this.mOriginParent == null || (view = this.mLynxUI.getView()) == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.mOriginParent, iArr);
        this.mOriginParentUI.removeChild(this.mLynxUI);
        this.mOriginParentUI.insertChild(this.mLynxUI, this.mOriginIndex);
        int left = view.getLeft() + iArr[0];
        int top = view.getTop() - iArr[1];
        LynxUI lynxUI = this.mLynxUI;
        lynxUI.updateLayout(left, top, layoutParams.width, layoutParams.height, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, lynxUI.getBound());
    }

    public void setEnterAnim(AnimationInfo animationInfo) {
        this.mEnterAnimName = animationInfo;
    }

    public void setExitAnim(AnimationInfo animationInfo) {
        this.mExitAnimName = animationInfo;
    }

    public void setPauseAnim(AnimationInfo animationInfo) {
        this.mPauseAnimName = animationInfo;
    }

    public void setResumeAnim(AnimationInfo animationInfo) {
        this.mResumeAnimName = animationInfo;
    }

    public HeroAnimOwner(LynxUI lynxUI) {
        this.mLynxUI = lynxUI;
    }

    public void setSharedElementName(String str) {
        this.mSharedElementName = str;
        HeroTransitionManager.inst().registerHasSharedElementLynxUI(this.mLynxUI, str);
    }

    public void onAnimationEnd(String str) {
        LynxKeyframeAnimator.LynxAnimationListener lynxAnimationListener = this.animListeners.get(str);
        if (lynxAnimationListener != null) {
            lynxAnimationListener.onAnimationEnd(str);
            this.animListeners.remove(str);
        }
    }

    public void executeEnterAnim(final HeroTransitionManager.LynxViewEnterFinishListener lynxViewEnterFinishListener) {
        AnimationInfo animationInfo;
        if (HeroTransitionManager.inst().isSharedTransitionEnable() && !isAnimating() && (animationInfo = this.mEnterAnimName) != null) {
            if (this.mSharedElementName != null) {
                this.mEnterAnimating = true;
                applyFakeSharedElementEnter(this.mSharedElementName);
                this.animListeners.put(this.mEnterAnimName.getName(), new LynxKeyframeAnimator.LynxAnimationListener() { // from class: com.lynx.tasm.behavior.herotransition.HeroAnimOwner.4
                    @Override // com.lynx.tasm.animation.keyframe.LynxKeyframeAnimator.LynxAnimationListener
                    public void onAnimationEnd(String str) {
                        HeroAnimOwner.this.animListeners.remove(str);
                        HeroAnimOwner.this.resetToLynxView();
                        HeroTransitionManager.LynxViewEnterFinishListener lynxViewEnterFinishListener2 = lynxViewEnterFinishListener;
                        if (lynxViewEnterFinishListener2 != null) {
                            lynxViewEnterFinishListener2.onLynxViewEntered();
                        }
                        HeroAnimOwner.this.mEnterAnimating = false;
                    }
                });
            } else {
                this.mLynxUI.setAnimation(animationInfo);
                if (this.mLynxUI.getKeyframeManager() == null) {
                    return;
                }
                this.mLynxUI.getKeyframeManager().notifyAnimationUpdated();
            }
        }
    }

    public void executeExitAnim(final HeroTransitionManager.LynxViewExitFinishListener lynxViewExitFinishListener) {
        AnimationInfo animationInfo;
        if (HeroTransitionManager.inst().isSharedTransitionEnable() && !isAnimating() && (animationInfo = this.mExitAnimName) != null) {
            this.animListeners.put(animationInfo.getName(), new LynxKeyframeAnimator.LynxAnimationListener() { // from class: com.lynx.tasm.behavior.herotransition.HeroAnimOwner.3
                @Override // com.lynx.tasm.animation.keyframe.LynxKeyframeAnimator.LynxAnimationListener
                public void onAnimationEnd(String str) {
                    HeroAnimOwner.this.animListeners.remove(str);
                    View view = HeroAnimOwner.this.mLynxUI.getView();
                    if (view == null) {
                        return;
                    }
                    ViewParent parent = view.getParent();
                    if (parent != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
                    }
                    HeroTransitionManager.LynxViewExitFinishListener lynxViewExitFinishListener2 = lynxViewExitFinishListener;
                    if (lynxViewExitFinishListener2 != null) {
                        lynxViewExitFinishListener2.onLynxViewExited();
                    }
                    HeroAnimOwner.this.mExitAnimating = false;
                }
            });
            if (this.mSharedElementName != null) {
                this.mExitAnimating = true;
                applyFakeSharedElementExit();
            } else {
                this.mLynxUI.setAnimation(this.mExitAnimName);
                if (this.mLynxUI.getKeyframeManager() == null) {
                    return;
                }
                this.mLynxUI.getKeyframeManager().notifyAnimationUpdated();
            }
        }
    }

    private <T extends View> void applyFakeSharedElementEnter(String str) {
        View sharedElementByTag = HeroTransitionManager.inst().getSharedElementByTag(str, this.mLynxUI);
        UIBody.UIBodyView bodyView = this.mLynxUI.getLynxContext().getUIBody().getBodyView();
        if (bodyView != null) {
            View view = this.mLynxUI.getView();
            if (sharedElementByTag != null) {
                view.setVisibility(sharedElementByTag.getVisibility());
                view.setAlpha(sharedElementByTag.getAlpha());
                view.setTranslationX(sharedElementByTag.getTranslationX());
                view.setTranslationY(sharedElementByTag.getTranslationY());
                view.setRotation(sharedElementByTag.getRotation());
                view.setRotationX(sharedElementByTag.getRotationX());
                view.setRotationY(sharedElementByTag.getRotationY());
                view.setScaleX(sharedElementByTag.getScaleX());
                view.setScaleY(sharedElementByTag.getScaleY());
                int width = sharedElementByTag.getWidth();
                int height = sharedElementByTag.getHeight();
                if (bodyView.getRootView() instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) bodyView.getRootView();
                    if (view.getParent() != null) {
                        ViewGroup viewGroup2 = (ViewGroup) view.getParent();
                        this.mOriginParent = viewGroup2;
                        int childCount = viewGroup2.getChildCount();
                        int i = 0;
                        while (true) {
                            if (i >= childCount) {
                                break;
                            }
                            if (view == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.mOriginParent, i)) {
                                this.mOriginIndex = i;
                                break;
                            }
                            i++;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.mOriginParent, view);
                        this.mOriginParentUI = (UIGroup) this.mLynxUI.getParent();
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(width, height);
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(sharedElementByTag, iArr);
                    marginLayoutParams.setMargins(iArr[0], iArr[1], 0, 0);
                    viewGroup.addView(view, marginLayoutParams);
                    UIThreadUtils.runOnUiThread(new Runnable() { // from class: com.lynx.tasm.behavior.herotransition.HeroAnimOwner.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            HeroAnimOwner heroAnimOwner = HeroAnimOwner.this;
                            heroAnimOwner.mLynxUI.setAnimation(heroAnimOwner.mEnterAnimName);
                            HeroAnimOwner.this.mLynxUI.requestLayout();
                        }
                    });
                    return;
                }
                return;
            }
            UIThreadUtils.runOnUiThread(new Runnable() { // from class: com.lynx.tasm.behavior.herotransition.HeroAnimOwner.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    HeroAnimOwner heroAnimOwner = HeroAnimOwner.this;
                    heroAnimOwner.mLynxUI.setAnimation(heroAnimOwner.mEnterAnimName);
                    if (HeroAnimOwner.this.mLynxUI.getKeyframeManager() != null) {
                        HeroAnimOwner.this.mLynxUI.getKeyframeManager().notifyAnimationUpdated();
                    }
                }
            });
        }
    }
}
