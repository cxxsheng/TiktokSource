package com.lynx.tasm.behavior.herotransition;

import android.text.TextUtils;
import android.view.View;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.animation.AnimationInfo;
import com.lynx.tasm.behavior.ui.LynxUI;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes46.dex */
public class HeroTransitionManager {
    public ConcurrentHashMap<String, WeakReference<View>> elementsMap = new ConcurrentHashMap<>();
    public WeakHashMap<LynxUI, AnimationInfo> mExitTransitionMap = new WeakHashMap<>();
    public WeakHashMap<LynxUI, AnimationInfo> mEnterTransitionMap = new WeakHashMap<>();
    public WeakHashMap<LynxUI, AnimationInfo> mResumeTransitionMap = new WeakHashMap<>();
    public WeakHashMap<LynxUI, AnimationInfo> mPauseTransitionMap = new WeakHashMap<>();
    public WeakHashMap<LynxUI, String> mHasSharedElementLynxUIMap = new WeakHashMap<>();
    public volatile boolean mEnableSharedTransition = true;

    public static final class Holder {
        public static HeroTransitionManager sInstance = new HeroTransitionManager();
    }

    public interface LynxViewEnterFinishListener {
        void onLynxViewEntered();
    }

    public interface LynxViewExitFinishListener {
        void onLynxViewExited();
    }

    public static HeroTransitionManager inst() {
        return Holder.sInstance;
    }

    public boolean isSharedTransitionEnable() {
        return this.mEnableSharedTransition;
    }

    public void setSharedTransitionEnable(boolean z) {
        this.mEnableSharedTransition = z;
    }

    private View getSharedElementByTag(String str) {
        WeakReference<View> weakReference = this.elementsMap.get(str);
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public void onLynxViewDestroy(LynxView lynxView) {
        clearLynxViewRegisters(this.mHasSharedElementLynxUIMap, lynxView);
        clearLynxViewRegisters(this.mEnterTransitionMap, lynxView);
        clearLynxViewRegisters(this.mExitTransitionMap, lynxView);
        clearLynxViewRegisters(this.mPauseTransitionMap, lynxView);
        clearLynxViewRegisters(this.mResumeTransitionMap, lynxView);
    }

    public void executePauseAnim(LynxView lynxView) {
        for (LynxUI lynxUI : this.mPauseTransitionMap.keySet()) {
            if (lynxUI.getLynxContext().getUIBody().getBodyView() == lynxView) {
                lynxUI.execPauseAnim();
            }
        }
    }

    public void executeResumeAnim(LynxView lynxView) {
        for (LynxUI lynxUI : this.mResumeTransitionMap.keySet()) {
            if (lynxUI.getLynxContext().getUIBody().getBodyView() == lynxView) {
                lynxUI.execResumeAnim();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0025, code lost:
    
        r3.elementsMap.remove(r2.getKey());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void unRegisterSharedElement(android.view.View r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.ref.WeakReference<android.view.View>> r0 = r3.elementsMap     // Catch: java.lang.Throwable -> L30
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L30
            java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Throwable -> L30
        Lb:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> L30
            if (r0 == 0) goto L2e
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L30
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Throwable -> L30
            java.lang.Object r0 = r2.getValue()     // Catch: java.lang.Throwable -> L30
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0     // Catch: java.lang.Throwable -> L30
            if (r0 == 0) goto Lb
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L30
            if (r0 != r4) goto Lb
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.ref.WeakReference<android.view.View>> r1 = r3.elementsMap     // Catch: java.lang.Throwable -> L30
            java.lang.Object r0 = r2.getKey()     // Catch: java.lang.Throwable -> L30
            r1.remove(r0)     // Catch: java.lang.Throwable -> L30
        L2e:
            monitor-exit(r3)
            return
        L30:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.herotransition.HeroTransitionManager.unRegisterSharedElement(android.view.View):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0025, code lost:
    
        r3.elementsMap.remove(r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void unRegisterSharedElement(java.lang.String r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.ref.WeakReference<android.view.View>> r0 = r3.elementsMap     // Catch: java.lang.Throwable -> L2c
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L2c
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> L2c
        Lb:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L2c
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r2.next()     // Catch: java.lang.Throwable -> L2c
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L2c
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L2c
            if (r1 == 0) goto Lb
            boolean r0 = r1.equals(r4)     // Catch: java.lang.Throwable -> L2c
            if (r0 == 0) goto Lb
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.ref.WeakReference<android.view.View>> r0 = r3.elementsMap     // Catch: java.lang.Throwable -> L2c
            r0.remove(r1)     // Catch: java.lang.Throwable -> L2c
        L2a:
            monitor-exit(r3)
            return
        L2c:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.herotransition.HeroTransitionManager.unRegisterSharedElement(java.lang.String):void");
    }

    public synchronized void registerEnterAnim(LynxUI lynxUI, AnimationInfo animationInfo) {
        this.mEnterTransitionMap.put(lynxUI, animationInfo);
        lynxUI.setEnterAnim(animationInfo);
    }

    public synchronized void registerExitAnim(LynxUI lynxUI, AnimationInfo animationInfo) {
        this.mExitTransitionMap.put(lynxUI, animationInfo);
        lynxUI.setExitAnim(animationInfo);
    }

    public synchronized void registerHasSharedElementLynxUI(LynxUI lynxUI, String str) {
        this.mHasSharedElementLynxUIMap.put(lynxUI, str);
    }

    public synchronized void registerPauseAnim(LynxUI lynxUI, AnimationInfo animationInfo) {
        this.mPauseTransitionMap.put(lynxUI, animationInfo);
        lynxUI.setPauseAnim(animationInfo);
    }

    public synchronized void registerResumeAnim(LynxUI lynxUI, AnimationInfo animationInfo) {
        this.mResumeTransitionMap.put(lynxUI, animationInfo);
        lynxUI.setResumeAnim(animationInfo);
    }

    public synchronized void registerSharedElement(View view, String str) {
        if (!TextUtils.isEmpty(str) && view != null) {
            this.elementsMap.put(str, new WeakReference<>(view));
        }
    }

    private <T> void clearLynxViewRegisters(Map<LynxUI, T> map, LynxView lynxView) {
        Iterator<Map.Entry<LynxUI, T>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            LynxUI key = it.next().getKey();
            if (key != null && key.getLynxContext().getUIBody().getBodyView() == lynxView) {
                it.remove();
            }
        }
    }

    public synchronized View getSharedElementByTag(String str, LynxUI lynxUI) {
        View sharedElementByTag = getSharedElementByTag(str);
        if (sharedElementByTag == null) {
            for (Map.Entry<LynxUI, String> entry : this.mHasSharedElementLynxUIMap.entrySet()) {
                LynxUI key = entry.getKey();
                if (lynxUI != key && entry.getValue().equals(str)) {
                    return key.getView();
                }
            }
        }
        return sharedElementByTag;
    }

    public void executeEnterAnim(LynxView lynxView, final LynxViewEnterFinishListener lynxViewEnterFinishListener) {
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        for (LynxUI lynxUI : this.mEnterTransitionMap.keySet()) {
            if (lynxUI.getLynxContext().getUIBody().getBodyView() == lynxView) {
                atomicInteger.incrementAndGet();
                lynxUI.execEnterAnim(new LynxViewEnterFinishListener() { // from class: com.lynx.tasm.behavior.herotransition.HeroTransitionManager.1
                    @Override // com.lynx.tasm.behavior.herotransition.HeroTransitionManager.LynxViewEnterFinishListener
                    public void onLynxViewEntered() {
                        LynxViewEnterFinishListener lynxViewEnterFinishListener2;
                        if (atomicInteger.decrementAndGet() == 0 && (lynxViewEnterFinishListener2 = lynxViewEnterFinishListener) != null) {
                            lynxViewEnterFinishListener2.onLynxViewEntered();
                        }
                    }
                });
            }
        }
        if (atomicInteger.get() == 0 && lynxViewEnterFinishListener != null) {
            lynxViewEnterFinishListener.onLynxViewEntered();
        }
    }

    public void executeExitAnim(LynxView lynxView, final LynxViewExitFinishListener lynxViewExitFinishListener) {
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        for (LynxUI lynxUI : this.mExitTransitionMap.keySet()) {
            if (lynxUI.getLynxContext().getUIBody().getBodyView() == lynxView) {
                atomicInteger.incrementAndGet();
                lynxUI.execExitAnim(new LynxViewExitFinishListener() { // from class: com.lynx.tasm.behavior.herotransition.HeroTransitionManager.2
                    @Override // com.lynx.tasm.behavior.herotransition.HeroTransitionManager.LynxViewExitFinishListener
                    public void onLynxViewExited() {
                        LynxViewExitFinishListener lynxViewExitFinishListener2;
                        if (atomicInteger.decrementAndGet() == 0 && (lynxViewExitFinishListener2 = lynxViewExitFinishListener) != null) {
                            lynxViewExitFinishListener2.onLynxViewExited();
                        }
                    }
                });
            }
        }
        if (atomicInteger.get() == 0 && lynxViewExitFinishListener != null) {
            lynxViewExitFinishListener.onLynxViewExited();
        }
    }
}
