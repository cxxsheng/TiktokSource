package com.bytedance.xbridge.cn.gen;

import X.C0KBA;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.ArrayList;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge3_Creator_sport_getAllCountryImageInfos {
    public static IDLXBridgeMethod create() {
        return new C0KBA() { // from class: X.0Kdj
            public final C526330Kdo d = C526330Kdo.LIZ;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                this.d.getClass();
                ArrayList<String> arrayList = C526330Kdo.LIZIZ;
                this.d.getClass();
                C526290Kdk c526290KdkLIZIZ = C526330Kdo.LIZIZ();
                this.d.getClass();
                C01Z5 c01z5 = C526330Kdo.LIZJ;
                String version = c526290KdkLIZIZ.LIZ;
                int size = arrayList.size();
                boolean z = c526290KdkLIZIZ.LIZIZ;
                c01z5.getClass();
                Intrinsics.checkNotNullParameter(version, "version");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("sport_country_flag_get_all_keys_info", C01Z5.LIZ(MapsKt__MapsKt.mapOf(TuplesKt.to("version", version), TuplesKt.to("count", String.valueOf(size)), TuplesKt.to("is_internal_package", String.valueOf(z ? 1 : 0)))), "com.ss.android.ugc.aweme.flag.util.NationFlagAppLogger", "com.ss.android.ugc.aweme.flag.util.NationFlagAppLogger", "logAllKeysInfo", "(Ljava/lang/String;II)V", "0");
                XBaseModel xBaseModelCreateModel = XBridgeResultModelArguments.INSTANCE.createModel(C0KBB.class);
                C0KBB c0kbb = (C0KBB) xBaseModelCreateModel;
                c0kbb.setKeys(arrayList);
                c0kbb.setInternal(Boolean.valueOf(c526290KdkLIZIZ.LIZIZ));
                c0kbb.setVersion(c526290KdkLIZIZ.LIZ);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateModel, null, 2, null);
            }
        };
    }
}
