package com.bytedance.ies.cutsameconsumer.templatemodel;

/* loaded from: classes19.dex */
public class TemplateModel {
    public long LIZ;
    public boolean LIZIZ;

    public static native CanvasConfig getCanvasConfigNative(long j);

    public static native long getCreateTimeNative(long j);

    public static native long getDurationNative(long j);

    public static native String getIdNative(long j);

    public static native String getNameNative(long j);

    public static native String getNewVersionNative(long j);

    public static native long getUpdateTimeNative(long j);

    public static native long getVersionNative(long j);

    public static native String getWorkspaceNative(long j);

    public static native TemplateModel[] listFromJson(String str);

    public static native String listToJson(TemplateModel[] templateModelArr);

    public static native long nativeCopyHandler(long j);

    public static native long nativeCreate();

    public static native void nativeRelease(long j);

    public static native void setCanvasConfigNative(long j, CanvasConfig canvasConfig);

    public static native void setCreateTimeNative(long j, long j2);

    public static native void setDurationNative(long j, long j2);

    public static native void setIdNative(long j, String str);

    public static native void setNameNative(long j, String str);

    public static native void setNewVersionNative(long j, String str);

    public static native void setUpdateTimeNative(long j, long j2);

    public static native void setVersionNative(long j, long j2);

    public static native void setWorkspaceNative(long j, String str);

    public native void fromJson(long j, String str);

    public native String toJson(long j);

    public long getHandler() {
        return this.LIZ;
    }

    public TemplateModel() {
        this.LIZ = nativeCreate();
    }

    public final CanvasConfig LIZ() {
        if (!this.LIZIZ) {
            long j = this.LIZ;
            if (j != 0) {
                return getCanvasConfigNative(j);
            }
        }
        throw new IllegalStateException("TemplateModel is dead object");
    }

    public final void finalize() throws Throwable {
        if (!this.LIZIZ) {
            long j = this.LIZ;
            if (j != 0) {
                nativeRelease(j);
            }
        }
        this.LIZIZ = true;
        this.LIZ = 0L;
        super.finalize();
    }

    public TemplateModel(long j) {
        if (j <= 0) {
            return;
        }
        this.LIZ = nativeCopyHandler(j);
    }
}
