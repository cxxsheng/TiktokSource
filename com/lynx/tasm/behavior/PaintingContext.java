package com.lynx.tasm.behavior;

import X.InterfaceC2292081Egt;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.WritableArray;
import com.lynx.react.bridge.mapbuffer.ReadableCompactArrayBuffer;
import com.lynx.react.bridge.mapbuffer.ReadableMapBuffer;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.behavior.ui.list.container.UIListContainer;
import com.lynx.tasm.behavior.ui.view.UIComponent;
import com.lynx.tasm.behavior.utils.LynxUIMethodsExecutor;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.gesture.detector.GestureDetector;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* loaded from: classes46.dex */
public final class PaintingContext {
    public boolean mDestroyed;
    public long mNativePaintingContextPtr;
    public ConcurrentHashMap<String, Boolean> mNeedCreateNodeAsyncCache = new ConcurrentHashMap<>();
    public final LynxUIOwner mUIOwner;

    private float[] getScrollDefaultResult(float f, float f2) {
        return new float[]{0.0f, 0.0f, f, f2};
    }

    private native long nativeCreatePaintingContext(Object obj, int i, boolean z);

    public void destroy() {
        this.mDestroyed = true;
    }

    public native void nativeInvokeCallback(long j, int i, WritableArray writableArray);

    public long getNativePaintingContextPtr() {
        return this.mNativePaintingContextPtr;
    }

    public void requestLayout() {
        UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: com.lynx.tasm.behavior.PaintingContext.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (PaintingContext.this.mUIOwner.getRootUI() != null) {
                    PaintingContext.this.mUIOwner.getRootUI().requestLayout();
                }
            }
        });
    }

    /* renamed from: com.lynx.tasm.behavior.PaintingContext$3, reason: invalid class name */
    public class AnonymousClass3 implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ int val$callback;
        public final /* synthetic */ long val$context;
        public final /* synthetic */ String val$method;
        public final /* synthetic */ ReadableMap val$params;
        public final /* synthetic */ int val$sign;

        @Override // java.lang.Runnable
        public void run() {
            LynxBaseUI node = PaintingContext.this.mUIOwner.getNode(this.val$sign);
            if (node != null) {
                LynxUIMethodsExecutor.invokeMethod(node, this.val$method, this.val$params, new Callback() { // from class: X.1Eh0
                    @Override // com.lynx.react.bridge.Callback
                    public final void invoke(Object[] objArr) {
                        this.LIZ.lambda$run$2(objArr);
                    }
                });
            } else {
                lambda$null$1(6, String.format("Worklet: node %d does not have a LynxUI", Integer.valueOf(this.val$sign)));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$run$2(final Object[] objArr) {
            UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: X.1Egw
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$null$1(objArr);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: cb, reason: merged with bridge method [inline-methods] */
        public void lambda$null$1(final Object... objArr) {
            PaintingContext paintingContext = PaintingContext.this;
            if (!paintingContext.mDestroyed && paintingContext.mUIOwner.getContext() != null) {
                LynxContext context = PaintingContext.this.mUIOwner.getContext();
                final long j = this.val$context;
                final int i = this.val$callback;
                context.runOnTasmThread(new Runnable() { // from class: X.1Egv
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$cb$0(j, i, objArr);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$cb$0(long j, int i, Object[] objArr) {
            PaintingContext.this.nativeInvokeCallback(j, i, JavaOnlyArray.of(objArr));
        }

        public AnonymousClass3(long j, int i, int i2, String str, ReadableMap readableMap) {
            this.val$context = j;
            this.val$callback = i;
            this.val$sign = i2;
            this.val$method = str;
            this.val$params = readableMap;
        }
    }

    private void finishTasmOperation(long j) {
        this.mUIOwner.onTasmFinish(j);
    }

    public void updateEventInfo(boolean z) {
        this.mUIOwner.setHasTouchPseudo(z);
    }

    public void validate(int i) {
        this.mUIOwner.validate(i);
    }

    private void updateNodeReadyPatching(int[] iArr) {
        for (int i : iArr) {
            this.mUIOwner.onNodeReady(i);
        }
    }

    private void updateNodeRemovePatching(int[] iArr) {
        for (int i : iArr) {
            this.mUIOwner.onNodeRemoved(i);
        }
    }

    public void updateNodeReloadPatching(int[] iArr) {
        for (int i : iArr) {
            this.mUIOwner.onNodeReload(i);
        }
    }

    public int getTagInfo(String str) {
        boolean z;
        int tagInfo = this.mUIOwner.getTagInfo(str);
        if ((tagInfo & 2) > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return tagInfo & 65535;
        }
        return ((needCreateNodeAsync(str) ? 1 : 0) << 16) | (tagInfo & 65535);
    }

    public void scrollIntoView(int i) {
        LynxBaseUI node = this.mUIOwner.getNode(i);
        if (node == null) {
            return;
        }
        node.scrollIntoView(false, "center", "center", null);
    }

    public void setKeyframes(ReadableMap readableMap) {
        this.mUIOwner.getContext().removeAnimationKeyframe(readableMap.getString("removeKeyframe"));
        this.mUIOwner.getContext().setKeyframes(readableMap.getMap("keyframes"));
    }

    private boolean needCreateNodeAsync(String str) {
        if (this.mNeedCreateNodeAsyncCache.containsKey(str)) {
            return this.mNeedCreateNodeAsyncCache.get(str).booleanValue();
        }
        boolean zBehaviorSupportCreateAsync = false;
        if (LynxEnv.inst().getCreateViewAsync() && this.mUIOwner.getEnableCreateViewAsync()) {
            zBehaviorSupportCreateAsync = this.mUIOwner.behaviorSupportCreateAsync(str);
        }
        this.mNeedCreateNodeAsyncCache.put(str, Boolean.valueOf(zBehaviorSupportCreateAsync));
        return zBehaviorSupportCreateAsync;
    }

    public float[] getBoundingClientOrigin(int i) {
        float[] fArr = {0.0f, 0.0f};
        LynxBaseUI node = this.mUIOwner.getNode(i);
        if (node != null) {
            Rect boundingClientRect = node.getBoundingClientRect();
            fArr[0] = boundingClientRect.left;
            fArr[1] = boundingClientRect.top;
        }
        return fArr;
    }

    public float[] getRectToLynxView(int i) {
        float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f};
        LynxBaseUI node = this.mUIOwner.getNode(i);
        if (node != null) {
            Rect boundingClientRect = node.getBoundingClientRect();
            fArr[0] = boundingClientRect.left;
            fArr[1] = boundingClientRect.top;
            fArr[2] = boundingClientRect.width();
            fArr[3] = boundingClientRect.height();
        }
        return fArr;
    }

    public float[] getRectToWindow(int i) {
        float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f};
        LynxBaseUI node = this.mUIOwner.getNode(i);
        if (node != null) {
            Rect rectToWindow = node.getRectToWindow();
            fArr[0] = rectToWindow.left;
            fArr[1] = rectToWindow.top;
            fArr[2] = rectToWindow.width();
            fArr[3] = rectToWindow.height();
        }
        return fArr;
    }

    public float[] getWindowSize(int i) {
        float[] fArr = new float[2];
        WindowManager windowManager = (WindowManager) this.mUIOwner.getContext().getContext().getSystemService("window");
        if (windowManager == null) {
            return null;
        }
        windowManager.getDefaultDisplay().getRealMetrics(new DisplayMetrics());
        fArr[0] = r2.widthPixels;
        fArr[1] = r2.heightPixels;
        return fArr;
    }

    private void flushUIOperationBatch(ReadableCompactArrayBuffer readableCompactArrayBuffer) {
        if (readableCompactArrayBuffer == null) {
            return;
        }
        Iterator<InterfaceC2292081Egt> it = readableCompactArrayBuffer.iterator();
        while (it.hasNext()) {
            int iLIZ = it.next().LIZ();
            int i = 0;
            switch (iLIZ) {
                case 0:
                    insertNode(it.next().LIZ(), it.next().LIZ(), it.next().LIZ());
                    break;
                case 1:
                    removeNode(it.next().LIZ(), it.next().LIZ());
                    break;
                case 2:
                    destroyNode(it.next().LIZ(), it.next().LIZ());
                    break;
                case 3:
                    int iLIZ2 = it.next().LIZ();
                    int[] iArr = new int[iLIZ2];
                    while (i < iLIZ2) {
                        iArr[i] = it.next().LIZ();
                        i++;
                    }
                    updateNodeReadyPatching(iArr);
                    break;
                case 4:
                    int iLIZ3 = it.next().LIZ();
                    int[] iArr2 = new int[iLIZ3];
                    while (i < iLIZ3) {
                        iArr2[i] = it.next().LIZ();
                        i++;
                    }
                    updateNodeRemovePatching(iArr2);
                    break;
                case 5:
                    int iLIZ4 = it.next().LIZ();
                    int[] iArr3 = new int[iLIZ4];
                    for (int i2 = 0; i2 < iLIZ4; i2++) {
                        iArr3[i2] = it.next().LIZ();
                    }
                    int iLIZ5 = it.next().LIZ();
                    int[] iArr4 = new int[iLIZ5];
                    for (int i3 = 0; i3 < iLIZ5; i3++) {
                        iArr4[i3] = it.next().LIZ();
                    }
                    int iLIZ6 = it.next().LIZ();
                    float[] fArr = new float[iLIZ6];
                    for (int i4 = 0; i4 < iLIZ6; i4++) {
                        fArr[i4] = (float) it.next().LIZJ();
                    }
                    int iLIZ7 = it.next().LIZ();
                    float[] fArr2 = new float[iLIZ7];
                    for (int i5 = 0; i5 < iLIZ7; i5++) {
                        fArr2[i5] = (float) it.next().LIZJ();
                    }
                    int iLIZ8 = it.next().LIZ();
                    int[] iArr5 = new int[iLIZ8];
                    while (i < iLIZ8) {
                        iArr5[i] = it.next().LIZ();
                        i++;
                    }
                    UpdateLayoutPatching(iArr3, iArr4, fArr, fArr2, iArr5);
                    break;
                case 6:
                    finishTasmOperation(it.next().LIZIZ());
                    break;
                case 7:
                    FinishLayoutOperation(it.next().LIZ(), it.next().LIZIZ(), true);
                    break;
                default:
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("flushUIOperationBatch with unknown UIOperationType: ");
                    sb.append(iLIZ);
                    LLog.e("lynx_PaintingContext", StringBuilderCache.release(sb));
                    return;
            }
        }
    }

    public void destroyNode(int i, int i2) {
        this.mUIOwner.destroy(i, i2);
    }

    public void listCellAppear(int i, String str) {
        this.mUIOwner.listCellAppear(i, str);
    }

    public void removeNode(int i, int i2) {
        this.mUIOwner.remove(i, i2);
    }

    public void reuseListNode(int i, String str) {
        this.mUIOwner.reuseListNode(i, str);
    }

    public void updateExtraData(int i, Object obj) {
        this.mUIOwner.updateViewExtraData(i, obj);
    }

    public void updateFlattenStatus(int i, boolean z) {
        this.mUIOwner.updateFlatten(i, z);
    }

    public void updateNodeReadyPatching(int[] iArr, int[] iArr2) {
        updateNodeReadyPatching(iArr);
        updateNodeRemovePatching(iArr2);
    }

    public PaintingContext(LynxUIOwner lynxUIOwner, int i) {
        this.mUIOwner = lynxUIOwner;
        this.mNativePaintingContextPtr = nativeCreatePaintingContext(this, i, lynxUIOwner.isContextFree());
    }

    public void insertListItemNode(int i, int i2) {
        String strRelease;
        if (TraceEvent.isTracingStarted()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PaintingContext.insertListItemNode.");
            sb.append(i);
            sb.append("_");
            sb.append(i2);
            strRelease = StringBuilderCache.release(sb);
            TraceEvent.beginSection(strRelease);
        } else {
            strRelease = null;
        }
        LynxBaseUI node = this.mUIOwner.getNode(i);
        LynxBaseUI node2 = this.mUIOwner.getNode(i2);
        if ((node instanceof UIListContainer) && (node2 instanceof UIComponent)) {
            ((UIListContainer) node).insertListItemNode(node2);
        }
        if (TraceEvent.isTracingStarted()) {
            TraceEvent.endSection(strRelease);
        }
    }

    public void removeListItemNode(int i, int i2) {
        String strRelease;
        if (TraceEvent.isTracingStarted()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PaintingContext.removeListItemNode.");
            sb.append(i);
            sb.append("_");
            sb.append(i2);
            strRelease = StringBuilderCache.release(sb);
            TraceEvent.beginSection(strRelease);
        } else {
            strRelease = null;
        }
        LynxBaseUI node = this.mUIOwner.getNode(i);
        LynxBaseUI node2 = this.mUIOwner.getNode(i2);
        if ((node instanceof UIListContainer) && (node2 instanceof UIComponent)) {
            ((UIGroup) node).removeView(node2);
        }
        if (TraceEvent.isTracingStarted()) {
            TraceEvent.endSection(strRelease);
        }
    }

    public void FinishLayoutOperation(int i, long j, boolean z) {
        this.mUIOwner.onLayoutFinish(i, j);
    }

    public void SetGestureDetectorState(int i, int i2, int i3) {
        this.mUIOwner.setGestureDetectorState(i, i2, i3);
    }

    public void consumeGesture(int i, int i2, ReadableMap readableMap) {
        this.mUIOwner.consumeGesture(i, i2, readableMap);
    }

    public void insertNode(int i, int i2, int i3) {
        this.mUIOwner.insert(i, i2, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$scrollBy$0(int i, float f, float f2) {
        LynxBaseUI node = this.mUIOwner.getNode(i);
        if (node != null) {
            node.scrollBy(f, f2);
        }
    }

    public void listCellDisappear(int i, boolean z, String str) {
        this.mUIOwner.listCellDisappear(i, Boolean.valueOf(z), str);
    }

    public float[] scrollBy(final int i, final float f, final float f2) {
        if (UIThreadUtils.isOnUiThread()) {
            LynxBaseUI node = this.mUIOwner.getNode(i);
            if (node != null) {
                return node.scrollBy(f, f2);
            }
            return getScrollDefaultResult(f, f2);
        }
        UIThreadUtils.runOnUiThread(new Runnable() { // from class: X.1Egu
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$scrollBy$0(i, f, f2);
            }
        });
        return getScrollDefaultResult(f, f2);
    }

    public void updateContentSizeAndOffset(int i, float f, float f2, float f3) {
        LynxBaseUI node = this.mUIOwner.getNode(i);
        if (node instanceof UIListContainer) {
            ((UIListContainer) node).updateContentSizeAndOffset(f, f2, f3);
        }
    }

    public void updateScrollInfo(int i, boolean z, float f, boolean z2) {
        LynxBaseUI node = this.mUIOwner.getNode(i);
        if (node instanceof UIListContainer) {
            ((UIListContainer) node).updateScrollInfo(z, f, z2);
        }
    }

    public void invoke(int i, String str, ReadableMap readableMap, long j, int i2) {
        UIThreadUtils.runOnUiThreadImmediately(new AnonymousClass3(j, i2, i, str, readableMap));
    }

    public void UpdateLayoutPatching(int[] iArr, int[] iArr2, float[] fArr, float[] fArr2, int[] iArr3) {
        Rect rect;
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = i3 * 19;
            float[] fArr3 = null;
            if (iArr2[i4 + 16] != 0) {
                int i5 = i * 4;
                rect = new Rect((int) fArr[i5], (int) fArr[i5 + 1], (int) fArr[i5 + 2], (int) fArr[i5 + 3]);
                i++;
            } else {
                rect = null;
            }
            if (iArr2[i4 + 17] != 0) {
                int i6 = i2 * 4;
                fArr3 = new float[]{fArr2[i6], fArr2[i6 + 1], fArr2[i6 + 2], fArr2[i6 + 3]};
                i2++;
            }
            setLayoutData(iArr[i3], iArr2[i4], iArr2[i4 + 1], iArr2[i4 + 2], iArr2[i4 + 3], iArr2[i4 + 4], iArr2[i4 + 5], iArr2[i4 + 6], iArr2[i4 + 7], iArr2[i4 + 8], iArr2[i4 + 9], iArr2[i4 + 10], iArr2[i4 + 11], iArr2[i4 + 12], iArr2[i4 + 13], iArr2[i4 + 14], iArr2[i4 + 15], rect, fArr3, iArr2[i4 + 18], iArr3[i3]);
        }
    }

    public void updateProps(int i, boolean z, ReadableMap readableMap, ReadableMapBuffer readableMapBuffer, ReadableArray readableArray, ReadableArray readableArray2) {
        StylesDiffMap stylesDiffMap;
        Map<String, EventsListener> mapConvertEventListeners = EventsListener.convertEventListeners(readableArray);
        Map<Integer, GestureDetector> mapConvertGestureDetectors = GestureDetector.convertGestureDetectors(readableArray2);
        LynxUIOwner lynxUIOwner = this.mUIOwner;
        if (readableMap != null) {
            stylesDiffMap = new StylesDiffMap(readableMap, readableMapBuffer);
        } else {
            stylesDiffMap = null;
        }
        lynxUIOwner.updateProperties(i, z, stylesDiffMap, mapConvertEventListeners, mapConvertGestureDetectors);
    }

    public Future<Runnable> createNodeAsync(int i, String str, ReadableMap readableMap, ReadableMapBuffer readableMapBuffer, ReadableArray readableArray, boolean z, int i2, ReadableArray readableArray2) {
        StylesDiffMap stylesDiffMap;
        if (readableMap != null) {
            stylesDiffMap = new StylesDiffMap(readableMap, readableMapBuffer);
        } else {
            stylesDiffMap = null;
        }
        return this.mUIOwner.createViewAsync(i, str, stylesDiffMap, EventsListener.convertEventListeners(readableArray), z, i2, GestureDetector.convertGestureDetectors(readableArray2));
    }

    public Object createPaintingNodeAsync(int i, String str, ReadableMap readableMap, ReadableMapBuffer readableMapBuffer, ReadableArray readableArray, boolean z, int i2, ReadableArray readableArray2) {
        return this.mUIOwner.createViewAsyncRunnable(i, str, readableMap, readableMapBuffer, readableArray, z, i2, readableArray2);
    }

    public void createPaintingNodeSync(int i, String str, ReadableMap readableMap, ReadableMapBuffer readableMapBuffer, ReadableArray readableArray, boolean z, int i2, ReadableArray readableArray2) {
        this.mUIOwner.createView(i, str, readableMap, readableMapBuffer, readableArray, z, i2, readableArray2);
        this.mUIOwner.reportCreateViewConfig(i, str, false);
    }

    public Object createNode(final int i, final String str, final ReadableMap readableMap, final ReadableMapBuffer readableMapBuffer, final ReadableArray readableArray, final boolean z, final int i2, final ReadableArray readableArray2) {
        if (needCreateNodeAsync(str)) {
            final Future<Runnable> futureCreateNodeAsync = createNodeAsync(i, str, readableMap, readableMapBuffer, readableArray, z, i2, readableArray2);
            return new Runnable() { // from class: com.lynx.tasm.behavior.PaintingContext.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() throws ExecutionException, InterruptedException {
                    PaintingContext.this.executeFuture(futureCreateNodeAsync, i, str, readableMap, readableMapBuffer, readableArray, z, i2, readableArray2);
                    PaintingContext.this.mUIOwner.reportCreateViewConfig(i, str, true);
                }
            };
        }
        return new Runnable() { // from class: com.lynx.tasm.behavior.PaintingContext.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                PaintingContext.this.createPaintingNodeSync(i, str, readableMap, readableMapBuffer, readableArray, z, i2, readableArray2);
            }
        };
    }

    public boolean executeFuture(Future<Runnable> future, int i, String str, ReadableMap readableMap, ReadableMapBuffer readableMapBuffer, ReadableArray readableArray, boolean z, int i2, ReadableArray readableArray2) throws ExecutionException, InterruptedException {
        int i3;
        if (!future.isDone()) {
            i3 = !future.cancel(true) ? 1 : 0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createViewAsync not done, will create on ui thread, tagName:");
            sb.append(str);
            LLog.i("lynx_PaintingContext", StringBuilderCache.release(sb));
        } else {
            try {
                Runnable runnable = future.get();
                i3 = 2;
                if (runnable != null) {
                    runnable.run();
                    this.mUIOwner.reportCreateAsyncSuccessEvent(i, str, true, 2);
                    return true;
                }
            } catch (InterruptedException | ExecutionException e) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("createViewAsync failed, tagName:");
                sb2.append(str);
                sb2.append(", error:");
                sb2.append(e);
                String strRelease = StringBuilderCache.release(sb2);
                LLog.e("lynx_PaintingContext", strRelease);
                this.mUIOwner.getContext().handleException(new Exception(strRelease));
                i3 = 3;
            }
        }
        this.mUIOwner.createView(i, str, readableMap, readableMapBuffer, readableArray, z, i2, readableArray2);
        this.mUIOwner.reportCreateAsyncSuccessEvent(i, str, false, i3);
        return false;
    }

    private void setLayoutData(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, Rect rect, float[] fArr, int i18, int i19) {
        this.mUIOwner.updateLayout(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, rect, fArr, i18, i19);
    }

    public void updateLayout(int i, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float[] fArr, float[] fArr2, float f17, int i2) {
        Rect rect;
        LynxUIOwner lynxUIOwner = this.mUIOwner;
        int i3 = (int) f;
        int i4 = (int) f2;
        int i5 = (int) f3;
        int i6 = (int) f4;
        int i7 = (int) f5;
        int i8 = (int) f6;
        int i9 = (int) f7;
        int i10 = (int) f8;
        int i11 = (int) f9;
        int i12 = (int) f10;
        int i13 = (int) f11;
        int i14 = (int) f12;
        int i15 = (int) f13;
        int i16 = (int) f14;
        int i17 = (int) f15;
        int i18 = (int) f16;
        if (fArr != null) {
            rect = new Rect((int) fArr[0], (int) fArr[1], (int) fArr[2], (int) fArr[3]);
        } else {
            rect = null;
        }
        lynxUIOwner.updateLayout(i, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, i18, rect, fArr2, f17, i2);
    }
}
