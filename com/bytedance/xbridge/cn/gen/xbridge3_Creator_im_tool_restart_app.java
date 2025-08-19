package com.bytedance.xbridge.cn.gen;

import X.AbstractC500301qQ;
import android.app.Activity;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.im.sdk.workbench.bridge.xbrige.idl_bridges.ImToolRecoveryRestartAppMethod$handle$2;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class xbridge3_Creator_im_tool_restart_app {
    public static IDLXBridgeMethod create() {
        return new AbstractC500301qQ() { // from class: X.0KKz
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                ComponentActivity componentActivity;
                LifecycleCoroutineScope lifecycleScope;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                IMLog2.LJIIJ(IMModuleTag.DBRepair, "RepairFromAIService, tool_restart_app", null);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC498801qB() { // from class: X.01bJ
                    public String LIZ = "success";

                    @Override // X.InterfaceC498801qB
                    public final String getStatus() {
                        return this.LIZ;
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final JSONObject toJSON() {
                        return new JSONObject(convert());
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final Map<String, Object> convert() {
                        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("status", "success"), TuplesKt.to("errorMsg", ""));
                    }

                    @Override // X.InterfaceC498801qB
                    public final void setStatus(String str) {
                        this.LIZ = str;
                    }
                }, null, 2, null);
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (!(ownerActivity instanceof FragmentActivity) || (componentActivity = (ComponentActivity) ownerActivity) == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(componentActivity)) == null) {
                    return;
                }
                BuildersKt__Builders_commonKt.launch$default(lifecycleScope, Dispatchers.getMain(), null, new ImToolRecoveryRestartAppMethod$handle$2(bridgeContext, null), 2, null);
            }
        };
    }
}
