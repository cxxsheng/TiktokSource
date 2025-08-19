package com.bytedance.android.ug.legacy.jsb;

import X.InterfaceC1421980mzx;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.ug.legacy.api.jsb.IUgLegacyJsBridgesService;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.ss.android.agilelogger.ALog;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class UgLegacyJsBridgesServiceImpl implements IUgLegacyJsBridgesService {
    public static volatile UgLegacyJsBridgesServiceImpl LIZ;

    public static UgLegacyJsBridgesServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (UgLegacyJsBridgesServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new UgLegacyJsBridgesServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.ug.legacy.api.jsb.IUgLegacyJsBridgesService
    public final void LIZ() {
        ALog.i("UgJsbRegister", "init");
        ((InterfaceC1421980mzx) AnnieEnv.LIZIZ(InterfaceC1421980mzx.class)).registerExternalMethodFactory(new BaseJSBridgeMethodFactory() { // from class: X.0myr
            public final String LIZ = "legacy";

            @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
            public final String getBusinessType() {
                return this.LIZ;
            }

            @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
            public final Map<String, BaseStatefulMethod.Provider> provideStateFulFragmentMethods(HybridFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("isInterceptMallBackClick", new BaseStatefulMethod.Provider() { // from class: X.0PF8
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C0PF6();
                    }
                }));
            }
        });
    }
}
