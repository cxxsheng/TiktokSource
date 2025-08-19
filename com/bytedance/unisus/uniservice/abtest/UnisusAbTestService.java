package com.bytedance.unisus.uniservice.abtest;

import com.bytedance.unisus.uniservice.IUnisusService;

/* loaded from: classes4.dex */
public abstract class UnisusAbTestService implements IUnisusService {
    private final native void initAbTestNative();

    public abstract void exposedVid(String str, long j);

    public abstract void updateVidInfo(String str, String str2);

    public UnisusAbTestService() {
        initAbTestNative();
    }
}
