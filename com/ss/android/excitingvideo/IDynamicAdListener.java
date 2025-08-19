package com.ss.android.excitingvideo;

import X.C21458218rZ;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ad.rewarded.api.IFallbackCallBack;
import com.bytedance.android.ad.sdk.spi.ReflectServiceFactory;

@ReflectServiceFactory(implClassName = "com.bytedance.android.ad.rewarded.DynamicFragmentListenerImpl")
/* loaded from: classes40.dex */
public interface IDynamicAdListener {
    Fragment createDynamicAdFragment(C21458218rZ c21458218rZ, IFallbackCallBack iFallbackCallBack);
}
