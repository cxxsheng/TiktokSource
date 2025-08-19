package com.bytedance.xbridge.cn.gen;

import android.app.Activity;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.interest.IInterestService;
import com.ss.android.ugc.aweme.interest.InterestLabel;
import com.ss.android.ugc.aweme.interest.InterestLaunchParam;
import com.ss.android.ugc.aweme.interest.InterestServiceImpl;
import defpackage.n0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class xbridge3_Creator_mainArch_openDoubleColumn {
    public static IDLXBridgeMethod create() {
        return new n0() { // from class: X.14X3
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                IInterestService iInterestServiceLIZLLL;
                boolean z;
                C14X2 params = (C14X2) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "no activity", null, 4, null);
                    return;
                }
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IInterestService.class, false);
                if (serviceFromMap != null) {
                    iInterestServiceLIZLLL = (IInterestService) serviceFromMap;
                } else {
                    iInterestServiceLIZLLL = InterestServiceImpl.LIZLLL();
                }
                String referString = params.getReferString();
                String enterFrom = params.getEnterFrom();
                String targetPageTitle = params.getTargetPageTitle();
                int iIntValue = params.getDefaultLandingTab().intValue();
                if (params.getTabList().size() != 1) {
                    z = true;
                } else {
                    z = false;
                }
                List<C14X0> tabList = params.getTabList();
                ArrayList arrayList = new ArrayList();
                for (C14X0 c14x0 : tabList) {
                    arrayList.add(new InterestLabel(c14x0.getTitle(), "common_interest", c14x0.getPinnedAwemeIds()));
                }
                iInterestServiceLIZLLL.LIZ(ownerActivity, new InterestLaunchParam("enter_next_page", enterFrom, referString, z, arrayList, targetPageTitle, iIntValue));
                callback.onSuccess(new XBaseResultModel() { // from class: X.0JfF
                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final Map<String, Object> convert() {
                        return null;
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final JSONObject toJSON() {
                        return new JSONObject();
                    }
                }, "success");
            }
        };
    }
}
