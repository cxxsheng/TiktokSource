package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class Config extends BaseConfig {
    public transient boolean swigCMemOwnDerived;
    public transient long swigCPtr;

    @Override // com.bytedance.ilasdk.jni.BaseConfig
    public void finalize() {
        delete();
    }

    public boolean GetUseCacheState() {
        return ILASDKDouyinJNI.Config_GetUseCacheState(this.swigCPtr, this);
    }

    public PermissionState GetPermissionState() {
        return PermissionState.swigToEnum(ILASDKDouyinJNI.Config_GetPermissionState(this.swigCPtr, this));
    }

    @Override // com.bytedance.ilasdk.jni.BaseConfig
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwnDerived) {
                this.swigCMemOwnDerived = false;
                ILASDKDouyinJNI.delete_Config(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public SearchFilterStrategyVector getSearch_filters_() {
        long jConfig_search_filters__get = ILASDKDouyinJNI.Config_search_filters__get(this.swigCPtr, this);
        if (jConfig_search_filters__get == 0) {
            return null;
        }
        return new SearchFilterStrategyVector(jConfig_search_filters__get, false);
    }

    public static long getCPtr(Config config) {
        if (config == null) {
            return 0L;
        }
        return config.swigCPtr;
    }

    public void UpdateUseCacheState(boolean z) {
        ILASDKDouyinJNI.Config_UpdateUseCacheState(this.swigCPtr, this, z);
    }

    @Override // com.bytedance.ilasdk.jni.BaseConfig
    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwnDerived = z;
        super.swigSetCMemOwn(z);
    }

    public int UpdatePermissionState(PermissionState permissionState) {
        return ILASDKDouyinJNI.Config_UpdatePermissionState(this.swigCPtr, this, permissionState.swigValue());
    }

    public void setSearch_filters_(SearchFilterStrategyVector searchFilterStrategyVector) {
        ILASDKDouyinJNI.Config_search_filters__set(this.swigCPtr, this, SearchFilterStrategyVector.getCPtr(searchFilterStrategyVector), searchFilterStrategyVector);
    }

    public Config(long j, boolean z) {
        super(ILASDKDouyinJNI.Config_SWIGSmartPtrUpcast(j), true);
        this.swigCMemOwnDerived = z;
        this.swigCPtr = j;
    }

    public Config(AlgorithmScene algorithmScene, String str) {
        this(ILASDKDouyinJNI.new_Config(algorithmScene.swigValue(), str), true);
    }
}
