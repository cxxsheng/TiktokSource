package com.tt.miniapphost.ad.banner.pangle;

import X.C479150Iju;
import X.C479160Ijv;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.netapi.apt.ad.service.AbsPangleRitIdRequester;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class PangleRitIdRequester extends AbsPangleRitIdRequester {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    public interface PangleRitIdCallback {
        void onFailed(int i, String str);

        void onSuccess(PangleAdData pangleAdData);

        public static final class PangleAdData {
            public final int height;
            public final String ritId;
            public final int width;

            private Object[] getObjects() {
                return new Object[]{this.ritId, Integer.valueOf(this.width), Integer.valueOf(this.height)};
            }

            public final PangleAdData copy(String ritId, int i, int i2) {
                Intrinsics.checkNotNullParameter(ritId, "ritId");
                return new PangleAdData(ritId, i, i2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof PangleAdData) {
                    return CheckNpe.checkEqual(((PangleAdData) obj).getObjects(), getObjects());
                }
                return false;
            }

            public int hashCode() {
                return Objects.hash(getObjects());
            }

            public String toString() {
                return CheckNpe.toStringFormat("PangleRitIdRequester$PangleRitIdCallback$PangleAdData:%s,%s,%s", getObjects());
            }

            public final int getHeight() {
                return this.height;
            }

            public final String getRitId() {
                return this.ritId;
            }

            public final int getWidth() {
                return this.width;
            }

            public PangleAdData(String ritId, int i, int i2) {
                Intrinsics.checkNotNullParameter(ritId, "ritId");
                this.ritId = ritId;
                this.width = i;
                this.height = i2;
            }
        }
    }

    @Override // com.bytedance.bdp.netapi.apt.ad.service.AbsPangleRitIdRequester
    public String getQuery_GetPangleRitId_Deviceplatform() {
        String devicePlatform = BdpAppInfoUtil.getInstance().getDevicePlatform();
        Intrinsics.checkNotNullExpressionValue(devicePlatform, "getInstance().devicePlatform");
        return devicePlatform;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PangleRitIdRequester(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    public final void requestGetPangleRitId(String adUnitId, PangleRitIdCallback callback) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Chain<N> map = requestGetPangleRitId(new C479150Iju(new C479160Ijv(adUnitId))).map(new ALambdaS948S0100000_11(callback, 664));
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(232);
        map.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapphost.ad.banner.pangle.PangleRitIdRequester$requestGetPangleRitId$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Throwable param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        }).start();
    }
}
