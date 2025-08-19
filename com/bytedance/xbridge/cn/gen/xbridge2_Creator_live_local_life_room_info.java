package com.bytedance.xbridge.cn.gen;

import X.AbstractC1505390pAU;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveAdService;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class xbridge2_Creator_live_local_life_room_info {
    public static IDLXBridgeMethod create() {
        return new AbstractC1505390pAU() { // from class: X.0pAY
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
                ILiveAdService iLiveAdService;
                JSONObject currentRoomInfo;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                Activity topActivity = ActivityStack.getTopActivity();
                if (topActivity instanceof FragmentActivity) {
                    ILiveService liveService = TTLiveService.getLiveService();
                    if (liveService != null && (iLiveAdService = (ILiveAdService) liveService.liveAdService(ILiveAdService.class)) != null && (currentRoomInfo = iLiveAdService.getCurrentRoomInfo((FragmentActivity) topActivity)) != null) {
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1505420pAX.class);
                        InterfaceC1505420pAX interfaceC1505420pAX = (InterfaceC1505420pAX) xBaseModelCreateXModel;
                        interfaceC1505420pAX.setCode(1);
                        interfaceC1505420pAX.setLive_room_info(currentRoomInfo);
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        return;
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -1, "context is not FragmentActivity", null, 4, null);
                }
            }
        };
    }
}
