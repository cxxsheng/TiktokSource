package com.bytedance.skity.graphics;

import X.C0XB3;
import X.C848520XAh;
import X.InterfaceC1280150jJC;
import com.bytedance.skity.gc.NativeObjectCollector;
import kotlin.jvm.JvmStatic;

/* loaded from: classes14.dex */
public final class PictureRecorder implements InterfaceC1280150jJC {
    public static final C0XB3 Companion = new Object() { // from class: X.0XB3
    };
    public Canvas canvas;
    public final long nativePtr;
    public boolean recording;

    private final native long nativeBeginRecording(long j);

    @JvmStatic
    public static final native long nativeCreate();

    private final native long nativeEndRecording(long j);

    public void markInvalid() {
    }

    @Override // X.InterfaceC1280150jJC
    public long getNativePtr() {
        return this.nativePtr;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0XB3] */
    static {
        int i = C848520XAh.LIZ;
    }

    public PictureRecorder() {
        Companion.getClass();
        this.nativePtr = nativeCreate();
        NativeObjectCollector.INSTANCE.registerNativeObject(this);
    }

    public final Canvas beginRecording() {
        if (this.recording) {
            return null;
        }
        long jNativeBeginRecording = nativeBeginRecording(getNativePtr());
        if (jNativeBeginRecording == 0) {
            return null;
        }
        Canvas canvas = new Canvas(jNativeBeginRecording);
        this.canvas = canvas;
        this.recording = true;
        return canvas;
    }

    public final Picture endRecording() {
        if (!this.recording) {
            return null;
        }
        this.recording = false;
        Canvas canvas = this.canvas;
        if (canvas != null) {
            canvas.markInvalid();
        }
        this.canvas = null;
        long jNativeEndRecording = nativeEndRecording(getNativePtr());
        if (jNativeEndRecording == 0) {
            return null;
        }
        return new Picture(jNativeEndRecording);
    }
}
