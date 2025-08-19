package com.bytedance.common.jato.view.dump;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.util.Pools;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.view.ViewInfo;
import com.bytedance.common.jato.view.ViewInfoListener;
import com.bytedance.common.jato.view.ViewInfoManager;
import com.bytedance.common.jato.view.ViewState;
import com.bytedance.common.jato.view.ViewUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import java.io.File;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public class RenderInfoDump {
    public static final String VERSION = "version";
    public static RenderInfoDump instance = null;
    public static float sRefreshRate = -1.0f;
    public static ViewTypeEnum[] sViewTypes = ViewTypeEnum.values();
    public volatile boolean isStarted;
    public TypeGetter typeGetter;
    public final AtomicInteger uniqueId = new AtomicInteger();
    public final Pools.Pool<ByteBuffer> bufferPool = new Pools.SynchronizedPool(10);
    public final Rect tmpRect = new Rect();
    public final AtomicLong mLastHistoryCheckTime = new AtomicLong(0);
    public final ViewInfoListener<ViewInfo> viewInfoListener = new ViewInfoListener<ViewInfo>() { // from class: com.bytedance.common.jato.view.dump.RenderInfoDump.1
        @Override // com.bytedance.common.jato.view.ViewInfoListener
        public void onViewDestroy(ViewInfo viewInfo) {
            RenderInfoDump.this.checkNativeHistoryList(false);
            RenderInfoDump.this.dumpViewDestroyed(viewInfo);
        }

        @Override // com.bytedance.common.jato.view.ViewInfoListener
        public void onViewAttached(View view, ViewInfo viewInfo) {
            RenderInfoDump.this.checkNativeHistoryList(false);
            RenderInfoDump.this.dumpViewAttached(view, viewInfo);
        }

        @Override // com.bytedance.common.jato.view.ViewInfoListener
        public void onViewCreated(View view, ViewInfo viewInfo) {
            RenderInfoDump.this.checkNativeHistoryList(false);
            RenderInfoDump.this.dumpViewCreated(view, viewInfo);
        }

        @Override // com.bytedance.common.jato.view.ViewInfoListener
        public void onViewDetached(View view, ViewInfo viewInfo) {
            RenderInfoDump.this.checkNativeHistoryList(false);
            RenderInfoDump.this.dumpViewDetached(view, viewInfo);
        }
    };

    public interface TypeGetter {
        int getType(View view, ViewInfo viewInfo);
    }

    public static native boolean nativeDump(long j, int i, long j2, ByteBuffer byteBuffer, int i2);

    public static native boolean nativeDumpFast(long j, int i, long j2);

    public static native boolean nativeDumpFastFloat(long j, int i, long j2, float f);

    public static native boolean nativeDumpFastInt(long j, int i, long j2, int i2);

    public static native boolean nativeDumpFastLong(long j, int i, long j2, long j3);

    public static native boolean nativeDumpFastLongInt(long j, int i, long j2, long j3, int i2);

    public static native boolean nativeDumpFastRect(long j, int i, long j2, int i2, int i3, int i4, int i5);

    public static native ByteBuffer nativeGetChangedList();

    public static native short nativeGetStringIndex(String str);

    public static native void nativeReleaseByteBuffer(long j);

    public static native void nativeSetFrameInterval(long j);

    public static native boolean nativeStartDump(String str, ByteBuffer byteBuffer, int i, int i2);

    public static native ByteBuffer nativeStopDump();

    private void checkHistoryAttachedView() {
        ViewInfoManager.getInstance().statistics(new ViewInfoManager.ViewInfoStatistics() { // from class: com.bytedance.common.jato.view.dump.RenderInfoDump.2
            @Override // com.bytedance.common.jato.view.ViewInfoManager.ViewInfoStatistics
            public void onViewInfo(ViewInfo viewInfo) {
                View view;
                ViewState state = viewInfo.getState();
                ViewState viewState = ViewState.Attached;
                if (state != viewState || (view = viewInfo.getView()) == null) {
                    return;
                }
                RenderInfoDump.this.dumpViewHistory(view, viewInfo, viewState);
            }
        });
    }

    public static long getFrameInterval() throws NoSuchMethodException, SecurityException {
        init();
        return (long) (1.0E9f / sRefreshRate);
    }

    public static RenderInfoDump getInstance() {
        if (instance == null) {
            synchronized (RenderInfoDump.class) {
                if (instance == null) {
                    instance = new RenderInfoDump();
                }
            }
        }
        return instance;
    }

    public ByteBuffer acquireByteBuffer() {
        ByteBuffer byteBufferAcquire = this.bufferPool.acquire();
        if (byteBufferAcquire == null) {
            byteBufferAcquire = ByteBuffer.allocateDirect(4096);
            byteBufferAcquire.order(ByteOrder.nativeOrder());
        }
        byteBufferAcquire.clear();
        return byteBufferAcquire;
    }

    public static boolean init() throws NoSuchMethodException, SecurityException {
        if (sRefreshRate > 0.0f) {
            return true;
        }
        try {
            Method method = Choreographer.class.getMethod("getRefreshRate", new Class[0]);
            method.setAccessible(true);
            sRefreshRate = ((Float) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[0])).floatValue();
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.v.dum3.RenderInfoDump", "in", "java/lang/Exception", ProfileManager.VERSION);
            sRefreshRate = 60.0f;
            return false;
        }
    }

    public void setTypeGetter(TypeGetter typeGetter) {
        this.typeGetter = typeGetter;
    }

    public void stopDump(int i) {
        stopDump(i, null);
    }

    public short getStringIndex(String str) {
        if (str == null) {
            return (short) 0;
        }
        return nativeGetStringIndex(str);
    }

    public void releaseByteBuffer(ByteBuffer byteBuffer) {
        byteBuffer.clear();
        this.bufferPool.release(byteBuffer);
    }

    public static int getViewType(View view) {
        for (ViewTypeEnum viewTypeEnum : sViewTypes) {
            if (viewTypeEnum.type.isInstance(view)) {
                return viewTypeEnum.index;
            }
        }
        return 0;
    }

    public void dumpViewDestroyed(ViewInfo viewInfo) {
        if (this.isStarted && nativeDumpFast(viewInfo.getPtr(), RenderLifeType.destroyView.index(), viewInfo.getDetachedTime())) {
            dumpViewLifeHistory(null, viewInfo);
        }
    }

    public void checkNativeHistoryList(boolean z) {
        long j;
        if (!z) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            do {
                j = this.mLastHistoryCheckTime.get();
                if (jCurrentTimeMillis - j < 2000) {
                    return;
                }
            } while (!this.mLastHistoryCheckTime.compareAndSet(j, jCurrentTimeMillis));
        }
        ByteBuffer byteBufferNativeGetChangedList = nativeGetChangedList();
        if (byteBufferNativeGetChangedList == null) {
            return;
        }
        byteBufferNativeGetChangedList.order(ByteOrder.nativeOrder());
        long j2 = byteBufferNativeGetChangedList.getLong();
        int i = byteBufferNativeGetChangedList.getInt();
        for (int i2 = 0; i2 < i; i2++) {
            ViewInfo viewInfo = ViewInfoManager.getInstance().getViewInfo(null, byteBufferNativeGetChangedList.getLong());
            if (viewInfo != null) {
                View view = viewInfo.getView();
                if (view != null) {
                    dumpViewHistory(view, viewInfo, viewInfo.getState());
                } else {
                    dumpViewLifeHistory(null, viewInfo);
                }
            }
        }
        nativeReleaseByteBuffer(j2);
    }

    public int startDump(File file, JSONObject jSONObject) {
        return startDump(file, jSONObject, 1);
    }

    public void dumpViewDetached(View view, ViewInfo viewInfo) {
        long renderNodePtr;
        if (view != null && (view.getParent() instanceof ViewGroup)) {
            renderNodePtr = ViewUtils.getRenderNodePtr((View) view.getParent());
        } else {
            renderNodePtr = 0;
        }
        if (nativeDumpFastLong(viewInfo.getPtr(), RenderLifeType.detachedFromWindow.index(), viewInfo.getDetachedTime(), renderNodePtr) && view != null) {
            dumpViewHistory(view, viewInfo, ViewState.Attached);
        }
    }

    public void dumpViewLifeHistory(View view, ViewInfo viewInfo) {
        if (!this.isStarted) {
            return;
        }
        ViewState state = viewInfo.getState();
        dumpViewCreated(view, viewInfo);
        ViewState viewState = ViewState.Attached;
        if (viewState.notGreaterThan(viewInfo.getState()) && (state == null || !viewState.lessThan(state))) {
            dumpViewAttached(view, viewInfo);
        }
        ViewState viewState2 = ViewState.Detached;
        if (viewState2.notGreaterThan(viewInfo.getState())) {
            if (state == null || !viewState2.lessThan(state)) {
                dumpViewDetached(view, viewInfo);
            }
        }
    }

    public void dumpViewAttached(View view, ViewInfo viewInfo) {
        long renderNodePtr;
        int i;
        if (view != null && (view.getParent() instanceof ViewGroup)) {
            renderNodePtr = ViewUtils.getRenderNodePtr((View) view.getParent());
        } else {
            renderNodePtr = 0;
        }
        if (viewInfo.isFirstAttached() && !viewInfo.hasFlag(LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP)) {
            i = 1;
        } else {
            i = 0;
        }
        if (i != 0) {
            viewInfo.setFlag(LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
        }
        if (nativeDumpFastLongInt(viewInfo.getPtr(), RenderLifeType.attachedToWindow.index(), viewInfo.getAttachedTime(), renderNodePtr, i) && view != null) {
            dumpViewHistory(view, viewInfo, ViewState.Created);
        }
    }

    public boolean stopDump(int i, RenderMetricsListener renderMetricsListener) {
        if (i != this.uniqueId.get()) {
            return false;
        }
        synchronized (this) {
            if (!this.isStarted) {
                return false;
            }
            this.isStarted = false;
            this.uniqueId.incrementAndGet();
            ViewInfoManager.getInstance().removeInfoListener(this.viewInfoListener);
            checkNativeHistoryList(true);
            ByteBuffer byteBufferNativeStopDump = nativeStopDump();
            if (byteBufferNativeStopDump != null) {
                byteBufferNativeStopDump.order(ByteOrder.nativeOrder());
                long j = byteBufferNativeStopDump.getLong();
                if (renderMetricsListener != null) {
                    int i2 = byteBufferNativeStopDump.getInt();
                    for (int i3 = 0; i3 < i2; i3++) {
                        renderMetricsListener.onRenderMetrics(byteBufferNativeStopDump.getInt(), RenderMetrics.obtain(byteBufferNativeStopDump));
                    }
                }
                nativeReleaseByteBuffer(j);
            }
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void dumpViewCreated(android.view.View r16, com.bytedance.common.jato.view.ViewInfo r17) {
        /*
            r15 = this;
            boolean r0 = r15.isStarted
            if (r0 != 0) goto L5
            return
        L5:
            r3 = r17
            java.lang.String r0 = r3.getName()
            short r10 = r15.getStringIndex(r0)
            java.lang.String r0 = r3.getScene()
            short r9 = r15.getStringIndex(r0)
            java.lang.String r0 = r3.getThreadName()
            short r8 = r15.getStringIndex(r0)
            java.lang.String r0 = r3.getActivity()
            short r2 = r15.getStringIndex(r0)
            int r7 = r3.getId()
            com.bytedance.common.jato.view.InflateInfo r1 = r3.getInflateInfo()
            long r11 = r3.getCreateTime()
            r5 = 0
            if (r1 == 0) goto Lb6
            int r4 = r1.getId()
            com.bytedance.common.jato.view.ViewInfo r0 = r1.getFirstViewInfo()
            if (r0 != r3) goto Lb7
            long r11 = r1.getStart()
            long r0 = r1.getEnd()
        L49:
            java.nio.ByteBuffer r13 = r15.acquireByteBuffer()
            r13.putShort(r10)
            r13.putShort(r9)
            r13.putShort(r8)
            r13.putShort(r2)
            int r2 = r3.getThreadId()
            r13.putInt(r2)
            r13.putInt(r4)
            r13.putInt(r7)
            com.bytedance.common.jato.view.dump.RenderInfoDump$TypeGetter r2 = r15.typeGetter
            r4 = r16
            if (r2 == 0) goto Lae
            int r2 = r2.getType(r4, r3)
            r13.putInt(r2)
        L73:
            r13.flip()
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 == 0) goto L9c
            long r8 = r3.getPtr()
            com.bytedance.common.jato.view.dump.RenderLifeType r2 = com.bytedance.common.jato.view.dump.RenderLifeType.createStart
            int r10 = r2.index()
            int r14 = r13.limit()
            nativeDump(r8, r10, r11, r13, r14)
            long r3 = r3.getPtr()
            com.bytedance.common.jato.view.dump.RenderLifeType r2 = com.bytedance.common.jato.view.dump.RenderLifeType.createEnd
            int r2 = r2.index()
            nativeDumpFast(r3, r2, r0)
        L98:
            r15.releaseByteBuffer(r13)
            return
        L9c:
            long r8 = r3.getPtr()
            com.bytedance.common.jato.view.dump.RenderLifeType r0 = com.bytedance.common.jato.view.dump.RenderLifeType.createView
            int r10 = r0.index()
            int r14 = r13.limit()
            nativeDump(r8, r10, r11, r13, r14)
            goto L98
        Lae:
            int r2 = getViewType(r4)
            r13.putInt(r2)
            goto L73
        Lb6:
            r4 = 0
        Lb7:
            r0 = 0
            goto L49
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.common.jato.view.dump.RenderInfoDump.dumpViewCreated(android.view.View, com.bytedance.common.jato.view.ViewInfo):void");
    }

    public int startDump(File file, ByteBuffer byteBuffer, int i) {
        return startDump(file, byteBuffer, i, 1);
    }

    public int startDump(File file, JSONObject jSONObject, int i) {
        ByteBuffer byteBufferAcquireByteBuffer = acquireByteBuffer();
        byteBufferAcquireByteBuffer.putLong(jSONObject.optLong("app_time"));
        byteBufferAcquireByteBuffer.putLong(jSONObject.optLong("build_time"));
        byteBufferAcquireByteBuffer.putInt(jSONObject.optInt("version"));
        byteBufferAcquireByteBuffer.putShort(getStringIndex(jSONObject.optString(Scene.SCENE_SERVICE, "")));
        byteBufferAcquireByteBuffer.putShort(getStringIndex(jSONObject.optString("activity", "")));
        byteBufferAcquireByteBuffer.putLong(System.currentTimeMillis());
        byteBufferAcquireByteBuffer.putLong(System.nanoTime() / 1000);
        byteBufferAcquireByteBuffer.flip();
        nativeSetFrameInterval(getFrameInterval());
        int iStartDump = startDump(file, byteBufferAcquireByteBuffer, byteBufferAcquireByteBuffer.limit(), i);
        releaseByteBuffer(byteBufferAcquireByteBuffer);
        return iStartDump;
    }

    public void dumpViewHistory(View view, ViewInfo viewInfo, ViewState viewState) {
        if (!this.isStarted) {
            return;
        }
        dumpViewCreated(view, viewInfo);
        if (view.getWidth() > 0 || view.getHeight() > 0) {
            nativeDumpFastRect(viewInfo.getPtr(), RenderLifeType.layoutEnd.index(), 0L, view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
        if (view.getClipToOutline()) {
            nativeDumpFast(viewInfo.getPtr(), RenderOpType.nSetClipToOutline.boolTrue(), 0L);
        }
        if (view.getLayerType() != 0) {
            nativeDumpFastInt(viewInfo.getPtr(), RenderOpType.nSetLayerType.index(), 0L, view.getLayerType());
        }
        int i = Build.VERSION.SDK_INT;
        if (view.getClipBounds(this.tmpRect)) {
            long ptr = viewInfo.getPtr();
            int iIndex = RenderOpType.nSetClipBounds.index();
            Rect rect = this.tmpRect;
            nativeDumpFastRect(ptr, iIndex, 0L, rect.left, rect.top, rect.right, rect.bottom);
        }
        Drawable background = view.getBackground();
        if (i >= 29) {
            if (background != null) {
                if (background.isProjected()) {
                    nativeDumpFast(viewInfo.getPtr(), RenderOpType.nSetProjectBackwards.boolTrue(), 0L);
                }
                nativeDumpFast(viewInfo.getPtr(), RenderOpType.nSetProjectionReceiver.boolTrue(), 0L);
            }
        } else if (background != null) {
            nativeDumpFast(viewInfo.getPtr(), RenderOpType.nSetProjectionReceiver.boolTrue(), 0L);
        }
        if (view.isAttachedToWindow() && !ViewState.Attached.lessThan(viewState)) {
            dumpViewAttached(view, viewInfo);
        }
        ViewState viewState2 = ViewState.Detached;
        if (!viewState2.lessThan(viewState) && viewInfo.getState() == viewState2) {
            dumpViewDetached(view, viewInfo);
        }
        if (1.0f - view.getAlpha() > 1.0E-5f) {
            nativeDumpFastFloat(viewInfo.getPtr(), RenderOpType.nSetAlpha.index(), 0L, view.getAlpha());
        }
        if (i >= 24 && view.getHasOverlappingRendering()) {
            nativeDumpFast(viewInfo.getPtr(), RenderOpType.nSetHasOverlappingRendering.boolTrue(), 0L);
        }
        if (Math.abs(view.getTranslationX()) > 1.0E-5f) {
            nativeDumpFastFloat(viewInfo.getPtr(), RenderOpType.nSetTranslationX.index(), 0L, view.getTranslationX());
        }
        if (Math.abs(view.getTranslationY()) > 1.0E-5f) {
            nativeDumpFastFloat(viewInfo.getPtr(), RenderOpType.nSetTranslationY.index(), 0L, view.getTranslationY());
        }
        if (Math.abs(view.getTranslationZ()) > 1.0E-5f) {
            nativeDumpFastFloat(viewInfo.getPtr(), RenderOpType.nSetTranslationZ.index(), 0L, view.getTranslationZ());
        }
        if (Math.abs(view.getRotation()) > 1.0E-5f) {
            nativeDumpFastFloat(viewInfo.getPtr(), RenderOpType.nSetRotation.index(), 0L, view.getRotation());
        }
        if (Math.abs(view.getRotationX()) > 1.0E-5f) {
            nativeDumpFastFloat(viewInfo.getPtr(), RenderOpType.nSetRotationX.index(), 0L, view.getRotationX());
        }
        if (Math.abs(view.getRotationY()) > 1.0E-5f) {
            nativeDumpFastFloat(viewInfo.getPtr(), RenderOpType.nSetRotationY.index(), 0L, view.getRotationY());
        }
        if (Math.abs(view.getScaleX() - 1.0f) > 1.0E-5f) {
            nativeDumpFastFloat(viewInfo.getPtr(), RenderOpType.nSetScaleX.index(), 0L, view.getScaleX());
        }
        if (Math.abs(view.getScaleY() - 1.0f) > 1.0E-5f) {
            nativeDumpFastFloat(viewInfo.getPtr(), RenderOpType.nSetScaleY.index(), 0L, view.getScaleY());
        }
        if (Math.abs(view.getPivotX() - (view.getWidth() / 2.0f)) > 1.0E-5f) {
            nativeDumpFastFloat(viewInfo.getPtr(), RenderOpType.nSetPivotX.index(), 0L, view.getPivotX());
        }
        if (Math.abs(view.getPivotY() - (view.getHeight() / 2.0f)) > 1.0E-5f) {
            nativeDumpFastFloat(viewInfo.getPtr(), RenderOpType.nSetPivotY.index(), 0L, view.getPivotY());
        }
        if ((view instanceof ViewGroup) && !((ViewGroup) view).getClipChildren()) {
            nativeDumpFast(viewInfo.getPtr(), RenderOpType.nSetClipToBounds.boolFalse(), 0L);
        }
    }

    public int startDump(File file, ByteBuffer byteBuffer, int i, int i2) {
        synchronized (this) {
            if (this.isStarted) {
                return 0;
            }
            this.isStarted = true;
            this.uniqueId.incrementAndGet();
            ViewInfoManager.getInstance().addInfoListener(this.viewInfoListener);
            if (!nativeStartDump(file.getAbsolutePath(), byteBuffer, i, i2)) {
                synchronized (this) {
                    if (!this.isStarted) {
                        return -1;
                    }
                    this.isStarted = false;
                    this.uniqueId.incrementAndGet();
                    return -1;
                }
            }
            checkHistoryAttachedView();
            return this.uniqueId.get();
        }
    }
}
