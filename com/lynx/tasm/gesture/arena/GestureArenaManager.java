package com.lynx.tasm.gesture.arena;

import android.view.MotionEvent;
import com.lynx.BuildConfig;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.event.EventTarget;
import com.lynx.tasm.event.LynxTouchEvent;
import com.lynx.tasm.gesture.GestureArenaMember;
import com.lynx.tasm.gesture.detector.GestureDetector;
import com.lynx.tasm.gesture.detector.GestureDetectorManager;
import com.lynx.tasm.gesture.handler.GestureHandlerTrigger;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes46.dex */
public class GestureArenaManager {
    public Map<Integer, WeakReference<GestureArenaMember>> mArenaMemberMap;
    public LinkedList<GestureArenaMember> mBubbleCandidate;
    public LinkedList<GestureArenaMember> mCompeteChainCandidates;
    public GestureDetectorManager mGestureDetectorManager;
    public GestureHandlerTrigger mGestureHandlerTrigger;
    public boolean mIsEnableNewGesture;
    public GestureArenaMember mWinner;

    private boolean isEnableNewGesture() {
        if (!(!BuildConfig.enable_lite.booleanValue())) {
            return false;
        }
        return this.mIsEnableNewGesture;
    }

    public void computeScroll() {
        GestureHandlerTrigger gestureHandlerTrigger;
        if (isEnableNewGesture() && (gestureHandlerTrigger = this.mGestureHandlerTrigger) != null) {
            gestureHandlerTrigger.computeScroll(this.mCompeteChainCandidates);
        }
    }

    private void clearCurrentGesture() {
        this.mWinner = null;
        LinkedList<GestureArenaMember> linkedList = this.mBubbleCandidate;
        if (linkedList != null) {
            linkedList.clear();
        }
        LinkedList<GestureArenaMember> linkedList2 = this.mCompeteChainCandidates;
        if (linkedList2 != null) {
            linkedList2.clear();
        }
    }

    public void onDestroy() {
        Map<Integer, WeakReference<GestureArenaMember>> map = this.mArenaMemberMap;
        if (map != null) {
            map.clear();
        }
        LinkedList<GestureArenaMember> linkedList = this.mCompeteChainCandidates;
        if (linkedList != null) {
            linkedList.clear();
        }
        LinkedList<GestureArenaMember> linkedList2 = this.mBubbleCandidate;
        if (linkedList2 != null) {
            linkedList2.clear();
        }
        GestureDetectorManager gestureDetectorManager = this.mGestureDetectorManager;
        if (gestureDetectorManager != null) {
            gestureDetectorManager.onDestroy();
        }
        GestureHandlerTrigger gestureHandlerTrigger = this.mGestureHandlerTrigger;
        if (gestureHandlerTrigger != null) {
            gestureHandlerTrigger.onDestroy();
        }
    }

    public GestureArenaMember getMemberById(int i) {
        WeakReference<GestureArenaMember> weakReference = this.mArenaMemberMap.get(Integer.valueOf(i));
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public boolean isMemberExist(int i) {
        Map<Integer, WeakReference<GestureArenaMember>> map;
        if (isEnableNewGesture() && (map = this.mArenaMemberMap) != null) {
            return map.containsKey(Integer.valueOf(i));
        }
        return false;
    }

    public int addMember(GestureArenaMember gestureArenaMember) {
        Map<Integer, WeakReference<GestureArenaMember>> map;
        if (isEnableNewGesture() && gestureArenaMember != null && (map = this.mArenaMemberMap) != null) {
            map.put(Integer.valueOf(gestureArenaMember.getSign()), new WeakReference<>(gestureArenaMember));
            registerGestureDetectors(gestureArenaMember.getSign(), gestureArenaMember.getGestureDetectorMap());
            return gestureArenaMember.getSign();
        }
        return 0;
    }

    public void removeMember(GestureArenaMember gestureArenaMember) {
        Map<Integer, WeakReference<GestureArenaMember>> map;
        if (isEnableNewGesture() && gestureArenaMember != null && (map = this.mArenaMemberMap) != null) {
            map.remove(Integer.valueOf(gestureArenaMember.getGestureArenaMemberId()));
            unRegisterGestureDetectors(gestureArenaMember.getGestureArenaMemberId(), gestureArenaMember.getGestureDetectorMap());
        }
    }

    public void setActiveUIToArenaAtDownEvent(EventTarget eventTarget) {
        GestureArenaMember gestureArenaMember;
        if (!isEnableNewGesture()) {
            return;
        }
        clearCurrentGesture();
        Map<Integer, WeakReference<GestureArenaMember>> map = this.mArenaMemberMap;
        if (map == null || map.isEmpty() || this.mGestureHandlerTrigger == null) {
            return;
        }
        while (eventTarget != null) {
            for (WeakReference<GestureArenaMember> weakReference : this.mArenaMemberMap.values()) {
                if (weakReference != null && (gestureArenaMember = weakReference.get()) != null && gestureArenaMember.getGestureArenaMemberId() > 0 && gestureArenaMember.getGestureArenaMemberId() == eventTarget.getGestureArenaMemberId()) {
                    this.mBubbleCandidate.add(gestureArenaMember);
                }
            }
            eventTarget = eventTarget.parent();
        }
        GestureDetectorManager gestureDetectorManager = this.mGestureDetectorManager;
        if (gestureDetectorManager != null) {
            this.mCompeteChainCandidates = gestureDetectorManager.convertResponseChainToCompeteChain(this.mBubbleCandidate);
        }
        LinkedList<GestureArenaMember> linkedList = this.mCompeteChainCandidates;
        if (linkedList != null && !linkedList.isEmpty()) {
            this.mWinner = this.mCompeteChainCandidates.getFirst();
        }
        this.mGestureHandlerTrigger.initCurrentWinnerWhenDown(this.mWinner);
    }

    public void dispatchBubbleTouchEvent(String str, LynxTouchEvent lynxTouchEvent) {
        GestureHandlerTrigger gestureHandlerTrigger;
        if (isEnableNewGesture() && (gestureHandlerTrigger = this.mGestureHandlerTrigger) != null) {
            gestureHandlerTrigger.dispatchBubbleTouchEvent(str, lynxTouchEvent, this.mBubbleCandidate, this.mWinner);
        }
    }

    public void dispatchTouchEventToArena(MotionEvent motionEvent, LynxTouchEvent lynxTouchEvent) {
        GestureHandlerTrigger gestureHandlerTrigger;
        if (isEnableNewGesture() && (gestureHandlerTrigger = this.mGestureHandlerTrigger) != null) {
            gestureHandlerTrigger.resolveTouchEvent(motionEvent, this.mCompeteChainCandidates, lynxTouchEvent, this.mBubbleCandidate);
        }
    }

    public void init(boolean z, LynxContext lynxContext) {
        this.mIsEnableNewGesture = z;
        if (!isEnableNewGesture()) {
            return;
        }
        this.mGestureDetectorManager = new GestureDetectorManager(this);
        this.mArenaMemberMap = new HashMap();
        this.mCompeteChainCandidates = new LinkedList<>();
        this.mBubbleCandidate = new LinkedList<>();
        this.mGestureHandlerTrigger = new GestureHandlerTrigger(lynxContext, this.mGestureDetectorManager);
    }

    public void registerGestureDetectors(int i, Map<Integer, GestureDetector> map) {
        if (isEnableNewGesture() && map != null && !map.isEmpty() && this.mGestureDetectorManager != null) {
            Iterator<Map.Entry<Integer, GestureDetector>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                this.mGestureDetectorManager.registerGestureDetector(i, it.next().getValue());
            }
        }
    }

    public void unRegisterGestureDetectors(int i, Map<Integer, GestureDetector> map) {
        if (isEnableNewGesture() && map != null && !map.isEmpty() && this.mGestureDetectorManager != null) {
            Iterator<Map.Entry<Integer, GestureDetector>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                this.mGestureDetectorManager.unregisterGestureDetector(i, it.next().getValue());
            }
        }
    }

    public void setGestureDetectorState(int i, int i2, int i3) {
        Map<Integer, WeakReference<GestureArenaMember>> map;
        if (isEnableNewGesture() && this.mGestureHandlerTrigger != null && (map = this.mArenaMemberMap) != null) {
            this.mGestureHandlerTrigger.handleGestureDetectorState(map.get(Integer.valueOf(i)).get(), i2, i3);
        }
    }
}
