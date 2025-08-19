package com.lynx.tasm.behavior.ui;

import android.graphics.RectF;
import android.util.DisplayMetrics;
import android.view.Choreographer;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxObserverManager;
import com.lynx.tasm.behavior.ui.UIBody;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.utils.UIThreadUtils;
import com.lynx.tasm.utils.UnitUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes46.dex */
public class UIExposure extends LynxObserverManager {
    public final String TAG;
    public final String UIAPPEAREVENT;
    public final String UIDISAPPEAREVENT;
    public final CallBack mCallBack;
    public ICallBack mCallback;
    public final HashMap<String, UIExposureDetail> mExposureDetailMap;
    public boolean mIsStopExposure;
    public HashSet<UIExposureDetail> mUiInWindowBefore;
    public HashSet<UIExposureDetail> mUiInWindowNow;
    public RectF mWindowRect;

    public interface ICallBack {
        boolean canSendGlobalEvent();

        LynxBaseUI findNode(int i);

        void sendGlobalEvent(String str, JavaOnlyArray javaOnlyArray);
    }

    public static class UIExposureDetail {
        public final ReadableMap mDataSet;
        public final String mExposureID;
        public final String mExposureScene;
        public final JavaOnlyMap mExtraData;
        public final int mSign;
        public final WeakReference<LynxBaseUI> mUI;
        public final String mUniqueID;
        public final JavaOnlyMap mUseOptions;

        public int getSign() {
            return this.mSign;
        }

        public int hashCode() {
            LynxBaseUI lynxBaseUI = this.mUI.get();
            if (lynxBaseUI != null) {
                return lynxBaseUI.hashCode();
            }
            return 0;
        }

        public HashMap<String, Object> toMap() {
            HashMap<String, Object> map = new HashMap<>();
            map.put("exposure-id", this.mExposureID);
            map.put("exposure-scene", this.mExposureScene);
            map.put("dataset", this.mDataSet);
            map.put("unique-id", this.mUniqueID);
            map.put("extra-data", this.mExtraData);
            return map;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            UIExposureDetail uIExposureDetail = (UIExposureDetail) obj;
            if (this.mSign == uIExposureDetail.mSign && this.mExposureScene.equals(uIExposureDetail.mExposureScene) && this.mExposureID.equals(uIExposureDetail.mExposureID) && this.mUniqueID.equals(uIExposureDetail.mUniqueID)) {
                return true;
            }
            return false;
        }

        public UIExposureDetail(LynxBaseUI lynxBaseUI, String str, JavaOnlyMap javaOnlyMap, JavaOnlyMap javaOnlyMap2) {
            JavaOnlyMap javaOnlyMap3;
            this.mUI = new WeakReference<>(lynxBaseUI);
            if (lynxBaseUI.getExposureID() == null) {
                this.mExposureID = "";
            } else {
                this.mExposureID = lynxBaseUI.getExposureID();
            }
            if (lynxBaseUI.getExposureScene() == null) {
                this.mExposureScene = "";
            } else {
                this.mExposureScene = lynxBaseUI.getExposureScene();
            }
            this.mSign = lynxBaseUI.getSign();
            this.mDataSet = lynxBaseUI.getDataset();
            this.mUniqueID = str == null ? "" : str;
            if (javaOnlyMap != null) {
                javaOnlyMap3 = JavaOnlyMap.from(javaOnlyMap);
            } else {
                javaOnlyMap3 = new JavaOnlyMap();
            }
            this.mExtraData = javaOnlyMap3;
            this.mUseOptions = javaOnlyMap2;
        }
    }

    public void clear() {
        UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: com.lynx.tasm.behavior.ui.UIExposure.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                UIExposure.this.destroy();
                UIExposure.this.mExposureDetailMap.clear();
                UIExposure uIExposure = UIExposure.this;
                uIExposure.sendEvent(uIExposure.mUiInWindowBefore, "disexposure");
                UIExposure.this.mUiInWindowBefore.clear();
            }
        });
    }

    public void resumeExposure() {
        LLog.i("Lynx.UIExposure", "resumeExposure");
        this.mIsStopExposure = false;
        addToObserverTree();
    }

    public boolean canSendGlobalEvent() {
        ICallBack iCallBack = this.mCallback;
        if (iCallBack == null) {
            LLog.e("Lynx.UIExposure", "canSendGlobalEvent check failed since mCallback is null.");
            return true;
        }
        return iCallBack.canSendGlobalEvent();
    }

    public static class ExposureCallback implements ICallBack {
        public final WeakReference<LynxContext> mWeakContext;

        @Override // com.lynx.tasm.behavior.ui.UIExposure.ICallBack
        public boolean canSendGlobalEvent() {
            LynxContext lynxContext = this.mWeakContext.get();
            if (lynxContext == null) {
                LLog.e("UIExposure", "canSendGlobalEvent check failed since can not get LynxContext.");
                return true;
            }
            LynxView lynxView = lynxContext.getLynxView();
            if (lynxView == null) {
                LLog.e("UIExposure", "canSendGlobalEvent check failed since can not get LynxView.");
                return true;
            }
            if (lynxView.enableJSRuntime() || lynxView.enableAirStrictMode()) {
                return true;
            }
            return false;
        }

        public ExposureCallback(WeakReference<LynxContext> weakReference) {
            this.mWeakContext = weakReference;
        }

        @Override // com.lynx.tasm.behavior.ui.UIExposure.ICallBack
        public LynxBaseUI findNode(int i) {
            LynxContext lynxContext = this.mWeakContext.get();
            if (lynxContext == null) {
                LLog.e("UIExposure", "findNode failed since can not get LynxContext.");
                return null;
            }
            if (lynxContext.getLynxUIOwner() == null) {
                LLog.e("UIExposure", "findNode failed since can not get LynxUIOwner.");
                return null;
            }
            return lynxContext.getLynxUIOwner().getNode(i);
        }

        @Override // com.lynx.tasm.behavior.ui.UIExposure.ICallBack
        public void sendGlobalEvent(String str, JavaOnlyArray javaOnlyArray) {
            LynxContext lynxContext = this.mWeakContext.get();
            if (lynxContext == null) {
                LLog.e("UIExposure", "sendGlobalEvent failed since can not get LynxContext.");
                return;
            }
            LynxView lynxView = lynxContext.getLynxView();
            if (lynxView == null) {
                LLog.e("UIExposure", "sendGlobalEvent failed since can not get LynxView.");
            } else {
                lynxView.sendGlobalEvent(str, javaOnlyArray);
            }
        }
    }

    public UIExposure() {
        super("Lynx.UIExposure");
        this.TAG = "Lynx.UIExposure";
        this.UIAPPEAREVENT = "uiappear";
        this.UIDISAPPEAREVENT = "uidisappear";
        this.mExposureDetailMap = new HashMap<>();
        this.mUiInWindowBefore = new HashSet<>();
        this.mUiInWindowNow = new HashSet<>();
        this.mRootBodyRef = new WeakReference<>(null);
        this.mCallBack = new CallBack();
    }

    @Override // com.lynx.tasm.behavior.LynxObserverManager
    public void observerHandlerInner() {
        if (this.mIsStopExposure) {
            LLog.e("Lynx.UIExposure", "Lynx exposureHandler failed since lynx.stopExposure() is called");
            didObserveInner();
            return;
        }
        if (!this.mRootViewPainted) {
            LLog.e("Lynx.UIExposure", "Lynx exposureHandler failed since rootView not draw");
            didObserveInner();
            return;
        }
        UIBody.UIBodyView rootView = getRootView();
        if (rootView == null) {
            LLog.e("Lynx.UIExposure", "Lynx exposureHandler failed since rootView is null");
            didObserveInner();
            return;
        }
        if (!rootView.isShown()) {
            if (this.mEnableDisexposureWhenLynxHidden) {
                sendEvent(new HashSet<>(this.mUiInWindowBefore), "disexposure");
                this.mUiInWindowBefore.clear();
            }
            didObserveInner();
            return;
        }
        if (!this.mEnableExposureWhenLayout && rootView.isLayoutRequested()) {
            postHandlerCallBackDelay(this.mCallBack);
            return;
        }
        this.mWindowRect = getWindowRect(this.mRootBodyRef.get().getLynxContext());
        for (UIExposureDetail uIExposureDetail : this.mExposureDetailMap.values()) {
            LynxBaseUI lynxBaseUI = uIExposureDetail.mUI.get();
            if (lynxBaseUI != null && inWindow(lynxBaseUI)) {
                this.mUiInWindowNow.add(uIExposureDetail);
            }
        }
        HashSet<UIExposureDetail> hashSet = new HashSet<>();
        hashSet.addAll(this.mUiInWindowBefore);
        hashSet.removeAll(this.mUiInWindowNow);
        HashSet<UIExposureDetail> hashSet2 = new HashSet<>();
        hashSet2.addAll(this.mUiInWindowNow);
        hashSet2.removeAll(this.mUiInWindowBefore);
        this.mUiInWindowBefore = this.mUiInWindowNow;
        this.mUiInWindowNow = new HashSet<>();
        sendEvent(hashSet, "disexposure");
        sendEvent(hashSet2, "exposure");
        didObserveInner();
    }

    public void setCallback(ICallBack iCallBack) {
        this.mCallback = iCallBack;
    }

    public void setRootUI(UIBody uIBody) {
        this.mRootBodyRef = new WeakReference<>(uIBody);
    }

    public static class CallBack implements Choreographer.FrameCallback {
        public final WeakReference<UIExposure> mExposure;

        public CallBack(UIExposure uIExposure) {
            this.mExposure = new WeakReference<>(uIExposure);
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            UIExposure uIExposure = this.mExposure.get();
            if (uIExposure != null) {
                uIExposure.observerHandlerInner();
            }
        }
    }

    private JavaOnlyMap createChildUIResult(UIExposureDetail uIExposureDetail) {
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.put("extra-data", uIExposureDetail.mExtraData);
        return javaOnlyMap;
    }

    public LynxBaseUI findNode(int i) {
        ICallBack iCallBack = this.mCallback;
        if (iCallBack == null) {
            LLog.e("Lynx.UIExposure", "findNode failed since mCallback is null.");
            return null;
        }
        return iCallBack.findNode(i);
    }

    public void stopExposure(HashMap<String, Object> map) {
        LLog.i("Lynx.UIExposure", "stopExposure");
        this.mIsStopExposure = true;
        destroy();
        if (map.containsKey("sendEvent") && ((Boolean) map.get("sendEvent")).booleanValue()) {
            sendEvent(this.mUiInWindowBefore, "disexposure");
            this.mUiInWindowBefore.clear();
        }
    }

    private JavaOnlyMap createResult(UIExposureDetail uIExposureDetail) {
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.put("exposure-id", uIExposureDetail.mExposureID);
        javaOnlyMap.put("exposureID", uIExposureDetail.mExposureID);
        javaOnlyMap.put("exposure-scene", uIExposureDetail.mExposureScene);
        javaOnlyMap.put("exposureScene", uIExposureDetail.mExposureScene);
        javaOnlyMap.put("sign", String.valueOf(uIExposureDetail.mSign));
        javaOnlyMap.put("dataSet", uIExposureDetail.mDataSet);
        javaOnlyMap.put("dataset", uIExposureDetail.mDataSet);
        javaOnlyMap.put("unique-id", uIExposureDetail.mUniqueID);
        javaOnlyMap.put("extra-data", uIExposureDetail.mExtraData);
        return javaOnlyMap;
    }

    private RectF getBorderOfWindowRect(LynxBaseUI lynxBaseUI) {
        float exposureScreenMarginLeft;
        float exposureScreenMarginTop;
        float exposureScreenMarginRight;
        float exposureScreenMarginBottom = 0.0f;
        if (lynxBaseUI.getEnableExposureUIMargin()) {
            if (this.mWindowRect == null) {
                this.mWindowRect = getWindowRect(lynxBaseUI.getLynxContext());
            }
            RectF rectF = new RectF(this.mWindowRect);
            if (rectF.width() + lynxBaseUI.getExposureScreenMarginLeft() + lynxBaseUI.getExposureScreenMarginRight() > 0.0f && rectF.height() + lynxBaseUI.getExposureScreenMarginTop() + lynxBaseUI.getExposureScreenMarginBottom() > 0.0f) {
                rectF.left -= lynxBaseUI.getExposureScreenMarginLeft();
                rectF.top -= lynxBaseUI.getExposureScreenMarginTop();
                rectF.right += lynxBaseUI.getExposureScreenMarginRight();
                rectF.bottom += lynxBaseUI.getExposureScreenMarginBottom();
                return rectF;
            }
            return new RectF();
        }
        float f = this.mWindowRect.left;
        if (lynxBaseUI.getExposureScreenMarginLeft() < 0.0f) {
            exposureScreenMarginLeft = lynxBaseUI.getExposureScreenMarginLeft();
        } else {
            exposureScreenMarginLeft = 0.0f;
        }
        float f2 = f - ((int) exposureScreenMarginLeft);
        float f3 = this.mWindowRect.top;
        if (lynxBaseUI.getExposureScreenMarginTop() < 0.0f) {
            exposureScreenMarginTop = lynxBaseUI.getExposureScreenMarginTop();
        } else {
            exposureScreenMarginTop = 0.0f;
        }
        float f4 = f3 - ((int) exposureScreenMarginTop);
        float f5 = this.mWindowRect.right;
        if (lynxBaseUI.getExposureScreenMarginRight() < 0.0f) {
            exposureScreenMarginRight = lynxBaseUI.getExposureScreenMarginRight();
        } else {
            exposureScreenMarginRight = 0.0f;
        }
        float f6 = f5 + ((int) exposureScreenMarginRight);
        float f7 = this.mWindowRect.bottom;
        if (lynxBaseUI.getExposureScreenMarginBottom() < 0.0f) {
            exposureScreenMarginBottom = lynxBaseUI.getExposureScreenMarginBottom();
        }
        return new RectF(f2, f4, f6, f7 + ((int) exposureScreenMarginBottom));
    }

    private RectF getUIRect(LynxBaseUI lynxBaseUI) {
        float exposureScreenMarginRight;
        float exposureScreenMarginLeft;
        float exposureScreenMarginBottom;
        RectF boundsOnScreenOfLynxBaseUI = getBoundsOnScreenOfLynxBaseUI(lynxBaseUI);
        float exposureScreenMarginTop = 0.0f;
        if (lynxBaseUI.getEnableExposureUIMargin()) {
            float fWidth = boundsOnScreenOfLynxBaseUI.width();
            float fHeight = boundsOnScreenOfLynxBaseUI.height();
            DisplayMetrics screenMetrics = lynxBaseUI.getLynxContext().getScreenMetrics();
            float pxWithDisplayMetrics = UnitUtils.toPxWithDisplayMetrics(lynxBaseUI.getExposureUIMarginLeft(), 0.0f, 0.0f, 0.0f, 0.0f, fWidth, 0.0f, screenMetrics);
            float pxWithDisplayMetrics2 = UnitUtils.toPxWithDisplayMetrics(lynxBaseUI.getExposureUIMarginRight(), 0.0f, 0.0f, 0.0f, 0.0f, fWidth, 0.0f, screenMetrics);
            float pxWithDisplayMetrics3 = UnitUtils.toPxWithDisplayMetrics(lynxBaseUI.getExposureUIMarginTop(), 0.0f, 0.0f, 0.0f, 0.0f, fHeight, 0.0f, screenMetrics);
            float pxWithDisplayMetrics4 = UnitUtils.toPxWithDisplayMetrics(lynxBaseUI.getExposureUIMarginBottom(), 0.0f, 0.0f, 0.0f, 0.0f, fHeight, 0.0f, screenMetrics);
            if (fWidth + pxWithDisplayMetrics + pxWithDisplayMetrics2 > 0.0f && fHeight + pxWithDisplayMetrics3 + pxWithDisplayMetrics4 > 0.0f) {
                boundsOnScreenOfLynxBaseUI.left -= pxWithDisplayMetrics;
                boundsOnScreenOfLynxBaseUI.top -= pxWithDisplayMetrics3;
                boundsOnScreenOfLynxBaseUI.right += pxWithDisplayMetrics2;
                boundsOnScreenOfLynxBaseUI.bottom += pxWithDisplayMetrics4;
                return boundsOnScreenOfLynxBaseUI;
            }
            return new RectF();
        }
        float f = boundsOnScreenOfLynxBaseUI.left;
        if (lynxBaseUI.getExposureScreenMarginRight() > 0.0f) {
            exposureScreenMarginRight = lynxBaseUI.getExposureScreenMarginRight();
        } else {
            exposureScreenMarginRight = 0.0f;
        }
        boundsOnScreenOfLynxBaseUI.left = f - exposureScreenMarginRight;
        float f2 = boundsOnScreenOfLynxBaseUI.right;
        if (lynxBaseUI.getExposureScreenMarginLeft() > 0.0f) {
            exposureScreenMarginLeft = lynxBaseUI.getExposureScreenMarginLeft();
        } else {
            exposureScreenMarginLeft = 0.0f;
        }
        boundsOnScreenOfLynxBaseUI.right = f2 + exposureScreenMarginLeft;
        float f3 = boundsOnScreenOfLynxBaseUI.top;
        if (lynxBaseUI.getExposureScreenMarginBottom() > 0.0f) {
            exposureScreenMarginBottom = lynxBaseUI.getExposureScreenMarginBottom();
        } else {
            exposureScreenMarginBottom = 0.0f;
        }
        boundsOnScreenOfLynxBaseUI.top = f3 - exposureScreenMarginBottom;
        float f4 = boundsOnScreenOfLynxBaseUI.bottom;
        if (lynxBaseUI.getExposureScreenMarginTop() > 0.0f) {
            exposureScreenMarginTop = lynxBaseUI.getExposureScreenMarginTop();
        }
        boundsOnScreenOfLynxBaseUI.bottom = f4 + exposureScreenMarginTop;
        return boundsOnScreenOfLynxBaseUI;
    }

    private boolean inWindow(LynxBaseUI lynxBaseUI) {
        boolean z;
        boolean zCheckIntersect;
        if (lynxBaseUI.getHeight() == 0 || lynxBaseUI.getWidth() == 0) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        LynxBaseUI lynxBaseUI2 = lynxBaseUI;
        while (lynxBaseUI2 != this.mRootBodyRef.get()) {
            if ((lynxBaseUI2 instanceof LynxUI) && !lynxBaseUI2.isVisible()) {
                return false;
            }
            if (lynxBaseUI2.isScrollContainer()) {
                arrayList.add(lynxBaseUI2);
            }
            if (lynxBaseUI2.isOverlay()) {
                z = true;
                break;
            }
            lynxBaseUI2 = (LynxBaseUI) lynxBaseUI2.getParent();
            if (lynxBaseUI2 == null) {
                break;
            }
        }
        z = false;
        RectF uIRect = getUIRect(lynxBaseUI);
        float px = UnitUtils.toPx(lynxBaseUI.getExposureArea());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!checkIntersect(uIRect, getBoundsOnScreenOfLynxBaseUI((LynxBaseUI) it.next()), px)) {
                return false;
            }
        }
        RectF boundsOnScreenOfLynxBaseUI = getBoundsOnScreenOfLynxBaseUI(this.mRootBodyRef.get());
        if (this.mWindowRect == null) {
            this.mWindowRect = getWindowRect(lynxBaseUI.getLynxContext());
        }
        if (!z) {
            zCheckIntersect = checkIntersect(uIRect, boundsOnScreenOfLynxBaseUI, px);
        } else {
            zCheckIntersect = true;
        }
        if (this.mWindowRect != null) {
            RectF borderOfWindowRect = getBorderOfWindowRect(lynxBaseUI);
            if (!zCheckIntersect || !checkIntersect(uIRect, borderOfWindowRect, px)) {
                return false;
            }
            return true;
        }
        return zCheckIntersect;
    }

    public void sendGlobalEvent(String str, JavaOnlyArray javaOnlyArray) {
        ICallBack iCallBack = this.mCallback;
        if (iCallBack == null) {
            LLog.e("Lynx.UIExposure", "sendEvent failed since mCallback is null.");
        } else {
            iCallBack.sendGlobalEvent(str, javaOnlyArray);
        }
    }

    private float getIntersectionAreaRatio(RectF rectF, RectF rectF2) {
        RectF rectF3 = new RectF();
        if (rectF3.setIntersect(rectF, rectF2)) {
            return (rectF3.height() * rectF3.width()) / (rectF.height() * rectF.width());
        }
        return 0.0f;
    }

    private void addDetailToCustomParamMap(HashMap<LynxBaseUI, HashMap<String, ArrayList<UIExposureDetail>>> map, UIExposureDetail uIExposureDetail) {
        LynxBaseUI lynxBaseUI = uIExposureDetail.mUI.get();
        if (lynxBaseUI == null) {
            return;
        }
        LynxBaseUI exposeReceiveTarget = lynxBaseUI.getExposeReceiveTarget();
        String string = uIExposureDetail.mUseOptions.getString("bindEventName");
        if (exposeReceiveTarget != null && exposeReceiveTarget.getEvents() != null && string != null && exposeReceiveTarget.getEvents().containsKey(string)) {
            if (map.containsKey(exposeReceiveTarget)) {
                HashMap<String, ArrayList<UIExposureDetail>> map2 = map.get(exposeReceiveTarget);
                if (map2.containsKey(string)) {
                    map2.get(string).add(uIExposureDetail);
                    return;
                } else {
                    map2.put(string, new ArrayList<>());
                    map2.get(string).add(uIExposureDetail);
                    return;
                }
            }
            HashMap<String, ArrayList<UIExposureDetail>> map3 = new HashMap<>();
            ArrayList<UIExposureDetail> arrayList = new ArrayList<>();
            arrayList.add(uIExposureDetail);
            map3.put(string, arrayList);
            map.put(exposeReceiveTarget, map3);
        }
    }

    public void removeUIFromExposedMap(LynxBaseUI lynxBaseUI, String str) {
        final String strRelease;
        if (str != null || lynxBaseUI.getExposureID() != null) {
            if (str != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("_");
                sb.append(lynxBaseUI.getExposureScene());
                sb.append("_");
                sb.append(lynxBaseUI.getExposureID());
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(lynxBaseUI.getExposureScene());
                sb2.append("_");
                sb2.append(lynxBaseUI.getExposureID());
                sb2.append("_");
                sb2.append(lynxBaseUI.getSign());
                strRelease = StringBuilderCache.release(sb2);
            }
            UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: com.lynx.tasm.behavior.ui.UIExposure.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (UIExposure.this.mExposureDetailMap.get(strRelease) == null) {
                        return;
                    }
                    if (UIExposure.this.mExposureDetailMap.get(strRelease).mUI.get() != null) {
                        UIExposure.this.mExposureDetailMap.remove(strRelease);
                    }
                    if (UIExposure.this.mExposureDetailMap.isEmpty()) {
                        UIExposure.this.clear();
                    }
                }
            });
        }
    }

    private void sendCustomParamMapEvent(HashMap<LynxBaseUI, HashMap<String, ArrayList<UIExposureDetail>>> map, String str) {
        boolean z;
        if (map.isEmpty()) {
            return;
        }
        for (Map.Entry<LynxBaseUI, HashMap<String, ArrayList<UIExposureDetail>>> entry : map.entrySet()) {
            LynxBaseUI key = entry.getKey();
            for (Map.Entry<String, ArrayList<UIExposureDetail>> entry2 : entry.getValue().entrySet()) {
                String key2 = entry2.getKey();
                JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
                Iterator<UIExposureDetail> it = entry2.getValue().iterator();
                while (it.hasNext()) {
                    javaOnlyArray.pushMap(createChildUIResult(it.next()));
                }
                JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
                if (str == "exposure") {
                    z = true;
                } else {
                    z = false;
                }
                javaOnlyMap.put("isExposure", Boolean.valueOf(z));
                javaOnlyMap.put("childrenInfo", javaOnlyArray);
                key.getLynxContext().getEventEmitter().sendCustomEvent(new LynxDetailEvent(key.getSign(), key2, javaOnlyMap));
            }
        }
    }

    public void sendEvent(HashSet<UIExposureDetail> hashSet, String str) {
        String str2;
        if (getRootView() != null && !hashSet.isEmpty()) {
            if (canSendGlobalEvent()) {
                JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
                HashMap<LynxBaseUI, HashMap<String, ArrayList<UIExposureDetail>>> map = new HashMap<>();
                Iterator<UIExposureDetail> it = hashSet.iterator();
                while (it.hasNext()) {
                    UIExposureDetail next = it.next();
                    JavaOnlyMap javaOnlyMap = next.mUseOptions;
                    if (javaOnlyMap != null && javaOnlyMap.containsKey("sendCustom") && next.mUseOptions.getBoolean("sendCustom")) {
                        if (next.mUseOptions.containsKey("specifyTarget") && next.mUseOptions.getBoolean("specifyTarget")) {
                            addDetailToCustomParamMap(map, next);
                        } else {
                            LynxBaseUI lynxBaseUI = next.mUI.get();
                            if (str == "exposure") {
                                str2 = "uiappear";
                            } else {
                                str2 = "uidisappear";
                            }
                            if (lynxBaseUI != null && lynxBaseUI.getEvents() != null && lynxBaseUI.getEvents().containsKey(str2)) {
                                lynxBaseUI.getLynxContext().getEventEmitter().sendCustomEvent(new LynxDetailEvent(lynxBaseUI.getSign(), str2, next.toMap()));
                            }
                        }
                    } else {
                        javaOnlyArray.pushMap(createResult(next));
                    }
                }
                sendCustomParamMapEvent(map, str);
                if (javaOnlyArray.size() > 0) {
                    JavaOnlyArray javaOnlyArray2 = new JavaOnlyArray();
                    javaOnlyArray2.add(javaOnlyArray);
                    sendGlobalEvent(str, javaOnlyArray2);
                    return;
                }
                return;
            }
            Iterator<UIExposureDetail> it2 = hashSet.iterator();
            while (it2.hasNext()) {
                UIExposureDetail next2 = it2.next();
                LynxBaseUI lynxBaseUIFindNode = findNode(next2.getSign());
                if (lynxBaseUIFindNode != null && lynxBaseUIFindNode.getEvents() != null && lynxBaseUIFindNode.getEvents().containsKey(str)) {
                    lynxBaseUIFindNode.getLynxContext().getEventEmitter().sendCustomEvent(new LynxDetailEvent(lynxBaseUIFindNode.getSign(), str, next2.toMap()));
                }
            }
        }
    }

    private boolean checkIntersect(RectF rectF, RectF rectF2, float f) {
        if (f != 0.0f) {
            if (getIntersectionAreaRatio(rectF, rectF2) >= f) {
                return true;
            }
            return false;
        }
        return RectF.intersects(rectF, rectF2);
    }

    public boolean addUIToExposedMap(LynxBaseUI lynxBaseUI, String str, JavaOnlyMap javaOnlyMap, JavaOnlyMap javaOnlyMap2) {
        String strRelease;
        if (str == null && lynxBaseUI.getExposureID() == null) {
            return false;
        }
        if (str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("_");
            sb.append(lynxBaseUI.getExposureScene());
            sb.append("_");
            sb.append(lynxBaseUI.getExposureID());
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(lynxBaseUI.getExposureScene());
            sb2.append("_");
            sb2.append(lynxBaseUI.getExposureID());
            sb2.append("_");
            sb2.append(lynxBaseUI.getSign());
            strRelease = StringBuilderCache.release(sb2);
        }
        if (!this.mIsStopExposure && this.mExposureDetailMap.isEmpty()) {
            addToObserverTree();
        }
        this.mExposureDetailMap.put(strRelease, new UIExposureDetail(lynxBaseUI, str, javaOnlyMap, javaOnlyMap2));
        return true;
    }
}
