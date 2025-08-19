package com.lynx.tasm.animation.keyframe;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.view.View;
import com.lynx.tasm.animation.AnimationInfo;
import com.lynx.tasm.animation.InterpolatorFactory;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.UIShadowProxy;
import com.lynx.tasm.behavior.ui.utils.BackgroundDrawable;
import com.lynx.tasm.behavior.ui.utils.BackgroundManager;
import com.lynx.tasm.behavior.ui.utils.TransformOrigin;
import com.lynx.tasm.event.LynxCustomEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class LynxKeyframeAnimator {
    public WeakReference<LynxUI> mUI;
    public WeakReference<View> mView;
    public PauseTimeHelper mPauseTimeHelper = new PauseTimeHelper();
    public HashMap<String, Object> mPropertyOriginValue = new HashMap<>();
    public long mKeyframeStartTime = -1;
    public KeyframeParsedData mKeyframeParsedData = null;
    public ObjectAnimator[] mInternalAnimators = null;
    public LynxKFAnimatorState mState = LynxKFAnimatorState.IDLE;
    public AnimationInfo mInfo = null;

    public interface LynxAnimationListener {
        void onAnimationEnd(String str);
    }

    public enum LynxAnimationPropertyType {
        TRANSLATE_X,
        TRANSLATE_Y,
        TRANSLATE_Z,
        ROTATE_X,
        ROTATE_Y,
        ROTATE_Z,
        SCALE_X,
        SCALE_Y,
        OPACITY,
        BG_COLOR
    }

    public enum LynxKFAnimatorState {
        IDLE,
        RUNNING,
        PAUSED,
        CANCELED,
        DESTROYED
    }

    public static class StartListener extends AnimatorListenerAdapter {
        public DelegateAnimatorListener _d_p;

        public StartListener() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            animator.cancel();
        }
    }

    public AnimationInfo getAnimationInfo() {
        return this.mInfo;
    }

    public void onAttach() {
        addListenerToLastAnimator();
    }

    public static class PauseTimeHelper {
        public long mPauseTime;

        public PauseTimeHelper() {
            this.mPauseTime = -1L;
        }

        public void recordPauseTime() {
            if (this.mPauseTime == -1) {
                this.mPauseTime = System.currentTimeMillis();
            }
        }

        public long getPauseDuration() {
            if (this.mPauseTime == -1) {
                return 0L;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - this.mPauseTime;
            this.mPauseTime = -1L;
            return jCurrentTimeMillis;
        }
    }

    private View getView() {
        return this.mView.get();
    }

    public void destroy() {
        sendCancelEvent();
        cancel();
        restoreAllViewOriginValue();
        this.mState = LynxKFAnimatorState.DESTROYED;
    }

    public void detachFromUI() {
        cancel();
        restoreAllViewOriginValue();
        this.mUI = null;
        this.mView = null;
    }

    public LynxUI getUI() {
        return this.mUI.get();
    }

    public boolean isRunning() {
        if (this.mState == LynxKFAnimatorState.RUNNING) {
            return true;
        }
        return false;
    }

    public static class KeyframeAnimationListener extends AnimatorListenerAdapter {
        public static Map<String, Object> sEventParams;
        public DelegateAnimatorListener _d_p;
        public WeakReference<LynxKeyframeAnimator> mLynxAnimatorRef;

        static {
            HashMap map = new HashMap();
            sEventParams = map;
            map.put("animation_type", "keyframe-animation");
            sEventParams.put("animation_name", "");
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
        }

        public KeyframeAnimationListener(LynxKeyframeAnimator lynxKeyframeAnimator) {
            this.mLynxAnimatorRef = new WeakReference<>(lynxKeyframeAnimator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            super.onAnimationCancel(animator);
            if (animator != null) {
                animator.removeAllListeners();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            String name;
            super.onAnimationRepeat(animator);
            LynxKeyframeAnimator lynxKeyframeAnimator = this.mLynxAnimatorRef.get();
            if (lynxKeyframeAnimator == null) {
                return;
            }
            AnimationInfo animationInfo = lynxKeyframeAnimator.getAnimationInfo();
            if (animationInfo != null) {
                name = animationInfo.getName();
            } else {
                name = "";
            }
            sendAnimationEvent(lynxKeyframeAnimator.getUI(), "animationiteration", name);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            String name;
            super.onAnimationEnd(animator);
            LynxKeyframeAnimator lynxKeyframeAnimator = this.mLynxAnimatorRef.get();
            if (lynxKeyframeAnimator == null) {
                return;
            }
            AnimationInfo animationInfo = lynxKeyframeAnimator.getAnimationInfo();
            if (animationInfo != null) {
                name = animationInfo.getName();
            } else {
                name = "";
            }
            if (lynxKeyframeAnimator.isRunning()) {
                LynxUI ui = lynxKeyframeAnimator.getUI();
                sendAnimationEvent(ui, "animationend", name);
                if (ui != null) {
                    ui.onAnimationEnd(name);
                }
                lynxKeyframeAnimator.finish();
            }
            if (animationInfo != null && !AnimationInfo.isFillModeForwards(animationInfo)) {
                lynxKeyframeAnimator.restoreAllViewOriginValue();
            }
            lynxKeyframeAnimator.mInternalAnimators = null;
        }

        public static void sendAnimationEvent(LynxUI lynxUI, String str, String str2) {
            if (lynxUI != null && lynxUI.getEvents() != null && lynxUI.getEvents().containsKey(str)) {
                sEventParams.put("animation_name", str2);
                lynxUI.getLynxContext().getEventEmitter().sendCustomEvent(new LynxCustomEvent(lynxUI.getSign(), str, sEventParams));
            }
        }
    }

    private void addListenerToLastAnimator() {
        int length;
        ObjectAnimator[] objectAnimatorArr = this.mInternalAnimators;
        if (objectAnimatorArr != null && (length = objectAnimatorArr.length) > 0) {
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorArr[length - 1], new KeyframeAnimationListener(this));
        }
    }

    private BackgroundDrawable getBackgroundDrawable() {
        BackgroundManager backgroundManager;
        LynxUI ui = getUI();
        if (ui == null || (backgroundManager = ui.getBackgroundManager()) == null) {
            return null;
        }
        return backgroundManager.getDrawable();
    }

    private boolean isPercentTransform() {
        KeyframeParsedData keyframeParsedData = this.mKeyframeParsedData;
        if (keyframeParsedData != null && keyframeParsedData.mHasPercentageTransform) {
            return true;
        }
        TransformOrigin transformOriginStr = getUI().getTransformOriginStr();
        if (transformOriginStr != null && transformOriginStr.hasPercent()) {
            return true;
        }
        return false;
    }

    private void run() {
        boolean z;
        LynxKFAnimatorState lynxKFAnimatorState = this.mState;
        if (lynxKFAnimatorState != LynxKFAnimatorState.IDLE && lynxKFAnimatorState != LynxKFAnimatorState.CANCELED) {
            z = false;
        } else {
            z = true;
        }
        LLog.DCHECK(z);
        this.mState = LynxKFAnimatorState.RUNNING;
    }

    private boolean shouldReInitTransform() {
        LynxUI lynxUI = this.mUI.get();
        if (isPercentTransform() && lynxUI != null && lynxUI.hasSizeChanged()) {
            return true;
        }
        return false;
    }

    public void finish() {
        boolean z;
        if (this.mState == LynxKFAnimatorState.RUNNING) {
            z = true;
        } else {
            z = false;
        }
        LLog.DCHECK(z);
        this.mState = LynxKFAnimatorState.IDLE;
    }

    public void onDetach() {
        ObjectAnimator[] objectAnimatorArr = this.mInternalAnimators;
        if (objectAnimatorArr != null) {
            for (ObjectAnimator objectAnimator : objectAnimatorArr) {
                objectAnimator.removeAllListeners();
            }
        }
    }

    /* renamed from: com.lynx.tasm.animation.keyframe.LynxKeyframeAnimator$3, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {
        public static final /* synthetic */ int[] $SwitchMap$com$lynx$tasm$animation$keyframe$LynxKeyframeAnimator$LynxKFAnimatorState;

        static {
            int[] iArr = new int[LynxKFAnimatorState.values().length];
            $SwitchMap$com$lynx$tasm$animation$keyframe$LynxKeyframeAnimator$LynxKFAnimatorState = iArr;
            try {
                iArr[LynxKFAnimatorState.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$lynx$tasm$animation$keyframe$LynxKeyframeAnimator$LynxKFAnimatorState[LynxKFAnimatorState.CANCELED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$lynx$tasm$animation$keyframe$LynxKeyframeAnimator$LynxKFAnimatorState[LynxKFAnimatorState.PAUSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$lynx$tasm$animation$keyframe$LynxKeyframeAnimator$LynxKFAnimatorState[LynxKFAnimatorState.RUNNING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private void cancel() {
        LynxKFAnimatorState lynxKFAnimatorState = this.mState;
        if (lynxKFAnimatorState != LynxKFAnimatorState.RUNNING && lynxKFAnimatorState != LynxKFAnimatorState.PAUSED) {
            return;
        }
        ObjectAnimator[] objectAnimatorArr = this.mInternalAnimators;
        if (objectAnimatorArr != null && objectAnimatorArr.length > 0) {
            for (ObjectAnimator objectAnimator : objectAnimatorArr) {
                objectAnimator.cancel();
            }
        }
        this.mInternalAnimators = null;
        this.mState = LynxKFAnimatorState.CANCELED;
    }

    private void sendCancelEvent() {
        String name;
        LynxKFAnimatorState lynxKFAnimatorState = this.mState;
        if (lynxKFAnimatorState == LynxKFAnimatorState.CANCELED || lynxKFAnimatorState == LynxKFAnimatorState.RUNNING || lynxKFAnimatorState == LynxKFAnimatorState.PAUSED) {
            LynxUI ui = getUI();
            AnimationInfo animationInfo = getAnimationInfo();
            if (animationInfo != null) {
                name = animationInfo.getName();
            } else {
                name = "";
            }
            KeyframeAnimationListener.sendAnimationEvent(ui, "animationcancel", name);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void restoreAllViewOriginValue() {
        View view = getView();
        LynxUI ui = getUI();
        if (ui != null && view != null) {
            for (Map.Entry<String, Object> entry : this.mPropertyOriginValue.entrySet()) {
                String key = entry.getKey();
                key.getClass();
                switch (key.hashCode()) {
                    case -1238332596:
                        if (!key.equals("Transform") || ui.getBackgroundManager() == null) {
                            break;
                        } else {
                            ui.getBackgroundManager().setTransform((List) entry.getValue());
                            break;
                        }
                    case 63357246:
                        if (key.equals("Alpha")) {
                            view.setAlpha(((Float) entry.getValue()).floatValue());
                            break;
                        } else {
                            break;
                        }
                    case 65290051:
                        if (key.equals("Color")) {
                            getBackgroundDrawable().setColor(((Integer) entry.getValue()).intValue());
                            break;
                        } else {
                            break;
                        }
                    case 290107061:
                        if (key.equals("BackgroundColor")) {
                            view.setBackgroundColor(((Integer) entry.getValue()).intValue());
                            break;
                        } else {
                            break;
                        }
                }
            }
        }
    }

    public void attachToUI(LynxUI lynxUI) {
        this.mUI = new WeakReference<>(lynxUI);
        this.mView = new WeakReference<>(lynxUI.getView());
        applyAnimationInfo(this.mInfo);
    }

    private boolean isAnimationExpired(AnimationInfo animationInfo) {
        long duration;
        if (this.mKeyframeStartTime == -1) {
            return false;
        }
        if (animationInfo.getIterationCount() >= 9.99999999E8d) {
            duration = Long.MAX_VALUE;
        } else {
            duration = (animationInfo.getDuration() * (animationInfo.getIterationCount() + 1)) + animationInfo.getDelay();
        }
        if (System.currentTimeMillis() - this.mKeyframeStartTime < duration) {
            return false;
        }
        return true;
    }

    private void pause(AnimationInfo animationInfo) {
        boolean z;
        boolean z2 = true;
        if (animationInfo.getPlayState() == 0) {
            z = true;
        } else {
            z = false;
        }
        LLog.DCHECK(z);
        if (this.mState != LynxKFAnimatorState.RUNNING) {
            z2 = false;
        }
        LLog.DCHECK(z2);
        this.mState = LynxKFAnimatorState.PAUSED;
        ObjectAnimator[] objectAnimatorArr = this.mInternalAnimators;
        if (objectAnimatorArr != null) {
            for (ObjectAnimator objectAnimator : objectAnimatorArr) {
                objectAnimator.pause();
            }
        }
        if (!isAnimationExpired(animationInfo)) {
            this.mPauseTimeHelper.recordPauseTime();
        }
        this.mInfo = animationInfo;
    }

    private void resume(AnimationInfo animationInfo) {
        boolean z;
        boolean z2 = true;
        if (animationInfo.getPlayState() == 1) {
            z = true;
        } else {
            z = false;
        }
        LLog.DCHECK(z);
        if (this.mState != LynxKFAnimatorState.PAUSED) {
            z2 = false;
        }
        LLog.DCHECK(z2);
        this.mState = LynxKFAnimatorState.RUNNING;
        ObjectAnimator[] objectAnimatorArr = this.mInternalAnimators;
        if (objectAnimatorArr != null) {
            for (ObjectAnimator objectAnimator : objectAnimatorArr) {
                objectAnimator.resume();
            }
        }
        this.mKeyframeStartTime += this.mPauseTimeHelper.getPauseDuration();
        this.mInfo = animationInfo;
    }

    public class KeyframeParsedData {
        public ArrayList<Keyframe> mBColorKfList;
        public PropertyValuesHolder[] mBGHolders;
        public Set<LynxAnimationPropertyType> mHasEndKeyframe;
        public boolean mHasPercentageTransform;
        public Set<LynxAnimationPropertyType> mHasStartKeyframe;
        public boolean mHasTransform;
        public ArrayList<Keyframe> mOpaKfList;
        public ArrayList<Keyframe> mRotXKfList;
        public ArrayList<Keyframe> mRotYKfList;
        public ArrayList<Keyframe> mRotZKfList;
        public ArrayList<Keyframe> mScaXKfList;
        public ArrayList<Keyframe> mScaYKfList;
        public ArrayList<Keyframe> mTranXKfList;
        public ArrayList<Keyframe> mTranYKfList;
        public ArrayList<Keyframe> mTranZKfList;
        public PropertyValuesHolder[] mViewHolders;

        public KeyframeParsedData() {
            this.mOpaKfList = new ArrayList<>();
            this.mTranXKfList = new ArrayList<>();
            this.mTranYKfList = new ArrayList<>();
            this.mTranZKfList = new ArrayList<>();
            this.mRotZKfList = new ArrayList<>();
            this.mRotXKfList = new ArrayList<>();
            this.mRotYKfList = new ArrayList<>();
            this.mScaXKfList = new ArrayList<>();
            this.mScaYKfList = new ArrayList<>();
            this.mBColorKfList = new ArrayList<>();
            this.mHasPercentageTransform = false;
            this.mHasTransform = false;
            this.mHasStartKeyframe = new HashSet();
            this.mHasEndKeyframe = new HashSet();
        }
    }

    public void apply(AnimationInfo animationInfo) {
        boolean z;
        if (this.mInfo != null && !animationInfo.getName().equals(this.mInfo.getName())) {
            z = false;
        } else {
            z = true;
        }
        LLog.DCHECK(z);
        if (getUI() == null) {
            return;
        }
        int i = AnonymousClass3.$SwitchMap$com$lynx$tasm$animation$keyframe$LynxKeyframeAnimator$LynxKFAnimatorState[this.mState.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3 && i != 4) {
                return;
            }
            if (animationInfo.isEqualTo(this.mInfo) && !shouldReInitTransform()) {
                return;
            }
            if (animationInfo.isOnlyPlayStateChanged(this.mInfo)) {
                if (this.mState == LynxKFAnimatorState.PAUSED) {
                    resume(animationInfo);
                    return;
                } else {
                    pause(animationInfo);
                    return;
                }
            }
            cancel();
            apply(animationInfo);
            return;
        }
        if ((animationInfo.isEqualTo(this.mInfo) && this.mState == LynxKFAnimatorState.IDLE && !shouldReInitTransform()) || animationInfo.getIterationCount() < 0 || animationInfo.getDuration() <= 0) {
            return;
        }
        applyAnimationInfo(animationInfo);
    }

    private void applyAnimationInfo(AnimationInfo animationInfo) {
        boolean z;
        int i;
        PropertyValuesHolder[] propertyValuesHolderArr;
        View view;
        long j;
        LynxKFAnimatorState lynxKFAnimatorState = this.mState;
        int i2 = 1;
        if (lynxKFAnimatorState != LynxKFAnimatorState.IDLE && lynxKFAnimatorState != LynxKFAnimatorState.CANCELED) {
            z = false;
        } else {
            z = true;
        }
        LLog.DCHECK(z);
        View view2 = getView();
        LynxUI ui = getUI();
        if (view2 != null && ui != null && animationInfo != null) {
            if ((this.mKeyframeParsedData == null || shouldReInitTransform()) && !parseKeyframes(ui, animationInfo)) {
                LLog.e("Lynx", "Keyframes input error.");
                return;
            }
            if (this.mKeyframeStartTime != -1 && animationInfo.getPlayState() == 1) {
                this.mKeyframeStartTime += this.mPauseTimeHelper.getPauseDuration();
            }
            BackgroundDrawable backgroundDrawable = getBackgroundDrawable();
            int i3 = 2;
            if (backgroundDrawable != null) {
                i = 2;
            } else {
                i = 1;
            }
            ObjectAnimator[] objectAnimatorArr = new ObjectAnimator[i];
            int i4 = 0;
            int i5 = 0;
            while (true) {
                if (i4 >= i) {
                    break;
                }
                KeyframeParsedData keyframeParsedData = this.mKeyframeParsedData;
                if (i4 == i2) {
                    propertyValuesHolderArr = keyframeParsedData.mBGHolders;
                } else {
                    propertyValuesHolderArr = keyframeParsedData.mViewHolders;
                }
                if (propertyValuesHolderArr != null) {
                    if (i4 == i2) {
                        view = backgroundDrawable;
                    } else {
                        view = view2;
                    }
                    ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, propertyValuesHolderArr);
                    objectAnimatorOfPropertyValuesHolder.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lynx.tasm.animation.keyframe.LynxKeyframeAnimator.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            LynxUI lynxUI = LynxKeyframeAnimator.this.mUI.get();
                            if (lynxUI != null && (lynxUI.getParent() instanceof UIShadowProxy)) {
                                ((UIShadowProxy) lynxUI.getParent()).notifyAnimating();
                            }
                        }
                    });
                    objectAnimatorArr[i4] = objectAnimatorOfPropertyValuesHolder;
                    objectAnimatorOfPropertyValuesHolder.setDuration(animationInfo.getDuration());
                    objectAnimatorOfPropertyValuesHolder.setRepeatCount(animationInfo.getIterationCount());
                    if (AnimationInfo.isDirectionAlternate(animationInfo)) {
                        objectAnimatorOfPropertyValuesHolder.setRepeatMode(i3);
                    } else {
                        objectAnimatorOfPropertyValuesHolder.setRepeatMode(i2);
                    }
                    objectAnimatorOfPropertyValuesHolder.setInterpolator(InterpolatorFactory.getInterpolator(animationInfo));
                    if (animationInfo.getDelay() != 0 && AnimationInfo.isFillModeBackwards(animationInfo)) {
                        ObjectAnimator objectAnimatorClone = objectAnimatorOfPropertyValuesHolder.clone();
                        objectAnimatorClone.setDuration(10000000L);
                        TimonTransmit.android_animation_Animator_addListener(objectAnimatorClone, new StartListener());
                        objectAnimatorClone.start();
                    }
                    i5++;
                    if (animationInfo.getDelay() >= 0) {
                        objectAnimatorOfPropertyValuesHolder.setStartDelay(animationInfo.getDelay());
                        j = -1;
                    } else {
                        j = -1;
                        objectAnimatorOfPropertyValuesHolder.setCurrentPlayTime(animationInfo.getDelay() * (-1));
                    }
                    if (this.mKeyframeStartTime != j) {
                        long jCurrentTimeMillis = System.currentTimeMillis() - this.mKeyframeStartTime;
                        if (jCurrentTimeMillis < animationInfo.getDelay()) {
                            objectAnimatorOfPropertyValuesHolder.setStartDelay(animationInfo.getDelay() - jCurrentTimeMillis);
                        } else {
                            objectAnimatorOfPropertyValuesHolder.setCurrentPlayTime(jCurrentTimeMillis - animationInfo.getDelay());
                        }
                    }
                    objectAnimatorOfPropertyValuesHolder.start();
                }
                i4++;
                i2 = 1;
                i3 = 2;
            }
            if (i5 == 0) {
                this.mInternalAnimators = null;
            } else if (i5 == i) {
                this.mInternalAnimators = objectAnimatorArr;
            } else {
                this.mInternalAnimators = new ObjectAnimator[i5];
                int i6 = 0;
                int i7 = 0;
                do {
                    ObjectAnimator objectAnimator = objectAnimatorArr[i6];
                    if (objectAnimator != null) {
                        this.mInternalAnimators[i7] = objectAnimator;
                        i7++;
                    }
                    i6++;
                } while (i6 < i);
            }
            addListenerToLastAnimator();
            if (this.mKeyframeStartTime == -1) {
                this.mKeyframeStartTime = System.currentTimeMillis();
            }
            if (!isAnimationExpired(animationInfo)) {
                if (this.mState == LynxKFAnimatorState.IDLE) {
                    KeyframeAnimationListener.sendAnimationEvent(ui, "animationstart", animationInfo.getName());
                }
                run();
                if (animationInfo.getPlayState() == 0) {
                    pause(animationInfo);
                }
            }
            this.mInfo = animationInfo;
        }
    }

    private void saveViewOriginValue(String str, Object obj) {
        if (!this.mPropertyOriginValue.containsKey(str)) {
            this.mPropertyOriginValue.put(str, obj);
        }
    }

    private PropertyValuesHolder calHolder(ArrayList<Keyframe> arrayList, String str) {
        return PropertyValuesHolder.ofKeyframe(str, (Keyframe[]) arrayList.toArray(new Keyframe[arrayList.size()]));
    }

    public LynxKeyframeAnimator(View view, LynxUI lynxUI) {
        this.mUI = new WeakReference<>(lynxUI);
        this.mView = new WeakReference<>(view);
    }

    public void notifyPropertyUpdated(String str, Object obj) {
        if (this.mPropertyOriginValue.containsKey(str)) {
            this.mPropertyOriginValue.put(str, obj);
        }
        if (str.equals("BackgroundColor") && this.mPropertyOriginValue.containsKey("Color")) {
            this.mPropertyOriginValue.put("Color", obj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x01c6 A[EDGE_INSN: B:69:0x01c6->B:50:0x01c6 BREAK  A[LOOP:2: B:41:0x01b3->B:71:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[LOOP:2: B:41:0x01b3->B:71:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean parseKeyframes(com.lynx.tasm.behavior.ui.LynxUI r23, com.lynx.tasm.animation.AnimationInfo r24) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.animation.keyframe.LynxKeyframeAnimator.parseKeyframes(com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.animation.AnimationInfo):boolean");
    }

    private void calStartEnd(float f, LynxAnimationPropertyType lynxAnimationPropertyType, KeyframeParsedData keyframeParsedData) {
        if (f == 0.0f) {
            keyframeParsedData.mHasStartKeyframe.add(lynxAnimationPropertyType);
        }
        if (f == 1.0f) {
            keyframeParsedData.mHasEndKeyframe.add(lynxAnimationPropertyType);
        }
    }

    private PropertyValuesHolder[] calKfHolder(int i, int i2, KeyframeParsedData keyframeParsedData) {
        PropertyValuesHolder propertyValuesHolderCalHolder;
        View view = getView();
        LynxUI ui = getUI();
        if (view != null && ui != null) {
            ArrayList arrayList = new ArrayList();
            Comparator<Keyframe> comparator = new Comparator<Keyframe>() { // from class: com.lynx.tasm.animation.keyframe.LynxKeyframeAnimator.2
                @Override // java.util.Comparator
                public int compare(Keyframe keyframe, Keyframe keyframe2) {
                    return Float.compare(keyframe.getFraction(), keyframe2.getFraction());
                }
            };
            if (keyframeParsedData.mOpaKfList.size() != 0 && i == 0) {
                Set<LynxAnimationPropertyType> set = keyframeParsedData.mHasStartKeyframe;
                LynxAnimationPropertyType lynxAnimationPropertyType = LynxAnimationPropertyType.OPACITY;
                if (!set.contains(lynxAnimationPropertyType)) {
                    keyframeParsedData.mOpaKfList.add(Keyframe.ofFloat(0.0f, view.getAlpha()));
                }
                if (!keyframeParsedData.mHasEndKeyframe.contains(lynxAnimationPropertyType)) {
                    keyframeParsedData.mOpaKfList.add(Keyframe.ofFloat(1.0f, view.getAlpha()));
                }
                Collections.sort(keyframeParsedData.mOpaKfList, comparator);
                arrayList.add(calHolder(keyframeParsedData.mOpaKfList, "Alpha"));
            }
            if (keyframeParsedData.mTranXKfList.size() != 0 && i == 0) {
                Set<LynxAnimationPropertyType> set2 = keyframeParsedData.mHasStartKeyframe;
                LynxAnimationPropertyType lynxAnimationPropertyType2 = LynxAnimationPropertyType.TRANSLATE_X;
                if (!set2.contains(lynxAnimationPropertyType2)) {
                    keyframeParsedData.mTranXKfList.add(Keyframe.ofFloat(0.0f, view.getTranslationX()));
                }
                if (!keyframeParsedData.mHasEndKeyframe.contains(lynxAnimationPropertyType2)) {
                    keyframeParsedData.mTranXKfList.add(Keyframe.ofFloat(1.0f, view.getTranslationX()));
                }
                Collections.sort(keyframeParsedData.mTranXKfList, comparator);
                arrayList.add(calHolder(keyframeParsedData.mTranXKfList, "TranslationX"));
            }
            if (keyframeParsedData.mTranYKfList.size() != 0 && i == 0) {
                Set<LynxAnimationPropertyType> set3 = keyframeParsedData.mHasStartKeyframe;
                LynxAnimationPropertyType lynxAnimationPropertyType3 = LynxAnimationPropertyType.TRANSLATE_Y;
                if (!set3.contains(lynxAnimationPropertyType3)) {
                    keyframeParsedData.mTranYKfList.add(Keyframe.ofFloat(0.0f, view.getTranslationY()));
                }
                if (!keyframeParsedData.mHasEndKeyframe.contains(lynxAnimationPropertyType3)) {
                    keyframeParsedData.mTranYKfList.add(Keyframe.ofFloat(1.0f, view.getTranslationY()));
                }
                Collections.sort(keyframeParsedData.mTranYKfList, comparator);
                arrayList.add(calHolder(keyframeParsedData.mTranYKfList, "TranslationY"));
            }
            if (keyframeParsedData.mTranZKfList.size() != 0 && i == 0) {
                float translationZ = view.getTranslationZ();
                Set<LynxAnimationPropertyType> set4 = keyframeParsedData.mHasStartKeyframe;
                LynxAnimationPropertyType lynxAnimationPropertyType4 = LynxAnimationPropertyType.TRANSLATE_Z;
                if (!set4.contains(lynxAnimationPropertyType4)) {
                    keyframeParsedData.mTranZKfList.add(Keyframe.ofFloat(0.0f, translationZ));
                }
                if (!keyframeParsedData.mHasEndKeyframe.contains(lynxAnimationPropertyType4)) {
                    keyframeParsedData.mTranZKfList.add(Keyframe.ofFloat(1.0f, translationZ));
                }
                Collections.sort(keyframeParsedData.mTranZKfList, comparator);
                arrayList.add(calHolder(keyframeParsedData.mTranZKfList, "TranslationZ"));
            }
            if (keyframeParsedData.mRotZKfList.size() != 0 && i == 0) {
                Set<LynxAnimationPropertyType> set5 = keyframeParsedData.mHasStartKeyframe;
                LynxAnimationPropertyType lynxAnimationPropertyType5 = LynxAnimationPropertyType.ROTATE_Z;
                if (!set5.contains(lynxAnimationPropertyType5)) {
                    keyframeParsedData.mRotZKfList.add(Keyframe.ofFloat(0.0f, view.getRotation()));
                }
                if (!keyframeParsedData.mHasEndKeyframe.contains(lynxAnimationPropertyType5)) {
                    keyframeParsedData.mRotZKfList.add(Keyframe.ofFloat(1.0f, view.getRotation()));
                }
                Collections.sort(keyframeParsedData.mRotZKfList, comparator);
                arrayList.add(calHolder(keyframeParsedData.mRotZKfList, "Rotation"));
            }
            if (keyframeParsedData.mRotXKfList.size() != 0 && i == 0) {
                Set<LynxAnimationPropertyType> set6 = keyframeParsedData.mHasStartKeyframe;
                LynxAnimationPropertyType lynxAnimationPropertyType6 = LynxAnimationPropertyType.ROTATE_X;
                if (!set6.contains(lynxAnimationPropertyType6)) {
                    keyframeParsedData.mRotXKfList.add(Keyframe.ofFloat(0.0f, view.getRotationX()));
                }
                if (!keyframeParsedData.mHasEndKeyframe.contains(lynxAnimationPropertyType6)) {
                    keyframeParsedData.mRotXKfList.add(Keyframe.ofFloat(1.0f, view.getRotationX()));
                }
                Collections.sort(keyframeParsedData.mRotXKfList, comparator);
                arrayList.add(calHolder(keyframeParsedData.mRotXKfList, "RotationX"));
            }
            if (keyframeParsedData.mRotYKfList.size() != 0 && i == 0) {
                Set<LynxAnimationPropertyType> set7 = keyframeParsedData.mHasStartKeyframe;
                LynxAnimationPropertyType lynxAnimationPropertyType7 = LynxAnimationPropertyType.ROTATE_Y;
                if (!set7.contains(lynxAnimationPropertyType7)) {
                    keyframeParsedData.mRotYKfList.add(Keyframe.ofFloat(0.0f, view.getRotationY()));
                }
                if (!keyframeParsedData.mHasEndKeyframe.contains(lynxAnimationPropertyType7)) {
                    keyframeParsedData.mRotYKfList.add(Keyframe.ofFloat(1.0f, view.getRotationY()));
                }
                Collections.sort(keyframeParsedData.mRotYKfList, comparator);
                arrayList.add(calHolder(keyframeParsedData.mRotYKfList, "RotationY"));
            }
            if (keyframeParsedData.mScaXKfList.size() != 0 && i == 0) {
                Set<LynxAnimationPropertyType> set8 = keyframeParsedData.mHasStartKeyframe;
                LynxAnimationPropertyType lynxAnimationPropertyType8 = LynxAnimationPropertyType.SCALE_X;
                if (!set8.contains(lynxAnimationPropertyType8)) {
                    keyframeParsedData.mScaXKfList.add(Keyframe.ofFloat(0.0f, view.getScaleX()));
                }
                if (!keyframeParsedData.mHasEndKeyframe.contains(lynxAnimationPropertyType8)) {
                    keyframeParsedData.mScaXKfList.add(Keyframe.ofFloat(1.0f, view.getScaleX()));
                }
                Collections.sort(keyframeParsedData.mScaXKfList, comparator);
                arrayList.add(calHolder(keyframeParsedData.mScaXKfList, "ScaleX"));
            }
            if (keyframeParsedData.mScaYKfList.size() != 0 && i == 0) {
                Set<LynxAnimationPropertyType> set9 = keyframeParsedData.mHasStartKeyframe;
                LynxAnimationPropertyType lynxAnimationPropertyType9 = LynxAnimationPropertyType.SCALE_Y;
                if (!set9.contains(lynxAnimationPropertyType9)) {
                    keyframeParsedData.mScaYKfList.add(Keyframe.ofFloat(0.0f, view.getScaleY()));
                }
                if (!keyframeParsedData.mHasEndKeyframe.contains(lynxAnimationPropertyType9)) {
                    keyframeParsedData.mScaYKfList.add(Keyframe.ofFloat(1.0f, view.getScaleY()));
                }
                Collections.sort(keyframeParsedData.mScaYKfList, comparator);
                arrayList.add(calHolder(keyframeParsedData.mScaYKfList, "ScaleY"));
            }
            if (keyframeParsedData.mBColorKfList.size() != 0 && i + 1 == i2) {
                Set<LynxAnimationPropertyType> set10 = keyframeParsedData.mHasStartKeyframe;
                LynxAnimationPropertyType lynxAnimationPropertyType10 = LynxAnimationPropertyType.BG_COLOR;
                if (!set10.contains(lynxAnimationPropertyType10)) {
                    keyframeParsedData.mBColorKfList.add(Keyframe.ofInt(0.0f, ui.getBackgroundColor()));
                }
                if (!keyframeParsedData.mHasEndKeyframe.contains(lynxAnimationPropertyType10)) {
                    keyframeParsedData.mBColorKfList.add(Keyframe.ofInt(1.0f, ui.getBackgroundColor()));
                }
                Collections.sort(keyframeParsedData.mBColorKfList, comparator);
                if (i == 0) {
                    propertyValuesHolderCalHolder = calHolder(keyframeParsedData.mBColorKfList, "BackgroundColor");
                } else {
                    propertyValuesHolderCalHolder = calHolder(keyframeParsedData.mBColorKfList, "Color");
                }
                propertyValuesHolderCalHolder.setEvaluator(new ArgbEvaluator());
                arrayList.add(propertyValuesHolderCalHolder);
            }
            if (arrayList.size() != 0) {
                return (PropertyValuesHolder[]) arrayList.toArray(new PropertyValuesHolder[arrayList.size()]);
            }
        }
        return null;
    }
}
