package com.bytedance.ies.nleimage.jni;

/* loaded from: classes49.dex */
public class ResourceHandler {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public ResourceHandler() {
        this(NLEImageSwigJNI.new_ResourceHandler(), true);
        NLEImageSwigJNI.ResourceHandler_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        NLEImageSwigJNI.ResourceHandler_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        NLEImageSwigJNI.ResourceHandler_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEImageSwigJNI.delete_ResourceHandler(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(ResourceHandler resourceHandler) {
        if (resourceHandler == null) {
            return 0L;
        }
        return resourceHandler.swigCPtr;
    }

    public String GetResource(Resource resource) {
        return NLEImageSwigJNI.ResourceHandler_GetResource(this.swigCPtr, this, Resource.LIZ(resource), resource);
    }

    public Object GetResourceObject(Resource resource) {
        if (getClass() == ResourceHandler.class) {
            return NLEImageSwigJNI.ResourceHandler_GetResourceObject(this.swigCPtr, this, Resource.LIZ(resource), resource);
        }
        return NLEImageSwigJNI.ResourceHandler_GetResourceObjectSwigExplicitResourceHandler(this.swigCPtr, this, Resource.LIZ(resource), resource);
    }

    public ResourceHandler(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
