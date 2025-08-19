package com.ss.ugc.android.davinciresource.jni;

/* loaded from: classes50.dex */
public class BeautyVimoResourceProtocol extends DAVResourceProtocol {
    public transient long swigCPtr;

    @Override // com.ss.ugc.android.davinciresource.jni.DAVResourceProtocol
    public void finalize() {
        delete();
    }

    public static String PARAM_VIMO_ID() {
        return DavinciResourceJniJNI.BeautyVimoResourceProtocol_PARAM_VIMO_ID();
    }

    public static String PLATFORM_STRING() {
        return DavinciResourceJniJNI.BeautyVimoResourceProtocol_PLATFORM_STRING();
    }

    @Override // com.ss.ugc.android.davinciresource.jni.DAVResourceProtocol
    public String getSourceFrom() {
        return DavinciResourceJniJNI.BeautyVimoResourceProtocol_getSourceFrom(this.swigCPtr, this);
    }

    @Override // com.ss.ugc.android.davinciresource.jni.DAVResourceProtocol
    public MapStringString getParameters() {
        return new MapStringString(DavinciResourceJniJNI.BeautyVimoResourceProtocol_getParameters(this.swigCPtr, this), true);
    }

    @Override // com.ss.ugc.android.davinciresource.jni.DAVResourceProtocol
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                DavinciResourceJniJNI.delete_BeautyVimoResourceProtocol(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long getCPtr(BeautyVimoResourceProtocol beautyVimoResourceProtocol) {
        if (beautyVimoResourceProtocol == null) {
            return 0L;
        }
        return beautyVimoResourceProtocol.swigCPtr;
    }

    public static boolean isBeautyVimoResource(String str) {
        return DavinciResourceJniJNI.BeautyVimoResourceProtocol_isBeautyVimoResource(str);
    }

    public BeautyVimoResourceProtocol(String str) {
        this(DavinciResourceJniJNI.new_BeautyVimoResourceProtocol(str), true);
    }

    public static long swigRelease(BeautyVimoResourceProtocol beautyVimoResourceProtocol) {
        if (beautyVimoResourceProtocol != null) {
            if (beautyVimoResourceProtocol.swigCMemOwn) {
                long j = beautyVimoResourceProtocol.swigCPtr;
                beautyVimoResourceProtocol.swigCMemOwn = false;
                beautyVimoResourceProtocol.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    public BeautyVimoResourceProtocol(long j, boolean z) {
        super(DavinciResourceJniJNI.BeautyVimoResourceProtocol_SWIGUpcast(j), z);
        this.swigCPtr = j;
    }
}
