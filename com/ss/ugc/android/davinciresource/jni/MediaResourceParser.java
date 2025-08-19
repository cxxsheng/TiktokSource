package com.ss.ugc.android.davinciresource.jni;

/* loaded from: classes50.dex */
public class MediaResourceParser extends DAVResourceIdParser {
    public transient long swigCPtr;

    @Override // com.ss.ugc.android.davinciresource.jni.DAVResourceIdParser
    public void finalize() {
        delete();
    }

    public String getMediaId() {
        return DavinciResourceJniJNI.MediaResourceParser_mediaId_get(this.swigCPtr, this);
    }

    public String getStoreId() {
        return DavinciResourceJniJNI.MediaResourceParser_storeId_get(this.swigCPtr, this);
    }

    @Override // com.ss.ugc.android.davinciresource.jni.DAVResourceIdParser
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                DavinciResourceJniJNI.delete_MediaResourceParser(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long getCPtr(MediaResourceParser mediaResourceParser) {
        if (mediaResourceParser == null) {
            return 0L;
        }
        return mediaResourceParser.swigCPtr;
    }

    public void setMediaId(String str) {
        DavinciResourceJniJNI.MediaResourceParser_mediaId_set(this.swigCPtr, this, str);
    }

    public void setStoreId(String str) {
        DavinciResourceJniJNI.MediaResourceParser_storeId_set(this.swigCPtr, this, str);
    }

    public MediaResourceParser(String str) {
        this(DavinciResourceJniJNI.new_MediaResourceParser(str), true);
    }

    public static long swigRelease(MediaResourceParser mediaResourceParser) {
        if (mediaResourceParser != null) {
            if (mediaResourceParser.swigCMemOwn) {
                long j = mediaResourceParser.swigCPtr;
                mediaResourceParser.swigCMemOwn = false;
                mediaResourceParser.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    public MediaResourceParser(long j, boolean z) {
        super(DavinciResourceJniJNI.MediaResourceParser_SWIGUpcast(j), z);
        this.swigCPtr = j;
    }
}
