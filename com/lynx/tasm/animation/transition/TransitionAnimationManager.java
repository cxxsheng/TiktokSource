package com.lynx.tasm.animation.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.FloatEvaluator;
import android.animation.ValueAnimator;
import android.util.SparseArray;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.animation.AnimationConstant;
import com.lynx.tasm.animation.AnimationInfo;
import com.lynx.tasm.animation.InterpolatorFactory;
import com.lynx.tasm.animation.PropertyFactory;
import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.UIShadowProxy;
import com.lynx.tasm.behavior.ui.utils.TransformProps;
import com.lynx.tasm.event.LynxCustomEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class TransitionAnimationManager {
    public final LynxBaseUI mDelegateUI;
    public boolean mHasAlphaTransition;
    public boolean mHasVisibilityTransition;
    public int mLatestHeight;
    public int mLatestWidth;
    public int mLatestX;
    public int mLatestY;
    public SparseArray<AnimationInfo> mAnimationInfo = new SparseArray<>();
    public final HashMap<Integer, Animator> mRunningAnimators = new HashMap<>();
    public final HashMap<Integer, Animator> mIdleAnimators = new HashMap<>();

    public static class StartListenerForFillModeBoth extends AnimatorListenerAdapter {
        public DelegateAnimatorListener _d_p;

        public StartListenerForFillModeBoth() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            animator.cancel();
        }
    }

    public void onDestroy() {
        endAllAnimators();
    }

    public static class TransitionListener extends AnimatorListenerAdapter {
        public static final Map<String, Object> sEventParams;
        public DelegateAnimatorListener _d_p;
        public int mPropName;
        public WeakReference<LynxBaseUI> mUI;

        static {
            HashMap map = new HashMap();
            sEventParams = map;
            map.put("animation_type", "transition");
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            sendAnimationEvent("transitionend");
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            sendAnimationEvent("transitionstart");
        }

        private void sendAnimationEvent(String str) {
            LynxBaseUI child = this.mUI.get();
            if (child == null) {
                return;
            }
            if (child instanceof UIShadowProxy) {
                child = ((UIShadowProxy) child).getChild();
            }
            if (child.getEvents() != null && child.getEvents().containsKey(str)) {
                Map<String, Object> map = sEventParams;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("transition-");
                sb.append(PropertyFactory.propertyToString(this.mPropName));
                map.put("animation_type", StringBuilderCache.release(sb));
                child.getLynxContext().getEventEmitter().sendCustomEvent(new LynxCustomEvent(child.getSign(), str, map));
            }
        }

        public TransitionListener(LynxBaseUI lynxBaseUI, int i) {
            this.mUI = new WeakReference<>(lynxBaseUI);
            this.mPropName = i;
        }
    }

    public boolean hasAnimationRunning() {
        return !this.mRunningAnimators.isEmpty();
    }

    public boolean containLayoutTransition() {
        if (this.mAnimationInfo.size() != 0) {
            if (containsAnimation(256) || containsAnimation(1024) || containsAnimation(512) || containsAnimation(2048) || containsAnimation(16) || containsAnimation(32)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void endAllAnimators() {
        Iterator it = ((HashMap) this.mRunningAnimators.clone()).values().iterator();
        while (it.hasNext()) {
            ((Animator) it.next()).cancel();
        }
        this.mRunningAnimators.clear();
        this.mIdleAnimators.clear();
    }

    public void endAllLayoutAnimators() {
        endTransitionAnimator(256);
        endTransitionAnimator(1024);
        endTransitionAnimator(512);
        endTransitionAnimator(2048);
        endTransitionAnimator(32);
        endTransitionAnimator(16);
    }

    public void startTransitions() {
        if (this.mIdleAnimators.isEmpty()) {
            return;
        }
        for (Map.Entry<Integer, Animator> entry : this.mIdleAnimators.entrySet()) {
            Animator animator = this.mRunningAnimators.get(entry.getKey());
            if (animator != null) {
                animator.cancel();
            }
            ensureFillModeBoth(entry.getValue());
            entry.getValue().start();
            this.mRunningAnimators.put(entry.getKey(), entry.getValue());
        }
        this.mIdleAnimators.clear();
    }

    public static class LayoutTransitionListener extends TransitionListener {
        public DelegateAnimatorListener _d_p;
        public WeakReference<TransitionAnimationManager> mManager;
        public boolean mShouldSendAnimationEvent;

        @Override // com.lynx.tasm.animation.transition.TransitionAnimationManager.TransitionListener, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.mShouldSendAnimationEvent) {
                super.onAnimationStart(animator);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x008c  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x008f  */
        @Override // com.lynx.tasm.animation.transition.TransitionAnimationManager.TransitionListener, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onAnimationEnd(android.animation.Animator r23) {
            /*
                r22 = this;
                r3 = r22
                boolean r0 = r3.mShouldSendAnimationEvent
                if (r0 == 0) goto Lb
                r0 = r23
                super.onAnimationEnd(r0)
            Lb:
                java.lang.ref.WeakReference<com.lynx.tasm.animation.transition.TransitionAnimationManager> r0 = r3.mManager
                java.lang.Object r2 = r0.get()
                com.lynx.tasm.animation.transition.TransitionAnimationManager r2 = (com.lynx.tasm.animation.transition.TransitionAnimationManager) r2
                java.lang.ref.WeakReference<com.lynx.tasm.behavior.ui.LynxBaseUI> r0 = r3.mUI
                java.lang.Object r4 = r0.get()
                com.lynx.tasm.behavior.ui.LynxBaseUI r4 = (com.lynx.tasm.behavior.ui.LynxBaseUI) r4
                if (r4 == 0) goto L8b
                if (r2 == 0) goto L8b
                java.util.HashMap<java.lang.Integer, android.animation.Animator> r1 = r2.mRunningAnimators
                int r0 = r3.mPropName
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                r1.remove(r0)
                int r5 = r4.getOriginLeft()
                int r6 = r4.getOriginTop()
                int r7 = r4.getWidth()
                int r8 = r4.getHeight()
                int r1 = r3.mPropName
                r0 = 16
                if (r1 == r0) goto L95
                r0 = 32
                if (r1 == r0) goto L92
                r0 = 256(0x100, float:3.59E-43)
                if (r1 == r0) goto L8f
                r0 = 512(0x200, float:7.175E-43)
                if (r1 == r0) goto L8c
                r0 = 1024(0x400, float:1.435E-42)
                if (r1 == r0) goto L8f
                r0 = 2048(0x800, float:2.87E-42)
                if (r1 == r0) goto L8c
            L54:
                int r9 = r4.getPaddingLeft()
                int r10 = r4.getPaddingTop()
                int r11 = r4.getPaddingRight()
                int r12 = r4.getPaddingBottom()
                int r13 = r4.getMarginLeft()
                int r14 = r4.getMarginTop()
                int r15 = r4.getMarginRight()
                int r16 = r4.getMarginBottom()
                int r17 = r4.getBorderLeftWidth()
                int r18 = r4.getBorderTopWidth()
                int r19 = r4.getBorderRightWidth()
                int r20 = r4.getBorderBottomWidth()
                android.graphics.Rect r21 = r4.getBound()
                r4.updateLayout(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            L8b:
                return
            L8c:
                int r6 = r2.mLatestY
                goto L54
            L8f:
                int r5 = r2.mLatestX
                goto L54
            L92:
                int r8 = r2.mLatestHeight
                goto L54
            L95:
                int r7 = r2.mLatestWidth
                goto L54
            */
            throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.animation.transition.TransitionAnimationManager.LayoutTransitionListener.onAnimationEnd(android.animation.Animator):void");
        }

        public LayoutTransitionListener(LynxBaseUI lynxBaseUI, int i, TransitionAnimationManager transitionAnimationManager, boolean z) {
            super(lynxBaseUI, i);
            this.mShouldSendAnimationEvent = true;
            this.mManager = new WeakReference<>(transitionAnimationManager);
            this.mShouldSendAnimationEvent = z;
        }
    }

    private boolean containsAnimation(int i) {
        if (this.mAnimationInfo.indexOfKey(i) >= 0) {
            return true;
        }
        return false;
    }

    public void applyTransformTransition(LynxBaseUI lynxBaseUI) {
        LynxBaseUI lynxBaseUI2 = this.mDelegateUI;
        if (lynxBaseUI2 != null) {
            lynxBaseUI = lynxBaseUI2;
        }
        applyPropertyTransition(lynxBaseUI, 4096, lynxBaseUI.getTransformRaws());
    }

    public TransitionAnimationManager(LynxBaseUI lynxBaseUI) {
        this.mDelegateUI = lynxBaseUI;
    }

    public static boolean hasTransitionAnimation(StylesDiffMap stylesDiffMap) {
        if (!stylesDiffMap.hasKey("transition") && !stylesDiffMap.hasKey(109)) {
            return false;
        }
        return true;
    }

    public boolean containTransition(int i) {
        if (this.mAnimationInfo.size() != 0 && this.mAnimationInfo.get(i) != null) {
            return true;
        }
        return false;
    }

    public void endTransitionAnimator(Integer num) {
        Animator animator = this.mRunningAnimators.get(num);
        if (animator != null) {
            animator.cancel();
            this.mRunningAnimators.remove(num);
        }
    }

    private void ensureFillModeBoth(Animator animator) {
        Animator animatorClone = animator.clone();
        animatorClone.setDuration(10000000L);
        animatorClone.setStartDelay(0L);
        if (animatorClone instanceof AnimatorSet) {
            Iterator<Animator> it = ((AnimatorSet) animatorClone).getChildAnimations().iterator();
            while (it.hasNext()) {
                it.next().removeAllListeners();
            }
        }
        animatorClone.removeAllListeners();
        TimonTransmit.android_animation_Animator_addListener(animatorClone, new StartListenerForFillModeBoth());
        animatorClone.start();
    }

    public boolean isShouldTransitionType(int i) {
        if (i == 8177 || i == 16369 || i == 262129 || i == 262144) {
            return true;
        }
        for (int i2 : AnimationConstant.ALL_PLATFORM_TRANSITION_PROPS_ARR) {
            if (i == i2) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d1 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean initializeFromConfig(com.lynx.react.bridge.ReadableMap r11) {
        /*
            r10 = this;
            r3 = 0
            if (r11 != 0) goto L4
            return r3
        L4:
            java.lang.String r0 = "transition"
            com.lynx.react.bridge.ReadableArray r7 = r11.getArray(r0)
            if (r7 != 0) goto L10
            r10.endAllAnimators()
            return r3
        L10:
            android.util.SparseArray<com.lynx.tasm.animation.AnimationInfo> r4 = r10.mAnimationInfo
            android.util.SparseArray r0 = new android.util.SparseArray
            r0.<init>()
            r10.mAnimationInfo = r0
            r2 = 0
        L1a:
            int r0 = r7.size()
            r5 = 1
            if (r2 >= r0) goto L98
            com.lynx.react.bridge.ReadableArray r8 = r7.getArray(r2)
            int r1 = r8.getInt(r3)
            boolean r0 = r10.isShouldTransitionType(r1)
            if (r0 == 0) goto L6d
            com.lynx.tasm.animation.AnimationInfo r9 = new com.lynx.tasm.animation.AnimationInfo
            r9.<init>()
            r9.setProperty(r1)
            double r5 = r8.getDouble(r5)
            long r0 = (long) r5
            r9.setDuration(r0)
            r0 = 2
            int r0 = r9.setTimingFunction(r8, r0)
            double r5 = r8.getDouble(r0)
            long r0 = (long) r5
            r9.setDelay(r0)
            r9.setOrderIndex(r2)
            int r1 = r9.getProperty()
            r0 = 8177(0x1ff1, float:1.1458E-41)
            if (r1 == r0) goto L70
            r0 = 16369(0x3ff1, float:2.2938E-41)
            if (r1 == r0) goto L70
            r0 = 262129(0x3fff1, float:3.67321E-40)
            if (r1 == r0) goto L70
            r0 = 262144(0x40000, float:3.67342E-40)
            if (r1 == r0) goto L70
            android.util.SparseArray<com.lynx.tasm.animation.AnimationInfo> r1 = r10.mAnimationInfo
            int r0 = r9.getProperty()
            r1.put(r0, r9)
        L6d:
            int r2 = r2 + 1
            goto L1a
        L70:
            android.util.SparseArray<com.lynx.tasm.animation.AnimationInfo> r0 = r10.mAnimationInfo
            r0.clear()
            int[] r8 = com.lynx.tasm.animation.AnimationConstant.ALL_PLATFORM_TRANSITION_PROPS_ARR
            int r7 = r8.length
            r6 = 0
            r1 = 0
        L7a:
            if (r6 >= r7) goto L98
            r0 = r8[r6]
            com.lynx.tasm.animation.AnimationInfo r5 = new com.lynx.tasm.animation.AnimationInfo
            r5.<init>(r9)
            int r2 = r1 + 1
            r5.setOrderIndex(r1)
            r5.setProperty(r0)
            android.util.SparseArray<com.lynx.tasm.animation.AnimationInfo> r1 = r10.mAnimationInfo
            int r0 = r5.getProperty()
            r1.put(r0, r5)
            int r6 = r6 + 1
            r1 = r2
            goto L7a
        L98:
            android.util.SparseArray<com.lynx.tasm.animation.AnimationInfo> r2 = r10.mAnimationInfo
            r1 = 256(0x100, float:3.59E-43)
            r0 = 1024(0x400, float:1.435E-42)
            com.lynx.tasm.animation.AnimationInfo.removeDuplicateAnimation(r2, r1, r0)
            android.util.SparseArray<com.lynx.tasm.animation.AnimationInfo> r2 = r10.mAnimationInfo
            r1 = 512(0x200, float:7.175E-43)
            r0 = 2048(0x800, float:2.87E-42)
            com.lynx.tasm.animation.AnimationInfo.removeDuplicateAnimation(r2, r1, r0)
            if (r4 == 0) goto Lc9
            r2 = 0
        Lad:
            int r0 = r4.size()
            if (r2 >= r0) goto Lc9
            int r1 = r4.keyAt(r2)
            android.util.SparseArray<com.lynx.tasm.animation.AnimationInfo> r0 = r10.mAnimationInfo
            int r0 = r0.indexOfKey(r1)
            if (r0 >= 0) goto Lc6
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            r10.endTransitionAnimator(r0)
        Lc6:
            int r2 = r2 + 1
            goto Lad
        Lc9:
            android.util.SparseArray<com.lynx.tasm.animation.AnimationInfo> r0 = r10.mAnimationInfo
            int r0 = r0.size()
            if (r0 == 0) goto Ld2
            r3 = 1
        Ld2:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.animation.transition.TransitionAnimationManager.initializeFromConfig(com.lynx.react.bridge.ReadableMap):boolean");
    }

    public boolean applyPropertyTransition(LynxBaseUI lynxBaseUI, int i, Object obj) {
        final LynxUI lynxUI;
        int i2;
        if (this.mAnimationInfo.size() == 0 || this.mAnimationInfo.get(i) == null) {
            return false;
        }
        final LynxBaseUI lynxBaseUI2 = this.mDelegateUI;
        if (lynxBaseUI2 == null) {
            lynxBaseUI2 = lynxBaseUI;
        }
        AnimationInfo animationInfo = this.mAnimationInfo.get(i);
        float f = 1.0f;
        if (i != 1) {
            if (i != 64) {
                if (i != 128) {
                    if (i == 4096 && (lynxBaseUI2 instanceof LynxUI)) {
                        final LynxUI lynxUI2 = (LynxUI) lynxBaseUI2;
                        final TransformProps transformPropsProcessTransform = TransformProps.processTransform((List) obj, lynxUI2.getLynxContext().getUIBody().getFontSize(), lynxUI2.getFontSize(), lynxUI2.getLynxContext().getUIBody().getLatestWidth(), lynxUI2.getLynxContext().getUIBody().getLatestHeight(), lynxUI2.getLatestWidth(), lynxUI2.getLatestHeight());
                        if (transformPropsProcessTransform != null) {
                            final float translationX = lynxUI2.getTranslationX();
                            final float translationY = lynxUI2.getTranslationY();
                            final float translationZ = lynxUI2.getView().getTranslationZ();
                            final float rotation = lynxUI2.getView().getRotation();
                            final float rotationX = lynxUI2.getView().getRotationX();
                            final float rotationY = lynxUI2.getView().getRotationY();
                            final float scaleX = lynxUI2.getView().getScaleX();
                            final float scaleY = lynxUI2.getView().getScaleY();
                            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0);
                            this.mIdleAnimators.put(4096, valueAnimatorOfInt);
                            valueAnimatorOfInt.setDuration(animationInfo.getDuration());
                            valueAnimatorOfInt.setInterpolator(InterpolatorFactory.getInterpolator(animationInfo));
                            valueAnimatorOfInt.setStartDelay(animationInfo.getDelay());
                            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new TransitionListener(lynxUI2, i) { // from class: com.lynx.tasm.animation.transition.TransitionAnimationManager.3
                                public DelegateAnimatorListener _d_p;

                                @Override // com.lynx.tasm.animation.transition.TransitionAnimationManager.TransitionListener, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public void onAnimationEnd(Animator animator) {
                                    super.onAnimationEnd(animator);
                                    lynxUI2.getView().setTranslationX(transformPropsProcessTransform.getTranslationX());
                                    lynxUI2.getView().setTranslationY(transformPropsProcessTransform.getTranslationY());
                                    lynxUI2.getView().setTranslationZ(transformPropsProcessTransform.getTranslationZ());
                                    if (lynxUI2.getParent() instanceof UIShadowProxy) {
                                        ((UIShadowProxy) lynxUI2.getParent()).notifyAnimating();
                                    }
                                    lynxUI2.getView().setRotation(transformPropsProcessTransform.getRotation());
                                    lynxUI2.getView().setRotationX(transformPropsProcessTransform.getRotationX());
                                    lynxUI2.getView().setRotationY(transformPropsProcessTransform.getRotationY());
                                    lynxUI2.getView().setScaleX(transformPropsProcessTransform.getScaleX());
                                    lynxUI2.getView().setScaleY(transformPropsProcessTransform.getScaleY());
                                    TransitionAnimationManager.this.mRunningAnimators.remove(4096);
                                }
                            });
                            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lynx.tasm.animation.transition.TransitionAnimationManager.4
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    float animatedFraction = valueAnimator.getAnimatedFraction();
                                    lynxUI2.getView().setTranslationX(translationX + ((transformPropsProcessTransform.getTranslationX() - translationX) * animatedFraction));
                                    lynxUI2.getView().setTranslationY(translationY + ((transformPropsProcessTransform.getTranslationY() - translationY) * animatedFraction));
                                    lynxUI2.getView().setTranslationZ(translationZ + ((transformPropsProcessTransform.getTranslationZ() - translationZ) * animatedFraction));
                                    lynxUI2.getView().setRotation(rotation + ((transformPropsProcessTransform.getRotation() - rotation) * animatedFraction));
                                    lynxUI2.getView().setRotationX(rotationX + ((transformPropsProcessTransform.getRotationX() - rotationX) * animatedFraction));
                                    lynxUI2.getView().setRotationY(rotationY + ((transformPropsProcessTransform.getRotationY() - rotationY) * animatedFraction));
                                    lynxUI2.getView().setScaleX(scaleX + ((transformPropsProcessTransform.getScaleX() - scaleX) * animatedFraction));
                                    lynxUI2.getView().setScaleY(scaleY + (animatedFraction * (transformPropsProcessTransform.getScaleY() - scaleY)));
                                    if (lynxUI2.getParent() instanceof UIShadowProxy) {
                                        ((UIShadowProxy) lynxUI2.getParent()).notifyAnimating();
                                    }
                                }
                            });
                            return true;
                        }
                        return true;
                    }
                    return true;
                }
                if (this.mHasAlphaTransition) {
                    return true;
                }
                if (lynxBaseUI2.getParent() instanceof UIShadowProxy) {
                    lynxUI = (LynxUI) lynxBaseUI2.getParent();
                } else {
                    lynxUI = (LynxUI) lynxBaseUI2;
                }
                int iIntValue = ((Integer) obj).intValue();
                int visibility = lynxUI.getView().getVisibility();
                if (iIntValue == 1) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                if (visibility == i2) {
                    return true;
                }
                this.mHasVisibilityTransition = true;
                final float alpha = lynxUI.getView().getAlpha();
                float f2 = 0.0f;
                if (visibility == 0) {
                    f = 0.0f;
                } else {
                    if ((visibility == 4 || visibility == 8) && i2 == 0) {
                        lynxUI.getView().setAlpha(0.0f);
                    }
                    ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new FloatEvaluator(), Float.valueOf(f2), Float.valueOf(f));
                    valueAnimatorOfObject.setDuration(animationInfo.getDuration());
                    valueAnimatorOfObject.setInterpolator(InterpolatorFactory.getInterpolator(animationInfo));
                    valueAnimatorOfObject.setStartDelay(animationInfo.getDelay());
                    valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lynx.tasm.animation.transition.TransitionAnimationManager.7
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            Object animatedValue = valueAnimator.getAnimatedValue();
                            if (animatedValue != null) {
                                lynxUI.getView().setAlpha(((Float) animatedValue).floatValue());
                            }
                        }
                    });
                    LynxBaseUI lynxBaseUI3 = lynxBaseUI2;
                    final LynxUI lynxUI3 = lynxUI;
                    final int i3 = i2;
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfObject, new TransitionListener(lynxBaseUI3, i) { // from class: com.lynx.tasm.animation.transition.TransitionAnimationManager.8
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationCancel(Animator animator) {
                            super.onAnimationCancel(animator);
                            TransitionAnimationManager.this.mHasVisibilityTransition = false;
                        }

                        @Override // com.lynx.tasm.animation.transition.TransitionAnimationManager.TransitionListener, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationStart(Animator animator) {
                            super.onAnimationStart(animator);
                            lynxUI3.getView().setVisibility(0);
                            TransitionAnimationManager.this.mHasVisibilityTransition = false;
                        }

                        @Override // com.lynx.tasm.animation.transition.TransitionAnimationManager.TransitionListener, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator) {
                            super.onAnimationEnd(animator);
                            lynxUI3.setVisibilityForView(i3);
                            lynxUI3.getView().setAlpha(alpha);
                            TransitionAnimationManager.this.mRunningAnimators.remove(128);
                        }
                    });
                    this.mIdleAnimators.put(128, valueAnimatorOfObject);
                    return true;
                }
                f2 = alpha;
                ValueAnimator valueAnimatorOfObject2 = ValueAnimator.ofObject(new FloatEvaluator(), Float.valueOf(f2), Float.valueOf(f));
                valueAnimatorOfObject2.setDuration(animationInfo.getDuration());
                valueAnimatorOfObject2.setInterpolator(InterpolatorFactory.getInterpolator(animationInfo));
                valueAnimatorOfObject2.setStartDelay(animationInfo.getDelay());
                valueAnimatorOfObject2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lynx.tasm.animation.transition.TransitionAnimationManager.7
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        Object animatedValue = valueAnimator.getAnimatedValue();
                        if (animatedValue != null) {
                            lynxUI.getView().setAlpha(((Float) animatedValue).floatValue());
                        }
                    }
                });
                LynxBaseUI lynxBaseUI32 = lynxBaseUI2;
                final LynxUI lynxUI32 = lynxUI;
                final int i32 = i2;
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfObject2, new TransitionListener(lynxBaseUI32, i) { // from class: com.lynx.tasm.animation.transition.TransitionAnimationManager.8
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                        super.onAnimationCancel(animator);
                        TransitionAnimationManager.this.mHasVisibilityTransition = false;
                    }

                    @Override // com.lynx.tasm.animation.transition.TransitionAnimationManager.TransitionListener, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        super.onAnimationStart(animator);
                        lynxUI32.getView().setVisibility(0);
                        TransitionAnimationManager.this.mHasVisibilityTransition = false;
                    }

                    @Override // com.lynx.tasm.animation.transition.TransitionAnimationManager.TransitionListener, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        lynxUI32.setVisibilityForView(i32);
                        lynxUI32.getView().setAlpha(alpha);
                        TransitionAnimationManager.this.mRunningAnimators.remove(128);
                    }
                });
                this.mIdleAnimators.put(128, valueAnimatorOfObject2);
                return true;
            }
            final int iIntValue2 = ((Integer) obj).intValue();
            ValueAnimator valueAnimatorOfObject3 = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(lynxBaseUI2.getLynxBackground().getBackgroundColor()), Integer.valueOf(iIntValue2));
            this.mIdleAnimators.put(64, valueAnimatorOfObject3);
            valueAnimatorOfObject3.setDuration(Math.round(animationInfo.getDuration()));
            valueAnimatorOfObject3.setInterpolator(InterpolatorFactory.getInterpolator(animationInfo));
            valueAnimatorOfObject3.setStartDelay(animationInfo.getDelay());
            final LynxBaseUI lynxBaseUI4 = lynxBaseUI2;
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfObject3, new TransitionListener(lynxBaseUI2, i) { // from class: com.lynx.tasm.animation.transition.TransitionAnimationManager.1
                public DelegateAnimatorListener _d_p;

                @Override // com.lynx.tasm.animation.transition.TransitionAnimationManager.TransitionListener, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    lynxBaseUI4.getLynxBackground().setBackgroundColor(iIntValue2);
                    lynxBaseUI4.invalidate();
                    TransitionAnimationManager.this.mRunningAnimators.remove(64);
                }
            });
            valueAnimatorOfObject3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lynx.tasm.animation.transition.TransitionAnimationManager.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    Object animatedValue = valueAnimator.getAnimatedValue();
                    if (animatedValue != null) {
                        lynxBaseUI2.getLynxBackground().setBackgroundColor(((Integer) animatedValue).intValue());
                        lynxBaseUI2.invalidate();
                    }
                }
            });
            return true;
        }
        if (this.mHasVisibilityTransition) {
            return true;
        }
        final float fMin = Math.min(((Float) obj).floatValue(), 1.0f);
        final LynxUI lynxUI4 = (LynxUI) lynxBaseUI2;
        ValueAnimator valueAnimatorOfObject4 = ValueAnimator.ofObject(new FloatEvaluator(), Float.valueOf(lynxUI4.getView().getAlpha()), Float.valueOf(fMin));
        this.mIdleAnimators.put(1, valueAnimatorOfObject4);
        valueAnimatorOfObject4.setDuration(animationInfo.getDuration());
        valueAnimatorOfObject4.setInterpolator(InterpolatorFactory.getInterpolator(animationInfo));
        valueAnimatorOfObject4.setStartDelay(animationInfo.getDelay());
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfObject4, new TransitionListener(lynxUI4, i) { // from class: com.lynx.tasm.animation.transition.TransitionAnimationManager.5
            public DelegateAnimatorListener _d_p;

            @Override // com.lynx.tasm.animation.transition.TransitionAnimationManager.TransitionListener, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                lynxUI4.getView().setAlpha(fMin);
                if (lynxUI4.getParent() instanceof UIShadowProxy) {
                    ((UIShadowProxy) lynxUI4.getParent()).notifyAnimating();
                }
                TransitionAnimationManager.this.mRunningAnimators.remove(1);
            }
        });
        valueAnimatorOfObject4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lynx.tasm.animation.transition.TransitionAnimationManager.6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue != null) {
                    lynxUI4.getView().setAlpha(((Float) animatedValue).floatValue());
                    if (lynxUI4.getParent() instanceof UIShadowProxy) {
                        ((UIShadowProxy) lynxUI4.getParent()).notifyAnimating();
                    }
                }
            }
        });
        this.mHasAlphaTransition = true;
        return true;
    }

    private ValueAnimator createLayoutAnimator(int i, final LynxBaseUI lynxBaseUI, int i2, int i3, AnimationInfo animationInfo, boolean z) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i2, i3);
        valueAnimatorOfInt.setDuration(animationInfo.getDuration());
        valueAnimatorOfInt.setInterpolator(InterpolatorFactory.getInterpolator(animationInfo));
        valueAnimatorOfInt.setStartDelay(animationInfo.getDelay());
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new LayoutTransitionListener(lynxBaseUI, i, this, z));
        if (i != 16) {
            if (i != 32) {
                if (i != 256) {
                    if (i != 512) {
                        if (i != 1024) {
                            if (i != 2048) {
                                return valueAnimatorOfInt;
                            }
                        }
                    }
                    valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lynx.tasm.animation.transition.TransitionAnimationManager.10
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            Object animatedValue = valueAnimator.getAnimatedValue();
                            if (animatedValue != null) {
                                lynxBaseUI.setTop(((Integer) animatedValue).intValue());
                                LynxBaseUI lynxBaseUI2 = lynxBaseUI;
                                if (lynxBaseUI2.getParent() instanceof UIShadowProxy) {
                                    ((UIShadowProxy) lynxBaseUI2.getParent()).notifyAnimating();
                                }
                            }
                        }
                    });
                    return valueAnimatorOfInt;
                }
                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lynx.tasm.animation.transition.TransitionAnimationManager.9
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        Object animatedValue = valueAnimator.getAnimatedValue();
                        if (animatedValue != null) {
                            lynxBaseUI.setLeft(((Integer) animatedValue).intValue());
                            LynxBaseUI lynxBaseUI2 = lynxBaseUI;
                            if (lynxBaseUI2.getParent() instanceof UIShadowProxy) {
                                ((UIShadowProxy) lynxBaseUI2.getParent()).notifyAnimating();
                            }
                        }
                    }
                });
                return valueAnimatorOfInt;
            }
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lynx.tasm.animation.transition.TransitionAnimationManager.12
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    Object animatedValue = valueAnimator.getAnimatedValue();
                    if (animatedValue != null) {
                        lynxBaseUI.setHeight(((Integer) animatedValue).intValue());
                        LynxBaseUI lynxBaseUI2 = lynxBaseUI;
                        if (lynxBaseUI2.getParent() instanceof UIShadowProxy) {
                            ((UIShadowProxy) lynxBaseUI2.getParent()).notifyAnimating();
                        }
                    }
                }
            });
            return valueAnimatorOfInt;
        }
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lynx.tasm.animation.transition.TransitionAnimationManager.11
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue != null) {
                    lynxBaseUI.setWidth(((Integer) animatedValue).intValue());
                    LynxBaseUI lynxBaseUI2 = lynxBaseUI;
                    if (lynxBaseUI2.getParent() instanceof UIShadowProxy) {
                        ((UIShadowProxy) lynxBaseUI2.getParent()).notifyAnimating();
                    }
                }
            }
        });
        return valueAnimatorOfInt;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x013f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void applyLayoutTransition(com.lynx.tasm.behavior.ui.LynxBaseUI r50, int r51, int r52, int r53, int r54, int r55, int r56, int r57, int r58, int r59, int r60, int r61, int r62, int r63, int r64, int r65, int r66, android.graphics.Rect r67) {
        /*
            Method dump skipped, instructions count: 568
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.animation.transition.TransitionAnimationManager.applyLayoutTransition(com.lynx.tasm.behavior.ui.LynxBaseUI, int, int, int, int, int, int, int, int, int, int, int, int, int, int, int, int, android.graphics.Rect):void");
    }
}
