package com.bytedance.ies.nleimage.jni;

/* loaded from: classes24.dex */
public final class Resource {
    public transient long LIZ;
    public transient boolean LIZIZ;

    public final String LIZIZ() {
        return NLEImageSwigJNI.Resource_effect_id_get(this.LIZ, this);
    }

    public final String LIZJ() {
        return NLEImageSwigJNI.Resource_resource_id_get(this.LIZ, this);
    }

    public Resource() {
        this(NLEImageSwigJNI.new_Resource(), true);
    }

    public final ResourceType LIZLLL() {
        return ResourceType.swigToEnum(NLEImageSwigJNI.Resource_type_get(this.LIZ, this));
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.LIZ;
            if (j != 0) {
                if (this.LIZIZ) {
                    this.LIZIZ = false;
                    NLEImageSwigJNI.delete_Resource(j);
                }
                this.LIZ = 0L;
            }
        }
    }

    public static long LIZ(Resource resource) {
        if (resource == null) {
            return 0L;
        }
        return resource.LIZ;
    }

    public final void LJ(String str) {
        NLEImageSwigJNI.Resource_effect_id_set(this.LIZ, this, str);
    }

    public final void LJFF(String str) {
        NLEImageSwigJNI.Resource_resource_id_set(this.LIZ, this, str);
    }

    public final void LJI(ResourceType resourceType) {
        NLEImageSwigJNI.Resource_type_set(this.LIZ, this, resourceType.swigValue());
    }

    public Resource(long j, boolean z) {
        this.LIZIZ = z;
        this.LIZ = j;
    }
}
