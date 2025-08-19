package com.bytedance.xbridge.cn.gen;

import X.AbstractC1013630cNK;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS71S1000000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class xbridge3_Creator_classroom_showMaterialShareDialog {
    public static IDLXBridgeMethod create() {
        return new AbstractC1013630cNK() { // from class: X.0X07
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                FragmentActivity fragmentActivity;
                String localUrl;
                String remoteUrl;
                InterfaceC1013640cNL params = (InterfaceC1013640cNL) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String directShareType = params.getDirectShareType();
                if (Intrinsics.areEqual(directShareType, "remote")) {
                    Activity ownerActivity = bridgeContext.getOwnerActivity();
                    if (ownerActivity != null && (remoteUrl = params.getRemoteUrl()) != null && remoteUrl.length() > 0) {
                        C539130KyS.LIZ(ownerActivity, remoteUrl, new ALambdaS71S1000000_20(remoteUrl, 3));
                    }
                } else if (Intrinsics.areEqual(directShareType, "local")) {
                    Activity ownerActivity2 = bridgeContext.getOwnerActivity();
                    if (ownerActivity2 != null && (localUrl = params.getLocalUrl()) != null && localUrl.length() > 0) {
                        C539130KyS.LIZIZ(ownerActivity2, "", localUrl, new ALambdaS71S1000000_20(localUrl, 4));
                    }
                } else {
                    Activity topActivity = ActivityStack.getTopActivity();
                    if (topActivity instanceof FragmentActivity) {
                        fragmentActivity = (FragmentActivity) topActivity;
                        if (fragmentActivity != null) {
                            C539130KyS.LIZJ(fragmentActivity, params.getRemoteUrl(), params.getLocalUrl(), new ALambdaS904S0100000_20(params, 90), new ALambdaS904S0100000_20(params, 91));
                        }
                    } else {
                        fragmentActivity = null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("MaterialShareUtil.showShareDialog -> Top activity is null or not a instance of FragmentActivity: ");
                    sb.append(fragmentActivity);
                    CrashlyticsWrapper.log(6, "MaterialShareUtil", StringBuilderCache.release(sb));
                    return;
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, new XBaseResultModel() { // from class: X.01pl
                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final Map<String, Object> convert() {
                        return null;
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final JSONObject toJSON() {
                        return new JSONObject();
                    }
                }, null, 2, null);
            }
        };
    }
}
