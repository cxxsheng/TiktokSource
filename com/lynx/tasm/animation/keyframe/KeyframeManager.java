package com.lynx.tasm.animation.keyframe;

import android.text.TextUtils;
import android.view.View;
import com.lynx.tasm.animation.AnimationInfo;
import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxUI;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes46.dex */
public class KeyframeManager {
    public HashMap<String, LynxKeyframeAnimator> mAnimators = new HashMap<>();
    public AnimationInfo[] mInfos;
    public WeakReference<LynxUI> mUI;

    public void onDestroy() {
        endAllAnimation();
    }

    public LynxUI getUI() {
        return this.mUI.get();
    }

    public View getView() {
        return getUI().getView();
    }

    public void onAttach() {
        HashMap<String, LynxKeyframeAnimator> map = this.mAnimators;
        if (map == null) {
            return;
        }
        Iterator<LynxKeyframeAnimator> it = map.values().iterator();
        while (it.hasNext()) {
            it.next().onAttach();
        }
    }

    public void onDetach() {
        HashMap<String, LynxKeyframeAnimator> map = this.mAnimators;
        if (map == null) {
            return;
        }
        Iterator<LynxKeyframeAnimator> it = map.values().iterator();
        while (it.hasNext()) {
            it.next().onDetach();
        }
    }

    public void detachFromUI() {
        this.mUI = null;
        HashMap<String, LynxKeyframeAnimator> map = this.mAnimators;
        if (map == null) {
            return;
        }
        Iterator<LynxKeyframeAnimator> it = map.values().iterator();
        while (it.hasNext()) {
            it.next().detachFromUI();
        }
    }

    public void endAllAnimation() {
        HashMap<String, LynxKeyframeAnimator> map = this.mAnimators;
        if (map == null) {
            return;
        }
        Iterator<LynxKeyframeAnimator> it = map.values().iterator();
        while (it.hasNext()) {
            it.next().destroy();
        }
        this.mAnimators = null;
        this.mInfos = null;
    }

    public boolean hasAnimationRunning() {
        HashMap<String, LynxKeyframeAnimator> map = this.mAnimators;
        if (map != null) {
            Iterator<LynxKeyframeAnimator> it = map.values().iterator();
            while (it.hasNext()) {
                if (it.next().isRunning()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public void notifyAnimationUpdated() {
        LynxKeyframeAnimator lynxKeyframeAnimator;
        if (this.mInfos != null) {
            if (getUI().getHeight() == 0 && getUI().getWidth() == 0) {
                return;
            }
            HashMap<String, LynxKeyframeAnimator> map = new HashMap<>();
            for (AnimationInfo animationInfo : this.mInfos) {
                if (animationInfo != null && !TextUtils.isEmpty(animationInfo.getName())) {
                    HashMap<String, LynxKeyframeAnimator> map2 = this.mAnimators;
                    if (map2 != null && (lynxKeyframeAnimator = map2.get(animationInfo.getName())) != null) {
                        this.mAnimators.remove(animationInfo.getName());
                    } else {
                        lynxKeyframeAnimator = new LynxKeyframeAnimator(getView(), getUI());
                    }
                    map.put(animationInfo.getName(), lynxKeyframeAnimator);
                }
            }
            HashMap<String, LynxKeyframeAnimator> map3 = this.mAnimators;
            if (map3 != null) {
                Iterator<LynxKeyframeAnimator> it = map3.values().iterator();
                while (it.hasNext()) {
                    it.next().destroy();
                }
            }
            for (AnimationInfo animationInfo2 : this.mInfos) {
                if (animationInfo2 != null && !TextUtils.isEmpty(animationInfo2.getName())) {
                    map.get(animationInfo2.getName()).apply(animationInfo2);
                }
            }
            this.mAnimators = map;
        }
    }

    public void setAnimations(AnimationInfo[] animationInfoArr) {
        this.mInfos = animationInfoArr;
    }

    public void setAnimation(AnimationInfo animationInfo) {
        this.mInfos = new AnimationInfo[]{animationInfo};
    }

    public KeyframeManager(LynxUI lynxUI) {
        this.mUI = new WeakReference<>(lynxUI);
    }

    public static boolean hasKeyframeAnimation(StylesDiffMap stylesDiffMap) {
        if (!stylesDiffMap.hasKey("animation") && !stylesDiffMap.hasKey(64)) {
            return false;
        }
        return true;
    }

    public void attachToUI(LynxUI lynxUI) {
        this.mUI = new WeakReference<>(lynxUI);
        HashMap<String, LynxKeyframeAnimator> map = this.mAnimators;
        if (map == null) {
            return;
        }
        Iterator<LynxKeyframeAnimator> it = map.values().iterator();
        while (it.hasNext()) {
            it.next().attachToUI(lynxUI);
        }
    }

    public void notifyPropertyUpdated(String str, Object obj) {
        HashMap<String, LynxKeyframeAnimator> map = this.mAnimators;
        if (map == null) {
            return;
        }
        Iterator<LynxKeyframeAnimator> it = map.values().iterator();
        while (it.hasNext()) {
            it.next().notifyPropertyUpdated(str, obj);
        }
    }
}
