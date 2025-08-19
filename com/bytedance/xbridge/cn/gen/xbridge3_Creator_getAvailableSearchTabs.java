package com.bytedance.xbridge.cn.gen;

import X.AbstractC1181430gjy;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.framework.tabfeed.TabFeedManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class xbridge3_Creator_getAvailableSearchTabs {
    public static IDLXBridgeMethod create() {
        return new AbstractC1181430gjy() { // from class: X.0gjx
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                try {
                    Activity ownerActivity = bridgeContext.getOwnerActivity();
                    Intrinsics.checkNotNull(ownerActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    TabFeedManager tabFeedManagerLIZ = C1163990gHq.LIZ((FragmentActivity) ownerActivity);
                    tabFeedManagerLIZ.cl1();
                    List<TabFeedModel> listM9 = tabFeedManagerLIZ.m9();
                    ArrayList arrayList = new ArrayList();
                    for (TabFeedModel tabFeedModel : listM9) {
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1181450gk0.class);
                        InterfaceC1181450gk0 interfaceC1181450gk0 = (InterfaceC1181450gk0) xBaseModelCreateXModel;
                        interfaceC1181450gk0.setTabType(tabFeedModel.tabType);
                        interfaceC1181450gk0.setTabName(tabFeedModel.tabName);
                        interfaceC1181450gk0.setFeedType(tabFeedModel.feedType);
                        arrayList.add((InterfaceC1181450gk0) xBaseModelCreateXModel);
                    }
                    XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1181440gjz.class);
                    ((InterfaceC1181440gjz) xBaseModelCreateXModel2).setTabs(arrayList);
                    callback.onSuccess((XBaseResultModel) xBaseModelCreateXModel2, "success");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.xb.id.xge5", "h", "java/lang/Exception", ProfileManager.VERSION);
                    C1166420gLl.LIZ(e, "getAvailableSearchTabs");
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
                }
            }
        };
    }
}
