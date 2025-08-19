package com.lynx.tasm.gesture.detector;

import android.util.Pair;
import com.lynx.tasm.gesture.GestureArenaMember;
import com.lynx.tasm.gesture.arena.GestureArenaManager;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes46.dex */
public class GestureDetectorManager {
    public final GestureArenaManager mArenaManager;
    public final Map<Integer, Set<Integer>> mGestureToArenaMembers = new HashMap();

    public void onDestroy() {
        this.mGestureToArenaMembers.clear();
    }

    public GestureDetectorManager(GestureArenaManager gestureArenaManager) {
        this.mArenaManager = gestureArenaManager;
    }

    public Pair<HashSet<GestureArenaMember>, HashSet<Integer>> handleSimultaneousWinner(GestureArenaMember gestureArenaMember) {
        Map<Integer, GestureDetector> gestureDetectorMap;
        List<Integer> list;
        if (gestureArenaMember == null || this.mArenaManager == null || (gestureDetectorMap = gestureArenaMember.getGestureDetectorMap()) == null) {
            return null;
        }
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        Iterator<Map.Entry<Integer, GestureDetector>> it = gestureDetectorMap.entrySet().iterator();
        while (it.hasNext()) {
            hashSet2.add(Integer.valueOf(it.next().getValue().getGestureID()));
        }
        for (Map.Entry<Integer, GestureDetector> entry : gestureDetectorMap.entrySet()) {
            if (entry.getValue() != null && (list = entry.getValue().getRelationMap().get("simultaneous")) != null && !list.isEmpty()) {
                Iterator<Integer> it2 = list.iterator();
                while (it2.hasNext()) {
                    int iIntValue = it2.next().intValue();
                    if (hashSet2.contains(Integer.valueOf(iIntValue))) {
                        hashSet3.add(Integer.valueOf(iIntValue));
                    } else {
                        Set<Integer> set = this.mGestureToArenaMembers.get(Integer.valueOf(iIntValue));
                        if (set != null) {
                            Iterator<Integer> it3 = set.iterator();
                            while (it3.hasNext()) {
                                GestureArenaMember memberById = this.mArenaManager.getMemberById(it3.next().intValue());
                                if (memberById != null && memberById.getGestureArenaMemberId() != gestureArenaMember.getGestureArenaMemberId()) {
                                    hashSet.add(memberById);
                                }
                            }
                        }
                    }
                }
            }
        }
        return new Pair<>(hashSet, hashSet3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x007d, code lost:
    
        if (r2 != null) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.LinkedList<com.lynx.tasm.gesture.GestureArenaMember> convertResponseChainToCompeteChain(java.util.LinkedList<com.lynx.tasm.gesture.GestureArenaMember> r9) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.gesture.detector.GestureDetectorManager.convertResponseChainToCompeteChain(java.util.LinkedList):java.util.LinkedList");
    }

    public void registerGestureDetector(int i, GestureDetector gestureDetector) {
        if (gestureDetector == null) {
            return;
        }
        registerGestureIdWithMemberId(gestureDetector.getGestureID(), i);
    }

    public void unregisterGestureDetector(int i, GestureDetector gestureDetector) {
        if (gestureDetector == null) {
            return;
        }
        unregisterGestureIdWithMemberId(gestureDetector.getGestureID(), i);
    }

    private void registerGestureIdWithMemberId(int i, int i2) {
        if (this.mGestureToArenaMembers.get(Integer.valueOf(i)) == null) {
            this.mGestureToArenaMembers.put(Integer.valueOf(i), new HashSet());
        }
        this.mGestureToArenaMembers.get(Integer.valueOf(i)).add(Integer.valueOf(i2));
    }

    private void unregisterGestureIdWithMemberId(int i, int i2) {
        Set<Integer> set = this.mGestureToArenaMembers.get(Integer.valueOf(i));
        if (set != null && !set.isEmpty() && set.contains(Integer.valueOf(i2))) {
            set.remove(Integer.valueOf(i2));
            if (set.isEmpty()) {
                this.mGestureToArenaMembers.remove(Integer.valueOf(i));
            }
        }
    }

    private LinkedList<GestureArenaMember> findCandidatesFromArenaMember(Map<Integer, Set<Integer>> map, GestureArenaMember gestureArenaMember, Set<Integer> set) {
        if (map != null && set != null && gestureArenaMember != null && this.mArenaManager != null) {
            LinkedList<GestureArenaMember> linkedList = new LinkedList<>();
            Iterator<Integer> it = set.iterator();
            while (it.hasNext()) {
                linkedList.add(this.mArenaManager.getMemberById(it.next().intValue()));
            }
            return linkedList;
        }
        return null;
    }

    private LinkedList<Integer> findCandidatesAfterCurrentInChain(LinkedList<GestureArenaMember> linkedList, GestureArenaMember gestureArenaMember, LinkedHashSet<Integer> linkedHashSet) {
        int iLastIndexOf;
        LinkedList<Integer> linkedList2 = null;
        if (linkedList != null && linkedHashSet != null && gestureArenaMember != null && (iLastIndexOf = linkedList.lastIndexOf(gestureArenaMember)) >= 0 && iLastIndexOf < linkedList.size()) {
            linkedList2 = new LinkedList<>();
            Iterator<Integer> it = linkedHashSet.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                for (int i = iLastIndexOf + 1; i < linkedList.size(); i++) {
                    if (iIntValue == linkedList.get(i).getGestureArenaMemberId()) {
                        linkedList2.add(Integer.valueOf(i));
                    }
                }
            }
        }
        return linkedList2;
    }
}
