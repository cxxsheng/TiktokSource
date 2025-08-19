package com.bytedance.unisus.uniservice.worker;

import kotlin.jvm.JvmStatic;
import kotlin.text.Charsets;

/* loaded from: classes49.dex */
public final class UnisusVMWorkerService {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final IWorkerInspectorBridge createWorkerSession(int i, String str, long j) {
        return Companion.createWorkerSession(i, str, j);
    }

    @JvmStatic
    public static final void disposeWorkerSession(int i, IWorkerInspectorBridge iWorkerInspectorBridge) {
        Companion.disposeWorkerSession(i, iWorkerInspectorBridge);
    }

    @JvmStatic
    public static final void sendResponse(int i, byte[] bArr, IWorkerInspectorBridge iWorkerInspectorBridge) {
        Companion.sendResponse(i, bArr, iWorkerInspectorBridge);
    }

    public static final class Companion {
        @JvmStatic
        public final void disposeWorkerSession(int i, IWorkerInspectorBridge iWorkerInspectorBridge) {
            iWorkerInspectorBridge.onWorkerInspectorDisposed();
        }

        @JvmStatic
        public final IWorkerInspectorBridge createWorkerSession(int i, String str, long j) {
            return new HDTInspectorBridge(j, i, str, new UnisusWorkerDispatchCallback());
        }

        @JvmStatic
        public final void sendResponse(int i, byte[] bArr, IWorkerInspectorBridge iWorkerInspectorBridge) {
            iWorkerInspectorBridge.sendResponse(new String(bArr, Charsets.UTF_8));
        }
    }
}
