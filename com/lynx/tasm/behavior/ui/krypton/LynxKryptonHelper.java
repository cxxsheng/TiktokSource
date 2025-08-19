package com.lynx.tasm.behavior.ui.krypton;

import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.BehaviorRegistry;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes30.dex */
public class LynxKryptonHelper {
    public final BehaviorRegistry mBehaviorRegistry;
    public final LinkedHashMap<Class<?>, Object> mCachedServiceMap = new LinkedHashMap<>();
    public CanvasRuntimeMediator mRuntimeMediator;
    public String mTemporaryDirectory;

    public void deInit() {
        CanvasRuntimeMediator canvasRuntimeMediator = this.mRuntimeMediator;
        if (canvasRuntimeMediator != null) {
            canvasRuntimeMediator.deInit();
        }
    }

    public ICanvasManager getCanvasManager() {
        CanvasRuntimeMediator canvasRuntimeMediator = this.mRuntimeMediator;
        if (canvasRuntimeMediator != null) {
            return canvasRuntimeMediator.getCanvasManager();
        }
        return null;
    }

    public void setupCanvasIfCanvasViewCreated() {
        LLog.i("LynxKryptonHelper", "[Krypton] Setup canvas environment if introduce canvas tag in app.");
        CanvasRuntimeMediator canvasRuntimeMediator = this.mRuntimeMediator;
        if (canvasRuntimeMediator != null) {
            canvasRuntimeMediator.setupCanvasFromUI();
        }
    }

    public void setupCanvasIfEnableCanvas() {
        LLog.i("LynxKryptonHelper", "[Krypton] Setup canvas environment when specify enable_canvas in schema.");
        CanvasRuntimeMediator canvasRuntimeMediator = this.mRuntimeMediator;
        if (canvasRuntimeMediator != null) {
            canvasRuntimeMediator.setupCanvasFromUI();
            this.mRuntimeMediator.registerCanvasBehavior(this.mBehaviorRegistry);
        }
    }

    public LynxKryptonHelper(BehaviorRegistry behaviorRegistry) {
        this.mBehaviorRegistry = behaviorRegistry;
    }

    public void setTemporaryDirectory(String str) {
        this.mTemporaryDirectory = str;
        CanvasRuntimeMediator canvasRuntimeMediator = this.mRuntimeMediator;
        if (canvasRuntimeMediator != null) {
            canvasRuntimeMediator.setTemporaryDirectory(str);
        }
    }

    public void registerCanvasRuntimeMediator(CanvasRuntimeMediator canvasRuntimeMediator) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Krypton] Register new CanvasRuntimeMediator.");
        sb.append(canvasRuntimeMediator);
        LLog.i("LynxKryptonHelper", StringBuilderCache.release(sb));
        this.mRuntimeMediator = canvasRuntimeMediator;
        String str = this.mTemporaryDirectory;
        if (str != null) {
            canvasRuntimeMediator.setTemporaryDirectory(str);
        }
        for (Map.Entry<Class<?>, Object> entry : this.mCachedServiceMap.entrySet()) {
            this.mRuntimeMediator.registerService(entry.getKey(), entry.getValue());
        }
    }

    public void registerService(Class<?> cls, Object obj) {
        if (obj == null) {
            LLog.w("LynxKryptonHelper", "do not support unregister service or register null service");
            return;
        }
        this.mCachedServiceMap.put(cls, obj);
        CanvasRuntimeMediator canvasRuntimeMediator = this.mRuntimeMediator;
        if (canvasRuntimeMediator != null) {
            canvasRuntimeMediator.registerService(cls, obj);
        }
    }
}
