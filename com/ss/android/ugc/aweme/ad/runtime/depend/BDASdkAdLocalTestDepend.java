package com.ss.android.ugc.aweme.ad.runtime.depend;

import com.bytedance.android.ad.sdk.api.test.IAdLocalTestDepend;
import com.ss.android.ugc.aweme.local_test.LocalTest;

/* loaded from: classes43.dex */
public final class BDASdkAdLocalTestDepend implements IAdLocalTestDepend {
    @Override // com.bytedance.android.ad.sdk.api.test.IAdLocalTestDepend
    public final String LIZ() {
        return LocalTest.get().getBoeLane();
    }

    @Override // com.bytedance.android.ad.sdk.api.test.IAdLocalTestDepend
    public final String getPPEChannel() {
        return LocalTest.get().getPpeLane();
    }

    @Override // com.bytedance.android.ad.sdk.api.test.IAdLocalTestDepend
    public final boolean isBOEEnable() {
        return LocalTest.get().enableBoe();
    }

    @Override // com.bytedance.android.ad.sdk.api.test.IAdLocalTestDepend
    public final boolean isPPEEnable() {
        return LocalTest.get().enablePpe();
    }
}
