package com.lynx.tasm.behavior;

import android.graphics.Rect;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.mapbuffer.ReadableMapBuffer;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxEnvKey;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.NativeFacade;
import com.lynx.tasm.animation.keyframe.KeyframeManager;
import com.lynx.tasm.animation.layout.LayoutAnimationManager;
import com.lynx.tasm.animation.transition.TransitionAnimationManager;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.LynxUIOwner;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.UIBody;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.behavior.ui.UIShadowProxy;
import com.lynx.tasm.behavior.ui.accessibility.LynxAccessibilityWrapper;
import com.lynx.tasm.behavior.ui.list.UIList;
import com.lynx.tasm.behavior.ui.list.container.UIListContainer;
import com.lynx.tasm.behavior.ui.swiper.XSwiperUI;
import com.lynx.tasm.behavior.ui.view.UIComponent;
import com.lynx.tasm.behavior.utils.LynxUIMethodsExecutor;
import com.lynx.tasm.core.LynxThreadPool;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.eventreport.LynxEventReporter;
import com.lynx.tasm.gesture.arena.GestureArenaManager;
import com.lynx.tasm.gesture.detector.GestureDetector;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.aweme.lancet.view.LynxViewLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

/* loaded from: classes46.dex */
public class LynxUIOwner {
    public static final Comparator<LynxBaseUI> translationZComparator = new Comparator<LynxBaseUI>() { // from class: com.lynx.tasm.behavior.LynxUIOwner.7
        @Override // java.util.Comparator
        public int compare(LynxBaseUI lynxBaseUI, LynxBaseUI lynxBaseUI2) {
            if (lynxBaseUI.getTranslationZ() > lynxBaseUI2.getTranslationZ()) {
                return 1;
            }
            if (lynxBaseUI.getTranslationZ() == lynxBaseUI2.getTranslationZ()) {
                return 0;
            }
            return -1;
        }
    };
    public UIBody.UIBodyView.attachLynxPageUICallback mAttachLynxPageUICallback;
    public final BehaviorRegistry mBehaviorRegistry;
    public final HashSet<LynxBaseUI> mCachedBoundingClientRectUI;
    public final HashMap<String, Integer> mComponentIdToUiIdHolder;
    public final Set<String> mComponentSet;
    public LynxContext mContext;
    public final ConcurrentLinkedQueue<FutureTask<Runnable>> mCreateNodeAsyncTasks = new ConcurrentLinkedQueue<>();
    public HashMap<String, Boolean> mCreateNodeConfigHasReportedMark;
    public boolean mEnableReportCreateAsync;
    public final List<ForegroundListener> mForegroundListeners;
    public GestureArenaManager mGestureArenaManager;
    public boolean mHasTouchPseudo;
    public boolean mIsContextFree;
    public boolean mIsFirstLayout;
    public boolean mIsRootLayoutAnimationRunning;
    public WeakReference<NativeFacade> mNativeFacade;
    public int mRootSign;
    public Boolean mSettingsEnableNewImage;
    public final HashMap<Integer, LynxBaseUI> mTextChildUIHolder;
    public final HashSet<LynxBaseUI> mTranslateZParentHolder;
    public UIBody mUIBody;
    public final HashMap<Integer, LynxBaseUI> mUIHolder;

    private int getSignFromOperationId(long j) {
        return (int) (j >>> 32);
    }

    public LynxBaseUI createUI(String str, boolean z) {
        return com_lynx_tasm_behavior_LynxUIOwner_com_ss_android_ugc_aweme_lancet_view_LynxViewLancet_createUI(this, str, z);
    }

    public void pauseRootLayoutAnimation() {
        this.mIsRootLayoutAnimationRunning = false;
    }

    public void resumeRootLayoutAnimation() {
        this.mIsRootLayoutAnimationRunning = true;
    }

    public void setFirstLayout() {
        this.mIsFirstLayout = false;
    }

    public LynxContext getContext() {
        return this.mContext;
    }

    public GestureArenaManager getGestureArenaManager() {
        return this.mGestureArenaManager;
    }

    public boolean getHasTouchPseudo() {
        return this.mHasTouchPseudo;
    }

    public int getRootSign() {
        return this.mRootSign;
    }

    public UIBody getRootUI() {
        return this.mUIBody;
    }

    public boolean isContextFree() {
        return this.mIsContextFree;
    }

    public Set<String> getComponentSet() {
        return new HashSet();
    }

    public boolean getEnableCreateViewAsync() {
        return this.mContext.getEnableCreateViewAsync();
    }

    public int getRootHeight() {
        return this.mUIBody.getHeight();
    }

    public int getRootWidth() {
        return this.mUIBody.getWidth();
    }

    public void performMeasure() {
        this.mUIBody.measureChildren();
    }

    public void onEnterBackground() {
        List<ForegroundListener> list = this.mForegroundListeners;
        if (list == null) {
            return;
        }
        Iterator<ForegroundListener> it = list.iterator();
        while (it.hasNext()) {
            it.next().onLynxViewEnterBackground();
        }
    }

    public void onEnterForeground() {
        List<ForegroundListener> list = this.mForegroundListeners;
        if (list == null) {
            return;
        }
        Iterator<ForegroundListener> it = list.iterator();
        while (it.hasNext()) {
            it.next().onLynxViewEnterForeground();
        }
    }

    private void didPerformLayout() {
        if (this.mCachedBoundingClientRectUI.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet(this.mCachedBoundingClientRectUI);
        this.mCachedBoundingClientRectUI.clear();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((LynxBaseUI) it.next()).uiOwnerDidPerformLayout();
        }
        didPerformLayout();
    }

    private void handleTranslateZUI() {
        if (!this.mContext.getEnableFlattenTranslateZ()) {
            return;
        }
        Iterator<LynxBaseUI> it = this.mTranslateZParentHolder.iterator();
        while (it.hasNext()) {
            LynxBaseUI next = it.next();
            if (next.flattenChildrenCount() > 0 && next.getNeedSortChildren()) {
                sortTranslateZChildren(next);
                next.setNeedSortChildren(false);
            }
        }
    }

    public void destroy() {
        LynxBaseUI value;
        for (Map.Entry<Integer, LynxBaseUI> entry : this.mUIHolder.entrySet()) {
            if ((entry.getValue() instanceof LynxBaseUI) && (value = entry.getValue()) != null) {
                value.destroy();
            }
        }
        LynxContext lynxContext = this.mContext;
        if (lynxContext != null) {
            lynxContext.destory();
        }
        GestureArenaManager gestureArenaManager = this.mGestureArenaManager;
        if (gestureArenaManager != null) {
            gestureArenaManager.onDestroy();
        }
    }

    public void performLayout() {
        this.mUIBody.layoutChildren();
        if (this.mUIBody.getLynxContext().getEventEmitter() != null) {
            this.mUIBody.getLynxContext().getEventEmitter().sendLayoutEvent();
        }
        didPerformLayout();
    }

    public void reset() {
        NativeFacade nativeFacade;
        this.mIsFirstLayout = true;
        this.mRootSign = -1;
        HashMap<Integer, LynxBaseUI> map = this.mUIHolder;
        if (map != null) {
            Iterator<LynxBaseUI> it = map.values().iterator();
            while (it.hasNext()) {
                it.next().destroy();
            }
            this.mUIHolder.clear();
            this.mTranslateZParentHolder.clear();
        }
        UIBody uIBody = this.mUIBody;
        if (uIBody != null) {
            uIBody.removeAll();
        }
        HashMap<String, Integer> map2 = this.mComponentIdToUiIdHolder;
        if (map2 != null) {
            map2.clear();
        }
        WeakReference<NativeFacade> weakReference = this.mNativeFacade;
        if (weakReference != null && (nativeFacade = weakReference.get()) != null) {
            nativeFacade.clearAllNativeTimingInfo();
        }
    }

    public void setAttachLynxPageUICallback(UIBody.UIBodyView.attachLynxPageUICallback attachlynxpageuicallback) {
        this.mAttachLynxPageUICallback = attachlynxpageuicallback;
    }

    public void setContextFree(boolean z) {
        this.mIsContextFree = z;
    }

    public void setHasTouchPseudo(boolean z) {
        this.mHasTouchPseudo = z;
    }

    public void attachNativeFacade(NativeFacade nativeFacade) {
        this.mNativeFacade = new WeakReference<>(nativeFacade);
    }

    public void registerBoundingClientRectUI(LynxBaseUI lynxBaseUI) {
        this.mCachedBoundingClientRectUI.add(lynxBaseUI);
    }

    public void registerForegroundListener(ForegroundListener foregroundListener) {
        List<ForegroundListener> list = this.mForegroundListeners;
        if (list != null) {
            list.add(foregroundListener);
        }
    }

    public void unregisterForegroundListener(ForegroundListener foregroundListener) {
        List<ForegroundListener> list = this.mForegroundListeners;
        if (list != null) {
            list.remove(foregroundListener);
        }
    }

    public static /* synthetic */ Map lambda$componentStatistic$1(String str) {
        HashMap map = new HashMap();
        map.put("component_name", str);
        return map;
    }

    public LynxBaseUI findLynxUIByIndex(int i) {
        return this.mUIHolder.get(Integer.valueOf(i));
    }

    private void checkTranslateZ(LynxBaseUI lynxBaseUI) {
        if (lynxBaseUI.getParentBaseUI() != null) {
            checkTranslateZ(lynxBaseUI.getSign(), lynxBaseUI.getParentBaseUI().getSign());
        }
    }

    private void handleShadowOrOutlineStyle(LynxBaseUI lynxBaseUI) {
        if (!(lynxBaseUI instanceof UIShadowProxy) && lynxBaseUI.getParent() != null && !(lynxBaseUI.getParent() instanceof UIShadowProxy)) {
            addShadowProxy(lynxBaseUI);
        }
    }

    private void resetUIDrawingLayoutInfo(LynxBaseUI lynxBaseUI) {
        lynxBaseUI.setBound(null);
        lynxBaseUI.setLeft(lynxBaseUI.getOriginLeft());
        lynxBaseUI.setTop(lynxBaseUI.getOriginTop());
    }

    public boolean behaviorSupportCreateAsync(String str) {
        Behavior behavior;
        if (str.equals("page") || (behavior = this.mBehaviorRegistry.get(str)) == null) {
            return false;
        }
        return behavior.supportCreateAsync();
    }

    public LynxBaseUI getNode(int i) {
        HashMap<Integer, LynxBaseUI> map = this.mUIHolder;
        if (map != null) {
            return map.get(Integer.valueOf(i));
        }
        return null;
    }

    public int getTagInfo(String str) {
        ShadowNode shadowNodeCreateShadowNode;
        try {
            Behavior behavior = this.mBehaviorRegistry.get(str);
            if (behavior != null && (shadowNodeCreateShadowNode = behavior.createShadowNode()) != null) {
                if (shadowNodeCreateShadowNode.isVirtual()) {
                    return 6;
                }
                return 4;
            }
            return 1;
        } catch (RuntimeException unused) {
            return 0;
        }
    }

    public void initGestureArenaManager(LynxContext lynxContext) {
        if (this.mGestureArenaManager == null) {
            this.mGestureArenaManager = new GestureArenaManager();
        }
        this.mGestureArenaManager.init(true, lynxContext);
    }

    public void onNodeReady(int i) {
        LynxBaseUI child = this.mUIHolder.get(Integer.valueOf(i));
        if (child != null) {
            if (child instanceof UIShadowProxy) {
                child = ((UIShadowProxy) child).getChild();
            }
            child.onNodeReady();
        }
    }

    public void onNodeReload(int i) {
        LynxBaseUI child = this.mUIHolder.get(Integer.valueOf(i));
        if (child != null) {
            if (child instanceof UIShadowProxy) {
                child = ((UIShadowProxy) child).getChild();
            }
            child.onNodeReload();
        }
    }

    public void onNodeRemoved(int i) {
        LynxBaseUI lynxBaseUI = this.mUIHolder.get(Integer.valueOf(i));
        if (lynxBaseUI != null) {
            onNodeRemovedRecursively(lynxBaseUI);
        }
    }

    public void reportStatistic(String str) {
        if (Build.VERSION.SDK_INT >= 24 && LynxEnv.inst().enableComponentStatisticReport()) {
            componentStatistic(str);
        }
    }

    public void traceBeginWithInstanceId(String str) {
        if (this.mContext != null) {
            HashMap map = new HashMap();
            map.put("instance_id", String.valueOf(this.mContext.getInstanceId()));
            TraceEvent.beginSection(str, map);
            return;
        }
        TraceEvent.beginSection(str);
    }

    public void validate(int i) {
        LynxBaseUI node = getNode(i);
        if (node == null) {
            LLog.e("LynxUIOwner", "try to validate a not-existing node");
        } else {
            node.renderIfNeeded();
        }
    }

    private void destroyChildrenRecursively(LynxBaseUI lynxBaseUI) {
        for (int i = 0; i < lynxBaseUI.getChildren().size(); i++) {
            LynxBaseUI childAt = lynxBaseUI.getChildAt(i);
            childAt.destroy();
            this.mUIHolder.remove(Integer.valueOf(childAt.getSign()));
            this.mTranslateZParentHolder.remove(childAt);
            this.mContext.removeUIFromExposedMap(childAt);
            destroyChildrenRecursively(childAt);
        }
    }

    private boolean hasShadowOrOutline(StylesDiffMap stylesDiffMap) {
        if (!stylesDiffMap.hasKey("box-shadow") && !stylesDiffMap.hasKey("outline-color") && !stylesDiffMap.hasKey("outline-style") && !stylesDiffMap.hasKey("outline-width")) {
            return false;
        }
        return true;
    }

    private void insertChildIntoDrawListRecursive(LynxBaseUI lynxBaseUI) {
        int i = 0;
        for (LynxBaseUI lynxBaseUI2 : lynxBaseUI.getChildren()) {
            int i2 = i + 1;
            insertIntoDrawList(lynxBaseUI, lynxBaseUI2, i);
            if (lynxBaseUI2.isFlatten()) {
                insertChildIntoDrawListRecursive(lynxBaseUI2);
            }
            i = i2;
        }
    }

    private void onNodeRemovedRecursively(LynxBaseUI lynxBaseUI) {
        LynxBaseUI child;
        boolean z = lynxBaseUI instanceof UIShadowProxy;
        if (z) {
            child = ((UIShadowProxy) lynxBaseUI).getChild();
        } else {
            child = lynxBaseUI;
        }
        child.onNodeRemoved();
        if (!z) {
            Iterator<LynxBaseUI> it = lynxBaseUI.getChildren().iterator();
            while (it.hasNext()) {
                onNodeRemovedRecursively(it.next());
            }
        }
    }

    private void sortTranslateZChildren(LynxBaseUI lynxBaseUI) {
        Iterator<LynxBaseUI> it = lynxBaseUI.getChildren().iterator();
        while (it.hasNext()) {
            removeFromDrawList(it.next());
        }
        try {
            Collections.sort(lynxBaseUI.getChildren(), translationZComparator);
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Something went wrong during sort children by translation Z ");
            sb.append(e.getStackTrace());
            LLog.i("LynxUIOwner", StringBuilderCache.release(sb));
        }
        insertChildIntoDrawListRecursive(lynxBaseUI);
    }

    public void attachUIBodyView(UIBody.UIBodyView uIBodyView) {
        if (this.mUIBody.getBodyView() == null) {
            this.mUIBody.attachUIBodyView(uIBodyView);
        }
        if (isContextFree()) {
            while (!this.mCreateNodeAsyncTasks.isEmpty()) {
                final FutureTask<Runnable> futureTaskPoll = this.mCreateNodeAsyncTasks.poll();
                if (futureTaskPoll != null) {
                    LynxThreadPool.postUIOperationTask(new Runnable() { // from class: com.lynx.tasm.behavior.LynxUIOwner.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            futureTaskPoll.run();
                        }
                    });
                }
            }
        }
    }

    public void componentStatistic(final String str) {
        int instanceId;
        LynxContext lynxContext = this.mContext;
        if (lynxContext != null && lynxContext.enableEventReporter() && !this.mComponentSet.contains(str)) {
            this.mComponentSet.add(str);
            LynxContext lynxContext2 = this.mContext;
            if (lynxContext2 == null) {
                instanceId = -1;
            } else {
                instanceId = lynxContext2.getInstanceId();
            }
            LynxEventReporter.onEvent("lynxsdk_component_statistic", instanceId, new LynxEventReporter.PropsBuilder() { // from class: X.1Egx
                @Override // com.lynx.tasm.eventreport.LynxEventReporter.PropsBuilder
                public final Map build() {
                    return LynxUIOwner.lambda$componentStatistic$1(str);
                }
            });
        }
    }

    public LynxBaseUI findLynxUIByA11yId(String str) {
        if (str.isEmpty()) {
            return null;
        }
        Iterator<Integer> it = this.mUIHolder.keySet().iterator();
        while (it.hasNext()) {
            LynxBaseUI lynxBaseUI = this.mUIHolder.get(it.next());
            if (lynxBaseUI != null && str.equals(lynxBaseUI.getAccessibilityId())) {
                return lynxBaseUI;
            }
        }
        return null;
    }

    public LynxBaseUI findLynxUIByComponentId(String str) throws NumberFormatException {
        int iIntValue;
        if (!str.isEmpty() && !GeckoXAdapter.INVALID_BUCKET_ID.equals(str)) {
            if (this.mComponentIdToUiIdHolder.containsKey(str)) {
                iIntValue = this.mComponentIdToUiIdHolder.get(str).intValue();
            } else {
                try {
                    iIntValue = Integer.parseInt(str);
                } catch (NumberFormatException unused) {
                }
            }
            if (iIntValue != -1) {
                return getNode(iIntValue);
            }
            return getRootUI();
        }
        return getRootUI();
    }

    public LynxBaseUI findLynxUIByIdSelector(String str) {
        for (LynxBaseUI lynxBaseUI : this.mUIHolder.values()) {
            if (lynxBaseUI != null && str.equals(lynxBaseUI.getIdSelector())) {
                return lynxBaseUI;
            }
        }
        return null;
    }

    public LynxBaseUI findLynxUIByName(String str) {
        for (LynxBaseUI lynxBaseUI : this.mUIHolder.values()) {
            if (lynxBaseUI != null && str.equals(lynxBaseUI.getName())) {
                return lynxBaseUI;
            }
        }
        return null;
    }

    public LynxBaseUI findLynxUIBySign(int i) {
        if (this.mUIHolder.get(Integer.valueOf(i)) instanceof UIShadowProxy) {
            return ((UIShadowProxy) this.mUIHolder.get(Integer.valueOf(i))).getChild();
        }
        return this.mUIHolder.get(Integer.valueOf(i));
    }

    private void addShadowProxy(LynxBaseUI lynxBaseUI) {
        LynxBaseUI parentBaseUI = lynxBaseUI.getParentBaseUI();
        if (parentBaseUI == null) {
            LLog.e("LynxUIOwner", "addShadowProxy failed, parent is null.");
            return;
        }
        int index = parentBaseUI.getIndex(lynxBaseUI);
        remove(parentBaseUI.getSign(), lynxBaseUI.getSign());
        this.mContext.removeUIFromExposedMap(lynxBaseUI);
        UIShadowProxy uIShadowProxy = new UIShadowProxy(this.mContext, lynxBaseUI);
        this.mUIHolder.put(Integer.valueOf(lynxBaseUI.getSign()), uIShadowProxy);
        insert(parentBaseUI.getSign(), uIShadowProxy.getSign(), index);
    }

    public void onTasmFinish(long j) {
        List<PatchFinishListener> patchFinishListeners = this.mContext.getPatchFinishListeners();
        if (patchFinishListeners != null) {
            Iterator<PatchFinishListener> it = patchFinishListeners.iterator();
            while (it.hasNext()) {
                it.next().onPatchFinish();
            }
        }
        if (this.mUIBody.getBodyView() != null && this.mUIBody.getBodyView().HasPendingRequestLayout()) {
            LLog.i("LynxUIOwner", "onTasmFinish do force RequestLayout after UpdateData in PreLoad Mode!");
            this.mUIBody.getBodyView().requestLayout();
        }
    }

    private void removeFromDrawList(LynxBaseUI lynxBaseUI) {
        UIGroup uIGroup = (UIGroup) lynxBaseUI.getDrawParent();
        LynxBaseUI parentBaseUI = lynxBaseUI.getParentBaseUI();
        if (uIGroup != null && parentBaseUI != null) {
            if (!lynxBaseUI.isFlatten()) {
                LynxBaseUI previousDrawUI = lynxBaseUI.getPreviousDrawUI();
                LynxBaseUI nextDrawUI = lynxBaseUI.getNextDrawUI();
                if (previousDrawUI != null) {
                    previousDrawUI.setNextDrawUI(nextDrawUI);
                    if (nextDrawUI != null) {
                        nextDrawUI.setPreviousDrawUI(previousDrawUI);
                    }
                } else {
                    uIGroup.setDrawHead(nextDrawUI);
                    if (nextDrawUI != null) {
                        nextDrawUI.setPreviousDrawUI(null);
                    }
                }
                if (parentBaseUI.isFlatten()) {
                    uIGroup.removeView(lynxBaseUI);
                }
                lynxBaseUI.setNextDrawUI(null);
                lynxBaseUI.setPreviousDrawUI(null);
                lynxBaseUI.setDrawParent(null);
                return;
            }
            LynxBaseUI childAt = lynxBaseUI;
            while (childAt.isFlatten() && !childAt.getChildren().isEmpty()) {
                childAt = childAt.getChildAt(childAt.getChildren().size() - 1);
            }
            LynxBaseUI previousDrawUI2 = lynxBaseUI.getPreviousDrawUI();
            if (previousDrawUI2 != null) {
                previousDrawUI2.setNextDrawUI(childAt.getNextDrawUI());
                if (childAt.getNextDrawUI() != null) {
                    childAt.getNextDrawUI().setPreviousDrawUI(previousDrawUI2);
                }
            } else {
                uIGroup.setDrawHead(childAt.getNextDrawUI());
                if (childAt.getNextDrawUI() != null) {
                    childAt.getNextDrawUI().setPreviousDrawUI(null);
                }
            }
            lynxBaseUI.setPreviousDrawUI(null);
            for (LynxBaseUI nextDrawUI2 = lynxBaseUI.getNextDrawUI(); nextDrawUI2 != childAt.getNextDrawUI(); nextDrawUI2 = nextDrawUI2.getNextDrawUI()) {
                nextDrawUI2.getPreviousDrawUI().setNextDrawUI(null);
                nextDrawUI2.setPreviousDrawUI(null);
                uIGroup.removeView(nextDrawUI2);
                nextDrawUI2.setDrawParent(null);
            }
            childAt.setNextDrawUI(null);
            lynxBaseUI.setDrawParent(null);
            parentBaseUI.invalidate();
        }
    }

    public void remove(int i, int i2) {
        newRemove(i, i2);
    }

    public void updateFlatten(int i, boolean z) {
        newUpdateFlatten(i, z);
    }

    private LynxBaseUI consumeInitialProps(LynxBaseUI lynxBaseUI, StylesDiffMap stylesDiffMap) {
        return afterConsumeInitialProps(lynxBaseUI, consumeInitialPropsInterval(lynxBaseUI, stylesDiffMap), stylesDiffMap);
    }

    private void insertA11yMutationEvent(int i, LynxBaseUI lynxBaseUI) {
        LynxAccessibilityWrapper lynxAccessibilityWrapper = this.mUIBody.getLynxAccessibilityWrapper();
        if (lynxAccessibilityWrapper != null) {
            lynxAccessibilityWrapper.insertA11yMutationEvent(i, lynxBaseUI);
        }
    }

    private UIShadowProxy consumeInitialPropsInterval(LynxBaseUI lynxBaseUI, StylesDiffMap stylesDiffMap) {
        UIShadowProxy uIShadowProxy = null;
        if (stylesDiffMap != null) {
            if (hasShadowOrOutline(stylesDiffMap)) {
                uIShadowProxy = new UIShadowProxy(this.mContext, lynxBaseUI);
            }
            lynxBaseUI.updatePropertiesInterval(stylesDiffMap);
        }
        return uIShadowProxy;
    }

    private LynxBaseUI createSwiperIfNeeded(String str, LynxBaseUI lynxBaseUI) {
        if (!"swiper".equals(str) && !"x-swiper".equals(str)) {
            return lynxBaseUI;
        }
        return new XSwiperUI(this.mContext);
    }

    public void listCellAppear(int i, String str) {
        LynxBaseUI lynxBaseUI = this.mUIHolder.get(Integer.valueOf(i));
        if (lynxBaseUI != null && (lynxBaseUI.getParentBaseUI() instanceof UIListContainer)) {
            lynxBaseUI.onListCellAppear(str, lynxBaseUI.getParentBaseUI());
        }
    }

    private void checkShadowOrOutline(StylesDiffMap stylesDiffMap, LynxBaseUI lynxBaseUI) {
        if (!hasShadowOrOutline(stylesDiffMap)) {
            return;
        }
        if ((stylesDiffMap.getArray("box-shadow") != null || stylesDiffMap.getInt("outline-style", -1) != -1) && !(lynxBaseUI instanceof UIShadowProxy) && lynxBaseUI.getParent() != null && !(lynxBaseUI.getParent() instanceof UIShadowProxy)) {
            addShadowProxy(lynxBaseUI);
        }
    }

    private LynxBaseUI findLynxUIByIdWithGroup(String str, UIGroup uIGroup) {
        LynxBaseUI lynxBaseUIFindLynxUIByIdWithGroup;
        for (int i = 0; i < uIGroup.getChildCount(); i++) {
            LynxBaseUI childAt = uIGroup.getChildAt(i);
            if (childAt.getIdSelector() != null && childAt.getIdSelector().equals(str)) {
                return childAt;
            }
            if (!childAt.getTagName().equals("component") && (childAt instanceof UIGroup) && (lynxBaseUIFindLynxUIByIdWithGroup = findLynxUIByIdWithGroup(str, (UIGroup) childAt)) != null) {
                return lynxBaseUIFindLynxUIByIdWithGroup;
            }
        }
        return null;
    }

    public LynxBaseUI findLynxUIByIdSelectorSearchUp(String str, LynxBaseUI lynxBaseUI) {
        if (lynxBaseUI == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("findLynxUIByIdSelectorSearchUp failed, the ui is null for ");
            sb.append(str);
            sb.append(".");
            LLog.e("LynxUIOwner", StringBuilderCache.release(sb));
            return null;
        }
        if (lynxBaseUI.getIdSelector() != null && lynxBaseUI.getIdSelector().equals(str)) {
            return lynxBaseUI;
        }
        return findLynxUIByIdSelectorSearchUp(str, lynxBaseUI.getParentBaseUI());
    }

    public void reuseListNode(int i, String str) {
        LynxBaseUI lynxBaseUI = this.mUIHolder.get(Integer.valueOf(i));
        if (lynxBaseUI != null) {
            if ((lynxBaseUI.getParentBaseUI() instanceof UIList) || (lynxBaseUI.getParentBaseUI() instanceof UIListContainer)) {
                lynxBaseUI.onListCellPrepareForReuse(str, lynxBaseUI.getParentBaseUI());
            }
        }
    }

    public void updateViewExtraData(int i, Object obj) {
        String strRelease;
        UIThreadUtils.assertOnUiThread();
        LynxBaseUI lynxBaseUI = this.mUIHolder.get(Integer.valueOf(i));
        if (lynxBaseUI != null) {
            if (TraceEvent.isTracingStarted()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("UIOwner.updateViewExtraData.");
                sb.append(lynxBaseUI.getTagName());
                strRelease = StringBuilderCache.release(sb);
                TraceEvent.beginSection(strRelease);
            } else {
                strRelease = null;
            }
            lynxBaseUI.updateExtraData(obj);
            if (TraceEvent.isTracingStarted()) {
                TraceEvent.endSection(strRelease);
            }
        }
    }

    private void checkTranslateZ(int i, int i2) {
        LynxBaseUI lynxBaseUI;
        if (this.mContext.getEnableFlattenTranslateZ() && (lynxBaseUI = this.mUIHolder.get(Integer.valueOf(i))) != null && lynxBaseUI.getTranslationZ() != lynxBaseUI.getLastTranslateZ()) {
            LynxBaseUI lynxBaseUI2 = this.mUIHolder.get(Integer.valueOf(i2));
            if (lynxBaseUI2 != null && lynxBaseUI2.isFlatten()) {
                newUpdateFlatten(i2, false);
            }
            LynxBaseUI lynxBaseUI3 = this.mUIHolder.get(Integer.valueOf(i2));
            this.mTranslateZParentHolder.add(lynxBaseUI3);
            lynxBaseUI3.setNeedSortChildren(true);
            lynxBaseUI.setLastTranslateZ(lynxBaseUI.getTranslationZ());
        }
    }

    public LynxBaseUI com_lynx_tasm_behavior_LynxUIOwner__createUI$___twin___(String str, boolean z) {
        LynxBaseUI lynxBaseUICreateFlattenUI;
        LynxBaseUI lynxBaseUICreateSwiperIfNeeded;
        if (!this.mContext.isUseNewSwiper() || (lynxBaseUICreateSwiperIfNeeded = createSwiperIfNeeded(str, null)) == null) {
            Behavior behavior = this.mBehaviorRegistry.get(str);
            LynxAccessibilityWrapper lynxAccessibilityWrapper = this.mContext.getLynxAccessibilityWrapper();
            if ((lynxAccessibilityWrapper != null && lynxAccessibilityWrapper.shouldCreateNoFlattenUI()) || !z || !behavior.supportUIFlatten()) {
                lynxBaseUICreateFlattenUI = behavior.createUI(this.mContext);
            } else {
                lynxBaseUICreateFlattenUI = behavior.createFlattenUI(this.mContext);
            }
            if (lynxBaseUICreateFlattenUI == null) {
                return behavior.createUI(this.mContext);
            }
            return lynxBaseUICreateFlattenUI;
        }
        return lynxBaseUICreateSwiperIfNeeded;
    }

    public void destroy(int i, int i2) {
        LynxBaseUI parentBaseUI;
        TraceEvent.beginSection("UIOwner.destroy");
        if (this.mUIHolder.size() > 0) {
            LynxBaseUI lynxBaseUI = this.mUIHolder.get(Integer.valueOf(i2));
            if (lynxBaseUI == null) {
                TraceEvent.endSection("UIOwner.destroy");
                return;
            }
            this.mTranslateZParentHolder.remove(lynxBaseUI);
            removeFromDrawList(lynxBaseUI);
            this.mUIHolder.remove(Integer.valueOf(i2));
            this.mContext.removeUIFromExposedMap(lynxBaseUI);
            lynxBaseUI.destroy();
            insertA11yMutationEvent(2, lynxBaseUI);
            if (!this.mContext.getEnableFiberArch()) {
                destroyChildrenRecursively(lynxBaseUI);
            }
            if (i == -1) {
                parentBaseUI = lynxBaseUI.getParentBaseUI();
            } else {
                parentBaseUI = this.mUIHolder.get(Integer.valueOf(i));
            }
            if (parentBaseUI == null) {
                TraceEvent.endSection("UIOwner.destroy");
                return;
            }
            parentBaseUI.removeChild(lynxBaseUI);
        }
        this.mCreateNodeAsyncTasks.clear();
        TraceEvent.endSection("UIOwner.destroy");
    }

    public LynxBaseUI findLynxUIById(String str, LynxBaseUI lynxBaseUI) {
        LynxBaseUI lynxBaseUIFindLynxUIById;
        if (lynxBaseUI != null && lynxBaseUI.getIdSelector() != null && lynxBaseUI.getIdSelector().equals(str)) {
            return lynxBaseUI;
        }
        if (!(lynxBaseUI instanceof UIGroup)) {
            return null;
        }
        UIGroup uIGroup = (UIGroup) lynxBaseUI;
        for (int i = 0; i < uIGroup.getChildCount(); i++) {
            LynxBaseUI childAt = uIGroup.getChildAt(i);
            if (childAt.getIdSelector() != null && childAt.getIdSelector().equals(str)) {
                return childAt;
            }
            if (!childAt.getTagName().equals("component") && (childAt instanceof UIGroup) && (lynxBaseUIFindLynxUIById = findLynxUIById(str, childAt)) != null) {
                return lynxBaseUIFindLynxUIById;
            }
        }
        return null;
    }

    public LynxBaseUI findLynxUIByIdSelector(String str, LynxBaseUI lynxBaseUI) {
        LynxBaseUI lynxBaseUIFindLynxUIByIdSelector;
        if (lynxBaseUI != null && lynxBaseUI.getIdSelector() != null && lynxBaseUI.getIdSelector().equals(str)) {
            return lynxBaseUI;
        }
        if (lynxBaseUI == null) {
            return null;
        }
        for (LynxBaseUI lynxBaseUI2 : lynxBaseUI.getChildren()) {
            if (lynxBaseUI2.getIdSelector() != null && lynxBaseUI2.getIdSelector().equals(str)) {
                return lynxBaseUI2;
            }
            if (!(lynxBaseUI2 instanceof UIComponent) && (lynxBaseUIFindLynxUIByIdSelector = findLynxUIByIdSelector(str, lynxBaseUI2)) != null) {
                return lynxBaseUIFindLynxUIByIdSelector;
            }
        }
        return null;
    }

    public LynxBaseUI findLynxUIByRefId(String str, LynxBaseUI lynxBaseUI) {
        LynxBaseUI lynxBaseUIFindLynxUIByRefId;
        if (lynxBaseUI != null && lynxBaseUI.getRefIdSelector() != null && lynxBaseUI.getRefIdSelector().equals(str)) {
            return lynxBaseUI;
        }
        if (lynxBaseUI == null) {
            return null;
        }
        for (LynxBaseUI lynxBaseUI2 : lynxBaseUI.getChildren()) {
            if (lynxBaseUI2.getRefIdSelector() != null && lynxBaseUI2.getRefIdSelector().equals(str)) {
                return lynxBaseUI2;
            }
            if (!lynxBaseUI2.getTagName().equals("component") && (lynxBaseUIFindLynxUIByRefId = findLynxUIByRefId(str, lynxBaseUI2)) != null) {
                return lynxBaseUIFindLynxUIByRefId;
            }
        }
        return null;
    }

    public void onLayoutFinish(int i, long j) {
        LynxBaseUI lynxBaseUI;
        String strRelease;
        handleTranslateZUI();
        if (this.mUIBody.getLynxAccessibilityWrapper() != null) {
            this.mUIBody.getLynxAccessibilityWrapper().onLayoutFinish();
        }
        if (j != 0 && (lynxBaseUI = this.mUIHolder.get(Integer.valueOf(getSignFromOperationId(j)))) != null) {
            if (TraceEvent.isTracingStarted()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("UIOwner.layoutFinish.");
                sb.append(lynxBaseUI.getTagName());
                strRelease = StringBuilderCache.release(sb);
                TraceEvent.beginSection(strRelease);
            } else {
                strRelease = null;
            }
            lynxBaseUI.onLayoutFinish(j, this.mUIHolder.get(Integer.valueOf(i)));
            if (TraceEvent.isTracingStarted()) {
                TraceEvent.endSection(strRelease);
            }
        }
    }

    private void newRemove(int i, int i2) {
        LynxBaseUI parentBaseUI;
        String strRelease;
        if (this.mUIHolder.size() > 0) {
            LynxBaseUI lynxBaseUI = this.mUIHolder.get(Integer.valueOf(i2));
            if (lynxBaseUI != null) {
                if (i == -1) {
                    parentBaseUI = lynxBaseUI.getParentBaseUI();
                } else {
                    parentBaseUI = this.mUIHolder.get(Integer.valueOf(i));
                }
                if (parentBaseUI != null) {
                    if (TraceEvent.isTracingStarted()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("UIOwner.remove.");
                        sb.append(parentBaseUI.getTagName());
                        sb.append(".");
                        sb.append(lynxBaseUI.getTagName());
                        strRelease = StringBuilderCache.release(sb);
                        TraceEvent.beginSection(strRelease);
                    } else {
                        strRelease = null;
                    }
                    removeFromDrawList(lynxBaseUI);
                    parentBaseUI.removeChild(lynxBaseUI);
                    resetUIDrawingLayoutInfo(lynxBaseUI);
                    if (lynxBaseUI.isFlatten()) {
                        parentBaseUI.flattenChildrenCountDecrement();
                    }
                    lynxBaseUI.removeChildrenExposureUI();
                    insertA11yMutationEvent(1, lynxBaseUI);
                    if (TraceEvent.isTracingStarted()) {
                        TraceEvent.endSection(strRelease);
                        return;
                    }
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Trying to remove unknown ui signature: ");
                sb2.append(i2);
                throw new RuntimeException(StringBuilderCache.release(sb2));
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Trying to remove unknown ui signature: ");
            sb3.append(i2);
            throw new RuntimeException(StringBuilderCache.release(sb3));
        }
    }

    private void newUpdateFlatten(int i, boolean z) {
        String strRelease;
        int index;
        LynxBaseUI lynxBaseUI = this.mUIHolder.get(Integer.valueOf(i));
        if (lynxBaseUI == null) {
            return;
        }
        LynxBaseUI parentBaseUI = lynxBaseUI.getParentBaseUI();
        StylesDiffMap stylesDiffMap = new StylesDiffMap(lynxBaseUI.getProps());
        ArrayList arrayList = new ArrayList(lynxBaseUI.getChildren());
        if (TraceEvent.isTracingStarted()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UIOwner.updateFlatten.");
            sb.append(lynxBaseUI.getTagName());
            strRelease = StringBuilderCache.release(sb);
            TraceEvent.beginSection(strRelease);
        } else {
            strRelease = null;
        }
        int i2 = 0;
        if (parentBaseUI != null) {
            index = parentBaseUI.getIndex(lynxBaseUI);
            removeFromDrawList(lynxBaseUI);
            parentBaseUI.removeChild(lynxBaseUI);
        } else {
            index = 0;
        }
        if (!lynxBaseUI.isFlatten()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                removeFromDrawList((LynxBaseUI) it.next());
            }
        }
        for (int size = lynxBaseUI.getChildren().size() - 1; size >= 0; size--) {
            lynxBaseUI.removeChild(lynxBaseUI.getChildAt(size));
        }
        LynxBaseUI lynxBaseUICreateUI = createUI(lynxBaseUI.getTagName(), z);
        lynxBaseUI.applyUIPaintStylesToTarget(lynxBaseUICreateUI);
        lynxBaseUICreateUI.setSign(lynxBaseUI.getSign(), lynxBaseUI.getTagName());
        consumeInitialProps(lynxBaseUICreateUI, stylesDiffMap);
        this.mUIHolder.put(Integer.valueOf(lynxBaseUI.getSign()), lynxBaseUICreateUI);
        if (this.mTranslateZParentHolder.contains(lynxBaseUI)) {
            this.mTranslateZParentHolder.remove(lynxBaseUI);
            this.mTranslateZParentHolder.add(lynxBaseUICreateUI);
        }
        if (parentBaseUI != null) {
            parentBaseUI.insertChild(lynxBaseUICreateUI, index);
            insertIntoDrawList(parentBaseUI, lynxBaseUICreateUI, index);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            LynxBaseUI lynxBaseUI2 = (LynxBaseUI) it2.next();
            resetUIDrawingLayoutInfo(lynxBaseUI2);
            lynxBaseUICreateUI.insertChild(lynxBaseUI2, i2);
            i2++;
        }
        insertChildIntoDrawListRecursive(lynxBaseUICreateUI);
        lynxBaseUICreateUI.updateLayoutInfo(lynxBaseUI);
        lynxBaseUICreateUI.copyPropFromOldUiInUpdateFlatten(lynxBaseUI);
        lynxBaseUICreateUI.measure();
        ((LynxUI) lynxBaseUICreateUI).handleLayout();
        if (lynxBaseUICreateUI instanceof UIGroup) {
            ((UIGroup) lynxBaseUICreateUI).layoutChildren();
        }
        lynxBaseUICreateUI.invalidate();
        lynxBaseUI.destroy();
        if (TraceEvent.isTracingStarted()) {
            TraceEvent.endSection(strRelease);
        }
    }

    public void insert(int i, int i2, int i3) {
        newInsert(i, i2, i3);
    }

    public static LynxBaseUI com_lynx_tasm_behavior_LynxUIOwner_com_ss_android_ugc_aweme_lancet_view_LynxViewLancet_createUI(LynxUIOwner lynxUIOwner, String str, boolean z) {
        LynxViewLancet.onLynxViewCreateBefore(str);
        try {
            return lynxUIOwner.com_lynx_tasm_behavior_LynxUIOwner__createUI$___twin___(str, z);
        } finally {
            LynxViewLancet.onLynxViewCreateAfter();
        }
    }

    public static /* synthetic */ Map lambda$reportCreateViewConfig$3(String str, String str2, boolean z) {
        HashMap map = new HashMap();
        map.put("tag_name", str);
        map.put(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, str2);
        map.put("enable_async", Boolean.valueOf(z));
        return map;
    }

    public void consumeGesture(int i, int i2, ReadableMap readableMap) {
        LynxBaseUI node = getNode(i);
        if (node == null) {
            LLog.e("LynxUIOwner", "Attempted to set gesture detector state for a non-existing node");
        } else {
            node.consumeGesture(i2, readableMap);
        }
    }

    public void dumpDrawList(StringBuilder sb, UIGroup uIGroup, int i) {
        dump(sb, uIGroup, i);
        for (LynxBaseUI drawHead = uIGroup.getDrawHead(); drawHead != null; drawHead = drawHead.getNextDrawUI()) {
            dump(sb, drawHead, i);
        }
    }

    public void setGestureDetectorState(int i, int i2, int i3) {
        LynxBaseUI node = getNode(i);
        if (node == null) {
            LLog.e("LynxUIOwner", "Attempted to set gesture detector state for a non-existing node");
        } else {
            node.setGestureDetectorState(i2, i3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LynxBaseUI afterConsumeInitialProps(LynxBaseUI lynxBaseUI, UIShadowProxy uIShadowProxy, StylesDiffMap stylesDiffMap) {
        if (lynxBaseUI instanceof PatchFinishListener) {
            this.mContext.registerPatchFinishListener((PatchFinishListener) lynxBaseUI);
        }
        if (lynxBaseUI instanceof ForegroundListener) {
            registerForegroundListener((ForegroundListener) lynxBaseUI);
        }
        if (stylesDiffMap != null) {
            lynxBaseUI.afterPropsUpdated(stylesDiffMap);
            if (TransitionAnimationManager.hasTransitionAnimation(stylesDiffMap)) {
                lynxBaseUI.initTransitionAnimator(stylesDiffMap.mBackingMap);
            }
            if (KeyframeManager.hasKeyframeAnimation(stylesDiffMap)) {
                lynxBaseUI.setAnimation(stylesDiffMap.getArray("animation"));
            }
        }
        if (uIShadowProxy != null) {
            return uIShadowProxy;
        }
        return lynxBaseUI;
    }

    public void dumpTree(StringBuilder sb, LynxBaseUI lynxBaseUI, int i) {
        dump(sb, lynxBaseUI, i);
        for (int i2 = 0; i2 < lynxBaseUI.getChildren().size(); i2++) {
            dumpTree(sb, lynxBaseUI.getChildren().get(i2), i + 1);
        }
    }

    public void listCellDisappear(int i, Boolean bool, String str) {
        LynxBaseUI lynxBaseUI = this.mUIHolder.get(Integer.valueOf(i));
        if (lynxBaseUI != null && (lynxBaseUI.getParentBaseUI() instanceof UIListContainer)) {
            lynxBaseUI.onListCellDisAppear(str, lynxBaseUI.getParentBaseUI(), bool.booleanValue());
        }
    }

    public void updateComponentIdToUiIdMapIfNeeded(int i, String str, StylesDiffMap stylesDiffMap) {
        if (str.equals("component") && stylesDiffMap.hasKey("ComponentID")) {
            String string = stylesDiffMap.getString("ComponentID");
            if (string == null) {
                string = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            this.mComponentIdToUiIdHolder.put(string, Integer.valueOf(i));
        }
    }

    public LynxUIOwner(LynxContext lynxContext, BehaviorRegistry behaviorRegistry, UIBody.UIBodyView uIBodyView) {
        TraceEvent.beginSection("LynxUIOwner initialized");
        this.mContext = lynxContext;
        this.mBehaviorRegistry = behaviorRegistry;
        if (Build.VERSION.SDK_INT >= 24) {
            this.mComponentSet = ConcurrentHashMap.newKeySet();
        } else {
            this.mComponentSet = new HashSet();
        }
        this.mTranslateZParentHolder = new HashSet<>();
        this.mForegroundListeners = new ArrayList();
        this.mUIHolder = new HashMap<>();
        this.mTextChildUIHolder = new HashMap<>();
        this.mComponentIdToUiIdHolder = new HashMap<>();
        this.mRootSign = -1;
        UIBody uIBody = new UIBody(this.mContext, uIBodyView);
        this.mUIBody = uIBody;
        this.mContext.setUIBody(uIBody);
        this.mIsFirstLayout = true;
        this.mIsRootLayoutAnimationRunning = true;
        this.mCachedBoundingClientRectUI = new HashSet<>();
        this.mEnableReportCreateAsync = LynxEnv.getBooleanFromExternalEnv(LynxEnvKey.ENABLE_REPORT_CREATE_ASYNC_TAG, false);
        this.mCreateNodeConfigHasReportedMark = new HashMap<>();
        attachUIBodyView(uIBodyView);
        TraceEvent.endSection("LynxUIOwner initialized");
    }

    private void insertIntoDrawList(LynxBaseUI lynxBaseUI, LynxBaseUI lynxBaseUI2, int i) {
        LynxBaseUI drawParent;
        lynxBaseUI2.setNextDrawUI(null);
        if (lynxBaseUI.isFlatten()) {
            drawParent = lynxBaseUI.getDrawParent();
            if (drawParent == null) {
                return;
            }
        } else {
            drawParent = lynxBaseUI;
        }
        if (i == 0) {
            LynxUI lynxUI = (LynxUI) drawParent;
            if (!lynxBaseUI.isFlatten()) {
                lynxBaseUI = null;
            }
            lynxUI.insertDrawList(lynxBaseUI, lynxBaseUI2);
        } else {
            LynxBaseUI childAt = lynxBaseUI.getChildAt(i - 1);
            while (childAt.isFlatten() && !childAt.getChildren().isEmpty()) {
                childAt = childAt.getChildAt(childAt.getChildren().size() - 1);
            }
            ((LynxUI) drawParent).insertDrawList(childAt, lynxBaseUI2);
        }
        if (!lynxBaseUI2.isFlatten()) {
            UIGroup uIGroup = (UIGroup) drawParent;
            if (uIGroup.isInsertViewCalled()) {
                uIGroup.insertView((LynxUI) lynxBaseUI2);
            }
        }
    }

    public void dump(StringBuilder sb, LynxBaseUI lynxBaseUI, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append(" ");
        }
        sb.append("id: ");
        sb.append(lynxBaseUI.getSign());
        sb.append(", tag: ");
        sb.append(lynxBaseUI.getTagName());
        sb.append(", rect: [");
        sb.append(lynxBaseUI.getLeft());
        sb.append(", ");
        sb.append(lynxBaseUI.getTop());
        sb.append(", ");
        sb.append(lynxBaseUI.getWidth());
        sb.append(", ");
        sb.append(lynxBaseUI.getHeight());
        sb.append("]");
        if (lynxBaseUI.getLynxBackground() != null) {
            sb.append(", bg: 0x");
            sb.append(Integer.toHexString(lynxBaseUI.getLynxBackground().getBackgroundColor()));
        }
        sb.append("\n");
    }

    public void reportCreateViewConfig(int i, final String str, final boolean z) {
        final String simpleName;
        LynxContext lynxContext = this.mContext;
        if (lynxContext != null && lynxContext.enableEventReporter() && !TextUtils.equals(str, "page") && this.mEnableReportCreateAsync && !this.mCreateNodeConfigHasReportedMark.containsKey(str)) {
            this.mCreateNodeConfigHasReportedMark.put(str, Boolean.valueOf(z));
            LynxBaseUI node = getNode(i);
            if (node != null) {
                simpleName = node.getClass().getSimpleName();
            } else {
                simpleName = null;
            }
            LynxEventReporter.onEvent("lynxsdk_async_create_config", getContext().getInstanceId(), new LynxEventReporter.PropsBuilder() { // from class: X.1Egz
                @Override // com.lynx.tasm.eventreport.LynxEventReporter.PropsBuilder
                public final Map build() {
                    return LynxUIOwner.lambda$reportCreateViewConfig$3(str, simpleName, z);
                }
            });
        }
    }

    private void newInsert(int i, int i2, int i3) {
        if (this.mUIHolder.size() > 0) {
            if (this.mUIHolder.get(Integer.valueOf(i)) != null) {
                LynxBaseUI lynxBaseUI = this.mUIHolder.get(Integer.valueOf(i2));
                if (lynxBaseUI != null) {
                    checkTranslateZ(i2, i);
                    LynxBaseUI lynxBaseUI2 = this.mUIHolder.get(Integer.valueOf(i));
                    if (!lynxBaseUI2.canHaveFlattenChild() && lynxBaseUI.isFlatten()) {
                        newUpdateFlatten(i2, false);
                        lynxBaseUI = this.mUIHolder.get(Integer.valueOf(i2));
                    }
                    if (i3 == -1) {
                        i3 = lynxBaseUI2.getChildren().size();
                    }
                    lynxBaseUI2.insertChild(lynxBaseUI, i3);
                    insertIntoDrawList(lynxBaseUI2, lynxBaseUI, i3);
                    if (lynxBaseUI.isFlatten()) {
                        lynxBaseUI2.flattenChildrenCountIncrement();
                    }
                    if (lynxBaseUI.isFlatten()) {
                        insertChildIntoDrawListRecursive(lynxBaseUI);
                        lynxBaseUI.requestLayout();
                        lynxBaseUI.invalidate();
                    }
                    insertA11yMutationEvent(0, lynxBaseUI);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Insertion (new) failed due to unknown child signature: ");
                sb.append(i2);
                throw new RuntimeException(StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Insertion (new) failed due to unknown parent signature: ");
            sb2.append(i);
            throw new RuntimeException(StringBuilderCache.release(sb2));
        }
    }

    public static /* synthetic */ Map lambda$reportCreateAsyncSuccessEvent$2(String str, String str2, boolean z, int i) {
        HashMap map = new HashMap();
        map.put("tag_name", str);
        map.put(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, str2);
        map.put("success", Boolean.valueOf(z));
        map.put("status", Integer.valueOf(i));
        return map;
    }

    public void reportCreateAsyncSuccessEvent(int i, final String str, final boolean z, final int i2) {
        final String simpleName;
        LynxContext lynxContext = this.mContext;
        if (lynxContext != null && lynxContext.enableEventReporter() && this.mEnableReportCreateAsync) {
            LynxBaseUI node = getNode(i);
            if (node != null) {
                simpleName = node.getClass().getSimpleName();
            } else {
                simpleName = null;
            }
            LynxEventReporter.onEvent("lynxsdk_async_create_success_event", getContext().getInstanceId(), new LynxEventReporter.PropsBuilder() { // from class: X.1Egy
                @Override // com.lynx.tasm.eventreport.LynxEventReporter.PropsBuilder
                public final Map build() {
                    return LynxUIOwner.lambda$reportCreateAsyncSuccessEvent$2(str, simpleName, z, i2);
                }
            });
        }
    }

    public void invokeUIMethodForSelectorQuery(int i, String str, ReadableMap readableMap, Callback callback) {
        String strRelease;
        LynxBaseUI node = getNode(i);
        if (node != null) {
            if (TraceEvent.isTracingStarted()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("UIOwner.invokeUIMethodForSelectorQuery.");
                sb.append(node.getTagName());
                sb.append(".");
                sb.append(str);
                strRelease = StringBuilderCache.release(sb);
                TraceEvent.beginSection(strRelease);
            } else {
                strRelease = null;
            }
            LynxUIMethodsExecutor.invokeMethod(node, str, readableMap, callback);
            if (TraceEvent.isTracingStarted()) {
                TraceEvent.endSection(strRelease);
                return;
            }
            return;
        }
        if (callback == null) {
            return;
        }
        callback.invoke(6, "node does not have a LynxUI");
    }

    public void invokeUIMethod(String str, ReadableArray readableArray, String str2, ReadableMap readableMap, Callback callback) {
        boolean z;
        LynxBaseUI lynxBaseUIFindLynxUIByComponentId = findLynxUIByComponentId(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("component not found, nodes: ");
        sb.append(readableArray.toString());
        sb.append(", method: ");
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        if (lynxBaseUIFindLynxUIByComponentId != null) {
            for (int i = 0; i < readableArray.size(); i++) {
                String string = readableArray.getString(i);
                if (readableMap != null && readableMap.size() > 0 && readableMap.hasKey("_isCallByRefId") && readableMap.getBoolean("_isCallByRefId")) {
                    z = true;
                } else {
                    z = false;
                }
                if (!string.startsWith("#") && !z) {
                    if (callback != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(string);
                        sb2.append(" not support, only support id selector currently");
                        callback.invoke(5, StringBuilderCache.release(sb2));
                        return;
                    }
                    return;
                }
                String strSubstring = string.substring(1);
                if (z) {
                    lynxBaseUIFindLynxUIByComponentId = findLynxUIByRefId(string, lynxBaseUIFindLynxUIByComponentId);
                } else {
                    lynxBaseUIFindLynxUIByComponentId = findLynxUIByIdSelector(strSubstring, lynxBaseUIFindLynxUIByComponentId);
                }
                if (lynxBaseUIFindLynxUIByComponentId == null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("not found ");
                    sb3.append(string);
                    strRelease = StringBuilderCache.release(sb3);
                } else {
                    if (lynxBaseUIFindLynxUIByComponentId.getIdSelector() != null) {
                        lynxBaseUIFindLynxUIByComponentId.getIdSelector().equals(strSubstring);
                    }
                }
            }
            LynxUIMethodsExecutor.invokeMethod(lynxBaseUIFindLynxUIByComponentId, str2, readableMap, callback);
            return;
        }
        if (callback != null) {
            callback.invoke(2, strRelease);
        }
    }

    public void updateProperties(int i, boolean z, StylesDiffMap stylesDiffMap, Map<String, EventsListener> map, Map<Integer, GestureDetector> map2) {
        String strRelease;
        UIThreadUtils.assertOnUiThread();
        LynxBaseUI lynxBaseUI = this.mUIHolder.get(Integer.valueOf(i));
        if (lynxBaseUI == null) {
            return;
        }
        updateComponentIdToUiIdMapIfNeeded(i, lynxBaseUI.getTagName(), stylesDiffMap);
        if (TraceEvent.isTracingStarted()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UIOwner.updateProps.");
            sb.append(lynxBaseUI.getTagName());
            strRelease = StringBuilderCache.release(sb);
            TraceEvent.beginSection(strRelease);
        } else {
            strRelease = null;
        }
        if (map != null) {
            lynxBaseUI.setEvents(map);
        }
        if (map2 != null) {
            lynxBaseUI.setGestureDetectors(map2);
        }
        if (!z && lynxBaseUI.isFlatten()) {
            updateFlatten(i, false);
            lynxBaseUI = this.mUIHolder.get(Integer.valueOf(i));
        }
        if (stylesDiffMap != null && !stylesDiffMap.isEmpty()) {
            if (TransitionAnimationManager.hasTransitionAnimation(stylesDiffMap)) {
                if (lynxBaseUI instanceof UIShadowProxy) {
                    ((UIShadowProxy) lynxBaseUI).getChild().initTransitionAnimator(stylesDiffMap.mBackingMap);
                } else {
                    lynxBaseUI.initTransitionAnimator(stylesDiffMap.mBackingMap);
                }
            }
            if (KeyframeManager.hasKeyframeAnimation(stylesDiffMap)) {
                if (lynxBaseUI instanceof UIShadowProxy) {
                    ((UIShadowProxy) lynxBaseUI).getChild().setAnimation(stylesDiffMap.getArray("animation"));
                } else {
                    lynxBaseUI.setAnimation(stylesDiffMap.getArray("animation"));
                }
            }
            checkShadowOrOutline(stylesDiffMap, lynxBaseUI);
        }
        lynxBaseUI.updateProperties(stylesDiffMap);
        checkTranslateZ(lynxBaseUI);
        if (TraceEvent.isTracingStarted()) {
            TraceEvent.endSection(strRelease);
        }
    }

    private LynxBaseUI createViewInterval(int i, String str, Map<String, EventsListener> map, boolean z, int i2, Map<Integer, GestureDetector> map2) {
        LynxBaseUI lynxBaseUICreateUI;
        UIBody.UIBodyView.attachLynxPageUICallback attachlynxpageuicallback;
        if (this.mRootSign < 0 && str.equals("page")) {
            lynxBaseUICreateUI = this.mUIBody;
            this.mRootSign = i;
            if (lynxBaseUICreateUI != null && (attachlynxpageuicallback = this.mAttachLynxPageUICallback) != null) {
                attachlynxpageuicallback.attachLynxPageUI(new WeakReference<>(lynxBaseUICreateUI));
            }
        } else {
            lynxBaseUICreateUI = createUI(str, z);
            lynxBaseUICreateUI.setEvents(map);
        }
        lynxBaseUICreateUI.setSign(i, str);
        lynxBaseUICreateUI.setNodeIndex(i2);
        lynxBaseUICreateUI.setGestureDetectors(map2);
        return lynxBaseUICreateUI;
    }

    public Future<Runnable> createViewAsync(final int i, final String str, final StylesDiffMap stylesDiffMap, final Map<String, EventsListener> map, final boolean z, final int i2, final Map<Integer, GestureDetector> map2) {
        Callable callable = new Callable() { // from class: X.1Egr
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.lambda$createViewAsync$0(str, i, map, z, i2, map2, stylesDiffMap);
            }
        };
        if (isContextFree()) {
            FutureTask<Runnable> futureTask = new FutureTask<>(callable);
            this.mCreateNodeAsyncTasks.add(futureTask);
            return futureTask;
        }
        return LynxThreadPool.postUIOperationTask((Callable<Runnable>) callable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Runnable lambda$createViewAsync$0(final String str, final int i, Map map, boolean z, int i2, Map map2, final StylesDiffMap stylesDiffMap) {
        String strRelease;
        try {
            if (TraceEvent.isTracingStarted()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("UIOwner.createViewAsync.");
                sb.append(str);
                strRelease = StringBuilderCache.release(sb);
                traceBeginWithInstanceId(strRelease);
            } else {
                strRelease = null;
            }
            LynxBaseUI lynxBaseUICreateViewInterval = createViewInterval(i, str, map, z, i2, map2);
            final LynxBaseUI[] lynxBaseUIArr = {lynxBaseUICreateViewInterval};
            final UIShadowProxy uIShadowProxyConsumeInitialPropsInterval = consumeInitialPropsInterval(lynxBaseUICreateViewInterval, stylesDiffMap);
            if (TraceEvent.isTracingStarted()) {
                TraceEvent.endSection(strRelease);
            }
            return new Runnable() { // from class: com.lynx.tasm.behavior.LynxUIOwner.5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    String strRelease2;
                    if (TraceEvent.isTracingStarted()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("UIOwner.AfterCreateViewAsync.");
                        sb2.append(str);
                        strRelease2 = StringBuilderCache.release(sb2);
                        LynxUIOwner.this.traceBeginWithInstanceId(strRelease2);
                    } else {
                        strRelease2 = null;
                    }
                    LynxBaseUI[] lynxBaseUIArr2 = lynxBaseUIArr;
                    lynxBaseUIArr2[0] = LynxUIOwner.this.afterConsumeInitialProps(lynxBaseUIArr2[0], uIShadowProxyConsumeInitialPropsInterval, stylesDiffMap);
                    LynxUIOwner.this.reportStatistic(str);
                    LynxUIOwner.this.updateComponentIdToUiIdMapIfNeeded(i, str, stylesDiffMap);
                    LynxUIOwner.this.mUIHolder.put(Integer.valueOf(i), lynxBaseUIArr[0]);
                    if (TraceEvent.isTracingStarted()) {
                        TraceEvent.endSection(strRelease2);
                    }
                }
            };
        } catch (Throwable th) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("createViewAsync failed, tagName:");
            sb2.append(str);
            sb2.append(", error:");
            sb2.append(th);
            String strRelease2 = StringBuilderCache.release(sb2);
            LLog.e("LynxUIOwner", strRelease2);
            final Exception exc = new Exception(strRelease2);
            exc.setStackTrace(th.getStackTrace());
            UIThreadUtils.runOnUiThread(new Runnable() { // from class: com.lynx.tasm.behavior.LynxUIOwner.6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    LynxUIOwner.this.mContext.handleException(exc);
                }
            });
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00be A[Catch: all -> 0x00ed, TRY_LEAVE, TryCatch #3 {, blocks: (B:4:0x0002, B:6:0x000b, B:7:0x001e, B:22:0x00a9, B:23:0x00b8, B:25:0x00be, B:20:0x0093, B:21:0x00a5, B:18:0x0070, B:19:0x0080, B:31:0x00c7, B:33:0x00ec, B:32:0x00dd, B:16:0x003d), top: B:43:0x0002, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void createViewInternal(int r15, java.lang.String r16, com.lynx.tasm.behavior.StylesDiffMap r17, java.util.Map<java.lang.String, com.lynx.tasm.event.EventsListener> r18, boolean r19, int r20, java.util.Map<java.lang.Integer, com.lynx.tasm.gesture.detector.GestureDetector> r21) {
        /*
            r14 = this;
            r7 = r14
            monitor-enter(r7)
            boolean r0 = com.lynx.tasm.base.TraceEvent.isTracingStarted()     // Catch: java.lang.Throwable -> Led
            r2 = 0
            r9 = r16
            if (r0 == 0) goto L22
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Led
            java.lang.String r0 = "UIOwner.createView."
            r1.append(r0)     // Catch: java.lang.Throwable -> Led
            r1.append(r9)     // Catch: java.lang.Throwable -> Led
            java.lang.String r6 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Led
            com.lynx.tasm.base.TraceEvent.beginSection(r6)     // Catch: java.lang.Throwable -> Led
        L1e:
            com.lynx.tasm.utils.UIThreadUtils.assertOnUiThread()     // Catch: java.lang.Throwable -> Led
            goto L24
        L22:
            r6 = r2
            goto L1e
        L24:
            r13 = r21
            r12 = r20
            r11 = r19
            r10 = r18
            r5 = r17
            r8 = r15
            com.lynx.tasm.behavior.ui.LynxBaseUI r2 = r7.createViewInterval(r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L3c
            com.lynx.tasm.behavior.ui.LynxBaseUI r2 = r7.consumeInitialProps(r2, r5)     // Catch: java.lang.Throwable -> L3a
            if (r2 == 0) goto L93
            goto La9
        L3a:
            r4 = move-exception
            goto L3d
        L3c:
            r4 = move-exception
        L3d:
            java.lang.RuntimeException r3 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> Lc3
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r0 = "createUI catch error while createUI for tag: "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lc3
            r1.append(r9)     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r0 = ", "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r0 = r4.getMessage()     // Catch: java.lang.Throwable -> Lc3
            r1.append(r0)     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lc3
            r3.<init>(r0, r4)     // Catch: java.lang.Throwable -> Lc3
            java.lang.StackTraceElement[] r0 = r4.getStackTrace()     // Catch: java.lang.Throwable -> Lc3
            r3.setStackTrace(r0)     // Catch: java.lang.Throwable -> Lc3
            com.lynx.tasm.behavior.ui.UIBody r0 = r7.mUIBody     // Catch: java.lang.Throwable -> Lc3
            com.lynx.tasm.behavior.LynxContext r0 = r0.getLynxContext()     // Catch: java.lang.Throwable -> Lc3
            r0.handleException(r3)     // Catch: java.lang.Throwable -> Lc3
            if (r2 == 0) goto L80
            r7.reportStatistic(r9)     // Catch: java.lang.Throwable -> Led
            r7.updateComponentIdToUiIdMapIfNeeded(r8, r9, r5)     // Catch: java.lang.Throwable -> Led
            java.util.HashMap<java.lang.Integer, com.lynx.tasm.behavior.ui.LynxBaseUI> r1 = r7.mUIHolder     // Catch: java.lang.Throwable -> Led
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> Led
            r1.put(r0, r2)     // Catch: java.lang.Throwable -> Led
            goto Lb8
        L80:
            java.lang.String r2 = "LynxUIOwner"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Led
            java.lang.String r0 = "createUI got null ui for tag:"
            r1.append(r0)     // Catch: java.lang.Throwable -> Led
            r1.append(r9)     // Catch: java.lang.Throwable -> Led
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Led
            goto La5
        L93:
            java.lang.String r2 = "LynxUIOwner"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Led
            java.lang.String r0 = "createUI got null ui for tag:"
            r1.append(r0)     // Catch: java.lang.Throwable -> Led
            r1.append(r9)     // Catch: java.lang.Throwable -> Led
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Led
        La5:
            com.lynx.tasm.base.LLog.e(r2, r0)     // Catch: java.lang.Throwable -> Led
            goto Lb8
        La9:
            r7.reportStatistic(r9)     // Catch: java.lang.Throwable -> Led
            r7.updateComponentIdToUiIdMapIfNeeded(r8, r9, r5)     // Catch: java.lang.Throwable -> Led
            java.util.HashMap<java.lang.Integer, com.lynx.tasm.behavior.ui.LynxBaseUI> r1 = r7.mUIHolder     // Catch: java.lang.Throwable -> Led
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> Led
            r1.put(r0, r2)     // Catch: java.lang.Throwable -> Led
        Lb8:
            boolean r0 = com.lynx.tasm.base.TraceEvent.isTracingStarted()     // Catch: java.lang.Throwable -> Led
            if (r0 == 0) goto Lc1
            com.lynx.tasm.base.TraceEvent.endSection(r6)     // Catch: java.lang.Throwable -> Led
        Lc1:
            monitor-exit(r7)
            return
        Lc3:
            r3 = move-exception
            if (r2 == 0) goto Lc7
            goto Ldd
        Lc7:
            java.lang.String r2 = "LynxUIOwner"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Led
            java.lang.String r0 = "createUI got null ui for tag:"
            r1.append(r0)     // Catch: java.lang.Throwable -> Led
            r1.append(r9)     // Catch: java.lang.Throwable -> Led
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Led
            com.lynx.tasm.base.LLog.e(r2, r0)     // Catch: java.lang.Throwable -> Led
            goto Lec
        Ldd:
            r7.reportStatistic(r9)     // Catch: java.lang.Throwable -> Led
            r7.updateComponentIdToUiIdMapIfNeeded(r8, r9, r5)     // Catch: java.lang.Throwable -> Led
            java.util.HashMap<java.lang.Integer, com.lynx.tasm.behavior.ui.LynxBaseUI> r1 = r7.mUIHolder     // Catch: java.lang.Throwable -> Led
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> Led
            r1.put(r0, r2)     // Catch: java.lang.Throwable -> Led
        Lec:
            throw r3     // Catch: java.lang.Throwable -> Led
        Led:
            r0 = move-exception
            monitor-exit(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.LynxUIOwner.createViewInternal(int, java.lang.String, com.lynx.tasm.behavior.StylesDiffMap, java.util.Map, boolean, int, java.util.Map):void");
    }

    public void createView(int i, String str, ReadableMap readableMap, ReadableMapBuffer readableMapBuffer, ReadableArray readableArray, boolean z, int i2, ReadableArray readableArray2) {
        StylesDiffMap stylesDiffMap;
        if (readableMap != null) {
            stylesDiffMap = new StylesDiffMap(readableMap, readableMapBuffer);
        } else {
            stylesDiffMap = null;
        }
        createViewInternal(i, str, stylesDiffMap, EventsListener.convertEventListeners(readableArray), z, i2, GestureDetector.convertGestureDetectors(readableArray2));
    }

    public Runnable createViewAsyncRunnable(final int i, final String str, final ReadableMap readableMap, final ReadableMapBuffer readableMapBuffer, final ReadableArray readableArray, final boolean z, final int i2, final ReadableArray readableArray2) {
        StylesDiffMap stylesDiffMap;
        reportCreateViewConfig(i, str, true);
        String strRelease = null;
        if (readableMap != null) {
            stylesDiffMap = new StylesDiffMap(readableMap, readableMapBuffer);
        } else {
            stylesDiffMap = null;
        }
        Map<String, EventsListener> mapConvertEventListeners = EventsListener.convertEventListeners(readableArray);
        Map<Integer, GestureDetector> mapConvertGestureDetectors = GestureDetector.convertGestureDetectors(readableArray2);
        try {
            if (TraceEvent.isTracingStarted()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("UIOwner.createAsyncViewRunnable.");
                sb.append(str);
                strRelease = StringBuilderCache.release(sb);
                TraceEvent.beginSection(strRelease);
            }
            LynxBaseUI lynxBaseUICreateViewInterval = createViewInterval(i, str, mapConvertEventListeners, z, i2, mapConvertGestureDetectors);
            final LynxBaseUI[] lynxBaseUIArr = {lynxBaseUICreateViewInterval};
            final UIShadowProxy uIShadowProxyConsumeInitialPropsInterval = consumeInitialPropsInterval(lynxBaseUICreateViewInterval, stylesDiffMap);
            if (TraceEvent.isTracingStarted()) {
                TraceEvent.endSection(strRelease);
            }
            reportCreateAsyncSuccessEvent(i, str, true, 2);
            final StylesDiffMap stylesDiffMap2 = stylesDiffMap;
            return new Runnable() { // from class: com.lynx.tasm.behavior.LynxUIOwner.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    String strRelease2;
                    if (TraceEvent.isTracingStarted()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("UIOwner.AfterCreateAsyncViewRunnable.");
                        sb2.append(str);
                        strRelease2 = StringBuilderCache.release(sb2);
                        TraceEvent.beginSection(strRelease2);
                    } else {
                        strRelease2 = null;
                    }
                    LynxBaseUI[] lynxBaseUIArr2 = lynxBaseUIArr;
                    lynxBaseUIArr2[0] = LynxUIOwner.this.afterConsumeInitialProps(lynxBaseUIArr2[0], uIShadowProxyConsumeInitialPropsInterval, stylesDiffMap2);
                    LynxUIOwner.this.reportStatistic(str);
                    LynxUIOwner.this.updateComponentIdToUiIdMapIfNeeded(i, str, stylesDiffMap2);
                    LynxUIOwner.this.mUIHolder.put(Integer.valueOf(i), lynxBaseUIArr[0]);
                    if (TraceEvent.isTracingStarted()) {
                        TraceEvent.endSection(strRelease2);
                    }
                }
            };
        } catch (Throwable th) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("createViewAsync failed, tagName:");
            sb2.append(str);
            sb2.append(", error:");
            sb2.append(th);
            String strRelease2 = StringBuilderCache.release(sb2);
            LLog.e("LynxUIOwner", strRelease2);
            final Exception exc = new Exception(strRelease2);
            exc.setStackTrace(th.getStackTrace());
            UIThreadUtils.runOnUiThread(new Runnable() { // from class: com.lynx.tasm.behavior.LynxUIOwner.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    LynxUIOwner.this.mContext.handleException(exc);
                }
            });
            Runnable runnable = new Runnable() { // from class: com.lynx.tasm.behavior.LynxUIOwner.4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    LynxUIOwner.this.createView(i, str, readableMap, readableMapBuffer, readableArray, z, i2, readableArray2);
                }
            };
            reportCreateAsyncSuccessEvent(i, str, false, 3);
            return runnable;
        }
    }

    public void updateLayout(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, Rect rect, float[] fArr, float f, int i18) {
        LynxBaseUI child;
        String strRelease;
        int i19;
        LynxUI lynxUI;
        LynxBaseUI child2;
        LynxBaseUI lynxBaseUI = this.mUIHolder.get(Integer.valueOf(i));
        if (lynxBaseUI == null) {
            LynxError lynxError = new LynxError(60301, "Can't find ui tag");
            lynxError.addCustomInfo("node_index", Integer.toString(i18));
            this.mContext.handleLynxError(lynxError);
            return;
        }
        boolean z = lynxBaseUI instanceof UIShadowProxy;
        if (z) {
            child = ((UIShadowProxy) lynxBaseUI).getChild();
        } else {
            child = lynxBaseUI;
        }
        child.updateLayoutSize(i4, i5);
        if (lynxBaseUI.getLayoutAnimator() != null) {
            lynxBaseUI.getLayoutAnimator().updateLatestLayoutInfo(i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, rect);
        }
        TransitionAnimationManager transitionAnimator = lynxBaseUI.getTransitionAnimator();
        if (TraceEvent.isTracingStarted()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UIOwner.updateLayout.");
            sb.append(lynxBaseUI.getTagName());
            strRelease = StringBuilderCache.release(sb);
            TraceEvent.beginSection(strRelease);
        } else {
            strRelease = null;
        }
        if (transitionAnimator != null && transitionAnimator.containLayoutTransition() && !this.mIsFirstLayout && !lynxBaseUI.isFirstAnimatedReady()) {
            if (z) {
                child2 = ((UIShadowProxy) lynxBaseUI).getChild();
            } else {
                child2 = lynxBaseUI;
            }
            transitionAnimator.applyLayoutTransition(child2, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, rect);
            this.mUIBody.invalidate();
        } else if (lynxBaseUI.enableLayoutAnimation() && !this.mIsFirstLayout && (i != (i19 = this.mRootSign) || (i == i19 && this.mIsRootLayoutAnimationRunning))) {
            LayoutAnimationManager layoutAnimator = lynxBaseUI.getLayoutAnimator();
            if (z) {
                lynxUI = (LynxUI) ((UIShadowProxy) lynxBaseUI).getChild();
            } else {
                lynxUI = (LynxUI) lynxBaseUI;
            }
            layoutAnimator.applyLayoutUpdate(lynxUI, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, rect);
            this.mUIBody.invalidate();
        } else {
            lynxBaseUI.updateLayout(i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, rect);
        }
        lynxBaseUI.updateSticky(fArr);
        lynxBaseUI.updateMaxHeight(f);
        insertA11yMutationEvent(3, lynxBaseUI);
        if (TraceEvent.isTracingStarted()) {
            TraceEvent.endSection(strRelease);
        }
    }
}
