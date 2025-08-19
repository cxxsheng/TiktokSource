package com.ss.ugc.android.davinciresource.jni;

/* loaded from: classes50.dex */
public class ArtistResourceProtocol extends DAVResourceProtocol {
    public transient long swigCPtr;

    @Override // com.ss.ugc.android.davinciresource.jni.DAVResourceProtocol
    public void finalize() {
        delete();
    }

    public static String PARAM_RESOURCE_ID() {
        return DavinciResourceJniJNI.ArtistResourceProtocol_PARAM_RESOURCE_ID();
    }

    public static String PLATFORM_STRING() {
        return DavinciResourceJniJNI.ArtistResourceProtocol_PLATFORM_STRING();
    }

    @Override // com.ss.ugc.android.davinciresource.jni.DAVResourceProtocol
    public String getSourceFrom() {
        return DavinciResourceJniJNI.ArtistResourceProtocol_getSourceFrom(this.swigCPtr, this);
    }

    @Override // com.ss.ugc.android.davinciresource.jni.DAVResourceProtocol
    public MapStringString getParameters() {
        return new MapStringString(DavinciResourceJniJNI.ArtistResourceProtocol_getParameters(this.swigCPtr, this), true);
    }

    @Override // com.ss.ugc.android.davinciresource.jni.DAVResourceProtocol
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                DavinciResourceJniJNI.delete_ArtistResourceProtocol(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long getCPtr(ArtistResourceProtocol artistResourceProtocol) {
        if (artistResourceProtocol == null) {
            return 0L;
        }
        return artistResourceProtocol.swigCPtr;
    }

    public static boolean isArtistResource(String str) {
        return DavinciResourceJniJNI.ArtistResourceProtocol_isArtistResource(str);
    }

    public ArtistResourceProtocol(String str) {
        this(DavinciResourceJniJNI.new_ArtistResourceProtocol(str), true);
    }

    public static long swigRelease(ArtistResourceProtocol artistResourceProtocol) {
        if (artistResourceProtocol != null) {
            if (artistResourceProtocol.swigCMemOwn) {
                long j = artistResourceProtocol.swigCPtr;
                artistResourceProtocol.swigCMemOwn = false;
                artistResourceProtocol.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    public ArtistResourceProtocol(long j, boolean z) {
        super(DavinciResourceJniJNI.ArtistResourceProtocol_SWIGUpcast(j), z);
        this.swigCPtr = j;
    }
}
