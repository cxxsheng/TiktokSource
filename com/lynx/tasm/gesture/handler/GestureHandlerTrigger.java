package com.lynx.tasm.gesture.handler;

import android.util.Pair;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.widget.OverScroller;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.utils.LynxUIHelper;
import com.lynx.tasm.event.LynxTouchEvent;
import com.lynx.tasm.gesture.GestureArenaMember;
import com.lynx.tasm.gesture.detector.GestureDetectorManager;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes46.dex */
public class GestureHandlerTrigger {
    public LynxContext mContext;
    public GestureArenaMember mDuplicatedMember;
    public final GestureDetectorManager mGestureDetectorManager;
    public int mLastFlingScrollX;
    public int mLastFlingScrollY;
    public int mLastFlingTargetId;
    public GestureArenaMember mLastFlingWinner;
    public GestureArenaMember mLastWinner;
    public final OverScroller mScroller;
    public HashSet<Integer> mSimultaneousGestureIds;
    public HashSet<GestureArenaMember> mSimultaneousWinners;
    public VelocityTracker mVelocityTracker;
    public GestureArenaMember mWinner;

    public void onDestroy() {
        recycleVelocityTracker();
        this.mContext = null;
        HashSet<GestureArenaMember> hashSet = this.mSimultaneousWinners;
        if (hashSet != null) {
            hashSet.clear();
        }
    }

    private void recycleVelocityTracker() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            try {
                velocityTracker.recycle();
            } catch (IllegalStateException e) {
                LLog.e("GestureHandlerTrigger", e.toString());
            }
            this.mVelocityTracker = null;
        }
    }

    private void startGestureFling() {
        GestureArenaMember gestureArenaMember = this.mWinner;
        if (gestureArenaMember != null && this.mVelocityTracker != null) {
            this.mLastFlingWinner = gestureArenaMember;
            this.mScroller.fling(gestureArenaMember.getMemberScrollX(), this.mLastFlingWinner.getMemberScrollY(), (int) (-this.mVelocityTracker.getXVelocity()), (int) (-this.mVelocityTracker.getYVelocity()), Integer.MIN_VALUE, UserPublishActiveness.INVALID_VALUE, Integer.MIN_VALUE, UserPublishActiveness.INVALID_VALUE, 0, 0);
            this.mLastFlingWinner.onInvalidate();
            this.mLastFlingScrollX = this.mLastFlingWinner.getMemberScrollX();
            this.mLastFlingScrollY = this.mLastFlingWinner.getMemberScrollY();
        }
    }

    private void updateLastWinner(GestureArenaMember gestureArenaMember) {
        if (this.mLastWinner != gestureArenaMember) {
            this.mLastWinner = gestureArenaMember;
        }
    }

    public void initCurrentWinnerWhenDown(GestureArenaMember gestureArenaMember) {
        this.mWinner = gestureArenaMember;
        updateLastWinner(gestureArenaMember);
        updateSimultaneousWinner(this.mWinner);
        resetGestureHandlerAndSimultaneous(this.mWinner);
    }

    private void resetCandidatesGestures(List<GestureArenaMember> list) {
        if (list == null) {
            return;
        }
        Iterator<GestureArenaMember> it = list.iterator();
        while (it.hasNext()) {
            resetGestureHandlerAndSimultaneous(it.next());
        }
        this.mDuplicatedMember = null;
    }

    private void resetGestureHandlerAndSimultaneous(GestureArenaMember gestureArenaMember) {
        resetGestureHandler(gestureArenaMember);
        HashSet<GestureArenaMember> hashSet = this.mSimultaneousWinners;
        if (hashSet != null) {
            Iterator<GestureArenaMember> it = hashSet.iterator();
            while (it.hasNext()) {
                resetGestureHandler(it.next());
            }
        }
    }

    private void updateSimultaneousWinner(GestureArenaMember gestureArenaMember) {
        Pair<HashSet<GestureArenaMember>, HashSet<Integer>> pairHandleSimultaneousWinner = this.mGestureDetectorManager.handleSimultaneousWinner(gestureArenaMember);
        if (pairHandleSimultaneousWinner == null) {
            return;
        }
        this.mSimultaneousWinners = (HashSet) pairHandleSimultaneousWinner.first;
        this.mSimultaneousGestureIds = (HashSet) pairHandleSimultaneousWinner.second;
    }

    private void resetGestureHandler(GestureArenaMember gestureArenaMember) {
        Map<Integer, BaseGestureHandler> gestureHandlers;
        if (gestureArenaMember == null || (gestureHandlers = gestureArenaMember.getGestureHandlers()) == null) {
            return;
        }
        Iterator<BaseGestureHandler> it = gestureHandlers.values().iterator();
        while (it.hasNext()) {
            it.next().reset();
        }
    }

    private int getCurrentMemberState(GestureArenaMember gestureArenaMember) {
        Map<Integer, BaseGestureHandler> gestureHandlers;
        if (gestureArenaMember == null || (gestureHandlers = gestureArenaMember.getGestureHandlers()) == null) {
            return 3;
        }
        int gestureStatus = -1;
        for (BaseGestureHandler baseGestureHandler : gestureHandlers.values()) {
            if (baseGestureHandler.isEnd()) {
                resetGestureHandlerAndSimultaneous(gestureArenaMember);
                this.mLastWinner = null;
                return 4;
            }
            if (baseGestureHandler.isActive()) {
                failOthersMembersInRaceRelation(gestureArenaMember, baseGestureHandler.getGestureDetector().getGestureID(), this.mSimultaneousGestureIds);
                return 2;
            }
            if (gestureStatus < 0) {
                gestureStatus = baseGestureHandler.getGestureStatus();
            } else if (gestureStatus > baseGestureHandler.getGestureStatus()) {
                gestureStatus = baseGestureHandler.getGestureStatus();
            }
        }
        return gestureStatus;
    }

    public void computeScroll(LinkedList<GestureArenaMember> linkedList) {
        if (this.mScroller.computeScrollOffset()) {
            int currX = this.mScroller.getCurrX();
            int currY = this.mScroller.getCurrY();
            int i = currX - this.mLastFlingScrollX;
            int i2 = currY - this.mLastFlingScrollY;
            this.mLastFlingScrollX = currX;
            this.mLastFlingScrollY = currY;
            this.mLastFlingWinner = reCompeteByGestures(linkedList, this.mLastFlingWinner);
            findNextWinnerInBegin(null, linkedList, 0.0f, 0.0f, null);
            GestureArenaMember gestureArenaMember = this.mLastFlingWinner;
            if (gestureArenaMember != null) {
                this.mLastFlingTargetId = gestureArenaMember.getGestureArenaMemberId();
                dispatchMotionEventWithSimultaneous(this.mLastFlingWinner, i, i2, null, null);
                if (this.mScroller.isFinished()) {
                    dispatchMotionEventWithSimultaneousAndReCompete(this.mLastFlingWinner, Float.MIN_VALUE, Float.MIN_VALUE, null, linkedList, null);
                    return;
                }
                return;
            }
            this.mLastFlingTargetId = 0;
            if (this.mScroller.isFinished()) {
                return;
            }
            this.mScroller.abortAnimation();
        }
    }

    public GestureHandlerTrigger(LynxContext lynxContext, GestureDetectorManager gestureDetectorManager) {
        this.mScroller = new OverScroller(lynxContext);
        this.mContext = lynxContext;
        this.mGestureDetectorManager = gestureDetectorManager;
    }

    public BaseGestureHandler getGestureHandlerById(GestureArenaMember gestureArenaMember, int i) {
        Map<Integer, BaseGestureHandler> gestureHandlers = gestureArenaMember.getGestureHandlers();
        if (gestureHandlers == null) {
            return null;
        }
        for (BaseGestureHandler baseGestureHandler : gestureHandlers.values()) {
            if (baseGestureHandler.getGestureDetector().getGestureID() == i) {
                return baseGestureHandler;
            }
        }
        return null;
    }

    private GestureArenaMember reCompeteByGestures(LinkedList<GestureArenaMember> linkedList, GestureArenaMember gestureArenaMember) {
        boolean z;
        GestureArenaMember gestureArenaMember2;
        if ((gestureArenaMember == null && this.mLastWinner == null) || linkedList == null) {
            return null;
        }
        if (gestureArenaMember == null && (gestureArenaMember2 = this.mLastWinner) != null) {
            resetGestureHandlerAndSimultaneous(gestureArenaMember2);
            z = true;
            gestureArenaMember = gestureArenaMember2;
        } else {
            z = false;
        }
        int currentMemberState = getCurrentMemberState(gestureArenaMember);
        if (currentMemberState <= 2) {
            return gestureArenaMember;
        }
        if (currentMemberState == 4 || z) {
            return null;
        }
        int iIndexOf = linkedList.indexOf(gestureArenaMember);
        int iLastIndexOf = linkedList.lastIndexOf(gestureArenaMember);
        if (iIndexOf != iLastIndexOf) {
            GestureArenaMember gestureArenaMember3 = this.mDuplicatedMember;
            if (gestureArenaMember3 != null) {
                resetGestureHandlerAndSimultaneous(gestureArenaMember3);
                iIndexOf = iLastIndexOf;
            } else {
                this.mDuplicatedMember = linkedList.get(iIndexOf);
            }
        }
        if (iIndexOf >= 0 && iIndexOf < linkedList.size()) {
            int gestureArenaMemberId = linkedList.get(iIndexOf).getGestureArenaMemberId();
            for (int i = iIndexOf + 1; i < linkedList.size(); i++) {
                GestureArenaMember gestureArenaMember4 = linkedList.get(i);
                if (gestureArenaMember4.getGestureArenaMemberId() != gestureArenaMemberId) {
                    if (this.mDuplicatedMember == gestureArenaMember4) {
                        this.mDuplicatedMember = null;
                    } else {
                        resetGestureHandlerAndSimultaneous(gestureArenaMember4);
                    }
                    int currentMemberState2 = getCurrentMemberState(gestureArenaMember4);
                    if (currentMemberState2 <= 2) {
                        return gestureArenaMember4;
                    }
                    if (currentMemberState2 == 4) {
                        return null;
                    }
                }
            }
            for (int i2 = 0; i2 < iIndexOf; i2++) {
                GestureArenaMember gestureArenaMember5 = linkedList.get(i2);
                if (gestureArenaMember5.getGestureArenaMemberId() != gestureArenaMemberId) {
                    if (this.mDuplicatedMember == gestureArenaMember5) {
                        this.mDuplicatedMember = null;
                    } else {
                        resetGestureHandlerAndSimultaneous(gestureArenaMember5);
                    }
                    int currentMemberState3 = getCurrentMemberState(gestureArenaMember5);
                    if (currentMemberState3 <= 2) {
                        return gestureArenaMember5;
                    }
                    if (currentMemberState3 == 4) {
                        return null;
                    }
                }
            }
        }
        return null;
    }

    public void handleGestureDetectorState(GestureArenaMember gestureArenaMember, int i, int i2) {
        if (gestureArenaMember == null) {
            return;
        }
        BaseGestureHandler gestureHandlerById = getGestureHandlerById(gestureArenaMember, i);
        if (i2 != 2) {
            if (i2 == 3 && gestureHandlerById != null) {
                gestureHandlerById.end();
                return;
            }
            return;
        }
        if (gestureHandlerById == null) {
            return;
        }
        gestureHandlerById.fail();
    }

    private void failOthersMembersInRaceRelation(GestureArenaMember gestureArenaMember, int i, Set<Integer> set) {
        Map<Integer, BaseGestureHandler> gestureHandlers;
        if (gestureArenaMember == null || (gestureHandlers = gestureArenaMember.getGestureHandlers()) == null) {
            return;
        }
        for (BaseGestureHandler baseGestureHandler : gestureHandlers.values()) {
            if (baseGestureHandler.getGestureDetector().getGestureID() != i && !set.contains(Integer.valueOf(baseGestureHandler.getGestureDetector().getGestureID()))) {
                baseGestureHandler.fail();
            }
        }
    }

    private void stopFlingByLastFlingMember(LynxTouchEvent lynxTouchEvent, LinkedList<GestureArenaMember> linkedList, LinkedList<GestureArenaMember> linkedList2, MotionEvent motionEvent) {
        if (linkedList2 == null) {
            return;
        }
        Iterator<GestureArenaMember> it = linkedList2.iterator();
        while (it.hasNext()) {
            GestureArenaMember next = it.next();
            if ((this.mWinner != null && this.mLastFlingTargetId == next.getGestureArenaMemberId()) || this.mLastFlingTargetId == 0) {
                this.mLastFlingTargetId = 0;
                if (!this.mScroller.isFinished()) {
                    dispatchMotionEventWithSimultaneousAndReCompete(this.mWinner, 0.0f, 0.0f, lynxTouchEvent, linkedList, motionEvent);
                    this.mScroller.abortAnimation();
                    LynxContext lynxContext = this.mContext;
                    if (lynxContext != null) {
                        lynxContext.onGestureRecognized();
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public void dispatchBubbleTouchEvent(String str, LynxTouchEvent lynxTouchEvent, LinkedList<GestureArenaMember> linkedList, GestureArenaMember gestureArenaMember) {
        if (gestureArenaMember == null) {
            return;
        }
        if (!"touchstart".equals(str) && !"touchmove".equals(str) && !"touchcancel".equals(str) && !"touchend".equals(str)) {
            return;
        }
        for (int i = 0; i < linkedList.size(); i++) {
            Map<Integer, BaseGestureHandler> gestureHandlers = linkedList.get(i).getGestureHandlers();
            if (gestureHandlers != null) {
                for (BaseGestureHandler baseGestureHandler : gestureHandlers.values()) {
                    str.getClass();
                    switch (str.hashCode()) {
                        case -1578593149:
                            if (str.equals("touchstart")) {
                                baseGestureHandler.onTouchesDown(lynxTouchEvent);
                                break;
                            } else {
                                break;
                            }
                        case -819532484:
                            if (str.equals("touchend")) {
                                baseGestureHandler.onTouchesUp(lynxTouchEvent);
                                break;
                            } else {
                                break;
                            }
                        case 364536720:
                            if (str.equals("touchmove")) {
                                baseGestureHandler.onTouchesMove(lynxTouchEvent);
                                break;
                            } else {
                                break;
                            }
                        case 2127979129:
                            if (str.equals("touchcancel")) {
                                baseGestureHandler.onTouchesCancel(lynxTouchEvent);
                                break;
                            } else {
                                break;
                            }
                    }
                }
            }
        }
    }

    public void resolveTouchEvent(MotionEvent motionEvent, LinkedList<GestureArenaMember> linkedList, LynxTouchEvent lynxTouchEvent, LinkedList<GestureArenaMember> linkedList2) {
        int iPx2dip;
        int iPx2dip2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        return;
                    }
                } else {
                    VelocityTracker velocityTracker = this.mVelocityTracker;
                    if (velocityTracker != null) {
                        velocityTracker.addMovement(motionEvent);
                    }
                    GestureArenaMember gestureArenaMemberReCompeteByGestures = reCompeteByGestures(linkedList, this.mWinner);
                    this.mWinner = gestureArenaMemberReCompeteByGestures;
                    if (gestureArenaMemberReCompeteByGestures == this.mLastWinner) {
                        dispatchMotionEventWithSimultaneous(gestureArenaMemberReCompeteByGestures, motionEvent.getX(), motionEvent.getY(), lynxTouchEvent, motionEvent);
                    }
                    findNextWinnerInBegin(lynxTouchEvent, linkedList, motionEvent.getX(), motionEvent.getY(), motionEvent);
                    return;
                }
            }
            dispatchMotionEventWithSimultaneousAndReCompete(this.mWinner, motionEvent.getX(), motionEvent.getY(), null, linkedList, motionEvent);
            VelocityTracker velocityTracker2 = this.mVelocityTracker;
            if (velocityTracker2 != null) {
                velocityTracker2.computeCurrentVelocity(1000);
                iPx2dip = LynxUIHelper.px2dip(this.mContext, this.mVelocityTracker.getXVelocity());
                iPx2dip2 = LynxUIHelper.px2dip(this.mContext, this.mVelocityTracker.getYVelocity());
            } else {
                iPx2dip = 0;
                iPx2dip2 = 0;
            }
            if (this.mWinner != null && (Math.abs(iPx2dip) > 300 || Math.abs(iPx2dip2) > 300)) {
                startGestureFling();
                return;
            } else {
                dispatchMotionEventWithSimultaneousAndReCompete(this.mWinner, Float.MIN_VALUE, Float.MIN_VALUE, null, linkedList, null);
                return;
            }
        }
        resetCandidatesGestures(linkedList);
        stopFlingByLastFlingMember(lynxTouchEvent, linkedList, linkedList2, motionEvent);
        dispatchMotionEventWithSimultaneousAndReCompete(this.mWinner, motionEvent.getX(), motionEvent.getY(), lynxTouchEvent, linkedList, motionEvent);
        findNextWinnerInBegin(lynxTouchEvent, linkedList, motionEvent.getX(), motionEvent.getY(), motionEvent);
        VelocityTracker velocityTracker3 = this.mVelocityTracker;
        if (velocityTracker3 == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        } else {
            velocityTracker3.clear();
        }
        this.mVelocityTracker.addMovement(motionEvent);
    }

    private void dispatchMotionEventWithSimultaneous(GestureArenaMember gestureArenaMember, float f, float f2, LynxTouchEvent lynxTouchEvent, MotionEvent motionEvent) {
        dispatchMotionEventWithSimultaneousAndReCompete(gestureArenaMember, f, f2, lynxTouchEvent, null, motionEvent);
    }

    private void dispatchMotionEventOnCurrentWinner(MotionEvent motionEvent, GestureArenaMember gestureArenaMember, LynxTouchEvent lynxTouchEvent, float f, float f2) {
        Map<Integer, BaseGestureHandler> gestureHandlers;
        if (gestureArenaMember == null || (gestureHandlers = gestureArenaMember.getGestureHandlers()) == null) {
            return;
        }
        Iterator<BaseGestureHandler> it = gestureHandlers.values().iterator();
        while (it.hasNext()) {
            it.next().handleMotionEvent(motionEvent, lynxTouchEvent, f, f2);
        }
    }

    private void findNextWinnerInBegin(LynxTouchEvent lynxTouchEvent, LinkedList<GestureArenaMember> linkedList, float f, float f2, MotionEvent motionEvent) {
        for (int i = 0; i < linkedList.size(); i++) {
            GestureArenaMember gestureArenaMember = this.mWinner;
            if (gestureArenaMember != this.mLastWinner && gestureArenaMember != null) {
                updateLastWinner(gestureArenaMember);
                updateSimultaneousWinner(this.mWinner);
                dispatchMotionEventWithSimultaneousAndReCompete(this.mWinner, f, f2, lynxTouchEvent, linkedList, motionEvent);
            } else {
                return;
            }
        }
        dispatchMotionEventWithSimultaneousAndReCompete(this.mLastWinner, f, f2, lynxTouchEvent, linkedList, motionEvent);
    }

    private void dispatchMotionEventWithSimultaneousAndReCompete(GestureArenaMember gestureArenaMember, float f, float f2, LynxTouchEvent lynxTouchEvent, LinkedList<GestureArenaMember> linkedList, MotionEvent motionEvent) {
        if (gestureArenaMember == null) {
            return;
        }
        dispatchMotionEventOnCurrentWinner(motionEvent, gestureArenaMember, lynxTouchEvent, f, f2);
        HashSet<GestureArenaMember> hashSet = this.mSimultaneousWinners;
        if (hashSet != null) {
            Iterator<GestureArenaMember> it = hashSet.iterator();
            while (it.hasNext()) {
                dispatchMotionEventOnCurrentWinner(motionEvent, it.next(), lynxTouchEvent, f, f2);
            }
        }
        if (linkedList != null) {
            this.mWinner = reCompeteByGestures(linkedList, this.mWinner);
        }
    }
}
