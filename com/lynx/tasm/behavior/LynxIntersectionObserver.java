package com.lynx.tasm.behavior;

import android.graphics.RectF;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.utils.UnitUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes46.dex */
public class LynxIntersectionObserver {
    public LynxBaseUI mAttachedUI;
    public LynxBaseUI mContainer;
    public float mInitialRatio;
    public boolean mIsCustomEventObserver;
    public WeakReference<LynxIntersectionObserverManager> mManager;
    public float mMarginBottom;
    public float mMarginLeft;
    public float mMarginRight;
    public float mMarginTop;
    public ArrayList<LynxUIObservationTarget> mObservationTargets;
    public boolean mObserveAll;
    public int mObserverId;
    public boolean mRelativeToScreen;
    public LynxBaseUI mRoot;
    public ArrayList<Float> mThresholds;

    public LynxBaseUI getAttachedUI() {
        return this.mAttachedUI;
    }

    public int getObserverId() {
        return this.mObserverId;
    }

    public static class IntersectionObserverEntry {
        public RectF boundingClientRect;
        public float intersectionRatio;
        public RectF intersectionRect;
        public boolean isIntersecting;
        public RectF relativeRect;
        public String relativeToId;
        public double time;

        public IntersectionObserverEntry() {
        }

        public void update() {
            if (this.intersectionRect == null) {
                this.intersectionRatio = 0.0f;
                return;
            }
            float fWidth = this.boundingClientRect.width() * this.boundingClientRect.height();
            float fWidth2 = this.intersectionRect.width() * this.intersectionRect.height();
            if (fWidth > 0.0f) {
                this.intersectionRatio = fWidth2 / fWidth;
            } else {
                this.intersectionRatio = 0.0f;
            }
        }

        public JavaOnlyMap toDictionary() {
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            javaOnlyMap.putMap("relativeRect", rectToDictionary(this.relativeRect));
            javaOnlyMap.putMap("boundingClientRect", rectToDictionary(this.boundingClientRect));
            javaOnlyMap.putMap("intersectionRect", rectToDictionary(this.intersectionRect));
            javaOnlyMap.putDouble("intersectionRatio", this.intersectionRatio);
            javaOnlyMap.putBoolean("isIntersecting", this.isIntersecting);
            javaOnlyMap.putDouble("time", this.time);
            javaOnlyMap.putString("observerId", this.relativeToId);
            return javaOnlyMap;
        }

        private JavaOnlyMap rectToDictionary(RectF rectF) {
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            if (rectF != null) {
                javaOnlyMap.putDouble("left", rectF.left);
                javaOnlyMap.putDouble("right", rectF.right);
                javaOnlyMap.putDouble("top", rectF.top);
                javaOnlyMap.putDouble("bottom", rectF.bottom);
                return javaOnlyMap;
            }
            javaOnlyMap.putDouble("left", 0.0d);
            javaOnlyMap.putDouble("right", 0.0d);
            javaOnlyMap.putDouble("top", 0.0d);
            javaOnlyMap.putDouble("bottom", 0.0d);
            return javaOnlyMap;
        }
    }

    public static class LynxUIObservationTarget {
        public IntersectionObserverEntry entry;
        public int jsCallbackId;
        public LynxBaseUI ui;

        public LynxUIObservationTarget() {
        }
    }

    private LynxUIOwner getRootUIOwner() {
        LynxContext context = getContext();
        if (context == null) {
            LLog.e("LynxIntersectionObserver", "getRootUIOwner failed because context is null");
            return null;
        }
        return context.getLynxUIOwner();
    }

    public void disconnect() {
        this.mObservationTargets.clear();
        this.mManager.get().removeIntersectionObserver(this.mObserverId);
    }

    public LynxContext getContext() {
        LynxIntersectionObserverManager lynxIntersectionObserverManager = this.mManager.get();
        if (lynxIntersectionObserverManager == null) {
            LLog.e("LynxIntersectionObserver", "getContext failed because mManager is null");
            return null;
        }
        return lynxIntersectionObserverManager.getContext();
    }

    public void checkForIntersections() {
        if (this.mObservationTargets.size() == 0) {
            return;
        }
        RectF rootRect = getRootRect();
        Iterator<LynxUIObservationTarget> it = this.mObservationTargets.iterator();
        while (it.hasNext()) {
            checkForIntersectionWithTarget(it.next(), rootRect, false);
        }
    }

    private RectF getRootRect() {
        RectF boundsOnScreenOfLynxBaseUI;
        RectF rectF = new RectF();
        LynxIntersectionObserverManager lynxIntersectionObserverManager = this.mManager.get();
        if (lynxIntersectionObserverManager == null) {
            return rectF;
        }
        LynxBaseUI lynxBaseUI = this.mRoot;
        if (lynxBaseUI != null) {
            boundsOnScreenOfLynxBaseUI = lynxIntersectionObserverManager.getBoundsOnScreenOfLynxBaseUI(lynxBaseUI);
        } else if (this.mRelativeToScreen) {
            boundsOnScreenOfLynxBaseUI = lynxIntersectionObserverManager.getWindowRect(getContext());
        } else {
            boundsOnScreenOfLynxBaseUI = lynxIntersectionObserverManager.getBoundsOnScreenOfLynxBaseUI(lynxIntersectionObserverManager.getContext().getUIBody());
        }
        boundsOnScreenOfLynxBaseUI.left -= this.mMarginLeft;
        boundsOnScreenOfLynxBaseUI.right += this.mMarginRight;
        boundsOnScreenOfLynxBaseUI.top -= this.mMarginTop;
        boundsOnScreenOfLynxBaseUI.bottom += this.mMarginBottom;
        return boundsOnScreenOfLynxBaseUI;
    }

    public void relativeToViewport(ReadableMap readableMap) {
        this.mRoot = null;
        parseMargin(readableMap);
    }

    public void relativeToScreen(ReadableMap readableMap) {
        this.mRoot = null;
        this.mRelativeToScreen = true;
        parseMargin(readableMap);
    }

    private void parseMargin(ReadableMap readableMap) {
        this.mMarginLeft = UnitUtils.toPx(readableMap.getString("left", "0"));
        this.mMarginRight = UnitUtils.toPx(readableMap.getString("right", "0"));
        this.mMarginTop = UnitUtils.toPx(readableMap.getString("top", "0"));
        this.mMarginBottom = UnitUtils.toPx(readableMap.getString("bottom", "0"));
    }

    private boolean hasCrossedThreshold(IntersectionObserverEntry intersectionObserverEntry, IntersectionObserverEntry intersectionObserverEntry2) {
        float f;
        boolean z;
        boolean z2;
        float f2 = -1.0f;
        if (intersectionObserverEntry != null && intersectionObserverEntry.intersectionRect != null) {
            f = intersectionObserverEntry.intersectionRatio;
        } else {
            f = -1.0f;
        }
        if (intersectionObserverEntry2.intersectionRect != null) {
            f2 = intersectionObserverEntry2.intersectionRatio;
        }
        if (f == f2) {
            return false;
        }
        Iterator<Float> it = this.mThresholds.iterator();
        while (it.hasNext()) {
            float fFloatValue = it.next().floatValue();
            if (fFloatValue != f && fFloatValue != f2) {
                if (fFloatValue < f) {
                    z = true;
                } else {
                    z = false;
                }
                if (fFloatValue < f2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z != z2) {
                }
            }
            return true;
        }
        return false;
    }

    public void relativeTo(String str, ReadableMap readableMap) {
        if (!str.startsWith("#")) {
            return;
        }
        if (getContext() == null) {
            LLog.e("LynxIntersectionObserver", "relativeTo failed because context is null");
            this.mRoot = null;
        } else {
            this.mRoot = getContext().findLynxUIByIdSelector(str.substring(1), this.mContainer);
        }
        if (this.mRoot == null) {
            LLog.w("LynxIntersectionObserver", "Can't find element, finding in element");
            if (getRootUIOwner() == null) {
                LLog.e("LynxIntersectionObserver", "relativeTo failed because UIOwner is null");
            } else {
                this.mRoot = getRootUIOwner().findLynxUIByIdSelector(str.substring(1));
            }
        }
        parseMargin(readableMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void observe(java.lang.String r6, int r7) throws java.lang.NumberFormatException {
        /*
            r5 = this;
            com.lynx.tasm.behavior.LynxContext r0 = r5.getContext()
            java.lang.String r4 = "LynxIntersectionObserver"
            if (r0 != 0) goto Le
            java.lang.String r0 = "observe failed because context is null"
            com.lynx.tasm.base.LLog.e(r4, r0)
            return
        Le:
            java.lang.String r0 = "#"
            boolean r0 = r6.startsWith(r0)
            r2 = 1
            if (r0 == 0) goto L38
            com.lynx.tasm.behavior.LynxContext r3 = r5.getContext()
            java.lang.String r1 = r6.substring(r2)
            com.lynx.tasm.behavior.ui.LynxBaseUI r0 = r5.mContainer
            com.lynx.tasm.behavior.ui.LynxBaseUI r3 = r3.findLynxUIByIdSelector(r1, r0)
            if (r3 != 0) goto L53
            java.lang.String r0 = "Can't find element, finding in element"
            com.lynx.tasm.base.LLog.w(r4, r0)
            com.lynx.tasm.behavior.LynxUIOwner r0 = r5.getRootUIOwner()
            if (r0 != 0) goto L45
            java.lang.String r0 = "observe failed because UIOwner is null"
            com.lynx.tasm.base.LLog.e(r4, r0)
        L37:
            return
        L38:
            int r1 = java.lang.Integer.parseInt(r6)     // Catch: java.lang.NumberFormatException -> L83
            com.lynx.tasm.behavior.LynxContext r0 = r5.getContext()     // Catch: java.lang.NumberFormatException -> L83
            com.lynx.tasm.behavior.ui.LynxBaseUI r3 = r0.findLynxUIBySign(r1)     // Catch: java.lang.NumberFormatException -> L83
            goto L51
        L45:
            com.lynx.tasm.behavior.LynxUIOwner r1 = r5.getRootUIOwner()
            java.lang.String r0 = r6.substring(r2)
            com.lynx.tasm.behavior.ui.LynxBaseUI r3 = r1.findLynxUIByIdSelector(r0)
        L51:
            if (r3 == 0) goto L37
        L53:
            r1 = 0
        L54:
            java.util.ArrayList<com.lynx.tasm.behavior.LynxIntersectionObserver$LynxUIObservationTarget> r0 = r5.mObservationTargets
            int r0 = r0.size()
            if (r1 >= r0) goto L6c
            java.util.ArrayList<com.lynx.tasm.behavior.LynxIntersectionObserver$LynxUIObservationTarget> r0 = r5.mObservationTargets
            java.lang.Object r0 = r0.get(r1)
            com.lynx.tasm.behavior.LynxIntersectionObserver$LynxUIObservationTarget r0 = (com.lynx.tasm.behavior.LynxIntersectionObserver.LynxUIObservationTarget) r0
            com.lynx.tasm.behavior.ui.LynxBaseUI r0 = r0.ui
            if (r0 != r3) goto L69
            return
        L69:
            int r1 = r1 + 1
            goto L54
        L6c:
            com.lynx.tasm.behavior.LynxIntersectionObserver$LynxUIObservationTarget r1 = new com.lynx.tasm.behavior.LynxIntersectionObserver$LynxUIObservationTarget
            r0 = 0
            r1.<init>()
            r1.ui = r3
            r1.jsCallbackId = r7
            java.util.ArrayList<com.lynx.tasm.behavior.LynxIntersectionObserver$LynxUIObservationTarget> r0 = r5.mObservationTargets
            r0.add(r1)
            android.graphics.RectF r0 = r5.getRootRect()
            r5.checkForIntersectionWithTarget(r1, r0, r2)
            return
        L83:
            java.lang.String r0 = "observe failed because uid is invalid"
            com.lynx.tasm.base.LLog.e(r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.LynxIntersectionObserver.observe(java.lang.String, int):void");
    }

    private void checkForIntersectionWithTarget(LynxUIObservationTarget lynxUIObservationTarget, RectF rectF, boolean z) {
        LynxIntersectionObserverManager lynxIntersectionObserverManager;
        String idSelector;
        WeakReference<LynxIntersectionObserverManager> weakReference = this.mManager;
        if (weakReference == null || (lynxIntersectionObserverManager = weakReference.get()) == null) {
            return;
        }
        RectF boundsOnScreenOfLynxBaseUI = lynxIntersectionObserverManager.getBoundsOnScreenOfLynxBaseUI(lynxUIObservationTarget.ui);
        RectF rectFComputeTargetAndRootIntersection = computeTargetAndRootIntersection(lynxUIObservationTarget.ui, boundsOnScreenOfLynxBaseUI, rectF);
        IntersectionObserverEntry intersectionObserverEntry = new IntersectionObserverEntry();
        if (rectFComputeTargetAndRootIntersection != null && !rectFComputeTargetAndRootIntersection.isEmpty()) {
            intersectionObserverEntry.isIntersecting = true;
        }
        intersectionObserverEntry.boundingClientRect = boundsOnScreenOfLynxBaseUI;
        intersectionObserverEntry.relativeRect = rectF;
        intersectionObserverEntry.intersectionRect = rectFComputeTargetAndRootIntersection;
        intersectionObserverEntry.time = 0.0d;
        LynxBaseUI lynxBaseUI = lynxUIObservationTarget.ui;
        if (lynxBaseUI != null && lynxBaseUI.getIdSelector() != null) {
            idSelector = lynxUIObservationTarget.ui.getIdSelector();
        } else {
            idSelector = "";
        }
        intersectionObserverEntry.relativeToId = idSelector;
        intersectionObserverEntry.update();
        IntersectionObserverEntry intersectionObserverEntry2 = lynxUIObservationTarget.entry;
        lynxUIObservationTarget.entry = intersectionObserverEntry;
        int i = lynxUIObservationTarget.jsCallbackId;
        if (z) {
            if (this.mInitialRatio >= intersectionObserverEntry.intersectionRatio) {
                return;
            }
        } else if (!hasCrossedThreshold(intersectionObserverEntry2, intersectionObserverEntry)) {
            return;
        }
        if (this.mIsCustomEventObserver) {
            lynxIntersectionObserverManager.sendIntersectionObserverEvent(this.mAttachedUI.getSign(), intersectionObserverEntry.toDictionary());
        } else {
            lynxIntersectionObserverManager.callIntersectionObserver(this.mObserverId, i, intersectionObserverEntry.toDictionary());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b1 A[PHI: r9 r10
      0x00b1: PHI (r9v3 android.graphics.RectF) = (r9v1 android.graphics.RectF), (r9v5 android.graphics.RectF) binds: [B:20:0x0043, B:35:0x008b] A[DONT_GENERATE, DONT_INLINE]
      0x00b1: PHI (r10v2 boolean) = (r10v3 boolean), (r10v4 boolean) binds: [B:20:0x0043, B:35:0x008b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0045 A[EDGE_INSN: B:48:0x0045->B:21:0x0045 BREAK  A[LOOP:0: B:16:0x003a->B:52:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0045 A[EDGE_INSN: B:51:0x0045->B:21:0x0045 BREAK  A[LOOP:0: B:16:0x003a->B:52:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[LOOP:0: B:16:0x003a->B:52:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.graphics.RectF computeTargetAndRootIntersection(com.lynx.tasm.behavior.ui.LynxBaseUI r13, android.graphics.RectF r14, android.graphics.RectF r15) {
        /*
            r12 = this;
            boolean r0 = r13.isVisible()
            r11 = 0
            if (r0 != 0) goto L8
            return r11
        L8:
            java.lang.ref.WeakReference<com.lynx.tasm.behavior.LynxIntersectionObserverManager> r0 = r12.mManager
            java.lang.Object r5 = r0.get()
            com.lynx.tasm.behavior.LynxIntersectionObserverManager r5 = (com.lynx.tasm.behavior.LynxIntersectionObserverManager) r5
            if (r5 != 0) goto L13
            return r11
        L13:
            com.lynx.tasm.behavior.ui.UIParent r4 = r13.getParent()
            com.lynx.tasm.behavior.ui.LynxBaseUI r4 = (com.lynx.tasm.behavior.ui.LynxBaseUI) r4
            com.lynx.tasm.behavior.ui.LynxBaseUI r7 = r12.mRoot
            if (r7 != 0) goto L39
            com.lynx.tasm.behavior.LynxContext r0 = r5.getContext()
            if (r0 == 0) goto Lce
            com.lynx.tasm.behavior.LynxContext r0 = r5.getContext()
            com.lynx.tasm.behavior.LynxUIOwner r0 = r0.getLynxUIOwner()
            if (r0 == 0) goto Lce
            com.lynx.tasm.behavior.LynxContext r0 = r5.getContext()
            com.lynx.tasm.behavior.LynxUIOwner r0 = r0.getLynxUIOwner()
            com.lynx.tasm.behavior.ui.UIBody r7 = r0.getRootUI()
        L39:
            r9 = r14
        L3a:
            if (r4 == 0) goto L45
            boolean r0 = r4.isVisible()
            if (r0 != 0) goto L70
            return r11
        L43:
            if (r9 != 0) goto Lb1
        L45:
            boolean r0 = r12.mRelativeToScreen
            if (r0 == 0) goto Ld7
            com.lynx.tasm.behavior.LynxContext r0 = r5.getContext()
            com.lynx.tasm.behavior.LynxUIOwner r0 = r0.getLynxUIOwner()
            com.lynx.tasm.behavior.ui.UIBody r0 = r0.getRootUI()
            android.graphics.RectF r2 = r5.getBoundsOnScreenOfLynxBaseUI(r0)
            float r1 = r2.left
            float r0 = r2.top
            r14.offset(r1, r0)
            if (r9 == 0) goto Ld7
            float r1 = r2.left
            float r0 = r2.top
            r9.offset(r1, r0)
            boolean r0 = r9.intersect(r15)
            if (r0 != 0) goto Ld7
            return r11
        L70:
            if (r4 != r7) goto Lbc
            boolean r0 = r12.mRelativeToScreen
            r10 = 1
            if (r0 == 0) goto Lba
            android.graphics.RectF r0 = r5.getBoundsOnScreenOfLynxBaseUI(r4)
        L7b:
            if (r0 == 0) goto L43
            float r6 = r9.left
            float r3 = r9.top
            float r2 = r9.right
            float r1 = r9.bottom
            boolean r1 = r0.intersects(r6, r3, r2, r1)
            if (r1 == 0) goto Lc8
            android.graphics.RectF r8 = new android.graphics.RectF
            float r2 = r0.left
            float r1 = r9.left
            float r6 = java.lang.Math.max(r2, r1)
            float r2 = r0.top
            float r1 = r9.top
            float r3 = java.lang.Math.max(r2, r1)
            float r2 = r0.right
            float r1 = r9.right
            float r2 = java.lang.Math.min(r2, r1)
            float r1 = r0.bottom
            float r0 = r9.bottom
            float r0 = java.lang.Math.min(r1, r0)
            r8.<init>(r6, r3, r2, r0)
            r9 = r8
        Lb1:
            com.lynx.tasm.behavior.ui.UIParent r4 = r4.getParent()
            com.lynx.tasm.behavior.ui.LynxBaseUI r4 = (com.lynx.tasm.behavior.ui.LynxBaseUI) r4
            if (r10 != 0) goto L45
            goto L3a
        Lba:
            r0 = r15
            goto L7b
        Lbc:
            int r0 = r4.getOverflow()
            if (r0 != 0) goto Lcb
            android.graphics.RectF r0 = r5.getBoundsOnScreenOfLynxBaseUI(r4)
            r10 = 0
            goto L7b
        Lc8:
            r9 = r11
            goto L45
        Lcb:
            r10 = 0
            goto L43
        Lce:
            java.lang.String r1 = "LynxIntersectionObserver"
            java.lang.String r0 = "Get UI error"
            com.lynx.tasm.base.LLog.e(r1, r0)
            goto L39
        Ld7:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.LynxIntersectionObserver.computeTargetAndRootIntersection(com.lynx.tasm.behavior.ui.LynxBaseUI, android.graphics.RectF, android.graphics.RectF):android.graphics.RectF");
    }

    public LynxIntersectionObserver(LynxIntersectionObserverManager lynxIntersectionObserverManager, ReadableMap readableMap, LynxBaseUI lynxBaseUI) {
        this(lynxIntersectionObserverManager, -1, GeckoXAdapter.INVALID_BUCKET_ID, readableMap);
        this.mAttachedUI = lynxBaseUI;
        String string = readableMap.getString("relativeToIdSelector", null);
        this.mRelativeToScreen = readableMap.getBoolean("relativeToScreen", false);
        this.mMarginLeft = UnitUtils.toPx(readableMap.getString("marginLeft", "0"));
        this.mMarginRight = UnitUtils.toPx(readableMap.getString("marginRight", "0"));
        this.mMarginTop = UnitUtils.toPx(readableMap.getString("marginTop", "0"));
        this.mMarginBottom = UnitUtils.toPx(readableMap.getString("marginBottom", "0"));
        if (string != null && string.startsWith("#")) {
            this.mRoot = this.mManager.get().getContext().getLynxUIOwner().findLynxUIByIdSelectorSearchUp(string.substring(1), this.mAttachedUI);
        }
        this.mIsCustomEventObserver = true;
        LynxUIObservationTarget lynxUIObservationTarget = new LynxUIObservationTarget();
        lynxUIObservationTarget.ui = lynxBaseUI;
        this.mObservationTargets.add(lynxUIObservationTarget);
        checkForIntersectionWithTarget(lynxUIObservationTarget, getRootRect(), true);
    }

    public LynxIntersectionObserver(LynxIntersectionObserverManager lynxIntersectionObserverManager, int i, String str, ReadableMap readableMap) {
        this.mManager = new WeakReference<>(lynxIntersectionObserverManager);
        this.mObserverId = i;
        if (GeckoXAdapter.INVALID_BUCKET_ID.equals(str)) {
            this.mContainer = this.mManager.get().getContext().getUIBody();
        } else {
            this.mContainer = this.mManager.get().getContext().findLynxUIByComponentId(str);
        }
        this.mThresholds = new ArrayList<>();
        ReadableArray array = readableMap.getArray("thresholds");
        if (array != null) {
            for (int i2 = 0; i2 < array.size(); i2++) {
                this.mThresholds.add(Float.valueOf((float) array.getDouble(i2)));
            }
        } else {
            this.mThresholds.add(Float.valueOf(0.0f));
        }
        this.mInitialRatio = (float) readableMap.getDouble("initialRatio", 0.0d);
        this.mObserveAll = readableMap.getBoolean("observeAll", false);
        this.mObservationTargets = new ArrayList<>();
        this.mIsCustomEventObserver = false;
    }
}
