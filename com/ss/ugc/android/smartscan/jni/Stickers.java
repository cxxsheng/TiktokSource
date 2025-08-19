package com.ss.ugc.android.smartscan.jni;

/* loaded from: classes50.dex */
public class Stickers {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public Stickers() {
        this(SmartScanJNI.new_Stickers(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                SmartScanJNI.delete_Stickers(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public ListSticker getStickerList() {
        long jStickers_stickerList_get = SmartScanJNI.Stickers_stickerList_get(this.swigCPtr, this);
        if (jStickers_stickerList_get == 0) {
            return null;
        }
        return new ListSticker(jStickers_stickerList_get, false);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(Stickers stickers) {
        if (stickers == null) {
            return 0L;
        }
        return stickers.swigCPtr;
    }

    public void setStickerList(ListSticker listSticker) {
        SmartScanJNI.Stickers_stickerList_set(this.swigCPtr, this, ListSticker.getCPtr(listSticker), listSticker);
    }

    public Stickers(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
