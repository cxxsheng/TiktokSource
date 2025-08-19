package com.tt.miniapphost.ad.mannor;

import android.view.ViewGroup;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapphost.ad.ctrl.draw.AdInfoData;
import com.tt.miniapphost.ad.mannor.draw.MicroAppDrawAdView;
import kotlin.jvm.internal.ALambdaS983S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class MicroAppMannorHelper {
    public static final Companion Companion = new Companion();
    public static volatile Boolean hasInitSuccess;

    public static final class Companion {

        public static final class InitResult {
            public final String failReason;
            public final boolean success;

            public final InitResult copy(boolean z, String str) {
                return new InitResult(z, str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof InitResult)) {
                    return false;
                }
                InitResult initResult = (InitResult) obj;
                return this.success == initResult.success && Intrinsics.areEqual(this.failReason, initResult.failReason);
            }

            public int hashCode() {
                int i = (this.success ? 1231 : 1237) * 31;
                String str = this.failReason;
                return i + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("InitResult(success=");
                sb.append(this.success);
                sb.append(", failReason=");
                sb.append(this.failReason);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final String getFailReason() {
                return this.failReason;
            }

            public final boolean getSuccess() {
                return this.success;
            }

            public InitResult(boolean z, String str) {
                this.success = z;
                this.failReason = str;
            }
        }

        public final synchronized InitResult initMannorSdk(BdpAppContext context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Boolean bool = MicroAppMannorHelper.hasInitSuccess;
            if (bool != null) {
                bool.booleanValue();
                return new InitResult(true, null);
            }
            BdpLogger.i("MicroAppMannorHelper", "do init mannor sdk");
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.runOnIO();
            return (InitResult) chainCreate.map(new ALambdaS983S0100000_47(context, 20)).getOrThrow();
        }

        public final MicroAppDrawAdView.MannorComponentInfo renderBizComponentAndMannor(BdpAppContext context, MicroAppDrawAdView microAppDrawAdView, AdInfoData adInfo, int i, ViewGroup rootView, NativeComponentService.NativeComponent component, ParamsProvider componentParamsProvider) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(microAppDrawAdView, "microAppDrawAdView");
            Intrinsics.checkNotNullParameter(adInfo, "adInfo");
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            Intrinsics.checkNotNullParameter(component, "component");
            Intrinsics.checkNotNullParameter(componentParamsProvider, "componentParamsProvider");
            return ((BdpMannorAdService) BdpManager.getInst().getService(BdpMannorAdService.class)).renderBizComponentAndMannor(context, microAppDrawAdView, adInfo, i, rootView, component, componentParamsProvider);
        }
    }
}
