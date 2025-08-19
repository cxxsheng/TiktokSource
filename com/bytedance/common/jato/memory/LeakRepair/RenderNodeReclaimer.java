package com.bytedance.common.jato.memory.LeakRepair;

import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.jato.memory.LeakRepair.debug.LeakReporter;
import com.bytedance.common.jato.util.DoubleReflector;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public class RenderNodeReclaimer {
    public static RenderNodeReclaimer sInstance;
    public Field mFld_RenderNode_mNativeRenderNode;
    public Field mFld_View_RenderNode;
    public Method mMth_RecordingCanvas_drawRenderNode;
    public Constructor<RenderNode> mMth_RenderNode_Contructor_nativePtr;
    public Method mMth_RenderNode_isValid;
    public RenderNode mReplaceEmptyNode;
    public long mReplaceEmptyNodeNative;

    public static native boolean nativeInitRenderNodeReclaim(long j, Method method, boolean z);

    static {
        JatoNativeLoader.loadLibrary();
        sInstance = null;
    }

    private boolean isValid() {
        if (this.mReplaceEmptyNodeNative != 0) {
            return true;
        }
        return false;
    }

    public static synchronized RenderNodeReclaimer getInstance() {
        if (sInstance == null) {
            sInstance = new RenderNodeReclaimer();
        }
        return sInstance;
    }

    public RenderNodeReclaimer() throws NoSuchMethodException, SecurityException {
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        long jLongValue = -1;
        try {
            Field field = DoubleReflector.getField(View.class, "mRenderNode");
            this.mFld_View_RenderNode = field;
            field.setAccessible(true);
            Field field2 = DoubleReflector.getField(RenderNode.class, "mNativeRenderNode");
            this.mFld_RenderNode_mNativeRenderNode = field2;
            field2.setAccessible(true);
            Class cls = Long.TYPE;
            Method method = DoubleReflector.getMethod(RenderNode.class, "nIsValid", cls);
            this.mMth_RenderNode_isValid = method;
            method.setAccessible(true);
            Constructor<RenderNode> declaredConstructor = RenderNode.class.getDeclaredConstructor(cls);
            this.mMth_RenderNode_Contructor_nativePtr = declaredConstructor;
            declaredConstructor.setAccessible(true);
            RenderNode renderNode = new RenderNode("ReplaceEmptyNode");
            this.mReplaceEmptyNode = renderNode;
            jLongValue = ((Long) this.mFld_RenderNode_mNativeRenderNode.get(renderNode)).longValue();
            Method method2 = DoubleReflector.getMethod(RecordingCanvas.class, "nDrawRenderNode", cls, cls);
            this.mMth_RecordingCanvas_drawRenderNode = method2;
            method2.setAccessible(true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.mem.LeakRepair.RenderNodeReclaimer", "<i", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (jLongValue != 0 && nativeInitRenderNodeReclaim(jLongValue, this.mMth_RecordingCanvas_drawRenderNode, LeakRepair2.IS_DEBUG)) {
            this.mReplaceEmptyNodeNative = jLongValue;
        }
    }

    private boolean replaceRenderNode(View view) throws IllegalAccessException, IllegalArgumentException {
        if (isValid() && view != null) {
            try {
                this.mFld_View_RenderNode.set(view, this.mMth_RenderNode_Contructor_nativePtr.newInstance(Long.valueOf(this.mReplaceEmptyNodeNative)));
                return true;
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException e) {
                CatcherTrace.reportThrowable(e, "c.b.com.jat5.mem.LeakRepair.RenderNodeReclaimer", "replaceRenderNode", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public int reclaimRenderNodeViewGroup(ViewGroup viewGroup, String str) {
        int iReclaimRenderNode;
        if (!isValid() || viewGroup == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt instanceof ViewGroup) {
                iReclaimRenderNode = reclaimRenderNodeViewGroup((ViewGroup) childAt, str);
            } else {
                iReclaimRenderNode = reclaimRenderNode(childAt, str);
            }
            i += iReclaimRenderNode;
        }
        return i + reclaimRenderNode(viewGroup, str);
    }

    public int reclaimRenderNode(View view, String str) {
        int i = 0;
        if (isValid() && view != null) {
            try {
                long jLongValue = ((Long) this.mFld_RenderNode_mNativeRenderNode.get((RenderNode) this.mFld_View_RenderNode.get(view))).longValue();
                if (replaceRenderNode(view)) {
                    i = 1;
                    if (LeakRepair2.IS_DEBUG) {
                        LeakReporter.ReclaimViewRecord reclaimViewRecord = new LeakReporter.ReclaimViewRecord();
                        reclaimViewRecord.viewName = view.getClass().getName();
                        reclaimViewRecord.viewId = view.getId();
                        reclaimViewRecord.viewHeight = view.getHeight();
                        reclaimViewRecord.viewWidth = view.getWidth();
                        reclaimViewRecord.viewTop = view.getTop();
                        reclaimViewRecord.viewLeft = view.getLeft();
                        reclaimViewRecord.renderNodeNativePtr = jLongValue;
                        reclaimViewRecord.actName = str;
                        ActivityLeakDetector.getInstance().getReporter().addReclaimViewRecord(reclaimViewRecord);
                        return 1;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.jat5.mem.LeakRepair.RenderNodeReclaimer", "reclaimRenderNode", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return i;
    }
}
