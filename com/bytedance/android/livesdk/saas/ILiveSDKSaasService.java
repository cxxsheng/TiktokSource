package com.bytedance.android.livesdk.saas;

import X.InterfaceC1456810nu8;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

@ServiceLookup("com.bytedance.android.livesdk.saas.LiveSDKSaasService")
/* loaded from: classes25.dex */
public interface ILiveSDKSaasService extends IService {
    InterfaceC1456810nu8 createLiveServiceApiImpl();

    Map<String, String> saasCopyableDebugItems();

    boolean supportFeature(OptionalFeatures optionalFeatures);

    /* renamed from: com.bytedance.android.livesdk.saas.ILiveSDKSaasService$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static InterfaceC1456810nu8 $default$createLiveServiceApiImpl(ILiveSDKSaasService iLiveSDKSaasService) {
            return null;
        }

        public static boolean $default$supportFeature(ILiveSDKSaasService iLiveSDKSaasService, OptionalFeatures feature) {
            Intrinsics.checkNotNullParameter(feature, "feature");
            return false;
        }
    }
}
