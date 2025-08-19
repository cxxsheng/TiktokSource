package com.tt.miniapp.manager.netapi.impl;

import X.C476900IgH;
import X.C476910IgI;
import X.C476920IgJ;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsRobotAudit;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class RobotAuditPathRequest extends AbsRobotAudit {
    public static final RobotAuditPathRequest INSTANCE = new RobotAuditPathRequest();
    public static final String TAG = "RobotAuditPathRequest";

    public enum Origin {
        mobile
    }

    @JvmStatic
    public static final boolean shouldRequestRobotAudit(SchemaInfo.VersionType versionType) {
        Intrinsics.checkNotNullParameter(versionType, "versionType");
        if (SchemaInfo.VersionType.latest != versionType && SchemaInfo.VersionType.audit != versionType && SchemaInfo.VersionType.preview != versionType) {
            return false;
        }
        return true;
    }

    private final void requestRobotAudit(C476910IgI c476910IgI) {
        Chain<NetResult<C476900IgH>> chainRequestRobotAudit = requestRobotAudit(new C476920IgJ(c476910IgI));
        chainRequestRobotAudit.runOnIO();
        Chain<N> map = chainRequestRobotAudit.map(AFLambdaS424S0000000_11.get$arr$(209));
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(210);
        map.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.manager.netapi.impl.RobotAuditPathRequest$requestRobotAudit$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Throwable param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        }).start();
    }

    @JvmStatic
    public static final void requestRobotAudit(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            ArrayList arrayList = new ArrayList();
            Intrinsics.checkNotNull(str2);
            arrayList.add(str2);
            Intrinsics.checkNotNull(str);
            INSTANCE.requestRobotAudit(new C476910IgI(str, arrayList, "mobile"));
            return;
        }
        BdpLogger.e(TAG, "appId or paths is empty");
    }

    @JvmStatic
    public static final void requestRobotAudit(String str, List<String> list, Origin origin) {
        if (!TextUtils.isEmpty(str) && list != null && !list.isEmpty() && origin != null) {
            Intrinsics.checkNotNull(str);
            INSTANCE.requestRobotAudit(new C476910IgI(str, list, origin.name()));
        } else {
            BdpLogger.e(TAG, "appId or paths is empty");
        }
    }
}
